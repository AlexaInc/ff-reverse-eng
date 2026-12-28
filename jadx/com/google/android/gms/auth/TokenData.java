package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenData> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    final int f12426a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12427b;

    /* renamed from: c, reason: collision with root package name */
    private final Long f12428c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12429d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f12430e;

    /* renamed from: f, reason: collision with root package name */
    private final List f12431f;

    /* renamed from: g, reason: collision with root package name */
    private final String f12432g;

    TokenData(int i5, String str, Long l5, boolean z5, boolean z6, List list, String str2) {
        this.f12426a = i5;
        this.f12427b = AbstractC2546k.f(str);
        this.f12428c = l5;
        this.f12429d = z5;
        this.f12430e = z6;
        this.f12431f = list;
        this.f12432g = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.f12427b, tokenData.f12427b) && AbstractC2544i.a(this.f12428c, tokenData.f12428c) && this.f12429d == tokenData.f12429d && this.f12430e == tokenData.f12430e && AbstractC2544i.a(this.f12431f, tokenData.f12431f) && AbstractC2544i.a(this.f12432g, tokenData.f12432g);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f12427b, this.f12428c, Boolean.valueOf(this.f12429d), Boolean.valueOf(this.f12430e), this.f12431f, this.f12432g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12426a);
        A3.b.w(parcel, 2, this.f12427b, false);
        A3.b.s(parcel, 3, this.f12428c, false);
        A3.b.c(parcel, 4, this.f12429d);
        A3.b.c(parcel, 5, this.f12430e);
        A3.b.y(parcel, 6, this.f12431f, false);
        A3.b.w(parcel, 7, this.f12432g, false);
        A3.b.b(parcel, a5);
    }
}
