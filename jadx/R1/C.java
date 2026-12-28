package R1;

import android.content.SharedPreferences;
import com.facebook.Profile;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2216b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f2217a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C() {
        SharedPreferences sharedPreferences = com.facebook.e.l().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f2217a = sharedPreferences;
    }

    public final void a() {
        this.f2217a.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
    }

    public final Profile b() {
        String string = this.f2217a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (string != null) {
            try {
                return new Profile(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public final void c(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        JSONObject l5 = profile.l();
        if (l5 != null) {
            this.f2217a.edit().putString("com.facebook.ProfileManager.CachedProfile", l5.toString()).apply();
        }
    }
}
