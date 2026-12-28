package z3;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.AbstractC0814i;
import com.google.android.gms.common.AbstractC0824n;
import java.util.Locale;
import u3.AbstractC2417b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final y.i f24167a = new y.i();

    /* renamed from: b, reason: collision with root package name */
    private static Locale f24168b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            return I3.e.a(context).d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String b(Context context, int i5) {
        Resources resources = context.getResources();
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? resources.getString(R.string.ok) : resources.getString(AbstractC2417b.f23134a) : resources.getString(AbstractC2417b.f23143j) : resources.getString(AbstractC2417b.f23137d);
    }

    public static String c(Context context, int i5) {
        Resources resources = context.getResources();
        String a5 = a(context);
        if (i5 == 1) {
            return resources.getString(AbstractC2417b.f23138e, a5);
        }
        if (i5 == 2) {
            return com.google.android.gms.common.util.i.d(context) ? resources.getString(AbstractC2417b.f23147n) : resources.getString(AbstractC2417b.f23144k, a5);
        }
        if (i5 == 3) {
            return resources.getString(AbstractC2417b.f23135b, a5);
        }
        if (i5 == 5) {
            return g(context, "common_google_play_services_invalid_account_text", a5);
        }
        if (i5 == 7) {
            return g(context, "common_google_play_services_network_error_text", a5);
        }
        if (i5 == 9) {
            return resources.getString(AbstractC2417b.f23142i, a5);
        }
        if (i5 == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", a5);
        }
        switch (i5) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", a5);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", a5);
            case 18:
                return resources.getString(AbstractC2417b.f23146m, a5);
            default:
                return resources.getString(AbstractC0824n.f12973a, a5);
        }
    }

    public static String d(Context context, int i5) {
        return (i5 == 6 || i5 == 19) ? g(context, "common_google_play_services_resolution_required_text", a(context)) : c(context, i5);
    }

    public static String e(Context context, int i5) {
        String h5 = i5 == 6 ? h(context, "common_google_play_services_resolution_required_title") : f(context, i5);
        return h5 == null ? context.getResources().getString(AbstractC2417b.f23141h) : h5;
    }

    public static String f(Context context, int i5) {
        Resources resources = context.getResources();
        switch (i5) {
            case 1:
                return resources.getString(AbstractC2417b.f23139f);
            case 2:
                return resources.getString(AbstractC2417b.f23145l);
            case 3:
                return resources.getString(AbstractC2417b.f23136c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i5);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    private static String g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String h5 = h(context, str);
        if (h5 == null) {
            h5 = resources.getString(AbstractC0824n.f12973a);
        }
        return String.format(resources.getConfiguration().locale, h5, str2);
    }

    private static String h(Context context, String str) {
        y.i iVar = f24167a;
        synchronized (iVar) {
            try {
                Locale d5 = R.e.a(context.getResources().getConfiguration()).d(0);
                if (!d5.equals(f24168b)) {
                    iVar.clear();
                    f24168b = d5;
                }
                String str2 = (String) iVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources f5 = AbstractC0814i.f(context);
                if (f5 == null) {
                    return null;
                }
                int identifier = f5.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = f5.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    iVar.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
