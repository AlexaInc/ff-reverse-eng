package F2;

import com.garena.pay.android.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    public static class b extends a {

        /* renamed from: a, reason: collision with root package name */
        public Object f530a;

        public b(Object obj) {
            this.f530a = obj;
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

    public static C0017a a(l lVar, Exception exc) {
        if (exc == null) {
            exc = new Exception("");
        }
        return new C0017a(lVar, exc);
    }

    public static C0017a b(l lVar, String str) {
        return a(lVar, new Exception(str));
    }

    public static C0017a c(l lVar, String str, String str2) {
        return new C0017a(lVar, new Exception(str), str2);
    }

    public static b i(Object obj) {
        return new b(obj);
    }

    public l d() {
        return ((C0017a) this).f527a;
    }

    public Exception e() {
        return ((C0017a) this).f528b;
    }

    public String f() {
        return ((C0017a) this).f529c;
    }

    public abstract boolean g();

    public abstract boolean h();

    public Object j() {
        return ((b) this).f530a;
    }

    /* renamed from: F2.a$a, reason: collision with other inner class name */
    public static class C0017a extends a {

        /* renamed from: a, reason: collision with root package name */
        public final l f527a;

        /* renamed from: b, reason: collision with root package name */
        public final Exception f528b;

        /* renamed from: c, reason: collision with root package name */
        public final String f529c;

        public C0017a(l lVar, Exception exc) {
            this.f527a = lVar;
            this.f528b = exc;
            this.f529c = "";
        }

        @Override // F2.a
        public boolean g() {
            return true;
        }

        @Override // F2.a
        public boolean h() {
            return false;
        }

        public C0017a(l lVar, Exception exc, String str) {
            this.f527a = lVar;
            this.f528b = exc;
            this.f529c = str;
        }
    }
}
