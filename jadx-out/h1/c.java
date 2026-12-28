package h1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: b, reason: collision with root package name */
    public static final h1.c.a f24306b = new h1.c.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24307a;

    @kotlin.Metadata
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h1.c a(java.lang.String emailAddress) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
            return new h1.c.b(emailAddress);
        }

        public final h1.c b(java.lang.String mobileNumber) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
            return new h1.c.C0322c(mobileNumber);
        }

        public final h1.c c(java.lang.String mobileNumber) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
            return new h1.c.d(mobileNumber);
        }

        private a() {
        }
    }

    @kotlin.Metadata
    public static final class b extends h1.c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@org.jetbrains.annotations.NotNull java.lang.String emailAddress) {
            super(emailAddress, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
        }
    }

    @kotlin.Metadata
    /* renamed from: h1.c$c, reason: collision with other inner class name */
    public static final class C0322c extends h1.c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0322c(@org.jetbrains.annotations.NotNull java.lang.String mobileNumber) {
            super(mobileNumber, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        }
    }

    @kotlin.Metadata
    public static final class d extends h1.c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@org.jetbrains.annotations.NotNull java.lang.String mobileNum) {
            super(mobileNum, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mobileNum, "mobileNum");
        }
    }

    public /* synthetic */ c(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static final h1.c a(java.lang.String str) {
        return f24306b.a(str);
    }

    public static final h1.c c(java.lang.String str) {
        return f24306b.b(str);
    }

    public static final h1.c d(java.lang.String str) {
        return f24306b.c(str);
    }

    public final java.lang.String b() {
        return this.f24307a;
    }

    private c(java.lang.String str) {
        this.f24307a = str;
    }
}
