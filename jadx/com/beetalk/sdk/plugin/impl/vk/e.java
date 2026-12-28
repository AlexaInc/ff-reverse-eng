package com.beetalk.sdk.plugin.impl.vk;

import android.app.FragmentManager;
import com.beetalk.sdk.vk.VkShareDialogParam;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    VkShareDialogParam f10567a;

    /* renamed from: b, reason: collision with root package name */
    a f10568b;

    public interface a {
        void a();

        void b(com.garena.pay.android.l lVar);

        void c(int i5);
    }

    public void a(VkShareDialogParam vkShareDialogParam) {
        this.f10567a = vkShareDialogParam;
    }

    public e b(a aVar) {
        this.f10568b = aVar;
        return this;
    }

    public void c(FragmentManager fragmentManager, String str) {
        new d().a(this).show(fragmentManager, str);
    }
}
