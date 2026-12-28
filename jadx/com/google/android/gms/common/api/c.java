package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import x3.InterfaceC2486m;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f12735a = Collections.newSetFromMap(new WeakHashMap());

    public interface a extends InterfaceC2478e {
    }

    public interface b extends InterfaceC2483j {
    }

    public static Set b() {
        Set set = f12735a;
        synchronized (set) {
        }
        return set;
    }

    public abstract com.google.android.gms.common.api.internal.a a(com.google.android.gms.common.api.internal.a aVar);

    public abstract Context c();

    public abstract Looper d();

    public boolean e(InterfaceC2486m interfaceC2486m) {
        throw new UnsupportedOperationException();
    }

    public void f() {
        throw new UnsupportedOperationException();
    }
}
