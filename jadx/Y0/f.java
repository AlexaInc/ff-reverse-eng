package Y0;

import android.database.Cursor;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements InterfaceC0417e {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f3428a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.j f3429b;

    class a extends C0.j {
        a(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // C0.j
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(G0.k kVar, C0416d c0416d) {
            kVar.K(1, c0416d.a());
            if (c0416d.b() == null) {
                kVar.y1(2);
            } else {
                kVar.D0(2, c0416d.b().longValue());
            }
        }
    }

    public f(C0.r rVar) {
        this.f3428a = rVar;
        this.f3429b = new a(rVar);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y0.InterfaceC0417e
    public Long a(String str) {
        C0.u c5 = C0.u.c("SELECT long_value FROM Preference where `key`=?", 1);
        c5.K(1, str);
        this.f3428a.d();
        Long l5 = null;
        Cursor b5 = E0.b.b(this.f3428a, c5, false, null);
        try {
            if (b5.moveToFirst() && !b5.isNull(0)) {
                l5 = Long.valueOf(b5.getLong(0));
            }
            return l5;
        } finally {
            b5.close();
            c5.f();
        }
    }

    @Override // Y0.InterfaceC0417e
    public void b(C0416d c0416d) {
        this.f3428a.d();
        this.f3428a.e();
        try {
            this.f3429b.j(c0416d);
            this.f3428a.D();
        } finally {
            this.f3428a.i();
        }
    }
}
