import javax.swing.JOptionPane;

public class FingerprintMock {
    public static boolean verifyFingerprint(String studentName) {
        int option = JOptionPane.showConfirmDialog(
                null,
                "Simulated Fingerprint Verification\n\nStudent: " + studentName + "\n\nClick YES to simulate match.",
                "Fingerprint Verification",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE
        );

        return option == JOptionPane.YES_OPTION;
    }
}
