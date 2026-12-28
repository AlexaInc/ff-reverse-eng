package com.beetalk.sdk.plugin.impl.tiktok;

import android.content.Context;
import android.text.TextUtils;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.t;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {
    private c() {
    }

    public static void a(Context context) {
        String n5 = t.n(context);
        if (TextUtils.isEmpty(n5)) {
            C0713k.l("Tiktok Secret Key not found", new Object[0]);
        } else {
            F1.d.b(new F1.e(n5));
        }
    }
}
