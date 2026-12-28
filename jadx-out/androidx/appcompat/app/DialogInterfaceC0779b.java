package androidx.appcompat.app;

/* renamed from: androidx.appcompat.app.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class DialogInterfaceC0779b extends androidx.appcompat.app.w implements android.content.DialogInterface {

    /* renamed from: f, reason: collision with root package name */
    final androidx.appcompat.app.AlertController f7276f;

    /* renamed from: androidx.appcompat.app.b$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.appcompat.app.AlertController.f f7277a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7278b;

        public a(android.content.Context context) {
            this(context, androidx.appcompat.app.DialogInterfaceC0779b.m(context, 0));
        }

        public androidx.appcompat.app.DialogInterfaceC0779b a() {
            androidx.appcompat.app.DialogInterfaceC0779b dialogInterfaceC0779b = new androidx.appcompat.app.DialogInterfaceC0779b(this.f7277a.f7078a, this.f7278b);
            this.f7277a.a(dialogInterfaceC0779b.f7276f);
            dialogInterfaceC0779b.setCancelable(this.f7277a.f7095r);
            if (this.f7277a.f7095r) {
                dialogInterfaceC0779b.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0779b.setOnCancelListener(this.f7277a.f7096s);
            dialogInterfaceC0779b.setOnDismissListener(this.f7277a.f7097t);
            android.content.DialogInterface.OnKeyListener onKeyListener = this.f7277a.f7098u;
            if (onKeyListener != null) {
                dialogInterfaceC0779b.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0779b;
        }

        public android.content.Context b() {
            return this.f7277a.f7078a;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a c(android.widget.ListAdapter listAdapter, android.content.DialogInterface.OnClickListener onClickListener) {
            androidx.appcompat.app.AlertController.f fVar = this.f7277a;
            fVar.f7100w = listAdapter;
            fVar.f7101x = onClickListener;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a d(android.view.View view) {
            this.f7277a.f7084g = view;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a e(android.graphics.drawable.Drawable drawable) {
            this.f7277a.f7081d = drawable;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a f(java.lang.CharSequence[] charSequenceArr, android.content.DialogInterface.OnClickListener onClickListener) {
            androidx.appcompat.app.AlertController.f fVar = this.f7277a;
            fVar.f7099v = charSequenceArr;
            fVar.f7101x = onClickListener;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a g(int i9) {
            androidx.appcompat.app.AlertController.f fVar = this.f7277a;
            fVar.f7085h = fVar.f7078a.getText(i9);
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a h(int i9, android.content.DialogInterface.OnClickListener onClickListener) {
            androidx.appcompat.app.AlertController.f fVar = this.f7277a;
            fVar.f7089l = fVar.f7078a.getText(i9);
            this.f7277a.f7091n = onClickListener;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a i(android.content.DialogInterface.OnDismissListener onDismissListener) {
            this.f7277a.f7097t = onDismissListener;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a j(android.content.DialogInterface.OnKeyListener onKeyListener) {
            this.f7277a.f7098u = onKeyListener;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a k(int i9, android.content.DialogInterface.OnClickListener onClickListener) {
            androidx.appcompat.app.AlertController.f fVar = this.f7277a;
            fVar.f7086i = fVar.f7078a.getText(i9);
            this.f7277a.f7088k = onClickListener;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a l(android.widget.ListAdapter listAdapter, int i9, android.content.DialogInterface.OnClickListener onClickListener) {
            androidx.appcompat.app.AlertController.f fVar = this.f7277a;
            fVar.f7100w = listAdapter;
            fVar.f7101x = onClickListener;
            fVar.f7071I = i9;
            fVar.f7070H = true;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b.a m(java.lang.CharSequence charSequence) {
            this.f7277a.f7083f = charSequence;
            return this;
        }

        public androidx.appcompat.app.DialogInterfaceC0779b n() {
            androidx.appcompat.app.DialogInterfaceC0779b a9 = a();
            a9.show();
            return a9;
        }

        public a(android.content.Context context, int i9) {
            this.f7277a = new androidx.appcompat.app.AlertController.f(new android.view.ContextThemeWrapper(context, androidx.appcompat.app.DialogInterfaceC0779b.m(context, i9)));
            this.f7278b = i9;
        }
    }

    protected DialogInterfaceC0779b(android.content.Context context, int i9) {
        super(context, m(context, i9));
        this.f7276f = new androidx.appcompat.app.AlertController(getContext(), this, getWindow());
    }

    static int m(android.content.Context context, int i9) {
        if (((i9 >>> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) >= 1) {
            return i9;
        }
        android.util.TypedValue typedValue = new android.util.TypedValue();
        context.getTheme().resolveAttribute(n.AbstractC2960a.f28937l, typedValue, true);
        return typedValue.resourceId;
    }

    public android.widget.ListView l() {
        return this.f7276f.d();
    }

    @Override // androidx.appcompat.app.w, g.r, android.app.Dialog
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        this.f7276f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, android.view.KeyEvent keyEvent) {
        if (this.f7276f.g(i9, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i9, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i9, android.view.KeyEvent keyEvent) {
        if (this.f7276f.h(i9, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i9, keyEvent);
    }

    @Override // androidx.appcompat.app.w, android.app.Dialog
    public void setTitle(java.lang.CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f7276f.q(charSequence);
    }
}
