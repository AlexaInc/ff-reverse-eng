package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class g {
    static int a(int i9) {
        return (int) (java.lang.Integer.rotateLeft((int) (i9 * (-862048943)), 15) * 461845907);
    }

    static int b(java.lang.Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }
}
