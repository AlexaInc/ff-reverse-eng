package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ActivityTransitionResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.ActivityTransitionResult> CREATOR = new p4.s();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f18701a;

    /* renamed from: b, reason: collision with root package name */
    private android.os.Bundle f18702b;

    public ActivityTransitionResult(java.util.List list) {
        this.f18702b = null;
        z3.AbstractC3519k.m(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i9 = 1; i9 < list.size(); i9++) {
                z3.AbstractC3519k.a(((com.google.android.gms.location.ActivityTransitionEvent) list.get(i9)).J2() >= ((com.google.android.gms.location.ActivityTransitionEvent) list.get(i9 + (-1))).J2());
            }
        }
        this.f18701a = j$.util.DesugarCollections.unmodifiableList(list);
    }

    public java.util.List I2() {
        return this.f18701a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f18701a.equals(((com.google.android.gms.location.ActivityTransitionResult) obj).f18701a);
    }

    public int hashCode() {
        return this.f18701a.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, I2(), false);
        A3.b.f(parcel, 2, this.f18702b, false);
        A3.b.b(parcel, a9);
    }

    public ActivityTransitionResult(java.util.List list, android.os.Bundle bundle) {
        this(list);
        this.f18702b = bundle;
    }
}
