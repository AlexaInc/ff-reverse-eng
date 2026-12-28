package org.jni_zero;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JniUtil {
    @org.jni_zero.CalledByNative
    private static java.util.Map<java.lang.Object, java.lang.Object> arrayToMap(java.lang.Object[] objArr) {
        int length = objArr.length;
        android.util.ArrayMap arrayMap = new android.util.ArrayMap(length / 2);
        for (int i9 = 0; i9 < length; i9 += 2) {
            arrayMap.put(objArr[i9], objArr[i9 + 1]);
        }
        return arrayMap;
    }

    @org.jni_zero.CalledByNative
    private static java.lang.Object[] mapToArray(java.util.Map<java.lang.Object, java.lang.Object> map) {
        java.lang.Object[] objArr = new java.lang.Object[map.size() * 2];
        int i9 = 0;
        for (java.util.Map.Entry<java.lang.Object, java.lang.Object> entry : map.entrySet()) {
            int i10 = i9 + 1;
            objArr[i9] = entry.getKey();
            i9 += 2;
            objArr[i10] = entry.getValue();
        }
        return objArr;
    }
}
