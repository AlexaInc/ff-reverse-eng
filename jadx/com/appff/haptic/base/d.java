package com.appff.haptic.base;

import android.content.Context;
import java.io.File;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static d f9878a;

    public static int a(int i5, int i6) {
        if (i6 < 41 || i6 > 68) {
            if (i5 <= 0 || i5 >= 50) {
                return (i5 < 50 || i5 > 100) ? 0 : 15;
            }
            return 10;
        }
        if (i5 > 0 && i5 < 50) {
            return 15;
        }
        if (i5 < 50 || i5 >= 75) {
            return (i5 < 75 || i5 > 100) ? 0 : 30;
        }
        return 20;
    }

    public abstract int a(String str);

    public abstract void a();

    public abstract void a(int i5);

    public abstract void a(int i5, int i6, int i7);

    public abstract void a(File file, int i5, int i6, int i7, int i8);

    public abstract void a(String str, int i5, int i6, int i7, int i8);

    public abstract void b(int i5);

    public abstract void b(int i5, int i6);

    public abstract void b(File file, int i5, int i6, int i7, int i8);

    public abstract void b(String str, int i5, int i6, int i7, int i8);

    public abstract void c(int i5);

    public static d a(Context context) {
        if (f9878a == null) {
            synchronized (d.class) {
                try {
                    if (f9878a == null) {
                        f9878a = new com.appff.haptic.a.a(context);
                    }
                } finally {
                }
            }
        }
        return f9878a;
    }
}
