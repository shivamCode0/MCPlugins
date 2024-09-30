package me.shivamcode.novachat;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import de.kherud.llama.InferenceParameters;
import de.kherud.llama.LlamaModel;
import de.kherud.llama.LlamaOutput;
import de.kherud.llama.ModelParameters;

public class LlamaInference {

	private static LlamaModel model;
	private static String systemPrompt;
	private static Main plugin; // Reference to the plugin

	// Async setup method that downloads the model file if it doesn't exist and sets
	// up the model
	public static void setupAsync(Main pl, Runnable onComplete) {
		plugin = pl; // Store plugin reference

		// Run model setup asynchronously to prevent blocking the main thread
		CompletableFuture.runAsync(() -> {
			try {
				// The URL to download the model from Hugging Face
				String fileUrl = "https://huggingface.co/lmstudio-community/Llama-3.2-1B-Instruct-GGUF/resolve/main/Llama-3.2-1B-Instruct-Q8_0.gguf";
				fileUrl = "https://huggingface.co/nisten/Biggie-SmoLlm-0.15B-Base/resolve/main/old-biggie-smollm-checkpoint-twitter-q8_0.gguf";

				// The destination file path (plugin data folder)
				File modelFile = new File(plugin.getDataFolder(), "Llama-3.2-1B-Instruct-Q8_0.gguf");

				// Download the file if it doesn't exist
				if (!modelFile.exists()) {
					plugin.getLogger().info("Downloading the model file from Hugging Face...");
					downloadFile(fileUrl, modelFile);
					plugin.getLogger().info("Download completed.");
				} else {
					plugin.getLogger().info("Model file already exists, skipping download.");
				}

				// Set up the system prompt (can be customized)
				String system = "You are a Minecraft assistant that provides short responses to user queries.";

				// Call the actual setup method with the downloaded model file
				setupModel(modelFile.getAbsolutePath(), 0, system); // Adjust GPU layers as needed (0 for CPU only)

				// Notify the plugin that setup is complete on the main thread
				Bukkit.getScheduler().runTask(plugin, onComplete);
			} catch (IOException e) {
				plugin.getLogger().severe("Failed to set up the model: " + e.getMessage());
				e.printStackTrace();
			}
		});
	}

	// Helper method to download a file from a URL
	private static void downloadFile(String fileUrl, File destination) throws IOException {
		URL url = new URL(fileUrl);
		URLConnection connection = url.openConnection();
		try (BufferedInputStream in = new BufferedInputStream(connection.getInputStream());
				FileOutputStream out = new FileOutputStream(destination)) {

			byte[] dataBuffer = new byte[1024];
			int bytesRead;
			while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1) {
				out.write(dataBuffer, 0, bytesRead);
			}
		}
	}

	// Method to set up the Llama model (done on the async thread)
	private static void setupModel(String modelPath, int nGpuLayers, String system) throws IOException {
		// Set up model parameters (adjust GPU layers based on available hardware)
		ModelParameters modelParams = new ModelParameters().setModelFilePath(modelPath).setNGpuLayers(nGpuLayers);

		// Load the model
		model = new LlamaModel(modelParams);

		// Set the system prompt for the chatbot to use
		systemPrompt = system;
	}

	// New method to perform the ask() asynchronously
	public static void askAsync(String userInput, Consumer<String> callback) {
		if (model == null) {
			throw new IllegalStateException("Model is not set up. Call setupAsync() first.");
		}

		// Run the task asynchronously
		new BukkitRunnable() {
			@Override
			public void run() {
				// Build the complete prompt with the system instructions and user input
				String prompt = systemPrompt + "\nUser: " + userInput + "\nLlama: ";

				// Set inference parameters (same as before)
				InferenceParameters inferParams = new InferenceParameters(prompt).setTemperature(0.9f) // Set
																										// randomness
																										// of the
																										// response
						.setPenalizeNl(true) // Penalize newline characters (adjust as needed)
						.setStopStrings("User:", "Llama:") // Stop generation at specific strings
						.setNPredict(100); // Number of tokens to predict

				// Generate the response
				StringBuilder response = new StringBuilder();
				for (LlamaOutput output : model.generate(inferParams)) {
					response.append(output.toString());
				}

				// Pass the result to the callback on the main thread
				String finalResponse = response.toString().trim();
				Bukkit.getScheduler().runTask(plugin, () -> callback.accept(finalResponse));
			}
		}.runTaskAsynchronously(plugin); // Run the task asynchronously
	}

	// Method to clean up and close the model (for memory management)
	public static void close() {
		if (model != null) {
			model.close(); // Ensure proper memory cleanup
		}
	}
}
