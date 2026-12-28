package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class N extends android.content.res.Resources {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.res.Resources f7897a;

    public N(android.content.res.Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f7897a = resources;
    }

    final android.graphics.drawable.Drawable a(int i9) {
        return super.getDrawable(i9);
    }

    @Override // android.content.res.Resources
    public android.content.res.XmlResourceParser getAnimation(int i9) {
        return this.f7897a.getAnimation(i9);
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int i9) {
        return this.f7897a.getBoolean(i9);
    }

    @Override // android.content.res.Resources
    public int getColor(int i9) {
        return this.f7897a.getColor(i9);
    }

    @Override // android.content.res.Resources
    public android.content.res.ColorStateList getColorStateList(int i9) {
        return this.f7897a.getColorStateList(i9);
    }

    @Override // android.content.res.Resources
    public android.content.res.Configuration getConfiguration() {
        return this.f7897a.getConfiguration();
    }

    @Override // android.content.res.Resources
    public float getDimension(int i9) {
        return this.f7897a.getDimension(i9);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int i9) {
        return this.f7897a.getDimensionPixelOffset(i9);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int i9) {
        return this.f7897a.getDimensionPixelSize(i9);
    }

    @Override // android.content.res.Resources
    public android.util.DisplayMetrics getDisplayMetrics() {
        return this.f7897a.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public android.graphics.drawable.Drawable getDrawable(int i9, android.content.res.Resources.Theme theme) {
        return L.h.e(this.f7897a, i9, theme);
    }

    @Override // android.content.res.Resources
    public android.graphics.drawable.Drawable getDrawableForDensity(int i9, int i10) {
        return L.h.f(this.f7897a, i9, i10, null);
    }

    @Override // android.content.res.Resources
    public float getFraction(int i9, int i10, int i11) {
        return this.f7897a.getFraction(i9, i10, i11);
    }

    @Override // android.content.res.Resources
    public int getIdentifier(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return this.f7897a.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int i9) {
        return this.f7897a.getIntArray(i9);
    }

    @Override // android.content.res.Resources
    public int getInteger(int i9) {
        return this.f7897a.getInteger(i9);
    }

    @Override // android.content.res.Resources
    public android.content.res.XmlResourceParser getLayout(int i9) {
        return this.f7897a.getLayout(i9);
    }

    @Override // android.content.res.Resources
    public android.graphics.Movie getMovie(int i9) {
        return this.f7897a.getMovie(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.String getQuantityString(int i9, int i10, java.lang.Object... objArr) {
        return this.f7897a.getQuantityString(i9, i10, objArr);
    }

    @Override // android.content.res.Resources
    public java.lang.CharSequence getQuantityText(int i9, int i10) {
        return this.f7897a.getQuantityText(i9, i10);
    }

    @Override // android.content.res.Resources
    public java.lang.String getResourceEntryName(int i9) {
        return this.f7897a.getResourceEntryName(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.String getResourceName(int i9) {
        return this.f7897a.getResourceName(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.String getResourcePackageName(int i9) {
        return this.f7897a.getResourcePackageName(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.String getResourceTypeName(int i9) {
        return this.f7897a.getResourceTypeName(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.String getString(int i9) {
        return this.f7897a.getString(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.String[] getStringArray(int i9) {
        return this.f7897a.getStringArray(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.CharSequence getText(int i9) {
        return this.f7897a.getText(i9);
    }

    @Override // android.content.res.Resources
    public java.lang.CharSequence[] getTextArray(int i9) {
        return this.f7897a.getTextArray(i9);
    }

    @Override // android.content.res.Resources
    public void getValue(int i9, android.util.TypedValue typedValue, boolean z9) {
        this.f7897a.getValue(i9, typedValue, z9);
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int i9, int i10, android.util.TypedValue typedValue, boolean z9) {
        this.f7897a.getValueForDensity(i9, i10, typedValue, z9);
    }

    @Override // android.content.res.Resources
    public android.content.res.XmlResourceParser getXml(int i9) {
        return this.f7897a.getXml(i9);
    }

    @Override // android.content.res.Resources
    public android.content.res.TypedArray obtainAttributes(android.util.AttributeSet attributeSet, int[] iArr) {
        return this.f7897a.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    public android.content.res.TypedArray obtainTypedArray(int i9) {
        return this.f7897a.obtainTypedArray(i9);
    }

    @Override // android.content.res.Resources
    public java.io.InputStream openRawResource(int i9) {
        return this.f7897a.openRawResource(i9);
    }

    @Override // android.content.res.Resources
    public android.content.res.AssetFileDescriptor openRawResourceFd(int i9) {
        return this.f7897a.openRawResourceFd(i9);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(java.lang.String str, android.util.AttributeSet attributeSet, android.os.Bundle bundle) {
        this.f7897a.parseBundleExtra(str, attributeSet, bundle);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(android.content.res.XmlResourceParser xmlResourceParser, android.os.Bundle bundle) {
        this.f7897a.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(android.content.res.Configuration configuration, android.util.DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        android.content.res.Resources resources = this.f7897a;
        if (resources != null) {
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public android.graphics.drawable.Drawable getDrawableForDensity(int i9, int i10, android.content.res.Resources.Theme theme) {
        return L.h.f(this.f7897a, i9, i10, theme);
    }

    @Override // android.content.res.Resources
    public java.lang.String getQuantityString(int i9, int i10) {
        return this.f7897a.getQuantityString(i9, i10);
    }

    @Override // android.content.res.Resources
    public java.lang.String getString(int i9, java.lang.Object... objArr) {
        return this.f7897a.getString(i9, objArr);
    }

    @Override // android.content.res.Resources
    public java.lang.CharSequence getText(int i9, java.lang.CharSequence charSequence) {
        return this.f7897a.getText(i9, charSequence);
    }

    @Override // android.content.res.Resources
    public void getValue(java.lang.String str, android.util.TypedValue typedValue, boolean z9) {
        this.f7897a.getValue(str, typedValue, z9);
    }

    @Override // android.content.res.Resources
    public java.io.InputStream openRawResource(int i9, android.util.TypedValue typedValue) {
        return this.f7897a.openRawResource(i9, typedValue);
    }
}
