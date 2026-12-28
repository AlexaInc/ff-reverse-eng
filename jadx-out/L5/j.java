package L5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface j {

    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* renamed from: a, reason: collision with root package name */
        private final int f2109a;

        a(int i9) {
            this.f2109a = i9;
        }

        public int b() {
            return this.f2109a;
        }
    }

    L5.j.a b(java.lang.String str);
}
