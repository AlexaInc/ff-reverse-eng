package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class C {
    public static final java.lang.Object a(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
        if (!(obj instanceof O7.C0561z)) {
            return s7.C3243p.b(obj);
        }
        s7.C3243p.a aVar = s7.C3243p.f30730b;
        return s7.C3243p.b(s7.AbstractC3244q.a(((O7.C0561z) obj).f3169a));
    }

    public static final java.lang.Object b(java.lang.Object obj, O7.InterfaceC0538l interfaceC0538l) {
        java.lang.Throwable d9 = s7.C3243p.d(obj);
        return d9 == null ? obj : new O7.C0561z(d9, false, 2, null);
    }

    public static final java.lang.Object c(java.lang.Object obj, kotlin.jvm.functions.Function1 function1) {
        java.lang.Throwable d9 = s7.C3243p.d(obj);
        return d9 == null ? function1 != null ? new O7.A(obj, function1) : obj : new O7.C0561z(d9, false, 2, null);
    }

    public static /* synthetic */ java.lang.Object d(java.lang.Object obj, kotlin.jvm.functions.Function1 function1, int i9, java.lang.Object obj2) {
        if ((i9 & 1) != 0) {
            function1 = null;
        }
        return c(obj, function1);
    }
}
