//package me.shivamcode.novachat;
//
//import java.io.IOException;
//import java.nio.file.Paths;
//import java.util.concurrent.CompletableFuture;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//import ai.djl.Application;
//import ai.djl.ModelException;
//import ai.djl.huggingface.zoo.HfModelZoo;
//import ai.djl.inference.Predictor;
//import ai.djl.modality.Classifications;
//import ai.djl.repository.zoo.Criteria;
//import ai.djl.repository.zoo.ZooModel;
//import ai.djl.translate.TranslateException;
//
//public class AIClassifier {
//
//	private static ZooModel<String, Classifications> model;
//	private static Predictor<String, Classifications> predictor;
//
//	// ExecutorService for running async tasks
//	private static final ExecutorService executor = Executors.newSingleThreadExecutor();
//
//	// Async setup method to initialize the model from Hugging Face
//	public static CompletableFuture<Void> setupAsync() {
//		return CompletableFuture.runAsync(() -> {
//			try {
//				// Load the Hugging Face model for question-vs-statement classification
//				Criteria<String, Classifications> criteria = Criteria.builder()
//						.optApplication(Application.NLP.TEXT_CLASSIFICATION)
//						.setTypes(String.class, Classifications.class)
////						.optModelUrls("https://huggingface.co/shahrukhx01/question-vs-statement-classifier")
//						.optModelUrls(Paths.get(null))
//						.build();
//
//				// Load the model and predictor
//				model = HfModelZoo.loadModel(criteria);
//				predictor = model.newPredictor();
//
//			} catch (IOException | ModelException e) {
//				e.printStackTrace();
//				throw new RuntimeException("Model loading failed", e); // Propagate exception to CompletableFuture
//			}
//		}, executor);
//	}
//
//	// Method to classify the text as a question or statement
//	public static String classify(String inputText) {
//		if (predictor == null) {
//			throw new IllegalStateException("Model is not initialized. Call setup() first.");
//		}
//
//		Classifications result;
//		try {
//			result = predictor.predict(inputText);
//			return result.best().getClassName();
//		} catch (TranslateException e) {
//			e.printStackTrace();
//			return "Error: Unable to classify the input text.";
//		}
//	}
//
//	// Method to close the resources
//	public static void close() throws IOException {
//		if (predictor != null) {
//			predictor.close();
//		}
//		if (model != null) {
//			model.close();
//		}
//		executor.shutdown(); // Don't forget to shut down the executor
//	}
//
//	public static void main(String[] args) {
//		// Example of how to use the async setup method
//		setupAsync().thenRun(() -> {
//			System.out.println("Model setup complete");
//
//			String sentence1 = "I am a student";
//			String sentence2 = "Are you a student?";
//
//			System.out.println("Classification for '" + sentence1 + "': " + classify(sentence1));
//			System.out.println("Classification for '" + sentence2 + "': " + classify(sentence2));
//
//			// Close resources after use
//			try {
//				close();
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//		}).exceptionally(throwable -> {
//			System.err.println("Error during model setup: " + throwable.getMessage());
//			return null;
//		});
//	}
//}

package me.shivamcode.novachat;

// import java.nio.file.Paths;
// import java.util.HashMap;
// import java.util.Map;

// import ai.djl.huggingface.tokenizers.Encoding;
// import ai.djl.huggingface.tokenizers.HuggingFaceTokenizer;
// import ai.onnxruntime.OnnxTensor;
// import ai.onnxruntime.OrtEnvironment;
// import ai.onnxruntime.OrtException;
// import ai.onnxruntime.OrtSession;

// public class AIClassifier {

// 	private static OrtEnvironment env;
// 	private static OrtSession session;
// 	private static HuggingFaceTokenizer tokenizer;

// 	public static void setup(String path) {
// 		// Initialize the ONNX runtime environment
// 		env = OrtEnvironment.getEnvironment();

// 		// Load the ONNX model (update path to your ONNX model)
// 		String modelPath = Paths.get(path, "model.onnx").toString();
// 		try {
// 			session = env.createSession(modelPath, new OrtSession.SessionOptions());
// 		} catch (OrtException e) {
// 			// TODO Auto-generated catch block
// 			e.printStackTrace();
// 		}

// 		tokenizer = HuggingFaceTokenizer.newInstance("shahrukhx01/question-vs-statement-classifier");
// 	}

// // Method to classify text
// 	public static String classifyText(String text) {
// 		try { // Tokenize input text
// 			Encoding tokenization = tokenizer.encode(text);

// 			// Convert token ids to tensor (input ids)
// 			long[] inputIds = tokenization.getIds();

// 			// Create input tensor from token ids
// 			OnnxTensor inputTensor;

// 			inputTensor = OnnxTensor.createTensor(env, new long[][] { inputIds });

// 			// Create a map for inputs, as ONNX models generally require named inputs
// 			Map<String, OnnxTensor> inputs = new HashMap<>();
// 			inputs.put("input_ids", inputTensor); // Assuming the model input is named "input_ids"

// 			// Run the session to perform inference
// 			OrtSession.Result results = session.run(inputs);

// 			// Retrieve the output tensor (assuming the output is a single classification
// 			// result)
// 			float[][] output = (float[][]) results.get(0).getValue();

// 			// Post-process the output to get the label with the highest score
// 			int maxIndex = 0;
// 			for (int i = 1; i < output[0].length; i++) {
// 				if (output[0][i] > output[0][maxIndex]) {
// 					maxIndex = i;
// 				}
// 			}

// 			// Assuming you have predefined labels for your model, map the result to labels
// 			String[] labels = { "LABEL_0", "LABEL_1" }; // Adjust based on your model
// 			String predictedLabel = labels[maxIndex];

// 			// Clean up resources
// 			inputTensor.close();
// 			results.close();

// 			return predictedLabel;
// 		} catch (OrtException e) {
// 			// TODO Auto-generated catch block
// 			e.printStackTrace();
// 			return "Error: Unable to classify the input text.";
// 		}

// 	}

// 	public static void cleanup() {
// 		// Cleanup the ONNX runtime environment and session when no longer needed
// 		try {
// 			if (session != null) {
// 				session.close();
// 			}
// 			if (env != null) {
// 				env.close();
// 			}
// 		} catch (OrtException e) {
// 			e.printStackTrace();
// 		}
// 	}
// }
public class AIClassifier {
	
}