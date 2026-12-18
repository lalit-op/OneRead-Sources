package com.google.firebase.crashlytics.internal.common;

import android.util.Log;
import de.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f8431c;
    public final td.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f8432e = new AtomicBoolean(false);

    public interface a {
    }

    public c(com.google.firebase.crashlytics.internal.common.a aVar, com.google.firebase.crashlytics.internal.settings.a aVar2, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, td.a aVar3) {
        this.f8429a = aVar;
        this.f8430b = aVar2;
        this.f8431c = uncaughtExceptionHandler;
        this.d = aVar3;
    }

    public final boolean a(Thread thread, Throwable th2) {
        if (thread == null) {
            Log.e("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; null thread", null);
            return false;
        }
        if (th2 == null) {
            Log.e("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; null throwable", null);
            return false;
        }
        if (!this.d.c()) {
            return true;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; native crash exists for session.", null);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004d A[DONT_GENERATE] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f8431c;
        AtomicBoolean atomicBoolean = this.f8432e;
        boolean z10 = true;
        atomicBoolean.set(true);
        try {
            if (a(thread, th2)) {
                ((com.google.firebase.crashlytics.internal.common.a) this.f8429a).a(this.f8430b, thread, th2);
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Uncaught exception will not be recorded by Crashlytics.", null);
                }
            }
        } catch (Exception e4) {
            Log.e("FirebaseCrashlytics", "An error occurred in the uncaught exception handler", e4);
        } finally {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Completed exception processing. Invoking default exception handler.", null);
            }
            uncaughtExceptionHandler.uncaughtException(thread, th2);
            atomicBoolean.set(false);
        }
    }
}
