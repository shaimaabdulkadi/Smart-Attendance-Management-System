//package forms;
//
//import org.opencv.core.*;
//import org.opencv.face.LBPHFaceRecognizer;
//import org.opencv.imgcodecs.Imgcodecs;
//import org.opencv.imgproc.Imgproc;
//import org.opencv.objdetect.CascadeClassifier;
//
//import java.awt.image.BufferedImage;
//import java.io.File;
//import javax.swing.*;
//import org.opencv.videoio.VideoCapture;
//
//public class FaceVerifier {
//
//    private CascadeClassifier faceDetector;
//    private LBPHFaceRecognizer recognizer;
//
//    public FaceVerifier() {
//        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
//        faceDetector = new CascadeClassifier("haarcascade_frontalface_alt.xml");
//
//        recognizer = LBPHFaceRecognizer.create();
//    }
//
//    public boolean verifyFace(String imagePath, BufferedImage liveWebcamImage) {
//        // Convert both to grayscale and detect face
//        Mat storedFace = loadAndDetectFace(imagePath);
//        Mat webcamFace = bufferedImageToMat(liveWebcamImage);
//        webcamFace = detectAndCropFace(webcamFace);
//
//        if (storedFace == null || webcamFace == null) {
//            System.out.println("Face not detected in one of the images.");
//            return false;
//        }
//
//        // Save temp images and train model
//        recognizer.train(new Mat[]{storedFace}, new MatOfInt(1));
//        int[] label = new int[1];
//        double[] confidence = new double[1];
//
//        recognizer.predict(webcamFace, label, confidence);
//        System.out.println("Predicted Label: " + label[0] + ", Confidence: " + confidence[0]);
//
//        return confidence[0] < 80; // Lower means better match
//    }
//
//    private Mat loadAndDetectFace(String path) {
//        Mat image = Imgcodecs.imread(path, Imgcodecs.IMREAD_GRAYSCALE);
//        return detectAndCropFace(image);
//    }
//
//    private Mat detectAndCropFace(Mat img) {
//        MatOfRect faces = new MatOfRect();
//        faceDetector.detectMultiScale(img, faces);
//
//        for (Rect rect : faces.toArray()) {
//            return new Mat(img, rect); // crop and return first face
//        }
//
//        return null; // no face detected
//    }
//
//    private Mat bufferedImageToMat(BufferedImage bi) {
//        int width = bi.getWidth();
//        int height = bi.getHeight();
//        Mat mat = new Mat(height, width, CvType.CV_8UC3);
//        int[] data = bi.getRGB(0, 0, width, height, null, 0, width);
//        byte[] bytes = new byte[width * height * 3];
//
//        for (int i = 0; i < data.length; i++) {
//            bytes[i * 3] = (byte) ((data[i] >> 16) & 0xFF); // R
//            bytes[i * 3 + 1] = (byte) ((data[i] >> 8) & 0xFF); // G
//            bytes[i * 3 + 2] = (byte) (data[i] & 0xFF); // B
//        }
//
//        mat.put(0, 0, bytes);
//        Imgproc.cvtColor(mat, mat, Imgproc.COLOR_RGB2GRAY);
//        return mat;
//    }
//}
