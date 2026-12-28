package kotlin.collections;

/* loaded from: /home/user/ff_apk/classes3.dex */
class G {
    public static final java.lang.Object a(java.util.Map map, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        java.lang.Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new java.util.NoSuchElementException("Key " + obj + " is missing in the map.");
    }
}
