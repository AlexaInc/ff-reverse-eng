package com.beetalk.sdk.plugin.impl.friends;

import android.app.Activity;
import android.content.Intent;
import c1.i;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.model.GetFriendGroupsResponse;
import com.beetalk.sdk.networking.service.H;
import com.beetalk.sdk.plugin.g;
import com.garena.pay.android.l;
import java.util.concurrent.Callable;
import k1.b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends com.beetalk.sdk.plugin.impl.friends.a<Void, b.C0229b> {

    class a implements Callable<Void> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10532a;

        a(Activity activity) {
            this.f10532a = activity;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            GetFriendGroupsResponse b5 = H.b();
            l b6 = t.b(b5.a());
            if (b6 == null) {
                b6 = l.SUCCESS;
            }
            b.C0229b c0229b = new b.C0229b();
            c0229b.f19585a = b6.b().intValue();
            l lVar = l.SUCCESS;
            if (b6 == lVar) {
                c0229b.f19585a = lVar.b().intValue();
                c0229b.f19586b = g.a(b5.b());
            }
            com.beetalk.sdk.plugin.c.k().o(c0229b, this.f10532a, b.this.d());
            return null;
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "msdk.load.friendgroups.list";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2897;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, Void r22) {
        i.f(new a(activity));
    }
}
