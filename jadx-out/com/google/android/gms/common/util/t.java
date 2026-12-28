package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final int f16136a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.reflect.Method f16137b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.reflect.Method f16138c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.reflect.Method f16139d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.reflect.Method f16140e;

    /* renamed from: f, reason: collision with root package name */
    private static final java.lang.reflect.Method f16141f;

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.reflect.Method f16142g;

    /* renamed from: h, reason: collision with root package name */
    private static final java.lang.reflect.Method f16143h;

    /* renamed from: i, reason: collision with root package name */
    private static final java.lang.reflect.Method f16144i;

    /* renamed from: j, reason: collision with root package name */
    private static java.lang.Boolean f16145j;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = "add"
            java.lang.Class r5 = java.lang.Integer.TYPE
            java.lang.Class<android.os.WorkSource> r6 = android.os.WorkSource.class
            int r7 = android.os.Process.myUid()
            com.google.android.gms.common.util.t.f16136a = r7
            r7 = 0
            java.lang.Class[] r8 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L1b
            r8[r1] = r5     // Catch: java.lang.Exception -> L1b
            java.lang.reflect.Method r8 = r6.getMethod(r4, r8)     // Catch: java.lang.Exception -> L1b
            goto L1c
        L1b:
            r8 = r7
        L1c:
            com.google.android.gms.common.util.t.f16137b = r8
            java.lang.Class[] r8 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L29
            r8[r1] = r5     // Catch: java.lang.Exception -> L29
            r8[r2] = r3     // Catch: java.lang.Exception -> L29
            java.lang.reflect.Method r4 = r6.getMethod(r4, r8)     // Catch: java.lang.Exception -> L29
            goto L2a
        L29:
            r4 = r7
        L2a:
            com.google.android.gms.common.util.t.f16138c = r4
            java.lang.String r4 = "size"
            java.lang.reflect.Method r4 = r6.getMethod(r4, r7)     // Catch: java.lang.Exception -> L33
            goto L34
        L33:
            r4 = r7
        L34:
            com.google.android.gms.common.util.t.f16139d = r4
            java.lang.String r4 = "get"
            java.lang.Class[] r8 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L41
            r8[r1] = r5     // Catch: java.lang.Exception -> L41
            java.lang.reflect.Method r4 = r6.getMethod(r4, r8)     // Catch: java.lang.Exception -> L41
            goto L42
        L41:
            r4 = r7
        L42:
            com.google.android.gms.common.util.t.f16140e = r4
            java.lang.String r4 = "getName"
            java.lang.Class[] r8 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L4f
            r8[r1] = r5     // Catch: java.lang.Exception -> L4f
            java.lang.reflect.Method r4 = r6.getMethod(r4, r8)     // Catch: java.lang.Exception -> L4f
            goto L51
        L4f:
            r4 = r7
        L51:
            com.google.android.gms.common.util.t.f16141f = r4
            boolean r4 = com.google.android.gms.common.util.o.h()
            java.lang.String r8 = "WorkSourceUtil"
            if (r4 == 0) goto L68
            java.lang.String r4 = "createWorkChain"
            java.lang.reflect.Method r4 = r6.getMethod(r4, r7)     // Catch: java.lang.Exception -> L62
            goto L69
        L62:
            r4 = move-exception
            java.lang.String r9 = "Missing WorkChain API createWorkChain"
            android.util.Log.w(r8, r9, r4)
        L68:
            r4 = r7
        L69:
            com.google.android.gms.common.util.t.f16142g = r4
            boolean r4 = com.google.android.gms.common.util.o.h()
            if (r4 == 0) goto L8a
            java.lang.String r4 = "android.os.WorkSource$WorkChain"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Exception -> L84
            java.lang.String r9 = "addNode"
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L84
            r0[r1] = r5     // Catch: java.lang.Exception -> L84
            r0[r2] = r3     // Catch: java.lang.Exception -> L84
            java.lang.reflect.Method r0 = r4.getMethod(r9, r0)     // Catch: java.lang.Exception -> L84
            goto L8b
        L84:
            r0 = move-exception
            java.lang.String r1 = "Missing WorkChain class"
            android.util.Log.w(r8, r1, r0)
        L8a:
            r0 = r7
        L8b:
            com.google.android.gms.common.util.t.f16143h = r0
            boolean r0 = com.google.android.gms.common.util.o.h()
            if (r0 == 0) goto L9d
            java.lang.String r0 = "isEmpty"
            java.lang.reflect.Method r0 = r6.getMethod(r0, r7)     // Catch: java.lang.Exception -> L9d
            r0.setAccessible(r2)     // Catch: java.lang.Exception -> L9e
            goto L9e
        L9d:
            r0 = r7
        L9e:
            com.google.android.gms.common.util.t.f16144i = r0
            com.google.android.gms.common.util.t.f16145j = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.t.<clinit>():void");
    }

    public static void a(android.os.WorkSource workSource, int i9, java.lang.String str) {
        java.lang.reflect.Method method = f16138c;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, java.lang.Integer.valueOf(i9), str);
                return;
            } catch (java.lang.Exception e9) {
                android.util.Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e9);
                return;
            }
        }
        java.lang.reflect.Method method2 = f16137b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, java.lang.Integer.valueOf(i9));
            } catch (java.lang.Exception e10) {
                android.util.Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
            }
        }
    }

    public static android.os.WorkSource b(android.content.Context context, java.lang.String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                android.content.pm.ApplicationInfo c9 = I3.e.a(context).c(str, 0);
                if (c9 == null) {
                    android.util.Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i9 = c9.uid;
                android.os.WorkSource workSource = new android.os.WorkSource();
                a(workSource, i9, str);
                return workSource;
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
                android.util.Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    public static synchronized boolean c(android.content.Context context) {
        synchronized (com.google.android.gms.common.util.t.class) {
            java.lang.Boolean bool = f16145j;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (context == null) {
                return false;
            }
            boolean z9 = androidx.core.content.b.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
            f16145j = java.lang.Boolean.valueOf(z9);
            return z9;
        }
    }
}
