package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ActivityTransitionRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.ActivityTransitionRequest> CREATOR = new p4.r();

    /* renamed from: e, reason: collision with root package name */
    public static final java.util.Comparator f18696e = new com.google.android.gms.location.j();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f18697a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18698b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f18699c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f18700d;

    public ActivityTransitionRequest(java.util.List list, java.lang.String str, java.util.List list2, java.lang.String str2) {
        z3.AbstractC3519k.m(list, "transitions can't be null");
        z3.AbstractC3519k.b(list.size() > 0, "transitions can't be empty.");
        z3.AbstractC3519k.l(list);
        java.util.TreeSet treeSet = new java.util.TreeSet(f18696e);
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.location.ActivityTransition activityTransition = (com.google.android.gms.location.ActivityTransition) it.next();
            z3.AbstractC3519k.b(treeSet.add(activityTransition), java.lang.String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f18697a = j$.util.DesugarCollections.unmodifiableList(list);
        this.f18698b = str;
        this.f18699c = list2 == null ? java.util.Collections.EMPTY_LIST : j$.util.DesugarCollections.unmodifiableList(list2);
        this.f18700d = str2;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            com.google.android.gms.location.ActivityTransitionRequest activityTransitionRequest = (com.google.android.gms.location.ActivityTransitionRequest) obj;
            if (z3.AbstractC3517i.a(this.f18697a, activityTransitionRequest.f18697a) && z3.AbstractC3517i.a(this.f18698b, activityTransitionRequest.f18698b) && z3.AbstractC3517i.a(this.f18700d, activityTransitionRequest.f18700d) && z3.AbstractC3517i.a(this.f18699c, activityTransitionRequest.f18699c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f18697a.hashCode() * 31;
        java.lang.String str = this.f18698b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        java.util.List list = this.f18699c;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        java.lang.String str2 = this.f18700d;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f18697a);
        java.lang.String str = this.f18698b;
        java.lang.String valueOf2 = java.lang.String.valueOf(this.f18699c);
        java.lang.String str2 = this.f18700d;
        int length = valueOf.length();
        int length2 = java.lang.String.valueOf(str).length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 79 + length2 + valueOf2.length() + java.lang.String.valueOf(str2).length());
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
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f18697a, false);
        A3.b.w(parcel, 2, this.f18698b, false);
        A3.b.A(parcel, 3, this.f18699c, false);
        A3.b.w(parcel, 4, this.f18700d, false);
        A3.b.b(parcel, a9);
    }
}
