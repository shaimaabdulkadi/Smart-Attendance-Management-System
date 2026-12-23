
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.core.MatOfRect;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.io.File;
import java.awt.*;


public class FaceDetector {

    static {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME); // Load OpenCV
        
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FaceDetector().runDetection());
    }

    private void runDetection() {
        try {
            // Load an example image
            BufferedImage inputImage = ImageIO.read(new File("sample.jpg"));
            Mat matImage = bufferedImageToMat(inputImage);

            // Detect face
            Rect faceRect = detectFace(matImage);

            if (faceRect != null) {
                // Crop and resize face
                Mat faceMat = extractFaceRegion(matImage, faceRect);

                // Convert and display
                BufferedImage faceImage = matToBufferedImage(faceMat);
                showImage(faceImage, "Detected Face");
            } else {
                JOptionPane.showMessageDialog(null, "No face detected.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Mat bufferedImageToMat(BufferedImage bi) {
        Mat mat = new Mat(bi.getHeight(), bi.getWidth(), CvType.CV_8UC3);
        byte[] data = ((DataBufferByte) bi.getRaster().getDataBuffer()).getData();
        mat.put(0, 0, data);
        return mat;
    }
    

    private BufferedImage matToBufferedImage(Mat mat) {
        int type = BufferedImage.TYPE_3BYTE_BGR;
        if (mat.channels() == 1) {
            type = BufferedImage.TYPE_BYTE_GRAY;
        }

        int bufferSize = mat.channels() * mat.cols() * mat.rows();
        byte[] buffer = new byte[bufferSize];
        mat.get(0, 0, buffer);
        BufferedImage image = new BufferedImage(mat.cols(), mat.rows(), type);
        final byte[] targetPixels = ((DataBufferByte) image.getRaster().getDataBuffer()).getData();
        System.arraycopy(buffer, 0, targetPixels, 0, buffer.length);
        return image;
    }

    private Rect detectFace(Mat image) {
        CascadeClassifier faceDetector = new CascadeClassifier("resources/haarcascade_frontalface_default.xml");
        MatOfRect faceDetections = new MatOfRect();
        faceDetector.detectMultiScale(image, faceDetections);
        Rect[] facesArray = faceDetections.toArray();
        if (facesArray.length > 0) {
            return facesArray[0]; // First face
        }
        return null;
    }
    

    private Mat extractFaceRegion(Mat image, Rect faceRect) {
        Mat face = new Mat(image, faceRect);
        Mat resizedFace = new Mat();
        Size size = new Size(100, 100);
        Imgproc.resize(face, resizedFace, size);
        return resizedFace;
    }

    private void showImage(Image img, String title) {
        ImageIcon icon = new ImageIcon(img);
        JFrame frame = new JFrame(title);
        frame.setLayout(new FlowLayout());
        frame.setSize(img.getWidth(null) + 20, img.getHeight(null) + 40);
        JLabel lbl = new JLabel();
        lbl.setIcon(icon);
        frame.add(lbl);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
}
