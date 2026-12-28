package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.y3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1777y3 {

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.measurement.internal.C1777y3 f19765c = new com.google.android.gms.measurement.internal.C1777y3(null, null, 100);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.EnumMap f19766a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19767b;

    public C1777y3(java.lang.Boolean bool, java.lang.Boolean bool2, int i9) {
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        this.f19766a = enumMap;
        enumMap.put((java.util.EnumMap) r4.I.AD_STORAGE, (r4.I) h(null));
        enumMap.put((java.util.EnumMap) r4.I.ANALYTICS_STORAGE, (r4.I) h(null));
        this.f19767b = i9;
    }

    static char a(r4.H h9) {
        if (h9 == null) {
            return '-';
        }
        int ordinal = h9.ordinal();
        if (ordinal == 1) {
            return '+';
        }
        if (ordinal != 2) {
            return ordinal != 3 ? '-' : '1';
        }
        return '0';
    }

    static r4.H d(java.lang.String str) {
        return str == null ? r4.H.UNINITIALIZED : str.equals("granted") ? r4.H.GRANTED : str.equals("denied") ? r4.H.DENIED : r4.H.UNINITIALIZED;
    }

    static r4.H g(char c9) {
        return c9 != '+' ? c9 != '0' ? c9 != '1' ? r4.H.UNINITIALIZED : r4.H.GRANTED : r4.H.DENIED : r4.H.POLICY;
    }

    static r4.H h(java.lang.Boolean bool) {
        return bool == null ? r4.H.UNINITIALIZED : bool.booleanValue() ? r4.H.GRANTED : r4.H.DENIED;
    }

    public static com.google.android.gms.measurement.internal.C1777y3 i(android.os.Bundle bundle, int i9) {
        r4.I[] iArr;
        if (bundle == null) {
            return new com.google.android.gms.measurement.internal.C1777y3(null, null, i9);
        }
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        iArr = com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE.f19752a;
        for (r4.I i10 : iArr) {
            enumMap.put((java.util.EnumMap) i10, (r4.I) d(bundle.getString(i10.f30481a)));
        }
        return new com.google.android.gms.measurement.internal.C1777y3(enumMap, i9);
    }

    public static com.google.android.gms.measurement.internal.C1777y3 j(r4.H h9, r4.H h10, int i9) {
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        enumMap.put((java.util.EnumMap) r4.I.AD_STORAGE, (r4.I) h9);
        enumMap.put((java.util.EnumMap) r4.I.ANALYTICS_STORAGE, (r4.I) h10);
        return new com.google.android.gms.measurement.internal.C1777y3(enumMap, -10);
    }

    public static com.google.android.gms.measurement.internal.C1777y3 k(java.lang.String str, int i9) {
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        r4.I[] b9 = com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE.b();
        for (int i10 = 0; i10 < b9.length; i10++) {
            java.lang.String str2 = str == null ? "" : str;
            r4.I i11 = b9[i10];
            int i12 = i10 + 2;
            if (i12 < str2.length()) {
                enumMap.put((java.util.EnumMap) i11, (r4.I) g(str2.charAt(i12)));
            } else {
                enumMap.put((java.util.EnumMap) i11, (r4.I) r4.H.UNINITIALIZED);
            }
        }
        return new com.google.android.gms.measurement.internal.C1777y3(enumMap, i9);
    }

    static java.lang.String n(int i9) {
        return i9 != -30 ? i9 != -20 ? i9 != -10 ? i9 != 0 ? i9 != 30 ? i9 != 90 ? i9 != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    static java.lang.String o(r4.H h9) {
        int ordinal = h9.ordinal();
        if (ordinal == 2) {
            return "denied";
        }
        if (ordinal != 3) {
            return null;
        }
        return "granted";
    }

    public static boolean s(int i9, int i10) {
        int i11 = -30;
        if (i9 == -20) {
            if (i10 == -30) {
                return true;
            }
            i9 = -20;
        }
        if (i9 != -30) {
            i11 = i9;
        } else if (i10 == -20) {
            return true;
        }
        return i11 == i10 || i9 < i10;
    }

    public final int b() {
        return this.f19767b;
    }

    public final android.os.Bundle c() {
        android.os.Bundle bundle = new android.os.Bundle();
        for (java.util.Map.Entry entry : this.f19766a.entrySet()) {
            java.lang.String o9 = o((r4.H) entry.getValue());
            if (o9 != null) {
                bundle.putString(((r4.I) entry.getKey()).f30481a, o9);
            }
        }
        return bundle;
    }

    public final r4.H e() {
        r4.H h9 = (r4.H) this.f19766a.get(r4.I.AD_STORAGE);
        return h9 == null ? r4.H.UNINITIALIZED : h9;
    }

    public final boolean equals(java.lang.Object obj) {
        r4.I[] iArr;
        if (!(obj instanceof com.google.android.gms.measurement.internal.C1777y3)) {
            return false;
        }
        com.google.android.gms.measurement.internal.C1777y3 c1777y3 = (com.google.android.gms.measurement.internal.C1777y3) obj;
        iArr = com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE.f19752a;
        for (r4.I i9 : iArr) {
            if (this.f19766a.get(i9) != c1777y3.f19766a.get(i9)) {
                return false;
            }
        }
        return this.f19767b == c1777y3.f19767b;
    }

    public final r4.H f() {
        r4.H h9 = (r4.H) this.f19766a.get(r4.I.ANALYTICS_STORAGE);
        return h9 == null ? r4.H.UNINITIALIZED : h9;
    }

    public final int hashCode() {
        java.util.Iterator it = this.f19766a.values().iterator();
        int i9 = this.f19767b * 17;
        while (it.hasNext()) {
            i9 = (i9 * 31) + ((r4.H) it.next()).hashCode();
        }
        return i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.C1777y3 l(com.google.android.gms.measurement.internal.C1777y3 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<r4.I> r1 = r4.I.class
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.x3 r1 = com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE
            r4.I[] r1 = com.google.android.gms.measurement.internal.EnumC1770x3.a(r1)
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L4a
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f19766a
            java.lang.Object r5 = r5.get(r4)
            r4.H r5 = (r4.H) r5
            java.util.EnumMap r6 = r9.f19766a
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1777y3.l(com.google.android.gms.measurement.internal.y3):com.google.android.gms.measurement.internal.y3");
    }

    public final com.google.android.gms.measurement.internal.C1777y3 m(com.google.android.gms.measurement.internal.C1777y3 c1777y3) {
        r4.I[] iArr;
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        iArr = com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE.f19752a;
        for (r4.I i9 : iArr) {
            r4.H h9 = (r4.H) this.f19766a.get(i9);
            if (h9 == r4.H.UNINITIALIZED) {
                h9 = (r4.H) c1777y3.f19766a.get(i9);
            }
            if (h9 != null) {
                enumMap.put((java.util.EnumMap) i9, (r4.I) h9);
            }
        }
        return new com.google.android.gms.measurement.internal.C1777y3(enumMap, this.f19767b);
    }

    public final java.lang.String p() {
        int ordinal;
        java.lang.StringBuilder sb = new java.lang.StringBuilder("G1");
        for (r4.I i9 : com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE.b()) {
            r4.H h9 = (r4.H) this.f19766a.get(i9);
            char c9 = '-';
            if (h9 != null && (ordinal = h9.ordinal()) != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c9 = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c9 = '1';
            }
            sb.append(c9);
        }
        return sb.toString();
    }

    public final java.lang.String q() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("G1");
        for (r4.I i9 : com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE.b()) {
            sb.append(a((r4.H) this.f19766a.get(i9)));
        }
        return sb.toString();
    }

    public final boolean r(r4.I i9) {
        return ((r4.H) this.f19766a.get(i9)) != r4.H.DENIED;
    }

    public final boolean t() {
        java.util.Iterator it = this.f19766a.values().iterator();
        while (it.hasNext()) {
            if (((r4.H) it.next()) != r4.H.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final java.lang.String toString() {
        r4.I[] iArr;
        java.lang.StringBuilder sb = new java.lang.StringBuilder("source=");
        sb.append(n(this.f19767b));
        iArr = com.google.android.gms.measurement.internal.EnumC1770x3.STORAGE.f19752a;
        for (r4.I i9 : iArr) {
            sb.append(",");
            sb.append(i9.f30481a);
            sb.append("=");
            r4.H h9 = (r4.H) this.f19766a.get(i9);
            if (h9 == null) {
                h9 = r4.H.UNINITIALIZED;
            }
            sb.append(h9);
        }
        return sb.toString();
    }

    public final boolean u(com.google.android.gms.measurement.internal.C1777y3 c1777y3) {
        java.util.EnumMap enumMap = this.f19766a;
        for (r4.I i9 : (r4.I[]) enumMap.keySet().toArray(new r4.I[0])) {
            r4.H h9 = (r4.H) enumMap.get(i9);
            r4.H h10 = (r4.H) c1777y3.f19766a.get(i9);
            r4.H h11 = r4.H.DENIED;
            if (h9 == h11 && h10 != h11) {
                return true;
            }
        }
        return false;
    }

    private C1777y3(java.util.EnumMap enumMap, int i9) {
        java.util.EnumMap enumMap2 = new java.util.EnumMap(r4.I.class);
        this.f19766a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f19767b = i9;
    }
}
