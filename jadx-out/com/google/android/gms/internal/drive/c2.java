package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class c2 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.d2 f17064a;

    static {
        f17064a = (com.google.android.gms.internal.drive.a2.r() && com.google.android.gms.internal.drive.a2.s() && !com.google.android.gms.internal.drive.AbstractC1228n0.a()) ? new com.google.android.gms.internal.drive.g2() : new com.google.android.gms.internal.drive.e2();
    }

    static int a(java.lang.CharSequence charSequence) {
        int length = charSequence.length();
        int i9 = 0;
        int i10 = 0;
        while (i10 < length && charSequence.charAt(i10) < 128) {
            i10++;
        }
        int i11 = length;
        while (true) {
            if (i10 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i10);
            if (charAt < 2048) {
                i11 += (127 - charAt) >>> 31;
                i10++;
            } else {
                int length2 = charSequence.length();
                while (i10 < length2) {
                    char charAt2 = charSequence.charAt(i10);
                    if (charAt2 < 2048) {
                        i9 += (127 - charAt2) >>> 31;
                    } else {
                        i9 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (java.lang.Character.codePointAt(charSequence, i10) < 65536) {
                                throw new com.google.android.gms.internal.drive.f2(i10, length2);
                            }
                            i10++;
                        }
                    }
                    i10++;
                }
                i11 += i9;
            }
        }
        if (i11 >= length) {
            return i11;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(i11 + 4294967296L);
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    static int b(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10) {
        return f17064a.b(charSequence, bArr, i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i9) {
        if (i9 > -12) {
            return -1;
        }
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(int i9, int i10, int i11) {
        if (i9 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i9 ^ (i10 << 8)) ^ (i11 << 16);
    }

    public static boolean g(byte[] bArr) {
        return f17064a.c(bArr, 0, bArr.length);
    }

    public static boolean h(byte[] bArr, int i9, int i10) {
        return f17064a.c(bArr, i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(byte[] bArr, int i9, int i10) {
        byte b9 = bArr[i9 - 1];
        int i11 = i10 - i9;
        if (i11 == 0) {
            return c(b9);
        }
        if (i11 == 1) {
            return k(b9, bArr[i9]);
        }
        if (i11 == 2) {
            return e(b9, bArr[i9], bArr[i9 + 1]);
        }
        throw new java.lang.AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i9, int i10) {
        if (i9 > -12 || i10 > -65) {
            return -1;
        }
        return i9 ^ (i10 << 8);
    }
}
