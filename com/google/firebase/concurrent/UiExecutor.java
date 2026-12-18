package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public enum UiExecutor implements Executor {
    INSTANCE;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"ThreadPoolCreation"})
    public static final Handler f8402a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        f8402a.post(runnable);
    }
}
