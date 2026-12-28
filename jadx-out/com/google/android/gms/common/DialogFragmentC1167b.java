package com.google.android.gms.common;

/* renamed from: com.google.android.gms.common.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class DialogFragmentC1167b extends android.app.DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    private android.app.Dialog f15839a;

    /* renamed from: b, reason: collision with root package name */
    private android.content.DialogInterface.OnCancelListener f15840b;

    /* renamed from: c, reason: collision with root package name */
    private android.app.Dialog f15841c;

    public static com.google.android.gms.common.DialogFragmentC1167b a(android.app.Dialog dialog, android.content.DialogInterface.OnCancelListener onCancelListener) {
        com.google.android.gms.common.DialogFragmentC1167b dialogFragmentC1167b = new com.google.android.gms.common.DialogFragmentC1167b();
        android.app.Dialog dialog2 = (android.app.Dialog) z3.AbstractC3519k.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC1167b.f15839a = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC1167b.f15840b = onCancelListener;
        }
        return dialogFragmentC1167b;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(android.content.DialogInterface dialogInterface) {
        android.content.DialogInterface.OnCancelListener onCancelListener = this.f15840b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle bundle) {
        android.app.Dialog dialog = this.f15839a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f15841c == null) {
            this.f15841c = new android.app.AlertDialog.Builder((android.content.Context) z3.AbstractC3519k.l(getActivity())).create();
        }
        return this.f15841c;
    }

    @Override // android.app.DialogFragment
    public void show(android.app.FragmentManager fragmentManager, java.lang.String str) {
        super.show(fragmentManager, str);
    }
}
