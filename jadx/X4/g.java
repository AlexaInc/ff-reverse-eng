package X4;

import java.io.Serializable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class g implements Serializable {
    private static final long serialVersionUID = 0;

    g() {
    }

    public static g a() {
        return a.e();
    }

    public static g d(Object obj) {
        return new i(h.h(obj));
    }

    public abstract Object b();

    public abstract boolean c();
}
