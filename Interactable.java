import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class Interactable extends JFrame {
    private DrawCanvas canvas;

    public Interactable() {
        setTitle("MNIST Interactable");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);  
 
        canvas = new DrawCanvas();
        add(canvas, BorderLayout.CENTER);

        
        JPanel buttonPanel = new JPanel();
        JButton predictButton = new JButton("Predict Digit");
        predictButton.addActionListener(e -> {
            double[] pixels = canvas.getPixelData();
            machineLearning.userTest(pixels);
            System.out.println("Predict button clicked!");
        });
        buttonPanel.add(predictButton);

        JButton clearButton = new JButton("Clear Digit");
        clearButton.addActionListener(e -> {
            canvas.clear();
            System.out.println("Clear button clicked!");
        });
        buttonPanel.add(clearButton);

        // Add the button panel to the top of the window
        add(buttonPanel, BorderLayout.NORTH);

        setVisible(true);
    }

    private static class DrawCanvas extends JPanel {
        private BufferedImage image;
        private Graphics2D g2d;

        public DrawCanvas() {
            setBackground(Color.BLACK);
            setFocusable(true);

            image = new BufferedImage(28, 28, BufferedImage.TYPE_BYTE_GRAY);
            g2d = image.createGraphics();
            g2d.setColor(Color.BLACK);
            g2d.fillRect(0, 0, 28, 28); 

            MouseAdapter mouseHandler = new MouseAdapter() {
                @Override
                public void mouseDragged(MouseEvent e) {
                    drawOnCanvas(e.getX(), e.getY());
                }
                @Override
                public void mousePressed(MouseEvent e) {
                    drawOnCanvas(e.getX(), e.getY());
                }
            };
            addMouseListener(mouseHandler);
            addMouseMotionListener(mouseHandler);
        }  

        private void drawOnCanvas(int x, int y) {
            int scaleX = x * 28 / getWidth();
            int scaleY = y * 28 / getHeight();

            g2d.setColor(Color.WHITE);
            g2d.fillRect(scaleX - 1, scaleY - 1, 3, 3);
            repaint();
        }

        public double[] getPixelData(){
        	double[] pixels = new double[28*28];
        	int index = 0;

        	for(int r = 0; r<28;r++){
        		for(int c = 0; c<28;c++){
        			int gray = image.getRGB(c,r)& 0xFF;
        			pixels[index] = gray/255.0;
        			index++;
        		}
        	}
        	return pixels;
        }

        public void clear(){
        	g2d.setColor(Color.BLACK);
        	g2d.fillRect(0,0,28,28);
        	repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
        }

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Interactable::new);
    }
}
