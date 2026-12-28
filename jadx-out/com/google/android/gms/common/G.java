package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class G extends com.google.android.gms.common.D {

    /* renamed from: i, reason: collision with root package name */
    private static final java.lang.ref.WeakReference f15736i = new java.lang.ref.WeakReference(null);

    /* renamed from: h, reason: collision with root package name */
    private java.lang.ref.WeakReference f15737h;

    G(byte[] bArr) {
        super(bArr);
        this.f15737h = f15736i;
    }

    protected abstract byte[] N1();

    @Override // com.google.android.gms.common.D
    final byte[] k() {
        byte[] bArr;
        synchronized (this) {
            try {
                bArr = (byte[]) this.f15737h.get();
                if (bArr == null) {
                    bArr = N1();
                    this.f15737h = new java.lang.ref.WeakReference(bArr);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return bArr;
    }
}
