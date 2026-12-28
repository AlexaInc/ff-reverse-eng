package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import j$.util.Objects;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1406x {

    /* renamed from: f, reason: collision with root package name */
    public static final C1406x f16654f = new C1406x((Boolean) null, 100, (Boolean) null, (String) null);

    /* renamed from: a, reason: collision with root package name */
    private final int f16655a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16656b;

    /* renamed from: c, reason: collision with root package name */
    private final Boolean f16657c;

    /* renamed from: d, reason: collision with root package name */
    private final String f16658d;

    /* renamed from: e, reason: collision with root package name */
    private final EnumMap f16659e;

    C1406x(Boolean bool, int i5, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(r4.I.class);
        this.f16659e = enumMap;
        enumMap.put((EnumMap) r4.I.AD_USER_DATA, (r4.I) C1417y3.h(bool));
        this.f16655a = i5;
        this.f16656b = l();
        this.f16657c = bool2;
        this.f16658d = str;
    }

    public static C1406x c(Bundle bundle, int i5) {
        if (bundle == null) {
            return new C1406x((Boolean) null, i5, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(r4.I.class);
        for (r4.I i6 : EnumC1410x3.DMA.b()) {
            enumMap.put((EnumMap) i6, (r4.I) C1417y3.d(bundle.getString(i6.f22933a)));
        }
        return new C1406x(enumMap, i5, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    static C1406x d(r4.H h5, int i5) {
        EnumMap enumMap = new EnumMap(r4.I.class);
        enumMap.put((EnumMap) r4.I.AD_USER_DATA, (r4.I) h5);
        return new C1406x(enumMap, -10, (Boolean) null, (String) null);
    }

    public static C1406x e(String str) {
        if (str == null || str.length() <= 0) {
            return f16654f;
        }
        String[] split = str.split(":");
        int parseInt = Integer.parseInt(split[0]);
        EnumMap enumMap = new EnumMap(r4.I.class);
        r4.I[] b5 = EnumC1410x3.DMA.b();
        int length = b5.length;
        int i5 = 1;
        int i6 = 0;
        while (i6 < length) {
            enumMap.put((EnumMap) b5[i6], (r4.I) C1417y3.g(split[i5].charAt(0)));
            i6++;
            i5++;
        }
        return new C1406x(enumMap, parseInt, (Boolean) null, (String) null);
    }

    public static Boolean g(Bundle bundle) {
        r4.H d5;
        if (bundle == null || (d5 = C1417y3.d(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int ordinal = d5.ordinal();
        if (ordinal == 2) {
            return Boolean.FALSE;
        }
        if (ordinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    private final String l() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f16655a);
        for (r4.I i5 : EnumC1410x3.DMA.b()) {
            sb.append(":");
            sb.append(C1417y3.a((r4.H) this.f16659e.get(i5)));
        }
        return sb.toString();
    }

    public final int a() {
        return this.f16655a;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f16659e.entrySet()) {
            String o5 = C1417y3.o((r4.H) entry.getValue());
            if (o5 != null) {
                bundle.putString(((r4.I) entry.getKey()).f22933a, o5);
            }
        }
        Boolean bool = this.f16657c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.f16658d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1406x)) {
            return false;
        }
        C1406x c1406x = (C1406x) obj;
        if (this.f16656b.equalsIgnoreCase(c1406x.f16656b) && Objects.equals(this.f16657c, c1406x.f16657c)) {
            return Objects.equals(this.f16658d, c1406x.f16658d);
        }
        return false;
    }

    public final r4.H f() {
        r4.H h5 = (r4.H) this.f16659e.get(r4.I.AD_USER_DATA);
        return h5 == null ? r4.H.UNINITIALIZED : h5;
    }

    public final Boolean h() {
        return this.f16657c;
    }

    public final int hashCode() {
        Boolean bool = this.f16657c;
        int i5 = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.f16658d;
        return this.f16656b.hashCode() + (i5 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final String i() {
        return this.f16658d;
    }

    public final String j() {
        return this.f16656b;
    }

    public final boolean k() {
        Iterator it = this.f16659e.values().iterator();
        while (it.hasNext()) {
            if (((r4.H) it.next()) != r4.H.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(C1417y3.n(this.f16655a));
        for (r4.I i5 : EnumC1410x3.DMA.b()) {
            sb.append(",");
            sb.append(i5.f22933a);
            sb.append("=");
            r4.H h5 = (r4.H) this.f16659e.get(i5);
            if (h5 == null) {
                sb.append("uninitialized");
            } else {
                int ordinal = h5.ordinal();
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
        Boolean bool = this.f16657c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f16658d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    private C1406x(EnumMap enumMap, int i5, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(r4.I.class);
        this.f16659e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f16655a = i5;
        this.f16656b = l();
        this.f16657c = bool;
        this.f16658d = str;
    }
}
