package androidx.lifecycle;

/* renamed from: androidx.lifecycle.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0858p {
    public static final androidx.lifecycle.AbstractC0854l a(androidx.lifecycle.AbstractC0853k abstractC0853k) {
        androidx.lifecycle.C0855m c0855m;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(abstractC0853k, "<this>");
        do {
            androidx.lifecycle.C0855m c0855m2 = (androidx.lifecycle.C0855m) abstractC0853k.c().get();
            if (c0855m2 != null) {
                return c0855m2;
            }
            c0855m = new androidx.lifecycle.C0855m(abstractC0853k, O7.M0.b(null, 1, null).h(O7.X.c().Q()));
        } while (!k.b.a(abstractC0853k.c(), null, c0855m));
        c0855m.i();
        return c0855m;
    }
}
