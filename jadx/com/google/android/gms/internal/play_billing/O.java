package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class O {
    public static Object a(Iterable iterable, Object obj) {
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }
}
