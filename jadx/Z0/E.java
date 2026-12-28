package Z0;

import P0.AbstractC0299u;
import android.content.Context;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3608a;

    static {
        String i5 = AbstractC0299u.i("WakeLocks");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"WakeLocks\")");
        f3608a = i5;
    }

    public static final void a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        F f5 = F.f3609a;
        synchronized (f5) {
            linkedHashMap.putAll(f5.a());
            Unit unit = Unit.a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                AbstractC0299u.e().k(f3608a, "WakeLock held for " + str);
            }
        }
    }

    public static final PowerManager.WakeLock b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, str2);
        F f5 = F.f3609a;
        synchronized (f5) {
        }
        Intrinsics.checkNotNullExpressionValue(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}
