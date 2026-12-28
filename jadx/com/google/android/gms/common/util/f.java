package com.google.android.gms.common.util;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {
    public static List a(Object obj) {
        return Collections.singletonList(obj);
    }

    public static List b(Object... objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? DesugarCollections.unmodifiableList(Arrays.asList(objArr)) : Collections.singletonList(objArr[0]) : Collections.EMPTY_LIST;
    }

    public static Set c(Object obj, Object obj2, Object obj3) {
        Set d5 = d(3, false);
        d5.add(obj);
        d5.add(obj2);
        d5.add(obj3);
        return DesugarCollections.unmodifiableSet(d5);
    }

    private static Set d(int i5, boolean z5) {
        if (i5 <= (true != z5 ? 256 : 128)) {
            return new y.b(i5);
        }
        return new HashSet(i5, true != z5 ? 1.0f : 0.75f);
    }
}
