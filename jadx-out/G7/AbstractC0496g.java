package G7;

/* renamed from: G7.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0496g {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object[] f1245a = new java.lang.Object[0];

    public static final java.lang.Object[] a(java.util.Collection collection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "collection");
        int size = collection.size();
        if (size == 0) {
            return f1245a;
        }
        java.util.Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return f1245a;
        }
        java.lang.Object[] objArr = new java.lang.Object[size];
        int i9 = 0;
        while (true) {
            int i10 = i9 + 1;
            objArr[i9] = it.next();
            if (i10 >= objArr.length) {
                if (!it.hasNext()) {
                    return objArr;
                }
                int i11 = ((i10 * 3) + 1) >>> 1;
                if (i11 <= i10) {
                    i11 = 2147483645;
                    if (i10 >= 2147483645) {
                        throw new java.lang.OutOfMemoryError();
                    }
                }
                objArr = java.util.Arrays.copyOf(objArr, i11);
            } else if (!it.hasNext()) {
                java.lang.Object[] copyOf = java.util.Arrays.copyOf(objArr, i10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                return copyOf;
            }
            i9 = i10;
        }
    }

    public static final java.lang.Object[] b(java.util.Collection collection, java.lang.Object[] objArr) {
        java.lang.Object[] objArr2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i9 = 0;
        if (size != 0) {
            java.util.Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    java.lang.Object newInstance = java.lang.reflect.Array.newInstance(objArr.getClass().getComponentType(), size);
                    kotlin.jvm.internal.Intrinsics.d(newInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    objArr2 = (java.lang.Object[]) newInstance;
                }
                while (true) {
                    int i10 = i9 + 1;
                    objArr2[i9] = it.next();
                    if (i10 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i11 = ((i10 * 3) + 1) >>> 1;
                        if (i11 <= i10) {
                            i11 = 2147483645;
                            if (i10 >= 2147483645) {
                                throw new java.lang.OutOfMemoryError();
                            }
                        }
                        objArr2 = java.util.Arrays.copyOf(objArr2, i11);
                    } else if (!it.hasNext()) {
                        if (objArr2 == objArr) {
                            objArr[i10] = null;
                            return objArr;
                        }
                        java.lang.Object[] copyOf = java.util.Arrays.copyOf(objArr2, i10);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                        return copyOf;
                    }
                    i9 = i10;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }
}
