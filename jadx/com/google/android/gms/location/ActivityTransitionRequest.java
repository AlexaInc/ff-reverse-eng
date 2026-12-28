package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p4.r;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new r();

    /* renamed from: e, reason: collision with root package name */
    public static final Comparator f15613e = new j();

    /* renamed from: a, reason: collision with root package name */
    private final List f15614a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15615b;

    /* renamed from: c, reason: collision with root package name */
    private final List f15616c;

    /* renamed from: d, reason: collision with root package name */
    private String f15617d;

    public ActivityTransitionRequest(List list, String str, List list2, String str2) {
        AbstractC2546k.m(list, "transitions can't be null");
        AbstractC2546k.b(list.size() > 0, "transitions can't be empty.");
        AbstractC2546k.l(list);
        TreeSet treeSet = new TreeSet(f15613e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActivityTransition activityTransition = (ActivityTransition) it.next();
            AbstractC2546k.b(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f15614a = DesugarCollections.unmodifiableList(list);
        this.f15615b = str;
        this.f15616c = list2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(list2);
        this.f15617d = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (AbstractC2544i.a(this.f15614a, activityTransitionRequest.f15614a) && AbstractC2544i.a(this.f15615b, activityTransitionRequest.f15615b) && AbstractC2544i.a(this.f15617d, activityTransitionRequest.f15617d) && AbstractC2544i.a(this.f15616c, activityTransitionRequest.f15616c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f15614a.hashCode() * 31;
        String str = this.f15615b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.f15616c;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f15617d;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String valueOf = String.valueOf(this.f15614a);
        String str = this.f15615b;
        String valueOf2 = String.valueOf(this.f15616c);
        String str2 = this.f15617d;
        int length = valueOf.length();
        int length2 = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 79 + length2 + valueOf2.length() + String.valueOf(str2).length());
        sb.append("ActivityTransitionRequest [mTransitions=");
        sb.append(valueOf);
        sb.append(", mTag='");
        sb.append(str);
        sb.append("', mClients=");
        sb.append(valueOf2);
        sb.append(", mAttributionTag=");
        sb.append(str2);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f15614a, false);
        A3.b.w(parcel, 2, this.f15615b, false);
        A3.b.A(parcel, 3, this.f15616c, false);
        A3.b.w(parcel, 4, this.f15617d, false);
        A3.b.b(parcel, a5);
    }
}
