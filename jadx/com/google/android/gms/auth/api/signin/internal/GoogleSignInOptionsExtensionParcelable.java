package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f12603a;

    /* renamed from: b, reason: collision with root package name */
    private int f12604b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f12605c;

    GoogleSignInOptionsExtensionParcelable(int i5, int i6, Bundle bundle) {
        this.f12603a = i5;
        this.f12604b = i6;
        this.f12605c = bundle;
    }

    public int getType() {
        return this.f12604b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12603a);
        A3.b.n(parcel, 2, getType());
        A3.b.f(parcel, 3, this.f12605c, false);
        A3.b.b(parcel, a5);
    }
}
