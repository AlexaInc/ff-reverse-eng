package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
final class AppCompatTextClassifierHelper {

    /* renamed from: a, reason: collision with root package name */
    private android.widget.TextView f7742a;

    /* renamed from: b, reason: collision with root package name */
    private android.view.textclassifier.TextClassifier f7743b;

    private static final class a {
        @androidx.annotation.NonNull
        static android.view.textclassifier.TextClassifier a(@androidx.annotation.NonNull android.widget.TextView textView) {
            android.view.textclassifier.TextClassificationManager textClassificationManager = (android.view.textclassifier.TextClassificationManager) textView.getContext().getSystemService(android.view.textclassifier.TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : android.view.textclassifier.TextClassifier.NO_OP;
        }
    }

    AppCompatTextClassifierHelper(android.widget.TextView textView) {
        this.f7742a = (android.widget.TextView) V.g.g(textView);
    }

    public android.view.textclassifier.TextClassifier a() {
        android.view.textclassifier.TextClassifier textClassifier = this.f7743b;
        return textClassifier == null ? androidx.appcompat.widget.AppCompatTextClassifierHelper.a.a(this.f7742a) : textClassifier;
    }

    public void b(android.view.textclassifier.TextClassifier textClassifier) {
        this.f7743b = textClassifier;
    }
}
