package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.f1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1513f1 extends com.google.android.gms.internal.play_billing.C1528i1 {

    /* renamed from: d, reason: collision with root package name */
    private final int f18564d;

    C1513f1(byte[] bArr, int i9, int i10) {
        super(bArr);
        com.google.android.gms.internal.play_billing.AbstractC1538k1.h(0, i10, bArr.length);
        this.f18564d = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.C1528i1, com.google.android.gms.internal.play_billing.AbstractC1538k1
    public final byte b(int i9) {
        int i10 = this.f18564d;
        if (((i10 - (i9 + 1)) | i9) >= 0) {
            return this.f18577c[i9];
        }
        if (i9 < 0) {
            throw new java.lang.ArrayIndexOutOfBoundsException("Index < 0: " + i9);
        }
        throw new java.lang.ArrayIndexOutOfBoundsException("Index > length: " + i9 + ", " + i10);
    }

    @Override // com.google.android.gms.internal.play_billing.C1528i1, com.google.android.gms.internal.play_billing.AbstractC1538k1
    final byte c(int i9) {
        return this.f18577c[i9];
    }

    @Override // com.google.android.gms.internal.play_billing.C1528i1, com.google.android.gms.internal.play_billing.AbstractC1538k1
    public final int d() {
        return this.f18564d;
    }

    @Override // com.google.android.gms.internal.play_billing.C1528i1
    protected final int l() {
        return 0;
    }
}
