package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c;
import androidx.fragment.app.FragmentManager;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.common.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0825o extends DialogInterfaceOnCancelListenerC0499c {

    /* renamed from: W1, reason: collision with root package name */
    private Dialog f12974W1;

    /* renamed from: X1, reason: collision with root package name */
    private DialogInterface.OnCancelListener f12975X1;

    /* renamed from: Y1, reason: collision with root package name */
    private Dialog f12976Y1;

    public static C0825o Y1(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C0825o c0825o = new C0825o();
        Dialog dialog2 = (Dialog) AbstractC2546k.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        c0825o.f12974W1 = dialog2;
        if (onCancelListener != null) {
            c0825o.f12975X1 = onCancelListener;
        }
        return c0825o;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c
    public Dialog Q1(Bundle bundle) {
        Dialog dialog = this.f12974W1;
        if (dialog != null) {
            return dialog;
        }
        V1(false);
        if (this.f12976Y1 == null) {
            this.f12976Y1 = new AlertDialog.Builder((Context) AbstractC2546k.l(u())).create();
        }
        return this.f12976Y1;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c
    public void X1(FragmentManager fragmentManager, String str) {
        super.X1(fragmentManager, str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f12975X1;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
