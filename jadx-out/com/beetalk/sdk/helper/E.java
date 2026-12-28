package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class E {

    /* renamed from: b, reason: collision with root package name */
    private static volatile com.beetalk.sdk.helper.E f13349b;

    /* renamed from: a, reason: collision with root package name */
    private java.util.HashMap f13350a;

    private java.lang.String a(android.content.Context context) {
        if (context == null) {
            return "";
        }
        java.lang.String[] split = java.util.TimeZone.getDefault().getID().toLowerCase().split("/");
        return split.length == 2 ? (java.lang.String) d(context).get(split[1]) : "";
    }

    public static com.beetalk.sdk.helper.E b() {
        if (f13349b == null) {
            synchronized (com.beetalk.sdk.helper.E.class) {
                try {
                    if (f13349b == null) {
                        f13349b = new com.beetalk.sdk.helper.E();
                    }
                } finally {
                }
            }
        }
        return f13349b;
    }

    private java.util.HashMap d(android.content.Context context) {
        if (this.f13350a == null) {
            java.lang.String[] stringArray = context.getResources().getStringArray(Q2.a.f3502a);
            this.f13350a = new java.util.HashMap();
            for (java.lang.String str : stringArray) {
                java.lang.String[] split = str.split(":");
                this.f13350a.put(split[0], split[1]);
            }
        }
        return this.f13350a;
    }

    public java.lang.String c(android.content.Context context) {
        if (context == null) {
            return "";
        }
        java.lang.String g9 = com.beetalk.sdk.helper.A.g(context);
        return !android.text.TextUtils.isEmpty(g9) ? g9 : a(context);
    }
}
