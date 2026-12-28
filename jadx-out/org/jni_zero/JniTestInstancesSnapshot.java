package org.jni_zero;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JniTestInstancesSnapshot {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final java.lang.Object[] mValues;

    private JniTestInstancesSnapshot(java.lang.Object[] objArr) {
        this.mValues = objArr;
    }

    public static void clearAllForTesting() {
        restoreSnapshotForTesting(new org.jni_zero.JniTestInstancesSnapshot(new java.lang.Object[0]));
    }

    public static void restoreSnapshotForTesting(org.jni_zero.JniTestInstancesSnapshot jniTestInstancesSnapshot) {
        synchronized (org.jni_zero.JniTestInstanceHolder.class) {
            try {
                java.lang.Object[] objArr = jniTestInstancesSnapshot.mValues;
                java.util.ArrayList<org.jni_zero.JniTestInstanceHolder> arrayList = org.jni_zero.JniTestInstanceHolder.sAllOverrides;
                int length = objArr.length;
                if (arrayList == null) {
                    return;
                }
                int size = arrayList.size();
                for (int i9 = 0; i9 < length; i9++) {
                    arrayList.get(i9).value = objArr[i9];
                }
                while (length < size) {
                    arrayList.get(length).value = null;
                    length++;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static org.jni_zero.JniTestInstancesSnapshot snapshotOverridesForTesting() {
        synchronized (org.jni_zero.JniTestInstanceHolder.class) {
            try {
                java.util.ArrayList<org.jni_zero.JniTestInstanceHolder> arrayList = org.jni_zero.JniTestInstanceHolder.sAllOverrides;
                if (arrayList == null) {
                    return new org.jni_zero.JniTestInstancesSnapshot(new java.lang.Object[0]);
                }
                java.lang.Object[] objArr = new java.lang.Object[arrayList.size()];
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    objArr[i9] = arrayList.get(i9).value;
                }
                return new org.jni_zero.JniTestInstancesSnapshot(objArr);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
