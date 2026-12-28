package z3;

import j$.util.concurrent.ConcurrentHashMap;

/* renamed from: z3.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2543h {

    /* renamed from: b, reason: collision with root package name */
    private static final C2540e f24153b = new C2540e("LibraryVersion", "");

    /* renamed from: c, reason: collision with root package name */
    private static final C2543h f24154c = new C2543h();

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f24155a = new ConcurrentHashMap();

    protected C2543h() {
    }

    public static C2543h a() {
        return f24154c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bb  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "LibraryVersion"
            java.lang.String r1 = "Please provide a valid libraryName"
            z3.AbstractC2546k.g(r9, r1)
            java.lang.String r1 = " version is "
            java.lang.String r2 = "Failed to get app version for libraryName: "
            j$.util.concurrent.ConcurrentHashMap r3 = r8.f24155a
            boolean r4 = r3.containsKey(r9)
            if (r4 == 0) goto L1a
            java.lang.Object r9 = r3.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            return r9
        L1a:
            java.util.Properties r3 = new java.util.Properties
            r3.<init>()
            r4 = 0
            java.lang.String r5 = "/%s.properties"
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.io.IOException -> L8f java.lang.Throwable -> L91
            r7 = 0
            r6[r7] = r9     // Catch: java.io.IOException -> L8f java.lang.Throwable -> L91
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch: java.io.IOException -> L8f java.lang.Throwable -> L91
            java.lang.Class<z3.h> r6 = z3.C2543h.class
            java.io.InputStream r5 = r6.getResourceAsStream(r5)     // Catch: java.io.IOException -> L8f java.lang.Throwable -> L91
            if (r5 == 0) goto L6e
            r3.load(r5)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r6 = "version"
            java.lang.String r4 = r3.getProperty(r6, r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            z3.e r3 = z3.C2543h.f24153b     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r6 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            int r6 = r6 + 12
            java.lang.String r7 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            int r7 = r7.length()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            int r6 = r6 + r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r7.append(r9)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r7.append(r1)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r7.append(r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r3.f(r0, r1)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            goto Lb4
        L68:
            r9 = move-exception
            goto L8d
        L6a:
            r1 = move-exception
            r3 = r4
            r4 = r5
            goto L94
        L6e:
            z3.e r1 = z3.C2543h.f24153b     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r3 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            int r3 = r3.length()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            int r3 = r3 + 43
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r6.append(r2)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r6.append(r9)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r1.g(r0, r3)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            goto Lb4
        L8d:
            r4 = r5
            goto Lca
        L8f:
            r1 = move-exception
            goto L93
        L91:
            r9 = move-exception
            goto Lca
        L93:
            r3 = r4
        L94:
            z3.e r5 = z3.C2543h.f24153b     // Catch: java.lang.Throwable -> L91
            java.lang.String r6 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L91
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L91
            int r6 = r6 + 43
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L91
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L91
            r7.append(r2)     // Catch: java.lang.Throwable -> L91
            r7.append(r9)     // Catch: java.lang.Throwable -> L91
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Throwable -> L91
            r5.e(r0, r2, r1)     // Catch: java.lang.Throwable -> L91
            r5 = r4
            r4 = r3
        Lb4:
            if (r5 == 0) goto Lb9
            com.google.android.gms.common.util.l.a(r5)
        Lb9:
            if (r4 != 0) goto Lc4
            z3.e r1 = z3.C2543h.f24153b
            java.lang.String r2 = ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used"
            r1.b(r0, r2)
            java.lang.String r4 = "UNKNOWN"
        Lc4:
            j$.util.concurrent.ConcurrentHashMap r0 = r8.f24155a
            r0.put(r9, r4)
            return r4
        Lca:
            if (r4 == 0) goto Lcf
            com.google.android.gms.common.util.l.a(r4)
        Lcf:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.C2543h.b(java.lang.String):java.lang.String");
    }
}
