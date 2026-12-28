package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzo extends zzbz {
    public static final Parcelable.Creator<zzo> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    private static final HashMap f12437f;

    /* renamed from: a, reason: collision with root package name */
    final Set f12438a;

    /* renamed from: b, reason: collision with root package name */
    final int f12439b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList f12440c;

    /* renamed from: d, reason: collision with root package name */
    private int f12441d;

    /* renamed from: e, reason: collision with root package name */
    private zzs f12442e;

    static {
        HashMap hashMap = new HashMap();
        f12437f = hashMap;
        hashMap.put("authenticatorData", FastJsonResponse.Field.K2("authenticatorData", 2, zzu.class));
        hashMap.put("progress", FastJsonResponse.Field.J2("progress", 4, zzs.class));
    }

    zzo(Set set, int i5, ArrayList arrayList, int i6, zzs zzsVar) {
        this.f12438a = set;
        this.f12439b = i5;
        this.f12440c = arrayList;
        this.f12441d = i6;
        this.f12442e = zzsVar;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map i() {
        return f12437f;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object l(FastJsonResponse.Field field) {
        int O22 = field.O2();
        if (O22 == 1) {
            return Integer.valueOf(this.f12439b);
        }
        if (O22 == 2) {
            return this.f12440c;
        }
        if (O22 == 4) {
            return this.f12442e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.O2());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(FastJsonResponse.Field field) {
        return this.f12438a.contains(Integer.valueOf(field.O2()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        Set set = this.f12438a;
        if (set.contains(1)) {
            A3.b.n(parcel, 1, this.f12439b);
        }
        if (set.contains(2)) {
            A3.b.A(parcel, 2, this.f12440c, true);
        }
        if (set.contains(3)) {
            A3.b.n(parcel, 3, this.f12441d);
        }
        if (set.contains(4)) {
            A3.b.u(parcel, 4, this.f12442e, i5, true);
        }
        A3.b.b(parcel, a5);
    }
}
