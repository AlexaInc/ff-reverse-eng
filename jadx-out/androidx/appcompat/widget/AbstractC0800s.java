package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC0800s {

    /* renamed from: androidx.appcompat.widget.s$a */
    private static final class a {
        static boolean a(@androidx.annotation.NonNull android.view.DragEvent dragEvent, @androidx.annotation.NonNull android.widget.TextView textView, @androidx.annotation.NonNull android.app.Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                android.text.Selection.setSelection((android.text.Spannable) textView.getText(), offsetForPosition);
                W.X.e0(textView, new W.C0666d.a(dragEvent.getClipData(), 3).a());
                textView.endBatchEdit();
                return true;
            } catch (java.lang.Throwable th) {
                textView.endBatchEdit();
                throw th;
            }
        }

        static boolean b(@androidx.annotation.NonNull android.view.DragEvent dragEvent, @androidx.annotation.NonNull android.view.View view, @androidx.annotation.NonNull android.app.Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            W.X.e0(view, new W.C0666d.a(dragEvent.getClipData(), 3).a());
            return true;
        }
    }

    static boolean a(android.view.View view, android.view.DragEvent dragEvent) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 < 31 && i9 >= 24 && dragEvent.getLocalState() == null && W.X.F(view) != null) {
            android.app.Activity c9 = c(view);
            if (c9 == null) {
                android.util.Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof android.widget.TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof android.widget.TextView ? androidx.appcompat.widget.AbstractC0800s.a.a(dragEvent, (android.widget.TextView) view, c9) : androidx.appcompat.widget.AbstractC0800s.a.b(dragEvent, view, c9);
            }
        }
        return false;
    }

    static boolean b(android.widget.TextView textView, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 31 || W.X.F(textView) == null || !(i9 == 16908322 || i9 == 16908337)) {
            return false;
        }
        android.content.ClipboardManager clipboardManager = (android.content.ClipboardManager) textView.getContext().getSystemService("clipboard");
        android.content.ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            W.X.e0(textView, new W.C0666d.a(primaryClip, 1).c(i9 != 16908322 ? 1 : 0).a());
        }
        return true;
    }

    static android.app.Activity c(android.view.View view) {
        for (android.content.Context context = view.getContext(); context instanceof android.content.ContextWrapper; context = ((android.content.ContextWrapper) context).getBaseContext()) {
            if (context instanceof android.app.Activity) {
                return (android.app.Activity) context;
            }
        }
        return null;
    }
}
