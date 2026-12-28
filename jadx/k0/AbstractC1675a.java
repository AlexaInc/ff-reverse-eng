package k0;

import android.content.Context;
import android.net.Uri;

/* renamed from: k0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1675a {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC1675a f19570a;

    AbstractC1675a(AbstractC1675a abstractC1675a) {
        this.f19570a = abstractC1675a;
    }

    public static AbstractC1675a b(Context context, Uri uri) {
        String c5 = S.c.c(uri);
        if (S.c.d(context, uri)) {
            c5 = S.c.b(uri);
        }
        if (c5 == null) {
            throw new IllegalArgumentException("Could not get document ID from Uri: " + uri);
        }
        Uri a5 = S.c.a(uri, c5);
        if (a5 != null) {
            return new C1677c(null, context, a5);
        }
        throw new NullPointerException("Failed to build documentUri from a tree: " + uri);
    }

    public abstract AbstractC1675a a(String str, String str2);

    public abstract String c();

    public abstract Uri d();

    public abstract boolean e();

    public abstract AbstractC1675a[] f();
}
