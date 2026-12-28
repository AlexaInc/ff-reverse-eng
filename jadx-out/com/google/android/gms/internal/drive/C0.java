package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class C0 extends com.google.android.gms.internal.drive.A0 {

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16811d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16812e;

    /* renamed from: f, reason: collision with root package name */
    private int f16813f;

    /* renamed from: g, reason: collision with root package name */
    private int f16814g;

    /* renamed from: h, reason: collision with root package name */
    private int f16815h;

    /* renamed from: i, reason: collision with root package name */
    private int f16816i;

    /* renamed from: j, reason: collision with root package name */
    private int f16817j;

    private C0(byte[] bArr, int i9, int i10, boolean z9) {
        super();
        this.f16817j = com.google.protobuf.Reader.READ_DONE;
        this.f16811d = bArr;
        this.f16813f = i10 + i9;
        this.f16815h = i9;
        this.f16816i = i9;
        this.f16812e = z9;
    }

    @Override // com.google.android.gms.internal.drive.A0
    public final int b() {
        return this.f16815h - this.f16816i;
    }

    @Override // com.google.android.gms.internal.drive.A0
    public final int c(int i9) {
        if (i9 < 0) {
            throw com.google.android.gms.internal.drive.W0.b();
        }
        int b9 = i9 + b();
        int i10 = this.f16817j;
        if (b9 > i10) {
            throw com.google.android.gms.internal.drive.W0.a();
        }
        this.f16817j = b9;
        int i11 = this.f16813f + this.f16814g;
        this.f16813f = i11;
        int i12 = i11 - this.f16816i;
        if (i12 <= b9) {
            this.f16814g = 0;
            return i10;
        }
        int i13 = i12 - b9;
        this.f16814g = i13;
        this.f16813f = i11 - i13;
        return i10;
    }
}
