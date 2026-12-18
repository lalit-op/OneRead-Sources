package com.google.firebase.crashlytics.ndk;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import yd.d0;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements td.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8454c;

    public c(a aVar, boolean z10) {
        this.f8452a = aVar;
        this.f8453b = z10;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.firebase.crashlytics.ndk.b] */
    @Override // td.a
    public final synchronized void a(final String str, final String str2, final long j10, final d0 d0Var) {
        this.f8454c = str;
        ?? r10 = new Object() { // from class: com.google.firebase.crashlytics.ndk.b
            public final void a() throws Throwable {
                boolean z10;
                String str3 = str2;
                long j11 = j10;
                d0 d0Var2 = d0Var;
                c cVar = this.f8448a;
                cVar.getClass();
                StringBuilder sb2 = new StringBuilder("Initializing native session: ");
                String str4 = str;
                sb2.append(str4);
                String string = sb2.toString();
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", string, null);
                }
                a aVar = cVar.f8452a;
                try {
                    if (((JniNativeApi) aVar.f8446b).b(aVar.f8445a.getAssets(), aVar.f8447c.b(str4).getCanonicalPath())) {
                        aVar.d(str4, str3, j11);
                        aVar.e(str4, d0Var2.a());
                        aVar.h(str4, d0Var2.c());
                        aVar.f(str4, d0Var2.b());
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } catch (IOException e4) {
                    Log.e("FirebaseCrashlytics", "Error initializing Crashlytics NDK", e4);
                }
                if (z10) {
                    return;
                }
                Log.w("FirebaseCrashlytics", "Failed to initialize Crashlytics NDK for session " + str4, null);
            }
        };
        if (this.f8453b) {
            r10.a();
        }
    }

    @Override // td.a
    public final td.d b(String str) {
        return new g(this.f8452a.b(str));
    }

    @Override // td.a
    public final boolean c() {
        String str = this.f8454c;
        return str != null && d(str);
    }

    @Override // td.a
    public final boolean d(String str) {
        f.b bVar = this.f8452a.b(str).f8455a;
        if (bVar == null) {
            return false;
        }
        File file = bVar.f8465a;
        return (file != null && file.exists()) || bVar.f8466b != null;
    }
}
