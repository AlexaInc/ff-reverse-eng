package com.appff.haptic.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static com.appff.haptic.base.d f12961a;

    public static int a(int i9, int i10) {
        if (i10 < 41 || i10 > 68) {
            if (i9 <= 0 || i9 >= 50) {
                return (i9 < 50 || i9 > 100) ? 0 : 15;
            }
            return 10;
        }
        if (i9 > 0 && i9 < 50) {
            return 15;
        }
        if (i9 < 50 || i9 >= 75) {
            return (i9 < 75 || i9 > 100) ? 0 : 30;
        }
        return 20;
    }

    public abstract int a(java.lang.String str);

    public abstract void a();

    public abstract void a(int i9);

    public abstract void a(int i9, int i10, int i11);

    public abstract void a(java.io.File file, int i9, int i10, int i11, int i12);

    public abstract void a(java.lang.String str, int i9, int i10, int i11, int i12);

    public abstract void b(int i9);

    public abstract void b(int i9, int i10);

    public abstract void b(java.io.File file, int i9, int i10, int i11, int i12);

    public abstract void b(java.lang.String str, int i9, int i10, int i11, int i12);

    public abstract void c(int i9);

    public static com.appff.haptic.base.d a(android.content.Context context) {
        if (f12961a == null) {
            synchronized (com.appff.haptic.base.d.class) {
                try {
                    if (f12961a == null) {
                        f12961a = new com.appff.haptic.a.a(context);
                    }
                } finally {
                }
            }
        }
        return f12961a;
    }
}
