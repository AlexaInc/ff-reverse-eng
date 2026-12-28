package h4;

import android.app.Application;
import java.util.concurrent.atomic.AtomicReference;
import z3.AbstractC2546k;

/* renamed from: h4.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1578v {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicReference f19224a = new AtomicReference();

    public static InterfaceC1574t a(Application application) {
        AtomicReference atomicReference = f19224a;
        InterfaceC1574t interfaceC1574t = (InterfaceC1574t) atomicReference.get();
        if (interfaceC1574t != null) {
            return interfaceC1574t;
        }
        d1 a5 = f1.a();
        a5.a(9);
        a5.b(application.getPackageName());
        f1 c5 = a5.c();
        U3.p b5 = U3.p.b(application);
        J j5 = new J(application, b5, com.google.android.gms.games.internal.v2.resolution.a.a(), new N(application, b5, new C1576u(application, c5)));
        while (!k.b.a(atomicReference, null, j5) && atomicReference.get() == null) {
        }
        return (InterfaceC1574t) AbstractC2546k.l((InterfaceC1574t) f19224a.get());
    }
}
