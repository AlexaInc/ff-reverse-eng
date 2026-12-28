package g;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.InterfaceC0519o;
import g.y;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f18819a;

    /* renamed from: b, reason: collision with root package name */
    private final V.a f18820b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.collections.i f18821c;

    /* renamed from: d, reason: collision with root package name */
    private w f18822d;

    /* renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f18823e;

    /* renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f18824f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f18825g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f18826h;

    static final class a extends G7.n implements Function1 {
        a() {
            super(1);
        }

        public final void a(C1490b c1490b) {
            Intrinsics.checkNotNullParameter(c1490b, "backEvent");
            y.this.m(c1490b);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C1490b) obj);
            return Unit.a;
        }
    }

    static final class b extends G7.n implements Function1 {
        b() {
            super(1);
        }

        public final void a(C1490b c1490b) {
            Intrinsics.checkNotNullParameter(c1490b, "backEvent");
            y.this.l(c1490b);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C1490b) obj);
            return Unit.a;
        }
    }

    static final class c extends G7.n implements Function0 {
        c() {
            super(0);
        }

        public final void c() {
            y.this.k();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    static final class d extends G7.n implements Function0 {
        d() {
            super(0);
        }

        public final void c() {
            y.this.j();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    static final class e extends G7.n implements Function0 {
        e() {
            super(0);
        }

        public final void c() {
            y.this.k();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public static final f f18832a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "$onBackInvoked");
            function0.invoke();
        }

        @NotNull
        public final OnBackInvokedCallback b(@NotNull final Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: g.z
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    y.f.c(function0);
                }
            };
        }

        public final void d(@NotNull Object obj, int i5, @NotNull Object obj2) {
            Intrinsics.checkNotNullParameter(obj, "dispatcher");
            Intrinsics.checkNotNullParameter(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i5, (OnBackInvokedCallback) obj2);
        }

        public final void e(@NotNull Object obj, @NotNull Object obj2) {
            Intrinsics.checkNotNullParameter(obj, "dispatcher");
            Intrinsics.checkNotNullParameter(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public static final g f18833a = new g();

        public static final class a implements OnBackAnimationCallback {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function1 f18834a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1 f18835b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function0 f18836c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function0 f18837d;

            a(Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
                this.f18834a = function1;
                this.f18835b = function12;
                this.f18836c = function0;
                this.f18837d = function02;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                this.f18837d.invoke();
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.f18836c.invoke();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f18835b.invoke(new C1490b(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f18834a.invoke(new C1490b(backEvent));
            }
        }

        private g() {
        }

        @NotNull
        public final OnBackInvokedCallback a(@NotNull Function1<? super C1490b, Unit> function1, @NotNull Function1<? super C1490b, Unit> function12, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02) {
            Intrinsics.checkNotNullParameter(function1, "onBackStarted");
            Intrinsics.checkNotNullParameter(function12, "onBackProgressed");
            Intrinsics.checkNotNullParameter(function0, "onBackInvoked");
            Intrinsics.checkNotNullParameter(function02, "onBackCancelled");
            return new a(function1, function12, function0, function02);
        }
    }

    private final class h implements InterfaceC0519o, InterfaceC1491c {

        /* renamed from: a, reason: collision with root package name */
        private final AbstractC0515k f18838a;

        /* renamed from: b, reason: collision with root package name */
        private final w f18839b;

        /* renamed from: c, reason: collision with root package name */
        private InterfaceC1491c f18840c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ y f18841d;

        public h(y yVar, AbstractC0515k abstractC0515k, w wVar) {
            Intrinsics.checkNotNullParameter(abstractC0515k, "lifecycle");
            Intrinsics.checkNotNullParameter(wVar, "onBackPressedCallback");
            this.f18841d = yVar;
            this.f18838a = abstractC0515k;
            this.f18839b = wVar;
            abstractC0515k.a(this);
        }

        @Override // g.InterfaceC1491c
        public void cancel() {
            this.f18838a.d(this);
            this.f18839b.i(this);
            InterfaceC1491c interfaceC1491c = this.f18840c;
            if (interfaceC1491c != null) {
                interfaceC1491c.cancel();
            }
            this.f18840c = null;
        }

        @Override // androidx.lifecycle.InterfaceC0519o
        public void d(androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
            Intrinsics.checkNotNullParameter(rVar, "source");
            Intrinsics.checkNotNullParameter(aVar, "event");
            if (aVar == AbstractC0515k.a.ON_START) {
                this.f18840c = this.f18841d.i(this.f18839b);
                return;
            }
            if (aVar != AbstractC0515k.a.ON_STOP) {
                if (aVar == AbstractC0515k.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC1491c interfaceC1491c = this.f18840c;
                if (interfaceC1491c != null) {
                    interfaceC1491c.cancel();
                }
            }
        }
    }

    private final class i implements InterfaceC1491c {

        /* renamed from: a, reason: collision with root package name */
        private final w f18842a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ y f18843b;

        public i(y yVar, w wVar) {
            Intrinsics.checkNotNullParameter(wVar, "onBackPressedCallback");
            this.f18843b = yVar;
            this.f18842a = wVar;
        }

        @Override // g.InterfaceC1491c
        public void cancel() {
            this.f18843b.f18821c.remove(this.f18842a);
            if (Intrinsics.a(this.f18843b.f18822d, this.f18842a)) {
                this.f18842a.c();
                this.f18843b.f18822d = null;
            }
            this.f18842a.i(this);
            Function0 b5 = this.f18842a.b();
            if (b5 != null) {
                b5.invoke();
            }
            this.f18842a.k(null);
        }
    }

    /* synthetic */ class j extends G7.k implements Function0 {
        j(Object obj) {
            super(0, obj, y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void c() {
            ((y) ((G7.d) this).receiver).p();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    /* synthetic */ class k extends G7.k implements Function0 {
        k(Object obj) {
            super(0, obj, y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void c() {
            ((y) ((G7.d) this).receiver).p();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    public y(Runnable runnable, V.a aVar) {
        this.f18819a = runnable;
        this.f18820b = aVar;
        this.f18821c = new kotlin.collections.i();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33) {
            this.f18823e = i5 >= 34 ? g.f18833a.a(new a(), new b(), new c(), new d()) : f.f18832a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void j() {
        w wVar;
        w wVar2 = this.f18822d;
        if (wVar2 == null) {
            kotlin.collections.i iVar = this.f18821c;
            ListIterator listIterator = iVar.listIterator(iVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    wVar = 0;
                    break;
                } else {
                    wVar = listIterator.previous();
                    if (((w) wVar).g()) {
                        break;
                    }
                }
            }
            wVar2 = wVar;
        }
        this.f18822d = null;
        if (wVar2 != null) {
            wVar2.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    public final void l(C1490b c1490b) {
        w wVar;
        w wVar2 = this.f18822d;
        if (wVar2 == null) {
            kotlin.collections.i iVar = this.f18821c;
            ListIterator listIterator = iVar.listIterator(iVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    wVar = 0;
                    break;
                } else {
                    wVar = listIterator.previous();
                    if (((w) wVar).g()) {
                        break;
                    }
                }
            }
            wVar2 = wVar;
        }
        if (wVar2 != null) {
            wVar2.e(c1490b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(C1490b c1490b) {
        Object obj;
        kotlin.collections.i iVar = this.f18821c;
        ListIterator listIterator = iVar.listIterator(iVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((w) obj).g()) {
                    break;
                }
            }
        }
        w wVar = (w) obj;
        if (this.f18822d != null) {
            j();
        }
        this.f18822d = wVar;
        if (wVar != null) {
            wVar.f(c1490b);
        }
    }

    private final void o(boolean z5) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f18824f;
        OnBackInvokedCallback onBackInvokedCallback = this.f18823e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z5 && !this.f18825g) {
            f.f18832a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f18825g = true;
        } else {
            if (z5 || !this.f18825g) {
                return;
            }
            f.f18832a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f18825g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z5 = this.f18826h;
        kotlin.collections.i iVar = this.f18821c;
        boolean z6 = false;
        if (!x.a(iVar) || !iVar.isEmpty()) {
            Iterator it = iVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((w) it.next()).g()) {
                    z6 = true;
                    break;
                }
            }
        }
        this.f18826h = z6;
        if (z6 != z5) {
            V.a aVar = this.f18820b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z6));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z6);
            }
        }
    }

    public final void h(androidx.lifecycle.r rVar, w wVar) {
        Intrinsics.checkNotNullParameter(rVar, "owner");
        Intrinsics.checkNotNullParameter(wVar, "onBackPressedCallback");
        AbstractC0515k lifecycle = rVar.getLifecycle();
        if (lifecycle.b() == AbstractC0515k.b.DESTROYED) {
            return;
        }
        wVar.a(new h(this, lifecycle, wVar));
        p();
        wVar.k(new j(this));
    }

    public final InterfaceC1491c i(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "onBackPressedCallback");
        this.f18821c.add(wVar);
        i iVar = new i(this, wVar);
        wVar.a(iVar);
        p();
        wVar.k(new k(this));
        return iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void k() {
        w wVar;
        w wVar2 = this.f18822d;
        if (wVar2 == null) {
            kotlin.collections.i iVar = this.f18821c;
            ListIterator listIterator = iVar.listIterator(iVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    wVar = 0;
                    break;
                } else {
                    wVar = listIterator.previous();
                    if (((w) wVar).g()) {
                        break;
                    }
                }
            }
            wVar2 = wVar;
        }
        this.f18822d = null;
        if (wVar2 != null) {
            wVar2.d();
            return;
        }
        Runnable runnable = this.f18819a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        Intrinsics.checkNotNullParameter(onBackInvokedDispatcher, "invoker");
        this.f18824f = onBackInvokedDispatcher;
        o(this.f18826h);
    }

    public y(Runnable runnable) {
        this(runnable, null);
    }
}
