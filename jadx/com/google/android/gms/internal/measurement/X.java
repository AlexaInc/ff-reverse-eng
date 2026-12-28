package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class X extends AbstractC0951f0 {

    /* renamed from: a, reason: collision with root package name */
    private String f14539a;

    /* renamed from: b, reason: collision with root package name */
    private byte f14540b;

    /* renamed from: c, reason: collision with root package name */
    private int f14541c;

    /* renamed from: d, reason: collision with root package name */
    private int f14542d;

    X() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0951f0
    public final AbstractC0951f0 a(boolean z5) {
        this.f14540b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0951f0
    public final AbstractC0960g0 b() {
        if (this.f14540b == 1 && this.f14539a != null && this.f14541c != 0 && this.f14542d != 0) {
            return new Z(this.f14539a, false, this.f14541c, null, null, this.f14542d, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f14539a == null) {
            sb.append(" fileOwner");
        }
        if (this.f14540b == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if (this.f14541c == 0) {
            sb.append(" fileChecks");
        }
        if (this.f14542d == 0) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0951f0
    final AbstractC0951f0 c(int i5) {
        this.f14541c = i5;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0951f0
    public final AbstractC0951f0 d(int i5) {
        this.f14542d = 1;
        return this;
    }

    public final AbstractC0951f0 e(String str) {
        this.f14539a = "";
        return this;
    }
}
