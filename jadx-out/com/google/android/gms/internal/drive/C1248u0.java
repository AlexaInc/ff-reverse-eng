package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.u0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1248u0 extends com.google.android.gms.internal.drive.C1260y0 {

    /* renamed from: f, reason: collision with root package name */
    private final int f17119f;

    /* renamed from: g, reason: collision with root package name */
    private final int f17120g;

    C1248u0(byte[] bArr, int i9, int i10) {
        super(bArr);
        com.google.android.gms.internal.drive.AbstractC1234p0.h(i9, i9 + i10, bArr.length);
        this.f17119f = i9;
        this.f17120g = i10;
    }

    @Override // com.google.android.gms.internal.drive.C1260y0, com.google.android.gms.internal.drive.AbstractC1234p0
    public final byte n(int i9) {
        int size = size();
        if (((size - (i9 + 1)) | i9) >= 0) {
            return this.f17144e[this.f17119f + i9];
        }
        if (i9 < 0) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i9);
            throw new java.lang.ArrayIndexOutOfBoundsException(sb.toString());
        }
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i9);
        sb2.append(", ");
        sb2.append(size);
        throw new java.lang.ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.drive.C1260y0, com.google.android.gms.internal.drive.AbstractC1234p0
    final byte p(int i9) {
        return this.f17144e[this.f17119f + i9];
    }

    @Override // com.google.android.gms.internal.drive.C1260y0
    protected final int r() {
        return this.f17119f;
    }

    @Override // com.google.android.gms.internal.drive.C1260y0, com.google.android.gms.internal.drive.AbstractC1234p0
    public final int size() {
        return this.f17120g;
    }
}
