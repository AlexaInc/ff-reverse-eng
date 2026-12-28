package a0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c extends AbstractC0432a {

    /* renamed from: i, reason: collision with root package name */
    private int f3726i;

    /* renamed from: j, reason: collision with root package name */
    private int f3727j;

    /* renamed from: k, reason: collision with root package name */
    private LayoutInflater f3728k;

    public c(Context context, int i5, Cursor cursor, boolean z5) {
        super(context, cursor, z5);
        this.f3727j = i5;
        this.f3726i = i5;
        this.f3728k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // a0.AbstractC0432a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f3728k.inflate(this.f3727j, viewGroup, false);
    }

    @Override // a0.AbstractC0432a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f3728k.inflate(this.f3726i, viewGroup, false);
    }
}
