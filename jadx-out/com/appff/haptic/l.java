package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    static d.b f13001a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f13002b = "HapticsPlayerUtils";

    public static java.lang.String a(java.io.File file) {
        if (!com.appff.haptic.base.Utils.validatePath(file.getPath(), com.appff.haptic.base.Utils.SUFFIX_HE)) {
            android.util.Log.d(f13002b, "Wrong parameter {patternFile: " + file.getPath() + "} doesn't exist or has wrong file format!");
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(file)));
            while (true) {
                java.lang.String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
        return sb.toString();
    }

    public static void b() {
        try {
            d.b bVar = f13001a;
            if (bVar == null) {
                android.util.Log.e(f13002b, "HapticsPlayer is null");
            } else {
                bVar.e();
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void c(int i9) {
        java.lang.String str;
        try {
            if (d.b.a()) {
                d.b bVar = f13001a;
                if (bVar == null) {
                    android.util.Log.e(f13002b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.g(i9);
                        return;
                    } catch (java.lang.NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            android.util.Log.e(f13002b, str);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(int i9) {
        java.lang.String str;
        try {
            if (d.b.a()) {
                d.b bVar = f13001a;
                if (bVar == null) {
                    android.util.Log.e(f13002b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.h(i9);
                        return;
                    } catch (java.lang.NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            android.util.Log.e(f13002b, str);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b(int i9) {
        java.lang.String str;
        try {
            if (d.b.a()) {
                d.b bVar = f13001a;
                if (bVar == null) {
                    android.util.Log.e(f13002b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.f(i9);
                        return;
                    } catch (java.lang.NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            android.util.Log.e(f13002b, str);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(int i9, int i10, int i11) {
        java.lang.String str;
        try {
            if (d.b.a()) {
                d.b bVar = f13001a;
                if (bVar == null) {
                    android.util.Log.e(f13002b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.i(i9, i10, i11);
                        return;
                    } catch (java.lang.NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            android.util.Log.e(f13002b, str);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(java.io.File file, int i9) {
        java.lang.String str;
        try {
            if (d.b.a()) {
                java.lang.String a9 = a(file);
                if (!android.text.TextUtils.isEmpty(a9)) {
                    d.AbstractC1892a.a(a9);
                    d.b bVar = new d.b(null);
                    f13001a = bVar;
                    bVar.b(i9);
                    return;
                }
                str = "empty pattern,do nothing";
            } else {
                str = "The system does not support HapticsPlayer";
            }
            android.util.Log.e(f13002b, str);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(java.io.File file, int i9, int i10, int i11) {
        try {
            if (!d.b.a()) {
                android.util.Log.e(f13002b, "[looper, interval, amplitude],The system does not support HapticsPlayer");
                return;
            }
            java.lang.String a9 = a(file);
            if (android.text.TextUtils.isEmpty(a9)) {
                android.util.Log.e(f13002b, "empty pattern,do nothing");
                return;
            }
            d.AbstractC1892a.a(a9);
            d.b bVar = new d.b(null);
            f13001a = bVar;
            try {
                bVar.c(i9, i10, i11);
            } catch (java.lang.NoSuchMethodError unused) {
                android.util.Log.w(f13002b, "haven't integrate Haptic player 1.1 !!!!!!! now we use Haptic player 1.0 to start vibrate");
                f13001a.b(i9);
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(java.io.File file, int i9, int i10, int i11, int i12) {
        try {
            if (!d.b.a()) {
                android.util.Log.e(f13002b, "The system does not support HapticsPlayer");
                return;
            }
            java.lang.String a9 = a(file);
            if (android.text.TextUtils.isEmpty(a9)) {
                android.util.Log.e(f13002b, "empty pattern,do nothing");
                return;
            }
            d.AbstractC1892a.a(a9);
            d.b bVar = new d.b(null);
            f13001a = bVar;
            try {
                bVar.d(i9, i10, i11, i12);
            } catch (java.lang.NoSuchMethodError unused) {
                android.util.Log.w(f13002b, "[file, looper,interval,amplitude,freq],haven't integrate Haptic player 1.1 !!!!!!!now we use Haptic player 1.0 to start vibrate");
                f13001a.b(i9);
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(java.lang.String str, int i9) {
        try {
            if (!d.b.a()) {
                android.util.Log.e(f13002b, "The system does not support HapticsPlayer");
                return;
            }
            d.AbstractC1892a.a(str);
            d.b bVar = new d.b(null);
            f13001a = bVar;
            bVar.b(i9);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(java.lang.String str, int i9, int i10, int i11, int i12) {
        try {
            if (d.b.a()) {
                d.AbstractC1892a.a(str);
                d.b bVar = new d.b(null);
                f13001a = bVar;
                try {
                    bVar.d(i9, i10, i11, i12);
                } catch (java.lang.NoSuchMethodError unused) {
                    android.util.Log.w(f13002b, "[patternString, looper,interval,amplitude,freq],haven't integrate Haptic player 1.1 !!!!!!!now we use Haptic player 1.0 to start vibrate");
                    f13001a.b(i9);
                }
            } else {
                android.util.Log.e(f13002b, "The system does not support HapticsPlayer");
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean a() {
        try {
            return d.b.a();
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
