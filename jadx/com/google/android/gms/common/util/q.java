package com.google.android.gms.common.util;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static String f13049a;

    /* renamed from: b, reason: collision with root package name */
    private static int f13050b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f13051c;

    public static String a() {
        BufferedReader bufferedReader;
        String processName;
        if (f13049a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                f13049a = processName;
            } else {
                int i5 = f13050b;
                if (i5 == 0) {
                    i5 = Process.myPid();
                    f13050b = i5;
                }
                String str = null;
                str = null;
                str = null;
                BufferedReader bufferedReader2 = null;
                if (i5 > 0) {
                    try {
                        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 14);
                        sb.append("/proc/");
                        sb.append(i5);
                        sb.append("/cmdline");
                        String sb2 = sb.toString();
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(sb2));
                        } finally {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    } catch (IOException unused) {
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        String readLine = bufferedReader.readLine();
                        AbstractC2546k.l(readLine);
                        str = readLine.trim();
                    } catch (IOException unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        l.a(bufferedReader2);
                        throw th;
                    }
                    l.a(bufferedReader);
                }
                f13049a = str;
            }
        }
        return f13049a;
    }

    public static boolean b() {
        boolean isIsolated;
        Boolean bool = f13051c;
        if (bool == null) {
            if (o.h()) {
                isIsolated = Process.isIsolated();
                bool = Boolean.valueOf(isIsolated);
            } else {
                try {
                    Object a5 = f4.r.a(Process.class, "isIsolated", new f4.q[0]);
                    Object[] objArr = new Object[0];
                    if (a5 == null) {
                        throw new f4.u(f4.t.a("expected a non-null reference", objArr));
                    }
                    bool = (Boolean) a5;
                } catch (ReflectiveOperationException unused) {
                    bool = Boolean.FALSE;
                }
            }
            f13051c = bool;
        }
        return bool.booleanValue();
    }
}
