package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1274b {

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.common.collect.k f17666d = com.google.common.collect.k.q("_syn", "_err", "_el");

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f17667a;

    /* renamed from: b, reason: collision with root package name */
    private final long f17668b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f17669c;

    public C1274b(java.lang.String str, long j9, java.util.Map map) {
        this.f17667a = str;
        this.f17668b = j9;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.f17669c = hashMap;
        if (map != null) {
            hashMap.putAll(map);
        }
    }

    public static java.lang.Object d(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (f17666d.contains(str) && (obj2 instanceof java.lang.Double)) {
            return java.lang.Long.valueOf(java.lang.Math.round(((java.lang.Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (obj instanceof java.lang.String) {
                return obj2;
            }
            if (obj != null) {
                return obj;
            }
        } else if (!(obj instanceof java.lang.Double)) {
            if (obj instanceof java.lang.Long) {
                return java.lang.Long.valueOf(java.lang.Math.round(((java.lang.Double) obj2).doubleValue()));
            }
            if (obj instanceof java.lang.String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    public final long a() {
        return this.f17668b;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final com.google.android.gms.internal.measurement.C1274b clone() {
        return new com.google.android.gms.internal.measurement.C1274b(this.f17667a, this.f17668b, new java.util.HashMap(this.f17669c));
    }

    public final java.lang.Object c(java.lang.String str) {
        java.util.Map map = this.f17669c;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final java.lang.String e() {
        return this.f17667a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.C1274b)) {
            return false;
        }
        com.google.android.gms.internal.measurement.C1274b c1274b = (com.google.android.gms.internal.measurement.C1274b) obj;
        if (this.f17668b == c1274b.f17668b && this.f17667a.equals(c1274b.f17667a)) {
            return this.f17669c.equals(c1274b.f17669c);
        }
        return false;
    }

    public final java.util.Map f() {
        return this.f17669c;
    }

    public final void g(java.lang.String str) {
        this.f17667a = str;
    }

    public final void h(java.lang.String str, java.lang.Object obj) {
        if (obj == null) {
            this.f17669c.remove(str);
        } else {
            java.util.Map map = this.f17669c;
            map.put(str, d(str, map.get(str), obj));
        }
    }

    public final int hashCode() {
        int hashCode = this.f17667a.hashCode() * 31;
        long j9 = this.f17668b;
        return ((hashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f17669c.hashCode();
    }

    public final java.lang.String toString() {
        return "Event{name='" + this.f17667a + "', timestamp=" + this.f17668b + ", params=" + this.f17669c.toString() + "}";
    }
}
