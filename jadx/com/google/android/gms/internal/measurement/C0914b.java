package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0914b {

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.common.collect.k f14583d = com.google.common.collect.k.q("_syn", "_err", "_el");

    /* renamed from: a, reason: collision with root package name */
    private String f14584a;

    /* renamed from: b, reason: collision with root package name */
    private final long f14585b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f14586c;

    public C0914b(String str, long j5, Map map) {
        this.f14584a = str;
        this.f14585b = j5;
        HashMap hashMap = new HashMap();
        this.f14586c = hashMap;
        if (map != null) {
            hashMap.putAll(map);
        }
    }

    public static Object d(String str, Object obj, Object obj2) {
        if (f14583d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (obj instanceof String) {
                return obj2;
            }
            if (obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    public final long a() {
        return this.f14585b;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0914b clone() {
        return new C0914b(this.f14584a, this.f14585b, new HashMap(this.f14586c));
    }

    public final Object c(String str) {
        Map map = this.f14586c;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final String e() {
        return this.f14584a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0914b)) {
            return false;
        }
        C0914b c0914b = (C0914b) obj;
        if (this.f14585b == c0914b.f14585b && this.f14584a.equals(c0914b.f14584a)) {
            return this.f14586c.equals(c0914b.f14586c);
        }
        return false;
    }

    public final Map f() {
        return this.f14586c;
    }

    public final void g(String str) {
        this.f14584a = str;
    }

    public final void h(String str, Object obj) {
        if (obj == null) {
            this.f14586c.remove(str);
        } else {
            Map map = this.f14586c;
            map.put(str, d(str, map.get(str), obj));
        }
    }

    public final int hashCode() {
        int hashCode = this.f14584a.hashCode() * 31;
        long j5 = this.f14585b;
        return ((hashCode + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f14586c.hashCode();
    }

    public final String toString() {
        return "Event{name='" + this.f14584a + "', timestamp=" + this.f14585b + ", params=" + this.f14586c.toString() + "}";
    }
}
