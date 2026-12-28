package n2;

import java.util.EnumSet;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O {

    /* renamed from: b, reason: collision with root package name */
    public static final a f22439b;

    /* renamed from: c, reason: collision with root package name */
    private static final EnumSet f22440c;

    /* renamed from: d, reason: collision with root package name */
    public static final O f22441d = new O("None", 0, 0);

    /* renamed from: e, reason: collision with root package name */
    public static final O f22442e = new O("Enabled", 1, 1);

    /* renamed from: f, reason: collision with root package name */
    public static final O f22443f = new O("RequireConfirm", 2, 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ O[] f22444g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ y7.a f22445h;

    /* renamed from: a, reason: collision with root package name */
    private final long f22446a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumSet a(long j5) {
            EnumSet noneOf = EnumSet.noneOf(O.class);
            Iterator it = O.f22440c.iterator();
            while (it.hasNext()) {
                O o5 = (O) it.next();
                if ((o5.c() & j5) != 0) {
                    noneOf.add(o5);
                }
            }
            Intrinsics.c(noneOf);
            return noneOf;
        }

        private a() {
        }
    }

    static {
        O[] a5 = a();
        f22444g = a5;
        f22445h = y7.b.a(a5);
        f22439b = new a(null);
        EnumSet allOf = EnumSet.allOf(O.class);
        Intrinsics.checkNotNullExpressionValue(allOf, "allOf(...)");
        f22440c = allOf;
    }

    private O(String str, int i5, long j5) {
        this.f22446a = j5;
    }

    private static final /* synthetic */ O[] a() {
        return new O[]{f22441d, f22442e, f22443f};
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) f22444g.clone();
    }

    public final long c() {
        return this.f22446a;
    }
}
