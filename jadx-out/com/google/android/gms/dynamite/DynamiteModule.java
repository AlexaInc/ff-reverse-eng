package com.google.android.gms.dynamite;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class DynamiteModule {

    /* renamed from: h, reason: collision with root package name */
    private static java.lang.Boolean f16288h = null;

    /* renamed from: i, reason: collision with root package name */
    private static java.lang.String f16289i = null;

    /* renamed from: j, reason: collision with root package name */
    private static boolean f16290j = false;

    /* renamed from: k, reason: collision with root package name */
    private static int f16291k = -1;

    /* renamed from: l, reason: collision with root package name */
    private static java.lang.Boolean f16292l;

    /* renamed from: r, reason: collision with root package name */
    private static com.google.android.gms.dynamite.n f16298r;

    /* renamed from: s, reason: collision with root package name */
    private static com.google.android.gms.dynamite.o f16299s;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f16300a;

    /* renamed from: m, reason: collision with root package name */
    private static final java.lang.ThreadLocal f16293m = new java.lang.ThreadLocal();

    /* renamed from: n, reason: collision with root package name */
    private static final java.lang.ThreadLocal f16294n = new com.google.android.gms.dynamite.c();

    /* renamed from: o, reason: collision with root package name */
    private static final com.google.android.gms.dynamite.DynamiteModule.b.a f16295o = new com.google.android.gms.dynamite.d();

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16282b = new com.google.android.gms.dynamite.e();

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16283c = new com.google.android.gms.dynamite.f();

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16284d = new com.google.android.gms.dynamite.g();

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16285e = new com.google.android.gms.dynamite.h();

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16286f = new com.google.android.gms.dynamite.i();

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16287g = new com.google.android.gms.dynamite.j();

    /* renamed from: p, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16296p = new com.google.android.gms.dynamite.k();

    /* renamed from: q, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.DynamiteModule.b f16297q = new com.google.android.gms.dynamite.a();

    @com.google.android.gms.common.util.DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @androidx.annotation.NonNull
        public static java.lang.ClassLoader sClassLoader;
    }

    public static class a extends java.lang.Exception {
        /* synthetic */ a(java.lang.String str, java.lang.Throwable th, byte[] bArr) {
            super(str, th);
        }

        /* synthetic */ a(java.lang.String str, byte[] bArr) {
            super(str);
        }
    }

    public interface b {

        public interface a {
            int a(android.content.Context context, java.lang.String str, boolean z9);

            int b(android.content.Context context, java.lang.String str);
        }

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        public static class C0255b {

            /* renamed from: a, reason: collision with root package name */
            public int f16301a = 0;

            /* renamed from: b, reason: collision with root package name */
            public int f16302b = 0;

            /* renamed from: c, reason: collision with root package name */
            public int f16303c = 0;
        }

        com.google.android.gms.dynamite.DynamiteModule.b.C0255b a(android.content.Context context, java.lang.String str, com.google.android.gms.dynamite.DynamiteModule.b.a aVar);
    }

    private DynamiteModule(android.content.Context context) {
        z3.AbstractC3519k.l(context);
        this.f16300a = context;
    }

    public static int a(android.content.Context context, java.lang.String str) {
        try {
            java.lang.ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            java.lang.Class<?> loadClass = classLoader.loadClass(sb.toString());
            java.lang.reflect.Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            java.lang.reflect.Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (z3.AbstractC3517i.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            java.lang.String valueOf = java.lang.String.valueOf(declaredField.get(null));
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(valueOf.length() + 50 + java.lang.String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(valueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            android.util.Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (java.lang.ClassNotFoundException unused) {
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            android.util.Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (java.lang.Exception e9) {
            android.util.Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(java.lang.String.valueOf(e9.getMessage())));
            return 0;
        }
    }

    public static int b(android.content.Context context, java.lang.String str) {
        return e(context, str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02d7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02e6 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02dd A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.dynamite.DynamiteModule d(android.content.Context r30, com.google.android.gms.dynamite.DynamiteModule.b r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.d(android.content.Context, com.google.android.gms.dynamite.DynamiteModule$b, java.lang.String):com.google.android.gms.dynamite.DynamiteModule");
    }

    public static int e(android.content.Context context, java.lang.String str, boolean z9) {
        java.lang.reflect.Field declaredField;
        java.lang.Throwable th;
        android.os.RemoteException remoteException;
        android.database.Cursor cursor;
        try {
            synchronized (com.google.android.gms.dynamite.DynamiteModule.class) {
                java.lang.Boolean bool = f16288h;
                int i9 = 0;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(com.google.android.gms.dynamite.DynamiteModule.DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (java.lang.ClassNotFoundException | java.lang.IllegalAccessException | java.lang.NoSuchFieldException e9) {
                        java.lang.String obj = e9.toString();
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(obj.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(obj);
                        android.util.Log.w("DynamiteModule", sb.toString());
                        bool = java.lang.Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        java.lang.ClassLoader classLoader = (java.lang.ClassLoader) declaredField.get(null);
                        if (classLoader == java.lang.ClassLoader.getSystemClassLoader()) {
                            bool = java.lang.Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                j(classLoader);
                            } catch (com.google.android.gms.dynamite.DynamiteModule.a unused) {
                            }
                            bool = java.lang.Boolean.TRUE;
                        } else {
                            if (!f(context)) {
                                return 0;
                            }
                            if (!f16290j) {
                                java.lang.Boolean bool2 = java.lang.Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int g9 = g(context, str, z9, true);
                                        java.lang.String str2 = f16289i;
                                        if (str2 != null && !str2.isEmpty()) {
                                            java.lang.ClassLoader a9 = Q3.d.a();
                                            if (a9 == null) {
                                                if (android.os.Build.VERSION.SDK_INT >= 29) {
                                                    Q3.b.a();
                                                    java.lang.String str3 = f16289i;
                                                    z3.AbstractC3519k.l(str3);
                                                    a9 = Q3.a.a(str3, java.lang.ClassLoader.getSystemClassLoader());
                                                } else {
                                                    java.lang.String str4 = f16289i;
                                                    z3.AbstractC3519k.l(str4);
                                                    a9 = new com.google.android.gms.dynamite.b(str4, java.lang.ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            j(a9);
                                            declaredField.set(null, a9);
                                            f16288h = bool2;
                                            return g9;
                                        }
                                        return g9;
                                    } catch (com.google.android.gms.dynamite.DynamiteModule.a unused2) {
                                        declaredField.set(null, java.lang.ClassLoader.getSystemClassLoader());
                                        bool = java.lang.Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, java.lang.ClassLoader.getSystemClassLoader());
                            bool = java.lang.Boolean.FALSE;
                        }
                        f16288h = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return g(context, str, z9, false);
                    } catch (com.google.android.gms.dynamite.DynamiteModule.a e10) {
                        java.lang.String message = e10.getMessage();
                        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(java.lang.String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        android.util.Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                com.google.android.gms.dynamite.n k9 = k(context);
                if (k9 != null) {
                    try {
                        try {
                            int P12 = k9.P1();
                            if (P12 >= 3) {
                                com.google.android.gms.dynamite.l lVar = (com.google.android.gms.dynamite.l) f16293m.get();
                                if (lVar == null || (cursor = lVar.f16304a) == null) {
                                    android.database.Cursor cursor2 = (android.database.Cursor) P3.b.k(k9.Q1(P3.b.M1(context), str, z9, ((java.lang.Long) f16294n.get()).longValue()));
                                    if (cursor2 != null) {
                                        try {
                                            if (cursor2.moveToFirst()) {
                                                int i10 = cursor2.getInt(0);
                                                r4 = (i10 <= 0 || !h(cursor2)) ? cursor2 : null;
                                                if (r4 != null) {
                                                    r4.close();
                                                }
                                                i9 = i10;
                                            }
                                        } catch (android.os.RemoteException e11) {
                                            remoteException = e11;
                                            r4 = cursor2;
                                            java.lang.String message2 = remoteException.getMessage();
                                            java.lang.StringBuilder sb3 = new java.lang.StringBuilder(java.lang.String.valueOf(message2).length() + 42);
                                            sb3.append("Failed to retrieve remote module version: ");
                                            sb3.append(message2);
                                            android.util.Log.w("DynamiteModule", sb3.toString());
                                            if (r4 != null) {
                                                r4.close();
                                            }
                                            return i9;
                                        } catch (java.lang.Throwable th2) {
                                            th = th2;
                                            r4 = cursor2;
                                            if (r4 == null) {
                                                throw th;
                                            }
                                            r4.close();
                                            throw th;
                                        }
                                    }
                                    android.util.Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                } else {
                                    i9 = cursor.getInt(0);
                                }
                            } else if (P12 == 2) {
                                android.util.Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                i9 = k9.O1(P3.b.M1(context), str, z9);
                            } else {
                                android.util.Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                i9 = k9.M1(P3.b.M1(context), str, z9);
                            }
                        } catch (android.os.RemoteException e12) {
                            remoteException = e12;
                        }
                    } catch (java.lang.Throwable th3) {
                        th = th3;
                    }
                }
                return i9;
            }
        } catch (java.lang.Throwable th4) {
            com.google.android.gms.common.util.g.a(context, th4);
            throw th4;
        }
    }

    private static boolean f(android.content.Context context) {
        android.content.pm.ApplicationInfo applicationInfo;
        java.lang.Boolean bool = java.lang.Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f16292l)) {
            return true;
        }
        boolean z9 = false;
        if (f16292l == null) {
            android.content.pm.ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != com.google.android.gms.common.util.o.i() ? 0 : 268435456);
            if (com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z9 = true;
            }
            f16292l = java.lang.Boolean.valueOf(z9);
            if (z9 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                android.util.Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f16290j = true;
            }
        }
        if (!z9) {
            android.util.Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x014b, code lost:
    
        r8.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0147: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:328), block:B:114:0x0147 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0163 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:15:0x00ef, B:17:0x00f5, B:20:0x00fd, B:33:0x012a, B:40:0x0133, B:44:0x0139, B:45:0x0140, B:11:0x014f, B:12:0x015d, B:51:0x015f, B:53:0x0163, B:54:0x0185, B:55:0x0186), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0186 A[Catch: all -> 0x0141, TRY_LEAVE, TryCatch #0 {all -> 0x0141, blocks: (B:15:0x00ef, B:17:0x00f5, B:20:0x00fd, B:33:0x012a, B:40:0x0133, B:44:0x0139, B:45:0x0140, B:11:0x014f, B:12:0x015d, B:51:0x015f, B:53:0x0163, B:54:0x0185, B:55:0x0186), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int g(android.content.Context r14, java.lang.String r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.g(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    private static boolean h(android.database.Cursor cursor) {
        com.google.android.gms.dynamite.l lVar = (com.google.android.gms.dynamite.l) f16293m.get();
        if (lVar == null || lVar.f16304a != null) {
            return false;
        }
        lVar.f16304a = cursor;
        return true;
    }

    private static com.google.android.gms.dynamite.DynamiteModule i(android.content.Context context, java.lang.String str) {
        android.util.Log.i("DynamiteModule", "Selected local version of ".concat(java.lang.String.valueOf(str)));
        return new com.google.android.gms.dynamite.DynamiteModule(context);
    }

    private static void j(java.lang.ClassLoader classLoader) {
        com.google.android.gms.dynamite.o oVar;
        byte[] bArr = null;
        try {
            android.os.IBinder iBinder = (android.os.IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                oVar = null;
            } else {
                android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                oVar = queryLocalInterface instanceof com.google.android.gms.dynamite.o ? (com.google.android.gms.dynamite.o) queryLocalInterface : new com.google.android.gms.dynamite.o(iBinder);
            }
            f16299s = oVar;
        } catch (java.lang.ClassNotFoundException e9) {
            e = e9;
            throw new com.google.android.gms.dynamite.DynamiteModule.a("Failed to instantiate dynamite loader", e, bArr);
        } catch (java.lang.IllegalAccessException e10) {
            e = e10;
            throw new com.google.android.gms.dynamite.DynamiteModule.a("Failed to instantiate dynamite loader", e, bArr);
        } catch (java.lang.InstantiationException e11) {
            e = e11;
            throw new com.google.android.gms.dynamite.DynamiteModule.a("Failed to instantiate dynamite loader", e, bArr);
        } catch (java.lang.NoSuchMethodException e12) {
            e = e12;
            throw new com.google.android.gms.dynamite.DynamiteModule.a("Failed to instantiate dynamite loader", e, bArr);
        } catch (java.lang.reflect.InvocationTargetException e13) {
            e = e13;
            throw new com.google.android.gms.dynamite.DynamiteModule.a("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    private static com.google.android.gms.dynamite.n k(android.content.Context context) {
        com.google.android.gms.dynamite.n nVar;
        synchronized (com.google.android.gms.dynamite.DynamiteModule.class) {
            com.google.android.gms.dynamite.n nVar2 = f16298r;
            if (nVar2 != null) {
                return nVar2;
            }
            try {
                android.os.IBinder iBinder = (android.os.IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    nVar = null;
                } else {
                    android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    nVar = queryLocalInterface instanceof com.google.android.gms.dynamite.n ? (com.google.android.gms.dynamite.n) queryLocalInterface : new com.google.android.gms.dynamite.n(iBinder);
                }
                if (nVar != null) {
                    f16298r = nVar;
                    return nVar;
                }
            } catch (java.lang.Exception e9) {
                java.lang.String message = e9.getMessage();
                java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                android.util.Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public android.os.IBinder c(java.lang.String str) {
        try {
            return (android.os.IBinder) this.f16300a.getClassLoader().loadClass(str).newInstance();
        } catch (java.lang.ClassNotFoundException | java.lang.IllegalAccessException | java.lang.InstantiationException e9) {
            throw new com.google.android.gms.dynamite.DynamiteModule.a("Failed to instantiate module class: ".concat(java.lang.String.valueOf(str)), e9, null);
        }
    }
}
