package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxs extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxs> CREATOR = new k4.U9();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxw f18156a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18157b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18158c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxx[] f18159d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxu[] f18160e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String[] f18161f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxp[] f18162g;

    public zzxs(com.google.android.gms.internal.mlkit_vision_barcode.zzxw zzxwVar, java.lang.String str, java.lang.String str2, com.google.android.gms.internal.mlkit_vision_barcode.zzxx[] zzxxVarArr, com.google.android.gms.internal.mlkit_vision_barcode.zzxu[] zzxuVarArr, java.lang.String[] strArr, com.google.android.gms.internal.mlkit_vision_barcode.zzxp[] zzxpVarArr) {
        this.f18156a = zzxwVar;
        this.f18157b = str;
        this.f18158c = str2;
        this.f18159d = zzxxVarArr;
        this.f18160e = zzxuVarArr;
        this.f18161f = strArr;
        this.f18162g = zzxpVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f18156a, i9, false);
        A3.b.w(parcel, 2, this.f18157b, false);
        A3.b.w(parcel, 3, this.f18158c, false);
        A3.b.z(parcel, 4, this.f18159d, i9, false);
        A3.b.z(parcel, 5, this.f18160e, i9, false);
        A3.b.x(parcel, 6, this.f18161f, false);
        A3.b.z(parcel, 7, this.f18162g, i9, false);
        A3.b.b(parcel, a9);
    }
}
