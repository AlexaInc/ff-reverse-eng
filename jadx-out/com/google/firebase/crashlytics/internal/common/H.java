package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface H {

    public static abstract class a {
        static com.google.firebase.crashlytics.internal.common.H.a a(java.lang.String str, com.google.firebase.crashlytics.internal.common.G g9) {
            return new com.google.firebase.crashlytics.internal.common.C1837b(str, g9.b(), g9.a());
        }

        public static com.google.firebase.crashlytics.internal.common.H.a b(java.lang.String str) {
            return new com.google.firebase.crashlytics.internal.common.C1837b(str, null, null);
        }

        public abstract java.lang.String c();

        public abstract java.lang.String d();

        public abstract java.lang.String e();
    }

    com.google.firebase.crashlytics.internal.common.H.a a();
}
