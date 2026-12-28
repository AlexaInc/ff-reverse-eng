package com.beetalk.sdk.plugin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f10490a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f10491b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f10492c;

    e(c cVar, String str, b bVar) {
        this.f10492c = cVar;
        this.f10490a = str;
        this.f10491b = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap hashMap;
        HashMap hashMap2;
        hashMap = this.f10492c.f10473d;
        List list = (List) hashMap.get(this.f10490a);
        if (list == null) {
            list = new ArrayList();
            hashMap2 = this.f10492c.f10473d;
            hashMap2.put(this.f10490a, list);
        }
        list.add(this.f10491b);
        Object obj = this.f10492c.f10474e.get(this.f10490a);
        if (obj != null) {
            this.f10491b.onPluginResult(obj);
            this.f10492c.f10474e.remove(this.f10490a);
        }
    }
}
