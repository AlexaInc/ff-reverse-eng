package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ProxyRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public static final int f12536g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static final int f12537h = 1;

    /* renamed from: i, reason: collision with root package name */
    public static final int f12538i = 2;

    /* renamed from: j, reason: collision with root package name */
    public static final int f12539j = 3;

    /* renamed from: k, reason: collision with root package name */
    public static final int f12540k = 4;

    /* renamed from: l, reason: collision with root package name */
    public static final int f12541l = 5;

    /* renamed from: v, reason: collision with root package name */
    public static final int f12542v = 6;

    /* renamed from: w, reason: collision with root package name */
    public static final int f12543w = 7;

    /* renamed from: x, reason: collision with root package name */
    public static final int f12544x = 7;

    /* renamed from: a, reason: collision with root package name */
    public final String f12545a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12546b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12547c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f12548d;

    /* renamed from: e, reason: collision with root package name */
    final int f12549e;

    /* renamed from: f, reason: collision with root package name */
    final Bundle f12550f;

    ProxyRequest(int i5, String str, int i6, long j5, byte[] bArr, Bundle bundle) {
        this.f12549e = i5;
        this.f12545a = str;
        this.f12546b = i6;
        this.f12547c = j5;
        this.f12548d = bArr;
        this.f12550f = bundle;
    }

    public String toString() {
        return "ProxyRequest[ url: " + this.f12545a + ", method: " + this.f12546b + " ]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f12545a, false);
        A3.b.n(parcel, 2, this.f12546b);
        A3.b.r(parcel, 3, this.f12547c);
        A3.b.g(parcel, 4, this.f12548d, false);
        A3.b.f(parcel, 5, this.f12550f, false);
        A3.b.n(parcel, FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f12549e);
        A3.b.b(parcel, a5);
    }
}
