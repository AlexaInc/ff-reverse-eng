package com.beetalk.sdk.plugin;

/* loaded from: /home/user/ff_apk/classes.dex */
class d implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.beetalk.sdk.plugin.b f13571a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.beetalk.sdk.plugin.c f13572b;

    d(com.beetalk.sdk.plugin.c cVar, com.beetalk.sdk.plugin.b bVar) {
        this.f13572b = cVar;
        this.f13571a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        java.util.HashMap hashMap;
        hashMap = this.f13572b.f13556d;
        java.util.Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((java.util.List) it.next()).remove(this.f13571a);
        }
    }
}
