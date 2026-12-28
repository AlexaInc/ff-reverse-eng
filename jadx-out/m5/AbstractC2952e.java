package m5;

/* renamed from: m5.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC2952e {

    /* renamed from: a, reason: collision with root package name */
    private static final java.nio.charset.Charset f28844a = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: m5.e$a */
    static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public byte[] f28845a;

        /* renamed from: b, reason: collision with root package name */
        public int f28846b;

        a() {
        }
    }

    /* renamed from: m5.e$b */
    static class b extends m5.AbstractC2952e.a {

        /* renamed from: f, reason: collision with root package name */
        private static final int[] f28847f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: g, reason: collision with root package name */
        private static final int[] f28848g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: c, reason: collision with root package name */
        private int f28849c;

        /* renamed from: d, reason: collision with root package name */
        private int f28850d;

        /* renamed from: e, reason: collision with root package name */
        private final int[] f28851e;

        public b(int i9, byte[] bArr) {
            this.f28845a = bArr;
            this.f28851e = (i9 & 8) == 0 ? f28847f : f28848g;
            this.f28849c = 0;
            this.f28850d = 0;
        }

        public boolean a(byte[] bArr, int i9, int i10, boolean z9) {
            int i11 = this.f28849c;
            if (i11 == 6) {
                return false;
            }
            int i12 = i10 + i9;
            int i13 = this.f28850d;
            byte[] bArr2 = this.f28845a;
            int[] iArr = this.f28851e;
            int i14 = i13;
            int i15 = 0;
            int i16 = i11;
            int i17 = i9;
            while (i17 < i12) {
                if (i16 == 0) {
                    while (true) {
                        int i18 = i17 + 4;
                        if (i18 > i12 || (i14 = (iArr[bArr[i17] & 255] << 18) | (iArr[bArr[i17 + 1] & 255] << 12) | (iArr[bArr[i17 + 2] & 255] << 6) | iArr[bArr[i17 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i15 + 2] = (byte) i14;
                        bArr2[i15 + 1] = (byte) (i14 >> 8);
                        bArr2[i15] = (byte) (i14 >> 16);
                        i15 += 3;
                        i17 = i18;
                    }
                    if (i17 >= i12) {
                        break;
                    }
                }
                int i19 = i17 + 1;
                int i20 = iArr[bArr[i17] & 255];
                if (i16 != 0) {
                    if (i16 == 1) {
                        if (i20 < 0) {
                            if (i20 != -1) {
                                this.f28849c = 6;
                                return false;
                            }
                        }
                        i20 |= i14 << 6;
                    } else if (i16 == 2) {
                        if (i20 < 0) {
                            if (i20 == -2) {
                                bArr2[i15] = (byte) (i14 >> 4);
                                i15++;
                                i16 = 4;
                            } else if (i20 != -1) {
                                this.f28849c = 6;
                                return false;
                            }
                        }
                        i20 |= i14 << 6;
                    } else if (i16 != 3) {
                        if (i16 != 4) {
                            if (i16 == 5 && i20 != -1) {
                                this.f28849c = 6;
                                return false;
                            }
                        } else if (i20 == -2) {
                            i16++;
                        } else if (i20 != -1) {
                            this.f28849c = 6;
                            return false;
                        }
                    } else if (i20 >= 0) {
                        int i21 = i20 | (i14 << 6);
                        bArr2[i15 + 2] = (byte) i21;
                        bArr2[i15 + 1] = (byte) (i21 >> 8);
                        bArr2[i15] = (byte) (i21 >> 16);
                        i15 += 3;
                        i14 = i21;
                        i16 = 0;
                    } else if (i20 == -2) {
                        bArr2[i15 + 1] = (byte) (i14 >> 2);
                        bArr2[i15] = (byte) (i14 >> 10);
                        i15 += 2;
                        i16 = 5;
                    } else if (i20 != -1) {
                        this.f28849c = 6;
                        return false;
                    }
                    i16++;
                    i14 = i20;
                } else {
                    if (i20 < 0) {
                        if (i20 != -1) {
                            this.f28849c = 6;
                            return false;
                        }
                    }
                    i16++;
                    i14 = i20;
                }
                i17 = i19;
            }
            if (!z9) {
                this.f28849c = i16;
                this.f28850d = i14;
                this.f28846b = i15;
                return true;
            }
            if (i16 == 1) {
                this.f28849c = 6;
                return false;
            }
            if (i16 == 2) {
                bArr2[i15] = (byte) (i14 >> 4);
                i15++;
            } else if (i16 == 3) {
                int i22 = i15 + 1;
                bArr2[i15] = (byte) (i14 >> 10);
                i15 += 2;
                bArr2[i22] = (byte) (i14 >> 2);
            } else if (i16 == 4) {
                this.f28849c = 6;
                return false;
            }
            this.f28849c = i16;
            this.f28846b = i15;
            return true;
        }
    }

    /* renamed from: m5.e$c */
    static class c extends m5.AbstractC2952e.a {

        /* renamed from: j, reason: collision with root package name */
        private static final byte[] f28852j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: k, reason: collision with root package name */
        private static final byte[] f28853k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c, reason: collision with root package name */
        private final byte[] f28854c;

        /* renamed from: d, reason: collision with root package name */
        int f28855d;

        /* renamed from: e, reason: collision with root package name */
        private int f28856e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f28857f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f28858g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f28859h;

        /* renamed from: i, reason: collision with root package name */
        private final byte[] f28860i;

        public c(int i9, byte[] bArr) {
            this.f28845a = bArr;
            this.f28857f = (i9 & 1) == 0;
            boolean z9 = (i9 & 2) == 0;
            this.f28858g = z9;
            this.f28859h = (i9 & 4) != 0;
            this.f28860i = (i9 & 8) == 0 ? f28852j : f28853k;
            this.f28854c = new byte[2];
            this.f28855d = 0;
            this.f28856e = z9 ? 19 : -1;
        }

        public boolean a(byte[] bArr, int i9, int i10, boolean z9) {
            int i11;
            int i12;
            int i13;
            int i14;
            byte b9;
            byte b10;
            byte b11;
            int i15;
            int i16;
            byte[] bArr2 = this.f28860i;
            byte[] bArr3 = this.f28845a;
            int i17 = this.f28856e;
            int i18 = i10 + i9;
            int i19 = this.f28855d;
            int i20 = 0;
            if (i19 != 1) {
                if (i19 == 2 && (i16 = i9 + 1) <= i18) {
                    byte[] bArr4 = this.f28854c;
                    i12 = ((bArr4[1] & 255) << 8) | ((bArr4[0] & 255) << 16) | (bArr[i9] & 255);
                    this.f28855d = 0;
                    i11 = i16;
                }
                i11 = i9;
                i12 = -1;
            } else {
                if (i9 + 2 <= i18) {
                    i11 = i9 + 2;
                    i12 = (bArr[i9 + 1] & 255) | ((this.f28854c[0] & 255) << 16) | ((bArr[i9] & 255) << 8);
                    this.f28855d = 0;
                }
                i11 = i9;
                i12 = -1;
            }
            if (i12 != -1) {
                bArr3[0] = bArr2[(i12 >> 18) & 63];
                bArr3[1] = bArr2[(i12 >> 12) & 63];
                bArr3[2] = bArr2[(i12 >> 6) & 63];
                bArr3[3] = bArr2[i12 & 63];
                i17--;
                if (i17 == 0) {
                    if (this.f28859h) {
                        bArr3[4] = 13;
                        i15 = 5;
                    } else {
                        i15 = 4;
                    }
                    i13 = i15 + 1;
                    bArr3[i15] = 10;
                    i17 = 19;
                } else {
                    i13 = 4;
                }
            } else {
                i13 = 0;
            }
            while (true) {
                int i21 = i11 + 3;
                if (i21 > i18) {
                    break;
                }
                int i22 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16) | (bArr[i11 + 2] & 255);
                bArr3[i13] = bArr2[(i22 >> 18) & 63];
                bArr3[i13 + 1] = bArr2[(i22 >> 12) & 63];
                bArr3[i13 + 2] = bArr2[(i22 >> 6) & 63];
                bArr3[i13 + 3] = bArr2[i22 & 63];
                int i23 = i13 + 4;
                i17--;
                if (i17 == 0) {
                    if (this.f28859h) {
                        bArr3[i23] = 13;
                        i23 = i13 + 5;
                    }
                    i13 = i23 + 1;
                    bArr3[i23] = 10;
                    i11 = i21;
                    i17 = 19;
                } else {
                    i13 = i23;
                    i11 = i21;
                }
            }
            if (z9) {
                int i24 = this.f28855d;
                if (i11 - i24 == i18 - 1) {
                    if (i24 > 0) {
                        b11 = this.f28854c[0];
                        i20 = 1;
                    } else {
                        b11 = bArr[i11];
                    }
                    int i25 = (b11 & 255) << 4;
                    this.f28855d = i24 - i20;
                    bArr3[i13] = bArr2[(i25 >> 6) & 63];
                    int i26 = i13 + 2;
                    bArr3[i13 + 1] = bArr2[i25 & 63];
                    if (this.f28857f) {
                        bArr3[i26] = 61;
                        i26 = i13 + 4;
                        bArr3[i13 + 3] = 61;
                    }
                    if (this.f28858g) {
                        if (this.f28859h) {
                            bArr3[i26] = 13;
                            i26++;
                        }
                        i14 = i26 + 1;
                        bArr3[i26] = 10;
                        i13 = i14;
                    } else {
                        i13 = i26;
                    }
                } else if (i11 - i24 == i18 - 2) {
                    if (i24 > 1) {
                        b9 = this.f28854c[0];
                        i20 = 1;
                    } else {
                        byte b12 = bArr[i11];
                        i11++;
                        b9 = b12;
                    }
                    int i27 = (b9 & 255) << 10;
                    if (i24 > 0) {
                        b10 = this.f28854c[i20];
                        i20++;
                    } else {
                        b10 = bArr[i11];
                    }
                    int i28 = i27 | ((b10 & 255) << 2);
                    this.f28855d = i24 - i20;
                    bArr3[i13] = bArr2[(i28 >> 12) & 63];
                    bArr3[i13 + 1] = bArr2[(i28 >> 6) & 63];
                    int i29 = i13 + 3;
                    bArr3[i13 + 2] = bArr2[i28 & 63];
                    if (this.f28857f) {
                        bArr3[i29] = 61;
                        i29 = i13 + 4;
                    }
                    if (this.f28858g) {
                        if (this.f28859h) {
                            bArr3[i29] = 13;
                            i29++;
                        }
                        i14 = i29 + 1;
                        bArr3[i29] = 10;
                        i13 = i14;
                    } else {
                        i13 = i29;
                    }
                } else if (this.f28858g && i13 > 0 && i17 != 19) {
                    if (this.f28859h) {
                        bArr3[i13] = 13;
                        i13++;
                    }
                    i14 = i13 + 1;
                    bArr3[i13] = 10;
                    i13 = i14;
                }
            } else if (i11 == i18 - 1) {
                byte[] bArr5 = this.f28854c;
                int i30 = this.f28855d;
                this.f28855d = i30 + 1;
                bArr5[i30] = bArr[i11];
            } else if (i11 == i18 - 2) {
                byte[] bArr6 = this.f28854c;
                int i31 = this.f28855d;
                int i32 = i31 + 1;
                this.f28855d = i32;
                bArr6[i31] = bArr[i11];
                this.f28855d = i31 + 2;
                bArr6[i32] = bArr[i11 + 1];
            }
            this.f28846b = i13;
            this.f28856e = i17;
            return true;
        }
    }

    public static byte[] a(java.lang.String str, int i9) {
        return b(str.getBytes(f28844a), i9);
    }

    public static byte[] b(byte[] bArr, int i9) {
        return c(bArr, 0, bArr.length, i9);
    }

    public static byte[] c(byte[] bArr, int i9, int i10, int i11) {
        m5.AbstractC2952e.b bVar = new m5.AbstractC2952e.b(i11, new byte[(i10 * 3) / 4]);
        if (!bVar.a(bArr, i9, i10, true)) {
            throw new java.lang.IllegalArgumentException("bad base-64");
        }
        int i12 = bVar.f28846b;
        byte[] bArr2 = bVar.f28845a;
        if (i12 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i12];
        java.lang.System.arraycopy(bArr2, 0, bArr3, 0, i12);
        return bArr3;
    }

    public static java.lang.String d(byte[] bArr) {
        return g(bArr, 2);
    }

    public static byte[] e(byte[] bArr, int i9) {
        return f(bArr, 0, bArr.length, i9);
    }

    public static byte[] f(byte[] bArr, int i9, int i10, int i11) {
        m5.AbstractC2952e.c cVar = new m5.AbstractC2952e.c(i11, null);
        int i12 = (i10 / 3) * 4;
        if (!cVar.f28857f) {
            int i13 = i10 % 3;
            if (i13 == 1) {
                i12 += 2;
            } else if (i13 == 2) {
                i12 += 3;
            }
        } else if (i10 % 3 > 0) {
            i12 += 4;
        }
        if (cVar.f28858g && i10 > 0) {
            i12 += (((i10 - 1) / 57) + 1) * (cVar.f28859h ? 2 : 1);
        }
        cVar.f28845a = new byte[i12];
        cVar.a(bArr, i9, i10, true);
        return cVar.f28845a;
    }

    public static java.lang.String g(byte[] bArr, int i9) {
        try {
            return new java.lang.String(e(bArr, i9), "US-ASCII");
        } catch (java.io.UnsupportedEncodingException e9) {
            throw new java.lang.AssertionError(e9);
        }
    }
}
