package com.vk.id.vksdksupport;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class WithVKIDTokenKt$withVKIDToken$2 extends M6.a {
    final /* synthetic */ kotlin.jvm.functions.Function0<com.vk.id.refresh.VKIDRefreshTokenParams> $refreshTokenParamsProvider;
    final /* synthetic */ M6.a $this_withVKIDToken;

    WithVKIDTokenKt$withVKIDToken$2(M6.a aVar, kotlin.jvm.functions.Function0<com.vk.id.refresh.VKIDRefreshTokenParams> function0) {
        this.$this_withVKIDToken = aVar;
        this.$refreshTokenParamsProvider = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object onExecute$lambda$0(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        throw it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r14v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v4, types: [T, java.lang.Object] */
    public final T onExecuteInternal(H6.p pVar) {
        try {
            com.vk.id.AccessToken accessToken = com.vk.id.VKID.Companion.getInstance().getAccessToken();
            if (accessToken == null) {
                throw new com.vk.id.vksdksupport.VKIDNotAuthorizedException();
            }
            saveToken(accessToken);
            return this.$this_withVKIDToken.execute(pVar);
        } catch (K6.g e9) {
            if (e9.j() != 5) {
                throw e9;
            }
            java.util.concurrent.LinkedBlockingQueue linkedBlockingQueue = new java.util.concurrent.LinkedBlockingQueue(1);
            O7.AbstractC0532i.d(O7.I.a(O7.X.b()), null, null, new com.vk.id.vksdksupport.WithVKIDTokenKt$withVKIDToken$2$onExecuteInternal$1(this.$refreshTokenParamsProvider, this, linkedBlockingQueue, this.$this_withVKIDToken, pVar, null), 3, null);
            java.lang.Object take = linkedBlockingQueue.take();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(take, "take(...)");
            ?? i9 = ((s7.C3243p) take).i();
            s7.AbstractC3244q.b(i9);
            return i9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveToken(com.vk.id.AccessToken accessToken) {
        H6.i.t(new com.vk.dto.common.id.UserId(accessToken.getUserID()), accessToken.getToken(), null, (int) ((java.lang.System.currentTimeMillis() - accessToken.getExpireTime()) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF), java.lang.System.currentTimeMillis());
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    @Override // M6.a
    protected T onExecute(final H6.p manager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        return com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: k7.b
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                java.lang.Object onExecute$lambda$0;
                onExecute$lambda$0 = com.vk.id.vksdksupport.WithVKIDTokenKt$withVKIDToken$2.onExecute$lambda$0((java.lang.Throwable) obj);
                return onExecute$lambda$0;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: k7.c
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                java.lang.Object onExecuteInternal;
                onExecuteInternal = com.vk.id.vksdksupport.WithVKIDTokenKt$withVKIDToken$2.this.onExecuteInternal(manager);
                return onExecuteInternal;
            }
        });
    }
}
