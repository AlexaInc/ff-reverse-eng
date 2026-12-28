package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1766x {

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.measurement.internal.C1766x f19737f = new com.google.android.gms.measurement.internal.C1766x((java.lang.Boolean) null, 100, (java.lang.Boolean) null, (java.lang.String) null);

    /* renamed from: a, reason: collision with root package name */
    private final int f19738a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f19739b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Boolean f19740c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f19741d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.EnumMap f19742e;

    C1766x(java.lang.Boolean bool, int i9, java.lang.Boolean bool2, java.lang.String str) {
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        this.f19742e = enumMap;
        enumMap.put((java.util.EnumMap) r4.I.AD_USER_DATA, (r4.I) com.google.android.gms.measurement.internal.C1777y3.h(bool));
        this.f19738a = i9;
        this.f19739b = l();
        this.f19740c = bool2;
        this.f19741d = str;
    }

    public static com.google.android.gms.measurement.internal.C1766x c(android.os.Bundle bundle, int i9) {
        if (bundle == null) {
            return new com.google.android.gms.measurement.internal.C1766x((java.lang.Boolean) null, i9, (java.lang.Boolean) null, (java.lang.String) null);
        }
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        for (r4.I i10 : com.google.android.gms.measurement.internal.EnumC1770x3.DMA.b()) {
            enumMap.put((java.util.EnumMap) i10, (r4.I) com.google.android.gms.measurement.internal.C1777y3.d(bundle.getString(i10.f30481a)));
        }
        return new com.google.android.gms.measurement.internal.C1766x(enumMap, i9, bundle.containsKey("is_dma_region") ? java.lang.Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    static com.google.android.gms.measurement.internal.C1766x d(r4.H h9, int i9) {
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        enumMap.put((java.util.EnumMap) r4.I.AD_USER_DATA, (r4.I) h9);
        return new com.google.android.gms.measurement.internal.C1766x(enumMap, -10, (java.lang.Boolean) null, (java.lang.String) null);
    }

    public static com.google.android.gms.measurement.internal.C1766x e(java.lang.String str) {
        if (str == null || str.length() <= 0) {
            return f19737f;
        }
        java.lang.String[] split = str.split(":");
        int parseInt = java.lang.Integer.parseInt(split[0]);
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        r4.I[] b9 = com.google.android.gms.measurement.internal.EnumC1770x3.DMA.b();
        int length = b9.length;
        int i9 = 1;
        int i10 = 0;
        while (i10 < length) {
            enumMap.put((java.util.EnumMap) b9[i10], (r4.I) com.google.android.gms.measurement.internal.C1777y3.g(split[i9].charAt(0)));
            i10++;
            i9++;
        }
        return new com.google.android.gms.measurement.internal.C1766x(enumMap, parseInt, (java.lang.Boolean) null, (java.lang.String) null);
    }

    public static java.lang.Boolean g(android.os.Bundle bundle) {
        r4.H d9;
        if (bundle == null || (d9 = com.google.android.gms.measurement.internal.C1777y3.d(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int ordinal = d9.ordinal();
        if (ordinal == 2) {
            return java.lang.Boolean.FALSE;
        }
        if (ordinal != 3) {
            return null;
        }
        return java.lang.Boolean.TRUE;
    }

    private final java.lang.String l() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.f19738a);
        for (r4.I i9 : com.google.android.gms.measurement.internal.EnumC1770x3.DMA.b()) {
            sb.append(":");
            sb.append(com.google.android.gms.measurement.internal.C1777y3.a((r4.H) this.f19742e.get(i9)));
        }
        return sb.toString();
    }

    public final int a() {
        return this.f19738a;
    }

    public final android.os.Bundle b() {
        android.os.Bundle bundle = new android.os.Bundle();
        for (java.util.Map.Entry entry : this.f19742e.entrySet()) {
            java.lang.String o9 = com.google.android.gms.measurement.internal.C1777y3.o((r4.H) entry.getValue());
            if (o9 != null) {
                bundle.putString(((r4.I) entry.getKey()).f30481a, o9);
            }
        }
        java.lang.Boolean bool = this.f19740c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        java.lang.String str = this.f19741d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.measurement.internal.C1766x)) {
            return false;
        }
        com.google.android.gms.measurement.internal.C1766x c1766x = (com.google.android.gms.measurement.internal.C1766x) obj;
        if (this.f19739b.equalsIgnoreCase(c1766x.f19739b) && j$.util.Objects.equals(this.f19740c, c1766x.f19740c)) {
            return j$.util.Objects.equals(this.f19741d, c1766x.f19741d);
        }
        return false;
    }

    public final r4.H f() {
        r4.H h9 = (r4.H) this.f19742e.get(r4.I.AD_USER_DATA);
        return h9 == null ? r4.H.UNINITIALIZED : h9;
    }

    public final java.lang.Boolean h() {
        return this.f19740c;
    }

    public final int hashCode() {
        java.lang.Boolean bool = this.f19740c;
        int i9 = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        java.lang.String str = this.f19741d;
        return this.f19739b.hashCode() + (i9 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final java.lang.String i() {
        return this.f19741d;
    }

    public final java.lang.String j() {
        return this.f19739b;
    }

    public final boolean k() {
        java.util.Iterator it = this.f19742e.values().iterator();
        while (it.hasNext()) {
            if (((r4.H) it.next()) != r4.H.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("source=");
        sb.append(com.google.android.gms.measurement.internal.C1777y3.n(this.f19738a));
        for (r4.I i9 : com.google.android.gms.measurement.internal.EnumC1770x3.DMA.b()) {
            sb.append(",");
            sb.append(i9.f30481a);
            sb.append("=");
            r4.H h9 = (r4.H) this.f19742e.get(i9);
            if (h9 == null) {
                sb.append("uninitialized");
            } else {
                int ordinal = h9.ordinal();
                if (ordinal == 0) {
                    sb.append("uninitialized");
                } else if (ordinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (ordinal == 2) {
                    sb.append("denied");
                } else if (ordinal == 3) {
                    sb.append("granted");
                }
            }
        }
        java.lang.Boolean bool = this.f19740c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        java.lang.String str = this.f19741d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    private C1766x(java.util.EnumMap enumMap, int i9, java.lang.Boolean bool, java.lang.String str) {
        java.util.EnumMap enumMap2 = new java.util.EnumMap(r4.I.class);
        this.f19742e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f19738a = i9;
        this.f19739b = l();
        this.f19740c = bool;
        this.f19741d = str;
    }
}
