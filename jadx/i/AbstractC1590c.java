package i;

import G7.n;
import M7.i;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.InterfaceC0519o;
import androidx.lifecycle.r;
import j.AbstractC1600a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1590c {

    /* renamed from: h, reason: collision with root package name */
    private static final b f19238h = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f19239a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f19240b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map f19241c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private final List f19242d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final transient Map f19243e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    private final Map f19244f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f19245g = new Bundle();

    /* renamed from: i.c$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final InterfaceC1588a f19246a;

        /* renamed from: b, reason: collision with root package name */
        private final AbstractC1600a f19247b;

        public a(InterfaceC1588a interfaceC1588a, AbstractC1600a abstractC1600a) {
            Intrinsics.checkNotNullParameter(interfaceC1588a, "callback");
            Intrinsics.checkNotNullParameter(abstractC1600a, "contract");
            this.f19246a = interfaceC1588a;
            this.f19247b = abstractC1600a;
        }

        public final InterfaceC1588a a() {
            return this.f19246a;
        }

        public final AbstractC1600a b() {
            return this.f19247b;
        }
    }

    /* renamed from: i.c$b */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* renamed from: i.c$c, reason: collision with other inner class name */
    private static final class C0221c {

        /* renamed from: a, reason: collision with root package name */
        private final AbstractC0515k f19248a;

        /* renamed from: b, reason: collision with root package name */
        private final List f19249b;

        public C0221c(AbstractC0515k abstractC0515k) {
            Intrinsics.checkNotNullParameter(abstractC0515k, "lifecycle");
            this.f19248a = abstractC0515k;
            this.f19249b = new ArrayList();
        }

        public final void a(InterfaceC0519o interfaceC0519o) {
            Intrinsics.checkNotNullParameter(interfaceC0519o, "observer");
            this.f19248a.a(interfaceC0519o);
            this.f19249b.add(interfaceC0519o);
        }

        public final void b() {
            Iterator it = this.f19249b.iterator();
            while (it.hasNext()) {
                this.f19248a.d((InterfaceC0519o) it.next());
            }
            this.f19249b.clear();
        }
    }

    /* renamed from: i.c$d */
    static final class d extends n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final d f19250b = new d();

        d() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(kotlin.random.c.a.d(2147418112) + 65536);
        }
    }

    /* renamed from: i.c$e */
    public static final class e extends ActivityResultLauncher {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19252b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC1600a f19253c;

        e(String str, AbstractC1600a abstractC1600a) {
            this.f19252b = str;
            this.f19253c = abstractC1600a;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void b(Object obj, androidx.core.app.c cVar) {
            Object obj2 = AbstractC1590c.this.f19240b.get(this.f19252b);
            AbstractC1600a abstractC1600a = this.f19253c;
            if (obj2 != null) {
                int intValue = ((Number) obj2).intValue();
                AbstractC1590c.this.f19242d.add(this.f19252b);
                try {
                    AbstractC1590c.this.i(intValue, this.f19253c, obj, cVar);
                    return;
                } catch (Exception e5) {
                    AbstractC1590c.this.f19242d.remove(this.f19252b);
                    throw e5;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC1600a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void c() {
            AbstractC1590c.this.p(this.f19252b);
        }
    }

    /* renamed from: i.c$f */
    public static final class f extends ActivityResultLauncher {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19255b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC1600a f19256c;

        f(String str, AbstractC1600a abstractC1600a) {
            this.f19255b = str;
            this.f19256c = abstractC1600a;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void b(Object obj, androidx.core.app.c cVar) {
            Object obj2 = AbstractC1590c.this.f19240b.get(this.f19255b);
            AbstractC1600a abstractC1600a = this.f19256c;
            if (obj2 != null) {
                int intValue = ((Number) obj2).intValue();
                AbstractC1590c.this.f19242d.add(this.f19255b);
                try {
                    AbstractC1590c.this.i(intValue, this.f19256c, obj, cVar);
                    return;
                } catch (Exception e5) {
                    AbstractC1590c.this.f19242d.remove(this.f19255b);
                    throw e5;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC1600a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void c() {
            AbstractC1590c.this.p(this.f19255b);
        }
    }

    private final void d(int i5, String str) {
        this.f19239a.put(Integer.valueOf(i5), str);
        this.f19240b.put(str, Integer.valueOf(i5));
    }

    private final void g(String str, int i5, Intent intent, a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f19242d.contains(str)) {
            this.f19244f.remove(str);
            this.f19245g.putParcelable(str, new ActivityResult(i5, intent));
        } else {
            aVar.a().a(aVar.b().c(i5, intent));
            this.f19242d.remove(str);
        }
    }

    private final int h() {
        for (Number number : i.g(d.f19250b)) {
            if (!this.f19239a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(AbstractC1590c abstractC1590c, String str, InterfaceC1588a interfaceC1588a, AbstractC1600a abstractC1600a, r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(abstractC1590c, "this$0");
        Intrinsics.checkNotNullParameter(str, "$key");
        Intrinsics.checkNotNullParameter(interfaceC1588a, "$callback");
        Intrinsics.checkNotNullParameter(abstractC1600a, "$contract");
        Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (AbstractC0515k.a.ON_START != aVar) {
            if (AbstractC0515k.a.ON_STOP == aVar) {
                abstractC1590c.f19243e.remove(str);
                return;
            } else {
                if (AbstractC0515k.a.ON_DESTROY == aVar) {
                    abstractC1590c.p(str);
                    return;
                }
                return;
            }
        }
        abstractC1590c.f19243e.put(str, new a(interfaceC1588a, abstractC1600a));
        if (abstractC1590c.f19244f.containsKey(str)) {
            Object obj = abstractC1590c.f19244f.get(str);
            abstractC1590c.f19244f.remove(str);
            interfaceC1588a.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) R.b.a(abstractC1590c.f19245g, str, ActivityResult.class);
        if (activityResult != null) {
            abstractC1590c.f19245g.remove(str);
            interfaceC1588a.a(abstractC1600a.c(activityResult.l(), activityResult.i()));
        }
    }

    private final void o(String str) {
        if (((Integer) this.f19240b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i5, int i6, Intent intent) {
        String str = (String) this.f19239a.get(Integer.valueOf(i5));
        if (str == null) {
            return false;
        }
        g(str, i6, intent, (a) this.f19243e.get(str));
        return true;
    }

    public final boolean f(int i5, Object obj) {
        String str = (String) this.f19239a.get(Integer.valueOf(i5));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f19243e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f19245g.remove(str);
            this.f19244f.put(str, obj);
            return true;
        }
        InterfaceC1588a a5 = aVar.a();
        Intrinsics.d(a5, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f19242d.remove(str)) {
            return true;
        }
        a5.a(obj);
        return true;
    }

    public abstract void i(int i5, AbstractC1600a abstractC1600a, Object obj, androidx.core.app.c cVar);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f19242d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f19245g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            String str = stringArrayList.get(i5);
            if (this.f19240b.containsKey(str)) {
                Integer num = (Integer) this.f19240b.remove(str);
                if (!this.f19245g.containsKey(str)) {
                    kotlin.jvm.internal.a.b(this.f19239a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i5);
            Intrinsics.checkNotNullExpressionValue(num2, "rcs[i]");
            int intValue = num2.intValue();
            String str2 = stringArrayList.get(i5);
            Intrinsics.checkNotNullExpressionValue(str2, "keys[i]");
            d(intValue, str2);
        }
    }

    public final void k(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f19240b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f19240b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f19242d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f19245g));
    }

    public final ActivityResultLauncher l(final String str, r rVar, final AbstractC1600a abstractC1600a, final InterfaceC1588a interfaceC1588a) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(rVar, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(abstractC1600a, "contract");
        Intrinsics.checkNotNullParameter(interfaceC1588a, "callback");
        AbstractC0515k lifecycle = rVar.getLifecycle();
        if (lifecycle.b().b(AbstractC0515k.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + rVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(str);
        C0221c c0221c = (C0221c) this.f19241c.get(str);
        if (c0221c == null) {
            c0221c = new C0221c(lifecycle);
        }
        c0221c.a(new InterfaceC0519o() { // from class: i.b
            @Override // androidx.lifecycle.InterfaceC0519o
            public final void d(r rVar2, AbstractC0515k.a aVar) {
                AbstractC1590c.n(AbstractC1590c.this, str, interfaceC1588a, abstractC1600a, rVar2, aVar);
            }
        });
        this.f19241c.put(str, c0221c);
        return new e(str, abstractC1600a);
    }

    public final ActivityResultLauncher m(String str, AbstractC1600a abstractC1600a, InterfaceC1588a interfaceC1588a) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(abstractC1600a, "contract");
        Intrinsics.checkNotNullParameter(interfaceC1588a, "callback");
        o(str);
        this.f19243e.put(str, new a(interfaceC1588a, abstractC1600a));
        if (this.f19244f.containsKey(str)) {
            Object obj = this.f19244f.get(str);
            this.f19244f.remove(str);
            interfaceC1588a.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) R.b.a(this.f19245g, str, ActivityResult.class);
        if (activityResult != null) {
            this.f19245g.remove(str);
            interfaceC1588a.a(abstractC1600a.c(activityResult.l(), activityResult.i()));
        }
        return new f(str, abstractC1600a);
    }

    public final void p(String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "key");
        if (!this.f19242d.contains(str) && (num = (Integer) this.f19240b.remove(str)) != null) {
            this.f19239a.remove(num);
        }
        this.f19243e.remove(str);
        if (this.f19244f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f19244f.get(str));
            this.f19244f.remove(str);
        }
        if (this.f19245g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((ActivityResult) R.b.a(this.f19245g, str, ActivityResult.class)));
            this.f19245g.remove(str);
        }
        C0221c c0221c = (C0221c) this.f19241c.get(str);
        if (c0221c != null) {
            c0221c.b();
            this.f19241c.remove(str);
        }
    }
}
