package Z1;

import b2.f;
import com.facebook.e;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.C2234v;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3656a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f3657b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f3658c;

    private a() {
    }

    public static final void a() {
        f3657b = true;
        f3658c = C2234v.d("FBSDKFeatureIntegritySample", e.m(), false);
    }

    private final String b(String str) {
        String str2;
        float[] fArr = new float[30];
        for (int i5 = 0; i5 < 30; i5++) {
            fArr[i5] = 0.0f;
        }
        String[] q5 = f.q(f.a.f8948a, new float[][]{fArr}, new String[]{str});
        return (q5 == null || (str2 = q5[0]) == null) ? "none" : str2;
    }

    public static final void c(Map map) {
        Intrinsics.checkNotNullParameter(map, "parameters");
        if (!f3657b || map.isEmpty()) {
            return;
        }
        try {
            List<String> m02 = CollectionsKt.m0(map.keySet());
            JSONObject jSONObject = new JSONObject();
            for (String str : m02) {
                Object obj = map.get(str);
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String str2 = (String) obj;
                a aVar = f3656a;
                if (aVar.d(str) || aVar.d(str2)) {
                    map.remove(str);
                    if (!f3658c) {
                        str2 = "";
                    }
                    jSONObject.put(str, str2);
                }
            }
            if (jSONObject.length() != 0) {
                String jSONObject2 = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
                map.put("_onDeviceParams", jSONObject2);
            }
        } catch (Exception unused) {
        }
    }

    private final boolean d(String str) {
        return !Intrinsics.a("none", b(str));
    }
}
