package F2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    public static class b extends F2.a {

        /* renamed from: a, reason: collision with root package name */
        public java.lang.Object f752a;

        public b(java.lang.Object obj) {
            this.f752a = obj;
        }

        @Override // F2.a
        public boolean g() {
            return false;
        }

        @Override // F2.a
        public boolean h() {
            return true;
        }
    }

    public static F2.a.C0023a a(com.garena.pay.android.l lVar, java.lang.Exception exc) {
        if (exc == null) {
            exc = new java.lang.Exception("");
        }
        return new F2.a.C0023a(lVar, exc);
    }

    public static F2.a.C0023a b(com.garena.pay.android.l lVar, java.lang.String str) {
        return a(lVar, new java.lang.Exception(str));
    }

    public static F2.a.C0023a c(com.garena.pay.android.l lVar, java.lang.String str, java.lang.String str2) {
        return new F2.a.C0023a(lVar, new java.lang.Exception(str), str2);
    }

    public static F2.a.b i(java.lang.Object obj) {
        return new F2.a.b(obj);
    }

    public com.garena.pay.android.l d() {
        return ((F2.a.C0023a) this).f749a;
    }

    public java.lang.Exception e() {
        return ((F2.a.C0023a) this).f750b;
    }

    public java.lang.String f() {
        return ((F2.a.C0023a) this).f751c;
    }

    public abstract boolean g();

    public abstract boolean h();

    public java.lang.Object j() {
        return ((F2.a.b) this).f752a;
    }

    /* renamed from: F2.a$a, reason: collision with other inner class name */
    public static class C0023a extends F2.a {

        /* renamed from: a, reason: collision with root package name */
        public final com.garena.pay.android.l f749a;

        /* renamed from: b, reason: collision with root package name */
        public final java.lang.Exception f750b;

        /* renamed from: c, reason: collision with root package name */
        public final java.lang.String f751c;

        public C0023a(com.garena.pay.android.l lVar, java.lang.Exception exc) {
            this.f749a = lVar;
            this.f750b = exc;
            this.f751c = "";
        }

        @Override // F2.a
        public boolean g() {
            return true;
        }

        @Override // F2.a
        public boolean h() {
            return false;
        }

        public C0023a(com.garena.pay.android.l lVar, java.lang.Exception exc, java.lang.String str) {
            this.f749a = lVar;
            this.f750b = exc;
            this.f751c = str;
        }
    }
}
