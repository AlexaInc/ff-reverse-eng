package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import g4.AbstractC1515h;
import g4.C1514g;
import z3.AbstractC2544i;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ErrorResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final ErrorCode f13403a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13404b;

    ErrorResponseData(int i5, String str) {
        this.f13403a = ErrorCode.m(i5);
        this.f13404b = str;
    }

    public int I2() {
        return this.f13403a.l();
    }

    public String J2() {
        return this.f13404b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErrorResponseData)) {
            return false;
        }
        ErrorResponseData errorResponseData = (ErrorResponseData) obj;
        return AbstractC2544i.a(this.f13403a, errorResponseData.f13403a) && AbstractC2544i.a(this.f13404b, errorResponseData.f13404b);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13403a, this.f13404b);
    }

    public String toString() {
        C1514g a5 = AbstractC1515h.a(this);
        a5.a("errorCode", this.f13403a.l());
        String str = this.f13404b;
        if (str != null) {
            a5.b("errorMessage", str);
        }
        return a5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, I2());
        A3.b.w(parcel, 3, J2(), false);
        A3.b.b(parcel, a5);
    }
}
