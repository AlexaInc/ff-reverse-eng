package y7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class d implements java.io.Serializable {

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private static final y7.d.a f32878b = new y7.d.a(null);
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f32879a;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(java.lang.Enum[] entries) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entries, "entries");
        java.lang.Class<?> componentType = entries.getClass().getComponentType();
        kotlin.jvm.internal.Intrinsics.c(componentType);
        this.f32879a = componentType;
    }

    private final java.lang.Object readResolve() {
        java.lang.Object[] enumConstants = this.f32879a.getEnumConstants();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
        return y7.AbstractC3489b.a((java.lang.Enum[]) enumConstants);
    }
}
