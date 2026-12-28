package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1475y4 extends com.google.android.gms.internal.measurement.C4 {

    /* renamed from: d, reason: collision with root package name */
    private final int f18024d;

    C1475y4(byte[] bArr, int i9, int i10) {
        super(bArr);
        com.google.android.gms.internal.measurement.E4.h(0, i10, bArr.length);
        this.f18024d = i10;
    }

    @Override // com.google.android.gms.internal.measurement.C4, com.google.android.gms.internal.measurement.E4
    public final byte b(int i9) {
        int i10 = this.f18024d;
        if (((i10 - (i9 + 1)) | i9) >= 0) {
            return this.f17329c[i9];
        }
        if (i9 < 0) {
            throw new java.lang.ArrayIndexOutOfBoundsException("Index < 0: " + i9);
        }
        throw new java.lang.ArrayIndexOutOfBoundsException("Index > length: " + i9 + ", " + i10);
    }

    @Override // com.google.android.gms.internal.measurement.C4, com.google.android.gms.internal.measurement.E4
    final byte c(int i9) {
        return this.f17329c[i9];
    }

    @Override // com.google.android.gms.internal.measurement.C4, com.google.android.gms.internal.measurement.E4
    public final int d() {
        return this.f18024d;
    }

    @Override // com.google.android.gms.internal.measurement.C4
    protected final int l() {
        return 0;
    }
}
