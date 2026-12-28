package m0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f21858a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f21859b;

    /* renamed from: c, reason: collision with root package name */
    private f.AbstractC0103f f21860c;

    /* renamed from: d, reason: collision with root package name */
    private int f21861d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f21862e = 0;

    /* renamed from: f, reason: collision with root package name */
    private boolean f21863f = true;

    private static class a extends f.AbstractC0103f {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f21864a;

        a(EditText editText) {
            this.f21864a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.AbstractC0103f
        public void b() {
            super.b();
            g.b((EditText) this.f21864a.get(), 1);
        }
    }

    g(EditText editText, boolean z5) {
        this.f21858a = editText;
        this.f21859b = z5;
    }

    private f.AbstractC0103f a() {
        if (this.f21860c == null) {
            this.f21860c = new a(this.f21858a);
        }
        return this.f21860c;
    }

    static void b(EditText editText, int i5) {
        if (i5 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.f.c().p(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f21863f) {
            return (this.f21859b || androidx.emoji2.text.f.i()) ? false : true;
        }
        return true;
    }

    public void c(boolean z5) {
        if (this.f21863f != z5) {
            if (this.f21860c != null) {
                androidx.emoji2.text.f.c().u(this.f21860c);
            }
            this.f21863f = z5;
            if (z5) {
                b(this.f21858a, androidx.emoji2.text.f.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        if (this.f21858a.isInEditMode() || d() || i6 > i7 || !(charSequence instanceof Spannable)) {
            return;
        }
        int e5 = androidx.emoji2.text.f.c().e();
        if (e5 != 0) {
            if (e5 == 1) {
                androidx.emoji2.text.f.c().s((Spannable) charSequence, i5, i5 + i7, this.f21861d, this.f21862e);
                return;
            } else if (e5 != 3) {
                return;
            }
        }
        androidx.emoji2.text.f.c().t(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
    }
}
