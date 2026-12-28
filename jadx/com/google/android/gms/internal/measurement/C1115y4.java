package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1115y4 extends C4 {

    /* renamed from: d, reason: collision with root package name */
    private final int f14941d;

    C1115y4(byte[] bArr, int i5, int i6) {
        super(bArr);
        E4.h(0, i6, bArr.length);
        this.f14941d = i6;
    }

    @Override // com.google.android.gms.internal.measurement.C4, com.google.android.gms.internal.measurement.E4
    public final byte b(int i5) {
        int i6 = this.f14941d;
        if (((i6 - (i5 + 1)) | i5) >= 0) {
            return this.f14246c[i5];
        }
        if (i5 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i5);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i5 + ", " + i6);
    }

    @Override // com.google.android.gms.internal.measurement.C4, com.google.android.gms.internal.measurement.E4
    final byte c(int i5) {
        return this.f14246c[i5];
    }

    @Override // com.google.android.gms.internal.measurement.C4, com.google.android.gms.internal.measurement.E4
    public final int d() {
        return this.f14941d;
    }

    @Override // com.google.android.gms.internal.measurement.C4
    protected final int l() {
        return 0;
    }
}
