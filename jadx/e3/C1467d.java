package e3;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* renamed from: e3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1467d {

    /* renamed from: c, reason: collision with root package name */
    private static final C1467d f18475c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final String f18476a;

    /* renamed from: b, reason: collision with root package name */
    private final List f18477b;

    /* renamed from: e3.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f18478a = "";

        /* renamed from: b, reason: collision with root package name */
        private List f18479b = new ArrayList();

        a() {
        }

        public C1467d a() {
            return new C1467d(this.f18478a, DesugarCollections.unmodifiableList(this.f18479b));
        }

        public a b(List list) {
            this.f18479b = list;
            return this;
        }

        public a c(String str) {
            this.f18478a = str;
            return this;
        }
    }

    C1467d(String str, List list) {
        this.f18476a = str;
        this.f18477b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f18477b;
    }

    public String b() {
        return this.f18476a;
    }
}
