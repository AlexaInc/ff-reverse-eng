package com.beetalk.sdk.plugin;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a<S, T> {

    /* renamed from: com.beetalk.sdk.plugin.a$a, reason: collision with other inner class name */
    class C0224a extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f13549e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ java.lang.String f13550f;

        C0224a(int i9, java.lang.String str) {
            this.f13549e = i9;
            this.f13550f = str;
            this.f13579d = i9;
            this.f13578c = com.beetalk.sdk.plugin.a.this.d();
            this.f13577b = str;
            this.f13576a = i9 == com.garena.pay.android.l.SUCCESS.b().intValue() ? 0 : -1;
        }
    }

    public boolean a() {
        return true;
    }

    protected abstract void b(android.app.Activity activity, java.lang.Object obj);

    protected com.beetalk.sdk.plugin.f c(int i9, java.lang.String str) {
        return new com.beetalk.sdk.plugin.a.C0224a(i9, str);
    }

    public abstract java.lang.String d();

    public abstract java.lang.Integer e();

    public abstract boolean f(android.app.Activity activity, int i9, android.content.Intent intent);

    protected void g(android.app.Activity activity, int i9) {
        h(activity, i9, "");
    }

    protected void h(android.app.Activity activity, int i9, java.lang.String str) {
        com.beetalk.sdk.plugin.c.k().o(c(i9, str), activity, d());
    }

    protected void i(android.app.Activity activity, com.garena.pay.android.l lVar) {
        h(activity, lVar.b().intValue(), lVar.d());
    }

    public void j(androidx.appcompat.app.AbstractActivityC0780c abstractActivityC0780c) {
    }
}
