package a2;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m {

    /* renamed from: g, reason: collision with root package name */
    public static final a f3777g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Long f3778a;

    /* renamed from: b, reason: collision with root package name */
    private Long f3779b;

    /* renamed from: c, reason: collision with root package name */
    private UUID f3780c;

    /* renamed from: d, reason: collision with root package name */
    private int f3781d;

    /* renamed from: e, reason: collision with root package name */
    private Long f3782e;

    /* renamed from: f, reason: collision with root package name */
    private o f3783f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l()).edit();
            edit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            edit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            edit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            edit.remove("com.facebook.appevents.SessionInfo.sessionId");
            edit.apply();
            o.f3787c.a();
        }

        public final m b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l());
            long j5 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j6 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j5 == 0 || j6 == 0 || string == null) {
                return null;
            }
            m mVar = new m(Long.valueOf(j5), Long.valueOf(j6), null, 4, null);
            mVar.f3781d = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            mVar.l(o.f3787c.b());
            mVar.i(Long.valueOf(System.currentTimeMillis()));
            UUID fromString = UUID.fromString(string);
            Intrinsics.checkNotNullExpressionValue(fromString, "fromString(...)");
            mVar.j(fromString);
            return mVar;
        }

        private a() {
        }
    }

    public m(Long l5, Long l6, UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "sessionId");
        this.f3778a = l5;
        this.f3779b = l6;
        this.f3780c = uuid;
    }

    public final Long b() {
        Long l5 = this.f3782e;
        if (l5 == null) {
            return 0L;
        }
        return l5;
    }

    public final int c() {
        return this.f3781d;
    }

    public final UUID d() {
        return this.f3780c;
    }

    public final Long e() {
        return this.f3779b;
    }

    public final long f() {
        Long l5;
        if (this.f3778a == null || (l5 = this.f3779b) == null) {
            return 0L;
        }
        if (l5 != null) {
            return l5.longValue() - this.f3778a.longValue();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final o g() {
        return this.f3783f;
    }

    public final void h() {
        this.f3781d++;
    }

    public final void i(Long l5) {
        this.f3782e = l5;
    }

    public final void j(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<set-?>");
        this.f3780c = uuid;
    }

    public final void k(Long l5) {
        this.f3779b = l5;
    }

    public final void l(o oVar) {
        this.f3783f = oVar;
    }

    public final void m() {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l()).edit();
        Long l5 = this.f3778a;
        edit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l5 != null ? l5.longValue() : 0L);
        Long l6 = this.f3779b;
        edit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l6 != null ? l6.longValue() : 0L);
        edit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f3781d);
        edit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f3780c.toString());
        edit.apply();
        o oVar = this.f3783f;
        if (oVar == null || oVar == null) {
            return;
        }
        oVar.a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ m(java.lang.Long r1, java.lang.Long r2, java.util.UUID r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
        /*
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto Ld
            java.util.UUID r3 = java.util.UUID.randomUUID()
            java.lang.String r4 = "randomUUID(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        Ld:
            r0.<init>(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.<init>(java.lang.Long, java.lang.Long, java.util.UUID, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
