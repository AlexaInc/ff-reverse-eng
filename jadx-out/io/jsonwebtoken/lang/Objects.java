package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Objects {
    private static final java.lang.String ARRAY_ELEMENT_SEPARATOR = ", ";
    private static final java.lang.String ARRAY_END = "}";
    private static final java.lang.String ARRAY_START = "{";
    private static final java.lang.String EMPTY_ARRAY = "{}";
    private static final java.lang.String EMPTY_STRING = "";
    private static final int INITIAL_HASH = 7;
    private static final int MULTIPLIER = 31;
    private static final java.lang.String NULL_STRING = "null";

    private Objects() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <A, O extends A> A[] addObjectToArray(A[] aArr, O o9) {
        A[] aArr2 = (A[]) ((java.lang.Object[]) java.lang.reflect.Array.newInstance(aArr != null ? aArr.getClass().getComponentType() : o9 != null ? o9.getClass() : java.lang.Object.class, aArr != null ? aArr.length + 1 : 1));
        if (aArr != null) {
            java.lang.System.arraycopy(aArr, 0, aArr2, 0, aArr.length);
        }
        aArr2[aArr2.length - 1] = o9;
        return aArr2;
    }

    public static <E extends java.lang.Enum<?>> E caseInsensitiveValueOf(E[] eArr, java.lang.String str) {
        for (E e9 : eArr) {
            if (e9.toString().equalsIgnoreCase(str)) {
                return e9;
            }
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("constant [%s] does not exist in enum type %s", str, eArr.getClass().getComponentType().getName()));
    }

    public static boolean containsConstant(java.lang.Enum<?>[] enumArr, java.lang.String str) {
        return containsConstant(enumArr, str, false);
    }

    public static boolean containsElement(java.lang.Object[] objArr, java.lang.Object obj) {
        if (objArr == null) {
            return false;
        }
        for (java.lang.Object obj2 : objArr) {
            if (nullSafeEquals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static java.lang.String getDisplayString(java.lang.Object obj) {
        return obj == null ? "" : nullSafeToString(obj);
    }

    public static java.lang.String getIdentityHexString(java.lang.Object obj) {
        return java.lang.Integer.toHexString(java.lang.System.identityHashCode(obj));
    }

    public static int hashCode(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }

    public static java.lang.String identityToString(java.lang.Object obj) {
        if (obj == null) {
            return "";
        }
        return obj.getClass().getName() + "@" + getIdentityHexString(obj);
    }

    public static boolean isArray(java.lang.Object obj) {
        return obj != null && obj.getClass().isArray();
    }

    public static boolean isCheckedException(java.lang.Throwable th) {
        return ((th instanceof java.lang.RuntimeException) || (th instanceof java.lang.Error)) ? false : true;
    }

    public static boolean isCompatibleWithThrowsClause(java.lang.Throwable th, java.lang.Class[] clsArr) {
        if (!isCheckedException(th)) {
            return true;
        }
        if (clsArr != null) {
            for (java.lang.Class cls : clsArr) {
                if (cls.isAssignableFrom(th.getClass())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isEmpty(java.lang.Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    public static java.lang.String nullSafeClassName(java.lang.Object obj) {
        return obj != null ? obj.getClass().getName() : NULL_STRING;
    }

    public static void nullSafeClose(java.io.Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (java.io.Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (java.io.IOException unused) {
                }
            }
        }
    }

    public static boolean nullSafeEquals(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            if (obj.equals(obj2)) {
                return true;
            }
            if (obj.getClass().isArray() && obj2.getClass().isArray()) {
                if ((obj instanceof java.lang.Object[]) && (obj2 instanceof java.lang.Object[])) {
                    return java.util.Arrays.equals((java.lang.Object[]) obj, (java.lang.Object[]) obj2);
                }
                if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    return java.util.Arrays.equals((boolean[]) obj, (boolean[]) obj2);
                }
                if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    return java.util.Arrays.equals((byte[]) obj, (byte[]) obj2);
                }
                if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    return java.util.Arrays.equals((char[]) obj, (char[]) obj2);
                }
                if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    return java.util.Arrays.equals((double[]) obj, (double[]) obj2);
                }
                if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    return java.util.Arrays.equals((float[]) obj, (float[]) obj2);
                }
                if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    return java.util.Arrays.equals((int[]) obj, (int[]) obj2);
                }
                if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    return java.util.Arrays.equals((long[]) obj, (long[]) obj2);
                }
                if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    return java.util.Arrays.equals((short[]) obj, (short[]) obj2);
                }
            }
        }
        return false;
    }

    public static int nullSafeHashCode(java.lang.Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj.getClass().isArray()) {
            if (obj instanceof java.lang.Object[]) {
                return nullSafeHashCode((java.lang.Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return nullSafeHashCode((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return nullSafeHashCode((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return nullSafeHashCode((char[]) obj);
            }
            if (obj instanceof double[]) {
                return nullSafeHashCode((double[]) obj);
            }
            if (obj instanceof float[]) {
                return nullSafeHashCode((float[]) obj);
            }
            if (obj instanceof int[]) {
                return nullSafeHashCode((int[]) obj);
            }
            if (obj instanceof long[]) {
                return nullSafeHashCode((long[]) obj);
            }
            if (obj instanceof short[]) {
                return nullSafeHashCode((short[]) obj);
            }
        }
        return obj.hashCode();
    }

    public static java.lang.String nullSafeToString(java.lang.Object obj) {
        if (obj == null) {
            return NULL_STRING;
        }
        if (obj instanceof java.lang.String) {
            return (java.lang.String) obj;
        }
        if (obj instanceof java.lang.Object[]) {
            return nullSafeToString((java.lang.Object[]) obj);
        }
        if (obj instanceof boolean[]) {
            return nullSafeToString((boolean[]) obj);
        }
        if (obj instanceof byte[]) {
            return nullSafeToString((byte[]) obj);
        }
        if (obj instanceof char[]) {
            return nullSafeToString((char[]) obj);
        }
        if (obj instanceof double[]) {
            return nullSafeToString((double[]) obj);
        }
        if (obj instanceof float[]) {
            return nullSafeToString((float[]) obj);
        }
        if (obj instanceof int[]) {
            return nullSafeToString((int[]) obj);
        }
        if (obj instanceof long[]) {
            return nullSafeToString((long[]) obj);
        }
        if (obj instanceof short[]) {
            return nullSafeToString((short[]) obj);
        }
        java.lang.String obj2 = obj.toString();
        return obj2 != null ? obj2 : "";
    }

    public static java.lang.Object[] toObjectArray(java.lang.Object obj) {
        if (obj instanceof java.lang.Object[]) {
            return (java.lang.Object[]) obj;
        }
        if (obj == null) {
            return new java.lang.Object[0];
        }
        if (!obj.getClass().isArray()) {
            throw new java.lang.IllegalArgumentException("Source is not an array: " + obj);
        }
        int length = java.lang.reflect.Array.getLength(obj);
        if (length == 0) {
            return new java.lang.Object[0];
        }
        java.lang.Object[] objArr = (java.lang.Object[]) java.lang.reflect.Array.newInstance(java.lang.reflect.Array.get(obj, 0).getClass(), length);
        for (int i9 = 0; i9 < length; i9++) {
            objArr[i9] = java.lang.reflect.Array.get(obj, i9);
        }
        return objArr;
    }

    public static boolean containsConstant(java.lang.Enum<?>[] enumArr, java.lang.String str, boolean z9) {
        for (java.lang.Enum<?> r02 : enumArr) {
            java.lang.String str2 = r02.toString();
            if (z9) {
                if (str2.equals(str)) {
                    return true;
                }
            } else if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static int hashCode(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    public static boolean isEmpty(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    public static int hashCode(double d9) {
        return hashCode(java.lang.Double.doubleToLongBits(d9));
    }

    public static int hashCode(float f9) {
        return java.lang.Float.floatToIntBits(f9);
    }

    public static int nullSafeHashCode(java.lang.Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        int i9 = 7;
        for (java.lang.Object obj : objArr) {
            i9 = (i9 * 31) + nullSafeHashCode(obj);
        }
        return i9;
    }

    public static int nullSafeHashCode(boolean[] zArr) {
        if (zArr == null) {
            return 0;
        }
        int i9 = 7;
        for (boolean z9 : zArr) {
            i9 = (i9 * 31) + hashCode(z9);
        }
        return i9;
    }

    public static java.lang.String nullSafeToString(java.lang.Object[] objArr) {
        if (objArr == null) {
            return NULL_STRING;
        }
        int length = objArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append(java.lang.String.valueOf(objArr[i9]));
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static int nullSafeHashCode(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i9 = 7;
        for (byte b9 : bArr) {
            i9 = (i9 * 31) + b9;
        }
        return i9;
    }

    public static int nullSafeHashCode(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int i9 = 7;
        for (char c9 : cArr) {
            i9 = (i9 * 31) + c9;
        }
        return i9;
    }

    public static int nullSafeHashCode(double[] dArr) {
        if (dArr == null) {
            return 0;
        }
        int i9 = 7;
        for (double d9 : dArr) {
            i9 = (i9 * 31) + hashCode(d9);
        }
        return i9;
    }

    public static int nullSafeHashCode(float[] fArr) {
        if (fArr == null) {
            return 0;
        }
        int i9 = 7;
        for (float f9 : fArr) {
            i9 = (i9 * 31) + hashCode(f9);
        }
        return i9;
    }

    public static int nullSafeHashCode(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int i9 = 7;
        for (int i10 : iArr) {
            i9 = (i9 * 31) + i10;
        }
        return i9;
    }

    public static java.lang.String nullSafeToString(boolean[] zArr) {
        if (zArr == null) {
            return NULL_STRING;
        }
        int length = zArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append(zArr[i9]);
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static int nullSafeHashCode(long[] jArr) {
        if (jArr == null) {
            return 0;
        }
        int i9 = 7;
        for (long j9 : jArr) {
            i9 = (i9 * 31) + hashCode(j9);
        }
        return i9;
    }

    public static int nullSafeHashCode(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int i9 = 7;
        for (short s9 : sArr) {
            i9 = (i9 * 31) + s9;
        }
        return i9;
    }

    public static java.lang.String nullSafeToString(byte[] bArr) {
        if (bArr == null) {
            return NULL_STRING;
        }
        int length = bArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append((int) bArr[i9]);
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static java.lang.String nullSafeToString(char[] cArr) {
        if (cArr == null) {
            return NULL_STRING;
        }
        int length = cArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append("'");
            sb.append(cArr[i9]);
            sb.append("'");
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static java.lang.String nullSafeToString(double[] dArr) {
        if (dArr == null) {
            return NULL_STRING;
        }
        int length = dArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append(dArr[i9]);
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static java.lang.String nullSafeToString(float[] fArr) {
        if (fArr == null) {
            return NULL_STRING;
        }
        int length = fArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append(fArr[i9]);
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static java.lang.String nullSafeToString(int[] iArr) {
        if (iArr == null) {
            return NULL_STRING;
        }
        int length = iArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append(iArr[i9]);
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static java.lang.String nullSafeToString(long[] jArr) {
        if (jArr == null) {
            return NULL_STRING;
        }
        int length = jArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append(jArr[i9]);
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }

    public static java.lang.String nullSafeToString(short[] sArr) {
        if (sArr == null) {
            return NULL_STRING;
        }
        int length = sArr.length;
        if (length == 0) {
            return EMPTY_ARRAY;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 == 0) {
                sb.append(ARRAY_START);
            } else {
                sb.append(ARRAY_ELEMENT_SEPARATOR);
            }
            sb.append((int) sArr[i9]);
        }
        sb.append(ARRAY_END);
        return sb.toString();
    }
}
