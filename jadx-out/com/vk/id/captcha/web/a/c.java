package com.vk.id.captcha.web.a;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c extends android.app.DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    private android.widget.ImageView f23120a;

    /* renamed from: b, reason: collision with root package name */
    private android.widget.ImageView f23121b;

    /* renamed from: c, reason: collision with root package name */
    private android.widget.Button f23122c;

    /* renamed from: d, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private com.vk.id.captcha.web.a.a f23123d = com.vk.id.captcha.web.a.a.b.INSTANCE;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(com.vk.id.captcha.web.a.c cVar, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cVar, "");
        cVar.f23123d = com.vk.id.captcha.web.a.a.c.INSTANCE;
        cVar.a();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        a();
    }

    @Override // android.app.DialogFragment
    @org.jetbrains.annotations.NotNull
    public final android.app.Dialog onCreateDialog(android.os.Bundle bundle) {
        android.app.Activity activity = getActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(activity, "");
        return new com.vk.id.captcha.web.a.b(activity);
    }

    @Override // android.app.Fragment
    public final android.view.View onCreateView(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        android.view.Window window;
        android.view.View inflate = layoutInflater != null ? layoutInflater.inflate(com.vk.id.captcha.R$layout.vk_captcha_no_internet_fragment, (android.view.ViewGroup) null) : null;
        this.f23120a = inflate != null ? (android.widget.ImageView) inflate.findViewById(com.vk.id.captcha.R$id.vkid_logo) : null;
        this.f23121b = inflate != null ? (android.widget.ImageView) inflate.findViewById(com.vk.id.captcha.R$id.antenna) : null;
        this.f23122c = inflate != null ? (android.widget.Button) inflate.findViewById(com.vk.id.captcha.R$id.retry_btn) : null;
        android.widget.ImageView imageView = this.f23120a;
        if (imageView != null) {
            imageView.setImageResource(com.vk.id.captcha.R$drawable.logo_vkid);
        }
        android.widget.ImageView imageView2 = this.f23121b;
        if (imageView2 != null) {
            imageView2.setImageResource(com.vk.id.captcha.R$drawable.antenna);
        }
        android.app.Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.widget.Button button = this.f23122c;
        if (button != null) {
            button.setOnClickListener(new android.view.View.OnClickListener() { // from class: Z6.b
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.vk.id.captcha.web.a.c.a(com.vk.id.captcha.web.a.c.this, view);
                }
            });
        }
        return inflate;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onStart() {
        android.view.Window window;
        android.view.Window window2;
        super.onStart();
        android.app.Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout(-1, -2);
        }
        android.app.Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setGravity(80);
    }

    @Override // android.app.DialogFragment
    public final void show(android.app.FragmentManager fragmentManager, java.lang.String str) {
        if (fragmentManager != null) {
            fragmentManager.executePendingTransactions();
        }
        if ((fragmentManager != null ? fragmentManager.findFragmentByTag(str) : null) != null) {
            return;
        }
        super.show(fragmentManager, str);
    }

    private final void b() {
        getActivity().finish();
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            getActivity().overrideActivityTransition(1, com.vk.id.captcha.R$anim.fade_in, com.vk.id.captcha.R$anim.fade_out);
        } else {
            getActivity().overridePendingTransition(com.vk.id.captcha.R$anim.fade_in, com.vk.id.captcha.R$anim.fade_out);
        }
    }

    private final void a() {
        com.vk.id.captcha.web.a.a aVar = this.f23123d;
        com.vk.id.captcha.web.a.a.C0291a c0291a = com.vk.id.captcha.web.a.a.C0291a.INSTANCE;
        if (kotlin.jvm.internal.Intrinsics.a(aVar, c0291a)) {
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.a(aVar, com.vk.id.captcha.web.a.a.c.INSTANCE)) {
            b();
            this.f23123d = c0291a;
            com.vk.id.captcha.api.VKCaptcha.INSTANCE.closeCaptcha$captcha_release(com.vk.id.captcha.a.c.INSTANCE);
        } else {
            b();
            com.vk.id.captcha.api.VKCaptcha.INSTANCE.closeCaptcha$captcha_release(com.vk.id.captcha.a.C0283a.INSTANCE);
        }
    }
}
