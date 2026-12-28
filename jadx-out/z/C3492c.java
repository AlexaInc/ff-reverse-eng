package z;

/* renamed from: z.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3492c {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.LinkedHashMap f32994a;

    public C3492c(int i9, float f9) {
        this.f32994a = new java.util.LinkedHashMap(i9, f9, true);
    }

    public final java.lang.Object a(java.lang.Object key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return this.f32994a.get(key);
    }

    public final java.util.Set b() {
        java.util.Set entrySet = this.f32994a.entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(entrySet, "map.entries");
        return entrySet;
    }

    public final boolean c() {
        return this.f32994a.isEmpty();
    }

    public final java.lang.Object d(java.lang.Object key, java.lang.Object value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        return this.f32994a.put(key, value);
    }

    public final java.lang.Object e(java.lang.Object key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return this.f32994a.remove(key);
    }
}
