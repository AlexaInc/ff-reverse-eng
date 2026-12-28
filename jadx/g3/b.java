package g3;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    public static Object a(int i5, Object obj, InterfaceC1506a interfaceC1506a, c cVar) {
        Object apply;
        if (i5 < 1) {
            return interfaceC1506a.apply(obj);
        }
        do {
            apply = interfaceC1506a.apply(obj);
            obj = cVar.a(obj, apply);
            if (obj == null) {
                break;
            }
            i5--;
        } while (i5 >= 1);
        return apply;
    }
}
