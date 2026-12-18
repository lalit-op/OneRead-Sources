package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p5.h;
import y5.p;
import y5.r;
import z5.m;
import z5.s;

/* JADX INFO: loaded from: classes.dex */
public final class c implements u5.c, q5.a, s.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f4433j = h.e("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4436c;
    public final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u5.d f4437e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PowerManager.WakeLock f4440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4441i = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4439g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f4438f = new Object();

    public c(Context context, int i10, String str, d dVar) {
        this.f4434a = context;
        this.f4435b = i10;
        this.d = dVar;
        this.f4436c = str;
        this.f4437e = new u5.d(context, dVar.f4444b, this);
    }

    @Override // z5.s.b
    public final void a(String str) {
        h.c().a(f4433j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    public final void b() {
        synchronized (this.f4438f) {
            this.f4437e.d();
            this.d.f4445c.b(this.f4436c);
            PowerManager.WakeLock wakeLock = this.f4440h;
            if (wakeLock != null && wakeLock.isHeld()) {
                h.c().a(f4433j, String.format("Releasing wakelock %s for WorkSpec %s", this.f4440h, this.f4436c), new Throwable[0]);
                this.f4440h.release();
            }
        }
    }

    @Override // q5.a
    public final void c(String str, boolean z10) {
        h.c().a(f4433j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z10)), new Throwable[0]);
        b();
        int i10 = this.f4435b;
        d dVar = this.d;
        Context context = this.f4434a;
        if (z10) {
            dVar.f(new d.b(i10, a.b(context, this.f4436c), dVar));
        }
        if (this.f4441i) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_CONSTRAINTS_CHANGED");
            dVar.f(new d.b(i10, intent, dVar));
        }
    }

    public final void d() {
        String str = this.f4436c;
        this.f4440h = m.a(this.f4434a, String.format("%s (%s)", str, Integer.valueOf(this.f4435b)));
        h hVarC = h.c();
        Object[] objArr = {this.f4440h, str};
        String str2 = f4433j;
        hVarC.a(str2, String.format("Acquiring wakelock %s for WorkSpec %s", objArr), new Throwable[0]);
        this.f4440h.acquire();
        p pVarI = ((r) this.d.f4446e.f15430c.q()).i(str);
        if (pVarI == null) {
            g();
            return;
        }
        boolean zB = pVarI.b();
        this.f4441i = zB;
        if (zB) {
            this.f4437e.c(Collections.singletonList(pVarI));
        } else {
            h.c().a(str2, String.format("No constraints for %s", str), new Throwable[0]);
            f(Collections.singletonList(str));
        }
    }

    @Override // u5.c
    public final void e(ArrayList arrayList) {
        g();
    }

    @Override // u5.c
    public final void f(List<String> list) {
        if (list.contains(this.f4436c)) {
            synchronized (this.f4438f) {
                if (this.f4439g == 0) {
                    this.f4439g = 1;
                    h.c().a(f4433j, String.format("onAllConstraintsMet for %s", this.f4436c), new Throwable[0]);
                    if (this.d.d.h(this.f4436c, null)) {
                        this.d.f4445c.a(this.f4436c, this);
                    } else {
                        b();
                    }
                } else {
                    h.c().a(f4433j, String.format("Already started work for %s", this.f4436c), new Throwable[0]);
                }
            }
        }
    }

    public final void g() {
        synchronized (this.f4438f) {
            if (this.f4439g < 2) {
                this.f4439g = 2;
                h hVarC = h.c();
                String str = f4433j;
                hVarC.a(str, String.format("Stopping work for WorkSpec %s", this.f4436c), new Throwable[0]);
                Context context = this.f4434a;
                String str2 = this.f4436c;
                Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent.setAction("ACTION_STOP_WORK");
                intent.putExtra("KEY_WORKSPEC_ID", str2);
                d dVar = this.d;
                dVar.f(new d.b(this.f4435b, intent, dVar));
                if (this.d.d.e(this.f4436c)) {
                    h.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f4436c), new Throwable[0]);
                    Intent intentB = a.b(this.f4434a, this.f4436c);
                    d dVar2 = this.d;
                    dVar2.f(new d.b(this.f4435b, intentB, dVar2));
                } else {
                    h.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f4436c), new Throwable[0]);
                }
            } else {
                h.c().a(f4433j, String.format("Already stopped work for %s", this.f4436c), new Throwable[0]);
            }
        }
    }
}
