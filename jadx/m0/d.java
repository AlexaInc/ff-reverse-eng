package m0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f21847a;

    /* renamed from: b, reason: collision with root package name */
    private f.AbstractC0103f f21848b;

    private static class a extends f.AbstractC0103f {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f21849a;

        /* renamed from: b, reason: collision with root package name */
        private final Reference f21850b;

        a(TextView textView, d dVar) {
            this.f21849a = new WeakReference(textView);
            this.f21850b = new WeakReference(dVar);
        }

        private boolean c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.f.AbstractC0103f
        public void b() {
            CharSequence text;
            CharSequence p5;
            super.b();
            TextView textView = (TextView) this.f21849a.get();
            if (c(textView, (InputFilter) this.f21850b.get()) && textView.isAttachedToWindow() && text != (p5 = androidx.emoji2.text.f.c().p((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(p5);
                int selectionEnd = Selection.getSelectionEnd(p5);
                textView.setText(p5);
                if (p5 instanceof Spannable) {
                    d.b((Spannable) p5, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(TextView textView) {
        this.f21847a = textView;
    }

    private f.AbstractC0103f a() {
        if (this.f21848b == null) {
            this.f21848b = new a(this.f21847a, this);
        }
        return this.f21848b;
    }

    static void b(Spannable spannable, int i5, int i6) {
        if (i5 >= 0 && i6 >= 0) {
            Selection.setSelection(spannable, i5, i6);
        } else if (i5 >= 0) {
            Selection.setSelection(spannable, i5);
        } else if (i6 >= 0) {
            Selection.setSelection(spannable, i6);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i5, int i6, Spanned spanned, int i7, int i8) {
        if (this.f21847a.isInEditMode()) {
            return charSequence;
        }
        int e5 = androidx.emoji2.text.f.c().e();
        if (e5 != 0) {
            if (e5 == 1) {
                if (i8 == 0 && i7 == 0 && spanned.length() == 0 && charSequence == this.f21847a.getText()) {
                    return charSequence;
                }
                if (charSequence == null) {
                    return charSequence;
                }
                if (i5 != 0 || i6 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i5, i6);
                }
                return androidx.emoji2.text.f.c().q(charSequence, 0, charSequence.length());
            }
            if (e5 != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.f.c().t(a());
        return charSequence;
    }
}
