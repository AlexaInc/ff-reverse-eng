package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r {
    public static java.lang.Object a(java.lang.Class cls, java.lang.String str, f4.q... qVarArr) {
        return b(cls, "isIsolated", null, false, qVarArr);
    }

    private static java.lang.Object b(java.lang.Class cls, java.lang.String str, java.lang.Object obj, boolean z9, f4.q... qVarArr) {
        int length = qVarArr.length;
        java.lang.Class<?>[] clsArr = new java.lang.Class[length];
        java.lang.Object[] objArr = new java.lang.Object[length];
        java.lang.Object obj2 = null;
        if (qVarArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        f4.q qVar = qVarArr[0];
        obj2.getClass();
        throw null;
    }
}
