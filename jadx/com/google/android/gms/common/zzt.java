package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new L();

    /* renamed from: a, reason: collision with root package name */
    private final String f13075a;

    /* renamed from: b, reason: collision with root package name */
    private final D f13076b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13077c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13078d;

    zzt(String str, D d5, boolean z5, boolean z6) {
        this.f13075a = str;
        this.f13076b = d5;
        this.f13077c = z5;
        this.f13078d = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f13075a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        D d5 = this.f13076b;
        if (d5 == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            d5 = null;
        }
        A3.b.m(parcel, 2, d5, false);
        A3.b.c(parcel, 3, this.f13077c);
        A3.b.c(parcel, 4, this.f13078d);
        A3.b.b(parcel, a5);
    }

    zzt(String str, IBinder iBinder, boolean z5, boolean z6) {
        this.f13075a = str;
        E e5 = null;
        if (iBinder != null) {
            try {
                P3.a c5 = z3.K.g(iBinder).c();
                byte[] bArr = c5 == null ? null : (byte[]) P3.b.k(c5);
                if (bArr != null) {
                    e5 = new E(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e6) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e6);
            }
        }
        this.f13076b = e5;
        this.f13077c = z5;
        this.f13078d = z6;
    }
}
