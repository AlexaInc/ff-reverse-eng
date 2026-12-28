package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.l1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1543l1 extends com.google.android.gms.internal.play_billing.AbstractC1553n1 {

    /* renamed from: b, reason: collision with root package name */
    private int f18606b;

    /* renamed from: c, reason: collision with root package name */
    private int f18607c;

    /* renamed from: d, reason: collision with root package name */
    private int f18608d;

    /* synthetic */ C1543l1(byte[] bArr, int i9, int i10, boolean z9, com.google.android.gms.internal.play_billing.AbstractC1548m1 abstractC1548m1) {
        super(null);
        this.f18608d = com.google.protobuf.Reader.READ_DONE;
        this.f18606b = 0;
    }

    public final int c(int i9) {
        int i10 = this.f18608d;
        this.f18608d = 0;
        int i11 = this.f18606b + this.f18607c;
        this.f18606b = i11;
        if (i11 <= 0) {
            this.f18607c = 0;
            return i10;
        }
        this.f18607c = i11;
        this.f18606b = 0;
        return i10;
    }
}
