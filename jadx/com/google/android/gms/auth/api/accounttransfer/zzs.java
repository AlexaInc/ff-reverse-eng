package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.List;
import java.util.Map;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new b();

    /* renamed from: g, reason: collision with root package name */
    private static final C2504a f12443g;

    /* renamed from: a, reason: collision with root package name */
    final int f12444a;

    /* renamed from: b, reason: collision with root package name */
    private List f12445b;

    /* renamed from: c, reason: collision with root package name */
    private List f12446c;

    /* renamed from: d, reason: collision with root package name */
    private List f12447d;

    /* renamed from: e, reason: collision with root package name */
    private List f12448e;

    /* renamed from: f, reason: collision with root package name */
    private List f12449f;

    static {
        C2504a c2504a = new C2504a();
        f12443g = c2504a;
        c2504a.put("registered", FastJsonResponse.Field.N2("registered", 2));
        c2504a.put("in_progress", FastJsonResponse.Field.N2("in_progress", 3));
        c2504a.put("success", FastJsonResponse.Field.N2("success", 4));
        c2504a.put("failed", FastJsonResponse.Field.N2("failed", 5));
        c2504a.put("escrowed", FastJsonResponse.Field.N2("escrowed", 6));
    }

    zzs(int i5, List list, List list2, List list3, List list4, List list5) {
        this.f12444a = i5;
        this.f12445b = list;
        this.f12446c = list2;
        this.f12447d = list3;
        this.f12448e = list4;
        this.f12449f = list5;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map i() {
        return f12443g;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object l(FastJsonResponse.Field field) {
        switch (field.O2()) {
            case 1:
                return Integer.valueOf(this.f12444a);
            case 2:
                return this.f12445b;
            case 3:
                return this.f12446c;
            case 4:
                return this.f12447d;
            case 5:
                return this.f12448e;
            case 6:
                return this.f12449f;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.O2());
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(FastJsonResponse.Field field) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12444a);
        A3.b.y(parcel, 2, this.f12445b, false);
        A3.b.y(parcel, 3, this.f12446c, false);
        A3.b.y(parcel, 4, this.f12447d, false);
        A3.b.y(parcel, 5, this.f12448e, false);
        A3.b.y(parcel, 6, this.f12449f, false);
        A3.b.b(parcel, a5);
    }
}
