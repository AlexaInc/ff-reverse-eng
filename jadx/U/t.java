package U;

import android.text.TextUtils;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class t {
    public static int a(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
