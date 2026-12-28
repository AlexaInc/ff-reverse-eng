package com.google.android.play.deku.jni_zero;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CommonApis {
    private static Map<Object, Object> arrayToMap(Object[] objArr) {
        int length = objArr.length;
        HashMap hashMap = new HashMap(length >> 1);
        for (int i5 = 0; i5 < length; i5 += 2) {
            hashMap.put(objArr[i5], objArr[i5 + 1]);
        }
        return hashMap;
    }

    private static Object[] mapToArray(Map<Object, Object> map) {
        int size = map.size();
        Object[] objArr = new Object[size + size];
        int i5 = 0;
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            objArr[i5] = entry.getKey();
            objArr[i5 + 1] = entry.getValue();
            i5 += 2;
        }
        return objArr;
    }
}
