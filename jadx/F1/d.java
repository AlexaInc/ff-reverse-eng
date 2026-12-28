package F1;

import android.app.Activity;
import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static e f525a;

    public static G1.a a(Activity activity) {
        e eVar = f525a;
        if (eVar == null) {
            return null;
        }
        return new O1.a(activity, new H1.a(activity, f525a.f526a), new P1.e(activity, eVar.f526a));
    }

    public static boolean b(e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.f526a)) {
            return false;
        }
        f525a = eVar;
        return true;
    }
}
