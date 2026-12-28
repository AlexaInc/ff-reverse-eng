package x3;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.tasks.TaskCompletionSource;
import z3.AbstractC2546k;

/* renamed from: x3.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2489p {

    /* renamed from: a, reason: collision with root package name */
    private final Feature[] f23990a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f23991b;

    /* renamed from: c, reason: collision with root package name */
    private final int f23992c;

    /* renamed from: x3.p$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private InterfaceC2485l f23993a;

        /* renamed from: c, reason: collision with root package name */
        private Feature[] f23995c;

        /* renamed from: b, reason: collision with root package name */
        private boolean f23994b = true;

        /* renamed from: d, reason: collision with root package name */
        private int f23996d = 0;

        /* synthetic */ a(V v5) {
        }

        public AbstractC2489p a() {
            AbstractC2546k.b(this.f23993a != null, "execute parameter required");
            return new C2473U(this, this.f23995c, this.f23994b, this.f23996d);
        }

        public a b(InterfaceC2485l interfaceC2485l) {
            this.f23993a = interfaceC2485l;
            return this;
        }

        public a c(boolean z5) {
            this.f23994b = z5;
            return this;
        }

        public a d(Feature... featureArr) {
            this.f23995c = featureArr;
            return this;
        }

        public a e(int i5) {
            this.f23996d = i5;
            return this;
        }
    }

    protected AbstractC2489p(Feature[] featureArr, boolean z5, int i5) {
        this.f23990a = featureArr;
        boolean z6 = false;
        if (featureArr != null && z5) {
            z6 = true;
        }
        this.f23991b = z6;
        this.f23992c = i5;
    }

    public static a a() {
        return new a(null);
    }

    protected abstract void b(a.b bVar, TaskCompletionSource taskCompletionSource);

    public boolean c() {
        return this.f23991b;
    }

    public final int d() {
        return this.f23992c;
    }

    public final Feature[] e() {
        return this.f23990a;
    }
}
