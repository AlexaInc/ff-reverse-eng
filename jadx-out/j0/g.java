package j0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {
    public static final j0.f a() {
        return new j0.C2295c(null, true, 1, null);
    }

    public static final j0.C2295c b(j0.f.b... pairs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairs, "pairs");
        j0.C2295c c2295c = new j0.C2295c(null, false, 1, null);
        c2295c.g((j0.f.b[]) java.util.Arrays.copyOf(pairs, pairs.length));
        return c2295c;
    }
}
