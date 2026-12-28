package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class ViewStubCompat extends android.view.View {

    /* renamed from: a, reason: collision with root package name */
    private int f8119a;

    /* renamed from: b, reason: collision with root package name */
    private int f8120b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.ref.WeakReference f8121c;

    /* renamed from: d, reason: collision with root package name */
    private android.view.LayoutInflater f8122d;

    public interface a {
    }

    public ViewStubCompat(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public android.view.View a() {
        android.view.ViewParent parent = getParent();
        if (!(parent instanceof android.view.ViewGroup)) {
            throw new java.lang.IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f8119a == 0) {
            throw new java.lang.IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) parent;
        android.view.LayoutInflater layoutInflater = this.f8122d;
        if (layoutInflater == null) {
            layoutInflater = android.view.LayoutInflater.from(getContext());
        }
        android.view.View inflate = layoutInflater.inflate(this.f8119a, viewGroup, false);
        int i9 = this.f8120b;
        if (i9 != -1) {
            inflate.setId(i9);
        }
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(inflate, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(inflate, indexOfChild);
        }
        this.f8121c = new java.lang.ref.WeakReference(inflate);
        return inflate;
    }

    @Override // android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(android.graphics.Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f8120b;
    }

    public android.view.LayoutInflater getLayoutInflater() {
        return this.f8122d;
    }

    public int getLayoutResource() {
        return this.f8119a;
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i9) {
        this.f8120b = i9;
    }

    public void setLayoutInflater(android.view.LayoutInflater layoutInflater) {
        this.f8122d = layoutInflater;
    }

    public void setLayoutResource(int i9) {
        this.f8119a = i9;
    }

    public void setOnInflateListener(androidx.appcompat.widget.ViewStubCompat.a aVar) {
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        java.lang.ref.WeakReference weakReference = this.f8121c;
        if (weakReference != null) {
            android.view.View view = (android.view.View) weakReference.get();
            if (view == null) {
                throw new java.lang.IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i9);
            return;
        }
        super.setVisibility(i9);
        if (i9 == 0 || i9 == 4) {
            a();
        }
    }

    public ViewStubCompat(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8119a = 0;
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f29183Q3, i9, 0);
        this.f8120b = obtainStyledAttributes.getResourceId(n.j.f29198T3, -1);
        this.f8119a = obtainStyledAttributes.getResourceId(n.j.f29193S3, 0);
        setId(obtainStyledAttributes.getResourceId(n.j.f29188R3, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
