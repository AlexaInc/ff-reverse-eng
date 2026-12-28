package org.chromium.support_lib_boundary;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface WebViewBuilderBoundaryInterface {

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Baseline {
        public static final int DEFAULT = 0;
    }

    public static class Config implements java.util.function.Consumer<java.util.function.BiConsumer<java.lang.Integer, java.lang.Object>> {
        public int baseline = 0;

        /* renamed from: a, reason: collision with root package name */
        java.util.List f30018a = new java.util.ArrayList();

        /* renamed from: b, reason: collision with root package name */
        java.util.List f30019b = new java.util.ArrayList();

        /* renamed from: c, reason: collision with root package name */
        java.util.List f30020c = new java.util.ArrayList();

        public void addJavascriptInterface(java.lang.Object obj, java.lang.String str, java.util.List<java.lang.String> list) {
            this.f30018a.add(obj);
            this.f30019b.add(str);
            this.f30020c.add(list);
        }

        public /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
            return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
        }

        @Override // java.util.function.Consumer
        public void accept(java.util.function.BiConsumer<java.lang.Integer, java.lang.Object> biConsumer) {
            biConsumer.accept(0, java.lang.Integer.valueOf(this.baseline));
            biConsumer.accept(1, new java.lang.Object[]{this.f30018a, this.f30019b, this.f30020c});
        }
    }

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ConfigField {
        public static final int BASELINE = 0;
        public static final int JAVASCRIPT_INTERFACE = 1;
    }

    android.webkit.WebView build(android.content.Context context, java.util.function.Consumer<java.util.function.BiConsumer<java.lang.Integer, java.lang.Object>> consumer);
}
