package o2;

/* renamed from: o2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3038b {

    /* renamed from: a, reason: collision with root package name */
    private final j$.util.concurrent.ConcurrentHashMap f29736a = new j$.util.concurrent.ConcurrentHashMap();

    public final java.util.List a(java.lang.String appId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appId, "appId");
        j$.util.concurrent.ConcurrentHashMap concurrentHashMap = (j$.util.concurrent.ConcurrentHashMap) this.f29736a.get(appId);
        if (concurrentHashMap == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(concurrentHashMap.size());
        java.util.Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((o2.C3037a) ((java.util.Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public final void b(java.lang.String appId, java.util.List gateKeeperList) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appId, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(gateKeeperList, "gateKeeperList");
        j$.util.concurrent.ConcurrentHashMap concurrentHashMap = new j$.util.concurrent.ConcurrentHashMap();
        java.util.Iterator it = gateKeeperList.iterator();
        while (it.hasNext()) {
            o2.C3037a c3037a = (o2.C3037a) it.next();
            concurrentHashMap.put(c3037a.a(), c3037a);
        }
        this.f29736a.put(appId, concurrentHashMap);
    }
}
