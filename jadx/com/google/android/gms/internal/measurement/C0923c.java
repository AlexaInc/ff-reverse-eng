package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0923c {

    /* renamed from: a, reason: collision with root package name */
    private C0914b f14592a;

    /* renamed from: b, reason: collision with root package name */
    private C0914b f14593b;

    /* renamed from: c, reason: collision with root package name */
    private final List f14594c;

    public C0923c() {
        this.f14592a = new C0914b("", 0L, null);
        this.f14593b = new C0914b("", 0L, null);
        this.f14594c = new ArrayList();
    }

    public final C0914b a() {
        return this.f14592a;
    }

    public final C0914b b() {
        return this.f14593b;
    }

    public final List c() {
        return this.f14594c;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C0923c c0923c = new C0923c(this.f14592a.clone());
        Iterator it = this.f14594c.iterator();
        while (it.hasNext()) {
            c0923c.f14594c.add(((C0914b) it.next()).clone());
        }
        return c0923c;
    }

    public final void d(C0914b c0914b) {
        this.f14592a = c0914b;
        this.f14593b = c0914b.clone();
        this.f14594c.clear();
    }

    public final void e(String str, long j5, Map map) {
        HashMap hashMap = new HashMap();
        for (String str2 : map.keySet()) {
            hashMap.put(str2, C0914b.d(str2, this.f14592a.c(str2), map.get(str2)));
        }
        this.f14594c.add(new C0914b(str, j5, hashMap));
    }

    public final void f(C0914b c0914b) {
        this.f14593b = c0914b;
    }

    public C0923c(C0914b c0914b) {
        this.f14592a = c0914b;
        this.f14593b = c0914b.clone();
        this.f14594c = new ArrayList();
    }
}
