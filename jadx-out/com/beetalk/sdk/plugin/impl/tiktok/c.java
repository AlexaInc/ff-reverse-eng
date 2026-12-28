package com.beetalk.sdk.plugin.impl.tiktok;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {
    private c() {
    }

    public static void a(android.content.Context context) {
        java.lang.String n9 = com.beetalk.sdk.helper.t.n(context);
        if (android.text.TextUtils.isEmpty(n9)) {
            com.beetalk.sdk.helper.C1073k.l("Tiktok Secret Key not found", new java.lang.Object[0]);
        } else {
            F1.d.b(new F1.e(n9));
        }
    }
}
