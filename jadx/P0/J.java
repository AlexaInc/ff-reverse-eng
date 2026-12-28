package P0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class J {
    public static final Object a(I i5, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(i5, "<this>");
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(function0, "block");
        boolean isEnabled = i5.isEnabled();
        if (isEnabled) {
            try {
                i5.a(str);
            } catch (Throwable th) {
                G7.l.b(1);
                if (isEnabled) {
                    i5.b();
                }
                G7.l.a(1);
                throw th;
            }
        }
        Object invoke = function0.invoke();
        G7.l.b(1);
        if (isEnabled) {
            i5.b();
        }
        G7.l.a(1);
        return invoke;
    }
}
