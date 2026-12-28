package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ContentFrameLayout extends android.widget.FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private android.util.TypedValue f7774a;

    /* renamed from: b, reason: collision with root package name */
    private android.util.TypedValue f7775b;

    /* renamed from: c, reason: collision with root package name */
    private android.util.TypedValue f7776c;

    /* renamed from: d, reason: collision with root package name */
    private android.util.TypedValue f7777d;

    /* renamed from: e, reason: collision with root package name */
    private android.util.TypedValue f7778e;

    /* renamed from: f, reason: collision with root package name */
    private android.util.TypedValue f7779f;

    /* renamed from: g, reason: collision with root package name */
    private final android.graphics.Rect f7780g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.appcompat.widget.ContentFrameLayout.a f7781h;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(android.content.Context context) {
        this(context, null);
    }

    public void a(int i9, int i10, int i11, int i12) {
        this.f7780g.set(i9, i10, i11, i12);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public android.util.TypedValue getFixedHeightMajor() {
        if (this.f7778e == null) {
            this.f7778e = new android.util.TypedValue();
        }
        return this.f7778e;
    }

    public android.util.TypedValue getFixedHeightMinor() {
        if (this.f7779f == null) {
            this.f7779f = new android.util.TypedValue();
        }
        return this.f7779f;
    }

    public android.util.TypedValue getFixedWidthMajor() {
        if (this.f7776c == null) {
            this.f7776c = new android.util.TypedValue();
        }
        return this.f7776c;
    }

    public android.util.TypedValue getFixedWidthMinor() {
        if (this.f7777d == null) {
            this.f7777d = new android.util.TypedValue();
        }
        return this.f7777d;
    }

    public android.util.TypedValue getMinWidthMajor() {
        if (this.f7774a == null) {
            this.f7774a = new android.util.TypedValue();
        }
        return this.f7774a;
    }

    public android.util.TypedValue getMinWidthMinor() {
        if (this.f7775b == null) {
            this.f7775b = new android.util.TypedValue();
        }
        return this.f7775b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.appcompat.widget.ContentFrameLayout.a aVar = this.f7781h;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.ContentFrameLayout.a aVar = this.f7781h;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(androidx.appcompat.widget.ContentFrameLayout.a aVar) {
        this.f7781h = aVar;
    }

    public ContentFrameLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f7780g = new android.graphics.Rect();
    }
}
