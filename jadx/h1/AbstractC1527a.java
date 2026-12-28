package h1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: h1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1527a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0219a f19040b = new C0219a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f19041a;

    @Metadata
    /* renamed from: h1.a$a, reason: collision with other inner class name */
    public static final class C0219a {
        public /* synthetic */ C0219a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(String str) {
            Intrinsics.checkNotNullParameter(str, "otp");
            return new b(str);
        }

        public final c b(String str) {
            Intrinsics.checkNotNullParameter(str, "password");
            return new c(str);
        }

        private C0219a() {
        }
    }

    @Metadata
    /* renamed from: h1.a$b */
    public static final class b extends AbstractC1527a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "otp");
        }
    }

    @Metadata
    /* renamed from: h1.a$c */
    public static final class c extends AbstractC1527a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "secondaryPassword");
        }
    }

    public /* synthetic */ AbstractC1527a(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static final b b(String str) {
        return f19040b.a(str);
    }

    public static final c c(String str) {
        return f19040b.b(str);
    }

    public final String a() {
        return this.f19041a;
    }

    private AbstractC1527a(String str) {
        this.f19041a = str;
    }
}
