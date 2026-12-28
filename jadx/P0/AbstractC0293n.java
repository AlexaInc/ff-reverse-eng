package P0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: P0.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0293n {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1872a;

    static {
        String i5 = AbstractC0299u.i("InputMerger");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"InputMerger\")");
        f1872a = i5;
    }

    public static final AbstractC0291l a(String str) {
        Intrinsics.checkNotNullParameter(str, "className");
        try {
            Object newInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.d(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (AbstractC0291l) newInstance;
        } catch (Exception e5) {
            AbstractC0299u.e().d(f1872a, "Trouble instantiating " + str, e5);
            return null;
        }
    }
}
