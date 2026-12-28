package y;

import kotlin.jvm.internal.Intrinsics;
import z.AbstractC2517a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f24061a = new Object();

    public static final Object c(j jVar, int i5) {
        Object obj;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        int a5 = AbstractC2517a.a(jVar.f24058b, jVar.f24060d, i5);
        if (a5 < 0 || (obj = jVar.f24059c[a5]) == f24061a) {
            return null;
        }
        return obj;
    }

    public static final Object d(j jVar, int i5, Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        int a5 = AbstractC2517a.a(jVar.f24058b, jVar.f24060d, i5);
        return (a5 < 0 || (obj2 = jVar.f24059c[a5]) == f24061a) ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(j jVar) {
        int i5 = jVar.f24060d;
        int[] iArr = jVar.f24058b;
        Object[] objArr = jVar.f24059c;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (obj != f24061a) {
                if (i7 != i6) {
                    iArr[i6] = iArr[i7];
                    objArr[i6] = obj;
                    objArr[i7] = null;
                }
                i6++;
            }
        }
        jVar.f24057a = false;
        jVar.f24060d = i6;
    }
}
