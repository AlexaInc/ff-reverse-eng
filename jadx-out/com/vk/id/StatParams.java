package com.vk.id;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class StatParams {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String flowSource;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String sessionId;

    public StatParams(@org.jetbrains.annotations.NotNull java.lang.String flowSource, @org.jetbrains.annotations.NotNull java.lang.String sessionId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(flowSource, "flowSource");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.flowSource = flowSource;
        this.sessionId = sessionId;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.StatParams)) {
            return false;
        }
        com.vk.id.StatParams statParams = (com.vk.id.StatParams) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.flowSource, statParams.flowSource) && kotlin.jvm.internal.Intrinsics.a(this.sessionId, statParams.sessionId);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getFlowSource() {
        return this.flowSource;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return (this.flowSource.hashCode() * 31) + this.sessionId.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "StatParams(flowSource=" + this.flowSource + ", sessionId=" + this.sessionId + ")";
    }
}
