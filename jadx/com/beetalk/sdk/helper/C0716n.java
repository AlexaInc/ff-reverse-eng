package com.beetalk.sdk.helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Process;
import com.beetalk.sdk.helper.C0716n;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.beetalk.sdk.helper.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0716n {

    /* renamed from: b, reason: collision with root package name */
    private static final Map f10290b = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final a f10291a;

    /* renamed from: com.beetalk.sdk.helper.n$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicLong f10292a;

        /* renamed from: b, reason: collision with root package name */
        private final AtomicInteger f10293b;

        /* renamed from: c, reason: collision with root package name */
        private final long f10294c;

        /* renamed from: d, reason: collision with root package name */
        private final int f10295d;

        /* renamed from: e, reason: collision with root package name */
        private final Map f10296e;

        /* renamed from: f, reason: collision with root package name */
        protected File f10297f;

        public static /* synthetic */ Object a(a aVar) {
            File[] listFiles = aVar.f10297f.listFiles();
            if (listFiles == null) {
                return null;
            }
            int i5 = 0;
            int i6 = 0;
            for (File file : listFiles) {
                i5 = (int) (i5 + aVar.g(file));
                i6++;
                aVar.f10296e.put(file, Long.valueOf(file.lastModified()));
            }
            aVar.f10292a.set(i5);
            aVar.f10293b.set(i6);
            return null;
        }

        private void f() {
            c1.i.f(new Callable() { // from class: com.beetalk.sdk.helper.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C0716n.a.a(C0716n.a.this);
                }
            });
        }

        private long g(File file) {
            return file.length();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public File h(String str) {
            File i5 = i(str);
            long currentTimeMillis = System.currentTimeMillis();
            i5.setLastModified(currentTimeMillis);
            this.f10296e.put(i5, Long.valueOf(currentTimeMillis));
            return i5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public File i(String str) {
            return new File(this.f10297f, str.hashCode() + "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(File file) {
            int i5 = this.f10293b.get();
            while (i5 + 1 > this.f10295d) {
                this.f10292a.addAndGet(-l());
                i5 = this.f10293b.addAndGet(-1);
            }
            this.f10293b.addAndGet(1);
            long g5 = g(file);
            long j5 = this.f10292a.get();
            while (j5 + g5 > this.f10294c) {
                j5 = this.f10292a.addAndGet(-l());
            }
            this.f10292a.addAndGet(g5);
            long currentTimeMillis = System.currentTimeMillis();
            file.setLastModified(currentTimeMillis);
            this.f10296e.put(file, Long.valueOf(currentTimeMillis));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean k(String str) {
            return h(str).delete();
        }

        private long l() {
            File file;
            if (this.f10296e.isEmpty()) {
                return 0L;
            }
            Set<Map.Entry> entrySet = this.f10296e.entrySet();
            synchronized (this.f10296e) {
                try {
                    file = null;
                    Long l5 = null;
                    for (Map.Entry entry : entrySet) {
                        if (file == null) {
                            file = (File) entry.getKey();
                            l5 = (Long) entry.getValue();
                        } else {
                            Long l6 = (Long) entry.getValue();
                            if (l6.longValue() < l5.longValue()) {
                                file = (File) entry.getKey();
                                l5 = l6;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            long g5 = g(file);
            if (file.delete()) {
                this.f10296e.remove(file);
            }
            return g5;
        }

        private a(File file, long j5, int i5) {
            this.f10296e = DesugarCollections.synchronizedMap(new HashMap());
            this.f10297f = file;
            this.f10294c = j5;
            this.f10295d = i5;
            this.f10292a = new AtomicLong();
            this.f10293b = new AtomicInteger();
            f();
        }
    }

    /* renamed from: com.beetalk.sdk.helper.n$b */
    private static class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] f(Bitmap bitmap) {
            if (bitmap == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Bitmap g(byte[] bArr) {
            if (bArr.length == 0) {
                return null;
            }
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] h(byte[] bArr) {
            return l(bArr) ? i(bArr, m(bArr, ' ') + 1, bArr.length) : bArr;
        }

        private static byte[] i(byte[] bArr, int i5, int i6) {
            int i7 = i6 - i5;
            if (i7 >= 0) {
                byte[] bArr2 = new byte[i7];
                System.arraycopy(bArr, i5, bArr2, 0, Math.min(bArr.length - i5, i7));
                return bArr2;
            }
            throw new IllegalArgumentException(i5 + " > " + i6);
        }

        private static String j(int i5) {
            StringBuilder sb = new StringBuilder(System.currentTimeMillis() + "");
            while (sb.length() < 13) {
                sb.insert(0, "0");
            }
            return ((Object) sb) + "-" + i5 + ' ';
        }

        private static String[] k(byte[] bArr) {
            if (l(bArr)) {
                return new String[]{new String(i(bArr, 0, 13)), new String(i(bArr, 14, m(bArr, ' ')))};
            }
            return null;
        }

        private static boolean l(byte[] bArr) {
            return bArr != null && bArr.length > 15 && bArr[13] == 45 && m(bArr, ' ') > 14;
        }

        private static int m(byte[] bArr, char c5) {
            for (int i5 = 0; i5 < bArr.length; i5++) {
                if (bArr[i5] == c5) {
                    return i5;
                }
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte[] bArr) {
            String[] k5 = k(bArr);
            if (k5 != null && k5.length == 2) {
                String str = k5[0];
                while (str.startsWith("0")) {
                    str = str.substring(1);
                }
                if (System.currentTimeMillis() > Long.parseLong(str) + (Long.parseLong(k5[1]) * 1000)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] o(int i5, byte[] bArr) {
            byte[] bytes = j(i5).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }
    }

    private C0716n(File file, long j5, int i5) {
        if (file.exists() || file.mkdirs()) {
            this.f10291a = new a(file, j5, i5);
            return;
        }
        throw new RuntimeException("can't make dirs in " + file.getAbsolutePath());
    }

    public static C0716n a(Context context, String str) {
        return b(new File(context.getCacheDir(), str), 50000000L, Integer.MAX_VALUE);
    }

    public static C0716n b(File file, long j5, int i5) {
        Map map = f10290b;
        C0716n c0716n = (C0716n) map.get(file.getAbsoluteFile() + e());
        if (c0716n != null) {
            return c0716n;
        }
        C0716n c0716n2 = new C0716n(file, j5, i5);
        map.put(file.getAbsolutePath() + e(), c0716n2);
        return c0716n2;
    }

    private static String e() {
        return "_" + Process.myPid();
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
            com.beetalk.sdk.helper.n$a r1 = r5.f10291a     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.io.File r1 = com.beetalk.sdk.helper.C0716n.a.b(r1, r6)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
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
            boolean r3 = com.beetalk.sdk.helper.C0716n.b.d(r1)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            if (r3 != 0) goto L37
            byte[] r6 = com.beetalk.sdk.helper.C0716n.b.c(r1)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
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
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.helper.C0716n.c(java.lang.String):byte[]");
    }

    public Bitmap d(String str) {
        if (c(str) == null) {
            return null;
        }
        return b.g(c(str));
    }

    public void f(String str, Bitmap bitmap, int i5) {
        h(str, b.f(bitmap), i5);
    }

    public void g(String str, byte[] bArr) {
        FileOutputStream fileOutputStream;
        File i5 = this.f10291a.i(str);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(i5);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e5) {
            e = e5;
        }
        try {
            fileOutputStream.write(bArr);
            try {
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e6) {
                e = e6;
                e.printStackTrace();
                this.f10291a.j(i5);
            }
        } catch (Exception e7) {
            e = e7;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e8) {
                    e = e8;
                    e.printStackTrace();
                    this.f10291a.j(i5);
                }
            }
            this.f10291a.j(i5);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            this.f10291a.j(i5);
            throw th;
        }
        this.f10291a.j(i5);
    }

    public void h(String str, byte[] bArr, int i5) {
        g(str, b.o(i5, bArr));
    }

    public boolean i(String str) {
        return this.f10291a.k(str);
    }
}
