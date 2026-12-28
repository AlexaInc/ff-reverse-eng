package p7;

/* renamed from: p7.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3124c {

    /* renamed from: a, reason: collision with root package name */
    static java.lang.String[] f30172a = {"SAMSUNG", "QUALCOMM", "INC", "TECHNOLOGIES", "MEDIATEK", "HISILICON", "SNAPDRAGON"};

    /* renamed from: p7.c$a */
    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.app.Activity f30173a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.content.Intent f30174b;

        a(android.app.Activity activity, android.content.Intent intent) {
            this.f30173a = activity;
            this.f30174b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f30173a.startActivity(android.content.Intent.createChooser(this.f30174b, "Share via"));
        }
    }

    public static android.util.Size a(android.content.Context context) {
        android.graphics.Point l9 = l(context);
        return new android.util.Size(300, (l9.y * 300) / l9.x);
    }

    public static java.lang.String b(java.lang.String str) {
        java.lang.String upperCase = str.trim().toUpperCase();
        int length = f30172a.length;
        for (int i9 = 0; i9 < length; i9++) {
            upperCase = upperCase.replace(f30172a[i9], "");
        }
        return upperCase;
    }

    public static void c(java.io.File file, java.io.File file2) {
        try {
            file2.createNewFile();
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (java.io.IOException e9) {
            e9.printStackTrace();
        }
    }

    public static void d(android.content.Context context, java.io.File file) {
        java.lang.String absolutePath;
        android.content.ContentResolver contentResolver = context.getContentResolver();
        try {
            absolutePath = file.getCanonicalPath();
        } catch (java.io.IOException unused) {
            absolutePath = file.getAbsolutePath();
        }
        android.net.Uri contentUri = android.provider.MediaStore.Files.getContentUri("external");
        if (contentResolver.delete(contentUri, "_data=?", new java.lang.String[]{absolutePath}) == 0) {
            java.lang.String absolutePath2 = file.getAbsolutePath();
            if (absolutePath2.equals(absolutePath)) {
                return;
            }
            contentResolver.delete(contentUri, "_data=?", new java.lang.String[]{absolutePath2});
        }
    }

    public static android.content.pm.ApplicationInfo e(android.content.Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(k(context), 0);
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            e9.printStackTrace();
            android.util.Log.e("Helper", "Package name not found!");
            return null;
        }
    }

    public static java.lang.String f(android.content.Context context) {
        return context.getPackageManager().getApplicationLabel(e(context)).toString();
    }

    public static java.lang.String g() {
        try {
            java.lang.String str = android.os.Build.HARDWARE;
            if (n(str)) {
                return b(str);
            }
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.FileReader("/proc/cpuinfo"));
            while (true) {
                java.lang.String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return "";
                }
                java.lang.String[] split = readLine.split(":\\s+", 2);
                if (split != null && split.length >= 2 && split[0].contains("Hardware")) {
                    java.lang.String str2 = split[1];
                    java.lang.String[] split2 = readLine.split(",");
                    if (split2 != null && split2.length >= 2) {
                        java.lang.String str3 = split2[split.length - 1];
                        return n(str3) ? b(str3) : "";
                    }
                    return str2;
                }
            }
        } catch (java.io.IOException e9) {
            e9.printStackTrace();
            return "";
        }
    }

    public static int h(android.content.Context context) {
        android.view.Display defaultDisplay = ((android.view.WindowManager) context.getSystemService("window")).getDefaultDisplay();
        android.util.DisplayMetrics displayMetrics = new android.util.DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    public static java.lang.String i(android.content.Context context) {
        return k(context) + ".fileprovider";
    }

    public static int j(android.content.Context context) {
        android.view.Display defaultDisplay = ((android.view.WindowManager) context.getSystemService("window")).getDefaultDisplay();
        android.graphics.Point point = new android.graphics.Point();
        defaultDisplay.getSize(point);
        return point.x > point.y ? 2 : 1;
    }

    public static java.lang.String k(android.content.Context context) {
        return context.getPackageName();
    }

    public static android.graphics.Point l(android.content.Context context) {
        android.view.Display defaultDisplay = ((android.view.WindowManager) context.getSystemService("window")).getDefaultDisplay();
        android.graphics.Point point = new android.graphics.Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    public static java.lang.String m(android.content.Context context, boolean z9) {
        java.lang.StringBuilder sb;
        java.lang.String str;
        if (z9) {
            sb = new java.lang.StringBuilder();
            sb.append(android.os.Environment.getExternalStorageDirectory());
            sb.append("/");
            str = f(context);
        } else {
            sb = new java.lang.StringBuilder();
            sb.append(context.getFilesDir());
            str = "/ReplayKit";
        }
        sb.append(str);
        return sb.toString();
    }

    public static boolean n(java.lang.String str) {
        if (p(str)) {
            return false;
        }
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (java.lang.Character.isDigit(str.charAt(i9))) {
                return true;
            }
        }
        return false;
    }

    public static boolean o(android.content.Context context, java.lang.String... strArr) {
        int checkSelfPermission;
        if (android.os.Build.VERSION.SDK_INT < 23 || context == null || strArr == null) {
            return true;
        }
        for (java.lang.String str : strArr) {
            checkSelfPermission = context.checkSelfPermission(str);
            if (checkSelfPermission != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(java.lang.String str) {
        return str == null || str.equals("");
    }

    public static boolean q(android.content.Context context) {
        return j(context) == 2;
    }

    public static void r(java.lang.String str) {
        new java.io.File(str).getParentFile().mkdirs();
    }

    public static void s(android.content.Context context, java.lang.String str, java.lang.String str2, n7.c cVar) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(str);
        t(context, arrayList, str2, cVar);
    }

    public static void t(android.content.Context context, java.util.ArrayList arrayList, java.lang.String str, n7.c cVar) {
        o7.FragmentC3052c.b(context, arrayList, cVar);
    }

    public static void u(android.content.Context context, java.lang.String str) {
        context.sendBroadcast(new android.content.Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", android.net.Uri.fromFile(new java.io.File(str))));
    }

    public static void v(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.io.File file = new java.io.File(str);
        if (file.exists()) {
            android.content.Intent intent = new android.content.Intent("android.intent.action.SEND");
            intent.setType("video/mp4");
            if (str2 != null) {
                intent.putExtra("android.intent.extra.TEXT", str2);
            }
            if (str3 != null) {
                intent.putExtra("android.intent.extra.SUBJECT", str3);
            }
            android.net.Uri uriForFile = androidx.core.content.d.getUriForFile(context, i(context), file);
            intent.addFlags(3);
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            android.app.Activity activity = (android.app.Activity) context;
            activity.runOnUiThread(new p7.AbstractC3124c.a(activity, intent));
        }
    }
}
