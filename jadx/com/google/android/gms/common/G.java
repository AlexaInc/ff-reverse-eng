package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class G extends D {

    /* renamed from: i, reason: collision with root package name */
    private static final WeakReference f12653i = new WeakReference(null);

    /* renamed from: h, reason: collision with root package name */
    private WeakReference f12654h;

    G(byte[] bArr) {
        super(bArr);
        this.f12654h = f12653i;
    }

    protected abstract byte[] N1();

    @Override // com.google.android.gms.common.D
    final byte[] k() {
        byte[] bArr;
        synchronized (this) {
            try {
                bArr = (byte[]) this.f12654h.get();
                if (bArr == null) {
                    bArr = N1();
                    this.f12654h = new WeakReference(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }
}
