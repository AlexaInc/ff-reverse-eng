package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class d0 {

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.regex.Pattern f22410d = java.util.regex.Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22411a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22412b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22413c;

    private d0(java.lang.String str, java.lang.String str2) {
        this.f22411a = d(str2, str);
        this.f22412b = str;
        this.f22413c = str + "!" + str2;
    }

    static com.google.firebase.messaging.d0 a(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        java.lang.String[] split = str.split("!", -1);
        if (split.length != 2) {
            return null;
        }
        return new com.google.firebase.messaging.d0(split[0], split[1]);
    }

    private static java.lang.String d(java.lang.String str, java.lang.String str2) {
        if (str != null && str.startsWith("/topics/")) {
            android.util.Log.w("FirebaseMessaging", java.lang.String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f22410d.matcher(str).matches()) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static com.google.firebase.messaging.d0 f(java.lang.String str) {
        return new com.google.firebase.messaging.d0("S", str);
    }

    public static com.google.firebase.messaging.d0 g(java.lang.String str) {
        return new com.google.firebase.messaging.d0("U", str);
    }

    public java.lang.String b() {
        return this.f22412b;
    }

    public java.lang.String c() {
        return this.f22411a;
    }

    public java.lang.String e() {
        return this.f22413c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.firebase.messaging.d0)) {
            return false;
        }
        com.google.firebase.messaging.d0 d0Var = (com.google.firebase.messaging.d0) obj;
        return this.f22411a.equals(d0Var.f22411a) && this.f22412b.equals(d0Var.f22412b);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f22412b, this.f22411a);
    }
}
