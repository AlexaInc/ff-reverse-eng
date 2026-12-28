package com.vk.id.analytics.stat;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class StatTracker implements com.vk.id.analytics.VKIDAnalytics.Tracker {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.analytics.stat.StatTracker.Companion Companion = new com.vk.id.analytics.stat.StatTracker.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final java.util.concurrent.LinkedBlockingQueue<org.json.JSONObject> anonymousBatchEvents;

    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i api;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String clientId;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String clientSecret;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.analytics.stat.EventCounter eventCounter;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;

    @org.jetbrains.annotations.NotNull
    private final java.util.concurrent.LinkedBlockingQueue<org.json.JSONObject> personalizedBatchEvents;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.analytics.stat.AnalyticsStorage storage;

    @org.jetbrains.annotations.NotNull
    private final O7.H trackerScope;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public StatTracker(@org.jetbrains.annotations.NotNull java.lang.String clientId, @org.jetbrains.annotations.NotNull java.lang.String clientSecret, @org.jetbrains.annotations.NotNull s7.InterfaceC3236i api, @org.jetbrains.annotations.NotNull O7.E dispatcher, @org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientId, "clientId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(api, "api");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.api = api;
        this.storage = new com.vk.id.analytics.stat.AnalyticsStorage(context);
        this.trackerScope = O7.I.a(dispatcher.h(O7.M0.b(null, 1, null)));
        com.vk.id.logger.InternalVKIDLog internalVKIDLog = com.vk.id.logger.InternalVKIDLog.INSTANCE;
        java.lang.String simpleName = com.vk.id.analytics.stat.StatTracker.class.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logger = internalVKIDLog.createLoggerForTag(simpleName);
        this.anonymousBatchEvents = new java.util.concurrent.LinkedBlockingQueue<>();
        this.personalizedBatchEvents = new java.util.concurrent.LinkedBlockingQueue<>();
        this.eventCounter = new com.vk.id.analytics.stat.EventCounter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendEvents(java.lang.String r12, java.util.concurrent.LinkedBlockingQueue<org.json.JSONObject> r13, F7.q r14, v7.InterfaceC3351c<? super kotlin.Unit> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.vk.id.analytics.stat.StatTracker$sendEvents$1
            if (r0 == 0) goto L13
            r0 = r15
            com.vk.id.analytics.stat.StatTracker$sendEvents$1 r0 = (com.vk.id.analytics.stat.StatTracker$sendEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.analytics.stat.StatTracker$sendEvents$1 r0 = new com.vk.id.analytics.stat.StatTracker$sendEvents$1
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r12 = r0.L$0
            com.vk.id.analytics.stat.StatTracker r12 = (com.vk.id.analytics.stat.StatTracker) r12
            s7.AbstractC3244q.b(r15)
            s7.p r15 = (s7.C3243p) r15
            java.lang.Object r13 = r15.i()
            goto L71
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3b:
            s7.AbstractC3244q.b(r15)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r13.drainTo(r15)
            boolean r13 = r15.isEmpty()
            if (r13 != 0) goto La3
            org.json.JSONArray r9 = new org.json.JSONArray
            r9.<init>(r15)
            java.lang.String r6 = r11.clientId
            java.lang.String r7 = r11.clientSecret
            com.vk.id.analytics.stat.AnalyticsStorage r13 = r11.storage
            java.lang.String r10 = r13.getExternalDeviceId()
            java.lang.String r8 = "2.7.1"
            r5 = r12
            r4 = r14
            java.lang.Object r12 = r4.invoke(r5, r6, r7, r8, r9, r10)
            com.vk.id.network.InternalVKIDCall r12 = (com.vk.id.network.InternalVKIDCall) r12
            r0.L$0 = r11
            r0.label = r3
            java.lang.Object r13 = r12.mo5executeIoAF18A(r0)
            if (r13 != r1) goto L70
            return r1
        L70:
            r12 = r11
        L71:
            boolean r14 = s7.C3243p.f(r13)
            r15 = 0
            if (r14 == 0) goto L79
            r13 = r15
        L79:
            com.vk.id.network.http.HttpResponse r13 = (com.vk.id.network.http.HttpResponse) r13
            if (r13 == 0) goto L82
            java.lang.String r13 = r13.getBody()
            goto L83
        L82:
            r13 = r15
        L83:
            if (r13 == 0) goto La3
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch: org.json.JSONException -> L9e
            r14.<init>(r13)     // Catch: org.json.JSONException -> L9e
            java.lang.String r0 = "error"
            boolean r14 = r14.has(r0)     // Catch: org.json.JSONException -> L9e
            if (r14 == 0) goto L98
            com.vk.id.logger.InternalVKIDLogger r14 = r12.logger     // Catch: org.json.JSONException -> L9e
            r14.error(r13, r15)     // Catch: org.json.JSONException -> L9e
            goto La3
        L98:
            com.vk.id.logger.InternalVKIDLogger r14 = r12.logger     // Catch: org.json.JSONException -> L9e
            r14.debug(r13)     // Catch: org.json.JSONException -> L9e
            goto La3
        L9e:
            com.vk.id.logger.InternalVKIDLogger r12 = r12.logger
            r12.debug(r13)
        La3:
            kotlin.Unit r12 = kotlin.Unit.f27331a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.analytics.stat.StatTracker.sendEvents(java.lang.String, java.util.concurrent.LinkedBlockingQueue, F7.q, v7.c):java.lang.Object");
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof com.vk.id.analytics.stat.StatTracker) && kotlin.jvm.internal.Intrinsics.a(this.clientSecret, ((com.vk.id.analytics.stat.StatTracker) obj).clientSecret);
    }

    public int hashCode() {
        return this.clientSecret.hashCode();
    }

    @Override // com.vk.id.analytics.VKIDAnalytics.Tracker
    public void trackEvent(java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.EventParam... params) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        O7.AbstractC0532i.d(O7.I.a(O7.X.b()), null, null, new com.vk.id.analytics.stat.StatTracker$trackEvent$1(name, params, this, str, null), 3, null);
    }
}
