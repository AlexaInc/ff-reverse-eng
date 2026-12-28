package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class D0 extends O7.E {
    public abstract O7.D0 Q();

    protected final java.lang.String S() {
        O7.D0 d02;
        O7.D0 c9 = O7.X.c();
        if (this == c9) {
            return "Dispatchers.Main";
        }
        try {
            d02 = c9.Q();
        } catch (java.lang.UnsupportedOperationException unused) {
            d02 = null;
        }
        if (this == d02) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
