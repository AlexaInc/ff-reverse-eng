package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f6 extends com.google.android.gms.measurement.internal.AbstractC1756v3 {

    /* renamed from: i, reason: collision with root package name */
    private static final java.lang.String[] f19259i = {"firebase_", "google_", "ga_"};

    /* renamed from: j, reason: collision with root package name */
    private static final java.lang.String[] f19260j = {"_err"};

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f19261k = 0;

    /* renamed from: c, reason: collision with root package name */
    private java.security.SecureRandom f19262c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicLong f19263d;

    /* renamed from: e, reason: collision with root package name */
    private int f19264e;

    /* renamed from: f, reason: collision with root package name */
    private A0.a f19265f;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.Boolean f19266g;

    /* renamed from: h, reason: collision with root package name */
    private java.lang.Integer f19267h;

    f6(com.google.android.gms.measurement.internal.X2 x22) {
        super(x22);
        this.f19267h = null;
        this.f19263d = new java.util.concurrent.atomic.AtomicLong(0L);
    }

    public static void B(com.google.android.gms.measurement.internal.C1757v4 c1757v4, android.os.Bundle bundle, boolean z9) {
        if (bundle != null && c1757v4 != null) {
            if (!bundle.containsKey("_sc") || z9) {
                java.lang.String str = c1757v4.f19708a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                java.lang.String str2 = c1757v4.f19709b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", c1757v4.f19710c);
                return;
            }
            z9 = false;
        }
        if (bundle != null && c1757v4 == null && z9) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    static long B0(byte[] bArr) {
        z3.AbstractC3519k.l(bArr);
        int length = bArr.length;
        int i9 = 0;
        z3.AbstractC3519k.p(length > 0);
        long j9 = 0;
        for (int i10 = length - 1; i10 >= 0 && i10 >= bArr.length - 8; i10--) {
            j9 += (bArr[i10] & 255) << i9;
            i9 += 8;
        }
        return j9;
    }

    private final int P(java.lang.String str) {
        if ("_ldl".equals(str)) {
            this.f19700a.B();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f19700a.B();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f19700a.B();
            return 100;
        }
        this.f19700a.B();
        return 36;
    }

    private final java.lang.Object Q(int i9, java.lang.Object obj, boolean z9, boolean z10, java.lang.String str) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.Long) {
            return obj;
        }
        if (obj instanceof java.lang.Double) {
            return obj;
        }
        if (obj instanceof java.lang.Integer) {
            return java.lang.Long.valueOf(((java.lang.Integer) obj).intValue());
        }
        if (obj instanceof java.lang.Byte) {
            return java.lang.Long.valueOf(((java.lang.Byte) obj).byteValue());
        }
        if (obj instanceof java.lang.Short) {
            return java.lang.Long.valueOf(((java.lang.Short) obj).shortValue());
        }
        if (obj instanceof java.lang.Boolean) {
            return java.lang.Long.valueOf(true != ((java.lang.Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof java.lang.Float) {
            return java.lang.Double.valueOf(((java.lang.Float) obj).doubleValue());
        }
        if ((obj instanceof java.lang.String) || (obj instanceof java.lang.Character) || (obj instanceof java.lang.CharSequence)) {
            return u(obj.toString(), i9, z9);
        }
        if (!z10 || (!(obj instanceof android.os.Bundle[]) && !(obj instanceof android.os.Parcelable[]))) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (android.os.Parcelable parcelable : (android.os.Parcelable[]) obj) {
            if (parcelable instanceof android.os.Bundle) {
                android.os.Bundle F02 = F0((android.os.Bundle) parcelable, null);
                if (!F02.isEmpty()) {
                    arrayList.add(F02);
                }
            }
        }
        return arrayList.toArray(new android.os.Bundle[arrayList.size()]);
    }

    private static boolean R(java.lang.String str, java.lang.String[] strArr) {
        z3.AbstractC3519k.l(strArr);
        for (java.lang.String str2 : strArr) {
            if (j$.util.Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    static boolean h0(java.lang.String str) {
        return !android.text.TextUtils.isEmpty(str) && str.startsWith("_");
    }

    static boolean i0(java.lang.String str) {
        z3.AbstractC3519k.f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    static boolean j0(android.content.Context context) {
        android.content.pm.ActivityInfo receiverInfo;
        z3.AbstractC3519k.l(context);
        try {
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new android.content.ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static boolean k0(android.content.Context context, java.lang.String str) {
        android.content.pm.ServiceInfo serviceInfo;
        try {
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new android.content.ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static boolean l0(android.content.Context context, boolean z9) {
        z3.AbstractC3519k.l(context);
        return android.os.Build.VERSION.SDK_INT >= 24 ? k0(context, "com.google.android.gms.measurement.AppMeasurementJobService") : k0(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean m0(java.lang.String str) {
        return !f19260j[0].equals(str);
    }

    static final boolean r0(android.os.Bundle bundle, int i9) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i9);
        return true;
    }

    static java.security.MessageDigest w() {
        java.security.MessageDigest messageDigest;
        for (int i9 = 0; i9 < 2; i9++) {
            try {
                messageDigest = java.security.MessageDigest.getInstance("MD5");
            } catch (java.security.NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static java.util.ArrayList y(java.util.List list) {
        if (list == null) {
            return new java.util.ArrayList(0);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.measurement.internal.zzai zzaiVar = (com.google.android.gms.measurement.internal.zzai) it.next();
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putString("app_id", zzaiVar.f19789a);
            bundle.putString("origin", zzaiVar.f19790b);
            bundle.putLong("creation_timestamp", zzaiVar.f19792d);
            bundle.putString("name", zzaiVar.f19791c.f19819b);
            r4.G.b(bundle, z3.AbstractC3519k.l(zzaiVar.f19791c.I2()));
            bundle.putBoolean("active", zzaiVar.f19793e);
            java.lang.String str = zzaiVar.f19794f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            com.google.android.gms.measurement.internal.zzbh zzbhVar = zzaiVar.f19795g;
            if (zzbhVar != null) {
                bundle.putString("timed_out_event_name", zzbhVar.f19802a);
                com.google.android.gms.measurement.internal.zzbf zzbfVar = zzbhVar.f19803b;
                if (zzbfVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbfVar.J2());
                }
            }
            bundle.putLong("trigger_timeout", zzaiVar.f19796h);
            com.google.android.gms.measurement.internal.zzbh zzbhVar2 = zzaiVar.f19797i;
            if (zzbhVar2 != null) {
                bundle.putString("triggered_event_name", zzbhVar2.f19802a);
                com.google.android.gms.measurement.internal.zzbf zzbfVar2 = zzbhVar2.f19803b;
                if (zzbfVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbfVar2.J2());
                }
            }
            bundle.putLong("triggered_timestamp", zzaiVar.f19791c.f19820c);
            bundle.putLong("time_to_live", zzaiVar.f19798j);
            com.google.android.gms.measurement.internal.zzbh zzbhVar3 = zzaiVar.f19799k;
            if (zzbhVar3 != null) {
                bundle.putString("expired_event_name", zzbhVar3.f19802a);
                com.google.android.gms.measurement.internal.zzbf zzbfVar3 = zzbhVar3.f19803b;
                if (zzbfVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbfVar3.J2());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    final void A(android.os.Bundle bundle, int i9, java.lang.String str, java.lang.Object obj) {
        if (r0(bundle, i9)) {
            this.f19700a.B();
            bundle.putString("_ev", u(str, 40, true));
            if (obj != null) {
                z3.AbstractC3519k.l(bundle);
                if ((obj instanceof java.lang.String) || (obj instanceof java.lang.CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    final long A0() {
        int extensionVersion;
        long j9;
        h();
        if (!T(this.f19700a.D().t())) {
            return 0L;
        }
        if (android.os.Build.VERSION.SDK_INT < 30) {
            j9 = 4;
        } else {
            extensionVersion = android.os.ext.SdkExtensions.getExtensionVersion(30);
            if (extensionVersion < 4) {
                j9 = 8;
            } else {
                com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                int x02 = x0();
                x22.B();
                j9 = x02 < ((java.lang.Integer) com.google.android.gms.measurement.internal.AbstractC1658h2.f19370l0.a(null)).intValue() ? 16L : 0L;
            }
        }
        if (!b0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j9 |= 2;
        }
        if (j9 == 0 && !a0()) {
            j9 = 64;
        }
        if (j9 == 0) {
            return 1L;
        }
        return j9;
    }

    final void C(android.os.Bundle bundle, android.os.Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (java.lang.String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f19700a.Q().G(bundle, str, bundle2.get(str));
            }
        }
    }

    public final long C0() {
        long andIncrement;
        long j9;
        java.util.concurrent.atomic.AtomicLong atomicLong = this.f19263d;
        if (atomicLong.get() != 0) {
            java.util.concurrent.atomic.AtomicLong atomicLong2 = this.f19263d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long nextLong = new java.util.Random(java.lang.System.nanoTime() ^ this.f19700a.d().a()).nextLong();
            int i9 = this.f19264e + 1;
            this.f19264e = i9;
            j9 = nextLong + i9;
        }
        return j9;
    }

    final void D(android.os.Parcelable[] parcelableArr, int i9) {
        z3.AbstractC3519k.l(parcelableArr);
        for (android.os.Parcelable parcelable : parcelableArr) {
            android.os.Bundle bundle = (android.os.Bundle) parcelable;
            int i10 = 0;
            boolean z9 = false;
            for (java.lang.String str : new java.util.TreeSet(bundle.keySet())) {
                if (i0(str) && !R(str, r4.K.f30489d) && (i10 = i10 + 1) > i9) {
                    com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                    if (!x22.B().P(null, com.google.android.gms.measurement.internal.AbstractC1658h2.f19392s1) || !z9) {
                        x22.b().s().c("Param can't contain more than " + i9 + " item-scoped custom parameters", x22.F().e(str), x22.F().b(bundle));
                    }
                    r0(bundle, 28);
                    bundle.remove(str);
                    z9 = true;
                }
            }
        }
    }

    public final long D0(long j9, long j10) {
        return (j9 + (j10 * 60000)) / 86400000;
    }

    final void E(com.google.android.gms.measurement.internal.C1748u2 c1748u2, int i9) {
        android.os.Bundle bundle = c1748u2.f19699d;
        int i10 = 0;
        boolean z9 = false;
        for (java.lang.String str : new java.util.TreeSet(bundle.keySet())) {
            if (i0(str) && (i10 = i10 + 1) > i9) {
                com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                if (!x22.B().P(null, com.google.android.gms.measurement.internal.AbstractC1658h2.f19392s1) || !z9) {
                    x22.b().s().c("Event can't contain more than " + i9 + " params", x22.F().d(c1748u2.f19696a), x22.F().b(bundle));
                    r0(bundle, 5);
                }
                bundle.remove(str);
                z9 = true;
            }
        }
    }

    final android.os.Bundle E0(android.net.Uri uri) {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        java.lang.String str4;
        java.lang.String str5;
        java.lang.String str6;
        java.lang.String str7;
        java.lang.String str8;
        java.lang.String str9;
        java.lang.String str10;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                str = uri.getQueryParameter("utm_campaign");
                str2 = uri.getQueryParameter("utm_source");
                str3 = uri.getQueryParameter("utm_medium");
                str4 = uri.getQueryParameter("gclid");
                str5 = uri.getQueryParameter("gbraid");
                str6 = uri.getQueryParameter("utm_id");
                str7 = uri.getQueryParameter("dclid");
                str8 = uri.getQueryParameter("srsltid");
                str9 = uri.getQueryParameter("sfmc_id");
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                str6 = null;
                str7 = null;
                str8 = null;
                str9 = null;
            }
            if (android.text.TextUtils.isEmpty(str) && android.text.TextUtils.isEmpty(str2) && android.text.TextUtils.isEmpty(str3) && android.text.TextUtils.isEmpty(str4) && android.text.TextUtils.isEmpty(str5) && android.text.TextUtils.isEmpty(str6) && android.text.TextUtils.isEmpty(str7) && android.text.TextUtils.isEmpty(str8) && android.text.TextUtils.isEmpty(str9)) {
                return null;
            }
            android.os.Bundle bundle = new android.os.Bundle();
            if (android.text.TextUtils.isEmpty(str)) {
                str10 = "sfmc_id";
            } else {
                str10 = "sfmc_id";
                bundle.putString("campaign", str);
            }
            if (!android.text.TextUtils.isEmpty(str2)) {
                bundle.putString("source", str2);
            }
            if (!android.text.TextUtils.isEmpty(str3)) {
                bundle.putString("medium", str3);
            }
            if (!android.text.TextUtils.isEmpty(str4)) {
                bundle.putString("gclid", str4);
            }
            if (!android.text.TextUtils.isEmpty(str5)) {
                bundle.putString("gbraid", str5);
            }
            java.lang.String queryParameter = uri.getQueryParameter("gad_source");
            if (!android.text.TextUtils.isEmpty(queryParameter)) {
                bundle.putString("gad_source", queryParameter);
            }
            java.lang.String queryParameter2 = uri.getQueryParameter("utm_term");
            if (!android.text.TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("term", queryParameter2);
            }
            java.lang.String queryParameter3 = uri.getQueryParameter("utm_content");
            if (!android.text.TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("content", queryParameter3);
            }
            java.lang.String queryParameter4 = uri.getQueryParameter("aclid");
            if (!android.text.TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("aclid", queryParameter4);
            }
            java.lang.String queryParameter5 = uri.getQueryParameter("cp1");
            if (!android.text.TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("cp1", queryParameter5);
            }
            java.lang.String queryParameter6 = uri.getQueryParameter("anid");
            if (!android.text.TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("anid", queryParameter6);
            }
            if (!android.text.TextUtils.isEmpty(str6)) {
                bundle.putString("campaign_id", str6);
            }
            if (!android.text.TextUtils.isEmpty(str7)) {
                bundle.putString("dclid", str7);
            }
            java.lang.String queryParameter7 = uri.getQueryParameter("utm_source_platform");
            if (!android.text.TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("source_platform", queryParameter7);
            }
            java.lang.String queryParameter8 = uri.getQueryParameter("utm_creative_format");
            if (!android.text.TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("creative_format", queryParameter8);
            }
            java.lang.String queryParameter9 = uri.getQueryParameter("utm_marketing_tactic");
            if (!android.text.TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("marketing_tactic", queryParameter9);
            }
            if (!android.text.TextUtils.isEmpty(str8)) {
                bundle.putString("srsltid", str8);
            }
            if (!android.text.TextUtils.isEmpty(str9)) {
                bundle.putString(str10, str9);
            }
            return bundle;
        } catch (java.lang.UnsupportedOperationException e9) {
            this.f19700a.b().w().b("Install referrer url isn't a hierarchical URI", e9);
            return null;
        }
    }

    final void F(com.google.android.gms.measurement.internal.e6 e6Var, java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, int i10) {
        android.os.Bundle bundle = new android.os.Bundle();
        r0(bundle, i9);
        if (!android.text.TextUtils.isEmpty(str2) && !android.text.TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i9 == 6 || i9 == 7 || i9 == 2) {
            bundle.putLong("_el", i10);
        }
        e6Var.a(str, "_err", bundle);
    }

    final android.os.Bundle F0(android.os.Bundle bundle, java.lang.String str) {
        android.os.Bundle bundle2 = new android.os.Bundle();
        if (bundle != null) {
            for (java.lang.String str2 : bundle.keySet()) {
                java.lang.Object r9 = r(str2, bundle.get(str2));
                if (r9 == null) {
                    com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                    x22.b().x().b("Param value can't be null", x22.F().e(str2));
                } else {
                    G(bundle2, str2, r9);
                }
            }
        }
        return bundle2;
    }

    final void G(android.os.Bundle bundle, java.lang.String str, java.lang.Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof java.lang.Long) {
            bundle.putLong(str, ((java.lang.Long) obj).longValue());
            return;
        }
        if (obj instanceof java.lang.String) {
            bundle.putString(str, java.lang.String.valueOf(obj));
            return;
        }
        if (obj instanceof java.lang.Double) {
            bundle.putDouble(str, ((java.lang.Double) obj).doubleValue());
            return;
        }
        if (obj instanceof android.os.Bundle[]) {
            bundle.putParcelableArray(str, (android.os.Bundle[]) obj);
        } else if (str != null) {
            java.lang.String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
            x22.b().x().c("Not putting event parameter. Invalid value type. name, type", x22.F().e(str), simpleName);
        }
    }

    public final void H(com.google.android.gms.internal.measurement.B0 b02, boolean z9) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putBoolean("r", z9);
        try {
            b02.d(bundle);
        } catch (android.os.RemoteException e9) {
            this.f19700a.b().w().b("Error returning boolean value to wrapper", e9);
        }
    }

    public final void I(com.google.android.gms.internal.measurement.B0 b02, java.util.ArrayList arrayList) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            b02.d(bundle);
        } catch (android.os.RemoteException e9) {
            this.f19700a.b().w().b("Error returning bundle list to wrapper", e9);
        }
    }

    public final void J(com.google.android.gms.internal.measurement.B0 b02, android.os.Bundle bundle) {
        try {
            b02.d(bundle);
        } catch (android.os.RemoteException e9) {
            this.f19700a.b().w().b("Error returning bundle value to wrapper", e9);
        }
    }

    public final void K(com.google.android.gms.internal.measurement.B0 b02, byte[] bArr) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putByteArray("r", bArr);
        try {
            b02.d(bundle);
        } catch (android.os.RemoteException e9) {
            this.f19700a.b().w().b("Error returning byte array to wrapper", e9);
        }
    }

    public final void L(com.google.android.gms.internal.measurement.B0 b02, int i9) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("r", i9);
        try {
            b02.d(bundle);
        } catch (android.os.RemoteException e9) {
            this.f19700a.b().w().b("Error returning int value to wrapper", e9);
        }
    }

    public final void M(com.google.android.gms.internal.measurement.B0 b02, long j9) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putLong("r", j9);
        try {
            b02.d(bundle);
        } catch (android.os.RemoteException e9) {
            this.f19700a.b().w().b("Error returning long value to wrapper", e9);
        }
    }

    public final void N(com.google.android.gms.internal.measurement.B0 b02, java.lang.String str) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("r", str);
        try {
            b02.d(bundle);
        } catch (android.os.RemoteException e9) {
            this.f19700a.b().w().b("Error returning string value to wrapper", e9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int O(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Object r16, android.os.Bundle r17, java.util.List r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.f6.O(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    final void S(java.lang.String str, java.lang.String str2, java.lang.String str3, android.os.Bundle bundle, java.util.List list, boolean z9) {
        int v02;
        java.lang.String str4;
        int O9;
        java.util.List list2 = list;
        if (bundle == null) {
            return;
        }
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        int i9 = true != x22.B().f19700a.Q().g0(231100000, true) ? 0 : 35;
        int i10 = 0;
        boolean z10 = false;
        for (java.lang.String str5 : new java.util.TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str5)) {
                v02 = !z9 ? v0(str5) : 0;
                if (v02 == 0) {
                    v02 = u0(str5);
                }
            } else {
                v02 = 0;
            }
            if (v02 != 0) {
                A(bundle, v02, str5, v02 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (d0(bundle.get(str5))) {
                    x22.b().x().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    O9 = 22;
                    str4 = null;
                } else {
                    str4 = null;
                    O9 = O(str, str2, str5, bundle.get(str5), bundle, list2, z9, false);
                }
                if (O9 != 0 && !"_ev".equals(str5)) {
                    A(bundle, O9, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (i0(str5) && !R(str5, r4.K.f30489d)) {
                    i10++;
                    if (!g0(231100000, true)) {
                        x22.b().s().c("Item array not supported on client's version of Google Play Services (Android Only)", x22.F().d(str2), x22.F().b(bundle));
                        r0(bundle, 23);
                        bundle.remove(str5);
                    } else if (i10 > i9) {
                        if (!x22.B().P(str4, com.google.android.gms.measurement.internal.AbstractC1658h2.f19392s1) || !z10) {
                            x22.b().s().c("Item can't contain more than " + i9 + " item-scoped custom params", x22.F().d(str2), x22.F().b(bundle));
                        }
                        r0(bundle, 28);
                        bundle.remove(str5);
                        list2 = list;
                        z10 = true;
                    }
                }
            }
            list2 = list;
        }
    }

    final boolean T(java.lang.String str) {
        java.lang.String str2 = (java.lang.String) com.google.android.gms.measurement.internal.AbstractC1658h2.f19388r0.a(null);
        return str2.equals("*") || java.util.Arrays.asList(str2.split(",")).contains(str);
    }

    final boolean U(java.lang.String str, java.lang.String str2) {
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        if (x22.B().P(null, com.google.android.gms.measurement.internal.AbstractC1658h2.f19386q1)) {
            if (android.text.TextUtils.isEmpty(str)) {
                if (!this.f19700a.q()) {
                    return false;
                }
                x22.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
                return false;
            }
            if (p0(str)) {
                return true;
            }
            if (!this.f19700a.q()) {
                return false;
            }
            x22.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", com.google.android.gms.measurement.internal.C1741t2.z(str));
            return false;
        }
        if (android.text.TextUtils.isEmpty(str)) {
            if (android.text.TextUtils.isEmpty(str2)) {
                if (this.f19700a.q()) {
                    x22.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
                }
                return false;
            }
            if (!p0(str2)) {
                x22.b().s().b("Invalid admob_app_id. Analytics disabled.", com.google.android.gms.measurement.internal.C1741t2.z(str2));
                return false;
            }
        } else if (!p0(str)) {
            if (this.f19700a.q()) {
                x22.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", com.google.android.gms.measurement.internal.C1741t2.z(str));
            }
            return false;
        }
        return true;
    }

    final boolean V(java.lang.String str, int i9, java.lang.String str2) {
        if (str2 == null) {
            this.f19700a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i9) {
            return true;
        }
        this.f19700a.b().s().d("Name is too long. Type, maximum supported length, name", str, java.lang.Integer.valueOf(i9), str2);
        return false;
    }

    final boolean W(java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2, java.lang.String str2) {
        if (str2 == null) {
            this.f19700a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        z3.AbstractC3519k.l(str2);
        java.lang.String[] strArr3 = f19259i;
        for (int i9 = 0; i9 < 3; i9++) {
            if (str2.startsWith(strArr3[i9])) {
                this.f19700a.b().s().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !R(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && R(str2, strArr2)) {
            return true;
        }
        this.f19700a.b().s().c("Name is reserved. Type, name", str, str2);
        return false;
    }

    final boolean X(java.lang.String str, java.lang.String str2, int i9, java.lang.Object obj) {
        if (obj != null && !(obj instanceof java.lang.Long) && !(obj instanceof java.lang.Float) && !(obj instanceof java.lang.Integer) && !(obj instanceof java.lang.Byte) && !(obj instanceof java.lang.Short) && !(obj instanceof java.lang.Boolean) && !(obj instanceof java.lang.Double)) {
            if (!(obj instanceof java.lang.String) && !(obj instanceof java.lang.Character) && !(obj instanceof java.lang.CharSequence)) {
                return false;
            }
            java.lang.String obj2 = obj.toString();
            if (obj2.codePointCount(0, obj2.length()) > i9) {
                this.f19700a.b().x().d("Value is too long; discarded. Value kind, name, value length", str, str2, java.lang.Integer.valueOf(obj2.length()));
                return false;
            }
        }
        return true;
    }

    final boolean Y(java.lang.String str, java.lang.String str2) {
        if (str2 == null) {
            this.f19700a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f19700a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!java.lang.Character.isLetter(codePointAt)) {
            if (codePointAt != 95) {
                this.f19700a.b().s().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            codePointAt = 95;
        }
        int length = str2.length();
        int charCount = java.lang.Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !java.lang.Character.isLetterOrDigit(codePointAt2)) {
                this.f19700a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += java.lang.Character.charCount(codePointAt2);
        }
        return true;
    }

    final boolean Z(java.lang.String str, java.lang.String str2) {
        if (str2 == null) {
            this.f19700a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f19700a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!java.lang.Character.isLetter(codePointAt)) {
            this.f19700a.b().s().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int charCount = java.lang.Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !java.lang.Character.isLetterOrDigit(codePointAt2)) {
                this.f19700a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += java.lang.Character.charCount(codePointAt2);
        }
        return true;
    }

    final boolean a0() {
        java.lang.Object e9;
        java.lang.Integer num;
        if (this.f19266g == null) {
            A0.a p9 = p();
            boolean z9 = false;
            if (p9 == null) {
                return false;
            }
            try {
                num = (java.lang.Integer) p9.b().get(10000L, java.util.concurrent.TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z9 = true;
                        }
                    } catch (java.lang.InterruptedException e10) {
                        e9 = e10;
                        this.f19700a.b().w().b("Measurement manager api exception", e9);
                        this.f19266g = java.lang.Boolean.FALSE;
                        this.f19700a.b().v().b("Measurement manager api status result", num);
                        return this.f19266g.booleanValue();
                    } catch (java.util.concurrent.CancellationException e11) {
                        e9 = e11;
                        this.f19700a.b().w().b("Measurement manager api exception", e9);
                        this.f19266g = java.lang.Boolean.FALSE;
                        this.f19700a.b().v().b("Measurement manager api status result", num);
                        return this.f19266g.booleanValue();
                    } catch (java.util.concurrent.ExecutionException e12) {
                        e9 = e12;
                        this.f19700a.b().w().b("Measurement manager api exception", e9);
                        this.f19266g = java.lang.Boolean.FALSE;
                        this.f19700a.b().v().b("Measurement manager api status result", num);
                        return this.f19266g.booleanValue();
                    } catch (java.util.concurrent.TimeoutException e13) {
                        e9 = e13;
                        this.f19700a.b().w().b("Measurement manager api exception", e9);
                        this.f19266g = java.lang.Boolean.FALSE;
                        this.f19700a.b().v().b("Measurement manager api status result", num);
                        return this.f19266g.booleanValue();
                    }
                }
                this.f19266g = java.lang.Boolean.valueOf(z9);
            } catch (java.lang.InterruptedException | java.util.concurrent.CancellationException | java.util.concurrent.ExecutionException | java.util.concurrent.TimeoutException e14) {
                e9 = e14;
                num = null;
            }
            this.f19700a.b().v().b("Measurement manager api status result", num);
        }
        return this.f19266g.booleanValue();
    }

    final boolean b0(java.lang.String str) {
        h();
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        if (I3.e.a(x22.c()).a(str) == 0) {
            return true;
        }
        x22.b().q().b("Permission not granted", str);
        return false;
    }

    final boolean c0(java.lang.String str, java.lang.String str2) {
        if (!android.text.TextUtils.isEmpty(str2)) {
            return true;
        }
        if (android.text.TextUtils.isEmpty(str)) {
            return false;
        }
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        java.lang.String G9 = x22.B().G();
        x22.a();
        return G9.equals(str);
    }

    final boolean d0(java.lang.Object obj) {
        return (obj instanceof android.os.Parcelable[]) || (obj instanceof java.util.ArrayList) || (obj instanceof android.os.Bundle);
    }

    final boolean e0(android.content.Context context, java.lang.String str) {
        android.content.pm.Signature[] signatureArr;
        javax.security.auth.x500.X500Principal x500Principal = new javax.security.auth.x500.X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            android.content.pm.PackageInfo e9 = I3.e.a(context).e(str, 64);
            if (e9 == null || (signatureArr = e9.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((java.security.cert.X509Certificate) java.security.cert.CertificateFactory.getInstance("X.509").generateCertificate(new java.io.ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (android.content.pm.PackageManager.NameNotFoundException e10) {
            this.f19700a.b().r().b("Package name not found", e10);
            return true;
        } catch (java.security.cert.CertificateException e11) {
            this.f19700a.b().r().b("Error obtaining certificate", e11);
            return true;
        }
    }

    final boolean f0() {
        h();
        return A0() == 1;
    }

    public final boolean g0(int i9, boolean z9) {
        java.lang.Boolean Z8 = this.f19700a.O().Z();
        if (y0() < i9 / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) {
            return (Z8 == null || Z8.booleanValue()) ? false : true;
        }
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1756v3
    protected final void i() {
        h();
        java.security.SecureRandom secureRandom = new java.security.SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                this.f19700a.b().w().a("Utils falling back to Random for random id");
            }
        }
        this.f19263d.set(nextLong);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1756v3
    protected final boolean j() {
        return true;
    }

    final boolean n0(java.lang.String str, java.lang.String str2) {
        boolean isEmpty = android.text.TextUtils.isEmpty(str);
        boolean isEmpty2 = android.text.TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            z3.AbstractC3519k.l(str);
            if (!str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    final android.os.Bundle o(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, java.util.List list, boolean z9) {
        int v02;
        java.util.List list2 = list;
        boolean R8 = R(str2, r4.J.f30485d);
        if (bundle == null) {
            return null;
        }
        android.os.Bundle bundle2 = new android.os.Bundle(bundle);
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        int x9 = x22.B().x();
        int i9 = 0;
        boolean z10 = false;
        for (java.lang.String str3 : new java.util.TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str3)) {
                v02 = !z9 ? v0(str3) : 0;
                if (v02 == 0) {
                    v02 = u0(str3);
                }
            } else {
                v02 = 0;
            }
            if (v02 != 0) {
                A(bundle2, v02, str3, v02 == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int O9 = O(str, str2, str3, bundle.get(str3), bundle2, list2, z9, R8);
                if (O9 == 17) {
                    A(bundle2, 17, str3, java.lang.Boolean.FALSE);
                } else if (O9 != 0 && !"_ev".equals(str3)) {
                    A(bundle2, O9, O9 == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (i0(str3) && (i9 = i9 + 1) > x9) {
                    if (!x22.B().P(null, com.google.android.gms.measurement.internal.AbstractC1658h2.f19392s1) || !z10) {
                        x22.b().s().c("Event can't contain more than " + x9 + " params", x22.F().d(str2), x22.F().b(bundle));
                    }
                    r0(bundle2, 5);
                    bundle2.remove(str3);
                    z10 = true;
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    final boolean o0(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        if (this.f19700a.B().P(null, com.google.android.gms.measurement.internal.AbstractC1658h2.f19386q1)) {
            return n0(str, str2);
        }
        boolean isEmpty = android.text.TextUtils.isEmpty(str);
        boolean isEmpty2 = android.text.TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            z3.AbstractC3519k.l(str);
            return !str.equals(str2);
        }
        if (isEmpty && isEmpty2) {
            return (android.text.TextUtils.isEmpty(str3) || android.text.TextUtils.isEmpty(str4)) ? !android.text.TextUtils.isEmpty(str4) : !str3.equals(str4);
        }
        if (isEmpty) {
            return android.text.TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (android.text.TextUtils.isEmpty(str4)) {
            return false;
        }
        return android.text.TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    final A0.a p() {
        if (this.f19265f == null) {
            this.f19265f = A0.a.a(this.f19700a.c());
        }
        return this.f19265f;
    }

    final boolean p0(java.lang.String str) {
        z3.AbstractC3519k.l(str);
        return str.matches(true != this.f19700a.B().P(null, com.google.android.gms.measurement.internal.AbstractC1658h2.f19386q1) ? "^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$" : "^1:\\d+:android:[a-f0-9]+$");
    }

    final com.google.android.gms.measurement.internal.zzbh q(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, java.lang.String str3, long j9, boolean z9, boolean z10) {
        if (android.text.TextUtils.isEmpty(str2)) {
            return null;
        }
        if (t0(str2) != 0) {
            com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
            x22.b().r().b("Invalid conditional property event name", x22.F().f(str2));
            throw new java.lang.IllegalArgumentException();
        }
        android.os.Bundle bundle2 = bundle != null ? new android.os.Bundle(bundle) : new android.os.Bundle();
        bundle2.putString("_o", str3);
        android.os.Bundle o9 = o(str, str2, bundle2, com.google.android.gms.common.util.f.a("_o"), true);
        if (z9) {
            o9 = F0(o9, str);
        }
        z3.AbstractC3519k.l(o9);
        return new com.google.android.gms.measurement.internal.zzbh(str2, new com.google.android.gms.measurement.internal.zzbf(o9), str3, j9);
    }

    final byte[] q0(android.os.Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    final java.lang.Object r(java.lang.String str, java.lang.Object obj) {
        if ("_ev".equals(str)) {
            return Q(this.f19700a.B().w(null, false), obj, true, true, null);
        }
        return Q(h0(str) ? this.f19700a.B().w(null, false) : this.f19700a.B().v(null, false), obj, false, true, null);
    }

    final java.lang.Object s(java.lang.String str, java.lang.Object obj) {
        return "_ldl".equals(str) ? Q(P(str), obj, true, false, null) : Q(P(str), obj, false, false, null);
    }

    final int s0(java.lang.String str, java.lang.Object obj) {
        return "_ldl".equals(str) ? X("user property referrer", str, P(str), obj) : X("user property", str, P(str), obj) ? 0 : 7;
    }

    final java.lang.String t() {
        byte[] bArr = new byte[16];
        x().nextBytes(bArr);
        return java.lang.String.format(java.util.Locale.US, "%032x", new java.math.BigInteger(1, bArr));
    }

    final int t0(java.lang.String str) {
        if (!Y("event", str)) {
            return 2;
        }
        if (!W("event", r4.J.f30482a, r4.J.f30483b, str)) {
            return 13;
        }
        this.f19700a.B();
        return !V("event", 40, str) ? 2 : 0;
    }

    public final java.lang.String u(java.lang.String str, int i9, boolean z9) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i9) {
            return str;
        }
        if (z9) {
            return java.lang.String.valueOf(str.substring(0, str.offsetByCodePoints(0, i9))).concat("...");
        }
        return null;
    }

    final int u0(java.lang.String str) {
        if (!Y("event param", str)) {
            return 3;
        }
        if (!W("event param", null, null, str)) {
            return 14;
        }
        this.f19700a.B();
        return !V("event param", 40, str) ? 3 : 0;
    }

    public final java.net.URL v(long j9, java.lang.String str, java.lang.String str2, long j10, java.lang.String str3) {
        try {
            z3.AbstractC3519k.f(str2);
            z3.AbstractC3519k.f(str);
            java.lang.String format = java.lang.String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", java.lang.String.format("v%s.%s", 119002L, java.lang.Integer.valueOf(y0())), str2, str, java.lang.Long.valueOf(j10));
            if (str.equals(this.f19700a.B().H())) {
                format = format.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    format = format.concat("&");
                }
                format = format.concat(str3);
            }
            return new java.net.URL(format);
        } catch (java.lang.IllegalArgumentException e9) {
            e = e9;
            this.f19700a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (java.net.MalformedURLException e10) {
            e = e10;
            this.f19700a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    final int v0(java.lang.String str) {
        if (!Z("event param", str)) {
            return 3;
        }
        if (!W("event param", null, null, str)) {
            return 14;
        }
        this.f19700a.B();
        return !V("event param", 40, str) ? 3 : 0;
    }

    final int w0(java.lang.String str) {
        if (!Y("user property", str)) {
            return 6;
        }
        if (!W("user property", r4.L.f30490a, null, str)) {
            return 15;
        }
        this.f19700a.B();
        return !V("user property", 24, str) ? 6 : 0;
    }

    final java.security.SecureRandom x() {
        h();
        if (this.f19262c == null) {
            this.f19262c = new java.security.SecureRandom();
        }
        return this.f19262c;
    }

    final int x0() {
        int extensionVersion;
        int extensionVersion2;
        if (android.os.Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        extensionVersion = android.os.ext.SdkExtensions.getExtensionVersion(30);
        if (extensionVersion <= 3) {
            return 0;
        }
        extensionVersion2 = android.os.ext.SdkExtensions.getExtensionVersion(1000000);
        return extensionVersion2;
    }

    public final int y0() {
        if (this.f19267h == null) {
            this.f19267h = java.lang.Integer.valueOf(com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance().getApkVersion(this.f19700a.c()) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        }
        return this.f19267h.intValue();
    }

    final void z(android.os.Bundle bundle, long j9) {
        long j10 = bundle.getLong("_et");
        if (j10 != 0) {
            this.f19700a.b().w().b("Params already contained engagement", java.lang.Long.valueOf(j10));
        } else {
            j10 = 0;
        }
        bundle.putLong("_et", j9 + j10);
    }

    public final int z0(int i9) {
        return com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this.f19700a.c(), com.google.android.gms.common.AbstractC1180j.f16027a);
    }
}
