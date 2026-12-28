package com.vk.id;

@kotlin.Metadata
@x7.InterfaceC3464f(c = "com.vk.id.VKID$refreshToken$5", f = "VKID.kt", l = {}, m = "invokeSuspend")
/* loaded from: /home/user/ff_apk/classes3.dex */
final class VKID$refreshToken$5 extends x7.l implements kotlin.jvm.functions.Function2<java.lang.Throwable, v7.InterfaceC3351c<? super kotlin.Unit>, java.lang.Object> {
    int label;

    VKID$refreshToken$5(v7.InterfaceC3351c<? super com.vk.id.VKID$refreshToken$5> interfaceC3351c) {
        super(2, interfaceC3351c);
    }

    @Override // x7.AbstractC3459a
    public final v7.InterfaceC3351c<kotlin.Unit> create(java.lang.Object obj, v7.InterfaceC3351c<?> interfaceC3351c) {
        return new com.vk.id.VKID$refreshToken$5(interfaceC3351c);
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
        w7.b.e();
        if (this.label != 0) {
            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s7.AbstractC3244q.b(obj);
        return kotlin.Unit.f27331a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Throwable th, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        return ((com.vk.id.VKID$refreshToken$5) create(th, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
    }
}
