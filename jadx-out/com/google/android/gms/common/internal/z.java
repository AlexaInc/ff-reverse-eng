package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class z implements android.os.Parcelable.Creator {
    static void a(com.google.android.gms.common.internal.GetServiceRequest getServiceRequest, android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, getServiceRequest.f15910a);
        A3.b.n(parcel, 2, getServiceRequest.f15911b);
        A3.b.n(parcel, 3, getServiceRequest.f15912c);
        A3.b.w(parcel, 4, getServiceRequest.f15913d, false);
        A3.b.m(parcel, 5, getServiceRequest.f15914e, false);
        A3.b.z(parcel, 6, getServiceRequest.f15915f, i9, false);
        A3.b.f(parcel, 7, getServiceRequest.f15916g, false);
        A3.b.u(parcel, 8, getServiceRequest.f15917h, i9, false);
        A3.b.z(parcel, 10, getServiceRequest.f15918i, i9, false);
        A3.b.z(parcel, 11, getServiceRequest.f15919j, i9, false);
        A3.b.c(parcel, 12, getServiceRequest.f15920k);
        A3.b.n(parcel, 13, getServiceRequest.f15921l);
        A3.b.c(parcel, 14, getServiceRequest.f15922v);
        A3.b.w(parcel, 15, getServiceRequest.I2(), false);
        A3.b.b(parcel, a9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.api.Scope[] scopeArr = com.google.android.gms.common.internal.GetServiceRequest.f15908x;
        android.os.Bundle bundle = new android.os.Bundle();
        com.google.android.gms.common.Feature[] featureArr = com.google.android.gms.common.internal.GetServiceRequest.f15909y;
        com.google.android.gms.common.Feature[] featureArr2 = featureArr;
        java.lang.String str = null;
        android.os.IBinder iBinder = null;
        android.accounts.Account account = null;
        java.lang.String str2 = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z9 = false;
        int i12 = 0;
        boolean z10 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 3:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case 4:
                    str = A3.a.q(parcel, D9);
                    break;
                case 5:
                    iBinder = A3.a.E(parcel, D9);
                    break;
                case 6:
                    scopeArr = (com.google.android.gms.common.api.Scope[]) A3.a.t(parcel, D9, com.google.android.gms.common.api.Scope.CREATOR);
                    break;
                case 7:
                    bundle = A3.a.f(parcel, D9);
                    break;
                case 8:
                    account = (android.accounts.Account) A3.a.p(parcel, D9, android.accounts.Account.CREATOR);
                    break;
                case 9:
                default:
                    A3.a.L(parcel, D9);
                    break;
                case 10:
                    featureArr = (com.google.android.gms.common.Feature[]) A3.a.t(parcel, D9, com.google.android.gms.common.Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (com.google.android.gms.common.Feature[]) A3.a.t(parcel, D9, com.google.android.gms.common.Feature.CREATOR);
                    break;
                case 12:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 13:
                    i12 = A3.a.F(parcel, D9);
                    break;
                case 14:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 15:
                    str2 = A3.a.q(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.internal.GetServiceRequest(i9, i10, i11, str, iBinder, scopeArr, bundle, account, featureArr, featureArr2, z9, i12, z10, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.internal.GetServiceRequest[i9];
    }
}
