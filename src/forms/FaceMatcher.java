//package forms;
//
//import org.opencv.core.*;
//import org.opencv.imgproc.Imgproc;
//import org.opencv.objdetect.CascadeClassifier;
//import org.opencv.imgcodecs.Imgcodecs;
//import org.opencv.core.MatOfRect;
//
//import java.awt.image.BufferedImage;
//import java.awt.image.DataBufferByte;
//import java.io.File;
//
//import javax.swing.*;
//
//public class FaceMatcher {
//
//    static {
//        try {
//            System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
//        } catch (UnsatisfiedLinkError e) {
//            JOptionPane.showMessageDialog(null, "❌ OpenCV library not loaded. Make sure native libs are set correctly.");
//            throw e;
//        }
//    }
//
//    public static boolean match(String storedImagePath, BufferedImage liveBufferedImage, String haarPath, double threshold) {
//        try {
//            // Check if stored image exists
//            File storedFile = new File(storedImagePath);
//            if (!storedFile.exists()) {
//                JOptionPane.showMessageDialog(null, "❌ Stored image not found:\n" + storedImagePath);
//                return false;
//            }
//
//            // Load stored image
//            Mat storedImage = Imgcodecs.imread(storedImagePath);
//            if (storedImage.empty()) {
//                JOptionPane.showMessageDialog(null, "❌ Could not load stored image:\n" + storedImagePath);
//                return false;
//            }
//
//            // Load Haarcascade
//            CascadeClassifier faceDetector = new CascadeClassifier(haarPath);
//            if (faceDetector.empty()) {
//                JOptionPane.showMessageDialog(null, "❌ Haarcascade file not loaded:\n" + haarPath);
//                return false;
//            }
//
//            // Detect face in stored image
//            Rect storedFaceRect = detectFace(storedImage, faceDetector);
//            if (storedFaceRect == null) {
//                JOptionPane.showMessageDialog(null, "❌ No face detected in stored image.");
//                return false;
//            }
//
//            Mat storedFace = new Mat(storedImage, storedFaceRect);
//            Imgproc.resize(storedFace, storedFace, new Size(100, 100));
//
//            // Convert webcam image to Mat
//            if (liveBufferedImage == null) {
//                JOptionPane.showMessageDialog(null, "❌ Live webcam image is null.");
//                return false;
//            }
//
//            Mat liveImage = bufferedImageToMat(liveBufferedImage);
//            if (liveImage.empty()) {
//                JOptionPane.showMessageDialog(null, "❌ Failed to convert webcam image to Mat.");
//                return false;
//            }
//
//            // Detect face in webcam image
//            Rect liveFaceRect = detectFace(liveImage, faceDetector);
//            if (liveFaceRect == null) {
//                JOptionPane.showMessageDialog(null, "❌ No face detected in webcam image.");
//                return false;
//            }
//
//            Mat liveFace = new Mat(liveImage, liveFaceRect);
//            Imgproc.resize(liveFace, liveFace, new Size(100, 100));
//
//            // Compare both faces
//            double similarity = Core.norm(storedFace, liveFace, Core.NORM_L2);
//            System.out.println("🔍 Face similarity score: " + similarity);
//
//            return similarity < threshold;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            JOptionPane.showMessageDialog(null, "❌ Face matching error:\n" + e.getMessage());
//            return false;
//        }
//    }
//
//    private static Rect detectFace(Mat image, CascadeClassifier faceDetector) {
//        MatOfRect faceDetections = new MatOfRect();
//        faceDetector.detectMultiScale(image, faceDetections);
//        Rect[] faces = faceDetections.toArray();
//        return (faces.length > 0) ? faces[0] : null;
//    }
//
//    private static Mat bufferedImageToMat(BufferedImage bi) {
//        int type = bi.getType();
//        if (type != BufferedImage.TYPE_3BYTE_BGR) {
//            BufferedImage converted = new BufferedImage(bi.getWidth(), bi.getHeight(), BufferedImage.TYPE_3BYTE_BGR);
//            converted.getGraphics().drawImage(bi, 0, 0, null);
//            bi = converted;
//        }
//
//        byte[] data = ((DataBufferByte) bi.getRaster().getDataBuffer()).getData();
//        Mat mat = new Mat(bi.getHeight(), bi.getWidth(), CvType.CV_8UC3);
//        mat.put(0, 0, data);
//        return mat;
//    }
//}
