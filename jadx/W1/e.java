package W1;

import android.app.Activity;
import android.util.Log;
import com.unity3d.player.UnityPlayer;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f3267a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static final String f3268b = e.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static Class f3269c;

    private e() {
    }

    public static final void a() {
        d("UnityFacebookSDKPlugin", "CaptureViewHierarchy", "");
    }

    private final Class b() {
        Activity activity = UnityPlayer.currentActivity;
        Intrinsics.checkNotNullExpressionValue(UnityPlayer.class, "forName(...)");
        return UnityPlayer.class;
    }

    public static final void c(String str) {
        d("UnityFacebookSDKPlugin", "OnReceiveMapping", str);
    }

    public static final void d(String str, String str2, String str3) {
        try {
            if (f3269c == null) {
                f3269c = f3267a.b();
            }
            Class cls = f3269c;
            Class cls2 = null;
            if (cls == null) {
                Intrinsics.q("unityPlayer");
                cls = null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class cls3 = f3269c;
            if (cls3 == null) {
                Intrinsics.q("unityPlayer");
            } else {
                cls2 = cls3;
            }
            method.invoke(cls2, str, str2, str3);
        } catch (Exception e5) {
            Log.e(f3268b, "Failed to send message to Unity", e5);
        }
    }
}
