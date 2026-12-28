package androidx.core.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class k implements W.H {
    private static java.lang.CharSequence b(android.content.Context context, android.content.ClipData.Item item, int i9) {
        if ((i9 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        java.lang.CharSequence coerceToText = item.coerceToText(context);
        return coerceToText instanceof android.text.Spanned ? coerceToText.toString() : coerceToText;
    }

    private static void c(android.text.Editable editable, java.lang.CharSequence charSequence) {
        int selectionStart = android.text.Selection.getSelectionStart(editable);
        int selectionEnd = android.text.Selection.getSelectionEnd(editable);
        int max = java.lang.Math.max(0, java.lang.Math.min(selectionStart, selectionEnd));
        int max2 = java.lang.Math.max(0, java.lang.Math.max(selectionStart, selectionEnd));
        android.text.Selection.setSelection(editable, max2);
        editable.replace(max, max2, charSequence);
    }

    @Override // W.H
    public W.C0666d a(android.view.View view, W.C0666d c0666d) {
        if (android.util.Log.isLoggable("ReceiveContent", 3)) {
            android.util.Log.d("ReceiveContent", "onReceive: " + c0666d);
        }
        if (c0666d.d() == 2) {
            return c0666d;
        }
        android.content.ClipData b9 = c0666d.b();
        int c9 = c0666d.c();
        android.widget.TextView textView = (android.widget.TextView) view;
        android.text.Editable editable = (android.text.Editable) textView.getText();
        android.content.Context context = textView.getContext();
        boolean z9 = false;
        for (int i9 = 0; i9 < b9.getItemCount(); i9++) {
            java.lang.CharSequence b10 = b(context, b9.getItemAt(i9), c9);
            if (b10 != null) {
                if (z9) {
                    editable.insert(android.text.Selection.getSelectionEnd(editable), "\n");
                    editable.insert(android.text.Selection.getSelectionEnd(editable), b10);
                } else {
                    c(editable, b10);
                    z9 = true;
                }
            }
        }
        return null;
    }
}
