package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class Store {

    /* renamed from: a, reason: collision with root package name */
    final android.content.SharedPreferences f22343a;

    static class Token {

        /* renamed from: d, reason: collision with root package name */
        private static final long f22344d = java.util.concurrent.TimeUnit.DAYS.toMillis(7);

        /* renamed from: a, reason: collision with root package name */
        final java.lang.String f22345a;

        /* renamed from: b, reason: collision with root package name */
        final java.lang.String f22346b;

        /* renamed from: c, reason: collision with root package name */
        final long f22347c;

        private Token(java.lang.String str, java.lang.String str2, long j9) {
            this.f22345a = str;
            this.f22346b = str2;
            this.f22347c = j9;
        }

        static java.lang.String a(java.lang.String str, java.lang.String str2, long j9) {
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j9);
                return jSONObject.toString();
            } catch (org.json.JSONException e9) {
                android.util.Log.w("FirebaseMessaging", "Failed to encode token: " + e9);
                return null;
            }
        }

        static com.google.firebase.messaging.Store.Token c(java.lang.String str) {
            if (android.text.TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new com.google.firebase.messaging.Store.Token(str, null, 0L);
            }
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                return new com.google.firebase.messaging.Store.Token(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (org.json.JSONException e9) {
                android.util.Log.w("FirebaseMessaging", "Failed to parse token: " + e9);
                return null;
            }
        }

        boolean b(java.lang.String str) {
            return java.lang.System.currentTimeMillis() > this.f22347c + f22344d || !str.equals(this.f22346b);
        }
    }

    public Store(android.content.Context context) {
        this.f22343a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a(context, "com.google.android.gms.appid-no-backup");
    }

    private void a(android.content.Context context, java.lang.String str) {
        java.io.File file = new java.io.File(androidx.core.content.b.j(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || f()) {
                return;
            }
            android.util.Log.i("FirebaseMessaging", "App restored, clearing state");
            c();
        } catch (java.io.IOException e9) {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e9.getMessage());
            }
        }
    }

    private java.lang.String b(java.lang.String str, java.lang.String str2) {
        return str + "|T|" + str2 + "|*";
    }

    public synchronized void c() {
        this.f22343a.edit().clear().commit();
    }

    public synchronized void d(java.lang.String str, java.lang.String str2) {
        java.lang.String b9 = b(str, str2);
        android.content.SharedPreferences.Editor edit = this.f22343a.edit();
        edit.remove(b9);
        edit.commit();
    }

    public synchronized com.google.firebase.messaging.Store.Token e(java.lang.String str, java.lang.String str2) {
        return com.google.firebase.messaging.Store.Token.c(this.f22343a.getString(b(str, str2), null));
    }

    public synchronized boolean f() {
        return this.f22343a.getAll().isEmpty();
    }

    public synchronized void g(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        java.lang.String a9 = com.google.firebase.messaging.Store.Token.a(str3, str4, java.lang.System.currentTimeMillis());
        if (a9 == null) {
            return;
        }
        android.content.SharedPreferences.Editor edit = this.f22343a.edit();
        edit.putString(b(str, str2), a9);
        edit.commit();
    }
}
