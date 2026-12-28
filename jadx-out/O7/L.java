package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class L {
    public static final java.lang.String a(java.lang.Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final java.lang.String b(java.lang.Object obj) {
        return java.lang.Integer.toHexString(java.lang.System.identityHashCode(obj));
    }

    public static final java.lang.String c(v7.InterfaceC3351c interfaceC3351c) {
        java.lang.Object b9;
        if (interfaceC3351c instanceof T7.C0645k) {
            return interfaceC3351c.toString();
        }
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(interfaceC3351c + '@' + b(interfaceC3351c));
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        if (s7.C3243p.d(b9) != null) {
            b9 = interfaceC3351c.getClass().getName() + '@' + b(interfaceC3351c);
        }
        return (java.lang.String) b9;
    }
}
