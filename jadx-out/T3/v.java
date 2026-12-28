package T3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class v extends y3.d {
    public v(com.google.android.gms.common.data.DataHolder dataHolder, int i9) {
        super(dataHolder, i9);
    }

    protected final java.lang.String w(java.lang.String str, java.lang.String str2) {
        if (!p(str) || q(str)) {
            return null;
        }
        return o(str);
    }

    protected final int y(java.lang.String str, int i9) {
        return (!p(str) || q(str)) ? i9 : m(str);
    }
}
