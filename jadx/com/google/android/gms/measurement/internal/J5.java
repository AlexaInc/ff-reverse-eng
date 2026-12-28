package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C1017m3;
import java.util.Collections;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J5 {

    /* renamed from: a, reason: collision with root package name */
    private final String f15846a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f15847b;

    /* renamed from: c, reason: collision with root package name */
    private final r4.a0 f15848c;

    /* renamed from: d, reason: collision with root package name */
    private final C1017m3 f15849d;

    J5(String str, Map map, r4.a0 a0Var, C1017m3 c1017m3) {
        this.f15846a = str;
        this.f15847b = map;
        this.f15848c = a0Var;
        this.f15849d = c1017m3;
    }

    public final r4.a0 a() {
        return this.f15848c;
    }

    public final C1017m3 b() {
        return this.f15849d;
    }

    public final String c() {
        return this.f15846a;
    }

    public final Map d() {
        Map map = this.f15847b;
        return map == null ? Collections.EMPTY_MAP : map;
    }
}
