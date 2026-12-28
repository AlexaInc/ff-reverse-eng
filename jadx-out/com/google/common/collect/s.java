package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class s {
    static java.lang.Object[] a(java.lang.Object[] objArr, int i9, int i10, java.lang.Object[] objArr2) {
        return java.util.Arrays.copyOfRange(objArr, i9, i10, objArr2.getClass());
    }

    static java.lang.Object[] b(java.lang.Object[] objArr, int i9) {
        return (java.lang.Object[]) java.lang.reflect.Array.newInstance(objArr.getClass().getComponentType(), i9);
    }
}
