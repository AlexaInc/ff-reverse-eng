package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {

    public static abstract class a {
        public abstract com.google.android.play.agesignals.g a();

        public abstract com.google.android.play.agesignals.g.a b(java.lang.Integer num);

        public abstract com.google.android.play.agesignals.g.a c(java.lang.Integer num);

        public abstract com.google.android.play.agesignals.g.a d(java.lang.Integer num);

        public abstract com.google.android.play.agesignals.g.a e(java.lang.String str);

        public abstract com.google.android.play.agesignals.g.a f(java.util.Date date);

        public abstract com.google.android.play.agesignals.g.a g(java.lang.Integer num);
    }

    public static com.google.android.play.agesignals.g.a d() {
        return new com.google.android.play.agesignals.w();
    }

    public static com.google.android.play.agesignals.g h(android.os.Bundle bundle) {
        com.google.android.play.agesignals.g.a d9 = d();
        d9.c(i(bundle, "age.range.source"));
        d9.b(i(bundle, "age.range.lower"));
        d9.d(i(bundle, "age.range.upper"));
        d9.f(bundle.containsKey("significant.change.approval.date") ? new java.util.Date(bundle.getLong("significant.change.approval.date")) : null);
        d9.g(i(bundle, "significant.change.status"));
        d9.e(bundle.containsKey("install.id") ? bundle.getString("install.id") : null);
        return d9.a();
    }

    private static java.lang.Integer i(android.os.Bundle bundle, java.lang.String str) {
        if (bundle.containsKey(str)) {
            return java.lang.Integer.valueOf(bundle.getInt(str));
        }
        return null;
    }

    public abstract java.lang.Integer a();

    public abstract java.lang.Integer b();

    public abstract java.lang.Integer c();

    public abstract java.lang.String e();

    public abstract java.util.Date f();

    public abstract java.lang.Integer g();
}
