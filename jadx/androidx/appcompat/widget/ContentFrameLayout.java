package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private TypedValue f4831a;

    /* renamed from: b, reason: collision with root package name */
    private TypedValue f4832b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f4833c;

    /* renamed from: d, reason: collision with root package name */
    private TypedValue f4834d;

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f4835e;

    /* renamed from: f, reason: collision with root package name */
    private TypedValue f4836f;

    /* renamed from: g, reason: collision with root package name */
    private final Rect f4837g;

    /* renamed from: h, reason: collision with root package name */
    private a f4838h;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void a(int i5, int i6, int i7, int i8) {
        this.f4837g.set(i5, i6, i7, i8);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f4835e == null) {
            this.f4835e = new TypedValue();
        }
        return this.f4835e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f4836f == null) {
            this.f4836f = new TypedValue();
        }
        return this.f4836f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f4833c == null) {
            this.f4833c = new TypedValue();
        }
        return this.f4833c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f4834d == null) {
            this.f4834d = new TypedValue();
        }
        return this.f4834d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f4831a == null) {
            this.f4831a = new TypedValue();
        }
        return this.f4831a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f4832b == null) {
            this.f4832b = new TypedValue();
        }
        return this.f4832b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f4838h;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f4838h;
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

    public void setAttachListener(a aVar) {
        this.f4838h = aVar;
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f4837g = new Rect();
    }
}
