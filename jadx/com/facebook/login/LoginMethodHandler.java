package com.facebook.login;

import R1.EnumC0328c;
import S1.F;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.login.LoginClient;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import n2.W;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class LoginMethodHandler implements Parcelable {

    /* renamed from: c, reason: collision with root package name */
    public static final a f11292c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private Map f11293a;

    /* renamed from: b, reason: collision with root package name */
    public LoginClient f11294b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccessToken a(Bundle bundle, EnumC0328c enumC0328c, String str) {
            String string;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(str, "applicationId");
            Date x5 = W.x(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date x6 = W.x(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
                return null;
            }
            return new AccessToken(string2, str, string, stringArrayList, null, null, enumC0328c, x5, new Date(), x6, bundle.getString("graph_domain"));
        }

        public final AccessToken b(Collection collection, Bundle bundle, EnumC0328c enumC0328c, String str) {
            Collection collection2;
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(str, "applicationId");
            Date x5 = W.x(bundle, "expires_in", new Date());
            String string = bundle.getString("access_token");
            if (string == null) {
                return null;
            }
            Date x6 = W.x(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 == null || string2.length() <= 0) {
                collection2 = collection;
            } else {
                String[] strArr = (String[]) StringsKt.split$default(string2, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                collection2 = CollectionsKt.g(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayList = null;
            } else {
                String[] strArr2 = (String[]) StringsKt.split$default(string3, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                arrayList = CollectionsKt.g(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayList2 = null;
            } else {
                String[] strArr3 = (String[]) StringsKt.split$default(string4, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                arrayList2 = CollectionsKt.g(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (W.d0(string)) {
                return null;
            }
            return new AccessToken(string, str, e(bundle.getString("signed_request")), collection2, arrayList, arrayList2, enumC0328c, x5, new Date(), x6, bundle.getString("graph_domain"));
        }

        public final AuthenticationToken c(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e5) {
                throw new R1.j(e5.getMessage());
            }
        }

        public final AuthenticationToken d(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("id_token");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e5) {
                throw new R1.j(e5.getMessage(), e5);
            }
        }

        public final String e(String str) {
            if (str == null || str.length() == 0) {
                throw new R1.j("Authorization response does not contain the signed_request");
            }
            try {
                String[] strArr = (String[]) StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr.length == 2) {
                    byte[] decode = Base64.decode(strArr[1], 0);
                    Intrinsics.c(decode);
                    String string = new JSONObject(new String(decode, Charsets.UTF_8)).getString("user_id");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
            throw new R1.j("Failed to retrieve user_id from signed_request");
        }

        private a() {
        }
    }

    public LoginMethodHandler(LoginClient loginClient) {
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        B(loginClient);
    }

    public final void B(LoginClient loginClient) {
        Intrinsics.checkNotNullParameter(loginClient, "<set-?>");
        this.f11294b = loginClient;
    }

    public boolean C() {
        return false;
    }

    public abstract int D(LoginClient.Request request);

    protected void i(String str, Object obj) {
        if (this.f11293a == null) {
            this.f11293a = new HashMap();
        }
        Map map = this.f11293a;
        if (map != null) {
        }
    }

    public void l() {
    }

    protected String m(String str) {
        Intrinsics.checkNotNullParameter(str, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", str);
            jSONObject.put("3_method", p());
            z(jSONObject);
        } catch (JSONException e5) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e5.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return jSONObject2;
    }

    public final LoginClient n() {
        LoginClient loginClient = this.f11294b;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.q("loginClient");
        return null;
    }

    public final Map o() {
        return this.f11293a;
    }

    public abstract String p();

    protected String q() {
        return "fb" + com.facebook.e.m() + "://authorize/";
    }

    protected void r(String str) {
        String m5;
        LoginClient.Request D5 = n().D();
        if (D5 == null || (m5 = D5.O()) == null) {
            m5 = com.facebook.e.m();
        }
        F f5 = new F(n().v(), m5);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", m5);
        f5.h("fb_dialogs_web_login_dialog_complete", null, bundle);
    }

    public boolean v() {
        return false;
    }

    public boolean w(int i5, int i6, Intent intent) {
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        W.K0(parcel, this.f11293a);
    }

    protected Bundle y(LoginClient.Request request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(bundle, "values");
        String string = bundle.getString("code");
        if (W.d0(string)) {
            throw new R1.j("No code param found from the request");
        }
        if (string != null) {
            String q5 = q();
            String o5 = request.o();
            if (o5 == null) {
                o5 = "";
            }
            GraphRequest a5 = C.a(string, q5, o5);
            if (a5 != null) {
                com.facebook.h k5 = a5.k();
                FacebookRequestError b5 = k5.b();
                if (b5 != null) {
                    throw new R1.w(b5, b5.m());
                }
                try {
                    JSONObject c5 = k5.c();
                    String string2 = c5 != null ? c5.getString("access_token") : null;
                    if (c5 == null || W.d0(string2)) {
                        throw new R1.j("No access token found from result");
                    }
                    bundle.putString("access_token", string2);
                    if (c5.has("id_token")) {
                        bundle.putString("id_token", c5.getString("id_token"));
                    }
                    return bundle;
                } catch (JSONException e5) {
                    throw new R1.j("Fail to process code exchange response: " + e5.getMessage());
                }
            }
        }
        throw new R1.j("Failed to create code exchange request");
    }

    public void z(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "param");
    }

    protected LoginMethodHandler(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "source");
        Map w02 = W.w0(parcel);
        this.f11293a = w02 != null ? kotlin.collections.F.v(w02) : null;
    }
}
