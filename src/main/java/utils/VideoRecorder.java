package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver; // Import AndroidDriver
import org.apache.commons.codec.binary.Base64; // Make sure this dependency is in your pom.xml or build.gradle

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VideoRecorder {

    /**
     * Starts recording screen on the device using Appium's built-in method.
     * This method is more robust and handles device-side recording internally.
     *
     * @param driver The AppiumDriver instance for the current test.
     */
    public static void startRecording(AppiumDriver driver) {
        if (driver == null) {
            System.err.println("Driver is not initialized. Skipping video recording start.");
            return;
        }
        try {
            // Cast to AndroidDriver to access screen recording methods
            ((AndroidDriver) driver).startRecordingScreen();
            System.out.println("Screen recording started via Appium.");
        } catch (ClassCastException e) {
            System.err.println("Error: Driver is not an AndroidDriver. Cannot start screen recording. " + e.getMessage());
        } catch (Exception e) { // Catch generic exception as Appium can throw different types
            System.err.println("Error starting screen recording: " + e.getMessage());
        }
    }

    /**
     * Stops the recording, retrieves the video as Base64 data, decodes it,
     * and saves it to a local file.
     *
     * @param driver The AppiumDriver instance for the current test.
     * @param videoName base name for the video file (no extension)
     * @return relative path to saved video for embedding in reports
     * @throws IOException if saving the video file fails
     */
    public static String stopRecording(AppiumDriver driver, String videoName) throws IOException {
        if (driver == null) {
            System.err.println("Driver is not initialized. Skipping video stop.");
            return null;
        }

        String base64Video = null;
        try {
            // Cast to AndroidDriver to access screen recording methods
            base64Video = ((AndroidDriver) driver).stopRecordingScreen();
            System.out.println("Screen recording stopped and retrieved from device.");
        } catch (ClassCastException e) {
            System.err.println("Error: Driver is not an AndroidDriver. Cannot stop screen recording. " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Error stopping or retrieving screen recording: " + e.getMessage());
            return null; // Return null if video couldn't be retrieved
        }

        if (base64Video == null || base64Video.isEmpty()) {
            System.err.println("No video data received from device or data is empty.");
            return null;
        }

        System.out.println("Received Base64 video data length: " + base64Video.length());

        // Decode the Base64 video data
        byte[] videoBytes = Base64.decodeBase64(base64Video);
        System.out.println("Decoded video bytes length: " + videoBytes.length);

        // Format timestamp for filename
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filename = videoName + "_" + timeStamp + ".mp4";

        // Ensure videos directory exists
        File videosDir = new File(System.getProperty("user.dir"), "reports/videos");
        if (!videosDir.exists()) {
            System.out.println("Videos directory does not exist. Attempting to create: " + videosDir.getAbsolutePath());
            boolean created = videosDir.mkdirs();
            if (!created) {
                System.err.println("Failed to create videos directory: " + videosDir.getAbsolutePath());
                // Consider throwing an IOException here if directory creation is critical
                return null; // Cannot save video if directory cannot be created
            } else {
                System.out.println("Videos directory created successfully.");
            }
        }

        // Full local path where video will be saved
        File localVideoFile = new File(videosDir, filename);
        System.out.println("Attempting to save video to: " + localVideoFile.getAbsolutePath());

        // Save the video bytes to the local file
        try (FileOutputStream fos = new FileOutputStream(localVideoFile)) {
            fos.write(videoBytes);
            System.out.println("Video saved successfully to: " + localVideoFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to save video to local file: " + e.getMessage());
            e.printStackTrace(); // Print full stack trace for detailed error
            throw e; // Re-throw to indicate failure
        }

        // Return relative path for report embedding (relative to project root)
        return "videos/" + filename;
    }
}
