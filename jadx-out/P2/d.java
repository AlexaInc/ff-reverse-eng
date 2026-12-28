package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d extends O8.a.c {

    /* renamed from: i, reason: collision with root package name */
    private static final java.lang.ThreadLocal f3319i = new P2.d.a();

    /* renamed from: c, reason: collision with root package name */
    private final android.content.Context f3321c;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f3322d;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.Thread f3324f;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f3320b = com.garena.android.vodka.model.VodkaConst.TAG;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.concurrent.BlockingQueue f3323e = new java.util.concurrent.ArrayBlockingQueue(2048);

    /* renamed from: g, reason: collision with root package name */
    private volatile int f3325g = 20971520;

    /* renamed from: h, reason: collision with root package name */
    private volatile java.lang.String f3326h = "vodka_sdk";

    class a extends java.lang.ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.text.SimpleDateFormat initialValue() {
            return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", java.util.Locale.getDefault());
        }
    }

    class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            P2.d.this.J();
        }
    }

    public static class c extends O8.a.b {

        /* renamed from: c, reason: collision with root package name */
        private volatile int f3328c;

        public c(int i9) {
            this.f3328c = i9;
        }

        @Override // O8.a.c
        protected boolean k(java.lang.String str, int i9) {
            return i9 >= this.f3328c;
        }

        @Override // O8.a.b, O8.a.c
        protected void l(int i9, java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            if (i9 >= this.f3328c) {
                super.l(i9, str, str2, th);
            }
        }
    }

    /* renamed from: P2.d$d, reason: collision with other inner class name */
    private static final class C0060d extends O8.a.b {

        /* renamed from: c, reason: collision with root package name */
        private static final P2.d.C0060d f3329c = new P2.d.C0060d();

        private C0060d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void t(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            f3329c.l(6, str, str2, th);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void u(java.lang.String str, java.lang.String str2) {
            f3329c.l(5, str, str2, null);
        }
    }

    public d(android.content.Context context, int i9) {
        android.content.Context applicationContext = context.getApplicationContext();
        this.f3321c = applicationContext != null ? applicationContext : context;
        this.f3322d = i9;
        java.lang.Thread thread = new java.lang.Thread(new P2.d.b(), "VodkaFileLog");
        this.f3324f = thread;
        thread.setDaemon(true);
        thread.start();
    }

    private java.lang.String A() {
        return this.f3326h + ".log";
    }

    private int B() {
        if (this.f3325g > 0) {
            return this.f3325g;
        }
        return 20971520;
    }

    static java.lang.String C(java.lang.String str) {
        if (str == null) {
            return "vodka_sdk";
        }
        java.lang.String trim = str.trim();
        if (trim.toLowerCase(java.util.Locale.US).endsWith(".log")) {
            trim = trim.substring(0, trim.length() - 4);
        }
        if (trim.isEmpty()) {
            return "vodka_sdk";
        }
        java.lang.String replaceAll = trim.replaceAll("[^A-Za-z0-9._-]", "_");
        while (replaceAll.startsWith(".")) {
            replaceAll = replaceAll.substring(1);
        }
        while (replaceAll.endsWith(".")) {
            replaceAll = replaceAll.substring(0, replaceAll.length() - 1);
        }
        return replaceAll.isEmpty() ? "vodka_sdk" : replaceAll;
    }

    private java.io.BufferedWriter D() {
        try {
            r();
            java.io.File z9 = z();
            java.io.File parentFile = z9.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            return new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(z9, true), java.nio.charset.StandardCharsets.UTF_8));
        } catch (java.lang.Exception e9) {
            P2.d.C0060d.t(com.garena.android.vodka.model.VodkaConst.TAG, "Failed to open log file", e9);
            return null;
        }
    }

    private java.lang.String E(int i9) {
        switch (i9) {
            case 2:
                return "VERBOSE";
            case 3:
                return "DEBUG";
            case 4:
                return "INFO";
            case 5:
                return "WARN";
            case 6:
                return "ERROR";
            case 7:
                return "ASSERT";
            default:
                return "UNKNOWN";
        }
    }

    private void F() {
        java.io.File z9 = z();
        java.io.File w9 = w();
        if (w9.exists() && !w9.delete()) {
            P2.d.C0060d.u(com.garena.android.vodka.model.VodkaConst.TAG, "Failed to delete backup log file");
        }
        if (!z9.exists() || z9.renameTo(w9)) {
            return;
        }
        P2.d.C0060d.u(com.garena.android.vodka.model.VodkaConst.TAG, "Failed to rotate log file");
        z9.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(7:2|(4:3|4|(2:84|(3:88|89|90))(6:6|7|(1:72)(9:9|10|(4:12|13|(5:51|52|53|54|55)(14:15|16|(3:18|19|(4:21|(3:26|27|28)|23|24))(1:50)|34|35|(9:37|(1:39)|40|(1:42)(1:45)|43|44|(0)|23|24)|46|40|(0)(0)|43|44|(0)|23|24)|25)|59|60|61|(2:67|68)|69|70)|31|32|33)|71)|73|74|75|77|33) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0058, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0141, code lost:
    
        java.lang.Thread.currentThread().interrupt();
        t(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0052, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0053, code lost:
    
        r19 = r2;
        r10 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef A[Catch: InterruptedException -> 0x0039, Exception -> 0x00de, TRY_LEAVE, TryCatch #0 {Exception -> 0x00de, blocks: (B:35:0x00c8, B:37:0x00cd, B:40:0x00e5, B:45:0x00ef, B:46:0x00e2, B:61:0x0115, B:65:0x0122, B:67:0x0128), top: B:34:0x00c8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.d.J():void");
    }

    private java.lang.String f(java.lang.Throwable th) {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        th.printStackTrace(new java.io.PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private void r() {
        java.io.File[] listFiles = y().listFiles();
        if (listFiles == null) {
            return;
        }
        for (java.io.File file : listFiles) {
            java.lang.String name = file.getName();
            if (!A().equals(name) && !x().equals(name) && (name.startsWith("vodka_sdk_log_") || name.equals("vodka_sdk.log.0") || name.startsWith("vodka_sdk.log."))) {
                file.delete();
            }
        }
    }

    private void t(java.io.BufferedWriter bufferedWriter) {
        if (bufferedWriter == null) {
            return;
        }
        try {
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (java.io.IOException e9) {
            P2.d.C0060d.t(com.garena.android.vodka.model.VodkaConst.TAG, "Failed to close log file", e9);
        }
    }

    private void u(java.lang.String str) {
        while (!this.f3323e.offer(str)) {
            this.f3323e.poll();
        }
    }

    private void v(java.lang.String str) {
        if (this.f3323e.offer(str)) {
            return;
        }
        this.f3323e.poll();
        this.f3323e.offer(str);
    }

    private java.lang.String x() {
        return this.f3326h + ".log.1";
    }

    private java.io.File y() {
        java.io.File externalFilesDir = this.f3321c.getExternalFilesDir(null);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            externalFilesDir = this.f3321c.getFilesDir();
        }
        java.io.File file = new java.io.File(externalFilesDir, "VodkaLogs");
        return (file.exists() || file.mkdirs()) ? file : externalFilesDir;
    }

    public void G(int i9) {
        this.f3322d = i9;
    }

    public void H(java.lang.String str) {
        java.lang.String C9 = C(str);
        if (C9.equals(this.f3326h)) {
            return;
        }
        this.f3326h = C9;
        u("\u0000VODKA_FILE_LOG_CLOSE\u0000");
    }

    public void I(int i9) {
        if (i9 <= 0) {
            P2.d.C0060d.u(com.garena.android.vodka.model.VodkaConst.TAG, "Invalid max log file MB, fallback to default");
            this.f3325g = 20971520;
        } else {
            if (i9 > 2047) {
                P2.d.C0060d.u(com.garena.android.vodka.model.VodkaConst.TAG, "Max log file MB is too large, clamp to supported max");
                i9 = 2047;
            }
            this.f3325g = i9 * protocommon.Common.EProtocol.ProtoSize.MAXUGCDEBUGPACKETSIZE_VALUE;
        }
    }

    @Override // O8.a.c
    protected boolean k(java.lang.String str, int i9) {
        return i9 >= this.f3322d;
    }

    @Override // O8.a.c
    protected void l(int i9, java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        if (i9 < this.f3322d) {
            return;
        }
        if (str == null) {
            str = com.garena.android.vodka.model.VodkaConst.TAG;
        }
        java.lang.String format = ((java.text.SimpleDateFormat) f3319i.get()).format(new java.util.Date());
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('[');
        sb.append(format);
        sb.append("][");
        sb.append(E(i9));
        sb.append("][");
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        if (th != null) {
            sb.append('\n');
            sb.append(f(th));
        }
        v(sb.toString());
    }

    public void s() {
        u("\u0000VODKA_FILE_LOG_CLOSE\u0000");
    }

    java.io.File w() {
        return new java.io.File(y(), x());
    }

    java.io.File z() {
        return new java.io.File(y(), A());
    }
}
