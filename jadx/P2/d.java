package P2;

import O8.a;
import android.content.Context;
import com.garena.android.vodka.model.VodkaConst;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d extends a.c {

    /* renamed from: i, reason: collision with root package name */
    private static final ThreadLocal f1931i = new a();

    /* renamed from: c, reason: collision with root package name */
    private final Context f1933c;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f1934d;

    /* renamed from: f, reason: collision with root package name */
    private final Thread f1936f;

    /* renamed from: b, reason: collision with root package name */
    private final String f1932b = VodkaConst.TAG;

    /* renamed from: e, reason: collision with root package name */
    private final BlockingQueue f1935e = new ArrayBlockingQueue(2048);

    /* renamed from: g, reason: collision with root package name */
    private volatile int f1937g = 20971520;

    /* renamed from: h, reason: collision with root package name */
    private volatile String f1938h = "vodka_sdk";

    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.J();
        }
    }

    public static class c extends a.b {

        /* renamed from: c, reason: collision with root package name */
        private volatile int f1940c;

        public c(int i5) {
            this.f1940c = i5;
        }

        protected boolean k(String str, int i5) {
            return i5 >= this.f1940c;
        }

        protected void l(int i5, String str, String str2, Throwable th) {
            if (i5 >= this.f1940c) {
                super.l(i5, str, str2, th);
            }
        }
    }

    /* renamed from: P2.d$d, reason: collision with other inner class name */
    private static final class C0037d extends a.b {

        /* renamed from: c, reason: collision with root package name */
        private static final C0037d f1941c = new C0037d();

        private C0037d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void t(String str, String str2, Throwable th) {
            f1941c.l(6, str, str2, th);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void u(String str, String str2) {
            f1941c.l(5, str, str2, (Throwable) null);
        }
    }

    public d(Context context, int i5) {
        Context applicationContext = context.getApplicationContext();
        this.f1933c = applicationContext != null ? applicationContext : context;
        this.f1934d = i5;
        Thread thread = new Thread(new b(), "VodkaFileLog");
        this.f1936f = thread;
        thread.setDaemon(true);
        thread.start();
    }

    private String A() {
        return this.f1938h + ".log";
    }

    private int B() {
        if (this.f1937g > 0) {
            return this.f1937g;
        }
        return 20971520;
    }

    static String C(String str) {
        if (str == null) {
            return "vodka_sdk";
        }
        String trim = str.trim();
        if (trim.toLowerCase(Locale.US).endsWith(".log")) {
            trim = trim.substring(0, trim.length() - 4);
        }
        if (trim.isEmpty()) {
            return "vodka_sdk";
        }
        String replaceAll = trim.replaceAll("[^A-Za-z0-9._-]", "_");
        while (replaceAll.startsWith(".")) {
            replaceAll = replaceAll.substring(1);
        }
        while (replaceAll.endsWith(".")) {
            replaceAll = replaceAll.substring(0, replaceAll.length() - 1);
        }
        return replaceAll.isEmpty() ? "vodka_sdk" : replaceAll;
    }

    private BufferedWriter D() {
        try {
            r();
            File z5 = z();
            File parentFile = z5.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(z5, true), StandardCharsets.UTF_8));
        } catch (Exception e5) {
            C0037d.t(VodkaConst.TAG, "Failed to open log file", e5);
            return null;
        }
    }

    private String E(int i5) {
        switch (i5) {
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
        File z5 = z();
        File w5 = w();
        if (w5.exists() && !w5.delete()) {
            C0037d.u(VodkaConst.TAG, "Failed to delete backup log file");
        }
        if (!z5.exists() || z5.renameTo(w5)) {
            return;
        }
        C0037d.u(VodkaConst.TAG, "Failed to rotate log file");
        z5.delete();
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

    private String f(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private void r() {
        File[] listFiles = y().listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            String name = file.getName();
            if (!A().equals(name) && !x().equals(name) && (name.startsWith("vodka_sdk_log_") || name.equals("vodka_sdk.log.0") || name.startsWith("vodka_sdk.log."))) {
                file.delete();
            }
        }
    }

    private void t(BufferedWriter bufferedWriter) {
        if (bufferedWriter == null) {
            return;
        }
        try {
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException e5) {
            C0037d.t(VodkaConst.TAG, "Failed to close log file", e5);
        }
    }

    private void u(String str) {
        while (!this.f1935e.offer(str)) {
            this.f1935e.poll();
        }
    }

    private void v(String str) {
        if (this.f1935e.offer(str)) {
            return;
        }
        this.f1935e.poll();
        this.f1935e.offer(str);
    }

    private String x() {
        return this.f1938h + ".log.1";
    }

    private File y() {
        File externalFilesDir = this.f1933c.getExternalFilesDir(null);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            externalFilesDir = this.f1933c.getFilesDir();
        }
        File file = new File(externalFilesDir, "VodkaLogs");
        return (file.exists() || file.mkdirs()) ? file : externalFilesDir;
    }

    public void G(int i5) {
        this.f1934d = i5;
    }

    public void H(String str) {
        String C5 = C(str);
        if (C5.equals(this.f1938h)) {
            return;
        }
        this.f1938h = C5;
        u("\u0000VODKA_FILE_LOG_CLOSE\u0000");
    }

    public void I(int i5) {
        if (i5 <= 0) {
            C0037d.u(VodkaConst.TAG, "Invalid max log file MB, fallback to default");
            this.f1937g = 20971520;
        } else {
            if (i5 > 2047) {
                C0037d.u(VodkaConst.TAG, "Max log file MB is too large, clamp to supported max");
                i5 = 2047;
            }
            this.f1937g = i5 * 1048576;
        }
    }

    protected boolean k(String str, int i5) {
        return i5 >= this.f1934d;
    }

    protected void l(int i5, String str, String str2, Throwable th) {
        if (i5 < this.f1934d) {
            return;
        }
        if (str == null) {
            str = VodkaConst.TAG;
        }
        String format = ((SimpleDateFormat) f1931i.get()).format(new Date());
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(format);
        sb.append("][");
        sb.append(E(i5));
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

    File w() {
        return new File(y(), x());
    }

    File z() {
        return new File(y(), A());
    }
}
