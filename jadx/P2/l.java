package P2;

import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    public static String a() {
        return Build.VERSION.RELEASE;
    }

    public static String b() {
        return Build.SUPPORTED_ABIS[0];
    }

    public static String c() {
        String str;
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MODEL;
            return str;
        }
        String str2 = "Unavailable";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.startsWith("Hardware") && !readLine.startsWith("model name")) {
                }
                String[] split = readLine.split(":");
                if (split.length > 1) {
                    str2 = split[1].trim();
                    break;
                }
            }
            bufferedReader.close();
            return str2;
        } catch (Exception e5) {
            O8.a.c(e5, "Error reading CPU model from /proc/cpuinfo", new Object[0]);
            return str2;
        }
    }

    public static String d() {
        return String.format(Locale.getDefault(), "%s-%s-%s", Build.MANUFACTURER, Build.MODEL, Build.BOARD);
    }

    public static int e() {
        try {
            File[] listFiles = new File("/sys/devices/system/cpu/").listFiles(new a());
            return listFiles != null ? listFiles.length : Runtime.getRuntime().availableProcessors();
        } catch (Exception unused) {
            return Runtime.getRuntime().availableProcessors();
        }
    }

    public static String f() {
        return Build.MANUFACTURER;
    }

    public static String g() {
        return Build.MODEL;
    }

    public static String h() {
        return "Android";
    }

    public static int i() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"));
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String[] split = readLine.split("\\s+");
                    if (split.length >= 2) {
                        int parseLong = (int) (Long.parseLong(split[1]) / 1048576);
                        bufferedReader.close();
                        return parseLong;
                    }
                }
                bufferedReader.close();
                return 0;
            } finally {
            }
        } catch (Exception e5) {
            O8.a.i(e5, "Error reading total memory from /proc/meminfo", new Object[0]);
            return 0;
        }
    }
}
