package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f {
    public static java.util.List a(java.lang.Object obj) {
        return java.util.Collections.singletonList(obj);
    }

    public static java.util.List b(java.lang.Object... objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? j$.util.DesugarCollections.unmodifiableList(java.util.Arrays.asList(objArr)) : java.util.Collections.singletonList(objArr[0]) : java.util.Collections.EMPTY_LIST;
    }

    public static java.util.Set c(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        java.util.Set d9 = d(3, false);
        d9.add(obj);
        d9.add(obj2);
        d9.add(obj3);
        return j$.util.DesugarCollections.unmodifiableSet(d9);
    }

    private static java.util.Set d(int i9, boolean z9) {
        if (i9 <= (true != z9 ? 256 : 128)) {
            return new y.b(i9);
        }
        return new java.util.HashSet(i9, true != z9 ? 1.0f : 0.75f);
    }
}
