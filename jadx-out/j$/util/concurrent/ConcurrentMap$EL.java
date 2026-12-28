package j$.util.concurrent;

/* renamed from: j$.util.concurrent.ConcurrentMap$-EL, reason: invalid class name */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class ConcurrentMap$EL {
    public static java.lang.Object getOrDefault(java.util.concurrent.ConcurrentMap concurrentMap, java.lang.Object obj, java.lang.Object obj2) {
        if (concurrentMap instanceof j$.util.concurrent.u) {
            return ((j$.util.concurrent.u) concurrentMap).getOrDefault(obj, obj2);
        }
        java.lang.Object obj3 = concurrentMap.get(obj);
        return obj3 != null ? obj3 : obj2;
    }
}
