package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f30351a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f30352b = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f30353c = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f30354d = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    private static void a(q8.k kVar) {
        q8.a aVar = kVar.f30399c;
        byte[] bArr = kVar.f30400d;
        int i9 = kVar.f30403g;
        if (i9 <= 0) {
            q8.a.k(aVar);
            kVar.f30397a = 1;
            return;
        }
        int min = java.lang.Math.min(kVar.f30387Q - kVar.f30414r, i9);
        q8.a.c(aVar, bArr, kVar.f30414r, min);
        kVar.f30403g -= min;
        int i10 = kVar.f30414r + min;
        kVar.f30414r = i10;
        int i11 = kVar.f30387Q;
        if (i10 != i11) {
            q8.a.k(aVar);
            kVar.f30397a = 1;
        } else {
            kVar.f30398b = 5;
            kVar.f30395Y = i11;
            kVar.f30394X = 0;
            kVar.f30397a = 12;
        }
    }

    private static void b(q8.k kVar, int i9) {
        q8.a aVar = kVar.f30399c;
        int[] iArr = kVar.f30412p;
        int i10 = i9 * 2;
        q8.a.d(aVar);
        int i11 = i9 * 1080;
        int r9 = r(kVar.f30401e, i11, aVar);
        kVar.f30410n[i9] = m(kVar.f30402f, i11, aVar);
        int i12 = r9 == 1 ? iArr[i10 + 1] + 1 : r9 == 0 ? iArr[i10] : r9 - 2;
        int i13 = kVar.f30411o[i9];
        if (i12 >= i13) {
            i12 -= i13;
        }
        int i14 = i10 + 1;
        iArr[i10] = iArr[i14];
        iArr[i14] = i12;
    }

    private static void c(q8.k kVar) {
        b(kVar, 1);
        kVar.f30376F = kVar.f30408l.f30360c[kVar.f30412p[3]];
    }

    private static int d(int i9, byte[] bArr, q8.a aVar) {
        q8.a.j(aVar);
        int h9 = h(aVar) + 1;
        if (h9 == 1) {
            q8.m.a(bArr, 0, i9);
            return h9;
        }
        int i10 = q8.a.i(aVar, 1) == 1 ? q8.a.i(aVar, 4) + 1 : 0;
        int[] iArr = new int[1080];
        n(h9 + i10, iArr, 0, aVar);
        int i11 = 0;
        while (i11 < i9) {
            q8.a.j(aVar);
            q8.a.d(aVar);
            int r9 = r(iArr, 0, aVar);
            if (r9 == 0) {
                bArr[i11] = 0;
            } else if (r9 <= i10) {
                for (int i12 = (1 << r9) + q8.a.i(aVar, r9); i12 != 0; i12--) {
                    if (i11 >= i9) {
                        throw new q8.c("Corrupted context map");
                    }
                    bArr[i11] = 0;
                    i11++;
                }
            } else {
                bArr[i11] = (byte) (r9 - i10);
            }
            i11++;
        }
        if (q8.a.i(aVar, 1) == 1) {
            j(bArr, i9);
        }
        return h9;
    }

    private static void e(q8.k kVar) {
        b(kVar, 2);
        kVar.f30373C = kVar.f30412p[5] << 2;
    }

    private static void f(q8.k kVar) {
        b(kVar, 0);
        int i9 = kVar.f30412p[1];
        int i10 = i9 << 6;
        kVar.f30372B = i10;
        int i11 = kVar.f30371A[i10] & 255;
        kVar.f30418v = i11;
        kVar.f30419w = kVar.f30407k.f30360c[i11];
        byte b9 = kVar.f30422z[i9];
        int[] iArr = q8.d.f30350b;
        kVar.f30374D = iArr[b9];
        kVar.f30375E = iArr[b9 + 1];
    }

    private static void g(q8.a aVar, q8.k kVar) {
        boolean z9 = q8.a.i(aVar, 1) == 1;
        kVar.f30404h = z9;
        kVar.f30403g = 0;
        kVar.f30405i = false;
        kVar.f30406j = false;
        if (!z9 || q8.a.i(aVar, 1) == 0) {
            int i9 = q8.a.i(aVar, 2) + 4;
            if (i9 == 7) {
                kVar.f30406j = true;
                if (q8.a.i(aVar, 1) != 0) {
                    throw new q8.c("Corrupted reserved bit");
                }
                int i10 = q8.a.i(aVar, 2);
                if (i10 == 0) {
                    return;
                }
                for (int i11 = 0; i11 < i10; i11++) {
                    int i12 = q8.a.i(aVar, 8);
                    if (i12 == 0 && i11 + 1 == i10 && i10 > 1) {
                        throw new q8.c("Exuberant nibble");
                    }
                    kVar.f30403g = (i12 << (i11 * 8)) | kVar.f30403g;
                }
            } else {
                for (int i13 = 0; i13 < i9; i13++) {
                    int i14 = q8.a.i(aVar, 4);
                    if (i14 == 0 && i13 + 1 == i9 && i9 > 4) {
                        throw new q8.c("Exuberant nibble");
                    }
                    kVar.f30403g = (i14 << (i13 * 4)) | kVar.f30403g;
                }
            }
            kVar.f30403g++;
            if (kVar.f30404h) {
                return;
            }
            kVar.f30405i = q8.a.i(aVar, 1) == 1;
        }
    }

    private static int h(q8.a aVar) {
        if (q8.a.i(aVar, 1) == 0) {
            return 0;
        }
        int i9 = q8.a.i(aVar, 3);
        if (i9 == 0) {
            return 1;
        }
        return q8.a.i(aVar, i9) + (1 << i9);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        throw new q8.c("Invalid backward reference");
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0330 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0330 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013a A[LOOP:4: B:77:0x013a->B:131:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void i(q8.k r19) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.e.i(q8.k):void");
    }

    private static void j(byte[] bArr, int i9) {
        int[] iArr = new int[256];
        for (int i10 = 0; i10 < 256; i10++) {
            iArr[i10] = i10;
        }
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = bArr[i11] & 255;
            bArr[i11] = (byte) iArr[i12];
            if (i12 != 0) {
                l(iArr, i12);
            }
        }
    }

    private static void k(q8.k kVar) {
        int i9;
        int i10 = kVar.f30386P;
        long j9 = i10;
        long j10 = kVar.f30388R;
        if (j9 > j10) {
            while (true) {
                int i11 = i10 >> 1;
                if (i11 <= ((int) j10) + kVar.f30389S.length) {
                    break;
                } else {
                    i10 = i11;
                }
            }
            if (!kVar.f30404h && i10 < 16384 && kVar.f30386P >= 16384) {
                i10 = 16384;
            }
        }
        int i12 = kVar.f30387Q;
        if (i10 <= i12) {
            return;
        }
        byte[] bArr = new byte[i10 + 37];
        byte[] bArr2 = kVar.f30400d;
        if (bArr2 != null) {
            java.lang.System.arraycopy(bArr2, 0, bArr, 0, i12);
        } else {
            byte[] bArr3 = kVar.f30389S;
            if (bArr3.length != 0) {
                int length = bArr3.length;
                int i13 = kVar.f30385O;
                if (length > i13) {
                    i9 = length - i13;
                } else {
                    i13 = length;
                    i9 = 0;
                }
                java.lang.System.arraycopy(bArr3, i9, bArr, 0, i13);
                kVar.f30414r = i13;
                kVar.f30390T = i13;
            }
        }
        kVar.f30400d = bArr;
        kVar.f30387Q = i10;
    }

    private static void l(int[] iArr, int i9) {
        int i10 = iArr[i9];
        while (i9 > 0) {
            iArr[i9] = iArr[i9 - 1];
            i9--;
        }
        iArr[0] = i10;
    }

    private static int m(int[] iArr, int i9, q8.a aVar) {
        q8.a.d(aVar);
        int r9 = r(iArr, i9, aVar);
        return q8.j.f30363a[r9] + q8.a.i(aVar, q8.j.f30364b[r9]);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void n(int r14, int[] r15, int r16, q8.a r17) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.e.n(int, int[], int, q8.a):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        if (r4 != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0081, code lost:
    
        q8.m.b(r12, r2, r11 - r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0085, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        throw new q8.c("Unused space");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void o(int[] r10, int r11, int[] r12, q8.a r13) {
        /*
            r0 = 32
            int[] r0 = new int[r0]
            r1 = 5
            r2 = 18
            r3 = 0
            q8.g.a(r0, r3, r1, r10, r2)
            r10 = 8
            r1 = 32768(0x8000, float:4.5918E-41)
            r2 = 0
            r4 = 32768(0x8000, float:4.5918E-41)
            r5 = 0
        L15:
            r6 = 0
        L16:
            if (r2 >= r11) goto L7f
            if (r4 <= 0) goto L7f
            q8.a.j(r13)
            q8.a.d(r13)
            long r7 = r13.f30341f
            int r9 = r13.f30342g
            long r7 = r7 >>> r9
            int r8 = (int) r7
            r7 = r8 & 31
            r7 = r0[r7]
            int r8 = r7 >> 16
            int r9 = r9 + r8
            r13.f30342g = r9
            r8 = 65535(0xffff, float:9.1834E-41)
            r7 = r7 & r8
            r8 = 16
            if (r7 >= r8) goto L45
            int r6 = r2 + 1
            r12[r2] = r7
            if (r7 == 0) goto L43
            int r10 = r1 >> r7
            int r4 = r4 - r10
            r2 = r6
            r10 = r7
            goto L15
        L43:
            r2 = r6
            goto L15
        L45:
            int r9 = r7 + (-14)
            if (r7 != r8) goto L4b
            r7 = r10
            goto L4c
        L4b:
            r7 = 0
        L4c:
            if (r5 == r7) goto L50
            r5 = r7
            r6 = 0
        L50:
            if (r6 <= 0) goto L56
            int r7 = r6 + (-2)
            int r7 = r7 << r9
            goto L57
        L56:
            r7 = r6
        L57:
            int r8 = q8.a.i(r13, r9)
            int r8 = r8 + 3
            int r7 = r7 + r8
            int r6 = r7 - r6
            int r8 = r2 + r6
            if (r8 > r11) goto L77
            r8 = 0
        L65:
            if (r8 >= r6) goto L6f
            int r9 = r2 + 1
            r12[r2] = r5
            int r8 = r8 + 1
            r2 = r9
            goto L65
        L6f:
            if (r5 == 0) goto L75
            int r8 = 15 - r5
            int r6 = r6 << r8
            int r4 = r4 - r6
        L75:
            r6 = r7
            goto L16
        L77:
            q8.c r10 = new q8.c
            java.lang.String r11 = "symbol + repeatDelta > numSymbols"
            r10.<init>(r11)
            throw r10
        L7f:
            if (r4 != 0) goto L86
            int r11 = r11 - r2
            q8.m.b(r12, r2, r11)
            return
        L86:
            q8.c r10 = new q8.c
            java.lang.String r11 = "Unused space"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.e.o(int[], int, int[], q8.a):void");
    }

    private static void p(q8.k kVar) {
        int i9;
        int[] iArr;
        q8.a aVar = kVar.f30399c;
        for (int i10 = 0; i10 < 3; i10++) {
            kVar.f30411o[i10] = h(aVar) + 1;
            kVar.f30410n[i10] = 268435456;
            int i11 = kVar.f30411o[i10];
            if (i11 > 1) {
                int i12 = i10 * 1080;
                n(i11 + 2, kVar.f30401e, i12, aVar);
                n(26, kVar.f30402f, i12, aVar);
                kVar.f30410n[i10] = m(kVar.f30402f, i12, aVar);
            }
        }
        q8.a.j(aVar);
        kVar.f30381K = q8.a.i(aVar, 2);
        int i13 = q8.a.i(aVar, 4);
        int i14 = kVar.f30381K;
        int i15 = (i13 << i14) + 16;
        kVar.f30379I = i15;
        kVar.f30380J = (1 << i14) - 1;
        int i16 = i15 + (48 << i14);
        kVar.f30422z = new byte[kVar.f30411o[0]];
        int i17 = 0;
        while (true) {
            i9 = kVar.f30411o[0];
            if (i17 >= i9) {
                break;
            }
            int min = java.lang.Math.min(i17 + 96, i9);
            while (i17 < min) {
                kVar.f30422z[i17] = (byte) (q8.a.i(aVar, 2) << 1);
                i17++;
            }
            q8.a.j(aVar);
        }
        byte[] bArr = new byte[i9 << 6];
        kVar.f30371A = bArr;
        int d9 = d(i9 << 6, bArr, aVar);
        kVar.f30417u = true;
        int i18 = 0;
        while (true) {
            iArr = kVar.f30411o;
            if (i18 >= (iArr[0] << 6)) {
                break;
            }
            if (kVar.f30371A[i18] != (i18 >> 6)) {
                kVar.f30417u = false;
                break;
            }
            i18++;
        }
        int i19 = iArr[2];
        byte[] bArr2 = new byte[i19 << 2];
        kVar.f30378H = bArr2;
        int d10 = d(i19 << 2, bArr2, aVar);
        q8.h.b(kVar.f30407k, 256, d9);
        q8.h.b(kVar.f30408l, 704, kVar.f30411o[1]);
        q8.h.b(kVar.f30409m, i16, d10);
        q8.h.a(kVar.f30407k, aVar);
        q8.h.a(kVar.f30408l, aVar);
        q8.h.a(kVar.f30409m, aVar);
        kVar.f30372B = 0;
        kVar.f30373C = 0;
        int[] iArr2 = q8.d.f30350b;
        byte b9 = kVar.f30422z[0];
        kVar.f30374D = iArr2[b9];
        kVar.f30375E = iArr2[b9 + 1];
        kVar.f30418v = 0;
        kVar.f30419w = kVar.f30407k.f30360c[0];
        kVar.f30376F = kVar.f30408l.f30360c[0];
        int[] iArr3 = kVar.f30412p;
        iArr3[4] = 1;
        iArr3[2] = 1;
        iArr3[0] = 1;
        iArr3[5] = 0;
        iArr3[3] = 0;
        iArr3[1] = 0;
    }

    private static void q(q8.k kVar) {
        q8.a aVar = kVar.f30399c;
        if (kVar.f30404h) {
            kVar.f30398b = 10;
            kVar.f30395Y = kVar.f30414r;
            kVar.f30394X = 0;
            kVar.f30397a = 12;
            return;
        }
        q8.h hVar = kVar.f30407k;
        hVar.f30359b = null;
        hVar.f30360c = null;
        q8.h hVar2 = kVar.f30408l;
        hVar2.f30359b = null;
        hVar2.f30360c = null;
        q8.h hVar3 = kVar.f30409m;
        hVar3.f30359b = null;
        hVar3.f30360c = null;
        q8.a.j(aVar);
        g(aVar, kVar);
        if (kVar.f30403g != 0 || kVar.f30406j) {
            if (kVar.f30405i || kVar.f30406j) {
                q8.a.g(aVar);
                kVar.f30397a = kVar.f30406j ? 4 : 5;
            } else {
                kVar.f30397a = 2;
            }
            if (kVar.f30406j) {
                return;
            }
            kVar.f30388R += kVar.f30403g;
            if (kVar.f30387Q < kVar.f30386P) {
                k(kVar);
            }
        }
    }

    private static int r(int[] iArr, int i9, q8.a aVar) {
        long j9 = aVar.f30341f;
        int i10 = aVar.f30342g;
        int i11 = (int) (j9 >>> i10);
        int i12 = i9 + (i11 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        int i13 = iArr[i12];
        int i14 = i13 >> 16;
        int i15 = i13 & 65535;
        if (i14 <= 8) {
            aVar.f30342g = i10 + i14;
            return i15;
        }
        int i16 = iArr[i12 + i15 + ((i11 & ((1 << i14) - 1)) >>> 8)];
        aVar.f30342g = i10 + (i16 >> 16) + 8;
        return i16 & 65535;
    }

    static void s(q8.k kVar, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        kVar.f30389S = bArr;
    }

    private static int t(int i9, int[] iArr, int i10) {
        return i9 < 16 ? iArr[(i10 + f30352b[i9]) & 3] + f30353c[i9] : i9 - 15;
    }

    private static boolean u(q8.k kVar) {
        int i9 = kVar.f30390T;
        if (i9 != 0) {
            kVar.f30394X += i9;
            kVar.f30390T = 0;
        }
        int min = java.lang.Math.min(kVar.f30392V - kVar.f30393W, kVar.f30395Y - kVar.f30394X);
        if (min != 0) {
            java.lang.System.arraycopy(kVar.f30400d, kVar.f30394X, kVar.f30396Z, kVar.f30391U + kVar.f30393W, min);
            kVar.f30393W += min;
            kVar.f30394X += min;
        }
        return kVar.f30393W < kVar.f30392V;
    }
}
