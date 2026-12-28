package com.vk.id.tracking.core;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface PerformanceTracker {
    void endTracking(@org.jetbrains.annotations.NotNull java.lang.String str);

    java.lang.Object runTrackingSuspend(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super v7.InterfaceC3351c<? super kotlin.Unit>, ? extends java.lang.Object> function1, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c);

    void startTracking(@org.jetbrains.annotations.NotNull java.lang.String str);
}
