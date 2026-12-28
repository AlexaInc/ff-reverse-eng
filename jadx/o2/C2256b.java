package o2;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2256b {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f22704a = new ConcurrentHashMap();

    public final List a(String str) {
        Intrinsics.checkNotNullParameter(str, "appId");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f22704a.get(str);
        if (concurrentHashMap == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((C2255a) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public final void b(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(list, "gateKeeperList");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2255a c2255a = (C2255a) it.next();
            concurrentHashMap.put(c2255a.a(), c2255a);
        }
        this.f22704a.put(str, concurrentHashMap);
    }
}
