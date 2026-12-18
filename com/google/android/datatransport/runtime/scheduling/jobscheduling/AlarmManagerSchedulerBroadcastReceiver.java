package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import j8.j;
import j8.r;
import j8.v;
import p8.c;
import p8.i;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5780a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        v.b(context);
        j.a aVarA = r.a();
        aVarA.b(queryParameter);
        aVarA.c(t8.a.b(iIntValue));
        if (queryParameter2 != null) {
            aVarA.f12958b = Base64.decode(queryParameter2, 0);
        }
        i iVar = v.a().d;
        j jVarA = aVarA.a();
        Runnable runnable = new Runnable() { // from class: p8.a
            @Override // java.lang.Runnable
            public final void run() {
                int i11 = AlarmManagerSchedulerBroadcastReceiver.f5780a;
            }
        };
        iVar.getClass();
        iVar.f15277e.execute(new c(iVar, jVarA, i10, runnable));
    }
}
