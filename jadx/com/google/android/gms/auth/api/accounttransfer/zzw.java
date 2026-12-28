package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = new d();

    /* renamed from: h, reason: collision with root package name */
    private static final HashMap f12457h;

    /* renamed from: a, reason: collision with root package name */
    final Set f12458a;

    /* renamed from: b, reason: collision with root package name */
    final int f12459b;

    /* renamed from: c, reason: collision with root package name */
    private String f12460c;

    /* renamed from: d, reason: collision with root package name */
    private int f12461d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f12462e;

    /* renamed from: f, reason: collision with root package name */
    private PendingIntent f12463f;

    /* renamed from: g, reason: collision with root package name */
    private DeviceMetaData f12464g;

    static {
        HashMap hashMap = new HashMap();
        f12457h = hashMap;
        hashMap.put("accountType", FastJsonResponse.Field.M2("accountType", 2));
        hashMap.put("status", FastJsonResponse.Field.L2("status", 3));
        hashMap.put("transferBytes", FastJsonResponse.Field.I2("transferBytes", 4));
    }

    zzw(Set set, int i5, String str, int i6, byte[] bArr, PendingIntent pendingIntent, DeviceMetaData deviceMetaData) {
        this.f12458a = set;
        this.f12459b = i5;
        this.f12460c = str;
        this.f12461d = i6;
        this.f12462e = bArr;
        this.f12463f = pendingIntent;
        this.f12464g = deviceMetaData;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map i() {
        return f12457h;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object l(FastJsonResponse.Field field) {
        int O22 = field.O2();
        if (O22 == 1) {
            return Integer.valueOf(this.f12459b);
        }
        if (O22 == 2) {
            return this.f12460c;
        }
        if (O22 == 3) {
            return Integer.valueOf(this.f12461d);
        }
        if (O22 == 4) {
            return this.f12462e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.O2());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(FastJsonResponse.Field field) {
        return this.f12458a.contains(Integer.valueOf(field.O2()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        Set set = this.f12458a;
        if (set.contains(1)) {
            A3.b.n(parcel, 1, this.f12459b);
        }
        if (set.contains(2)) {
            A3.b.w(parcel, 2, this.f12460c, true);
        }
        if (set.contains(3)) {
            A3.b.n(parcel, 3, this.f12461d);
        }
        if (set.contains(4)) {
            A3.b.g(parcel, 4, this.f12462e, true);
        }
        if (set.contains(5)) {
            A3.b.u(parcel, 5, this.f12463f, i5, true);
        }
        if (set.contains(6)) {
            A3.b.u(parcel, 6, this.f12464g, i5, true);
        }
        A3.b.b(parcel, a5);
    }
}
