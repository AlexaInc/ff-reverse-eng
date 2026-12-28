package n2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import n2.C2231s;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class W {

    /* renamed from: b, reason: collision with root package name */
    private static int f22450b;

    /* renamed from: j, reason: collision with root package name */
    private static Locale f22458j;

    /* renamed from: a, reason: collision with root package name */
    public static final W f22449a = new W();

    /* renamed from: c, reason: collision with root package name */
    private static long f22451c = -1;

    /* renamed from: d, reason: collision with root package name */
    private static long f22452d = -1;

    /* renamed from: e, reason: collision with root package name */
    private static long f22453e = -1;

    /* renamed from: f, reason: collision with root package name */
    private static String f22454f = "";

    /* renamed from: g, reason: collision with root package name */
    private static String f22455g = "";

    /* renamed from: h, reason: collision with root package name */
    private static String f22456h = "NoCarrier";

    /* renamed from: i, reason: collision with root package name */
    private static String f22457i = "";

    public interface a {
        void a(JSONObject jSONObject);

        void b(R1.j jVar);
    }

    private W() {
    }

    public static final Locale A() {
        Locale N5 = N();
        if (N5 != null) {
            return N5;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return locale;
    }

    private final void A0(Context context) {
        if (Intrinsics.a(f22456h, "NoCarrier")) {
            try {
                Object systemService = context.getSystemService("phone");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                Intrinsics.checkNotNullExpressionValue(networkOperatorName, "getNetworkOperatorName(...)");
                f22456h = networkOperatorName;
            } catch (Exception unused) {
            }
        }
    }

    private final String B() {
        AccessToken e5 = AccessToken.f10947l.e();
        return (e5 == null || e5.r() == null) ? "facebook" : e5.r();
    }

    private final void B0(Context context) {
        if (f22451c == -1 || System.currentTimeMillis() - f22451c >= 1800000) {
            f22451c = System.currentTimeMillis();
            C0();
            A0(context);
            D0();
            x0();
        }
    }

    public static final JSONObject C() {
        String string = com.facebook.e.l().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
        if (string != null) {
            try {
                return new JSONObject(string);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private final void C0() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            f22454f = displayName;
            String id = timeZone.getID();
            Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
            f22455g = id;
        } catch (AssertionError | Exception unused) {
        }
    }

    private final void D0() {
        try {
            if (r()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f22452d = statFs.getBlockCount() * statFs.getBlockSize();
            }
            f22452d = l(f22452d);
        } catch (Exception unused) {
        }
    }

    public static final String E(String str) {
        String u5 = com.facebook.e.u();
        if (str != null) {
            if (Intrinsics.a(str, "gaming")) {
                return StringsKt.F(u5, "facebook.com", "fb.gg", false, 4, (Object) null);
            }
            if (Intrinsics.a(str, "instagram")) {
                return StringsKt.F(u5, "facebook.com", "instagram.com", false, 4, (Object) null);
            }
        }
        return u5;
    }

    public static final void E0(Runnable runnable) {
        try {
            com.facebook.e.t().execute(runnable);
        } catch (Exception unused) {
        }
    }

    private final GraphRequest F(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", M(B()));
        bundle.putString("access_token", str);
        GraphRequest y5 = GraphRequest.f11045n.y(null, null);
        y5.H(bundle);
        y5.G(R1.A.f2201a);
        return y5;
    }

    public static final void F0(JSONObject jSONObject, C2215b c2215b, String str, boolean z5, Context context) {
        Intrinsics.checkNotNullParameter(jSONObject, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C2231s.b bVar = C2231s.b.f22593e1;
        if (!C2231s.g(bVar)) {
            jSONObject.put("anon_id", str);
        }
        jSONObject.put("application_tracking_enabled", !z5);
        jSONObject.put("advertiser_id_collection_enabled", com.facebook.e.k());
        if (c2215b != null) {
            if (C2231s.g(bVar)) {
                f22449a.c(jSONObject, c2215b, str, context);
            }
            if (c2215b.j() != null) {
                if (C2231s.g(bVar)) {
                    f22449a.d(jSONObject, c2215b, context);
                } else {
                    jSONObject.put("attribution", c2215b.j());
                }
            }
            if (c2215b.h() != null) {
                jSONObject.put("advertiser_id", c2215b.h());
                jSONObject.put("advertiser_tracking_enabled", !c2215b.k());
            }
            if (!c2215b.k()) {
                String e5 = S1.K.e();
                if (e5.length() != 0) {
                    jSONObject.put("ud", e5);
                }
            }
            if (c2215b.i() != null) {
                jSONObject.put("installer_package", c2215b.i());
            }
        }
    }

    public static final void G(final String str, final a aVar) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(aVar, "callback");
        JSONObject a5 = C2212M.a(str);
        if (a5 != null) {
            aVar.a(a5);
            return;
        }
        GraphRequest.b bVar = new GraphRequest.b() { // from class: n2.U
            @Override // com.facebook.GraphRequest.b
            public final void a(com.facebook.h hVar) {
                W.H(W.a.this, str, hVar);
            }
        };
        GraphRequest F5 = f22449a.F(str);
        F5.D(bVar);
        F5.l();
    }

    public static final void G0(JSONObject jSONObject, Context context) {
        Locale locale;
        int i5;
        Display display;
        PackageInfo packageInfo;
        Intrinsics.checkNotNullParameter(jSONObject, "params");
        Intrinsics.checkNotNullParameter(context, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        f22449a.B0(context);
        String packageName = context.getPackageName();
        int i6 = 0;
        int i7 = -1;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageInfo == null) {
            return;
        }
        i7 = packageInfo.versionCode;
        f22457i = packageInfo.versionName;
        jSONArray.put(packageName);
        jSONArray.put(i7);
        jSONArray.put(f22457i);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = context.getResources().getConfiguration().locale;
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        f22458j = locale;
        String language = locale != null ? locale.getLanguage() : null;
        if (language == null) {
            language = "";
        }
        Locale locale2 = f22458j;
        String country = locale2 != null ? locale2.getCountry() : null;
        jSONArray.put(language + "_" + (country != null ? country : ""));
        jSONArray.put(f22454f);
        jSONArray.put(f22456h);
        double d5 = 0.0d;
        try {
            Object systemService = context.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            display = displayManager != null ? displayManager.getDisplay(0) : null;
        } catch (Exception unused3) {
        }
        if (display != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            int i8 = displayMetrics.widthPixels;
            try {
                int i9 = displayMetrics.heightPixels;
                try {
                    d5 = displayMetrics.density;
                } catch (Exception unused4) {
                }
                i5 = i9;
                i6 = i8;
            } catch (Exception unused5) {
                i6 = i8;
            }
            jSONArray.put(i6);
            jSONArray.put(i5);
            jSONArray.put(new DecimalFormat("#.##").format(d5));
            jSONArray.put(f22449a.y0());
            jSONArray.put(f22452d);
            jSONArray.put(f22453e);
            jSONArray.put(f22455g);
            jSONObject.put("extinfo", jSONArray.toString());
        }
        i5 = 0;
        jSONArray.put(i6);
        jSONArray.put(i5);
        jSONArray.put(new DecimalFormat("#.##").format(d5));
        jSONArray.put(f22449a.y0());
        jSONArray.put(f22452d);
        jSONArray.put(f22453e);
        jSONArray.put(f22455g);
        jSONObject.put("extinfo", jSONArray.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(a aVar, String str, com.facebook.h hVar) {
        Intrinsics.checkNotNullParameter(aVar, "$callback");
        Intrinsics.checkNotNullParameter(str, "$accessToken");
        Intrinsics.checkNotNullParameter(hVar, "response");
        if (hVar.b() != null) {
            aVar.b(hVar.b().o());
            return;
        }
        JSONObject d5 = hVar.d();
        if (d5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C2212M.b(str, d5);
        aVar.a(hVar.d());
    }

    public static final String H0(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        return f22449a.T("SHA-1", bArr);
    }

    public static final String I0(String str) {
        if (str == null) {
            return null;
        }
        return f22449a.S("SHA-256", str);
    }

    public static final String J(Context context) {
        X.m(context, "context");
        return com.facebook.e.m();
    }

    public static final void J0(Parcel parcel, Map map) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final Method K(Class cls, String str, Class... clsArr) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(str, "methodName");
        Intrinsics.checkNotNullParameter(clsArr, "parameterTypes");
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final void K0(Parcel parcel, Map map) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final Method L(String str, String str2, Class... clsArr) {
        Intrinsics.checkNotNullParameter(str, "className");
        Intrinsics.checkNotNullParameter(str2, "methodName");
        Intrinsics.checkNotNullParameter(clsArr, "parameterTypes");
        try {
            Class<?> cls = Class.forName(str);
            Intrinsics.c(cls);
            return K(cls, str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private final String M(String str) {
        return Intrinsics.a(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name";
    }

    public static final Locale N() {
        try {
            return com.facebook.e.l().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Object O(JSONObject jSONObject, String str, String str2) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        Object opt = jSONObject.opt(str);
        if (opt != null && (opt instanceof String)) {
            opt = new JSONTokener((String) opt).nextValue();
        }
        if (opt == null || (opt instanceof JSONObject) || (opt instanceof JSONArray)) {
            return opt;
        }
        if (str2 == null) {
            throw new R1.j("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, opt);
        return jSONObject2;
    }

    public static final String P(Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    private final String R(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        Intrinsics.c(digest);
        for (byte b5 : digest) {
            sb.append(Integer.toHexString((b5 >> 4) & 15));
            sb.append(Integer.toHexString(b5 & 15));
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final String S(String str, String str2) {
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return T(str, bytes);
    }

    private final String T(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            Intrinsics.c(messageDigest);
            return R(messageDigest, bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final Object U(Object obj, Method method, Object... objArr) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(objArr, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean V() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            G7.G g5 = G7.G.a;
            String format = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{com.facebook.e.m()}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            intent.setData(Uri.parse(format));
            Context l5 = com.facebook.e.l();
            PackageManager packageManager = l5.getPackageManager();
            String packageName = l5.getPackageName();
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
            Iterator<ResolveInfo> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                if (Intrinsics.a(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final boolean W(Context context) {
        Object systemService;
        boolean isAutofillSupported;
        boolean isEnabled;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        systemService = context.getSystemService((Class<Object>) P.a());
        AutofillManager a5 = Q.a(systemService);
        if (a5 != null) {
            isAutofillSupported = a5.isAutofillSupported();
            if (isAutofillSupported) {
                isEnabled = a5.isEnabled();
                if (isEnabled) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String str = Build.DEVICE;
        if (str == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(str, "DEVICE");
        return new Regex(".+_cheets|cheets_.+").h(str);
    }

    public static final boolean Y(Uri uri) {
        return uri != null && StringsKt.y("content", uri.getScheme(), true);
    }

    public static final boolean Z(AccessToken accessToken) {
        return accessToken != null && Intrinsics.a(accessToken, AccessToken.f10947l.e());
    }

    public static final boolean a0() {
        JSONObject C5 = C();
        if (C5 == null) {
            return false;
        }
        try {
            JSONArray jSONArray = C5.getJSONArray("data_processing_options");
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                String string = jSONArray.getString(i5);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String lowerCase = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                if (Intrinsics.a(lowerCase, "ldu")) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final boolean b0(Uri uri) {
        return uri != null && StringsKt.y("file", uri.getScheme(), true);
    }

    private final void c(JSONObject jSONObject, C2215b c2215b, String str, Context context) {
        if (Build.VERSION.SDK_INT < 31 || !c0(context)) {
            jSONObject.put("anon_id", str);
        } else {
            if (c2215b.k()) {
                return;
            }
            jSONObject.put("anon_id", str);
        }
    }

    private final boolean c0(Context context) {
        Method L5 = L("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (L5 == null) {
            return false;
        }
        Object U5 = U(null, L5, context);
        return (U5 instanceof Integer) && Intrinsics.a(U5, 0);
    }

    private final void d(JSONObject jSONObject, C2215b c2215b, Context context) {
        if (Build.VERSION.SDK_INT < 31 || !c0(context)) {
            jSONObject.put("attribution", c2215b.j());
        } else {
            if (c2215b.k()) {
                return;
            }
            jSONObject.put("attribution", c2215b.j());
        }
    }

    public static final boolean d0(String str) {
        return str == null || str.length() == 0;
    }

    public static final boolean e(Object obj, Object obj2) {
        return obj == null ? obj2 == null : Intrinsics.a(obj, obj2);
    }

    public static final boolean e0(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static final JSONObject f(String str) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        JSONObject a5 = C2212M.a(str);
        if (a5 != null) {
            return a5;
        }
        com.facebook.h k5 = f22449a.F(str).k();
        if (k5.b() != null) {
            return null;
        }
        return k5.d();
    }

    public static final boolean f0(Uri uri) {
        if (uri != null) {
            return StringsKt.y("http", uri.getScheme(), true) || StringsKt.y("https", uri.getScheme(), true) || StringsKt.y("fbstaging", uri.getScheme(), true);
        }
        return false;
    }

    public static final Uri g(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public static final Set g0(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            String string = jSONArray.getString(i5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            hashSet.add(string);
        }
        return hashSet;
    }

    private final void h(Context context, String str) {
        try {
            CookieSyncManager.createInstance(context).sync();
            CookieManager cookieManager = CookieManager.getInstance();
            String cookie = cookieManager.getCookie(str);
            if (cookie == null) {
                return;
            }
            for (String str2 : (String[]) StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr.length > 0) {
                    String str3 = strArr[0];
                    int length = str3.length() - 1;
                    int i5 = 0;
                    boolean z5 = false;
                    while (i5 <= length) {
                        boolean z6 = Intrinsics.f(str3.charAt(!z5 ? i5 : length), 32) <= 0;
                        if (z5) {
                            if (!z6) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z6) {
                            i5++;
                        } else {
                            z5 = true;
                        }
                    }
                    cookieManager.setCookie(str, str3.subSequence(i5, length + 1).toString() + "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                }
            }
            cookieManager.removeExpiredCookie();
        } catch (Throwable unused) {
        }
    }

    public static final List h0(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            arrayList.add(jSONArray.getString(i5));
        }
        return arrayList;
    }

    public static final void i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            W w5 = f22449a;
            w5.h(context, "facebook.com");
            w5.h(context, ".facebook.com");
            w5.h(context, "https://facebook.com");
            w5.h(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final Map i0(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Intrinsics.c(next);
                String string = jSONObject.getString(next);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                hashMap.put(next, string);
            }
            return hashMap;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final void j0(String str, Exception exc) {
        if (!com.facebook.e.D() || str == null || exc == null) {
            return;
        }
        Log.d(str, exc.getClass().getSimpleName() + ": " + exc.getMessage());
    }

    public static final String k(String str, String str2) {
        return d0(str) ? str2 : str;
    }

    public static final void k0(String str, String str2) {
        if (!com.facebook.e.D() || str == null || str2 == null) {
            return;
        }
        Log.d(str, str2);
    }

    private final long l(double d5) {
        return Math.round(d5 / 1.073741824E9d);
    }

    public static final void l0(String str, String str2, Throwable th) {
        if (!com.facebook.e.D() || d0(str)) {
            return;
        }
        Log.d(str, str2, th);
    }

    public static final List m(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                String string = jSONArray.getString(i5);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final String m0(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String str = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            str = jSONObject.toString();
        } catch (JSONException unused) {
        }
        Intrinsics.c(str);
        return str;
    }

    public static final Map n(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        HashMap hashMap = new HashMap();
        JSONArray names = jSONObject.names();
        if (names != null) {
            int length = names.length();
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    String string = names.getString(i5);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Object obj = jSONObject.get(string);
                    if (obj instanceof JSONObject) {
                        obj = n((JSONObject) obj);
                    }
                    Intrinsics.c(obj);
                    hashMap.put(string, obj);
                } catch (JSONException unused) {
                }
            }
        }
        return hashMap;
    }

    public static final String n0(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return f22449a.S("MD5", str);
    }

    public static final Map o(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString = jSONObject.optString(next);
            if (optString != null) {
                Intrinsics.c(next);
                hashMap.put(next, optString);
            }
        }
        return hashMap;
    }

    public static final boolean o0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return W(context);
    }

    public static final int p(InputStream inputStream, OutputStream outputStream) {
        BufferedInputStream bufferedInputStream;
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[8192];
            int i5 = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                outputStream.write(bArr, 0, read);
                i5 += read;
            }
            bufferedInputStream.close();
            if (inputStream != null) {
                inputStream.close();
            }
            return i5;
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static final Bundle p0(String str) {
        Bundle bundle = new Bundle();
        if (!d0(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            for (String str2 : (String[]) StringsKt.split$default(str, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                try {
                    if (strArr.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                    } else if (strArr.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException e5) {
                    j0("FacebookSDK", e5);
                }
            }
        }
        return bundle;
    }

    public static final void q(URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    public static final void q0(Bundle bundle, String str, List list) {
        Intrinsics.checkNotNullParameter(bundle, "b");
        if (list != null) {
            bundle.putString(str, TextUtils.join(",", list));
        }
    }

    private final boolean r() {
        return Intrinsics.a("mounted", Environment.getExternalStorageState());
    }

    public static final boolean r0(Bundle bundle, String str, Object obj) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (obj == null) {
            bundle.remove(str);
            return true;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return true;
        }
        if (obj instanceof boolean[]) {
            bundle.putBooleanArray(str, (boolean[]) obj);
            return true;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Number) obj).doubleValue());
            return true;
        }
        if (obj instanceof double[]) {
            bundle.putDoubleArray(str, (double[]) obj);
            return true;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Number) obj).intValue());
            return true;
        }
        if (obj instanceof int[]) {
            bundle.putIntArray(str, (int[]) obj);
            return true;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Number) obj).longValue());
            return true;
        }
        if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
            return true;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return true;
        }
        if (obj instanceof JSONArray) {
            bundle.putString(str, ((JSONArray) obj).toString());
            return true;
        }
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        bundle.putString(str, ((JSONObject) obj).toString());
        return true;
    }

    public static final String s(int i5) {
        String bigInteger = new BigInteger(i5 * 5, new Random()).toString(32);
        Intrinsics.checkNotNullExpressionValue(bigInteger, "toString(...)");
        return bigInteger;
    }

    public static final void s0(Bundle bundle, String str, String str2) {
        Intrinsics.checkNotNullParameter(bundle, "b");
        if (d0(str2)) {
            return;
        }
        bundle.putString(str, str2);
    }

    public static final String t(Context context) {
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        String simpleName = context.getClass().getSimpleName();
        Intrinsics.c(simpleName);
        return simpleName;
    }

    public static final void t0(Bundle bundle, String str, Uri uri) {
        Intrinsics.checkNotNullParameter(bundle, "b");
        if (uri != null) {
            s0(bundle, str, uri.toString());
        }
    }

    public static final String u(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String n5 = com.facebook.e.n();
            if (n5 != null) {
                return n5;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i5 = applicationInfo.labelRes;
            if (i5 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final Map u0(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i5 = 0; i5 < readInt; i5++) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (readString != null && readString2 != null) {
                hashMap.put(readString, readString2);
            }
        }
        return hashMap;
    }

    public static final String v() {
        Context l5 = com.facebook.e.l();
        if (l5 == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = l5.getPackageManager().getPackageInfo(l5.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static final String v0(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[2048];
                    while (true) {
                        int read = inputStreamReader.read(cArr);
                        if (read == -1) {
                            String sb2 = sb.toString();
                            Intrinsics.c(sb2);
                            j(bufferedInputStream);
                            j(inputStreamReader);
                            return sb2;
                        }
                        sb.append(cArr, 0, read);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j(bufferedInputStream);
                    j(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            inputStreamReader = null;
        }
    }

    public static final Map w0(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i5 = 0; i5 < readInt; i5++) {
            hashMap.put(parcel.readString(), parcel.readString());
        }
        return hashMap;
    }

    public static final Date x(Bundle bundle, String str, Date date) {
        long parseLong;
        Intrinsics.checkNotNullParameter(date, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            parseLong = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                parseLong = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return parseLong == 0 ? new Date(Long.MAX_VALUE) : new Date(date.getTime() + (parseLong * 1000));
    }

    private final void x0() {
        try {
            if (r()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f22453e = statFs.getAvailableBlocks() * statFs.getBlockSize();
            }
            f22453e = l(f22453e);
        } catch (Exception unused) {
        }
    }

    private final int y0() {
        int i5 = f22450b;
        if (i5 > 0) {
            return i5;
        }
        try {
            File[] listFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: n2.V
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    boolean z02;
                    z02 = W.z0(file, str);
                    return z02;
                }
            });
            if (listFiles != null) {
                f22450b = listFiles.length;
            }
        } catch (Exception unused) {
        }
        if (f22450b <= 0) {
            f22450b = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return f22450b;
    }

    public static final long z(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "contentUri");
        Cursor cursor = null;
        try {
            cursor = com.facebook.e.l().getContentResolver().query(uri, null, null, null, null);
            if (cursor == null) {
                return 0L;
            }
            int columnIndex = cursor.getColumnIndex("_size");
            cursor.moveToFirst();
            long j5 = cursor.getLong(columnIndex);
            cursor.close();
            return j5;
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(File file, String str) {
        return Pattern.matches("cpu[0-9]+", str);
    }

    public final String D() {
        return f22455g;
    }

    public final Locale I() {
        return f22458j;
    }

    public final String Q() {
        return f22457i;
    }

    public final long w() {
        return f22453e;
    }

    public final String y() {
        return f22456h;
    }
}
