package com.google.android.gms.tasks;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.tasks.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1429c {
    public static Object a(Task task) {
        AbstractC2546k.j();
        AbstractC2546k.h();
        AbstractC2546k.m(task, "Task must not be null");
        if (task.isComplete()) {
            return i(task);
        }
        e eVar = new e(null);
        j(task, eVar);
        eVar.a();
        return i(task);
    }

    public static Object b(Task task, long j5, TimeUnit timeUnit) {
        AbstractC2546k.j();
        AbstractC2546k.h();
        AbstractC2546k.m(task, "Task must not be null");
        AbstractC2546k.m(timeUnit, "TimeUnit must not be null");
        if (task.isComplete()) {
            return i(task);
        }
        e eVar = new e(null);
        j(task, eVar);
        if (eVar.b(j5, timeUnit)) {
            return i(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static Task c(Executor executor, Callable callable) {
        AbstractC2546k.m(executor, "Executor must not be null");
        AbstractC2546k.m(callable, "Callback must not be null");
        C c5 = new C();
        executor.execute(new D(c5, callable));
        return c5;
    }

    public static Task d() {
        C c5 = new C();
        c5.c();
        return c5;
    }

    public static Task e(Exception exc) {
        C c5 = new C();
        c5.a(exc);
        return c5;
    }

    public static Task f(Object obj) {
        C c5 = new C();
        c5.b(obj);
        return c5;
    }

    public static Task g(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return f(null);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((Task) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C c5 = new C();
        g gVar = new g(collection.size(), c5);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            j((Task) it2.next(), gVar);
        }
        return c5;
    }

    public static Task h(Task... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? f(null) : g(Arrays.asList(taskArr));
    }

    private static Object i(Task task) {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.getException());
    }

    private static void j(Task task, f fVar) {
        Executor executor = AbstractC1428b.f16803b;
        task.addOnSuccessListener(executor, fVar);
        task.addOnFailureListener(executor, fVar);
        task.addOnCanceledListener(executor, fVar);
    }
}
