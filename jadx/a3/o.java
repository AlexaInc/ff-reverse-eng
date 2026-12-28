package a3;

import a3.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class o {

    public static abstract class a {
        public abstract o a();

        public abstract a b(AbstractC0436a abstractC0436a);

        public abstract a c(b bVar);
    }

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* renamed from: a, reason: collision with root package name */
        private final int f3921a;

        b(int i5) {
            this.f3921a = i5;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract AbstractC0436a b();

    public abstract b c();
}
