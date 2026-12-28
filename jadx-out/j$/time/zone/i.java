package j$.time.zone;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.CopyOnWriteArrayList f25285b;

    /* renamed from: c, reason: collision with root package name */
    public static final j$.util.concurrent.ConcurrentHashMap f25286c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile java.util.Set f25287d;

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Set f25288a;

    static {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = new java.util.concurrent.CopyOnWriteArrayList();
        f25285b = copyOnWriteArrayList;
        f25286c = new j$.util.concurrent.ConcurrentHashMap(512, 0.75f, 2);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.security.AccessController.doPrivileged(new j$.time.zone.h(arrayList));
        copyOnWriteArrayList.addAll(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static j$.time.zone.f a(java.lang.String str) {
        j$.util.Objects.requireNonNull(str, "zoneId");
        j$.util.concurrent.ConcurrentHashMap concurrentHashMap = f25286c;
        j$.time.zone.i iVar = (j$.time.zone.i) concurrentHashMap.get(str);
        if (iVar == null) {
            if (concurrentHashMap.isEmpty()) {
                throw new j$.time.zone.g("No time-zone data files registered");
            }
            throw new j$.time.zone.g("Unknown time-zone ID: " + str);
        }
        if (iVar.f25288a.contains(str)) {
            return new j$.time.zone.f(java.util.TimeZone.getTimeZone(str));
        }
        throw new j$.time.zone.g("Not a built-in time zone: " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(j$.time.zone.i iVar) {
        j$.util.Objects.requireNonNull(iVar, "provider");
        synchronized (j$.time.zone.i.class) {
            try {
                for (java.lang.String str : iVar.f25288a) {
                    j$.util.Objects.requireNonNull(str, "zoneId");
                    if (((j$.time.zone.i) f25286c.putIfAbsent(str, iVar)) != null) {
                        throw new j$.time.zone.g("Unable to register zone as one already registered with that ID: " + str + ", currently loading from provider: " + iVar);
                    }
                }
                f25287d = java.util.Collections.unmodifiableSet(new java.util.HashSet(f25286c.keySet()));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        f25285b.add(iVar);
    }

    public i() {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        for (java.lang.String str : java.util.TimeZone.getAvailableIDs()) {
            linkedHashSet.add(str);
        }
        this.f25288a = java.util.Collections.unmodifiableSet(linkedHashSet);
    }
}
