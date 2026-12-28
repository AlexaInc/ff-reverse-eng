package M2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final Z7.x f2451a = Z7.x.g("application/octet-stream");

    public interface a {
        void a(java.lang.String str);

        void b(java.lang.String str);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicBoolean f2452a = new java.util.concurrent.atomic.AtomicBoolean(false);

        /* renamed from: b, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicBoolean f2453b = new java.util.concurrent.atomic.AtomicBoolean(false);

        /* renamed from: c, reason: collision with root package name */
        private volatile Z7.InterfaceC0742e f2454c;

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            this.f2453b.set(true);
            this.f2454c = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(Z7.InterfaceC0742e interfaceC0742e) {
            this.f2454c = interfaceC0742e;
            if (this.f2452a.get()) {
                interfaceC0742e.cancel();
            }
        }

        public boolean c() {
            if (!this.f2452a.compareAndSet(false, true)) {
                return false;
            }
            Z7.InterfaceC0742e interfaceC0742e = this.f2454c;
            if (interfaceC0742e != null) {
                interfaceC0742e.cancel();
            }
            return true;
        }

        public boolean d() {
            return this.f2452a.get();
        }

        public boolean e() {
            return this.f2453b.get();
        }
    }

    public static /* synthetic */ void a(java.io.File file, java.util.List list, M2.r.b bVar, java.lang.String str, java.lang.String str2, M2.r.a aVar) {
        java.lang.String g9;
        java.lang.String str3;
        java.lang.String str4 = null;
        try {
            if (file == null) {
                g9 = "no zipFile found";
            } else {
                if (list != null) {
                    try {
                        if (!list.isEmpty()) {
                            f(bVar);
                            j(list, file, bVar);
                            f(bVar);
                            Z7.InterfaceC0742e a9 = N2.e.d().a(new Z7.B.a().l(str + "/PcmDumpUpload").e("Authorization", "bearer " + str2).h(new Z7.y.a().e(Z7.y.f6399l).a("file", file.getName(), Z7.C.e(file, f2451a)).d()).b());
                            bVar.g(a9);
                            Z7.D i9 = a9.i();
                            try {
                                f(bVar);
                                if (i9.m()) {
                                    str4 = i9.a() != null ? i9.a().i() : "";
                                    str3 = null;
                                } else {
                                    str3 = "HTTP " + i9.e();
                                }
                                i9.close();
                                g9 = str3;
                            } catch (java.lang.Throwable th) {
                                if (i9 != null) {
                                    try {
                                        i9.close();
                                    } catch (java.lang.Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (java.lang.Exception e9) {
                        g9 = g(bVar, e9);
                    }
                }
                g9 = "no pcmDumpFiles found";
            }
            if (aVar != null) {
                if (str4 != null) {
                    aVar.b(str4);
                    return;
                }
                if (g9 == null) {
                    g9 = "PCM dump upload failed";
                }
                aVar.a(g9);
            }
        } finally {
            bVar.f();
        }
    }

    public static /* synthetic */ void b(java.io.File file, M2.r.a aVar, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.String absolutePath;
        if (file != null) {
            try {
                absolutePath = file.getAbsolutePath();
            } catch (java.lang.Exception e9) {
                O8.a.b("File upload failed: %s", e(e9));
                d(aVar, e9.getMessage() != null ? e9.getMessage() : "file upload failed");
                return;
            }
        } else {
            absolutePath = "null";
        }
        O8.a.a("Latest .opus file: %s", absolutePath);
        if (file != null && file.exists() && file.isFile()) {
            Z7.C e10 = Z7.C.e(file, f2451a);
            Z7.D c9 = N2.e.c(new Z7.B.a().l(str2 + "/ReportedUpload").e("Authorization", "bearer " + str3).h(new Z7.y.a().e(Z7.y.f6399l).a("file", str + ".opus", e10).d()).b());
            try {
                if (c9.m()) {
                    java.lang.String i9 = c9.a() != null ? c9.a().i() : "";
                    if (aVar != null) {
                        aVar.b(i9);
                    }
                } else {
                    d(aVar, "HTTP " + c9.e());
                }
                c9.close();
                return;
            } finally {
            }
        }
        d(aVar, "no .opus file found");
    }

    private static boolean c(java.io.File file, byte[] bArr) {
        if (file.length() == 0) {
            return true;
        }
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(new java.io.FileInputStream(file));
        while (true) {
            try {
                int read = bufferedInputStream.read(bArr);
                if (read <= 0) {
                    bufferedInputStream.close();
                    return true;
                }
                for (int i9 = 0; i9 < read; i9++) {
                    if (bArr[i9] != 0) {
                        bufferedInputStream.close();
                        return false;
                    }
                }
            } catch (java.lang.Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static void d(M2.r.a aVar, java.lang.String str) {
        if (aVar != null) {
            aVar.a(str);
        }
    }

    private static java.lang.String e(java.lang.Exception exc) {
        java.lang.String message = exc.getMessage();
        if (message == null) {
            return exc.getClass().getSimpleName();
        }
        return exc.getClass().getSimpleName() + ": " + P2.f.q(message);
    }

    private static void f(M2.r.b bVar) {
        if ((bVar != null && bVar.d()) || java.lang.Thread.currentThread().isInterrupted()) {
            throw new java.io.IOException("PCM dump upload cancelled");
        }
    }

    private static java.lang.String g(M2.r.b bVar, java.lang.Exception exc) {
        return (bVar == null || !bVar.d()) ? exc.getMessage() != null ? exc.getMessage() : "PCM dump upload failed" : "PCM dump upload cancelled";
    }

    public static M2.r.b h(final java.lang.String str, final java.lang.String str2, final java.util.List list, final java.io.File file, final M2.r.a aVar) {
        final M2.r.b bVar = new M2.r.b();
        P2.o.g(new java.lang.Runnable() { // from class: M2.p
            @Override // java.lang.Runnable
            public final void run() {
                M2.r.a(file, list, bVar, str2, str, aVar);
            }
        });
        return bVar;
    }

    public static void i(final java.lang.String str, final java.lang.String str2, final java.lang.String str3, final java.io.File file, final M2.r.a aVar) {
        P2.o.g(new java.lang.Runnable() { // from class: M2.q
            @Override // java.lang.Runnable
            public final void run() {
                M2.r.b(file, aVar, str3, str2, str);
            }
        });
    }

    private static void j(java.util.List list, java.io.File file, M2.r.b bVar) {
        if (file.exists()) {
            file.delete();
        }
        byte[] bArr = new byte[8192];
        java.util.zip.ZipOutputStream zipOutputStream = new java.util.zip.ZipOutputStream(new java.io.BufferedOutputStream(new java.io.FileOutputStream(file)));
        try {
            zipOutputStream.setLevel(9);
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                java.io.File file2 = (java.io.File) it.next();
                f(bVar);
                if (file2 != null && file2.exists() && file2.isFile()) {
                    zipOutputStream.putNextEntry(new java.util.zip.ZipEntry(file2.getName()));
                    if (c(file2, bArr)) {
                        O8.a.a("PcmDumpFiles store empty entry for all-zero file: %s", file2.getName());
                    } else {
                        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(new java.io.FileInputStream(file2));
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
        } catch (java.lang.Throwable th) {
            try {
                zipOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
