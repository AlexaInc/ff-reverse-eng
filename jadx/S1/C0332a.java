package S1;

import com.facebook.AccessToken;
import java.io.ObjectStreamException;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;

/* renamed from: S1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0332a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final C0046a f2393c = new C0046a(null);
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private final String f2394a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2395b;

    /* renamed from: S1.a$a, reason: collision with other inner class name */
    public static final class C0046a {
        public /* synthetic */ C0046a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0046a() {
        }
    }

    /* renamed from: S1.a$b */
    public static final class b implements Serializable {

        /* renamed from: c, reason: collision with root package name */
        public static final C0047a f2396c = new C0047a(null);
        private static final long serialVersionUID = -2488473066578201069L;

        /* renamed from: a, reason: collision with root package name */
        private final String f2397a;

        /* renamed from: b, reason: collision with root package name */
        private final String f2398b;

        /* renamed from: S1.a$b$a, reason: collision with other inner class name */
        public static final class C0047a {
            public /* synthetic */ C0047a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0047a() {
            }
        }

        public b(String str, String str2) {
            Intrinsics.checkNotNullParameter(str2, "appId");
            this.f2397a = str;
            this.f2398b = str2;
        }

        private final Object readResolve() throws ObjectStreamException {
            return new C0332a(this.f2397a, this.f2398b);
        }
    }

    public C0332a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "applicationId");
        this.f2394a = str2;
        this.f2395b = W.d0(str) ? null : str;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new b(this.f2395b, this.f2394a);
    }

    public final String a() {
        return this.f2395b;
    }

    public final String b() {
        return this.f2394a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0332a)) {
            return false;
        }
        C0332a c0332a = (C0332a) obj;
        return W.e(c0332a.f2395b, this.f2395b) && W.e(c0332a.f2394a, this.f2394a);
    }

    public int hashCode() {
        String str = this.f2395b;
        return (str != null ? str.hashCode() : 0) ^ this.f2394a.hashCode();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0332a(AccessToken accessToken) {
        this(accessToken.z(), com.facebook.e.m());
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
    }
}
