package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class z implements Parcelable.Creator {
    static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, getServiceRequest.f12827a);
        A3.b.n(parcel, 2, getServiceRequest.f12828b);
        A3.b.n(parcel, 3, getServiceRequest.f12829c);
        A3.b.w(parcel, 4, getServiceRequest.f12830d, false);
        A3.b.m(parcel, 5, getServiceRequest.f12831e, false);
        A3.b.z(parcel, 6, getServiceRequest.f12832f, i5, false);
        A3.b.f(parcel, 7, getServiceRequest.f12833g, false);
        A3.b.u(parcel, 8, getServiceRequest.f12834h, i5, false);
        A3.b.z(parcel, 10, getServiceRequest.f12835i, i5, false);
        A3.b.z(parcel, 11, getServiceRequest.f12836j, i5, false);
        A3.b.c(parcel, 12, getServiceRequest.f12837k);
        A3.b.n(parcel, 13, getServiceRequest.f12838l);
        A3.b.c(parcel, 14, getServiceRequest.f12839v);
        A3.b.w(parcel, 15, getServiceRequest.I2(), false);
        A3.b.b(parcel, a5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        Scope[] scopeArr = GetServiceRequest.f12825x;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f12826y;
        Feature[] featureArr2 = featureArr;
        String str = null;
        IBinder iBinder = null;
        Account account = null;
        String str2 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        boolean z5 = false;
        int i8 = 0;
        boolean z6 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 3:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 4:
                    str = A3.a.q(parcel, D5);
                    break;
                case 5:
                    iBinder = A3.a.E(parcel, D5);
                    break;
                case 6:
                    scopeArr = (Scope[]) A3.a.t(parcel, D5, Scope.CREATOR);
                    break;
                case 7:
                    bundle = A3.a.f(parcel, D5);
                    break;
                case 8:
                    account = (Account) A3.a.p(parcel, D5, Account.CREATOR);
                    break;
                case 9:
                default:
                    A3.a.L(parcel, D5);
                    break;
                case 10:
                    featureArr = (Feature[]) A3.a.t(parcel, D5, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) A3.a.t(parcel, D5, Feature.CREATOR);
                    break;
                case 12:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 13:
                    i8 = A3.a.F(parcel, D5);
                    break;
                case 14:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 15:
                    str2 = A3.a.q(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new GetServiceRequest(i5, i6, i7, str, iBinder, scopeArr, bundle, account, featureArr, featureArr2, z5, i8, z6, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new GetServiceRequest[i5];
    }
}
