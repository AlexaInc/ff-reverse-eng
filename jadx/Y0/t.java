package Y0;

import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t implements s {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f3448a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.j f3449b;

    /* renamed from: c, reason: collision with root package name */
    private final C0.x f3450c;

    /* renamed from: d, reason: collision with root package name */
    private final C0.x f3451d;

    class a extends C0.j {
        a(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // C0.j
        protected /* bridge */ /* synthetic */ void i(G0.k kVar, Object obj) {
            android.support.v4.media.session.b.a(obj);
            k(kVar, null);
        }

        protected void k(G0.k kVar, r rVar) {
            throw null;
        }
    }

    class b extends C0.x {
        b(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    class c extends C0.x {
        c(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public t(C0.r rVar) {
        this.f3448a = rVar;
        this.f3449b = new a(rVar);
        this.f3450c = new b(rVar);
        this.f3451d = new c(rVar);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y0.s
    public void a(String str) {
        this.f3448a.d();
        G0.k b5 = this.f3450c.b();
        b5.K(1, str);
        try {
            this.f3448a.e();
            try {
                b5.R();
                this.f3448a.D();
            } finally {
                this.f3448a.i();
            }
        } finally {
            this.f3450c.h(b5);
        }
    }

    @Override // Y0.s
    public void b() {
        this.f3448a.d();
        G0.k b5 = this.f3451d.b();
        try {
            this.f3448a.e();
            try {
                b5.R();
                this.f3448a.D();
            } finally {
                this.f3448a.i();
            }
        } finally {
            this.f3451d.h(b5);
        }
    }
}
