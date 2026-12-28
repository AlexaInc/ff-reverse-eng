package W0;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3220a;

    /* renamed from: b, reason: collision with root package name */
    private final h f3221b;

    /* renamed from: c, reason: collision with root package name */
    private final c f3222c;

    /* renamed from: d, reason: collision with root package name */
    private final h f3223d;

    /* renamed from: e, reason: collision with root package name */
    private final h f3224e;

    public o(Context context, a1.c cVar, h hVar, c cVar2, h hVar2, h hVar3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "taskExecutor");
        Intrinsics.checkNotNullParameter(hVar, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(cVar2, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(hVar2, "networkStateTracker");
        Intrinsics.checkNotNullParameter(hVar3, "storageNotLowTracker");
        this.f3220a = context;
        this.f3221b = hVar;
        this.f3222c = cVar2;
        this.f3223d = hVar2;
        this.f3224e = hVar3;
    }

    public final h a() {
        return this.f3221b;
    }

    public final c b() {
        return this.f3222c;
    }

    public final Context c() {
        return this.f3220a;
    }

    public final h d() {
        return this.f3223d;
    }

    public final h e() {
        return this.f3224e;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ o(android.content.Context r8, a1.c r9, W0.h r10, W0.c r11, W0.h r12, W0.h r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r7 = this;
            r0 = r14 & 4
            java.lang.String r1 = "context.applicationContext"
            if (r0 == 0) goto L14
            W0.a r0 = new W0.a
            android.content.Context r3 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            r0.<init>(r3, r9)
            r3 = r0
            goto L15
        L14:
            r3 = r10
        L15:
            r0 = r14 & 8
            if (r0 == 0) goto L27
            W0.c r0 = new W0.c
            android.content.Context r4 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            r0.<init>(r4, r9)
            r4 = r0
            goto L28
        L27:
            r4 = r11
        L28:
            r0 = r14 & 16
            if (r0 == 0) goto L39
            android.content.Context r0 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            W0.h r0 = W0.k.a(r0, r9)
            r5 = r0
            goto L3a
        L39:
            r5 = r12
        L3a:
            r0 = r14 & 32
            if (r0 == 0) goto L4f
            W0.m r0 = new W0.m
            android.content.Context r6 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            r0.<init>(r6, r9)
            r6 = r0
            r1 = r8
            r2 = r9
            r0 = r7
            goto L53
        L4f:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
        L53:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.o.<init>(android.content.Context, a1.c, W0.h, W0.c, W0.h, W0.h, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
