package com.vk.id.tracking.tracer;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class TrackingDeps {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.tracking.core.AnalyticsTracking analyticsTracking;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.tracking.core.CrashReporter crashReporter;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.tracking.core.PerformanceTracker performanceTracker;

    public TrackingDeps(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull java.lang.String clientId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientId, "clientId");
        this.crashReporter = new com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1();
        this.performanceTracker = new com.vk.id.tracking.core.PerformanceTracker() { // from class: com.vk.id.tracking.tracer.TrackingDeps$performanceTracker$1
            @Override // com.vk.id.tracking.core.PerformanceTracker
            public void endTracking(java.lang.String key) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            }

            @Override // com.vk.id.tracking.core.PerformanceTracker
            public java.lang.Object runTrackingSuspend(java.lang.String str, kotlin.jvm.functions.Function1<? super v7.InterfaceC3351c<? super kotlin.Unit>, ? extends java.lang.Object> function1, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
                java.lang.Object invoke = function1.invoke(interfaceC3351c);
                return invoke == w7.b.e() ? invoke : kotlin.Unit.f27331a;
            }

            @Override // com.vk.id.tracking.core.PerformanceTracker
            public void startTracking(java.lang.String key) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            }
        };
        this.analyticsTracking = new com.vk.id.tracking.core.AnalyticsTracking() { // from class: com.vk.id.tracking.tracer.TrackingDeps$analyticsTracking$1
            @Override // com.vk.id.tracking.core.AnalyticsTracking
            public void log(java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            }
        };
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.tracking.core.AnalyticsTracking getAnalyticsTracking() {
        return this.analyticsTracking;
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.tracking.core.CrashReporter getCrashReporter() {
        return this.crashReporter;
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.tracking.core.PerformanceTracker getPerformanceTracker() {
        return this.performanceTracker;
    }
}
