package com.vk.id.network.groupsubscription;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDGroupSubscriptionApi {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.groupsubscription.InternalVKIDGroupSubscriptionApi.Companion Companion = new com.vk.id.network.groupsubscription.InternalVKIDGroupSubscriptionApi.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.http.HttpClient client;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InternalVKIDGroupSubscriptionApi(@org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpClient client) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }
}
