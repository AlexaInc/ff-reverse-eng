package O0;

import android.os.Build;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements O0.h {

    /* renamed from: c, reason: collision with root package name */
    private static final Set f1692c = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    private final String f1693a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1694b;

    /* renamed from: O0.a$a, reason: collision with other inner class name */
    private static class C0034a {

        /* renamed from: a, reason: collision with root package name */
        static final Set f1695a = new HashSet(Arrays.asList(n.d().a()));
    }

    public static class b extends a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 23;
        }
    }

    public static class c extends a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 24;
        }
    }

    public static class d extends a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return false;
        }
    }

    public static class e extends a {
        e(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    public static class f extends a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    public static class g extends a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    public static class h extends a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    public static class i extends a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(String str, String str2) {
        this.f1693a = str;
        this.f1694b = str2;
        f1692c.add(this);
    }

    public static Set d() {
        return DesugarCollections.unmodifiableSet(f1692c);
    }

    @Override // O0.h
    public String a() {
        return this.f1693a;
    }

    public abstract boolean b();

    public boolean c() {
        return r8.a.b(C0034a.f1695a, this.f1694b);
    }

    @Override // O0.h
    public boolean isSupported() {
        return b() || c();
    }
}
