package com.google.android.gms.auth.api.proxy;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ProxyRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.proxy.ProxyRequest> CREATOR = new com.google.android.gms.auth.api.proxy.a();

    /* renamed from: g, reason: collision with root package name */
    public static final int f15619g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static final int f15620h = 1;

    /* renamed from: i, reason: collision with root package name */
    public static final int f15621i = 2;

    /* renamed from: j, reason: collision with root package name */
    public static final int f15622j = 3;

    /* renamed from: k, reason: collision with root package name */
    public static final int f15623k = 4;

    /* renamed from: l, reason: collision with root package name */
    public static final int f15624l = 5;

    /* renamed from: v, reason: collision with root package name */
    public static final int f15625v = 6;

    /* renamed from: w, reason: collision with root package name */
    public static final int f15626w = 7;

    /* renamed from: x, reason: collision with root package name */
    public static final int f15627x = 7;

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f15628a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15629b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15630c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f15631d;

    /* renamed from: e, reason: collision with root package name */
    final int f15632e;

    /* renamed from: f, reason: collision with root package name */
    final android.os.Bundle f15633f;

    ProxyRequest(int i9, java.lang.String str, int i10, long j9, byte[] bArr, android.os.Bundle bundle) {
        this.f15632e = i9;
        this.f15628a = str;
        this.f15629b = i10;
        this.f15630c = j9;
        this.f15631d = bArr;
        this.f15633f = bundle;
    }

    public java.lang.String toString() {
        return "ProxyRequest[ url: " + this.f15628a + ", method: " + this.f15629b + " ]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f15628a, false);
        A3.b.n(parcel, 2, this.f15629b);
        A3.b.r(parcel, 3, this.f15630c);
        A3.b.g(parcel, 4, this.f15631d, false);
        A3.b.f(parcel, 5, this.f15633f, false);
        A3.b.n(parcel, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f15632e);
        A3.b.b(parcel, a9);
    }
}
