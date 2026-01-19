import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.time.LocalDateTime;

public class SystemResourceMonitor {

    public static void main(String[] args) {

        System.out.println("📊 Java System Resource Monitor Started");
        System.out.println("Press Ctrl + C to stop\n");

        OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();

        while (true) {
            try {
                int processors = osBean.getAvailableProcessors();

                Runtime runtime = Runtime.getRuntime();
                long totalMemory = runtime.totalMemory() / (1024 * 1024);
                long freeMemory = runtime.freeMemory() / (1024 * 1024);
                long usedMemory = totalMemory - freeMemory;

                File disk = new File("/");
                long totalDisk = disk.getTotalSpace() / (1024 * 1024 * 1024);
                long freeDisk = disk.getFreeSpace() / (1024 * 1024 * 1024);
                long usedDisk = totalDisk - freeDisk;

                String log = LocalDateTime.now()
                        + " | CPU Cores: " + processors
                        + " | Used RAM: " + usedMemory + "MB"
                        + " | Used Disk: " + usedDisk + "GB";

                System.out.println(log);
                writeLog(log);

                Thread.sleep(5000);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void writeLog(String data) {
        try (FileWriter writer = new FileWriter("system_log.txt", true)) {
            writer.write(data + "\n");
        } catch (IOException e) {
            System.out.println("Error writing log");
        }
    }
}
