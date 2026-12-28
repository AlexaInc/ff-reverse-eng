package com.beetalk.sdk.plugin;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AbstractActivityC0442c;
import com.garena.pay.android.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a<S, T> {

    /* renamed from: com.beetalk.sdk.plugin.a$a, reason: collision with other inner class name */
    class C0156a extends f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f10466e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f10467f;

        C0156a(int i5, String str) {
            this.f10466e = i5;
            this.f10467f = str;
            this.f10496d = i5;
            this.f10495c = a.this.d();
            this.f10494b = str;
            this.f10493a = i5 == l.SUCCESS.b().intValue() ? 0 : -1;
        }
    }

    public boolean a() {
        return true;
    }

    protected abstract void b(Activity activity, Object obj);

    protected f c(int i5, String str) {
        return new C0156a(i5, str);
    }

    public abstract String d();

    public abstract Integer e();

    public abstract boolean f(Activity activity, int i5, Intent intent);

    protected void g(Activity activity, int i5) {
        h(activity, i5, "");
    }

    protected void h(Activity activity, int i5, String str) {
        c.k().o(c(i5, str), activity, d());
    }

    protected void i(Activity activity, l lVar) {
        h(activity, lVar.b().intValue(), lVar.d());
    }

    public void j(AbstractActivityC0442c abstractActivityC0442c) {
    }
}
