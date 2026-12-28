package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ApiMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiMetadata> CREATOR = d.a();

    /* renamed from: d, reason: collision with root package name */
    private static final ApiMetadata f12682d = J2().a();

    /* renamed from: e, reason: collision with root package name */
    public static final ApiMetadata f12683e;

    /* renamed from: a, reason: collision with root package name */
    private final ComplianceOptions f12684a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12685b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f12686c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private ComplianceOptions f12687a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f12688b = false;

        /* renamed from: c, reason: collision with root package name */
        private boolean f12689c;

        public ApiMetadata a() {
            ApiMetadata apiMetadata = new ApiMetadata(this.f12687a, this.f12688b);
            apiMetadata.K2(this.f12689c);
            return apiMetadata;
        }

        final /* synthetic */ a b(boolean z5) {
            this.f12689c = z5;
            return this;
        }
    }

    static {
        a J22 = J2();
        J22.b(true);
        f12683e = J22.a();
    }

    ApiMetadata(ComplianceOptions complianceOptions, boolean z5) {
        this.f12684a = complianceOptions;
        this.f12685b = z5;
    }

    public static final ApiMetadata I2() {
        return f12682d;
    }

    public static a J2() {
        return new a();
    }

    final /* synthetic */ void K2(boolean z5) {
        this.f12686c = z5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return AbstractC2544i.a(this.f12684a, apiMetadata.f12684a) && this.f12686c == apiMetadata.f12686c && this.f12685b == apiMetadata.f12685b;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f12684a, Boolean.valueOf(this.f12686c), Boolean.valueOf(this.f12685b));
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f12684a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 31);
        sb.append("ApiMetadata(complianceOptions=");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        if (this.f12686c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f12684a, i5, false);
        A3.b.c(parcel, 2, this.f12685b);
        A3.b.b(parcel, a5);
    }
}
