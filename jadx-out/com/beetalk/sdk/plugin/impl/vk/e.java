package com.beetalk.sdk.plugin.impl.vk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    com.beetalk.sdk.vk.VkShareDialogParam f13650a;

    /* renamed from: b, reason: collision with root package name */
    com.beetalk.sdk.plugin.impl.vk.e.a f13651b;

    public interface a {
        void a();

        void b(com.garena.pay.android.l lVar);

        void c(int i9);
    }

    public void a(com.beetalk.sdk.vk.VkShareDialogParam vkShareDialogParam) {
        this.f13650a = vkShareDialogParam;
    }

    public com.beetalk.sdk.plugin.impl.vk.e b(com.beetalk.sdk.plugin.impl.vk.e.a aVar) {
        this.f13651b = aVar;
        return this;
    }

    public void c(android.app.FragmentManager fragmentManager, java.lang.String str) {
        new com.beetalk.sdk.plugin.impl.vk.d().a(this).show(fragmentManager, str);
    }
}
