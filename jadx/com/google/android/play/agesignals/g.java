package com.google.android.play.agesignals;

import android.os.Bundle;
import java.util.Date;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class g {

    public static abstract class a {
        public abstract g a();

        public abstract a b(Integer num);

        public abstract a c(Integer num);

        public abstract a d(Integer num);

        public abstract a e(String str);

        public abstract a f(Date date);

        public abstract a g(Integer num);
    }

    public static a d() {
        return new w();
    }

    public static g h(Bundle bundle) {
        a d5 = d();
        d5.c(i(bundle, "age.range.source"));
        d5.b(i(bundle, "age.range.lower"));
        d5.d(i(bundle, "age.range.upper"));
        d5.f(bundle.containsKey("significant.change.approval.date") ? new Date(bundle.getLong("significant.change.approval.date")) : null);
        d5.g(i(bundle, "significant.change.status"));
        d5.e(bundle.containsKey("install.id") ? bundle.getString("install.id") : null);
        return d5.a();
    }

    private static Integer i(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return Integer.valueOf(bundle.getInt(str));
        }
        return null;
    }

    public abstract Integer a();

    public abstract Integer b();

    public abstract Integer c();

    public abstract String e();

    public abstract Date f();

    public abstract Integer g();
}
