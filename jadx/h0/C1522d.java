package h0;

import G7.n;
import f0.w;
import f0.x;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o8.Q;
import o8.k;
import s7.i;
import s7.j;

/* renamed from: h0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1522d implements w {

    /* renamed from: f, reason: collision with root package name */
    public static final b f19003f = new b(null);

    /* renamed from: g, reason: collision with root package name */
    private static final Set f19004g = new LinkedHashSet();

    /* renamed from: h, reason: collision with root package name */
    private static final C1526h f19005h = new C1526h();

    /* renamed from: a, reason: collision with root package name */
    private final k f19006a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1521c f19007b;

    /* renamed from: c, reason: collision with root package name */
    private final Function2 f19008c;

    /* renamed from: d, reason: collision with root package name */
    private final Function0 f19009d;

    /* renamed from: e, reason: collision with root package name */
    private final i f19010e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h0.d$a */
    public static final class a extends n implements Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final a f19011b = new a();

        a() {
            super(2);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.n invoke(Q q5, k kVar) {
            Intrinsics.checkNotNullParameter(q5, "path");
            Intrinsics.checkNotNullParameter(kVar, "<anonymous parameter 1>");
            return AbstractC1524f.a(q5);
        }
    }

    /* renamed from: h0.d$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set a() {
            return C1522d.f19004g;
        }

        public final C1526h b() {
            return C1522d.f19005h;
        }

        private b() {
        }
    }

    /* renamed from: h0.d$c */
    static final class c extends n implements Function0 {
        c() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Q invoke() {
            Q q5 = (Q) C1522d.this.f19009d.invoke();
            boolean e5 = q5.e();
            C1522d c1522d = C1522d.this;
            if (e5) {
                return q5.h();
            }
            throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + c1522d.f19009d + ", instead got " + q5).toString());
        }
    }

    /* renamed from: h0.d$d, reason: collision with other inner class name */
    static final class C0218d extends n implements Function0 {
        C0218d() {
            super(0);
        }

        public final void c() {
            b bVar = C1522d.f19003f;
            C1526h b5 = bVar.b();
            C1522d c1522d = C1522d.this;
            synchronized (b5) {
                bVar.a().remove(c1522d.f().toString());
                Unit unit = Unit.a;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    public C1522d(k kVar, InterfaceC1521c interfaceC1521c, Function2 function2, Function0 function0) {
        Intrinsics.checkNotNullParameter(kVar, "fileSystem");
        Intrinsics.checkNotNullParameter(interfaceC1521c, "serializer");
        Intrinsics.checkNotNullParameter(function2, "coordinatorProducer");
        Intrinsics.checkNotNullParameter(function0, "producePath");
        this.f19006a = kVar;
        this.f19007b = interfaceC1521c;
        this.f19008c = function2;
        this.f19009d = function0;
        this.f19010e = j.a(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Q f() {
        return (Q) this.f19010e.getValue();
    }

    @Override // f0.w
    public x a() {
        String q5 = f().toString();
        synchronized (f19005h) {
            Set set = f19004g;
            if (set.contains(q5)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + q5 + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            set.add(q5);
        }
        return new C1523e(this.f19006a, f(), this.f19007b, (f0.n) this.f19008c.invoke(f(), this.f19006a), new C0218d());
    }

    public /* synthetic */ C1522d(k kVar, InterfaceC1521c interfaceC1521c, Function2 function2, Function0 function0, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC1521c, (i5 & 4) != 0 ? a.f19011b : function2, function0);
    }
}
