package J8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.String f1920a;

    static class a implements java.security.PrivilegedAction {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.String run() {
            return java.lang.System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                f1920a = (java.lang.String) java.security.AccessController.doPrivileged(new J8.e.a());
            } catch (java.lang.Exception unused) {
                f1920a = java.lang.String.format("%n", new java.lang.Object[0]);
            }
        } catch (java.lang.Exception unused2) {
            f1920a = "\n";
        }
    }

    public static char[] a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i9 = 0; i9 != length; i9++) {
            cArr[i9] = (char) (bArr[i9] & 255);
        }
        return cArr;
    }

    public static java.lang.String b(byte[] bArr) {
        return new java.lang.String(a(bArr));
    }

    public static java.lang.String c(java.lang.String str) {
        char[] charArray = str.toCharArray();
        boolean z9 = false;
        for (int i9 = 0; i9 != charArray.length; i9++) {
            char c9 = charArray[i9];
            if ('A' <= c9 && 'Z' >= c9) {
                charArray[i9] = (char) (c9 + ' ');
                z9 = true;
            }
        }
        return z9 ? new java.lang.String(charArray) : str;
    }

    public static java.lang.String d(java.lang.String str) {
        char[] charArray = str.toCharArray();
        boolean z9 = false;
        for (int i9 = 0; i9 != charArray.length; i9++) {
            char c9 = charArray[i9];
            if ('a' <= c9 && 'z' >= c9) {
                charArray[i9] = (char) (c9 - ' ');
                z9 = true;
            }
        }
        return z9 ? new java.lang.String(charArray) : str;
    }
}
