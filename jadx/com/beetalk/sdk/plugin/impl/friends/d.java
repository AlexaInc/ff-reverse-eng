package com.beetalk.sdk.plugin.impl.friends;

import android.app.Activity;
import android.content.Intent;
import c1.i;
import com.beetalk.sdk.networking.service.H;
import com.beetalk.sdk.plugin.g;
import com.garena.pay.android.l;
import java.util.List;
import java.util.concurrent.Callable;
import k1.b;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d extends a<List<String>, b.f> {
    public static /* synthetic */ Object l(d dVar, List list, Activity activity) {
        dVar.getClass();
        JSONObject c5 = H.c(list);
        l k5 = dVar.k(c5);
        b.f fVar = new b.f();
        fVar.f19589a = k5.b().intValue();
        if (k5 == l.SUCCESS) {
            fVar.f19590b = g.b(c5);
        }
        com.beetalk.sdk.plugin.c.k().o(fVar, activity, dVar.d());
        return null;
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "msdk.group.friend.info";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2899;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void b(final Activity activity, final List list) {
        i.f(new Callable() { // from class: com.beetalk.sdk.plugin.impl.friends.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d.l(d.this, list, activity);
            }
        });
    }
}
