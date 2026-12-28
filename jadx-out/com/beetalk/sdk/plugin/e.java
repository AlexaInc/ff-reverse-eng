package com.beetalk.sdk.plugin;

/* loaded from: /home/user/ff_apk/classes.dex */
class e implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.String f13573a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.beetalk.sdk.plugin.b f13574b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.beetalk.sdk.plugin.c f13575c;

    e(com.beetalk.sdk.plugin.c cVar, java.lang.String str, com.beetalk.sdk.plugin.b bVar) {
        this.f13575c = cVar;
        this.f13573a = str;
        this.f13574b = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        java.util.HashMap hashMap;
        java.util.HashMap hashMap2;
        hashMap = this.f13575c.f13556d;
        java.util.List list = (java.util.List) hashMap.get(this.f13573a);
        if (list == null) {
            list = new java.util.ArrayList();
            hashMap2 = this.f13575c.f13556d;
            hashMap2.put(this.f13573a, list);
        }
        list.add(this.f13574b);
        java.lang.Object obj = this.f13575c.f13557e.get(this.f13573a);
        if (obj != null) {
            this.f13574b.onPluginResult(obj);
            this.f13575c.f13557e.remove(this.f13573a);
        }
    }
}
