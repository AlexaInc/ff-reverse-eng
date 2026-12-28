package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = new c();

    /* renamed from: g, reason: collision with root package name */
    private static final HashMap f12450g;

    /* renamed from: a, reason: collision with root package name */
    final Set f12451a;

    /* renamed from: b, reason: collision with root package name */
    final int f12452b;

    /* renamed from: c, reason: collision with root package name */
    private zzw f12453c;

    /* renamed from: d, reason: collision with root package name */
    private String f12454d;

    /* renamed from: e, reason: collision with root package name */
    private String f12455e;

    /* renamed from: f, reason: collision with root package name */
    private String f12456f;

    static {
        HashMap hashMap = new HashMap();
        f12450g = hashMap;
        hashMap.put("authenticatorInfo", FastJsonResponse.Field.J2("authenticatorInfo", 2, zzw.class));
        hashMap.put("signature", FastJsonResponse.Field.M2("signature", 3));
        hashMap.put("package", FastJsonResponse.Field.M2("package", 4));
    }

    zzu(Set set, int i5, zzw zzwVar, String str, String str2, String str3) {
        this.f12451a = set;
        this.f12452b = i5;
        this.f12453c = zzwVar;
        this.f12454d = str;
        this.f12455e = str2;
        this.f12456f = str3;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map i() {
        return f12450g;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object l(FastJsonResponse.Field field) {
        int O22 = field.O2();
        if (O22 == 1) {
            return Integer.valueOf(this.f12452b);
        }
        if (O22 == 2) {
            return this.f12453c;
        }
        if (O22 == 3) {
            return this.f12454d;
        }
        if (O22 == 4) {
            return this.f12455e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.O2());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(FastJsonResponse.Field field) {
        return this.f12451a.contains(Integer.valueOf(field.O2()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        Set set = this.f12451a;
        if (set.contains(1)) {
            A3.b.n(parcel, 1, this.f12452b);
        }
        if (set.contains(2)) {
            A3.b.u(parcel, 2, this.f12453c, i5, true);
        }
        if (set.contains(3)) {
            A3.b.w(parcel, 3, this.f12454d, true);
        }
        if (set.contains(4)) {
            A3.b.w(parcel, 4, this.f12455e, true);
        }
        if (set.contains(5)) {
            A3.b.w(parcel, 5, this.f12456f, true);
        }
        A3.b.b(parcel, a5);
    }
}
