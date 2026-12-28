package com.google.firebase.analytics.connector.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.common.collect.k f21820a = com.google.common.collect.k.r("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.common.collect.i f21821b = com.google.common.collect.i.r("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.common.collect.i f21822c = com.google.common.collect.i.q("auto", "app", "am");

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.common.collect.i f21823d = com.google.common.collect.i.p("_r", "_dbg");

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.common.collect.i f21824e = new com.google.common.collect.i.a().e(r4.L.f30490a).e(r4.L.f30491b).f();

    /* renamed from: f, reason: collision with root package name */
    private static final com.google.common.collect.i f21825f = com.google.common.collect.i.p("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f21826g = 0;

    public static boolean a(java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        char c9;
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!d(str) || bundle == null) {
            return false;
        }
        com.google.common.collect.i iVar = f21823d;
        int size = iVar.size();
        int i9 = 0;
        while (i9 < size) {
            boolean containsKey = bundle.containsKey((java.lang.String) iVar.get(i9));
            i9++;
            if (containsKey) {
                return false;
            }
        }
        int hashCode = str.hashCode();
        if (hashCode == 101200) {
            if (str.equals("fcm")) {
                c9 = 0;
            }
            c9 = 65535;
        } else if (hashCode != 101230) {
            if (hashCode == 3142703 && str.equals("fiam")) {
                c9 = 2;
            }
            c9 = 65535;
        } else {
            if (str.equals("fdl")) {
                c9 = 1;
            }
            c9 = 65535;
        }
        if (c9 == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        if (c9 == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        if (c9 != 2) {
            return false;
        }
        bundle.putString("_cis", "fiam_integration");
        return true;
    }

    public static boolean b(java.lang.String str, android.os.Bundle bundle) {
        if (f21821b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        com.google.common.collect.i iVar = f21823d;
        int size = iVar.size();
        int i9 = 0;
        while (i9 < size) {
            boolean containsKey = bundle.containsKey((java.lang.String) iVar.get(i9));
            i9++;
            if (containsKey) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(java.lang.String str) {
        return !f21820a.contains(str);
    }

    public static boolean d(java.lang.String str) {
        return !f21822c.contains(str);
    }

    public static boolean e(java.lang.String str, java.lang.String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f21824e.contains(str2)) {
            return false;
        }
        com.google.common.collect.i iVar = f21825f;
        int size = iVar.size();
        int i9 = 0;
        while (i9 < size) {
            boolean matches = str2.matches((java.lang.String) iVar.get(i9));
            i9++;
            if (matches) {
                return false;
            }
        }
        return true;
    }
}
