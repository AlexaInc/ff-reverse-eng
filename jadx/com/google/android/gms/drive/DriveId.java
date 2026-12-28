package com.google.android.gms.drive;

import A3.b;
import J3.d;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.drive.C0855j;
import com.google.android.gms.internal.drive.T0;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DriveId extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<DriveId> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final String f13085a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13086b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13087c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13088d;

    /* renamed from: e, reason: collision with root package name */
    private volatile String f13089e = null;

    /* renamed from: f, reason: collision with root package name */
    private volatile String f13090f = null;

    public DriveId(String str, long j5, long j6, int i5) {
        this.f13085a = str;
        boolean z5 = true;
        AbstractC2546k.a(!"".equals(str));
        if (str == null && j5 == -1) {
            z5 = false;
        }
        AbstractC2546k.a(z5);
        this.f13086b = j5;
        this.f13087c = j6;
        this.f13088d = i5;
    }

    public final String I2() {
        if (this.f13089e == null) {
            C0855j.a v5 = C0855j.w().v(1);
            String str = this.f13085a;
            if (str == null) {
                str = "";
            }
            String valueOf = String.valueOf(Base64.encodeToString(((C0855j) ((T0) v5.s(str).t(this.f13086b).u(this.f13087c).w(this.f13088d).q())).e(), 10));
            this.f13089e = valueOf.length() != 0 ? "DriveId:".concat(valueOf) : new String("DriveId:");
        }
        return this.f13089e;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj != null && obj.getClass() == DriveId.class) {
            DriveId driveId = (DriveId) obj;
            if (driveId.f13087c != this.f13087c) {
                return false;
            }
            long j5 = driveId.f13086b;
            if (j5 == -1 && this.f13086b == -1) {
                return driveId.f13085a.equals(this.f13085a);
            }
            String str2 = this.f13085a;
            if (str2 != null && (str = driveId.f13085a) != null) {
                return j5 == this.f13086b && str.equals(str2);
            }
            if (j5 == this.f13086b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f13086b == -1) {
            return this.f13085a.hashCode();
        }
        String valueOf = String.valueOf(String.valueOf(this.f13087c));
        String valueOf2 = String.valueOf(String.valueOf(this.f13086b));
        return (valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)).hashCode();
    }

    public String toString() {
        return I2();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f13085a, false);
        b.r(parcel, 3, this.f13086b);
        b.r(parcel, 4, this.f13087c);
        b.n(parcel, 5, this.f13088d);
        b.b(parcel, a5);
    }
}
