package com.linecorp.linesdk.auth.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final com.linecorp.linesdk.auth.internal.LineAuthenticationStatus f22664a;

    /* renamed from: com.linecorp.linesdk.auth.internal.a$a, reason: collision with other inner class name */
    static class C0279a {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Intent f22665a;

        /* renamed from: b, reason: collision with root package name */
        private final android.os.Bundle f22666b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f22667c;

        C0279a(android.content.Intent intent, android.os.Bundle bundle, boolean z9) {
            this.f22665a = intent;
            this.f22666b = bundle;
            this.f22667c = z9;
        }

        public android.content.Intent b() {
            return this.f22665a;
        }

        public android.os.Bundle c() {
            return this.f22666b;
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Intent f22668a;

        /* renamed from: b, reason: collision with root package name */
        private final android.os.Bundle f22669b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f22670c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f22671d;

        b(android.content.Intent intent, android.os.Bundle bundle, java.lang.String str, boolean z9) {
            this.f22668a = intent;
            this.f22669b = bundle;
            this.f22670c = str;
            this.f22671d = z9;
        }

        android.content.Intent a() {
            return this.f22668a;
        }

        java.lang.String b() {
            return this.f22670c;
        }

        android.os.Bundle c() {
            return this.f22669b;
        }

        boolean d() {
            return this.f22671d;
        }
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f22672a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Boolean f22673b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f22674c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f22675d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f22676e;

        private c(java.lang.String str, java.lang.Boolean bool, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
            this.f22672a = str;
            this.f22673b = bool;
            this.f22674c = str2;
            this.f22675d = str3;
            this.f22676e = str4;
        }

        private void a() {
            if (android.text.TextUtils.isEmpty(this.f22672a)) {
                throw new java.lang.UnsupportedOperationException("requestToken is null. Please check result by isSuccess before.");
            }
        }

        static com.linecorp.linesdk.auth.internal.a.c b(java.lang.String str, java.lang.String str2) {
            return new com.linecorp.linesdk.auth.internal.a.c(null, null, str, str2, null);
        }

        static com.linecorp.linesdk.auth.internal.a.c c(java.lang.String str) {
            return new com.linecorp.linesdk.auth.internal.a.c(null, null, null, null, str);
        }

        static com.linecorp.linesdk.auth.internal.a.c d(java.lang.String str, java.lang.Boolean bool) {
            return new com.linecorp.linesdk.auth.internal.a.c(str, bool, null, null, null);
        }

        java.lang.Boolean e() {
            a();
            return this.f22673b;
        }

        com.linecorp.linesdk.LineApiError f() {
            if (!h()) {
                return new com.linecorp.linesdk.LineApiError(this.f22676e);
            }
            try {
                return new com.linecorp.linesdk.LineApiError(new org.json.JSONObject().putOpt("error", this.f22674c).putOpt("error_description", this.f22675d).toString());
            } catch (org.json.JSONException e9) {
                return new com.linecorp.linesdk.LineApiError(e9);
            }
        }

        java.lang.String g() {
            a();
            return this.f22672a;
        }

        boolean h() {
            return android.text.TextUtils.isEmpty(this.f22676e) && !i();
        }

        boolean i() {
            return !android.text.TextUtils.isEmpty(this.f22672a);
        }
    }

    a(com.linecorp.linesdk.auth.internal.LineAuthenticationStatus lineAuthenticationStatus) {
        this.f22664a = lineAuthenticationStatus;
    }

    private static java.util.List a(android.net.Uri uri, java.util.Collection collection, android.os.Bundle bundle) {
        java.util.ArrayList arrayList = new java.util.ArrayList(collection.size());
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            android.content.pm.ResolveInfo resolveInfo = (android.content.pm.ResolveInfo) it.next();
            android.content.Intent intent = new android.content.Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.setPackage(resolveInfo.activityInfo.packageName);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            arrayList.add(intent);
        }
        return arrayList;
    }

    android.net.Uri b(com.linecorp.linesdk.auth.LineAuthenticationConfig lineAuthenticationConfig, com.linecorp.linesdk.internal.pkce.PKCECode pKCECode, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.util.Map d9 = y6.AbstractC3487f.d("response_type", "code", "client_id", lineAuthenticationConfig.l(), "state", str, "code_challenge", pKCECode.m(), "code_challenge_method", v6.EnumC3348a.S256.a(), "redirect_uri", str3, "sdk_ver", "5.8.1", "scope", o6.m.d(lineAuthenticationParams.m()));
        if (!android.text.TextUtils.isEmpty(str2)) {
            d9.put("nonce", str2);
        }
        if (lineAuthenticationParams.i() != null) {
            d9.put("bot_prompt", lineAuthenticationParams.i().name().toLowerCase());
        }
        java.util.Map d10 = y6.AbstractC3487f.d("returnUri", y6.AbstractC3487f.c("/oauth2/v2.1/authorize/consent", d9).toString(), "loginChannelId", lineAuthenticationConfig.l());
        if (lineAuthenticationParams.n() != null) {
            d10.put("ui_locales", lineAuthenticationParams.n().toString());
        }
        return y6.AbstractC3487f.b(lineAuthenticationConfig.n(), d10);
    }

    java.lang.String c(android.content.Context context) {
        return "intent://result#Intent;package=" + context.getPackageName() + ";scheme=lineauth;end";
    }

    com.linecorp.linesdk.auth.internal.a.C0279a d(android.content.Context context, android.net.Uri uri, boolean z9) {
        android.content.Intent data;
        android.os.Bundle bundle;
        if (g()) {
            androidx.browser.customtabs.d b9 = new androidx.browser.customtabs.d.C0149d().m(androidx.core.content.b.d(context, android.R.color.white)).b();
            data = b9.f8323a.setData(uri);
            bundle = b9.f8324b;
        } else {
            data = new android.content.Intent("android.intent.action.VIEW").setData(uri);
            bundle = null;
        }
        com.linecorp.linesdk.auth.internal.b a9 = com.linecorp.linesdk.auth.internal.b.a(context);
        if (!z9 && a9 != null) {
            android.content.Intent intent = new android.content.Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.setPackage("jp.naver.line.android");
            if (h(context, intent) != null) {
                return new com.linecorp.linesdk.auth.internal.a.C0279a(intent, bundle, true);
            }
        }
        java.util.List a10 = a(uri, context.getPackageManager().queryIntentActivities(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("https://")), 0), data.getExtras());
        int size = a10.size();
        if (size == 0) {
            throw new android.content.ActivityNotFoundException("Activity for LINE log-in is not found. uri=" + uri);
        }
        if (size == 1) {
            return new com.linecorp.linesdk.auth.internal.a.C0279a((android.content.Intent) a10.get(0), bundle, false);
        }
        android.content.Intent createChooser = android.content.Intent.createChooser((android.content.Intent) a10.remove(0), null);
        createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (android.os.Parcelable[]) a10.toArray(new android.os.Parcelable[a10.size()]));
        return new com.linecorp.linesdk.auth.internal.a.C0279a(createChooser, bundle, false);
    }

    com.linecorp.linesdk.auth.internal.a.c e(android.content.Intent intent) {
        android.net.Uri data = intent.getData();
        if (data == null) {
            return com.linecorp.linesdk.auth.internal.a.c.c("Illegal redirection from external application.");
        }
        java.lang.String n9 = this.f22664a.n();
        java.lang.String queryParameter = data.getQueryParameter("state");
        if (n9 == null || !n9.equals(queryParameter)) {
            return com.linecorp.linesdk.auth.internal.a.c.c("Illegal parameter value of 'state'.");
        }
        java.lang.String queryParameter2 = data.getQueryParameter("code");
        java.lang.String queryParameter3 = data.getQueryParameter("friendship_status_changed");
        return !android.text.TextUtils.isEmpty(queryParameter2) ? com.linecorp.linesdk.auth.internal.a.c.d(queryParameter2, !android.text.TextUtils.isEmpty(queryParameter3) ? java.lang.Boolean.valueOf(java.lang.Boolean.parseBoolean(queryParameter3)) : null) : com.linecorp.linesdk.auth.internal.a.c.b(data.getQueryParameter("error"), data.getQueryParameter("error_description"));
    }

    com.linecorp.linesdk.auth.internal.a.b f(android.content.Context context, com.linecorp.linesdk.auth.LineAuthenticationConfig lineAuthenticationConfig, com.linecorp.linesdk.internal.pkce.PKCECode pKCECode, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        java.lang.String a9 = y6.AbstractC3486e.a(16);
        this.f22664a.v(a9);
        java.lang.String l9 = lineAuthenticationParams.m().contains(o6.m.f29842g) ? !android.text.TextUtils.isEmpty(lineAuthenticationParams.l()) ? lineAuthenticationParams.l() : y6.AbstractC3486e.a(16) : null;
        this.f22664a.w(l9);
        java.lang.String c9 = c(context);
        com.linecorp.linesdk.auth.internal.a.C0279a d9 = d(context, b(lineAuthenticationConfig, pKCECode, lineAuthenticationParams, a9, l9, c9), lineAuthenticationConfig.p());
        return new com.linecorp.linesdk.auth.internal.a.b(d9.b(), d9.c(), c9, d9.f22667c);
    }

    boolean g() {
        return true;
    }

    android.content.ComponentName h(android.content.Context context, android.content.Intent intent) {
        return intent.resolveActivity(context.getPackageManager());
    }
}
