package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b2 implements java.security.PrivilegedExceptionAction {
    b2() {
    }

    @Override // java.security.PrivilegedExceptionAction
    public final /* synthetic */ java.lang.Object run() {
        for (java.lang.reflect.Field field : sun.misc.Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            java.lang.Object obj = field.get(null);
            if (sun.misc.Unsafe.class.isInstance(obj)) {
                return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(obj);
            }
        }
        return null;
    }
}
