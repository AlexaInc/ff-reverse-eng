package com.google.firebase.iid;

/* loaded from: /home/user/ff_apk/classes3.dex */
class u {

    /* renamed from: a, reason: collision with root package name */
    final android.content.SharedPreferences f22216a;

    /* renamed from: b, reason: collision with root package name */
    final android.content.Context f22217b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f22218c = new y.C3465a();

    static class a {

        /* renamed from: d, reason: collision with root package name */
        private static final long f22219d = java.util.concurrent.TimeUnit.DAYS.toMillis(7);

        /* renamed from: a, reason: collision with root package name */
        final java.lang.String f22220a;

        /* renamed from: b, reason: collision with root package name */
        final java.lang.String f22221b;

        /* renamed from: c, reason: collision with root package name */
        final long f22222c;

        private a(java.lang.String str, java.lang.String str2, long j9) {
            this.f22220a = str;
            this.f22221b = str2;
            this.f22222c = j9;
        }

        static java.lang.String a(java.lang.String str, java.lang.String str2, long j9) {
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j9);
                return jSONObject.toString();
            } catch (org.json.JSONException e9) {
                java.lang.String valueOf = java.lang.String.valueOf(e9);
                java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 24);
                sb.append("Failed to encode token: ");
                sb.append(valueOf);
                android.util.Log.w("FirebaseInstanceId", sb.toString());
                return null;
            }
        }

        static java.lang.String b(com.google.firebase.iid.u.a aVar) {
            if (aVar == null) {
                return null;
            }
            return aVar.f22220a;
        }

        static com.google.firebase.iid.u.a d(java.lang.String str) {
            if (android.text.TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new com.google.firebase.iid.u.a(str, null, 0L);
            }
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                return new com.google.firebase.iid.u.a(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (org.json.JSONException e9) {
                java.lang.String valueOf = java.lang.String.valueOf(e9);
                java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 23);
                sb.append("Failed to parse token: ");
                sb.append(valueOf);
                android.util.Log.w("FirebaseInstanceId", sb.toString());
                return null;
            }
        }

        boolean c(java.lang.String str) {
            return java.lang.System.currentTimeMillis() > this.f22222c + f22219d || !str.equals(this.f22221b);
        }
    }

    public u(android.content.Context context) {
        this.f22217b = context;
        this.f22216a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a("com.google.android.gms.appid-no-backup");
    }

    private void a(java.lang.String str) {
        java.io.File file = new java.io.File(androidx.core.content.b.j(this.f22217b), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || h()) {
                return;
            }
            android.util.Log.i("FirebaseInstanceId", "App restored, clearing state");
            d();
        } catch (java.io.IOException e9) {
            if (android.util.Log.isLoggable("FirebaseInstanceId", 3)) {
                java.lang.String valueOf = java.lang.String.valueOf(e9.getMessage());
                android.util.Log.d("FirebaseInstanceId", valueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(valueOf) : new java.lang.String("Error creating file in no backup dir: "));
            }
        }
    }

    static java.lang.String b(java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 6);
        sb.append(str);
        sb.append("|S|cre");
        return sb.toString();
    }

    private java.lang.String c(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        int length = java.lang.String.valueOf(str).length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 4 + java.lang.String.valueOf(str2).length() + java.lang.String.valueOf(str3).length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    private long f(java.lang.String str) {
        java.lang.String string = this.f22216a.getString(b(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return java.lang.Long.parseLong(string);
        } catch (java.lang.NumberFormatException unused) {
            return 0L;
        }
    }

    private long k(java.lang.String str) {
        long currentTimeMillis = java.lang.System.currentTimeMillis();
        if (this.f22216a.contains(b(str, "cre"))) {
            return f(str);
        }
        android.content.SharedPreferences.Editor edit = this.f22216a.edit();
        edit.putString(b(str, "cre"), java.lang.String.valueOf(currentTimeMillis));
        edit.commit();
        return currentTimeMillis;
    }

    public synchronized void d() {
        this.f22218c.clear();
        this.f22216a.edit().clear().commit();
    }

    public synchronized void e(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.String c9 = c(str, str2, str3);
        android.content.SharedPreferences.Editor edit = this.f22216a.edit();
        edit.remove(c9);
        edit.commit();
    }

    public synchronized com.google.firebase.iid.u.a g(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return com.google.firebase.iid.u.a.d(this.f22216a.getString(c(str, str2, str3), null));
    }

    public synchronized boolean h() {
        return this.f22216a.getAll().isEmpty();
    }

    public synchronized void i(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        java.lang.String a9 = com.google.firebase.iid.u.a.a(str4, str5, java.lang.System.currentTimeMillis());
        if (a9 == null) {
            return;
        }
        android.content.SharedPreferences.Editor edit = this.f22216a.edit();
        edit.putString(c(str, str2, str3), a9);
        edit.commit();
    }

    public synchronized long j(java.lang.String str) {
        long k9;
        k9 = k(str);
        this.f22218c.put(str, java.lang.Long.valueOf(k9));
        return k9;
    }
}
