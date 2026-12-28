package e3;

import b3.m;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* renamed from: e3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1464a {

    /* renamed from: e, reason: collision with root package name */
    private static final C1464a f18449e = new C0202a().b();

    /* renamed from: a, reason: collision with root package name */
    private final C1469f f18450a;

    /* renamed from: b, reason: collision with root package name */
    private final List f18451b;

    /* renamed from: c, reason: collision with root package name */
    private final C1465b f18452c;

    /* renamed from: d, reason: collision with root package name */
    private final String f18453d;

    /* renamed from: e3.a$a, reason: collision with other inner class name */
    public static final class C0202a {

        /* renamed from: a, reason: collision with root package name */
        private C1469f f18454a = null;

        /* renamed from: b, reason: collision with root package name */
        private List f18455b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private C1465b f18456c = null;

        /* renamed from: d, reason: collision with root package name */
        private String f18457d = "";

        C0202a() {
        }

        public C0202a a(C1467d c1467d) {
            this.f18455b.add(c1467d);
            return this;
        }

        public C1464a b() {
            return new C1464a(this.f18454a, DesugarCollections.unmodifiableList(this.f18455b), this.f18456c, this.f18457d);
        }

        public C0202a c(String str) {
            this.f18457d = str;
            return this;
        }

        public C0202a d(C1465b c1465b) {
            this.f18456c = c1465b;
            return this;
        }

        public C0202a e(C1469f c1469f) {
            this.f18454a = c1469f;
            return this;
        }
    }

    C1464a(C1469f c1469f, List list, C1465b c1465b, String str) {
        this.f18450a = c1469f;
        this.f18451b = list;
        this.f18452c = c1465b;
        this.f18453d = str;
    }

    public static C0202a e() {
        return new C0202a();
    }

    public String a() {
        return this.f18453d;
    }

    public C1465b b() {
        return this.f18452c;
    }

    public List c() {
        return this.f18451b;
    }

    public C1469f d() {
        return this.f18450a;
    }

    public byte[] f() {
        return m.a(this);
    }
}
