package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import de.kherud.llama.InferenceParameters;
import de.kherud.llama.LlamaModel;
import de.kherud.llama.LlamaOutput;
import de.kherud.llama.ModelParameters;
import de.kherud.llama.args.MiroStat;

public class LlamaCli {

	private static final String MODEL_URL = "https://huggingface.co/Qwen/Qwen2.5-0.5B-Instruct-GGUF/resolve/main/qwen2.5-0.5b-instruct-fp16.gguf";
	// "https://huggingface.co/lmstudio-community/Llama-3.2-1B-Instruct-GGUF/resolve/main/Llama-3.2-1B-Instruct-Q8_0.gguf";
	private static final String MODEL_PATH = MODEL_URL.substring(MODEL_URL.lastIndexOf('/') + 1);

	public static void main(String[] args) throws IOException {
		// Step 1: Download the model if not already downloaded
		downloadModel(MODEL_URL, MODEL_PATH);

//		// Step 2: Set up the model parameters
//		ModelParameters modelParams = new ModelParameters().setModelFilePath(MODEL_PATH).setNGpuLayers(0); // Set to 0
//																											// for CPU
//																											// inference
//
//		String systemPrompt = "This is a conversation between User and Llama, a friendly chatbot.\n"
//				+ "Llama is helpful, kind, honest, and never fails to answer any requests immediately and with precision.\n";
//
//		// Step 3: Set up the CLI
//		try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
//				LlamaModel model = new LlamaModel(modelParams)) {
//
//			String prompt = systemPrompt;
//			System.out.print(systemPrompt);
//			while (true) {
//				System.out.print("\nUser: ");
//				String userInput = reader.readLine();
//				prompt += "\nUser: " + userInput + "\nLlama: ";
//				InferenceParameters inferParams = new InferenceParameters(prompt).setTemperature(0.7f)
//						.setPenalizeNl(true).setNPredict(100);
//
//				System.out.print("Llama: ");
//				for (LlamaOutput output : model.generate(inferParams)) {
//					System.out.print(output);
//					prompt += output;
//				}
//			}
//		}
		ModelParameters modelParams = new ModelParameters().setModelFilePath(MODEL_PATH).setNGpuLayers(43);
		String system = "This is a conversation between User and Llama, a friendly chatbot.\n"
				+ "Llama is helpful, kind, honest, good at writing, and never fails to answer any "
				+ "requests immediately and with precision.\n\n" + "User: Hello Llama\n"
				+ "Llama: Hello.  How may I help you today?";
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
		try (LlamaModel model = new LlamaModel(modelParams)) {
			System.out.print(system);
			String prompt = system;
			while (true) {
				prompt += "\nUser: ";
				System.out.print("\nUser: ");
				String input = reader.readLine();
				prompt += input;
				System.out.print("Llama: ");
				prompt += "\nLlama: ";
				InferenceParameters inferParams = new InferenceParameters(prompt).setTemperature(0.7f)
						.setPenalizeNl(true).setMiroStat(MiroStat.V2).setStopStrings("User:");
				for (LlamaOutput output : model.generate(inferParams)) {
					System.out.print(output);
					prompt += output;
				}
			}
		}

	}

	private static void downloadModel(String modelUrl, String modelPath) throws IOException {
		Path modelFilePath = Paths.get(modelPath);
		if (Files.notExists(modelFilePath)) {
			System.out.println("Downloading model from " + modelUrl + "...");
			try (InputStream in = new URL(modelUrl).openStream()) {
				Files.copy(in, modelFilePath, StandardCopyOption.REPLACE_EXISTING);
				System.out.println("Model downloaded successfully.");
			} catch (IOException e) {
				System.err.println("Failed to download the model.");
				throw e;
			}
		} else {
			System.out.println("Model already exists locally at " + modelPath);
		}
	}
}
