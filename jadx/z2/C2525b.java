package z2;

import com.facebook.share.model.CameraEffectArguments;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import s7.u;

/* renamed from: z2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2525b {

    /* renamed from: a, reason: collision with root package name */
    public static final C2525b f24089a = new C2525b();

    /* renamed from: b, reason: collision with root package name */
    private static final HashMap f24090b = F.k(new Pair[]{u.a(String.class, new a()), u.a(String[].class, new C0265b()), u.a(JSONArray.class, new c())});

    /* renamed from: z2.b$a */
    public static final class a implements d {
        a() {
        }

        @Override // z2.C2525b.d
        public void a(JSONObject jSONObject, String str, Object obj) {
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            Intrinsics.checkNotNullParameter(str, "key");
            jSONObject.put(str, obj);
        }
    }

    /* renamed from: z2.b$b, reason: collision with other inner class name */
    public static final class C0265b implements d {
        C0265b() {
        }

        @Override // z2.C2525b.d
        public void a(JSONObject jSONObject, String str, Object obj) {
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            Intrinsics.checkNotNullParameter(str, "key");
            JSONArray jSONArray = new JSONArray();
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
            for (String str2 : (String[]) obj) {
                jSONArray.put(str2);
            }
            jSONObject.put(str, jSONArray);
        }
    }

    /* renamed from: z2.b$c */
    public static final class c implements d {
        c() {
        }

        @Override // z2.C2525b.d
        public void a(JSONObject jSONObject, String str, Object obj) {
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            Intrinsics.checkNotNullParameter(str, "key");
            throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    /* renamed from: z2.b$d */
    private interface d {
        void a(JSONObject jSONObject, String str, Object obj);
    }

    private C2525b() {
    }

    public static final JSONObject a(CameraEffectArguments cameraEffectArguments) {
        if (cameraEffectArguments == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : cameraEffectArguments.m()) {
            Object l5 = cameraEffectArguments.l(str);
            if (l5 != null) {
                d dVar = (d) f24090b.get(l5.getClass());
                if (dVar == null) {
                    throw new IllegalArgumentException("Unsupported type: " + l5.getClass());
                }
                dVar.a(jSONObject, str, l5);
            }
        }
        return jSONObject;
    }
}
