package com.appff.haptic;

import android.text.TextUtils;
import android.util.Log;
import com.appff.haptic.base.Utils;
import d.AbstractC1451a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    static d.b f9918a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final String f9919b = "HapticsPlayerUtils";

    public static String a(File file) {
        if (!Utils.validatePath(file.getPath(), Utils.SUFFIX_HE)) {
            Log.d(f9919b, "Wrong parameter {patternFile: " + file.getPath() + "} doesn't exist or has wrong file format!");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        return sb.toString();
    }

    public static void b() {
        try {
            d.b bVar = f9918a;
            if (bVar == null) {
                Log.e(f9919b, "HapticsPlayer is null");
            } else {
                bVar.e();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void c(int i5) {
        String str;
        try {
            if (d.b.a()) {
                d.b bVar = f9918a;
                if (bVar == null) {
                    Log.e(f9919b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.g(i5);
                        return;
                    } catch (NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            Log.e(f9919b, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(int i5) {
        String str;
        try {
            if (d.b.a()) {
                d.b bVar = f9918a;
                if (bVar == null) {
                    Log.e(f9919b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.h(i5);
                        return;
                    } catch (NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            Log.e(f9919b, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b(int i5) {
        String str;
        try {
            if (d.b.a()) {
                d.b bVar = f9918a;
                if (bVar == null) {
                    Log.e(f9919b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.f(i5);
                        return;
                    } catch (NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            Log.e(f9919b, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(int i5, int i6, int i7) {
        String str;
        try {
            if (d.b.a()) {
                d.b bVar = f9918a;
                if (bVar == null) {
                    Log.e(f9919b, "HapticsPlayer is null");
                    return;
                } else {
                    try {
                        bVar.i(i5, i6, i7);
                        return;
                    } catch (NoSuchMethodError unused) {
                        str = "[interval,amplitude,freq],haven't integrate Haptic player 1.1";
                    }
                }
            } else {
                str = "The system does not support HapticsPlayer";
            }
            Log.e(f9919b, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(File file, int i5) {
        String str;
        try {
            if (d.b.a()) {
                String a5 = a(file);
                if (!TextUtils.isEmpty(a5)) {
                    AbstractC1451a.a(a5);
                    d.b bVar = new d.b(null);
                    f9918a = bVar;
                    bVar.b(i5);
                    return;
                }
                str = "empty pattern,do nothing";
            } else {
                str = "The system does not support HapticsPlayer";
            }
            Log.e(f9919b, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(File file, int i5, int i6, int i7) {
        try {
            if (!d.b.a()) {
                Log.e(f9919b, "[looper, interval, amplitude],The system does not support HapticsPlayer");
                return;
            }
            String a5 = a(file);
            if (TextUtils.isEmpty(a5)) {
                Log.e(f9919b, "empty pattern,do nothing");
                return;
            }
            AbstractC1451a.a(a5);
            d.b bVar = new d.b(null);
            f9918a = bVar;
            try {
                bVar.c(i5, i6, i7);
            } catch (NoSuchMethodError unused) {
                Log.w(f9919b, "haven't integrate Haptic player 1.1 !!!!!!! now we use Haptic player 1.0 to start vibrate");
                f9918a.b(i5);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(File file, int i5, int i6, int i7, int i8) {
        try {
            if (!d.b.a()) {
                Log.e(f9919b, "The system does not support HapticsPlayer");
                return;
            }
            String a5 = a(file);
            if (TextUtils.isEmpty(a5)) {
                Log.e(f9919b, "empty pattern,do nothing");
                return;
            }
            AbstractC1451a.a(a5);
            d.b bVar = new d.b(null);
            f9918a = bVar;
            try {
                bVar.d(i5, i6, i7, i8);
            } catch (NoSuchMethodError unused) {
                Log.w(f9919b, "[file, looper,interval,amplitude,freq],haven't integrate Haptic player 1.1 !!!!!!!now we use Haptic player 1.0 to start vibrate");
                f9918a.b(i5);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(String str, int i5) {
        try {
            if (!d.b.a()) {
                Log.e(f9919b, "The system does not support HapticsPlayer");
                return;
            }
            AbstractC1451a.a(str);
            d.b bVar = new d.b(null);
            f9918a = bVar;
            bVar.b(i5);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(String str, int i5, int i6, int i7, int i8) {
        try {
            if (d.b.a()) {
                AbstractC1451a.a(str);
                d.b bVar = new d.b(null);
                f9918a = bVar;
                try {
                    bVar.d(i5, i6, i7, i8);
                } catch (NoSuchMethodError unused) {
                    Log.w(f9919b, "[patternString, looper,interval,amplitude,freq],haven't integrate Haptic player 1.1 !!!!!!!now we use Haptic player 1.0 to start vibrate");
                    f9918a.b(i5);
                }
            } else {
                Log.e(f9919b, "The system does not support HapticsPlayer");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean a() {
        try {
            return d.b.a();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
