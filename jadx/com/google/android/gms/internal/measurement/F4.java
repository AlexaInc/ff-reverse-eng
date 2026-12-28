package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class F4 extends H4 {

    /* renamed from: b, reason: collision with root package name */
    private int f14263b;

    /* renamed from: c, reason: collision with root package name */
    private int f14264c;

    /* renamed from: d, reason: collision with root package name */
    private int f14265d;

    /* synthetic */ F4(byte[] bArr, int i5, int i6, boolean z5, G4 g42) {
        super(null);
        this.f14265d = Integer.MAX_VALUE;
        this.f14263b = 0;
    }

    public final int c(int i5) {
        int i6 = this.f14265d;
        this.f14265d = 0;
        int i7 = this.f14263b + this.f14264c;
        this.f14263b = i7;
        if (i7 <= 0) {
            this.f14264c = 0;
            return i6;
        }
        this.f14264c = i7;
        this.f14263b = 0;
        return i6;
    }
}
