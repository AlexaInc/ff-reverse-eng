package y;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC2517a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {
    public static final void a(b bVar, int i5) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        bVar.j(new int[i5]);
        bVar.h(new Object[i5]);
    }

    public static final int b(b bVar, int i5) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        try {
            return AbstractC2517a.a(bVar.d(), bVar.f(), i5);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(b bVar, Object obj, int i5) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        int f5 = bVar.f();
        if (f5 == 0) {
            return -1;
        }
        int b5 = b(bVar, i5);
        if (b5 < 0 || Intrinsics.a(obj, bVar.c()[b5])) {
            return b5;
        }
        int i6 = b5 + 1;
        while (i6 < f5 && bVar.d()[i6] == i5) {
            if (Intrinsics.a(obj, bVar.c()[i6])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = b5 - 1; i7 >= 0 && bVar.d()[i7] == i5; i7--) {
            if (Intrinsics.a(obj, bVar.c()[i7])) {
                return i7;
            }
        }
        return ~i6;
    }

    public static final int d(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
