package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
class F implements com.google.firebase.crashlytics.internal.common.J {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.File f22021a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22022b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22023c;

    F(java.lang.String str, java.lang.String str2, java.io.File file) {
        this.f22022b = str;
        this.f22023c = str2;
        this.f22021a = file;
    }

    private byte[] d() {
        byte[] bArr = new byte[8192];
        try {
            java.io.InputStream b9 = b();
            try {
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                try {
                    java.util.zip.GZIPOutputStream gZIPOutputStream = new java.util.zip.GZIPOutputStream(byteArrayOutputStream);
                    if (b9 == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (b9 != null) {
                            b9.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int read = b9.read(bArr);
                            if (read <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                b9.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, read);
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.common.J
    public java.lang.String a() {
        return this.f22023c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.J
    public java.io.InputStream b() {
        if (this.f22021a.exists() && this.f22021a.isFile()) {
            try {
                return new java.io.FileInputStream(this.f22021a);
            } catch (java.io.FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.common.J
    public x5.F.d.b c() {
        byte[] d9 = d();
        if (d9 != null) {
            return x5.F.d.b.a().b(d9).c(this.f22022b).a();
        }
        return null;
    }
}
