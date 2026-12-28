package J8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    /* renamed from: J8.a$a, reason: collision with other inner class name */
    public static class C0038a implements java.util.Iterator {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Object[] f1917a;

        /* renamed from: b, reason: collision with root package name */
        private int f1918b = 0;

        public C0038a(java.lang.Object[] objArr) {
            this.f1917a = objArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1918b < this.f1917a.length;
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            int i9 = this.f1918b;
            java.lang.Object[] objArr = this.f1917a;
            if (i9 != objArr.length) {
                this.f1918b = i9 + 1;
                return objArr[i9];
            }
            throw new java.util.NoSuchElementException("Out of elements: " + this.f1918b);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        for (int i9 = 0; i9 != bArr.length; i9++) {
            if (bArr[i9] != bArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(int[] iArr, int[] iArr2) {
        if (iArr == iArr2) {
            return true;
        }
        if (iArr == null || iArr2 == null || iArr.length != iArr2.length) {
            return false;
        }
        for (int i9 = 0; i9 != iArr.length; i9++) {
            if (iArr[i9] != iArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int[] d(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        java.lang.System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static long[] e(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        long[] jArr2 = new long[jArr.length];
        java.lang.System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        return jArr2;
    }

    public static int[] f(int[] iArr, int i9, int i10) {
        int g9 = g(i9, i10);
        int[] iArr2 = new int[g9];
        if (iArr.length - i9 < g9) {
            java.lang.System.arraycopy(iArr, i9, iArr2, 0, iArr.length - i9);
            return iArr2;
        }
        java.lang.System.arraycopy(iArr, i9, iArr2, 0, g9);
        return iArr2;
    }

    private static int g(int i9, int i10) {
        int i11 = i10 - i9;
        if (i11 >= 0) {
            return i11;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(i9);
        stringBuffer.append(" > ");
        stringBuffer.append(i10);
        throw new java.lang.IllegalArgumentException(stringBuffer.toString());
    }

    public static int h(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i9 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i9;
            }
            i9 = (i9 * 257) ^ bArr[length];
        }
    }

    public static int i(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i9 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i9;
            }
            i9 = (i9 * 257) ^ iArr[length];
        }
    }

    public static int j(int[] iArr, int i9, int i10) {
        if (iArr == null) {
            return 0;
        }
        int i11 = i10 + 1;
        while (true) {
            i10--;
            if (i10 < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ iArr[i9 + i10];
        }
    }

    public static int k(long[] jArr, int i9, int i10) {
        if (jArr == null) {
            return 0;
        }
        int i11 = i10 + 1;
        while (true) {
            i10--;
            if (i10 < 0) {
                return i11;
            }
            long j9 = jArr[i9 + i10];
            i11 = (((i11 * 257) ^ ((int) j9)) * 257) ^ ((int) (j9 >>> 32));
        }
    }

    public static int[] l(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i9 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return iArr2;
            }
            iArr2[length] = iArr[i9];
            i9++;
        }
    }
}
