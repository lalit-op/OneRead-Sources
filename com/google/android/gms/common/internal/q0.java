package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.common.zzi;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends zzi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7340a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(b bVar, Looper looper) {
        super(looper);
        this.f7340a = bVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        if (this.f7340a.zzd.get() != message.arg1) {
            int i10 = message.what;
            if (i10 == 2 || i10 == 1 || i10 == 7) {
                r0 r0Var = (r0) message.obj;
                r0Var.b();
                r0Var.d();
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 == 1 || i11 == 7 || ((i11 == 4 && !this.f7340a.enableLocalFallback()) || message.what == 5)) && !this.f7340a.isConnecting()) {
            r0 r0Var2 = (r0) message.obj;
            r0Var2.b();
            r0Var2.d();
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            this.f7340a.zzB = new lb.b(message.arg2);
            if (b.zzo(this.f7340a)) {
                b bVar = this.f7340a;
                if (!bVar.zzC) {
                    bVar.zzp(3, null);
                    return;
                }
            }
            b bVar2 = this.f7340a;
            lb.b bVar3 = bVar2.zzB != null ? bVar2.zzB : new lb.b(8);
            this.f7340a.zzc.a(bVar3);
            this.f7340a.onConnectionFailed(bVar3);
            return;
        }
        if (i12 == 5) {
            b bVar4 = this.f7340a;
            lb.b bVar5 = bVar4.zzB != null ? bVar4.zzB : new lb.b(8);
            this.f7340a.zzc.a(bVar5);
            this.f7340a.onConnectionFailed(bVar5);
            return;
        }
        if (i12 == 3) {
            Object obj2 = message.obj;
            lb.b bVar6 = new lb.b(message.arg2, obj2 instanceof PendingIntent ? (PendingIntent) obj2 : null);
            this.f7340a.zzc.a(bVar6);
            this.f7340a.onConnectionFailed(bVar6);
            return;
        }
        if (i12 == 6) {
            this.f7340a.zzp(5, null);
            b bVar7 = this.f7340a;
            if (bVar7.zzw != null) {
                bVar7.zzw.onConnectionSuspended(message.arg2);
            }
            this.f7340a.onConnectionSuspended(message.arg2);
            b.zzn(this.f7340a, 5, 1, null);
            return;
        }
        if (i12 == 2 && !this.f7340a.isConnected()) {
            r0 r0Var3 = (r0) message.obj;
            r0Var3.b();
            r0Var3.d();
            return;
        }
        int i13 = message.what;
        if (!(i13 == 2 || i13 == 1 || i13 == 7)) {
            Log.wtf("GmsClient", "Don't know how to handle message: " + i13, new Exception());
            return;
        }
        r0 r0Var4 = (r0) message.obj;
        synchronized (r0Var4) {
            obj = r0Var4.f7341a;
            if (r0Var4.f7342b) {
                Log.w("GmsClient", "Callback proxy " + r0Var4.toString() + " being reused. This is not safe.");
            }
        }
        if (obj != null) {
            try {
                r0Var4.a();
            } catch (RuntimeException e4) {
                throw e4;
            }
        }
        synchronized (r0Var4) {
            r0Var4.f7342b = true;
        }
        r0Var4.d();
    }
}
