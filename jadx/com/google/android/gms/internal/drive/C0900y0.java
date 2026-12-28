package com.google.android.gms.internal.drive;

import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.drive.y0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0900y0 extends AbstractC0897x0 {

    /* renamed from: e, reason: collision with root package name */
    protected final byte[] f14061e;

    C0900y0(byte[] bArr) {
        bArr.getClass();
        this.f14061e = bArr;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    protected final int c(int i5, int i6, int i7) {
        return U0.b(i5, this.f14061e, r(), i7);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    public final AbstractC0874p0 d(int i5, int i6) {
        int h5 = AbstractC0874p0.h(0, i6, size());
        return h5 == 0 ? AbstractC0874p0.f14029b : new C0888u0(this.f14061e, r(), h5);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    protected final String e(Charset charset) {
        return new String(this.f14061e, r(), size(), charset);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0874p0) || size() != ((AbstractC0874p0) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0900y0)) {
            return obj.equals(this);
        }
        C0900y0 c0900y0 = (C0900y0) obj;
        int l5 = l();
        int l6 = c0900y0.l();
        if (l5 == 0 || l6 == 0 || l5 == l6) {
            return q(c0900y0, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    final void f(AbstractC0871o0 abstractC0871o0) {
        abstractC0871o0.a(this.f14061e, r(), size());
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    public final boolean k() {
        int r5 = r();
        return c2.h(this.f14061e, r5, size() + r5);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    public byte n(int i5) {
        return this.f14061e[i5];
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    byte p(int i5) {
        return this.f14061e[i5];
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0897x0
    final boolean q(AbstractC0874p0 abstractC0874p0, int i5, int i6) {
        if (i6 > abstractC0874p0.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i6);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i6 > abstractC0874p0.size()) {
            int size2 = abstractC0874p0.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i6);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(abstractC0874p0 instanceof C0900y0)) {
            return abstractC0874p0.d(0, i6).equals(d(0, i6));
        }
        C0900y0 c0900y0 = (C0900y0) abstractC0874p0;
        byte[] bArr = this.f14061e;
        byte[] bArr2 = c0900y0.f14061e;
        int r5 = r() + i6;
        int r6 = r();
        int r7 = c0900y0.r();
        while (r6 < r5) {
            if (bArr[r6] != bArr2[r7]) {
                return false;
            }
            r6++;
            r7++;
        }
        return true;
    }

    protected int r() {
        return 0;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0874p0
    public int size() {
        return this.f14061e.length;
    }
}
