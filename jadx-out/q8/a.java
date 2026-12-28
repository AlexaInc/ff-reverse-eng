package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a {

    /* renamed from: d, reason: collision with root package name */
    private java.io.InputStream f30339d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f30340e;

    /* renamed from: f, reason: collision with root package name */
    long f30341f;

    /* renamed from: g, reason: collision with root package name */
    int f30342g;

    /* renamed from: h, reason: collision with root package name */
    private int f30343h;

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f30336a = new byte[4160];

    /* renamed from: b, reason: collision with root package name */
    private final int[] f30337b = new int[1040];

    /* renamed from: c, reason: collision with root package name */
    private final q8.i f30338c = new q8.i();

    /* renamed from: i, reason: collision with root package name */
    private int f30344i = 0;

    a() {
    }

    static void a(q8.a aVar, boolean z9) {
        if (aVar.f30340e) {
            int i9 = ((aVar.f30343h << 2) + ((aVar.f30342g + 7) >> 3)) - 8;
            int i10 = aVar.f30344i;
            if (i9 > i10) {
                throw new q8.c("Read after end");
            }
            if (z9 && i9 != i10) {
                throw new q8.c("Unused bytes after end");
            }
        }
    }

    static void b(q8.a aVar) {
        java.io.InputStream inputStream = aVar.f30339d;
        aVar.f30339d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    static void c(q8.a aVar, byte[] bArr, int i9, int i10) {
        if ((aVar.f30342g & 7) != 0) {
            throw new q8.c("Unaligned copyBytes");
        }
        while (true) {
            int i11 = aVar.f30342g;
            if (i11 == 64 || i10 == 0) {
                break;
            }
            bArr[i9] = (byte) (aVar.f30341f >>> i11);
            aVar.f30342g = i11 + 8;
            i10--;
            i9++;
        }
        if (i10 == 0) {
            return;
        }
        int min = java.lang.Math.min(f(aVar), i10 >> 2);
        if (min > 0) {
            int i12 = min << 2;
            java.lang.System.arraycopy(aVar.f30336a, aVar.f30343h << 2, bArr, i9, i12);
            i9 += i12;
            i10 -= i12;
            aVar.f30343h += min;
        }
        if (i10 == 0) {
            return;
        }
        if (f(aVar) <= 0) {
            while (i10 > 0) {
                try {
                    int read = aVar.f30339d.read(bArr, i9, i10);
                    if (read == -1) {
                        throw new q8.c("Unexpected end of input");
                    }
                    i9 += read;
                    i10 -= read;
                } catch (java.io.IOException e9) {
                    throw new q8.c("Failed to read input", e9);
                }
            }
            return;
        }
        d(aVar);
        while (i10 != 0) {
            long j9 = aVar.f30341f;
            int i13 = aVar.f30342g;
            bArr[i9] = (byte) (j9 >>> i13);
            aVar.f30342g = i13 + 8;
            i10--;
            i9++;
        }
        a(aVar, false);
    }

    static void d(q8.a aVar) {
        int i9 = aVar.f30342g;
        if (i9 >= 32) {
            int[] iArr = aVar.f30337b;
            aVar.f30343h = aVar.f30343h + 1;
            aVar.f30341f = (iArr[r3] << 32) | (aVar.f30341f >>> 32);
            aVar.f30342g = i9 - 32;
        }
    }

    static void e(q8.a aVar, java.io.InputStream inputStream) {
        if (aVar.f30339d != null) {
            throw new java.lang.IllegalStateException("Bit reader already has associated input stream");
        }
        q8.i.b(aVar.f30338c, aVar.f30336a, aVar.f30337b);
        aVar.f30339d = inputStream;
        aVar.f30341f = 0L;
        aVar.f30342g = 64;
        aVar.f30343h = 1024;
        aVar.f30340e = false;
        h(aVar);
    }

    static int f(q8.a aVar) {
        return (aVar.f30340e ? (aVar.f30344i + 3) >> 2 : 1024) - aVar.f30343h;
    }

    static void g(q8.a aVar) {
        int i9 = (64 - aVar.f30342g) & 7;
        if (i9 != 0 && i(aVar, i9) != 0) {
            throw new q8.c("Corrupted padding bits");
        }
    }

    private static void h(q8.a aVar) {
        j(aVar);
        a(aVar, false);
        d(aVar);
        d(aVar);
    }

    static int i(q8.a aVar, int i9) {
        d(aVar);
        long j9 = aVar.f30341f;
        int i10 = aVar.f30342g;
        int i11 = ((int) (j9 >>> i10)) & ((1 << i9) - 1);
        aVar.f30342g = i10 + i9;
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        r4.f30340e = true;
        r4.f30344i = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r1 = r1 + 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void j(q8.a r4) {
        /*
            int r0 = r4.f30343h
            r1 = 1015(0x3f7, float:1.422E-42)
            if (r0 > r1) goto L7
            goto L12
        L7:
            boolean r1 = r4.f30340e
            if (r1 == 0) goto L1b
            int r4 = f(r4)
            r0 = -2
            if (r4 < r0) goto L13
        L12:
            return
        L13:
            q8.c r4 = new q8.c
            java.lang.String r0 = "No more input"
            r4.<init>(r0)
            throw r4
        L1b:
            int r0 = r0 << 2
            int r1 = 4096 - r0
            byte[] r2 = r4.f30336a
            r3 = 0
            java.lang.System.arraycopy(r2, r0, r2, r3, r1)
            r4.f30343h = r3
        L27:
            r0 = 4096(0x1000, float:5.74E-42)
            if (r1 >= r0) goto L4a
            java.io.InputStream r0 = r4.f30339d     // Catch: java.io.IOException -> L41
            byte[] r2 = r4.f30336a     // Catch: java.io.IOException -> L41
            int r3 = 4096 - r1
            int r0 = r0.read(r2, r1, r3)     // Catch: java.io.IOException -> L41
            if (r0 > 0) goto L3f
            r0 = 1
            r4.f30340e = r0     // Catch: java.io.IOException -> L41
            r4.f30344i = r1     // Catch: java.io.IOException -> L41
            int r1 = r1 + 3
            goto L4a
        L3f:
            int r1 = r1 + r0
            goto L27
        L41:
            r4 = move-exception
            q8.c r0 = new q8.c
            java.lang.String r1 = "Failed to read input"
            r0.<init>(r1, r4)
            throw r0
        L4a:
            q8.i r4 = r4.f30338c
            int r0 = r1 >> 2
            q8.i.a(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.a.j(q8.a):void");
    }

    static void k(q8.a aVar) {
        if (aVar.f30342g == 64) {
            h(aVar);
        }
    }
}
