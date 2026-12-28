package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g extends AbstractList {

    /* renamed from: g, reason: collision with root package name */
    public static final b f11141g = new b(null);

    /* renamed from: h, reason: collision with root package name */
    private static final AtomicInteger f11142h = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    private Handler f11143a;

    /* renamed from: b, reason: collision with root package name */
    private int f11144b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11145c;

    /* renamed from: d, reason: collision with root package name */
    private List f11146d;

    /* renamed from: e, reason: collision with root package name */
    private List f11147e;

    /* renamed from: f, reason: collision with root package name */
    private String f11148f;

    public interface a {
        void a(g gVar);
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public g(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "requests");
        this.f11145c = String.valueOf(Integer.valueOf(f11142h.incrementAndGet()));
        this.f11147e = new ArrayList();
        this.f11146d = new ArrayList(collection);
    }

    private final List g() {
        return GraphRequest.f11045n.i(this);
    }

    private final f j() {
        return GraphRequest.f11045n.l(this);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i5, GraphRequest graphRequest) {
        Intrinsics.checkNotNullParameter(graphRequest, "element");
        this.f11146d.add(i5, graphRequest);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(GraphRequest graphRequest) {
        Intrinsics.checkNotNullParameter(graphRequest, "element");
        return this.f11146d.add(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f11146d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return e((GraphRequest) obj);
        }
        return false;
    }

    public final void d(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "callback");
        if (this.f11147e.contains(aVar)) {
            return;
        }
        this.f11147e.add(aVar);
    }

    public /* bridge */ boolean e(GraphRequest graphRequest) {
        return super.contains(graphRequest);
    }

    public final List f() {
        return g();
    }

    public final f h() {
        return j();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return t((GraphRequest) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public GraphRequest get(int i5) {
        return (GraphRequest) this.f11146d.get(i5);
    }

    public final String l() {
        return this.f11148f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return u((GraphRequest) obj);
        }
        return -1;
    }

    public final Handler m() {
        return this.f11143a;
    }

    public final List n() {
        return this.f11147e;
    }

    public final String p() {
        return this.f11145c;
    }

    public final List q() {
        return this.f11146d;
    }

    public int r() {
        return this.f11146d.size();
    }

    public final int s() {
        return this.f11144b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return r();
    }

    public /* bridge */ int t(GraphRequest graphRequest) {
        return super.indexOf(graphRequest);
    }

    public /* bridge */ int u(GraphRequest graphRequest) {
        return super.lastIndexOf(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ GraphRequest remove(int i5) {
        return x(i5);
    }

    public /* bridge */ boolean w(GraphRequest graphRequest) {
        return super.remove(graphRequest);
    }

    public GraphRequest x(int i5) {
        return (GraphRequest) this.f11146d.remove(i5);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public GraphRequest set(int i5, GraphRequest graphRequest) {
        Intrinsics.checkNotNullParameter(graphRequest, "element");
        return (GraphRequest) this.f11146d.set(i5, graphRequest);
    }

    public final void z(Handler handler) {
        this.f11143a = handler;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return w((GraphRequest) obj);
        }
        return false;
    }

    public g(GraphRequest... graphRequestArr) {
        Intrinsics.checkNotNullParameter(graphRequestArr, "requests");
        this.f11145c = String.valueOf(Integer.valueOf(f11142h.incrementAndGet()));
        this.f11147e = new ArrayList();
        this.f11146d = new ArrayList(kotlin.collections.j.e(graphRequestArr));
    }
}
