package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.a1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1128a1 {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f15444a = 100;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f15445b = 0;

    static int a(byte[] bArr, int i5, Z0 z02) {
        int i6 = i(bArr, i5, z02);
        int i7 = z02.f15438a;
        if (i7 < 0) {
            throw new N1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i7 > bArr.length - i6) {
            throw new N1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i7 == 0) {
            z02.f15440c = AbstractC1178k1.f15514b;
            return i6;
        }
        z02.f15440c = AbstractC1178k1.k(bArr, i6, i7);
        return i6 + i7;
    }

    static int b(byte[] bArr, int i5) {
        int i6 = bArr[i5] & 255;
        int i7 = bArr[i5 + 1] & 255;
        int i8 = bArr[i5 + 2] & 255;
        return ((bArr[i5 + 3] & 255) << 24) | (i7 << 8) | i6 | (i8 << 16);
    }

    static int c(InterfaceC1184l2 interfaceC1184l2, byte[] bArr, int i5, int i6, int i7, Z0 z02) {
        Object b5 = interfaceC1184l2.b();
        int m5 = m(b5, interfaceC1184l2, bArr, i5, i6, i7, z02);
        interfaceC1184l2.e(b5);
        z02.f15440c = b5;
        return m5;
    }

    static int d(InterfaceC1184l2 interfaceC1184l2, byte[] bArr, int i5, int i6, Z0 z02) {
        Object b5 = interfaceC1184l2.b();
        int n5 = n(b5, interfaceC1184l2, bArr, i5, i6, z02);
        interfaceC1184l2.e(b5);
        z02.f15440c = b5;
        return n5;
    }

    static int e(InterfaceC1184l2 interfaceC1184l2, int i5, byte[] bArr, int i6, int i7, K1 k12, Z0 z02) {
        int d5 = d(interfaceC1184l2, bArr, i6, i7, z02);
        k12.add(z02.f15440c);
        while (d5 < i7) {
            int i8 = i(bArr, d5, z02);
            if (i5 != z02.f15438a) {
                break;
            }
            d5 = d(interfaceC1184l2, bArr, i8, i7, z02);
            k12.add(z02.f15440c);
        }
        return d5;
    }

    static int f(byte[] bArr, int i5, K1 k12, Z0 z02) {
        G1 g12 = (G1) k12;
        int i6 = i(bArr, i5, z02);
        int i7 = z02.f15438a + i6;
        while (i6 < i7) {
            i6 = i(bArr, i6, z02);
            g12.e(z02.f15438a);
        }
        if (i6 == i7) {
            return i6;
        }
        throw new N1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int g(byte[] bArr, int i5, Z0 z02) {
        int i6;
        int i7 = i(bArr, i5, z02);
        int i8 = z02.f15438a;
        if (i8 < 0) {
            throw new N1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i8 == 0) {
            z02.f15440c = "";
            return i7;
        }
        int i9 = B2.f15199a;
        int length = bArr.length;
        if ((((length - i7) - i8) | i7 | i8) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        int i10 = i7 + i8;
        char[] cArr = new char[i8];
        int i11 = 0;
        while (i7 < i10) {
            byte b5 = bArr[i7];
            if (!AbstractC1245z2.d(b5)) {
                break;
            }
            i7++;
            cArr[i11] = (char) b5;
            i11++;
        }
        int i12 = i11;
        while (i7 < i10) {
            int i13 = i7 + 1;
            byte b6 = bArr[i7];
            if (AbstractC1245z2.d(b6)) {
                cArr[i12] = (char) b6;
                i12++;
                i7 = i13;
                while (i7 < i10) {
                    byte b7 = bArr[i7];
                    if (AbstractC1245z2.d(b7)) {
                        i7++;
                        cArr[i12] = (char) b7;
                        i12++;
                    }
                }
            } else {
                if (b6 < -32) {
                    if (i13 >= i10) {
                        throw new N1("Protocol message had invalid UTF-8.");
                    }
                    i6 = i12 + 1;
                    i7 += 2;
                    AbstractC1245z2.c(b6, bArr[i13], cArr, i12);
                } else if (b6 < -16) {
                    if (i13 >= i10 - 1) {
                        throw new N1("Protocol message had invalid UTF-8.");
                    }
                    i6 = i12 + 1;
                    int i14 = i7 + 2;
                    i7 += 3;
                    AbstractC1245z2.b(b6, bArr[i13], bArr[i14], cArr, i12);
                } else {
                    if (i13 >= i10 - 2) {
                        throw new N1("Protocol message had invalid UTF-8.");
                    }
                    byte b8 = bArr[i13];
                    int i15 = i7 + 3;
                    byte b9 = bArr[i7 + 2];
                    i7 += 4;
                    AbstractC1245z2.a(b6, b8, b9, bArr[i15], cArr, i12);
                    i12 += 2;
                }
                i12 = i6;
            }
        }
        z02.f15440c = new String(cArr, 0, i12);
        return i10;
    }

    static int h(int i5, byte[] bArr, int i6, int i7, C1217s2 c1217s2, Z0 z02) {
        if ((i5 >>> 3) == 0) {
            throw new N1("Protocol message contained an invalid tag (zero).");
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            int l5 = l(bArr, i6, z02);
            c1217s2.j(i5, Long.valueOf(z02.f15439b));
            return l5;
        }
        if (i8 == 1) {
            c1217s2.j(i5, Long.valueOf(o(bArr, i6)));
            return i6 + 8;
        }
        if (i8 == 2) {
            int i9 = i(bArr, i6, z02);
            int i10 = z02.f15438a;
            if (i10 < 0) {
                throw new N1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i10 > bArr.length - i9) {
                throw new N1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i10 == 0) {
                c1217s2.j(i5, AbstractC1178k1.f15514b);
            } else {
                c1217s2.j(i5, AbstractC1178k1.k(bArr, i9, i10));
            }
            return i9 + i10;
        }
        if (i8 != 3) {
            if (i8 != 5) {
                throw new N1("Protocol message contained an invalid tag (zero).");
            }
            c1217s2.j(i5, Integer.valueOf(b(bArr, i6)));
            return i6 + 4;
        }
        int i11 = (i5 & (-8)) | 4;
        C1217s2 f5 = C1217s2.f();
        int i12 = z02.f15442e + 1;
        z02.f15442e = i12;
        p(i12);
        int i13 = 0;
        while (true) {
            if (i6 >= i7) {
                break;
            }
            int i14 = i(bArr, i6, z02);
            int i15 = z02.f15438a;
            if (i15 == i11) {
                i13 = i15;
                i6 = i14;
                break;
            }
            i6 = h(i15, bArr, i14, i7, f5, z02);
            i13 = i15;
        }
        z02.f15442e--;
        if (i6 > i7 || i13 != i11) {
            throw new N1("Failed to parse the message.");
        }
        c1217s2.j(i5, f5);
        return i6;
    }

    static int i(byte[] bArr, int i5, Z0 z02) {
        int i6 = i5 + 1;
        byte b5 = bArr[i5];
        if (b5 < 0) {
            return j(b5, bArr, i6, z02);
        }
        z02.f15438a = b5;
        return i6;
    }

    static int j(int i5, byte[] bArr, int i6, Z0 z02) {
        byte b5 = bArr[i6];
        int i7 = i6 + 1;
        int i8 = i5 & 127;
        if (b5 >= 0) {
            z02.f15438a = i8 | (b5 << 7);
            return i7;
        }
        int i9 = i8 | ((b5 & Byte.MAX_VALUE) << 7);
        int i10 = i6 + 2;
        byte b6 = bArr[i7];
        if (b6 >= 0) {
            z02.f15438a = i9 | (b6 << 14);
            return i10;
        }
        int i11 = i9 | ((b6 & Byte.MAX_VALUE) << 14);
        int i12 = i6 + 3;
        byte b7 = bArr[i10];
        if (b7 >= 0) {
            z02.f15438a = i11 | (b7 << 21);
            return i12;
        }
        int i13 = i11 | ((b7 & Byte.MAX_VALUE) << 21);
        int i14 = i6 + 4;
        byte b8 = bArr[i12];
        if (b8 >= 0) {
            z02.f15438a = i13 | (b8 << 28);
            return i14;
        }
        int i15 = i13 | ((b8 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                z02.f15438a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    static int k(int i5, byte[] bArr, int i6, int i7, K1 k12, Z0 z02) {
        G1 g12 = (G1) k12;
        int i8 = i(bArr, i6, z02);
        g12.e(z02.f15438a);
        while (i8 < i7) {
            int i9 = i(bArr, i8, z02);
            if (i5 != z02.f15438a) {
                break;
            }
            i8 = i(bArr, i9, z02);
            g12.e(z02.f15438a);
        }
        return i8;
    }

    static int l(byte[] bArr, int i5, Z0 z02) {
        long j5 = bArr[i5];
        int i6 = i5 + 1;
        if (j5 >= 0) {
            z02.f15439b = j5;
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
        z02.f15439b = j6;
        return i7;
    }

    static int m(Object obj, InterfaceC1184l2 interfaceC1184l2, byte[] bArr, int i5, int i6, int i7, Z0 z02) {
        int i8 = z02.f15442e + 1;
        z02.f15442e = i8;
        p(i8);
        int y5 = ((C1149e2) interfaceC1184l2).y(obj, bArr, i5, i6, i7, z02);
        z02.f15442e--;
        z02.f15440c = obj;
        return y5;
    }

    static int n(Object obj, InterfaceC1184l2 interfaceC1184l2, byte[] bArr, int i5, int i6, Z0 z02) {
        int i7 = i5 + 1;
        int i8 = bArr[i5];
        if (i8 < 0) {
            i7 = j(i8, bArr, i7, z02);
            i8 = z02.f15438a;
        }
        int i9 = i7;
        if (i8 < 0 || i8 > i6 - i9) {
            throw new N1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i10 = z02.f15442e + 1;
        z02.f15442e = i10;
        p(i10);
        int i11 = i9 + i8;
        interfaceC1184l2.i(obj, bArr, i9, i11, z02);
        z02.f15442e--;
        z02.f15440c = obj;
        return i11;
    }

    static long o(byte[] bArr, int i5) {
        return (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48) | ((bArr[i5 + 7] & 255) << 56);
    }

    private static void p(int i5) {
        if (i5 >= f15444a) {
            throw new N1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
