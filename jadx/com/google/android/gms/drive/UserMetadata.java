package com.google.android.gms.drive;

import A3.b;
import J3.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class UserMetadata extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserMetadata> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    private final String f13098a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13099b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13100c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13101d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13102e;

    public UserMetadata(String str, String str2, String str3, boolean z5, String str4) {
        this.f13098a = str;
        this.f13099b = str2;
        this.f13100c = str3;
        this.f13101d = z5;
        this.f13102e = str4;
    }

    public String toString() {
        return String.format("Permission ID: '%s', Display Name: '%s', Picture URL: '%s', Authenticated User: %b, Email: '%s'", this.f13098a, this.f13099b, this.f13100c, Boolean.valueOf(this.f13101d), this.f13102e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f13098a, false);
        b.w(parcel, 3, this.f13099b, false);
        b.w(parcel, 4, this.f13100c, false);
        b.c(parcel, 5, this.f13101d);
        b.w(parcel, 6, this.f13102e, false);
        b.b(parcel, a5);
    }
}
