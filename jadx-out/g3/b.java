package g3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {
    public static java.lang.Object a(int i9, java.lang.Object obj, g3.InterfaceC1990a interfaceC1990a, g3.c cVar) {
        java.lang.Object apply;
        if (i9 < 1) {
            return interfaceC1990a.apply(obj);
        }
        do {
            apply = interfaceC1990a.apply(obj);
            obj = cVar.a(obj, apply);
            if (obj == null) {
                break;
            }
            i9--;
        } while (i9 >= 1);
        return apply;
    }
}
