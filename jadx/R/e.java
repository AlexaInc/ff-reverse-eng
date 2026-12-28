package R;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {

    static class a {
        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    public static i a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? i.i(a.a(configuration)) : i.a(configuration.locale);
    }
}
