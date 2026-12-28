package h1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    /* renamed from: b, reason: collision with root package name */
    public static final a f19049b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f19050a;

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(String str) {
            Intrinsics.checkNotNullParameter(str, "emailAddress");
            return new b(str);
        }

        public final c b(String str) {
            Intrinsics.checkNotNullParameter(str, "mobileNumber");
            return new C0220c(str);
        }

        public final c c(String str) {
            Intrinsics.checkNotNullParameter(str, "mobileNumber");
            return new d(str);
        }

        private a() {
        }
    }

    @Metadata
    public static final class b extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "emailAddress");
        }
    }

    @Metadata
    /* renamed from: h1.c$c, reason: collision with other inner class name */
    public static final class C0220c extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0220c(@NotNull String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "mobileNumber");
        }
    }

    @Metadata
    public static final class d extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "mobileNum");
        }
    }

    public /* synthetic */ c(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static final c a(String str) {
        return f19049b.a(str);
    }

    public static final c c(String str) {
        return f19049b.b(str);
    }

    public static final c d(String str) {
        return f19049b.c(str);
    }

    public final String b() {
        return this.f19050a;
    }

    private c(String str) {
        this.f19050a = str;
    }
}
