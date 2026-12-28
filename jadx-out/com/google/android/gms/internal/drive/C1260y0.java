package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.y0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C1260y0 extends com.google.android.gms.internal.drive.AbstractC1257x0 {

    /* renamed from: e, reason: collision with root package name */
    protected final byte[] f17144e;

    C1260y0(byte[] bArr) {
        bArr.getClass();
        this.f17144e = bArr;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    protected final int c(int i9, int i10, int i11) {
        return com.google.android.gms.internal.drive.U0.b(i9, this.f17144e, r(), i11);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    public final com.google.android.gms.internal.drive.AbstractC1234p0 d(int i9, int i10) {
        int h9 = com.google.android.gms.internal.drive.AbstractC1234p0.h(0, i10, size());
        return h9 == 0 ? com.google.android.gms.internal.drive.AbstractC1234p0.f17112b : new com.google.android.gms.internal.drive.C1248u0(this.f17144e, r(), h9);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    protected final java.lang.String e(java.nio.charset.Charset charset) {
        return new java.lang.String(this.f17144e, r(), size(), charset);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.drive.AbstractC1234p0) || size() != ((com.google.android.gms.internal.drive.AbstractC1234p0) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.drive.C1260y0)) {
            return obj.equals(this);
        }
        com.google.android.gms.internal.drive.C1260y0 c1260y0 = (com.google.android.gms.internal.drive.C1260y0) obj;
        int l9 = l();
        int l10 = c1260y0.l();
        if (l9 == 0 || l10 == 0 || l9 == l10) {
            return q(c1260y0, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    final void f(com.google.android.gms.internal.drive.AbstractC1231o0 abstractC1231o0) {
        abstractC1231o0.a(this.f17144e, r(), size());
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    public final boolean k() {
        int r9 = r();
        return com.google.android.gms.internal.drive.c2.h(this.f17144e, r9, size() + r9);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    public byte n(int i9) {
        return this.f17144e[i9];
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    byte p(int i9) {
        return this.f17144e[i9];
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1257x0
    final boolean q(com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0, int i9, int i10) {
        if (i10 > abstractC1234p0.size()) {
            int size = size();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i10);
            sb.append(size);
            throw new java.lang.IllegalArgumentException(sb.toString());
        }
        if (i10 > abstractC1234p0.size()) {
            int size2 = abstractC1234p0.size();
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i10);
            sb2.append(", ");
            sb2.append(size2);
            throw new java.lang.IllegalArgumentException(sb2.toString());
        }
        if (!(abstractC1234p0 instanceof com.google.android.gms.internal.drive.C1260y0)) {
            return abstractC1234p0.d(0, i10).equals(d(0, i10));
        }
        com.google.android.gms.internal.drive.C1260y0 c1260y0 = (com.google.android.gms.internal.drive.C1260y0) abstractC1234p0;
        byte[] bArr = this.f17144e;
        byte[] bArr2 = c1260y0.f17144e;
        int r9 = r() + i10;
        int r10 = r();
        int r11 = c1260y0.r();
        while (r10 < r9) {
            if (bArr[r10] != bArr2[r11]) {
                return false;
            }
            r10++;
            r11++;
        }
        return true;
    }

    protected int r() {
        return 0;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1234p0
    public int size() {
        return this.f17144e.length;
    }
}
