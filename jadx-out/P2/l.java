package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l {

    class a implements java.io.FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(java.io.File file) {
            return java.util.regex.Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    public static java.lang.String a() {
        return android.os.Build.VERSION.RELEASE;
    }

    public static java.lang.String b() {
        return android.os.Build.SUPPORTED_ABIS[0];
    }

    public static java.lang.String c() {
        java.lang.String str;
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            str = android.os.Build.SOC_MODEL;
            return str;
        }
        java.lang.String str2 = "Unavailable";
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.FileReader("/proc/cpuinfo"));
            while (true) {
                java.lang.String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.startsWith("Hardware") && !readLine.startsWith("model name")) {
                }
                java.lang.String[] split = readLine.split(":");
                if (split.length > 1) {
                    str2 = split[1].trim();
                    break;
                }
            }
            bufferedReader.close();
            return str2;
        } catch (java.lang.Exception e9) {
            O8.a.c(e9, "Error reading CPU model from /proc/cpuinfo", new java.lang.Object[0]);
            return str2;
        }
    }

    public static java.lang.String d() {
        return java.lang.String.format(java.util.Locale.getDefault(), "%s-%s-%s", android.os.Build.MANUFACTURER, android.os.Build.MODEL, android.os.Build.BOARD);
    }

    public static int e() {
        try {
            java.io.File[] listFiles = new java.io.File("/sys/devices/system/cpu/").listFiles(new P2.l.a());
            return listFiles != null ? listFiles.length : java.lang.Runtime.getRuntime().availableProcessors();
        } catch (java.lang.Exception unused) {
            return java.lang.Runtime.getRuntime().availableProcessors();
        }
    }

    public static java.lang.String f() {
        return android.os.Build.MANUFACTURER;
    }

    public static java.lang.String g() {
        return android.os.Build.MODEL;
    }

    public static java.lang.String h() {
        return "Android";
    }

    public static int i() {
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.FileReader("/proc/meminfo"));
            try {
                java.lang.String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    java.lang.String[] split = readLine.split("\\s+");
                    if (split.length >= 2) {
                        int parseLong = (int) (java.lang.Long.parseLong(split[1]) / 1048576);
                        bufferedReader.close();
                        return parseLong;
                    }
                }
                bufferedReader.close();
                return 0;
            } finally {
            }
        } catch (java.lang.Exception e9) {
            O8.a.i(e9, "Error reading total memory from /proc/meminfo", new java.lang.Object[0]);
            return 0;
        }
    }
}
