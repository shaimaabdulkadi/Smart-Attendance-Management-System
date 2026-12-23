package forms;

import java.io.*;

public class FaceRecognition {

    public static boolean verifyFace(String imagePath) {
        boolean isMatch = false;

        try {
            ProcessBuilder pb = new ProcessBuilder("python", "face_verifier.py", imagePath);
            pb.directory(new File(System.getProperty("user.dir"))); // Run from project root
            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("[PYTHON] " + line);
                if (line.contains("MATCH")) {
                    isMatch = true;
                    break;
                }
            }

            process.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isMatch;
    }
}
