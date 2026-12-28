package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;

    /* renamed from: e, reason: collision with root package name */
    public static final ComplianceOptions f12690e;

    /* renamed from: a, reason: collision with root package name */
    private final int f12691a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12692b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12693c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12694d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int f12695a = -1;

        /* renamed from: b, reason: collision with root package name */
        private int f12696b = -1;

        /* renamed from: c, reason: collision with root package name */
        private int f12697c = 0;

        /* renamed from: d, reason: collision with root package name */
        private boolean f12698d = true;

        public ComplianceOptions a() {
            return new ComplianceOptions(this.f12695a, this.f12696b, this.f12697c, this.f12698d);
        }

        public a b(int i5) {
            this.f12695a = i5;
            return this;
        }

        public a c(int i5) {
            this.f12696b = i5;
            return this;
        }

        public a d(boolean z5) {
            this.f12698d = z5;
            return this;
        }

        public a e(int i5) {
            this.f12697c = i5;
            return this;
        }
    }

    static {
        a I22 = I2();
        I22.b(-1);
        I22.c(-1);
        I22.e(0);
        I22.d(true);
        f12690e = I22.a();
        CREATOR = new f();
    }

    ComplianceOptions(int i5, int i6, int i7, boolean z5) {
        this.f12691a = i5;
        this.f12692b = i6;
        this.f12693c = i7;
        this.f12694d = z5;
    }

    public static a I2() {
        return new a();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.f12691a == complianceOptions.f12691a && this.f12692b == complianceOptions.f12692b && this.f12693c == complianceOptions.f12693c && this.f12694d == complianceOptions.f12694d;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f12691a), Integer.valueOf(this.f12692b), Integer.valueOf(this.f12693c), Boolean.valueOf(this.f12694d));
    }

    public final String toString() {
        int i5 = this.f12691a;
        int length = String.valueOf(i5).length();
        int i6 = this.f12692b;
        int length2 = String.valueOf(i6).length();
        int i7 = this.f12693c;
        int length3 = String.valueOf(i7).length();
        boolean z5 = this.f12694d;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z5).length() + 1);
        sb.append("ComplianceOptions{callerProductId=");
        sb.append(i5);
        sb.append(", dataOwnerProductId=");
        sb.append(i6);
        sb.append(", processingReason=");
        sb.append(i7);
        sb.append(", isUserData=");
        sb.append(z5);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12691a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.n(parcel, 2, this.f12692b);
        A3.b.n(parcel, 3, this.f12693c);
        A3.b.c(parcel, 4, this.f12694d);
        A3.b.b(parcel, a5);
    }
}
