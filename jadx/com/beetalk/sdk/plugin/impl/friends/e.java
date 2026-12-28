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
public class e extends com.beetalk.sdk.plugin.impl.friends.a<Void, b.C0229b> {

    class a implements Callable<Void> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.C0229b f10537a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f10538b;

        a(b.C0229b c0229b, Activity activity) {
            this.f10537a = c0229b;
            this.f10538b = activity;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            GetFriendGroupsResponse a5 = H.a();
            l b5 = t.b(a5.a());
            if (b5 == null) {
                b5 = l.SUCCESS;
            }
            this.f10537a.f19585a = b5.b().intValue();
            l lVar = l.SUCCESS;
            if (b5 == lVar) {
                this.f10537a.f19585a = lVar.b().intValue();
                this.f10537a.f19586b = g.a(a5.b());
            }
            com.beetalk.sdk.plugin.c.k().o(this.f10537a, this.f10538b, e.this.d());
            return null;
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "msdk.load.inapp.friendgroups.list";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2898;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, Void r32) {
        i.f(new a(new b.C0229b(), activity));
    }
}
