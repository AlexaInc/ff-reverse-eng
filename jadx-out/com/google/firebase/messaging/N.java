package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class N {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f22307a;

    public N(android.os.Bundle bundle) {
        if (bundle == null) {
            throw new java.lang.NullPointerException("data");
        }
        this.f22307a = new android.os.Bundle(bundle);
    }

    private static int d(java.lang.String str) {
        int parseColor = android.graphics.Color.parseColor(str);
        if (parseColor != -16777216) {
            return parseColor;
        }
        throw new java.lang.IllegalArgumentException("Transparent color is invalid");
    }

    private static boolean s(java.lang.String str) {
        return str.startsWith("google.c.a.") || str.equals("from");
    }

    public static boolean t(android.os.Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(v("gcm.n.e")));
    }

    private static boolean u(java.lang.String str) {
        return str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    private static java.lang.String v(java.lang.String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    private java.lang.String w(java.lang.String str) {
        if (!this.f22307a.containsKey(str) && str.startsWith("gcm.n.")) {
            java.lang.String v9 = v(str);
            if (this.f22307a.containsKey(v9)) {
                return v9;
            }
        }
        return str;
    }

    private static java.lang.String z(java.lang.String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public boolean a(java.lang.String str) {
        java.lang.String p9 = p(str);
        return "1".equals(p9) || java.lang.Boolean.parseBoolean(p9);
    }

    public java.lang.Integer b(java.lang.String str) {
        java.lang.String p9 = p(str);
        if (android.text.TextUtils.isEmpty(p9)) {
            return null;
        }
        try {
            return java.lang.Integer.valueOf(java.lang.Integer.parseInt(p9));
        } catch (java.lang.NumberFormatException unused) {
            android.util.Log.w("NotificationParams", "Couldn't parse value of " + z(str) + "(" + p9 + ") into an int");
            return null;
        }
    }

    public org.json.JSONArray c(java.lang.String str) {
        java.lang.String p9 = p(str);
        if (android.text.TextUtils.isEmpty(p9)) {
            return null;
        }
        try {
            return new org.json.JSONArray(p9);
        } catch (org.json.JSONException unused) {
            android.util.Log.w("NotificationParams", "Malformed JSON for key " + z(str) + ": " + p9 + ", falling back to default");
            return null;
        }
    }

    int[] e() {
        org.json.JSONArray c9 = c("gcm.n.light_settings");
        if (c9 == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (c9.length() != 3) {
                throw new org.json.JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = d(c9.optString(0));
            iArr[1] = c9.optInt(1);
            iArr[2] = c9.optInt(2);
            return iArr;
        } catch (java.lang.IllegalArgumentException e9) {
            android.util.Log.w("NotificationParams", "LightSettings is invalid: " + c9 + ". " + e9.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (org.json.JSONException unused) {
            android.util.Log.w("NotificationParams", "LightSettings is invalid: " + c9 + ". Skipping setting LightSettings");
            return null;
        }
    }

    public android.net.Uri f() {
        java.lang.String p9 = p("gcm.n.link_android");
        if (android.text.TextUtils.isEmpty(p9)) {
            p9 = p("gcm.n.link");
        }
        if (android.text.TextUtils.isEmpty(p9)) {
            return null;
        }
        return android.net.Uri.parse(p9);
    }

    public java.lang.Object[] g(java.lang.String str) {
        org.json.JSONArray c9 = c(str + "_loc_args");
        if (c9 == null) {
            return null;
        }
        int length = c9.length();
        java.lang.String[] strArr = new java.lang.String[length];
        for (int i9 = 0; i9 < length; i9++) {
            strArr[i9] = c9.optString(i9);
        }
        return strArr;
    }

    public java.lang.String h(java.lang.String str) {
        return p(str + "_loc_key");
    }

    public java.lang.String i(android.content.res.Resources resources, java.lang.String str, java.lang.String str2) {
        java.lang.String h9 = h(str2);
        if (android.text.TextUtils.isEmpty(h9)) {
            return null;
        }
        int identifier = resources.getIdentifier(h9, "string", str);
        if (identifier == 0) {
            android.util.Log.w("NotificationParams", z(str2 + "_loc_key") + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        java.lang.Object[] g9 = g(str2);
        if (g9 == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, g9);
        } catch (java.util.MissingFormatArgumentException e9) {
            android.util.Log.w("NotificationParams", "Missing format argument for " + z(str2) + ": " + java.util.Arrays.toString(g9) + " Default value will be used.", e9);
            return null;
        }
    }

    public java.lang.Long j(java.lang.String str) {
        java.lang.String p9 = p(str);
        if (android.text.TextUtils.isEmpty(p9)) {
            return null;
        }
        try {
            return java.lang.Long.valueOf(java.lang.Long.parseLong(p9));
        } catch (java.lang.NumberFormatException unused) {
            android.util.Log.w("NotificationParams", "Couldn't parse value of " + z(str) + "(" + p9 + ") into a long");
            return null;
        }
    }

    public java.lang.String k() {
        return p("gcm.n.android_channel_id");
    }

    java.lang.Integer l() {
        java.lang.Integer b9 = b("gcm.n.notification_count");
        if (b9 == null) {
            return null;
        }
        if (b9.intValue() >= 0) {
            return b9;
        }
        android.util.Log.w("FirebaseMessaging", "notificationCount is invalid: " + b9 + ". Skipping setting notificationCount.");
        return null;
    }

    java.lang.Integer m() {
        java.lang.Integer b9 = b("gcm.n.notification_priority");
        if (b9 == null) {
            return null;
        }
        if (b9.intValue() >= -2 && b9.intValue() <= 2) {
            return b9;
        }
        android.util.Log.w("FirebaseMessaging", "notificationPriority is invalid " + b9 + ". Skipping setting notificationPriority.");
        return null;
    }

    public java.lang.String n(android.content.res.Resources resources, java.lang.String str, java.lang.String str2) {
        java.lang.String p9 = p(str2);
        return !android.text.TextUtils.isEmpty(p9) ? p9 : i(resources, str, str2);
    }

    public java.lang.String o() {
        java.lang.String p9 = p("gcm.n.sound2");
        return android.text.TextUtils.isEmpty(p9) ? p("gcm.n.sound") : p9;
    }

    public java.lang.String p(java.lang.String str) {
        return this.f22307a.getString(w(str));
    }

    public long[] q() {
        org.json.JSONArray c9 = c("gcm.n.vibrate_timings");
        if (c9 == null) {
            return null;
        }
        try {
            if (c9.length() <= 1) {
                throw new org.json.JSONException("vibrateTimings have invalid length");
            }
            int length = c9.length();
            long[] jArr = new long[length];
            for (int i9 = 0; i9 < length; i9++) {
                jArr[i9] = c9.optLong(i9);
            }
            return jArr;
        } catch (java.lang.NumberFormatException | org.json.JSONException unused) {
            android.util.Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + c9 + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    java.lang.Integer r() {
        java.lang.Integer b9 = b("gcm.n.visibility");
        if (b9 == null) {
            return null;
        }
        if (b9.intValue() >= -1 && b9.intValue() <= 1) {
            return b9;
        }
        android.util.Log.w("NotificationParams", "visibility is invalid: " + b9 + ". Skipping setting visibility.");
        return null;
    }

    public android.os.Bundle x() {
        android.os.Bundle bundle = new android.os.Bundle(this.f22307a);
        for (java.lang.String str : this.f22307a.keySet()) {
            if (!s(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public android.os.Bundle y() {
        android.os.Bundle bundle = new android.os.Bundle(this.f22307a);
        for (java.lang.String str : this.f22307a.keySet()) {
            if (u(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }
}
