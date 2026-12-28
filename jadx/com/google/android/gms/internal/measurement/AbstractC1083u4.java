package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.u4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1083u4 {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f14904a = 100;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f14905b = 0;

    static int a(byte[] bArr, int i5, C1075t4 c1075t4) {
        int h5 = h(bArr, i5, c1075t4);
        int i6 = c1075t4.f14891a;
        if (i6 < 0) {
            throw new C0983i5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i6 > bArr.length - h5) {
            throw new C0983i5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i6 == 0) {
            c1075t4.f14893c = E4.f14257b;
            return h5;
        }
        c1075t4.f14893c = E4.k(bArr, h5, i6);
        return h5 + i6;
    }

    static int b(byte[] bArr, int i5) {
        int i6 = bArr[i5] & 255;
        int i7 = bArr[i5 + 1] & 255;
        int i8 = bArr[i5 + 2] & 255;
        return ((bArr[i5 + 3] & 255) << 24) | (i7 << 8) | i6 | (i8 << 16);
    }

    static int c(I5 i5, byte[] bArr, int i6, int i7, int i8, C1075t4 c1075t4) {
        Object b5 = i5.b();
        int l5 = l(b5, i5, bArr, i6, i7, i8, c1075t4);
        i5.e(b5);
        c1075t4.f14893c = b5;
        return l5;
    }

    static int d(I5 i5, byte[] bArr, int i6, int i7, C1075t4 c1075t4) {
        Object b5 = i5.b();
        int m5 = m(b5, i5, bArr, i6, i7, c1075t4);
        i5.e(b5);
        c1075t4.f14893c = b5;
        return m5;
    }

    static int e(I5 i5, int i6, byte[] bArr, int i7, int i8, InterfaceC0956f5 interfaceC0956f5, C1075t4 c1075t4) {
        int d5 = d(i5, bArr, i7, i8, c1075t4);
        interfaceC0956f5.add(c1075t4.f14893c);
        while (d5 < i8) {
            int h5 = h(bArr, d5, c1075t4);
            if (i6 != c1075t4.f14891a) {
                break;
            }
            d5 = d(i5, bArr, h5, i8, c1075t4);
            interfaceC0956f5.add(c1075t4.f14893c);
        }
        return d5;
    }

    static int f(byte[] bArr, int i5, InterfaceC0956f5 interfaceC0956f5, C1075t4 c1075t4) {
        C0911a5 c0911a5 = (C0911a5) interfaceC0956f5;
        int h5 = h(bArr, i5, c1075t4);
        int i6 = c1075t4.f14891a + h5;
        while (h5 < i6) {
            h5 = h(bArr, h5, c1075t4);
            c0911a5.e(c1075t4.f14891a);
        }
        if (h5 == i6) {
            return h5;
        }
        throw new C0983i5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int g(int i5, byte[] bArr, int i6, int i7, P5 p5, C1075t4 c1075t4) {
        if ((i5 >>> 3) == 0) {
            throw new C0983i5("Protocol message contained an invalid tag (zero).");
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            int k5 = k(bArr, i6, c1075t4);
            p5.j(i5, Long.valueOf(c1075t4.f14892b));
            return k5;
        }
        if (i8 == 1) {
            p5.j(i5, Long.valueOf(n(bArr, i6)));
            return i6 + 8;
        }
        if (i8 == 2) {
            int h5 = h(bArr, i6, c1075t4);
            int i9 = c1075t4.f14891a;
            if (i9 < 0) {
                throw new C0983i5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i9 > bArr.length - h5) {
                throw new C0983i5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i9 == 0) {
                p5.j(i5, E4.f14257b);
            } else {
                p5.j(i5, E4.k(bArr, h5, i9));
            }
            return h5 + i9;
        }
        if (i8 != 3) {
            if (i8 != 5) {
                throw new C0983i5("Protocol message contained an invalid tag (zero).");
            }
            p5.j(i5, Integer.valueOf(b(bArr, i6)));
            return i6 + 4;
        }
        int i10 = (i5 & (-8)) | 4;
        P5 f5 = P5.f();
        int i11 = c1075t4.f14895e + 1;
        c1075t4.f14895e = i11;
        o(i11);
        int i12 = 0;
        while (true) {
            if (i6 >= i7) {
                break;
            }
            int h6 = h(bArr, i6, c1075t4);
            int i13 = c1075t4.f14891a;
            if (i13 == i10) {
                i12 = i13;
                i6 = h6;
                break;
            }
            i6 = g(i13, bArr, h6, i7, f5, c1075t4);
            i12 = i13;
        }
        c1075t4.f14895e--;
        if (i6 > i7 || i12 != i10) {
            throw new C0983i5("Failed to parse the message.");
        }
        p5.j(i5, f5);
        return i6;
    }

    static int h(byte[] bArr, int i5, C1075t4 c1075t4) {
        int i6 = i5 + 1;
        byte b5 = bArr[i5];
        if (b5 < 0) {
            return i(b5, bArr, i6, c1075t4);
        }
        c1075t4.f14891a = b5;
        return i6;
    }

    static int i(int i5, byte[] bArr, int i6, C1075t4 c1075t4) {
        byte b5 = bArr[i6];
        int i7 = i6 + 1;
        int i8 = i5 & 127;
        if (b5 >= 0) {
            c1075t4.f14891a = i8 | (b5 << 7);
            return i7;
        }
        int i9 = i8 | ((b5 & Byte.MAX_VALUE) << 7);
        int i10 = i6 + 2;
        byte b6 = bArr[i7];
        if (b6 >= 0) {
            c1075t4.f14891a = i9 | (b6 << 14);
            return i10;
        }
        int i11 = i9 | ((b6 & Byte.MAX_VALUE) << 14);
        int i12 = i6 + 3;
        byte b7 = bArr[i10];
        if (b7 >= 0) {
            c1075t4.f14891a = i11 | (b7 << 21);
            return i12;
        }
        int i13 = i11 | ((b7 & Byte.MAX_VALUE) << 21);
        int i14 = i6 + 4;
        byte b8 = bArr[i12];
        if (b8 >= 0) {
            c1075t4.f14891a = i13 | (b8 << 28);
            return i14;
        }
        int i15 = i13 | ((b8 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                c1075t4.f14891a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    static int j(int i5, byte[] bArr, int i6, int i7, InterfaceC0956f5 interfaceC0956f5, C1075t4 c1075t4) {
        C0911a5 c0911a5 = (C0911a5) interfaceC0956f5;
        int h5 = h(bArr, i6, c1075t4);
        c0911a5.e(c1075t4.f14891a);
        while (h5 < i7) {
            int h6 = h(bArr, h5, c1075t4);
            if (i5 != c1075t4.f14891a) {
                break;
            }
            h5 = h(bArr, h6, c1075t4);
            c0911a5.e(c1075t4.f14891a);
        }
        return h5;
    }

    static int k(byte[] bArr, int i5, C1075t4 c1075t4) {
        long j5 = bArr[i5];
        int i6 = i5 + 1;
        if (j5 >= 0) {
            c1075t4.f14892b = j5;
            return i6;
        }
        int i7 = i5 + 2;
        byte b5 = bArr[i6];
        long j6 = (j5 & 127) | ((b5 & Byte.MAX_VALUE) << 7);
        int i8 = 7;
        while (b5 < 0) {
            int i9 = i7 + 1;
            i8 += 7;
            j6 |= (r10 & Byte.MAX_VALUE) << i8;
            b5 = bArr[i7];
            i7 = i9;
        }
        c1075t4.f14892b = j6;
        return i7;
    }

    static int l(Object obj, I5 i5, byte[] bArr, int i6, int i7, int i8, C1075t4 c1075t4) {
        int i9 = c1075t4.f14895e + 1;
        c1075t4.f14895e = i9;
        o(i9);
        int y5 = ((A5) i5).y(obj, bArr, i6, i7, i8, c1075t4);
        c1075t4.f14895e--;
        c1075t4.f14893c = obj;
        return y5;
    }

    static int m(Object obj, I5 i5, byte[] bArr, int i6, int i7, C1075t4 c1075t4) {
        int i8 = i6 + 1;
        int i9 = bArr[i6];
        if (i9 < 0) {
            i8 = i(i9, bArr, i8, c1075t4);
            i9 = c1075t4.f14891a;
        }
        int i10 = i8;
        if (i9 < 0 || i9 > i7 - i10) {
            throw new C0983i5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i11 = c1075t4.f14895e + 1;
        c1075t4.f14895e = i11;
        o(i11);
        int i12 = i10 + i9;
        i5.h(obj, bArr, i10, i12, c1075t4);
        c1075t4.f14895e--;
        c1075t4.f14893c = obj;
        return i12;
    }

    static long n(byte[] bArr, int i5) {
        return (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48) | ((bArr[i5 + 7] & 255) << 56);
    }

    private static void o(int i5) {
        if (i5 >= f14904a) {
            throw new C0983i5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
