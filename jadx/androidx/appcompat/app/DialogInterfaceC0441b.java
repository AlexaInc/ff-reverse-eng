package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import com.appff.haptic.base.Utils;
import n.AbstractC2186a;

/* renamed from: androidx.appcompat.app.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DialogInterfaceC0441b extends w implements DialogInterface {

    /* renamed from: f, reason: collision with root package name */
    final AlertController f4333f;

    /* renamed from: androidx.appcompat.app.b$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final AlertController.f f4334a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4335b;

        public a(Context context) {
            this(context, DialogInterfaceC0441b.m(context, 0));
        }

        public DialogInterfaceC0441b a() {
            DialogInterfaceC0441b dialogInterfaceC0441b = new DialogInterfaceC0441b(this.f4334a.f4135a, this.f4335b);
            this.f4334a.a(dialogInterfaceC0441b.f4333f);
            dialogInterfaceC0441b.setCancelable(this.f4334a.f4152r);
            if (this.f4334a.f4152r) {
                dialogInterfaceC0441b.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0441b.setOnCancelListener(this.f4334a.f4153s);
            dialogInterfaceC0441b.setOnDismissListener(this.f4334a.f4154t);
            DialogInterface.OnKeyListener onKeyListener = this.f4334a.f4155u;
            if (onKeyListener != null) {
                dialogInterfaceC0441b.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0441b;
        }

        public Context b() {
            return this.f4334a.f4135a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f4334a;
            fVar.f4157w = listAdapter;
            fVar.f4158x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f4334a.f4141g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f4334a.f4138d = drawable;
            return this;
        }

        public a f(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f4334a;
            fVar.f4156v = charSequenceArr;
            fVar.f4158x = onClickListener;
            return this;
        }

        public a g(int i5) {
            AlertController.f fVar = this.f4334a;
            fVar.f4142h = fVar.f4135a.getText(i5);
            return this;
        }

        public a h(int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f4334a;
            fVar.f4146l = fVar.f4135a.getText(i5);
            this.f4334a.f4148n = onClickListener;
            return this;
        }

        public a i(DialogInterface.OnDismissListener onDismissListener) {
            this.f4334a.f4154t = onDismissListener;
            return this;
        }

        public a j(DialogInterface.OnKeyListener onKeyListener) {
            this.f4334a.f4155u = onKeyListener;
            return this;
        }

        public a k(int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f4334a;
            fVar.f4143i = fVar.f4135a.getText(i5);
            this.f4334a.f4145k = onClickListener;
            return this;
        }

        public a l(ListAdapter listAdapter, int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f4334a;
            fVar.f4157w = listAdapter;
            fVar.f4158x = onClickListener;
            fVar.f4128I = i5;
            fVar.f4127H = true;
            return this;
        }

        public a m(CharSequence charSequence) {
            this.f4334a.f4140f = charSequence;
            return this;
        }

        public DialogInterfaceC0441b n() {
            DialogInterfaceC0441b a5 = a();
            a5.show();
            return a5;
        }

        public a(Context context, int i5) {
            this.f4334a = new AlertController.f(new ContextThemeWrapper(context, DialogInterfaceC0441b.m(context, i5)));
            this.f4335b = i5;
        }
    }

    protected DialogInterfaceC0441b(Context context, int i5) {
        super(context, m(context, i5));
        this.f4333f = new AlertController(getContext(), this, getWindow());
    }

    static int m(Context context, int i5) {
        if (((i5 >>> 24) & Utils.MAX_STRENGTH_VALUE) >= 1) {
            return i5;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC2186a.f21929l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView l() {
        return this.f4333f.d();
    }

    @Override // androidx.appcompat.app.w, g.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f4333f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i5, KeyEvent keyEvent) {
        if (this.f4333f.g(i5, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i5, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i5, KeyEvent keyEvent) {
        if (this.f4333f.h(i5, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i5, keyEvent);
    }

    @Override // androidx.appcompat.app.w, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f4333f.q(charSequence);
    }
}
