package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final android.content.Context f285a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f286b;

    /* renamed from: c, reason: collision with root package name */
    public final G0.h.c f287c;

    /* renamed from: d, reason: collision with root package name */
    public final C0.r.e f288d;

    /* renamed from: e, reason: collision with root package name */
    public final java.util.List f289e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f290f;

    /* renamed from: g, reason: collision with root package name */
    public final C0.r.d f291g;

    /* renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.Executor f292h;

    /* renamed from: i, reason: collision with root package name */
    public final java.util.concurrent.Executor f293i;

    /* renamed from: j, reason: collision with root package name */
    public final android.content.Intent f294j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f295k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f296l;

    /* renamed from: m, reason: collision with root package name */
    private final java.util.Set f297m;

    /* renamed from: n, reason: collision with root package name */
    public final java.lang.String f298n;

    /* renamed from: o, reason: collision with root package name */
    public final java.io.File f299o;

    /* renamed from: p, reason: collision with root package name */
    public final java.util.concurrent.Callable f300p;

    /* renamed from: q, reason: collision with root package name */
    public final java.util.List f301q;

    /* renamed from: r, reason: collision with root package name */
    public final java.util.List f302r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f303s;

    public g(android.content.Context context, java.lang.String str, G0.h.c sqliteOpenHelperFactory, C0.r.e migrationContainer, java.util.List list, boolean z9, C0.r.d journalMode, java.util.concurrent.Executor queryExecutor, java.util.concurrent.Executor transactionExecutor, android.content.Intent intent, boolean z10, boolean z11, java.util.Set set, java.lang.String str2, java.io.File file, java.util.concurrent.Callable callable, C0.r.f fVar, java.util.List typeConverters, java.util.List autoMigrationSpecs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.f285a = context;
        this.f286b = str;
        this.f287c = sqliteOpenHelperFactory;
        this.f288d = migrationContainer;
        this.f289e = list;
        this.f290f = z9;
        this.f291g = journalMode;
        this.f292h = queryExecutor;
        this.f293i = transactionExecutor;
        this.f294j = intent;
        this.f295k = z10;
        this.f296l = z11;
        this.f297m = set;
        this.f298n = str2;
        this.f299o = file;
        this.f300p = callable;
        this.f301q = typeConverters;
        this.f302r = autoMigrationSpecs;
        this.f303s = intent != null;
    }

    public boolean a(int i9, int i10) {
        java.util.Set set;
        return (i9 <= i10 || !this.f296l) && this.f295k && ((set = this.f297m) == null || !set.contains(java.lang.Integer.valueOf(i9)));
    }
}
