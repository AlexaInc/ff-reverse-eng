package y7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class c extends kotlin.collections.AbstractC2695d implements y7.InterfaceC3488a, java.io.Serializable {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Enum[] f32877b;

    public c(java.lang.Enum[] entries) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entries, "entries");
        this.f32877b = entries;
    }

    private final java.lang.Object writeReplace() {
        return new y7.d(this.f32877b);
    }

    @Override // kotlin.collections.AbstractC2693b
    public int c() {
        return this.f32877b.length;
    }

    @Override // kotlin.collections.AbstractC2693b, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object obj) {
        if (obj instanceof java.lang.Enum) {
            return e((java.lang.Enum) obj);
        }
        return false;
    }

    public boolean e(java.lang.Enum element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        return ((java.lang.Enum) kotlin.collections.AbstractC2701j.C(this.f32877b, element.ordinal())) == element;
    }

    @Override // kotlin.collections.AbstractC2695d, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.lang.Enum get(int i9) {
        kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f32877b.length);
        return this.f32877b[i9];
    }

    public int g(java.lang.Enum element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        int ordinal = element.ordinal();
        if (((java.lang.Enum) kotlin.collections.AbstractC2701j.C(this.f32877b, ordinal)) == element) {
            return ordinal;
        }
        return -1;
    }

    public int h(java.lang.Enum element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        return indexOf(element);
    }

    @Override // kotlin.collections.AbstractC2695d, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object obj) {
        if (obj instanceof java.lang.Enum) {
            return g((java.lang.Enum) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC2695d, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object obj) {
        if (obj instanceof java.lang.Enum) {
            return h((java.lang.Enum) obj);
        }
        return -1;
    }
}
