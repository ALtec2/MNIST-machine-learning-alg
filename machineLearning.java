public class machineLearning{
	public static void main (String[] arg){
		byte[][][] images = MNISTReader.readImages("DATA/train-images-idx3-ubyte");
		byte[] label = MNISTReader.readLabels("DATA/train-labels-idx1-ubyte");
		 
		byte[][][] imagesTesting = MNISTReader.readImages("DATA/t10k-images-idx3-ubyte");
		byte[] labelTesting = MNISTReader.readLabels("DATA/t10k-labels-idx1-ubyte");
		double learningRate = 0.1;

		//Neuron neuron = new Neuron (784);
		int hiddenSize = 64;
		Neuron[] hiddenLayer = new Neuron [hiddenSize];
		for(int i = 0; i < hiddenSize;i++){
			hiddenLayer[i] = new Neuron(784); 
		}
		Neuron[] outputLayer = new Neuron[10];
		for( int x =0 ; x < outputLayer.length;x++){           
			outputLayer[x] = new Neuron(hiddenSize);
		}
		
		System.out.println("Training model on MNIST images...");

		int trainingSize = 60_000;
		for(int i = 0; i < trainingSize; i++){
			double[] input = flattenImage(images[i]);
			int trueLabel = simplify(label[i]);

			double[] hiddenOutputs = new double[hiddenSize];
			
			for(int h = 0; h< hiddenSize;h++){
				hiddenOutputs[h] = hiddenLayer[h].activate(input);
			}

			for(int x = 0; x < 10; x++){
				outputLayer[x].activate(hiddenOutputs);
			}

			for(int x = 0; x < 10; x++){
				double target;
				if(x == trueLabel){
					target = 1.0;
				}
				else{
					target = 0.0;  
				}
				outputLayer[x].calculateOutputDelta(target);
			}

			for(int h = 0; h< hiddenSize;h++){
				outputLayer[0].getClass();//
				hiddenLayer[h].calculateHiddenDelta(outputLayer,h);
			}

			for(int h = 0; h< hiddenSize;h++){
				hiddenLayer[h].updateWeights(learningRate);
			}
			for(int x = 0; x <10; x++){
				outputLayer[x].updateWeights(learningRate);
			}
		}

		int testingSize = 10_000;
		for(int i = 0; i < testingSize; i++){
			double[] input = flattenImage(imagesTesting[i]);
			int trueLabel = simplify(labelTesting[i]);

			double[] hiddenOutputs = new double[hiddenSize];


			for(int h = 0; h<hiddenSize;h++){
				hiddenOutputs[h] = hiddenLayer[h].activate(input);
			}

			int bestDigit = 0;
			double highestScore = -1.0;
			for(int digit = 0; digit <10; digit++){
				double score = outputLayer[digit].activate(hiddenOutputs);
				if(score > highestScore){
					highestScore = score;
					bestDigit = digit;
				}          
			}
			System.out.printf("Predicted: %d | Actural: %d | Confidence: %.4f%n",bestDigit,trueLabel,highestScore);
		}






	}

	public static double[] flattenImage(byte[][] image){
		int rows = image.length;      
		int cols = image[0].length;
		int index =0;

		double[] flat = new double[rows * cols];
		for(int r = 0; r< rows; r++){
			for(int c = 0; c<cols;c++){
				flat[index] = (image[r][c]& 0xFF)/255.0;
				index++;
			}
		}
		return flat;
	}

	public static int simplify(byte actural){
		return (actural & 0xFF);
	}
}
