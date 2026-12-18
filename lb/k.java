package lb;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import com.google.ads.ADRequestList;
import com.google.android.gms.internal.base.zaq;
import com.google.android.gms.internal.common.zzd;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"HandlerLeak"})
public final class k extends zaq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f13936b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f13936b = eVar;
        this.f13935a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        boolean z10 = true;
        if (i10 != 1) {
            a.a.m(50, "Don't know how to handle this message: ", i10, "GoogleApiAvailability");
            return;
        }
        e eVar = this.f13936b;
        Context context = this.f13935a;
        int iD = eVar.d(context);
        AtomicBoolean atomicBoolean = h.f13926a;
        if (iD != 1 && iD != 2 && iD != 3 && iD != 9) {
            z10 = false;
        }
        if (z10) {
            Intent intentB = eVar.b(iD, ADRequestList.ORDER_NULL, context);
            eVar.h(context, iD, intentB == null ? null : PendingIntent.getActivity(context, 0, intentB, zzd.zza | 134217728));
        }
    }
}
