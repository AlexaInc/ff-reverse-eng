package U7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    private static final void a(v7.InterfaceC3351c interfaceC3351c, java.lang.Throwable th) {
        s7.C3243p.a aVar = s7.C3243p.f30730b;
        interfaceC3351c.resumeWith(s7.C3243p.b(s7.AbstractC3244q.a(th)));
        throw th;
    }

    public static final void b(kotlin.jvm.functions.Function2 function2, java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c, kotlin.jvm.functions.Function1 function1) {
        try {
            v7.InterfaceC3351c c9 = w7.b.c(w7.b.a(function2, obj, interfaceC3351c));
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            T7.AbstractC0646l.b(c9, s7.C3243p.b(kotlin.Unit.f27331a), function1);
        } catch (java.lang.Throwable th) {
            a(interfaceC3351c, th);
        }
    }

    public static final void c(v7.InterfaceC3351c interfaceC3351c, v7.InterfaceC3351c interfaceC3351c2) {
        try {
            v7.InterfaceC3351c c9 = w7.b.c(interfaceC3351c);
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            T7.AbstractC0646l.c(c9, s7.C3243p.b(kotlin.Unit.f27331a), null, 2, null);
        } catch (java.lang.Throwable th) {
            a(interfaceC3351c2, th);
        }
    }

    public static /* synthetic */ void d(kotlin.jvm.functions.Function2 function2, java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c, kotlin.jvm.functions.Function1 function1, int i9, java.lang.Object obj2) {
        if ((i9 & 4) != 0) {
            function1 = null;
        }
        b(function2, obj, interfaceC3351c, function1);
    }
}
