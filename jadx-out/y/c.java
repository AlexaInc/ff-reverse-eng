package y;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class c {
    static java.lang.Object[] a(java.lang.Object[] objArr, int i9) {
        if (objArr.length < i9) {
            return (java.lang.Object[]) java.lang.reflect.Array.newInstance(objArr.getClass().getComponentType(), i9);
        }
        if (objArr.length > i9) {
            objArr[i9] = null;
        }
        return objArr;
    }
}
