package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0515k;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import o0.C2245c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    private final l f7224a;

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f7225b;

    /* renamed from: d, reason: collision with root package name */
    int f7227d;

    /* renamed from: e, reason: collision with root package name */
    int f7228e;

    /* renamed from: f, reason: collision with root package name */
    int f7229f;

    /* renamed from: g, reason: collision with root package name */
    int f7230g;

    /* renamed from: h, reason: collision with root package name */
    int f7231h;

    /* renamed from: i, reason: collision with root package name */
    boolean f7232i;

    /* renamed from: k, reason: collision with root package name */
    String f7234k;

    /* renamed from: l, reason: collision with root package name */
    int f7235l;

    /* renamed from: m, reason: collision with root package name */
    CharSequence f7236m;

    /* renamed from: n, reason: collision with root package name */
    int f7237n;

    /* renamed from: o, reason: collision with root package name */
    CharSequence f7238o;

    /* renamed from: p, reason: collision with root package name */
    ArrayList f7239p;

    /* renamed from: q, reason: collision with root package name */
    ArrayList f7240q;

    /* renamed from: s, reason: collision with root package name */
    ArrayList f7242s;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f7226c = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    boolean f7233j = true;

    /* renamed from: r, reason: collision with root package name */
    boolean f7241r = false;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        int f7243a;

        /* renamed from: b, reason: collision with root package name */
        Fragment f7244b;

        /* renamed from: c, reason: collision with root package name */
        boolean f7245c;

        /* renamed from: d, reason: collision with root package name */
        int f7246d;

        /* renamed from: e, reason: collision with root package name */
        int f7247e;

        /* renamed from: f, reason: collision with root package name */
        int f7248f;

        /* renamed from: g, reason: collision with root package name */
        int f7249g;

        /* renamed from: h, reason: collision with root package name */
        AbstractC0515k.b f7250h;

        /* renamed from: i, reason: collision with root package name */
        AbstractC0515k.b f7251i;

        a() {
        }

        a(int i5, Fragment fragment) {
            this.f7243a = i5;
            this.f7244b = fragment;
            this.f7245c = false;
            AbstractC0515k.b bVar = AbstractC0515k.b.RESUMED;
            this.f7250h = bVar;
            this.f7251i = bVar;
        }

        a(int i5, Fragment fragment, boolean z5) {
            this.f7243a = i5;
            this.f7244b = fragment;
            this.f7245c = z5;
            AbstractC0515k.b bVar = AbstractC0515k.b.RESUMED;
            this.f7250h = bVar;
            this.f7251i = bVar;
        }
    }

    z(l lVar, ClassLoader classLoader) {
        this.f7224a = lVar;
        this.f7225b = classLoader;
    }

    public z b(int i5, Fragment fragment, String str) {
        l(i5, fragment, str, 1);
        return this;
    }

    z c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.f6952k1 = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public z d(Fragment fragment, String str) {
        l(0, fragment, str, 1);
        return this;
    }

    void e(a aVar) {
        this.f7226c.add(aVar);
        aVar.f7246d = this.f7227d;
        aVar.f7247e = this.f7228e;
        aVar.f7248f = this.f7229f;
        aVar.f7249g = this.f7230g;
    }

    public z f(String str) {
        if (!this.f7233j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f7232i = true;
        this.f7234k = str;
        return this;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public z k() {
        if (this.f7232i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f7233j = false;
        return this;
    }

    void l(int i5, Fragment fragment, String str, int i6) {
        String str2 = fragment.f6963u1;
        if (str2 != null) {
            C2245c.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.f6936c1;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f6936c1 + " now " + str);
            }
            fragment.f6936c1 = str;
        }
        if (i5 != 0) {
            if (i5 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i7 = fragment.f6932a1;
            if (i7 != 0 && i7 != i5) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f6932a1 + " now " + i5);
            }
            fragment.f6932a1 = i5;
            fragment.f6934b1 = i5;
        }
        e(new a(i6, fragment));
    }

    public z m(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public z n(int i5, Fragment fragment) {
        return o(i5, fragment, null);
    }

    public z o(int i5, Fragment fragment, String str) {
        if (i5 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        l(i5, fragment, str, 2);
        return this;
    }

    public z p(boolean z5) {
        this.f7241r = z5;
        return this;
    }
}
