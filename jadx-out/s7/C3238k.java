package s7;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: s7.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3238k {

    /* renamed from: s7.k$a */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30724a;

        static {
            int[] iArr = new int[s7.EnumC3240m.values().length];
            try {
                iArr[s7.EnumC3240m.f30725a.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[s7.EnumC3240m.f30726b.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[s7.EnumC3240m.f30727c.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            f30724a = iArr;
        }
    }

    public static s7.InterfaceC3236i a(kotlin.jvm.functions.Function0 initializer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initializer, "initializer");
        kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
        return new s7.C3246s(initializer, defaultConstructorMarker, 2, defaultConstructorMarker);
    }

    public static s7.InterfaceC3236i b(s7.EnumC3240m mode, kotlin.jvm.functions.Function0 initializer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initializer, "initializer");
        int i9 = s7.C3238k.a.f30724a[mode.ordinal()];
        int i10 = 2;
        if (i9 == 1) {
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            return new s7.C3246s(initializer, defaultConstructorMarker, i10, defaultConstructorMarker);
        }
        if (i9 == 2) {
            return new s7.C3245r(initializer);
        }
        if (i9 == 3) {
            return new s7.x(initializer);
        }
        throw new s7.C3241n();
    }
}
