package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ProxyResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    public final int f12551a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f12552b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12553c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f12554d;

    /* renamed from: e, reason: collision with root package name */
    final int f12555e;

    /* renamed from: f, reason: collision with root package name */
    final Bundle f12556f;

    ProxyResponse(int i5, int i6, PendingIntent pendingIntent, int i7, Bundle bundle, byte[] bArr) {
        this.f12555e = i5;
        this.f12551a = i6;
        this.f12553c = i7;
        this.f12556f = bundle;
        this.f12554d = bArr;
        this.f12552b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12551a);
        A3.b.u(parcel, 2, this.f12552b, i5, false);
        A3.b.n(parcel, 3, this.f12553c);
        A3.b.f(parcel, 4, this.f12556f, false);
        A3.b.g(parcel, 5, this.f12554d, false);
        A3.b.n(parcel, FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f12555e);
        A3.b.b(parcel, a5);
    }
}
