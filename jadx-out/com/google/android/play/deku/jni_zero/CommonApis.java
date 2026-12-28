package com.google.android.play.deku.jni_zero;

/* loaded from: /home/user/ff_apk/classes.dex */
public class CommonApis {
    private static java.util.Map<java.lang.Object, java.lang.Object> arrayToMap(java.lang.Object[] objArr) {
        int length = objArr.length;
        java.util.HashMap hashMap = new java.util.HashMap(length >> 1);
        for (int i9 = 0; i9 < length; i9 += 2) {
            hashMap.put(objArr[i9], objArr[i9 + 1]);
        }
        return hashMap;
    }

    private static java.lang.Object[] mapToArray(java.util.Map<java.lang.Object, java.lang.Object> map) {
        int size = map.size();
        java.lang.Object[] objArr = new java.lang.Object[size + size];
        int i9 = 0;
        for (java.util.Map.Entry<java.lang.Object, java.lang.Object> entry : map.entrySet()) {
            objArr[i9] = entry.getKey();
            objArr[i9 + 1] = entry.getValue();
            i9 += 2;
        }
        return objArr;
    }
}
