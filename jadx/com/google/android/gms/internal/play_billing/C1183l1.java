package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.l1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1183l1 extends AbstractC1193n1 {

    /* renamed from: b, reason: collision with root package name */
    private int f15523b;

    /* renamed from: c, reason: collision with root package name */
    private int f15524c;

    /* renamed from: d, reason: collision with root package name */
    private int f15525d;

    /* synthetic */ C1183l1(byte[] bArr, int i5, int i6, boolean z5, AbstractC1188m1 abstractC1188m1) {
        super(null);
        this.f15525d = Integer.MAX_VALUE;
        this.f15523b = 0;
    }

    public final int c(int i5) {
        int i6 = this.f15525d;
        this.f15525d = 0;
        int i7 = this.f15523b + this.f15524c;
        this.f15523b = i7;
        if (i7 <= 0) {
            this.f15524c = 0;
            return i6;
        }
        this.f15524c = i7;
        this.f15523b = 0;
        return i6;
    }
}
