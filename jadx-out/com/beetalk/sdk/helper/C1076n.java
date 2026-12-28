package com.beetalk.sdk.helper;

/* renamed from: com.beetalk.sdk.helper.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1076n {

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.Map f13373b = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final com.beetalk.sdk.helper.C1076n.a f13374a;

    /* renamed from: com.beetalk.sdk.helper.n$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicLong f13375a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicInteger f13376b;

        /* renamed from: c, reason: collision with root package name */
        private final long f13377c;

        /* renamed from: d, reason: collision with root package name */
        private final int f13378d;

        /* renamed from: e, reason: collision with root package name */
        private final java.util.Map f13379e;

        /* renamed from: f, reason: collision with root package name */
        protected java.io.File f13380f;

        public static /* synthetic */ java.lang.Object a(com.beetalk.sdk.helper.C1076n.a aVar) {
            java.io.File[] listFiles = aVar.f13380f.listFiles();
            if (listFiles == null) {
                return null;
            }
            int i9 = 0;
            int i10 = 0;
            for (java.io.File file : listFiles) {
                i9 = (int) (i9 + aVar.g(file));
                i10++;
                aVar.f13379e.put(file, java.lang.Long.valueOf(file.lastModified()));
            }
            aVar.f13375a.set(i9);
            aVar.f13376b.set(i10);
            return null;
        }

        private void f() {
            c1.i.f(new java.util.concurrent.Callable() { // from class: com.beetalk.sdk.helper.m
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    return com.beetalk.sdk.helper.C1076n.a.a(com.beetalk.sdk.helper.C1076n.a.this);
                }
            });
        }

        private long g(java.io.File file) {
            return file.length();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public java.io.File h(java.lang.String str) {
            java.io.File i9 = i(str);
            long currentTimeMillis = java.lang.System.currentTimeMillis();
            i9.setLastModified(currentTimeMillis);
            this.f13379e.put(i9, java.lang.Long.valueOf(currentTimeMillis));
            return i9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public java.io.File i(java.lang.String str) {
            return new java.io.File(this.f13380f, str.hashCode() + "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(java.io.File file) {
            int i9 = this.f13376b.get();
            while (i9 + 1 > this.f13378d) {
                this.f13375a.addAndGet(-l());
                i9 = this.f13376b.addAndGet(-1);
            }
            this.f13376b.addAndGet(1);
            long g9 = g(file);
            long j9 = this.f13375a.get();
            while (j9 + g9 > this.f13377c) {
                j9 = this.f13375a.addAndGet(-l());
            }
            this.f13375a.addAndGet(g9);
            long currentTimeMillis = java.lang.System.currentTimeMillis();
            file.setLastModified(currentTimeMillis);
            this.f13379e.put(file, java.lang.Long.valueOf(currentTimeMillis));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean k(java.lang.String str) {
            return h(str).delete();
        }

        private long l() {
            java.io.File file;
            if (this.f13379e.isEmpty()) {
                return 0L;
            }
            java.util.Set<java.util.Map.Entry> entrySet = this.f13379e.entrySet();
            synchronized (this.f13379e) {
                try {
                    file = null;
                    java.lang.Long l9 = null;
                    for (java.util.Map.Entry entry : entrySet) {
                        if (file == null) {
                            file = (java.io.File) entry.getKey();
                            l9 = (java.lang.Long) entry.getValue();
                        } else {
                            java.lang.Long l10 = (java.lang.Long) entry.getValue();
                            if (l10.longValue() < l9.longValue()) {
                                file = (java.io.File) entry.getKey();
                                l9 = l10;
                            }
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            long g9 = g(file);
            if (file.delete()) {
                this.f13379e.remove(file);
            }
            return g9;
        }

        private a(java.io.File file, long j9, int i9) {
            this.f13379e = j$.util.DesugarCollections.synchronizedMap(new java.util.HashMap());
            this.f13380f = file;
            this.f13377c = j9;
            this.f13378d = i9;
            this.f13375a = new java.util.concurrent.atomic.AtomicLong();
            this.f13376b = new java.util.concurrent.atomic.AtomicInteger();
            f();
        }
    }

    /* renamed from: com.beetalk.sdk.helper.n$b */
    private static class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] f(android.graphics.Bitmap bitmap) {
            if (bitmap == null) {
                return null;
            }
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static android.graphics.Bitmap g(byte[] bArr) {
            if (bArr.length == 0) {
                return null;
            }
            return android.graphics.BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] h(byte[] bArr) {
            return l(bArr) ? i(bArr, m(bArr, ' ') + 1, bArr.length) : bArr;
        }

        private static byte[] i(byte[] bArr, int i9, int i10) {
            int i11 = i10 - i9;
            if (i11 >= 0) {
                byte[] bArr2 = new byte[i11];
                java.lang.System.arraycopy(bArr, i9, bArr2, 0, java.lang.Math.min(bArr.length - i9, i11));
                return bArr2;
            }
            throw new java.lang.IllegalArgumentException(i9 + " > " + i10);
        }

        private static java.lang.String j(int i9) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.System.currentTimeMillis() + "");
            while (sb.length() < 13) {
                sb.insert(0, "0");
            }
            return ((java.lang.Object) sb) + "-" + i9 + ' ';
        }

        private static java.lang.String[] k(byte[] bArr) {
            if (l(bArr)) {
                return new java.lang.String[]{new java.lang.String(i(bArr, 0, 13)), new java.lang.String(i(bArr, 14, m(bArr, ' ')))};
            }
            return null;
        }

        private static boolean l(byte[] bArr) {
            return bArr != null && bArr.length > 15 && bArr[13] == 45 && m(bArr, ' ') > 14;
        }

        private static int m(byte[] bArr, char c9) {
            for (int i9 = 0; i9 < bArr.length; i9++) {
                if (bArr[i9] == c9) {
                    return i9;
                }
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte[] bArr) {
            java.lang.String[] k9 = k(bArr);
            if (k9 != null && k9.length == 2) {
                java.lang.String str = k9[0];
                while (str.startsWith("0")) {
                    str = str.substring(1);
                }
                if (java.lang.System.currentTimeMillis() > java.lang.Long.parseLong(str) + (java.lang.Long.parseLong(k9[1]) * 1000)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] o(int i9, byte[] bArr) {
            byte[] bytes = j(i9).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            java.lang.System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            java.lang.System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }
    }

    private C1076n(java.io.File file, long j9, int i9) {
        if (file.exists() || file.mkdirs()) {
            this.f13374a = new com.beetalk.sdk.helper.C1076n.a(file, j9, i9);
            return;
        }
        throw new java.lang.RuntimeException("can't make dirs in " + file.getAbsolutePath());
    }

    public static com.beetalk.sdk.helper.C1076n a(android.content.Context context, java.lang.String str) {
        return b(new java.io.File(context.getCacheDir(), str), 50000000L, com.google.protobuf.Reader.READ_DONE);
    }

    public static com.beetalk.sdk.helper.C1076n b(java.io.File file, long j9, int i9) {
        java.util.Map map = f13373b;
        com.beetalk.sdk.helper.C1076n c1076n = (com.beetalk.sdk.helper.C1076n) map.get(file.getAbsoluteFile() + e());
        if (c1076n != null) {
            return c1076n;
        }
        com.beetalk.sdk.helper.C1076n c1076n2 = new com.beetalk.sdk.helper.C1076n(file, j9, i9);
        map.put(file.getAbsolutePath() + e(), c1076n2);
        return c1076n2;
    }

    private static java.lang.String e() {
        return "_" + android.os.Process.myPid();
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0033: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:52), block:B:38:0x0033 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] c(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            com.beetalk.sdk.helper.n$a r1 = r5.f13374a     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.io.File r1 = com.beetalk.sdk.helper.C1076n.a.b(r1, r6)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r2 != 0) goto Le
            return r0
        Le:
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.lang.String r3 = "r"
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            long r3 = r2.length()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            int r1 = (int) r3     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            r2.read(r1)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            boolean r3 = com.beetalk.sdk.helper.C1076n.b.d(r1)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            if (r3 != 0) goto L37
            byte[] r6 = com.beetalk.sdk.helper.C1076n.b.c(r1)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            r2.close()     // Catch: java.io.IOException -> L2d
            return r6
        L2d:
            r0 = move-exception
            r0.printStackTrace()
            return r6
        L32:
            r6 = move-exception
            r0 = r2
            goto L55
        L35:
            r6 = move-exception
            goto L47
        L37:
            r2.close()     // Catch: java.io.IOException -> L3b
            goto L3f
        L3b:
            r1 = move-exception
            r1.printStackTrace()
        L3f:
            r5.i(r6)
            return r0
        L43:
            r6 = move-exception
            goto L55
        L45:
            r6 = move-exception
            r2 = r0
        L47:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L54
            r2.close()     // Catch: java.io.IOException -> L50
            goto L54
        L50:
            r6 = move-exception
            r6.printStackTrace()
        L54:
            return r0
        L55:
            if (r0 == 0) goto L5f
            r0.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r0 = move-exception
            r0.printStackTrace()
        L5f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.helper.C1076n.c(java.lang.String):byte[]");
    }

    public android.graphics.Bitmap d(java.lang.String str) {
        if (c(str) == null) {
            return null;
        }
        return com.beetalk.sdk.helper.C1076n.b.g(c(str));
    }

    public void f(java.lang.String str, android.graphics.Bitmap bitmap, int i9) {
        h(str, com.beetalk.sdk.helper.C1076n.b.f(bitmap), i9);
    }

    public void g(java.lang.String str, byte[] bArr) {
        java.io.FileOutputStream fileOutputStream;
        java.io.File i9 = this.f13374a.i(str);
        java.io.FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new java.io.FileOutputStream(i9);
            } catch (java.lang.Throwable th) {
                th = th;
            }
        } catch (java.lang.Exception e9) {
            e = e9;
        }
        try {
            fileOutputStream.write(bArr);
            try {
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (java.io.IOException e10) {
                e = e10;
                e.printStackTrace();
                this.f13374a.j(i9);
            }
        } catch (java.lang.Exception e11) {
            e = e11;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (java.io.IOException e12) {
                    e = e12;
                    e.printStackTrace();
                    this.f13374a.j(i9);
                }
            }
            this.f13374a.j(i9);
        } catch (java.lang.Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (java.io.IOException e13) {
                    e13.printStackTrace();
                }
            }
            this.f13374a.j(i9);
            throw th;
        }
        this.f13374a.j(i9);
    }

    public void h(java.lang.String str, byte[] bArr, int i9) {
        g(str, com.beetalk.sdk.helper.C1076n.b.o(i9, bArr));
    }

    public boolean i(java.lang.String str) {
        return this.f13374a.k(str);
    }
}
