package r4;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b0 {
    public static String a(String str, String[] strArr, String[] strArr2) {
        AbstractC2546k.l(strArr);
        AbstractC2546k.l(strArr2);
        int min = Math.min(strArr.length, strArr2.length);
        for (int i5 = 0; i5 < min; i5++) {
            String str2 = strArr[i5];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i5];
            }
        }
        return null;
    }

    public static String b(Context context, String str, String str2) {
        AbstractC2546k.l(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str2)) {
            str2 = AbstractC2346v.a(context);
        }
        return AbstractC2346v.b("google_app_id", resources, str2);
    }
}
