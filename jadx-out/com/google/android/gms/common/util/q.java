package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.String f16132a;

    /* renamed from: b, reason: collision with root package name */
    private static int f16133b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.Boolean f16134c;

    public static java.lang.String a() {
        java.io.BufferedReader bufferedReader;
        java.lang.String processName;
        if (f16132a == null) {
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                processName = android.app.Application.getProcessName();
                f16132a = processName;
            } else {
                int i9 = f16133b;
                if (i9 == 0) {
                    i9 = android.os.Process.myPid();
                    f16133b = i9;
                }
                java.lang.String str = null;
                str = null;
                str = null;
                java.io.BufferedReader bufferedReader2 = null;
                if (i9 > 0) {
                    try {
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i9).length() + 14);
                        sb.append("/proc/");
                        sb.append(i9);
                        sb.append("/cmdline");
                        java.lang.String sb2 = sb.toString();
                        android.os.StrictMode.ThreadPolicy allowThreadDiskReads = android.os.StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new java.io.BufferedReader(new java.io.FileReader(sb2));
                        } finally {
                            android.os.StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    } catch (java.io.IOException unused) {
                        bufferedReader = null;
                    } catch (java.lang.Throwable th) {
                        th = th;
                    }
                    try {
                        java.lang.String readLine = bufferedReader.readLine();
                        z3.AbstractC3519k.l(readLine);
                        str = readLine.trim();
                    } catch (java.io.IOException unused2) {
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        com.google.android.gms.common.util.l.a(bufferedReader2);
                        throw th;
                    }
                    com.google.android.gms.common.util.l.a(bufferedReader);
                }
                f16132a = str;
            }
        }
        return f16132a;
    }

    public static boolean b() {
        boolean isIsolated;
        java.lang.Boolean bool = f16134c;
        if (bool == null) {
            if (com.google.android.gms.common.util.o.h()) {
                isIsolated = android.os.Process.isIsolated();
                bool = java.lang.Boolean.valueOf(isIsolated);
            } else {
                try {
                    java.lang.Object a9 = f4.r.a(android.os.Process.class, "isIsolated", new f4.q[0]);
                    java.lang.Object[] objArr = new java.lang.Object[0];
                    if (a9 == null) {
                        throw new f4.u(f4.t.a("expected a non-null reference", objArr));
                    }
                    bool = (java.lang.Boolean) a9;
                } catch (java.lang.ReflectiveOperationException unused) {
                    bool = java.lang.Boolean.FALSE;
                }
            }
            f16134c = bool;
        }
        return bool.booleanValue();
    }
}
