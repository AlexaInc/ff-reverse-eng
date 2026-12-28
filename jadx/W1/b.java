package W1;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f3244e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f3245a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3246b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3247c;

    /* renamed from: d, reason: collision with root package name */
    private final String f3248d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "component");
        String string = jSONObject.getString("name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f3245a = string;
        String optString = jSONObject.optString("value");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        this.f3246b = optString;
        String optString2 = jSONObject.optString("path_type", "absolute");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        this.f3248d = optString2;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("path");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i5);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                arrayList.add(new c(jSONObject2));
            }
        }
        this.f3247c = arrayList;
    }

    public final String a() {
        return this.f3245a;
    }

    public final List b() {
        return this.f3247c;
    }

    public final String c() {
        return this.f3248d;
    }

    public final String d() {
        return this.f3246b;
    }
}
