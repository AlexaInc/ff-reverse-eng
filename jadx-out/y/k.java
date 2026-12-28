package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f32858a = new java.lang.Object();

    public static final java.lang.Object c(y.j jVar, int i9) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jVar, "<this>");
        int a9 = z.AbstractC3490a.a(jVar.f32855b, jVar.f32857d, i9);
        if (a9 < 0 || (obj = jVar.f32856c[a9]) == f32858a) {
            return null;
        }
        return obj;
    }

    public static final java.lang.Object d(y.j jVar, int i9, java.lang.Object obj) {
        java.lang.Object obj2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jVar, "<this>");
        int a9 = z.AbstractC3490a.a(jVar.f32855b, jVar.f32857d, i9);
        return (a9 < 0 || (obj2 = jVar.f32856c[a9]) == f32858a) ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(y.j jVar) {
        int i9 = jVar.f32857d;
        int[] iArr = jVar.f32855b;
        java.lang.Object[] objArr = jVar.f32856c;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            java.lang.Object obj = objArr[i11];
            if (obj != f32858a) {
                if (i11 != i10) {
                    iArr[i10] = iArr[i11];
                    objArr[i10] = obj;
                    objArr[i11] = null;
                }
                i10++;
            }
        }
        jVar.f32854a = false;
        jVar.f32857d = i10;
    }
}
