package com.beetalk.sdk.plugin;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f10488a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f10489b;

    d(c cVar, b bVar) {
        this.f10489b = cVar;
        this.f10488a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap hashMap;
        hashMap = this.f10489b.f10473d;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((List) it.next()).remove(this.f10488a);
        }
    }
}
