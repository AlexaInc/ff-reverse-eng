package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0 extends A0 {

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f13728d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13729e;

    /* renamed from: f, reason: collision with root package name */
    private int f13730f;

    /* renamed from: g, reason: collision with root package name */
    private int f13731g;

    /* renamed from: h, reason: collision with root package name */
    private int f13732h;

    /* renamed from: i, reason: collision with root package name */
    private int f13733i;

    /* renamed from: j, reason: collision with root package name */
    private int f13734j;

    private C0(byte[] bArr, int i5, int i6, boolean z5) {
        super();
        this.f13734j = Integer.MAX_VALUE;
        this.f13728d = bArr;
        this.f13730f = i6 + i5;
        this.f13732h = i5;
        this.f13733i = i5;
        this.f13729e = z5;
    }

    @Override // com.google.android.gms.internal.drive.A0
    public final int b() {
        return this.f13732h - this.f13733i;
    }

    @Override // com.google.android.gms.internal.drive.A0
    public final int c(int i5) {
        if (i5 < 0) {
            throw W0.b();
        }
        int b5 = i5 + b();
        int i6 = this.f13734j;
        if (b5 > i6) {
            throw W0.a();
        }
        this.f13734j = b5;
        int i7 = this.f13730f + this.f13731g;
        this.f13730f = i7;
        int i8 = i7 - this.f13733i;
        if (i8 <= b5) {
            this.f13731g = 0;
            return i6;
        }
        int i9 = i8 - b5;
        this.f13731g = i9;
        this.f13730f = i7 - i9;
        return i6;
    }
}
