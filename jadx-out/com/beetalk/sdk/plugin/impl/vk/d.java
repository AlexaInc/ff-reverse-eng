package com.beetalk.sdk.plugin.impl.vk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d extends android.app.DialogFragment implements com.beetalk.sdk.plugin.impl.vk.f.d {

    /* renamed from: a, reason: collision with root package name */
    private final com.beetalk.sdk.plugin.impl.vk.f f13649a = new com.beetalk.sdk.plugin.impl.vk.f(this);

    public interface a extends com.beetalk.sdk.plugin.impl.vk.e.a {
    }

    com.beetalk.sdk.plugin.impl.vk.d a(com.beetalk.sdk.plugin.impl.vk.e eVar) {
        this.f13649a.i(eVar.f13650a);
        this.f13649a.k(eVar.f13651b);
        return this;
    }

    @Override // android.app.DialogFragment
    public void dismiss() {
        if (getFragmentManager() != null) {
            super.dismiss();
        }
    }

    @Override // android.app.DialogFragment, com.beetalk.sdk.plugin.impl.vk.f.d
    public void dismissAllowingStateLoss() {
        if (getFragmentManager() != null) {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(android.content.DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f13649a.f();
    }

    @Override // android.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle bundle) {
        android.app.Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.requestWindowFeature(1);
        android.view.Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        onCreateDialog.setCanceledOnTouchOutside(false);
        return onCreateDialog;
    }

    @Override // android.app.Fragment
    public android.view.View onCreateView(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        return this.f13649a.g(layoutInflater, viewGroup, bundle);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        this.f13649a.f();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f13649a.h(bundle);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        android.view.Window window = getDialog().getWindow();
        if (window != null) {
            window.setLayout(com.beetalk.sdk.exts.f.a(358), -2);
        }
    }
}
