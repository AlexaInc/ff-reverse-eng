package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzyb extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzyb> CREATOR = new k4.Q9();

    /* renamed from: a, reason: collision with root package name */
    private final int f18199a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18200b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18201c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f18202d;

    /* renamed from: e, reason: collision with root package name */
    private final android.graphics.Point[] f18203e;

    /* renamed from: f, reason: collision with root package name */
    private final int f18204f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxu f18205g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxx f18206h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxy f18207i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzya f18208j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxz f18209k;

    /* renamed from: l, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxv f18210l;

    /* renamed from: v, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxr f18211v;

    /* renamed from: w, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxs f18212w;

    /* renamed from: x, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxt f18213x;

    public zzyb(int i9, java.lang.String str, java.lang.String str2, byte[] bArr, android.graphics.Point[] pointArr, int i10, com.google.android.gms.internal.mlkit_vision_barcode.zzxu zzxuVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxx zzxxVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxy zzxyVar, com.google.android.gms.internal.mlkit_vision_barcode.zzya zzyaVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxz zzxzVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxv zzxvVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxr zzxrVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxs zzxsVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxt zzxtVar) {
        this.f18199a = i9;
        this.f18200b = str;
        this.f18201c = str2;
        this.f18202d = bArr;
        this.f18203e = pointArr;
        this.f18204f = i10;
        this.f18205g = zzxuVar;
        this.f18206h = zzxxVar;
        this.f18207i = zzxyVar;
        this.f18208j = zzyaVar;
        this.f18209k = zzxzVar;
        this.f18210l = zzxvVar;
        this.f18211v = zzxrVar;
        this.f18212w = zzxsVar;
        this.f18213x = zzxtVar;
    }

    public final java.lang.String I2() {
        return this.f18201c;
    }

    public final android.graphics.Point[] J2() {
        return this.f18203e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18199a);
        A3.b.w(parcel, 2, this.f18200b, false);
        A3.b.w(parcel, 3, this.f18201c, false);
        A3.b.g(parcel, 4, this.f18202d, false);
        A3.b.z(parcel, 5, this.f18203e, i9, false);
        A3.b.n(parcel, 6, this.f18204f);
        A3.b.u(parcel, 7, this.f18205g, i9, false);
        A3.b.u(parcel, 8, this.f18206h, i9, false);
        A3.b.u(parcel, 9, this.f18207i, i9, false);
        A3.b.u(parcel, 10, this.f18208j, i9, false);
        A3.b.u(parcel, 11, this.f18209k, i9, false);
        A3.b.u(parcel, 12, this.f18210l, i9, false);
        A3.b.u(parcel, 13, this.f18211v, i9, false);
        A3.b.u(parcel, 14, this.f18212w, i9, false);
        A3.b.u(parcel, 15, this.f18213x, i9, false);
        A3.b.b(parcel, a9);
    }

    public final int zza() {
        return this.f18199a;
    }

    public final int zzb() {
        return this.f18204f;
    }
}
