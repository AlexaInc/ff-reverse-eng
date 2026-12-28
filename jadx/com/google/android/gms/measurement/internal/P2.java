package com.google.android.gms.measurement.internal;

import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class P2 implements com.google.android.gms.internal.measurement.L5 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15883a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Q2 f15884b;

    P2(Q2 q22, String str) {
        this.f15883a = str;
        this.f15884b = q22;
    }

    @Override // com.google.android.gms.internal.measurement.L5
    public final String a(String str) {
        Map map;
        map = this.f15884b.f15893d;
        Map map2 = (Map) map.get(this.f15883a);
        if (map2 == null || !map2.containsKey(str)) {
            return null;
        }
        return (String) map2.get(str);
    }
}
