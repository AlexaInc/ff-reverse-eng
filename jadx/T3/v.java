package T3;

import com.google.android.gms.common.data.DataHolder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class v extends y3.d {
    public v(DataHolder dataHolder, int i5) {
        super(dataHolder, i5);
    }

    protected final String w(String str, String str2) {
        if (!p(str) || q(str)) {
            return null;
        }
        return o(str);
    }

    protected final int y(String str, int i5) {
        return (!p(str) || q(str)) ? i5 : m(str);
    }
}
