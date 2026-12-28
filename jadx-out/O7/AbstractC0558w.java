package O7;

/* renamed from: O7.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0558w {
    public static final O7.InterfaceC0555u a(O7.InterfaceC0550r0 interfaceC0550r0) {
        return new O7.C0557v(interfaceC0550r0);
    }

    public static /* synthetic */ O7.InterfaceC0555u b(O7.InterfaceC0550r0 interfaceC0550r0, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            interfaceC0550r0 = null;
        }
        return a(interfaceC0550r0);
    }

    public static final boolean c(O7.InterfaceC0555u interfaceC0555u, java.lang.Object obj) {
        java.lang.Throwable d9 = s7.C3243p.d(obj);
        return d9 == null ? interfaceC0555u.A(obj) : interfaceC0555u.z(d9);
    }
}
