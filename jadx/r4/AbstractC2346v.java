package r4;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.AbstractC0824n;

/* renamed from: r4.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2346v {
    public static String a(Context context) {
        try {
            return context.getResources().getResourcePackageName(AbstractC0824n.f12973a);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static final String b(String str, Resources resources, String str2) {
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}
