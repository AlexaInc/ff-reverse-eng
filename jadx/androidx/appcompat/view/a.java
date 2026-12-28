package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import n.AbstractC2187b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f4373a;

    private a(Context context) {
        this.f4373a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f4373a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f4373a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f4373a.getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i5 > 600) {
            return 5;
        }
        if (i5 > 960 && i6 > 720) {
            return 5;
        }
        if (i5 > 720 && i6 > 960) {
            return 5;
        }
        if (i5 >= 500) {
            return 4;
        }
        if (i5 > 640 && i6 > 480) {
            return 4;
        }
        if (i5 <= 480 || i6 <= 640) {
            return i5 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public boolean e() {
        return this.f4373a.getResources().getBoolean(AbstractC2187b.f21944a);
    }

    public boolean f() {
        return true;
    }
}
