package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C1841f implements com.google.firebase.crashlytics.internal.common.J {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f22062a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22063b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22064c;

    C1841f(java.lang.String str, java.lang.String str2, byte[] bArr) {
        this.f22063b = str;
        this.f22064c = str2;
        this.f22062a = bArr;
    }

    private byte[] d() {
        if (e()) {
            return null;
        }
        try {
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            try {
                java.util.zip.GZIPOutputStream gZIPOutputStream = new java.util.zip.GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f22062a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    private boolean e() {
        byte[] bArr = this.f22062a;
        return bArr == null || bArr.length == 0;
    }

    @Override // com.google.firebase.crashlytics.internal.common.J
    public java.lang.String a() {
        return this.f22064c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.J
    public java.io.InputStream b() {
        if (e()) {
            return null;
        }
        return new java.io.ByteArrayInputStream(this.f22062a);
    }

    @Override // com.google.firebase.crashlytics.internal.common.J
    public x5.F.d.b c() {
        byte[] d9 = d();
        if (d9 == null) {
            return null;
        }
        return x5.F.d.b.a().b(d9).c(this.f22063b).a();
    }
}
