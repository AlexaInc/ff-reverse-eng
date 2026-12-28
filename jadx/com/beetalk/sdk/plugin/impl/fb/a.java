package com.beetalk.sdk.plugin.impl.fb;

import R1.InterfaceC0330e;
import android.app.Activity;
import android.content.Intent;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.plugin.GGPluginActivity;
import com.facebook.AccessToken;
import com.facebook.login.w;
import com.facebook.login.y;
import m1.C2166a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a<S, T> extends com.beetalk.sdk.plugin.a<S, T> {

    /* renamed from: a, reason: collision with root package name */
    protected Object f10497a;

    /* renamed from: b, reason: collision with root package name */
    protected InterfaceC0330e f10498b;

    /* renamed from: com.beetalk.sdk.plugin.impl.fb.a$a, reason: collision with other inner class name */
    class C0158a implements R1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10499a;

        C0158a(Activity activity) {
            this.f10499a = activity;
        }

        @Override // R1.g
        public void a() {
            a.this.k(new C2166a("Login Cancelled"), this.f10499a);
        }

        @Override // R1.g
        public void b(R1.j jVar) {
            if (jVar != null) {
                a.this.k(jVar, this.f10499a);
            } else {
                a.this.k(new C2166a("Login Failed for some reason"), this.f10499a);
            }
        }

        @Override // R1.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(y yVar) {
            if (yVar.a() != null) {
                a.this.m(this.f10499a);
            }
        }
    }

    private boolean n(Activity activity) {
        AccessToken m5 = AccessToken.m();
        if (m5 != null && !m5.C()) {
            m(activity);
            return true;
        }
        w.i().s(this.f10498b, new C0158a(activity));
        w.i().m(activity, A0.v());
        return true;
    }

    @Override // com.beetalk.sdk.plugin.a
    protected void b(Activity activity, Object obj) {
        this.f10497a = obj;
        this.f10498b = InterfaceC0330e.a.a();
        n(activity);
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    public abstract void k(Exception exc, Activity activity);

    public boolean l(int i5, int i6, Intent intent, GGPluginActivity gGPluginActivity) {
        return this.f10498b.a(i5, i6, intent);
    }

    public abstract void m(Activity activity);
}
