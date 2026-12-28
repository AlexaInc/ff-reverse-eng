package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.f1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1153f1 extends C1168i1 {

    /* renamed from: d, reason: collision with root package name */
    private final int f15481d;

    C1153f1(byte[] bArr, int i5, int i6) {
        super(bArr);
        AbstractC1178k1.h(0, i6, bArr.length);
        this.f15481d = i6;
    }

    @Override // com.google.android.gms.internal.play_billing.C1168i1, com.google.android.gms.internal.play_billing.AbstractC1178k1
    public final byte b(int i5) {
        int i6 = this.f15481d;
        if (((i6 - (i5 + 1)) | i5) >= 0) {
            return this.f15494c[i5];
        }
        if (i5 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i5);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i5 + ", " + i6);
    }

    @Override // com.google.android.gms.internal.play_billing.C1168i1, com.google.android.gms.internal.play_billing.AbstractC1178k1
    final byte c(int i5) {
        return this.f15494c[i5];
    }

    @Override // com.google.android.gms.internal.play_billing.C1168i1, com.google.android.gms.internal.play_billing.AbstractC1178k1
    public final int d() {
        return this.f15481d;
    }

    @Override // com.google.android.gms.internal.play_billing.C1168i1
    protected final int l() {
        return 0;
    }
}
