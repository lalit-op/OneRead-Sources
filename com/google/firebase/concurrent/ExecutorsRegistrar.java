package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import ld.a;
import ld.d;
import me.b;
import qd.c;
import qd.i;
import qd.o;
import qd.r;
import rd.g;
import rd.j;
import rd.l;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o<ScheduledExecutorService> f8389a = new o<>(new i(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o<ScheduledExecutorService> f8390b = new o<>(new b() { // from class: rd.i
        @Override // me.b
        public final Object get() {
            o<ScheduledExecutorService> oVar = ExecutorsRegistrar.f8389a;
            return ExecutorsRegistrar.a(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o<ScheduledExecutorService> f8391c = new o<>(new j(0));
    public static final o<ScheduledExecutorService> d = new o<>(new b() { // from class: rd.k
        @Override // me.b
        public final Object get() {
            o<ScheduledExecutorService> oVar = ExecutorsRegistrar.f8389a;
            return Executors.newSingleThreadScheduledExecutor(new a("Firebase Scheduler", 0, null));
        }
    });

    public static g a(ExecutorService executorService) {
        return new g(executorService, d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<c<?>> getComponents() {
        c[] cVarArr = new c[4];
        r rVar = new r(a.class, ScheduledExecutorService.class);
        r[] rVarArr = {new r(a.class, ExecutorService.class), new r(a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(rVar);
        for (r rVar2 : rVarArr) {
            if (rVar2 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(hashSet, rVarArr);
        cVarArr[0] = new c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new a.i(), hashSet3);
        r rVar3 = new r(ld.b.class, ScheduledExecutorService.class);
        r[] rVarArr2 = {new r(ld.b.class, ExecutorService.class), new r(ld.b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(rVar3);
        for (r rVar4 : rVarArr2) {
            if (rVar4 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(hashSet4, rVarArr2);
        cVarArr[1] = new c(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new h8.b(0), hashSet6);
        r rVar5 = new r(ld.c.class, ScheduledExecutorService.class);
        r[] rVarArr3 = {new r(ld.c.class, ExecutorService.class), new r(ld.c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(rVar5);
        for (r rVar6 : rVarArr3) {
            if (rVar6 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(hashSet7, rVarArr3);
        cVarArr[2] = new c(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new a.a(), hashSet9);
        r rVar7 = new r(d.class, Executor.class);
        HashSet hashSet10 = new HashSet();
        HashSet hashSet11 = new HashSet();
        HashSet hashSet12 = new HashSet();
        hashSet10.add(rVar7);
        Collections.addAll(hashSet10, new r[0]);
        cVarArr[3] = new c(null, new HashSet(hashSet10), new HashSet(hashSet11), 0, 0, new l(), hashSet12);
        return Arrays.asList(cVarArr);
    }
}
