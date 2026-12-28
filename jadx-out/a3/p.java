package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class p {

    public static abstract class a {
        public abstract a3.p a();

        public abstract a3.p.a b(a3.s sVar);

        public abstract a3.p.a c(a3.p.b bVar);
    }

    public enum b {
        NOT_SET(0),
        EVENT_OVERRIDE(5);


        /* renamed from: d, reason: collision with root package name */
        private static final android.util.SparseArray f6723d;

        /* renamed from: a, reason: collision with root package name */
        private final int f6725a;

        static {
            a3.p.b bVar = NOT_SET;
            a3.p.b bVar2 = EVENT_OVERRIDE;
            android.util.SparseArray sparseArray = new android.util.SparseArray();
            f6723d = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(5, bVar2);
        }

        b(int i9) {
            this.f6725a = i9;
        }
    }

    public static a3.p.a a() {
        return new a3.f.b();
    }

    public abstract a3.s b();

    public abstract a3.p.b c();
}
