package androidx.core.widget;

import W.C0358d;
import W.H;
import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k implements H {
    private static CharSequence b(Context context, ClipData.Item item, int i5) {
        if ((i5 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence coerceToText = item.coerceToText(context);
        return coerceToText instanceof Spanned ? coerceToText.toString() : coerceToText;
    }

    private static void c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int max = Math.max(0, Math.min(selectionStart, selectionEnd));
        int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, max2);
        editable.replace(max, max2, charSequence);
    }

    @Override // W.H
    public C0358d a(View view, C0358d c0358d) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c0358d);
        }
        if (c0358d.d() == 2) {
            return c0358d;
        }
        ClipData b5 = c0358d.b();
        int c5 = c0358d.c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z5 = false;
        for (int i5 = 0; i5 < b5.getItemCount(); i5++) {
            CharSequence b6 = b(context, b5.getItemAt(i5), c5);
            if (b6 != null) {
                if (z5) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), b6);
                } else {
                    c(editable, b6);
                    z5 = true;
                }
            }
        }
        return null;
    }
}
