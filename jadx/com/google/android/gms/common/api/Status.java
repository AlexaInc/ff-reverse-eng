package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import w3.AbstractC2439b;
import w3.i;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Status extends AbstractSafeParcelable implements ReflectedParcelable, i {

    /* renamed from: a, reason: collision with root package name */
    private final int f12726a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12727b;

    /* renamed from: c, reason: collision with root package name */
    private final PendingIntent f12728c;

    /* renamed from: d, reason: collision with root package name */
    private final ConnectionResult f12729d;

    /* renamed from: e, reason: collision with root package name */
    public static final Status f12718e = new Status(-1);

    /* renamed from: f, reason: collision with root package name */
    public static final Status f12719f = new Status(0);

    /* renamed from: g, reason: collision with root package name */
    public static final Status f12720g = new Status(14);

    /* renamed from: h, reason: collision with root package name */
    public static final Status f12721h = new Status(8);

    /* renamed from: i, reason: collision with root package name */
    public static final Status f12722i = new Status(15);

    /* renamed from: j, reason: collision with root package name */
    public static final Status f12723j = new Status(16);

    /* renamed from: k, reason: collision with root package name */
    public static final Status f12724k = new Status(17);

    /* renamed from: l, reason: collision with root package name */
    public static final Status f12725l = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new h();

    Status(int i5, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f12726a = i5;
        this.f12727b = str;
        this.f12728c = pendingIntent;
        this.f12729d = connectionResult;
    }

    public ConnectionResult I2() {
        return this.f12729d;
    }

    public PendingIntent J2() {
        return this.f12728c;
    }

    public int K2() {
        return this.f12726a;
    }

    public String L2() {
        return this.f12727b;
    }

    public boolean M2() {
        return this.f12728c != null;
    }

    public boolean N2() {
        return this.f12726a <= 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f12726a == status.f12726a && AbstractC2544i.a(this.f12727b, status.f12727b) && AbstractC2544i.a(this.f12728c, status.f12728c) && AbstractC2544i.a(this.f12729d, status.f12729d);
    }

    @Override // w3.i
    public Status getStatus() {
        return this;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f12726a), this.f12727b, this.f12728c, this.f12729d);
    }

    public String toString() {
        AbstractC2544i.a c5 = AbstractC2544i.c(this);
        c5.a("statusCode", zza());
        c5.a("resolution", this.f12728c);
        return c5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, K2());
        A3.b.w(parcel, 2, L2(), false);
        A3.b.u(parcel, 3, this.f12728c, i5, false);
        A3.b.u(parcel, 4, I2(), i5, false);
        A3.b.b(parcel, a5);
    }

    public final String zza() {
        String str = this.f12727b;
        return str != null ? str : AbstractC2439b.a(this.f12726a);
    }

    public Status(int i5) {
        this(i5, (String) null);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i5, String str) {
        this(i5, str, (PendingIntent) null);
    }

    public Status(ConnectionResult connectionResult, String str, int i5) {
        this(i5, str, connectionResult.L2(), connectionResult);
    }

    public Status(int i5, String str, PendingIntent pendingIntent) {
        this(i5, str, pendingIntent, null);
    }
}
