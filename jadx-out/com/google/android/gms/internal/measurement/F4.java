package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class F4 extends com.google.android.gms.internal.measurement.H4 {

    /* renamed from: b, reason: collision with root package name */
    private int f17346b;

    /* renamed from: c, reason: collision with root package name */
    private int f17347c;

    /* renamed from: d, reason: collision with root package name */
    private int f17348d;

    /* synthetic */ F4(byte[] bArr, int i9, int i10, boolean z9, com.google.android.gms.internal.measurement.G4 g42) {
        super(null);
        this.f17348d = com.google.protobuf.Reader.READ_DONE;
        this.f17346b = 0;
    }

    public final int c(int i9) {
        int i10 = this.f17348d;
        this.f17348d = 0;
        int i11 = this.f17346b + this.f17347c;
        this.f17346b = i11;
        if (i11 <= 0) {
            this.f17347c = 0;
            return i10;
        }
        this.f17347c = i11;
        this.f17346b = 0;
        return i10;
    }
}
