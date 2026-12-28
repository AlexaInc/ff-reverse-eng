package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.common.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DialogFragmentC0807b extends DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    private Dialog f12756a;

    /* renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f12757b;

    /* renamed from: c, reason: collision with root package name */
    private Dialog f12758c;

    public static DialogFragmentC0807b a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC0807b dialogFragmentC0807b = new DialogFragmentC0807b();
        Dialog dialog2 = (Dialog) AbstractC2546k.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC0807b.f12756a = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC0807b.f12757b = onCancelListener;
        }
        return dialogFragmentC0807b;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f12757b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f12756a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f12758c == null) {
            this.f12758c = new AlertDialog.Builder((Context) AbstractC2546k.l(getActivity())).create();
        }
        return this.f12758c;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
