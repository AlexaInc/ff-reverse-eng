package com.google.android.gms.drive.query;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.query.internal.zzr;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Query extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Query> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final zzr f13142a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13143b;

    /* renamed from: c, reason: collision with root package name */
    private final SortOrder f13144c;

    /* renamed from: d, reason: collision with root package name */
    final List f13145d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f13146e;

    /* renamed from: f, reason: collision with root package name */
    private final List f13147f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f13148g;

    Query(zzr zzrVar, String str, SortOrder sortOrder, List list, boolean z5, List list2, boolean z6) {
        this.f13142a = zzrVar;
        this.f13143b = str;
        this.f13144c = sortOrder;
        this.f13145d = list;
        this.f13146e = z5;
        this.f13147f = list2;
        this.f13148g = z6;
    }

    public String toString() {
        return String.format(Locale.US, "Query[%s,%s,PageToken=%s,Spaces=%s]", this.f13142a, this.f13144c, this.f13143b, this.f13147f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13142a, i5, false);
        A3.b.w(parcel, 3, this.f13143b, false);
        A3.b.u(parcel, 4, this.f13144c, i5, false);
        A3.b.y(parcel, 5, this.f13145d, false);
        A3.b.c(parcel, 6, this.f13146e);
        A3.b.A(parcel, 7, this.f13147f, false);
        A3.b.c(parcel, 8, this.f13148g);
        A3.b.b(parcel, a5);
    }
}
