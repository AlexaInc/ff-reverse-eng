package M2;

import Z7.B;
import Z7.y;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final Z7.x f1403a = Z7.x.g("application/octet-stream");

    public interface a {
        void a(String str);

        void b(String str);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f1404a = new AtomicBoolean(false);

        /* renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f1405b = new AtomicBoolean(false);

        /* renamed from: c, reason: collision with root package name */
        private volatile Z7.e f1406c;

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            this.f1405b.set(true);
            this.f1406c = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(Z7.e eVar) {
            this.f1406c = eVar;
            if (this.f1404a.get()) {
                eVar.cancel();
            }
        }

        public boolean c() {
            if (!this.f1404a.compareAndSet(false, true)) {
                return false;
            }
            Z7.e eVar = this.f1406c;
            if (eVar != null) {
                eVar.cancel();
            }
            return true;
        }

        public boolean d() {
            return this.f1404a.get();
        }

        public boolean e() {
            return this.f1405b.get();
        }
    }

    public static /* synthetic */ void a(File file, List list, b bVar, String str, String str2, a aVar) {
        String g5;
        String str3;
        String str4 = null;
        try {
            if (file == null) {
                g5 = "no zipFile found";
            } else {
                if (list != null) {
                    try {
                        if (!list.isEmpty()) {
                            f(bVar);
                            j(list, file, bVar);
                            f(bVar);
                            Z7.e a5 = N2.e.d().a(new B.a().l(str + "/PcmDumpUpload").e("Authorization", "bearer " + str2).h(new y.a().e(Z7.y.l).a("file", file.getName(), Z7.C.e(file, f1403a)).d()).b());
                            bVar.g(a5);
                            Z7.D i5 = a5.i();
                            try {
                                f(bVar);
                                if (i5.m()) {
                                    str4 = i5.a() != null ? i5.a().i() : "";
                                    str3 = null;
                                } else {
                                    str3 = "HTTP " + i5.e();
                                }
                                i5.close();
                                g5 = str3;
                            } catch (Throwable th) {
                                if (i5 != null) {
                                    try {
                                        i5.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e5) {
                        g5 = g(bVar, e5);
                    }
                }
                g5 = "no pcmDumpFiles found";
            }
            if (aVar != null) {
                if (str4 != null) {
                    aVar.b(str4);
                    return;
                }
                if (g5 == null) {
                    g5 = "PCM dump upload failed";
                }
                aVar.a(g5);
            }
        } finally {
            bVar.f();
        }
    }

    public static /* synthetic */ void b(File file, a aVar, String str, String str2, String str3) {
        String absolutePath;
        if (file != null) {
            try {
                absolutePath = file.getAbsolutePath();
            } catch (Exception e5) {
                O8.a.b("File upload failed: %s", new Object[]{e(e5)});
                d(aVar, e5.getMessage() != null ? e5.getMessage() : "file upload failed");
                return;
            }
        } else {
            absolutePath = "null";
        }
        O8.a.a("Latest .opus file: %s", new Object[]{absolutePath});
        if (file != null && file.exists() && file.isFile()) {
            Z7.C e6 = Z7.C.e(file, f1403a);
            Z7.D c5 = N2.e.c(new B.a().l(str2 + "/ReportedUpload").e("Authorization", "bearer " + str3).h(new y.a().e(Z7.y.l).a("file", str + ".opus", e6).d()).b());
            try {
                if (c5.m()) {
                    String i5 = c5.a() != null ? c5.a().i() : "";
                    if (aVar != null) {
                        aVar.b(i5);
                    }
                } else {
                    d(aVar, "HTTP " + c5.e());
                }
                c5.close();
                return;
            } finally {
            }
        }
        d(aVar, "no .opus file found");
    }

    private static boolean c(File file, byte[] bArr) {
        if (file.length() == 0) {
            return true;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        while (true) {
            try {
                int read = bufferedInputStream.read(bArr);
                if (read <= 0) {
                    bufferedInputStream.close();
                    return true;
                }
                for (int i5 = 0; i5 < read; i5++) {
                    if (bArr[i5] != 0) {
                        bufferedInputStream.close();
                        return false;
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static void d(a aVar, String str) {
        if (aVar != null) {
            aVar.a(str);
        }
    }

    private static String e(Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            return exc.getClass().getSimpleName();
        }
        return exc.getClass().getSimpleName() + ": " + P2.f.q(message);
    }

    private static void f(b bVar) {
        if ((bVar != null && bVar.d()) || Thread.currentThread().isInterrupted()) {
            throw new IOException("PCM dump upload cancelled");
        }
    }

    private static String g(b bVar, Exception exc) {
        return (bVar == null || !bVar.d()) ? exc.getMessage() != null ? exc.getMessage() : "PCM dump upload failed" : "PCM dump upload cancelled";
    }

    public static b h(final String str, final String str2, final List list, final File file, final a aVar) {
        final b bVar = new b();
        P2.o.g(new Runnable() { // from class: M2.p
            @Override // java.lang.Runnable
            public final void run() {
                r.a(file, list, bVar, str2, str, aVar);
            }
        });
        return bVar;
    }

    public static void i(final String str, final String str2, final String str3, final File file, final a aVar) {
        P2.o.g(new Runnable() { // from class: M2.q
            @Override // java.lang.Runnable
            public final void run() {
                r.b(file, aVar, str3, str2, str);
            }
        });
    }

    private static void j(List list, File file, b bVar) {
        if (file.exists()) {
            file.delete();
        }
        byte[] bArr = new byte[8192];
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
        try {
            zipOutputStream.setLevel(9);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                File file2 = (File) it.next();
                f(bVar);
                if (file2 != null && file2.exists() && file2.isFile()) {
                    zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                    if (c(file2, bArr)) {
                        O8.a.a("PcmDumpFiles store empty entry for all-zero file: %s", new Object[]{file2.getName()});
                    } else {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                        while (true) {
                            try {
                                int read = bufferedInputStream.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                f(bVar);
                                zipOutputStream.write(bArr, 0, read);
                            } finally {
                            }
                        }
                        bufferedInputStream.close();
                    }
                    zipOutputStream.closeEntry();
                }
            }
            zipOutputStream.close();
        } catch (Throwable th) {
            try {
                zipOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
