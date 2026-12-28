package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2702k {
    public static final java.lang.Object[] a(java.lang.Object[] reference, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reference, "reference");
        java.lang.Object newInstance = java.lang.reflect.Array.newInstance(reference.getClass().getComponentType(), i9);
        kotlin.jvm.internal.Intrinsics.d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (java.lang.Object[]) newInstance;
    }

    public static int b(java.lang.Object[] objArr) {
        return java.util.Arrays.deepHashCode(objArr);
    }

    public static final void c(int i9, int i10) {
        if (i9 <= i10) {
            return;
        }
        throw new java.lang.IndexOutOfBoundsException("toIndex (" + i9 + ") is greater than size (" + i10 + ").");
    }
}
