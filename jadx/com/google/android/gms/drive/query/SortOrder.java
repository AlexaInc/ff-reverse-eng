package com.google.android.gms.drive.query;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SortOrder extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SortOrder> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final List f13149a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13150b;

    SortOrder(List list, boolean z5) {
        this.f13149a = list;
        this.f13150b = z5;
    }

    public String toString() {
        return String.format(Locale.US, "SortOrder[%s, %s]", TextUtils.join(",", this.f13149a), Boolean.valueOf(this.f13150b));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f13149a, false);
        A3.b.c(parcel, 2, this.f13150b);
        A3.b.b(parcel, a5);
    }
}
