package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class E {
    public static final T7.D b(java.lang.Object obj) {
        if (obj == T7.AbstractC0638d.f4637a) {
            throw new java.lang.IllegalStateException("Does not contain segment");
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (T7.D) obj;
    }

    public static final boolean c(java.lang.Object obj) {
        return obj == T7.AbstractC0638d.f4637a;
    }

    public static java.lang.Object a(java.lang.Object obj) {
        return obj;
    }
}
