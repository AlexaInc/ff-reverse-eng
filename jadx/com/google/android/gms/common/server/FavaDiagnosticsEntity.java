package com.google.android.gms.common.server;

import A3.b;
import F3.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f12982a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12983b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12984c;

    public FavaDiagnosticsEntity(int i5, String str, int i6) {
        this.f12982a = i5;
        this.f12983b = str;
        this.f12984c = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12982a;
        int a5 = b.a(parcel);
        b.n(parcel, 1, i6);
        b.w(parcel, 2, this.f12983b, false);
        b.n(parcel, 3, this.f12984c);
        b.b(parcel, a5);
    }
}
