package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1789c {
    public static java.lang.Object a(com.google.android.gms.tasks.Task task) {
        z3.AbstractC3519k.j();
        z3.AbstractC3519k.h();
        z3.AbstractC3519k.m(task, "Task must not be null");
        if (task.isComplete()) {
            return i(task);
        }
        com.google.android.gms.tasks.e eVar = new com.google.android.gms.tasks.e(null);
        j(task, eVar);
        eVar.a();
        return i(task);
    }

    public static java.lang.Object b(com.google.android.gms.tasks.Task task, long j9, java.util.concurrent.TimeUnit timeUnit) {
        z3.AbstractC3519k.j();
        z3.AbstractC3519k.h();
        z3.AbstractC3519k.m(task, "Task must not be null");
        z3.AbstractC3519k.m(timeUnit, "TimeUnit must not be null");
        if (task.isComplete()) {
            return i(task);
        }
        com.google.android.gms.tasks.e eVar = new com.google.android.gms.tasks.e(null);
        j(task, eVar);
        if (eVar.b(j9, timeUnit)) {
            return i(task);
        }
        throw new java.util.concurrent.TimeoutException("Timed out waiting for Task");
    }

    public static com.google.android.gms.tasks.Task c(java.util.concurrent.Executor executor, java.util.concurrent.Callable callable) {
        z3.AbstractC3519k.m(executor, "Executor must not be null");
        z3.AbstractC3519k.m(callable, "Callback must not be null");
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        executor.execute(new com.google.android.gms.tasks.D(c9, callable));
        return c9;
    }

    public static com.google.android.gms.tasks.Task d() {
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        c9.c();
        return c9;
    }

    public static com.google.android.gms.tasks.Task e(java.lang.Exception exc) {
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        c9.a(exc);
        return c9;
    }

    public static com.google.android.gms.tasks.Task f(java.lang.Object obj) {
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        c9.b(obj);
        return c9;
    }

    public static com.google.android.gms.tasks.Task g(java.util.Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return f(null);
        }
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((com.google.android.gms.tasks.Task) it.next()) == null) {
                throw new java.lang.NullPointerException("null tasks are not accepted");
            }
        }
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        com.google.android.gms.tasks.g gVar = new com.google.android.gms.tasks.g(collection.size(), c9);
        java.util.Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            j((com.google.android.gms.tasks.Task) it2.next(), gVar);
        }
        return c9;
    }

    public static com.google.android.gms.tasks.Task h(com.google.android.gms.tasks.Task... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? f(null) : g(java.util.Arrays.asList(taskArr));
    }

    private static java.lang.Object i(com.google.android.gms.tasks.Task task) {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new java.util.concurrent.CancellationException("Task is already canceled");
        }
        throw new java.util.concurrent.ExecutionException(task.getException());
    }

    private static void j(com.google.android.gms.tasks.Task task, com.google.android.gms.tasks.f fVar) {
        java.util.concurrent.Executor executor = com.google.android.gms.tasks.AbstractC1788b.f19886b;
        task.addOnSuccessListener(executor, fVar);
        task.addOnFailureListener(executor, fVar);
        task.addOnCanceledListener(executor, fVar);
    }
}
