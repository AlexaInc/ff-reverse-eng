package R2;

import Q2.d;
import Q2.e;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f2265a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f2266b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f2267c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f2268d;

    /* renamed from: e, reason: collision with root package name */
    public final View f2269e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f2270f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f2271g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f2272h;

    /* renamed from: i, reason: collision with root package name */
    public final EditText f2273i;

    /* renamed from: j, reason: collision with root package name */
    public final ImageView f2274j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f2275k;

    private a(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, TextView textView, View view, ImageView imageView3, TextView textView2, TextView textView3, EditText editText, ImageView imageView4, TextView textView4) {
        this.f2265a = relativeLayout;
        this.f2266b = imageView;
        this.f2267c = imageView2;
        this.f2268d = textView;
        this.f2269e = view;
        this.f2270f = imageView3;
        this.f2271g = textView2;
        this.f2272h = textView3;
        this.f2273i = editText;
        this.f2274j = imageView4;
        this.f2275k = textView4;
    }

    public static a a(View view) {
        View a5;
        int i5 = d.f2107a;
        ImageView imageView = (ImageView) M0.a.a(view, i5);
        if (imageView != null) {
            i5 = d.f2109c;
            ImageView imageView2 = (ImageView) M0.a.a(view, i5);
            if (imageView2 != null) {
                i5 = d.f2112f;
                TextView textView = (TextView) M0.a.a(view, i5);
                if (textView != null && (a5 = M0.a.a(view, (i5 = d.f2113g))) != null) {
                    i5 = d.f2114h;
                    ImageView imageView3 = (ImageView) M0.a.a(view, i5);
                    if (imageView3 != null) {
                        i5 = d.f2121o;
                        TextView textView2 = (TextView) M0.a.a(view, i5);
                        if (textView2 != null) {
                            i5 = d.f2122p;
                            TextView textView3 = (TextView) M0.a.a(view, i5);
                            if (textView3 != null) {
                                i5 = d.f2123q;
                                EditText editText = (EditText) M0.a.a(view, i5);
                                if (editText != null) {
                                    i5 = d.f2124r;
                                    ImageView imageView4 = (ImageView) M0.a.a(view, i5);
                                    if (imageView4 != null) {
                                        i5 = d.f2126t;
                                        TextView textView4 = (TextView) M0.a.a(view, i5);
                                        if (textView4 != null) {
                                            return new a((RelativeLayout) view, imageView, imageView2, textView, a5, imageView3, textView2, textView3, editText, imageView4, textView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i5)));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(e.f2133f, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public RelativeLayout b() {
        return this.f2265a;
    }
}
