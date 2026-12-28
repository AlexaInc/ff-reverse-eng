package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {
    public static final void a(y.b bVar, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bVar, "<this>");
        bVar.j(new int[i9]);
        bVar.h(new java.lang.Object[i9]);
    }

    public static final int b(y.b bVar, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bVar, "<this>");
        try {
            return z.AbstractC3490a.a(bVar.d(), bVar.f(), i9);
        } catch (java.lang.IndexOutOfBoundsException unused) {
            throw new java.util.ConcurrentModificationException();
        }
    }

    public static final int c(y.b bVar, java.lang.Object obj, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bVar, "<this>");
        int f9 = bVar.f();
        if (f9 == 0) {
            return -1;
        }
        int b9 = b(bVar, i9);
        if (b9 < 0 || kotlin.jvm.internal.Intrinsics.a(obj, bVar.c()[b9])) {
            return b9;
        }
        int i10 = b9 + 1;
        while (i10 < f9 && bVar.d()[i10] == i9) {
            if (kotlin.jvm.internal.Intrinsics.a(obj, bVar.c()[i10])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = b9 - 1; i11 >= 0 && bVar.d()[i11] == i9; i11--) {
            if (kotlin.jvm.internal.Intrinsics.a(obj, bVar.c()[i11])) {
                return i11;
            }
        }
        return ~i10;
    }

    public static final int d(y.b bVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
