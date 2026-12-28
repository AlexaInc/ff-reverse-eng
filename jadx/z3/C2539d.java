package z3;

import android.accounts.Account;
import android.view.View;
import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import s4.C2361a;

/* renamed from: z3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2539d {

    /* renamed from: a, reason: collision with root package name */
    private final Account f24136a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f24137b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f24138c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f24139d;

    /* renamed from: e, reason: collision with root package name */
    private final int f24140e;

    /* renamed from: f, reason: collision with root package name */
    private final View f24141f;

    /* renamed from: g, reason: collision with root package name */
    private final String f24142g;

    /* renamed from: h, reason: collision with root package name */
    private final String f24143h;

    /* renamed from: i, reason: collision with root package name */
    private final C2361a f24144i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f24145j;

    /* renamed from: z3.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Account f24146a;

        /* renamed from: b, reason: collision with root package name */
        private y.b f24147b;

        /* renamed from: c, reason: collision with root package name */
        private String f24148c;

        /* renamed from: d, reason: collision with root package name */
        private String f24149d;

        /* renamed from: e, reason: collision with root package name */
        private final C2361a f24150e = C2361a.f23036j;

        public C2539d a() {
            return new C2539d(this.f24146a, this.f24147b, null, 0, null, this.f24148c, this.f24149d, this.f24150e, false);
        }

        public a b(String str) {
            this.f24148c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f24147b == null) {
                this.f24147b = new y.b();
            }
            this.f24147b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f24146a = account;
            return this;
        }

        public final a e(String str) {
            this.f24149d = str;
            return this;
        }
    }

    public C2539d(Account account, Set set, Map map, int i5, View view, String str, String str2, C2361a c2361a, boolean z5) {
        this.f24136a = account;
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.f24137b = unmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f24139d = map;
        this.f24141f = view;
        this.f24140e = i5;
        this.f24142g = str;
        this.f24143h = str2;
        this.f24144i = c2361a == null ? C2361a.f23036j : c2361a;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        this.f24138c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f24136a;
    }

    public String b() {
        Account account = this.f24136a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Account c() {
        Account account = this.f24136a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set d() {
        return this.f24138c;
    }

    public Set e(com.google.android.gms.common.api.a aVar) {
        android.support.v4.media.session.b.a(this.f24139d.get(aVar));
        return this.f24137b;
    }

    public int f() {
        return this.f24140e;
    }

    public String g() {
        return this.f24142g;
    }

    public Set h() {
        return this.f24137b;
    }

    public View i() {
        return this.f24141f;
    }

    public final C2361a j() {
        return this.f24144i;
    }

    public final Integer k() {
        return this.f24145j;
    }

    public final String l() {
        return this.f24143h;
    }

    public final void m(Integer num) {
        this.f24145j = num;
    }
}
