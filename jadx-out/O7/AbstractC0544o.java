package O7;

/* renamed from: O7.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0544o {
    public static final void a(O7.InterfaceC0538l interfaceC0538l, O7.Y y9) {
        c(interfaceC0538l, new O7.Z(y9));
    }

    public static final O7.C0540m b(v7.InterfaceC3351c interfaceC3351c) {
        if (!(interfaceC3351c instanceof T7.C0645k)) {
            return new O7.C0540m(interfaceC3351c, 1);
        }
        O7.C0540m j9 = ((T7.C0645k) interfaceC3351c).j();
        if (j9 != null) {
            if (!j9.O()) {
                j9 = null;
            }
            if (j9 != null) {
                return j9;
            }
        }
        return new O7.C0540m(interfaceC3351c, 2);
    }

    public static final void c(O7.InterfaceC0538l interfaceC0538l, O7.InterfaceC0536k interfaceC0536k) {
        if (!(interfaceC0538l instanceof O7.C0540m)) {
            throw new java.lang.UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((O7.C0540m) interfaceC0538l).G(interfaceC0536k);
    }
}
