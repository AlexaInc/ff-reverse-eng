package com.google.android.gms.auth.api.proxy;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ProxyResponse extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.proxy.ProxyResponse> CREATOR = new com.google.android.gms.auth.api.proxy.b();

    /* renamed from: a, reason: collision with root package name */
    public final int f15634a;

    /* renamed from: b, reason: collision with root package name */
    public final android.app.PendingIntent f15635b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15636c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f15637d;

    /* renamed from: e, reason: collision with root package name */
    final int f15638e;

    /* renamed from: f, reason: collision with root package name */
    final android.os.Bundle f15639f;

    ProxyResponse(int i9, int i10, android.app.PendingIntent pendingIntent, int i11, android.os.Bundle bundle, byte[] bArr) {
        this.f15638e = i9;
        this.f15634a = i10;
        this.f15636c = i11;
        this.f15639f = bundle;
        this.f15637d = bArr;
        this.f15635b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15634a);
        A3.b.u(parcel, 2, this.f15635b, i9, false);
        A3.b.n(parcel, 3, this.f15636c);
        A3.b.f(parcel, 4, this.f15639f, false);
        A3.b.g(parcel, 5, this.f15637d, false);
        A3.b.n(parcel, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f15638e);
        A3.b.b(parcel, a9);
    }
}
