package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import j$.util.DesugarCollections;
import java.util.List;
import p4.s;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new s();

    /* renamed from: a, reason: collision with root package name */
    private final List f15618a;

    /* renamed from: b, reason: collision with root package name */
    private Bundle f15619b;

    public ActivityTransitionResult(List list) {
        this.f15619b = null;
        AbstractC2546k.m(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i5 = 1; i5 < list.size(); i5++) {
                AbstractC2546k.a(((ActivityTransitionEvent) list.get(i5)).J2() >= ((ActivityTransitionEvent) list.get(i5 + (-1))).J2());
            }
        }
        this.f15618a = DesugarCollections.unmodifiableList(list);
    }

    public List I2() {
        return this.f15618a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f15618a.equals(((ActivityTransitionResult) obj).f15618a);
    }

    public int hashCode() {
        return this.f15618a.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, I2(), false);
        A3.b.f(parcel, 2, this.f15619b, false);
        A3.b.b(parcel, a5);
    }

    public ActivityTransitionResult(List list, Bundle bundle) {
        this(list);
        this.f15619b = bundle;
    }
}
