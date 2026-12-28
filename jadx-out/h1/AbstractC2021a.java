package h1;

@kotlin.Metadata
/* renamed from: h1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2021a {

    /* renamed from: b, reason: collision with root package name */
    public static final h1.AbstractC2021a.C0321a f24297b = new h1.AbstractC2021a.C0321a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24298a;

    @kotlin.Metadata
    /* renamed from: h1.a$a, reason: collision with other inner class name */
    public static final class C0321a {
        public /* synthetic */ C0321a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h1.AbstractC2021a.b a(java.lang.String otp) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(otp, "otp");
            return new h1.AbstractC2021a.b(otp);
        }

        public final h1.AbstractC2021a.c b(java.lang.String password) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(password, "password");
            return new h1.AbstractC2021a.c(password);
        }

        private C0321a() {
        }
    }

    @kotlin.Metadata
    /* renamed from: h1.a$b */
    public static final class b extends h1.AbstractC2021a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@org.jetbrains.annotations.NotNull java.lang.String otp) {
            super(otp, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(otp, "otp");
        }
    }

    @kotlin.Metadata
    /* renamed from: h1.a$c */
    public static final class c extends h1.AbstractC2021a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@org.jetbrains.annotations.NotNull java.lang.String secondaryPassword) {
            super(secondaryPassword, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(secondaryPassword, "secondaryPassword");
        }
    }

    public /* synthetic */ AbstractC2021a(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static final h1.AbstractC2021a.b b(java.lang.String str) {
        return f24297b.a(str);
    }

    public static final h1.AbstractC2021a.c c(java.lang.String str) {
        return f24297b.b(str);
    }

    public final java.lang.String a() {
        return this.f24298a;
    }

    private AbstractC2021a(java.lang.String str) {
        this.f24298a = str;
    }
}
