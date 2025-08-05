package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VideoRecorder {

    private static Process recordingProcess;
    private static final String DEVICE_VIDEO_PATH = "/sdcard/test.mp4";

    /**
     * Starts recording screen on the device using adb.
     *
     * @throws IOException if adb command fails
     */
    public static void startRecording(String loginTest) throws IOException {
        // Start adb screenrecord command on device
        recordingProcess = new ProcessBuilder(
                "adb", "shell", "screenrecord", DEVICE_VIDEO_PATH
        ).start();

        System.out.println("Screen recording started...");
    }

    /**
     * Stops the recording, pulls video from device to local, deletes from device,
     * and returns the relative local path of the saved video.
     *
     * @param videoName base name for the video file (no extension)
     * @return relative path to saved video for embedding in reports
     * @throws IOException if adb commands fail
     * @throws InterruptedException if thread sleep or process wait is interrupted
     */
    public static String stopRecording(String videoName) throws IOException, InterruptedException {
        if (recordingProcess != null) {
            // Stop recording by killing the process
            recordingProcess.destroy();
            Thread.sleep(2000); // Wait to finalize the video file on device
            System.out.println("Screen recording stopped.");
        } else {
            System.out.println("Recording process was not started.");
        }

        // Format timestamp for filename
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filename = videoName + "_" + timeStamp + ".mp4";

        // Ensure videos directory exists
        File videosDir = new File(System.getProperty("user.dir"), "reports/videos");
        if (!videosDir.exists()) {
            boolean created = videosDir.mkdirs();
            if (!created) {
                System.err.println("Failed to create videos directory: " + videosDir.getAbsolutePath());
            }
        }

        // Full local path where video will be saved
        String localVideoPath = new File(videosDir, filename).getAbsolutePath();

        // Pull video file from device
        Process pullProcess = new ProcessBuilder("adb", "pull", DEVICE_VIDEO_PATH, localVideoPath).start();
        int pullExitCode = pullProcess.waitFor();
        if (pullExitCode != 0) {
            throw new IOException("Failed to pull video from device. adb pull exit code: " + pullExitCode);
        }

        System.out.println("Video pulled to: " + localVideoPath);

        // Delete the video file from the device
        Process rmProcess = new ProcessBuilder("adb", "shell", "rm", DEVICE_VIDEO_PATH).start();
        int rmExitCode = rmProcess.waitFor();
        if (rmExitCode != 0) {
            System.err.println("Warning: Failed to delete video from device after pull.");
        }

        // Return relative path for report embedding (relative to project root)
        return "videos/" + filename;
    }
}
