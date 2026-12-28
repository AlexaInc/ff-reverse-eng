package t0;

/* renamed from: t0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3257e {
    public static final androidx.lifecycle.V a(androidx.lifecycle.X.c factory, L7.b modelClass, t0.AbstractC3253a extras) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(factory, "factory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            try {
                return factory.c(modelClass, extras);
            } catch (java.lang.AbstractMethodError unused) {
                return factory.a(E7.a.a(modelClass));
            }
        } catch (java.lang.AbstractMethodError unused2) {
            return factory.b(E7.a.a(modelClass), extras);
        }
    }
}
