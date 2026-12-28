package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.InterfaceC0819e;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new z();

    /* renamed from: x, reason: collision with root package name */
    static final Scope[] f12825x = new Scope[0];

    /* renamed from: y, reason: collision with root package name */
    static final Feature[] f12826y = new Feature[0];

    /* renamed from: a, reason: collision with root package name */
    final int f12827a;

    /* renamed from: b, reason: collision with root package name */
    final int f12828b;

    /* renamed from: c, reason: collision with root package name */
    final int f12829c;

    /* renamed from: d, reason: collision with root package name */
    String f12830d;

    /* renamed from: e, reason: collision with root package name */
    IBinder f12831e;

    /* renamed from: f, reason: collision with root package name */
    Scope[] f12832f;

    /* renamed from: g, reason: collision with root package name */
    Bundle f12833g;

    /* renamed from: h, reason: collision with root package name */
    Account f12834h;

    /* renamed from: i, reason: collision with root package name */
    Feature[] f12835i;

    /* renamed from: j, reason: collision with root package name */
    Feature[] f12836j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f12837k;

    /* renamed from: l, reason: collision with root package name */
    final int f12838l;

    /* renamed from: v, reason: collision with root package name */
    boolean f12839v;

    /* renamed from: w, reason: collision with root package name */
    private final String f12840w;

    GetServiceRequest(int i5, int i6, int i7, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z5, int i8, boolean z6, String str2) {
        scopeArr = scopeArr == null ? f12825x : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        featureArr = featureArr == null ? f12826y : featureArr;
        featureArr2 = featureArr2 == null ? f12826y : featureArr2;
        this.f12827a = i5;
        this.f12828b = i6;
        this.f12829c = i7;
        if ("com.google.android.gms".equals(str)) {
            this.f12830d = "com.google.android.gms";
        } else {
            this.f12830d = str;
        }
        if (i5 < 2) {
            this.f12834h = iBinder != null ? AbstractBinderC0815a.k(InterfaceC0819e.a.g(iBinder)) : null;
        } else {
            this.f12831e = iBinder;
            this.f12834h = account;
        }
        this.f12832f = scopeArr;
        this.f12833g = bundle;
        this.f12835i = featureArr;
        this.f12836j = featureArr2;
        this.f12837k = z5;
        this.f12838l = i8;
        this.f12839v = z6;
        this.f12840w = str2;
    }

    public String I2() {
        return this.f12840w;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        z.a(this, parcel, i5);
    }
}
