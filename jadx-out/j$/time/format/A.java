package j$.time.format;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Map f25054a;

    /* renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f25055b;

    public A(java.util.Map map) {
        this.f25054a = map;
        java.util.HashMap hashMap = new java.util.HashMap();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.util.Map.Entry entry : map.entrySet()) {
            java.util.HashMap hashMap2 = new java.util.HashMap();
            for (java.util.Map.Entry entry2 : ((java.util.Map) entry.getValue()).entrySet()) {
                java.lang.String str = (java.lang.String) entry2.getValue();
                java.lang.String str2 = (java.lang.String) entry2.getValue();
                java.lang.Long l9 = (java.lang.Long) entry2.getKey();
                j$.util.concurrent.ConcurrentHashMap concurrentHashMap = j$.time.format.B.f25056a;
                hashMap2.put(str, new java.util.AbstractMap.SimpleImmutableEntry(str2, l9));
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList(hashMap2.values());
            java.util.Collections.sort(arrayList2, j$.time.format.B.f25057b);
            hashMap.put((j$.time.format.G) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            hashMap.put(null, arrayList);
        }
        java.util.Collections.sort(arrayList, j$.time.format.B.f25057b);
        this.f25055b = hashMap;
    }

    public final java.lang.String a(long j9, j$.time.format.G g9) {
        java.util.Map map = (java.util.Map) this.f25054a.get(g9);
        if (map != null) {
            return (java.lang.String) map.get(java.lang.Long.valueOf(j9));
        }
        return null;
    }
}
