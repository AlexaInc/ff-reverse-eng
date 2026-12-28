package com.google.common.collect;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class g {
    static int a(int i5) {
        return (int) (Integer.rotateLeft((int) (i5 * (-862048943)), 15) * 461845907);
    }

    static int b(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }
}
