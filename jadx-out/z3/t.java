package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final y.i f33085a = new y.i();

    /* renamed from: b, reason: collision with root package name */
    private static java.util.Locale f33086b;

    public static java.lang.String a(android.content.Context context) {
        java.lang.String packageName = context.getPackageName();
        try {
            return I3.e.a(context).d(packageName).toString();
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.NullPointerException unused) {
            java.lang.String str = context.getApplicationInfo().name;
            return android.text.TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static java.lang.String b(android.content.Context context, int i9) {
        android.content.res.Resources resources = context.getResources();
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? resources.getString(android.R.string.ok) : resources.getString(u3.AbstractC3323b.f30945a) : resources.getString(u3.AbstractC3323b.f30954j) : resources.getString(u3.AbstractC3323b.f30948d);
    }

    public static java.lang.String c(android.content.Context context, int i9) {
        android.content.res.Resources resources = context.getResources();
        java.lang.String a9 = a(context);
        if (i9 == 1) {
            return resources.getString(u3.AbstractC3323b.f30949e, a9);
        }
        if (i9 == 2) {
            return com.google.android.gms.common.util.i.d(context) ? resources.getString(u3.AbstractC3323b.f30958n) : resources.getString(u3.AbstractC3323b.f30955k, a9);
        }
        if (i9 == 3) {
            return resources.getString(u3.AbstractC3323b.f30946b, a9);
        }
        if (i9 == 5) {
            return g(context, "common_google_play_services_invalid_account_text", a9);
        }
        if (i9 == 7) {
            return g(context, "common_google_play_services_network_error_text", a9);
        }
        if (i9 == 9) {
            return resources.getString(u3.AbstractC3323b.f30953i, a9);
        }
        if (i9 == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", a9);
        }
        switch (i9) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", a9);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", a9);
            case 18:
                return resources.getString(u3.AbstractC3323b.f30957m, a9);
            default:
                return resources.getString(com.google.android.gms.common.AbstractC1184n.f16056a, a9);
        }
    }

    public static java.lang.String d(android.content.Context context, int i9) {
        return (i9 == 6 || i9 == 19) ? g(context, "common_google_play_services_resolution_required_text", a(context)) : c(context, i9);
    }

    public static java.lang.String e(android.content.Context context, int i9) {
        java.lang.String h9 = i9 == 6 ? h(context, "common_google_play_services_resolution_required_title") : f(context, i9);
        return h9 == null ? context.getResources().getString(u3.AbstractC3323b.f30952h) : h9;
    }

    public static java.lang.String f(android.content.Context context, int i9) {
        android.content.res.Resources resources = context.getResources();
        switch (i9) {
            case 1:
                return resources.getString(u3.AbstractC3323b.f30950f);
            case 2:
                return resources.getString(u3.AbstractC3323b.f30956l);
            case 3:
                return resources.getString(u3.AbstractC3323b.f30947c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                android.util.Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                android.util.Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                android.util.Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                android.util.Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                android.util.Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                android.util.Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                android.util.Log.e("GoogleApiAvailability", "Unexpected error code " + i9);
                return null;
            case 16:
                android.util.Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                android.util.Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                android.util.Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    private static java.lang.String g(android.content.Context context, java.lang.String str, java.lang.String str2) {
        android.content.res.Resources resources = context.getResources();
        java.lang.String h9 = h(context, str);
        if (h9 == null) {
            h9 = resources.getString(com.google.android.gms.common.AbstractC1184n.f16056a);
        }
        return java.lang.String.format(resources.getConfiguration().locale, h9, str2);
    }

    private static java.lang.String h(android.content.Context context, java.lang.String str) {
        y.i iVar = f33085a;
        synchronized (iVar) {
            try {
                java.util.Locale d9 = R.e.a(context.getResources().getConfiguration()).d(0);
                if (!d9.equals(f33086b)) {
                    iVar.clear();
                    f33086b = d9;
                }
                java.lang.String str2 = (java.lang.String) iVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                android.content.res.Resources f9 = com.google.android.gms.common.AbstractC1174i.f(context);
                if (f9 == null) {
                    return null;
                }
                int identifier = f9.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    android.util.Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                java.lang.String string = f9.getString(identifier);
                if (!android.text.TextUtils.isEmpty(string)) {
                    iVar.put(str, string);
                    return string;
                }
                android.util.Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
