package n2;

import R1.InterfaceC0330e;
import android.content.Intent;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2218e implements InterfaceC0330e {

    /* renamed from: b, reason: collision with root package name */
    public static final b f22518b = new b(null);

    /* renamed from: c, reason: collision with root package name */
    private static final Map f22519c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Map f22520a = new HashMap();

    /* renamed from: n2.e$a */
    public interface a {
        boolean a(int i5, Intent intent);
    }

    /* renamed from: n2.e$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final synchronized a b(int i5) {
            return (a) C2218e.f22519c.get(Integer.valueOf(i5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(int i5, int i6, Intent intent) {
            a b5 = b(i5);
            if (b5 != null) {
                return b5.a(i6, intent);
            }
            return false;
        }

        public final synchronized void c(int i5, a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "callback");
            if (C2218e.f22519c.containsKey(Integer.valueOf(i5))) {
                return;
            }
            C2218e.f22519c.put(Integer.valueOf(i5), aVar);
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: n2.e$c */
    public static final class c {

        /* renamed from: W0, reason: collision with root package name */
        private static final /* synthetic */ y7.a f22521W0;

        /* renamed from: Z, reason: collision with root package name */
        private static final /* synthetic */ c[] f22524Z;

        /* renamed from: a, reason: collision with root package name */
        private final int f22540a;

        /* renamed from: b, reason: collision with root package name */
        public static final c f22525b = new c("Login", 0, 0);

        /* renamed from: c, reason: collision with root package name */
        public static final c f22526c = new c("Share", 1, 1);

        /* renamed from: d, reason: collision with root package name */
        public static final c f22527d = new c("Message", 2, 2);

        /* renamed from: e, reason: collision with root package name */
        public static final c f22528e = new c("Like", 3, 3);

        /* renamed from: f, reason: collision with root package name */
        public static final c f22529f = new c("GameRequest", 4, 4);

        /* renamed from: g, reason: collision with root package name */
        public static final c f22530g = new c("AppGroupCreate", 5, 5);

        /* renamed from: h, reason: collision with root package name */
        public static final c f22531h = new c("AppGroupJoin", 6, 6);

        /* renamed from: i, reason: collision with root package name */
        public static final c f22532i = new c("AppInvite", 7, 7);

        /* renamed from: j, reason: collision with root package name */
        public static final c f22533j = new c("DeviceShare", 8, 8);

        /* renamed from: k, reason: collision with root package name */
        public static final c f22534k = new c("GamingFriendFinder", 9, 9);

        /* renamed from: l, reason: collision with root package name */
        public static final c f22535l = new c("GamingGroupIntegration", 10, 10);

        /* renamed from: v, reason: collision with root package name */
        public static final c f22536v = new c("Referral", 11, 11);

        /* renamed from: w, reason: collision with root package name */
        public static final c f22537w = new c("GamingContextCreate", 12, 12);

        /* renamed from: x, reason: collision with root package name */
        public static final c f22538x = new c("GamingContextSwitch", 13, 13);

        /* renamed from: y, reason: collision with root package name */
        public static final c f22539y = new c("GamingContextChoose", 14, 14);

        /* renamed from: X, reason: collision with root package name */
        public static final c f22522X = new c("TournamentShareDialog", 15, 15);

        /* renamed from: Y, reason: collision with root package name */
        public static final c f22523Y = new c("TournamentJoinDialog", 16, 16);

        static {
            c[] a5 = a();
            f22524Z = a5;
            f22521W0 = y7.b.a(a5);
        }

        private c(String str, int i5, int i6) {
            this.f22540a = i6;
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f22525b, f22526c, f22527d, f22528e, f22529f, f22530g, f22531h, f22532i, f22533j, f22534k, f22535l, f22536v, f22537w, f22538x, f22539y, f22522X, f22523Y};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f22524Z.clone();
        }

        public final int b() {
            return com.facebook.e.q() + this.f22540a;
        }
    }

    @Override // R1.InterfaceC0330e
    public boolean a(int i5, int i6, Intent intent) {
        a aVar = (a) this.f22520a.get(Integer.valueOf(i5));
        return aVar != null ? aVar.a(i6, intent) : f22518b.d(i5, i6, intent);
    }

    public final void c(int i5, a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "callback");
        this.f22520a.put(Integer.valueOf(i5), aVar);
    }
}
