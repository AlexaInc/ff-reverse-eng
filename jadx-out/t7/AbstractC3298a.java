package t7;

/* renamed from: t7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3298a extends kotlin.collections.AbstractC2698g {
    public final boolean c(java.util.Map.Entry element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        return d(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(java.lang.Object obj) {
        if (obj instanceof java.util.Map.Entry) {
            return c((java.util.Map.Entry) obj);
        }
        return false;
    }

    public abstract boolean d(java.util.Map.Entry entry);

    public /* bridge */ boolean e(java.util.Map.Entry entry) {
        return super.remove(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(java.lang.Object obj) {
        if (obj instanceof java.util.Map.Entry) {
            return e((java.util.Map.Entry) obj);
        }
        return false;
    }
}
