package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    final int f13017a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f13018b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13019c;

    zan(int i5, ArrayList arrayList, String str) {
        this.f13017a = i5;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            zal zalVar = (zal) arrayList.get(i6);
            String str2 = zalVar.f13012b;
            HashMap hashMap2 = new HashMap();
            int size2 = ((ArrayList) AbstractC2546k.l(zalVar.f13013c)).size();
            for (int i7 = 0; i7 < size2; i7++) {
                zam zamVar = (zam) zalVar.f13013c.get(i7);
                hashMap2.put(zamVar.f13015b, zamVar.f13016c);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f13018b = hashMap;
        this.f13019c = (String) AbstractC2546k.l(str);
        K2();
    }

    public final String I2() {
        return this.f13019c;
    }

    public final Map J2(String str) {
        return (Map) this.f13018b.get(str);
    }

    public final void K2() {
        Iterator it = this.f13018b.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.f13018b.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).U2(this);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f13018b.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) this.f13018b.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f13017a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f13018b.keySet()) {
            arrayList.add(new zal(str, (Map) this.f13018b.get(str)));
        }
        A3.b.A(parcel, 2, arrayList, false);
        A3.b.w(parcel, 3, this.f13019c, false);
        A3.b.b(parcel, a5);
    }
}
