package h4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class F0 {
    public static Object a(Object obj) {
        Object[] objArr = new Object[0];
        if (obj != null) {
            return obj;
        }
        throw new G0(E0.a("expected a non-null reference", objArr));
    }
}
