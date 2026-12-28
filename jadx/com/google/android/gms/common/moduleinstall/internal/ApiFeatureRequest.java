package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import w3.InterfaceC2441d;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new E3.c();

    /* renamed from: e, reason: collision with root package name */
    private static final Comparator f12965e = new Comparator() { // from class: E3.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj;
            Feature feature2 = (Feature) obj2;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature.getName().equals(feature2.getName()) ? feature.getName().compareTo(feature2.getName()) : Long.compare(feature.J2(), feature2.J2());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final List f12966a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12967b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12968c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12969d;

    public ApiFeatureRequest(List list, boolean z5, String str, String str2) {
        AbstractC2546k.l(list);
        this.f12966a = list;
        this.f12967b = z5;
        this.f12968c = str;
        this.f12969d = str2;
    }

    public static ApiFeatureRequest I2(D3.d dVar) {
        return K2(dVar.a(), true);
    }

    static ApiFeatureRequest K2(List list, boolean z5) {
        TreeSet treeSet = new TreeSet(f12965e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((InterfaceC2441d) it.next()).c());
        }
        return new ApiFeatureRequest(new ArrayList(treeSet), z5, null, null);
    }

    public List J2() {
        return this.f12966a;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.f12967b == apiFeatureRequest.f12967b && AbstractC2544i.a(this.f12966a, apiFeatureRequest.f12966a) && AbstractC2544i.a(this.f12968c, apiFeatureRequest.f12968c) && AbstractC2544i.a(this.f12969d, apiFeatureRequest.f12969d);
    }

    public final int hashCode() {
        return AbstractC2544i.b(Boolean.valueOf(this.f12967b), this.f12966a, this.f12968c, this.f12969d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, J2(), false);
        A3.b.c(parcel, 2, this.f12967b);
        A3.b.w(parcel, 3, this.f12968c, false);
        A3.b.w(parcel, 4, this.f12969d, false);
        A3.b.b(parcel, a5);
    }
}
