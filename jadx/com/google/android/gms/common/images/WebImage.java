package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class WebImage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WebImage> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    final int f12786a;

    /* renamed from: b, reason: collision with root package name */
    private final Uri f12787b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12788c;

    /* renamed from: d, reason: collision with root package name */
    private final int f12789d;

    WebImage(int i5, Uri uri, int i6, int i7) {
        this.f12786a = i5;
        this.f12787b = uri;
        this.f12788c = i6;
        this.f12789d = i7;
    }

    public int I2() {
        return this.f12789d;
    }

    public Uri J2() {
        return this.f12787b;
    }

    public int K2() {
        return this.f12788c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (AbstractC2544i.a(this.f12787b, webImage.f12787b) && this.f12788c == webImage.f12788c && this.f12789d == webImage.f12789d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12787b, Integer.valueOf(this.f12788c), Integer.valueOf(this.f12789d));
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f12788c), Integer.valueOf(this.f12789d), this.f12787b.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12786a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.u(parcel, 2, J2(), i5, false);
        A3.b.n(parcel, 3, K2());
        A3.b.n(parcel, 4, I2());
        A3.b.b(parcel, a5);
    }
}
