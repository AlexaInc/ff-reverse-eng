package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.Set f15818a = java.util.Collections.newSetFromMap(new java.util.WeakHashMap());

    public interface a extends x3.InterfaceC3422e {
    }

    public interface b extends x3.InterfaceC3427j {
    }

    public static java.util.Set b() {
        java.util.Set set = f15818a;
        synchronized (set) {
        }
        return set;
    }

    public abstract com.google.android.gms.common.api.internal.a a(com.google.android.gms.common.api.internal.a aVar);

    public abstract android.content.Context c();

    public abstract android.os.Looper d();

    public boolean e(x3.InterfaceC3430m interfaceC3430m) {
        throw new java.lang.UnsupportedOperationException();
    }

    public void f() {
        throw new java.lang.UnsupportedOperationException();
    }
}
