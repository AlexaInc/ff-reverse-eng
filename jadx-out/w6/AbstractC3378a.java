package w6;

/* renamed from: w6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3378a {
    public static final void a(android.widget.EditText editText, kotlin.jvm.functions.Function1 textChangedAction) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(editText, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(textChangedAction, "textChangedAction");
        editText.addTextChangedListener(new w6.AbstractC3378a.C0398a(textChangedAction));
    }

    /* renamed from: w6.a$a, reason: collision with other inner class name */
    public static final class C0398a implements android.text.TextWatcher {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function1 f31958a;

        C0398a(kotlin.jvm.functions.Function1 function1) {
            this.f31958a = function1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(android.text.Editable editable) {
            kotlin.jvm.functions.Function1 function1 = this.f31958a;
            java.lang.String obj = editable != null ? editable.toString() : null;
            if (obj == null) {
                obj = "";
            }
            function1.invoke(obj);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        }
    }
}
