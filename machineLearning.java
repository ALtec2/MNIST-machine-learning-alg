public class machineLearning {

    
    public static int hiddenSize = 128;
    public static Neuron[] hiddenLayer = new Neuron[hiddenSize];
    public static Neuron[] outputLayer = new Neuron[10];

    public static void main (String[] arg){
        double learningRate = 0.1;

        for(int i = 0; i < hiddenSize; i++){
            hiddenLayer[i] = new Neuron(784);  
        }
        for(int x = 0; x < outputLayer.length; x++){           
            outputLayer[x] = new Neuron(hiddenSize);
        }
        
        System.out.println("Training model on MNIST images...");

        byte[][][] images = MNISTReader.readImages("DATA/train-images-idx3-ubyte");
        byte[] label = MNISTReader.readLabels("DATA/train-labels-idx1-ubyte");

        int trainingSize = 60_000;
        int epochs = 10;
        for(int epoch = 0; epoch <epochs; epoch++){
        	System.out.println("Training Epoch " + (epoch+1) + " of " +epochs + "...");
        	for(int i = 0; i < trainingSize; i++){ 
	            double[] input = flattenImage(images[i]);
	            int trueLabel = simplify(label[i]);

	            double[] hiddenOutputs = new double[hiddenSize];
	            
	            for(int h = 0; h < hiddenSize; h++){
	                hiddenOutputs[h] = hiddenLayer[h].activate(input);
	            }

	            for(int x = 0; x < 10; x++){ 
	                outputLayer[x].activate(hiddenOutputs);
	            }

	            for(int x = 0; x < 10; x++){
	                double target = (x == trueLabel) ? 1.0 : 0.0;
	                outputLayer[x].calculateOutputDelta(target);
	            }

	            for(int h = 0; h < hiddenSize; h++){
	                hiddenLayer[h].calculateHiddenDelta(outputLayer, h);
	            }

	            for(int h = 0; h < hiddenSize; h++){
	                hiddenLayer[h].updateWeights(learningRate);
	            }
	            for(int x = 0; x < 10; x++){
	                outputLayer[x].updateWeights(learningRate);
	            }
	        }
        	learningRate *= .8;
        }
           
        System.out.println("Training complete! Opening drawing window...");

        // Launch the interactive GUI after training finishes
        Interactable interactable = new Interactable();
    } 
    
    public static double[] flattenImage(byte[][] image){
        int rows = image.length; 
        int cols = image[0].length; 
        int index = 0;

        double[] flat = new double[rows * cols]; 
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                flat[index] = (image[r][c] & 0xFF) / 255.0;
                index++;
            }
        }
        return flat;
    }

    public static int simplify(byte actual){
        return (actual & 0xFF);
    } 

    public static void userTest(double[] canvasPixels){
        double[] hiddenOutputs = new double[hiddenSize];

        for(int h = 0; h < hiddenSize; h++){
            hiddenOutputs[h] = hiddenLayer[h].activate(canvasPixels);
        } 

        int bestDigit = 0;
        double highestScore = -1.0;
        for(int digit = 0; digit < 10; digit++){
            double score = outputLayer[digit].activate(hiddenOutputs);
            if(score > highestScore){
                highestScore = score;
                bestDigit = digit;
            }          
        }
        System.out.printf ("Predicted: %d | Confidence: %.4f%n", bestDigit, highestScore);
    }
}
