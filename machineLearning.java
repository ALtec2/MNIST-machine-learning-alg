public class machineLearning{
	public static void main (String[] arg){
		double adjustment = .1;
		byte[][][] images = MNISTReader.readImages("DATA/train-images-idx3-ubyte");
		byte[] actural = MNISTReader.readLabels("DATA/train-labels-idx1-ubyte");

		Neuron neuron = new Neuron (784);
		//Neuron HiddenNeuron = new Neuron (784); LATER IF I HAVE TIME
		Neuron[] outputNeuron = new Neuron[10];
		for( int x =0 ; x < outputNeuron.length;x++){
			outputNeuron[x] = new Neuron(784);
		}
		double[] input = flattenImage(images[0]);
		double output = outputNeuron[simplify(actural[0])].activate(input);
		System.out.print("Output for digit "+ simplify(actural[0])+ " guess: "+ output);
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
