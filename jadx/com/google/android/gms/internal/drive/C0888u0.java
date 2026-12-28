package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.u0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0888u0 extends C0900y0 {

    /* renamed from: f, reason: collision with root package name */
    private final int f14036f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14037g;

    C0888u0(byte[] bArr, int i5, int i6) {
        super(bArr);
        AbstractC0874p0.h(i5, i5 + i6, bArr.length);
        this.f14036f = i5;
        this.f14037g = i6;
    }

    @Override // com.google.android.gms.internal.drive.C0900y0, com.google.android.gms.internal.drive.AbstractC0874p0
    public final byte n(int i5) {
        int size = size();
        if (((size - (i5 + 1)) | i5) >= 0) {
            return this.f14061e[this.f14036f + i5];
        }
        if (i5 < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i5);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i5);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.drive.C0900y0, com.google.android.gms.internal.drive.AbstractC0874p0
    final byte p(int i5) {
        return this.f14061e[this.f14036f + i5];
    }

    @Override // com.google.android.gms.internal.drive.C0900y0
    protected final int r() {
        return this.f14036f;
    }

    @Override // com.google.android.gms.internal.drive.C0900y0, com.google.android.gms.internal.drive.AbstractC0874p0
    public final int size() {
        return this.f14037g;
    }
}
