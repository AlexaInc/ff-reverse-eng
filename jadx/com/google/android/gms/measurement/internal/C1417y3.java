package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.y3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1417y3 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1417y3 f16682c = new C1417y3(null, null, 100);

    /* renamed from: a, reason: collision with root package name */
    private final EnumMap f16683a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16684b;

    public C1417y3(Boolean bool, Boolean bool2, int i5) {
        EnumMap enumMap = new EnumMap(r4.I.class);
        this.f16683a = enumMap;
        enumMap.put((EnumMap) r4.I.AD_STORAGE, (r4.I) h(null));
        enumMap.put((EnumMap) r4.I.ANALYTICS_STORAGE, (r4.I) h(null));
        this.f16684b = i5;
    }

    static char a(r4.H h5) {
        if (h5 == null) {
            return '-';
        }
        int ordinal = h5.ordinal();
        if (ordinal == 1) {
            return '+';
        }
        if (ordinal != 2) {
            return ordinal != 3 ? '-' : '1';
        }
        return '0';
    }

    static r4.H d(String str) {
        return str == null ? r4.H.UNINITIALIZED : str.equals("granted") ? r4.H.GRANTED : str.equals("denied") ? r4.H.DENIED : r4.H.UNINITIALIZED;
    }

    static r4.H g(char c5) {
        return c5 != '+' ? c5 != '0' ? c5 != '1' ? r4.H.UNINITIALIZED : r4.H.GRANTED : r4.H.DENIED : r4.H.POLICY;
    }

    static r4.H h(Boolean bool) {
        return bool == null ? r4.H.UNINITIALIZED : bool.booleanValue() ? r4.H.GRANTED : r4.H.DENIED;
    }

    public static C1417y3 i(Bundle bundle, int i5) {
        r4.I[] iArr;
        if (bundle == null) {
            return new C1417y3(null, null, i5);
        }
        EnumMap enumMap = new EnumMap(r4.I.class);
        iArr = EnumC1410x3.STORAGE.f16669a;
        for (r4.I i6 : iArr) {
            enumMap.put((EnumMap) i6, (r4.I) d(bundle.getString(i6.f22933a)));
        }
        return new C1417y3(enumMap, i5);
    }

    public static C1417y3 j(r4.H h5, r4.H h6, int i5) {
        EnumMap enumMap = new EnumMap(r4.I.class);
        enumMap.put((EnumMap) r4.I.AD_STORAGE, (r4.I) h5);
        enumMap.put((EnumMap) r4.I.ANALYTICS_STORAGE, (r4.I) h6);
        return new C1417y3(enumMap, -10);
    }

    public static C1417y3 k(String str, int i5) {
        EnumMap enumMap = new EnumMap(r4.I.class);
        r4.I[] b5 = EnumC1410x3.STORAGE.b();
        for (int i6 = 0; i6 < b5.length; i6++) {
            String str2 = str == null ? "" : str;
            r4.I i7 = b5[i6];
            int i8 = i6 + 2;
            if (i8 < str2.length()) {
                enumMap.put((EnumMap) i7, (r4.I) g(str2.charAt(i8)));
            } else {
                enumMap.put((EnumMap) i7, (r4.I) r4.H.UNINITIALIZED);
            }
        }
        return new C1417y3(enumMap, i5);
    }

    static String n(int i5) {
        return i5 != -30 ? i5 != -20 ? i5 != -10 ? i5 != 0 ? i5 != 30 ? i5 != 90 ? i5 != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    static String o(r4.H h5) {
        int ordinal = h5.ordinal();
        if (ordinal == 2) {
            return "denied";
        }
        if (ordinal != 3) {
            return null;
        }
        return "granted";
    }

    public static boolean s(int i5, int i6) {
        int i7 = -30;
        if (i5 == -20) {
            if (i6 == -30) {
                return true;
            }
            i5 = -20;
        }
        if (i5 != -30) {
            i7 = i5;
        } else if (i6 == -20) {
            return true;
        }
        return i7 == i6 || i5 < i6;
    }

    public final int b() {
        return this.f16684b;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f16683a.entrySet()) {
            String o5 = o((r4.H) entry.getValue());
            if (o5 != null) {
                bundle.putString(((r4.I) entry.getKey()).f22933a, o5);
            }
        }
        return bundle;
    }

    public final r4.H e() {
        r4.H h5 = (r4.H) this.f16683a.get(r4.I.AD_STORAGE);
        return h5 == null ? r4.H.UNINITIALIZED : h5;
    }

    public final boolean equals(Object obj) {
        r4.I[] iArr;
        if (!(obj instanceof C1417y3)) {
            return false;
        }
        C1417y3 c1417y3 = (C1417y3) obj;
        iArr = EnumC1410x3.STORAGE.f16669a;
        for (r4.I i5 : iArr) {
            if (this.f16683a.get(i5) != c1417y3.f16683a.get(i5)) {
                return false;
            }
        }
        return this.f16684b == c1417y3.f16684b;
    }

    public final r4.H f() {
        r4.H h5 = (r4.H) this.f16683a.get(r4.I.ANALYTICS_STORAGE);
        return h5 == null ? r4.H.UNINITIALIZED : h5;
    }

    public final int hashCode() {
        Iterator it = this.f16683a.values().iterator();
        int i5 = this.f16684b * 17;
        while (it.hasNext()) {
            i5 = (i5 * 31) + ((r4.H) it.next()).hashCode();
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.C1417y3 l(com.google.android.gms.measurement.internal.C1417y3 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<r4.I> r1 = r4.I.class
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.x3 r1 = com.google.android.gms.measurement.internal.EnumC1410x3.STORAGE
            r4.I[] r1 = com.google.android.gms.measurement.internal.EnumC1410x3.a(r1)
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L4a
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f16683a
            java.lang.Object r5 = r5.get(r4)
            r4.H r5 = (r4.H) r5
            java.util.EnumMap r6 = r9.f16683a
            java.lang.Object r6 = r6.get(r4)
            r4.H r6 = (r4.H) r6
            if (r5 != 0) goto L26
            goto L33
        L26:
            if (r6 == 0) goto L42
            r4.H r7 = r4.H.UNINITIALIZED
            if (r5 != r7) goto L2d
            goto L33
        L2d:
            if (r6 == r7) goto L42
            r4.H r7 = r4.H.POLICY
            if (r5 != r7) goto L35
        L33:
            r5 = r6
            goto L42
        L35:
            if (r6 == r7) goto L42
            r4.H r7 = r4.H.DENIED
            if (r5 == r7) goto L41
            if (r6 != r7) goto L3e
            goto L41
        L3e:
            r4.H r5 = r4.H.GRANTED
            goto L42
        L41:
            r5 = r7
        L42:
            if (r5 == 0) goto L47
            r0.put(r4, r5)
        L47:
            int r3 = r3 + 1
            goto Lf
        L4a:
            com.google.android.gms.measurement.internal.y3 r9 = new com.google.android.gms.measurement.internal.y3
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1417y3.l(com.google.android.gms.measurement.internal.y3):com.google.android.gms.measurement.internal.y3");
    }

    public final C1417y3 m(C1417y3 c1417y3) {
        r4.I[] iArr;
        EnumMap enumMap = new EnumMap(r4.I.class);
        iArr = EnumC1410x3.STORAGE.f16669a;
        for (r4.I i5 : iArr) {
            r4.H h5 = (r4.H) this.f16683a.get(i5);
            if (h5 == r4.H.UNINITIALIZED) {
                h5 = (r4.H) c1417y3.f16683a.get(i5);
            }
            if (h5 != null) {
                enumMap.put((EnumMap) i5, (r4.I) h5);
            }
        }
        return new C1417y3(enumMap, this.f16684b);
    }

    public final String p() {
        int ordinal;
        StringBuilder sb = new StringBuilder("G1");
        for (r4.I i5 : EnumC1410x3.STORAGE.b()) {
            r4.H h5 = (r4.H) this.f16683a.get(i5);
            char c5 = '-';
            if (h5 != null && (ordinal = h5.ordinal()) != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c5 = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c5 = '1';
            }
            sb.append(c5);
        }
        return sb.toString();
    }

    public final String q() {
        StringBuilder sb = new StringBuilder("G1");
        for (r4.I i5 : EnumC1410x3.STORAGE.b()) {
            sb.append(a((r4.H) this.f16683a.get(i5)));
        }
        return sb.toString();
    }

    public final boolean r(r4.I i5) {
        return ((r4.H) this.f16683a.get(i5)) != r4.H.DENIED;
    }

    public final boolean t() {
        Iterator it = this.f16683a.values().iterator();
        while (it.hasNext()) {
            if (((r4.H) it.next()) != r4.H.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        r4.I[] iArr;
        StringBuilder sb = new StringBuilder("source=");
        sb.append(n(this.f16684b));
        iArr = EnumC1410x3.STORAGE.f16669a;
        for (r4.I i5 : iArr) {
            sb.append(",");
            sb.append(i5.f22933a);
            sb.append("=");
            r4.H h5 = (r4.H) this.f16683a.get(i5);
            if (h5 == null) {
                h5 = r4.H.UNINITIALIZED;
            }
            sb.append(h5);
        }
        return sb.toString();
    }

    public final boolean u(C1417y3 c1417y3) {
        EnumMap enumMap = this.f16683a;
        for (r4.I i5 : (r4.I[]) enumMap.keySet().toArray(new r4.I[0])) {
            r4.H h5 = (r4.H) enumMap.get(i5);
            r4.H h6 = (r4.H) c1417y3.f16683a.get(i5);
            r4.H h7 = r4.H.DENIED;
            if (h5 == h7 && h6 != h7) {
                return true;
            }
        }
        return false;
    }

    private C1417y3(EnumMap enumMap, int i5) {
        EnumMap enumMap2 = new EnumMap(r4.I.class);
        this.f16683a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f16684b = i5;
    }
}
