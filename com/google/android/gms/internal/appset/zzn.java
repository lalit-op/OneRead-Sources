package com.google.android.gms.internal.appset;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.c;
import mb.i;

/* JADX INFO: loaded from: classes2.dex */
final class zzn extends a.AbstractC0069a<zzd, a.c.C0071c> {
    @Override // com.google.android.gms.common.api.a.AbstractC0069a
    public final /* synthetic */ a.e buildClient(Context context, Looper looper, c cVar, a.c.C0071c c0071c, mb.c cVar2, i iVar) {
        return new zzd(context, looper, cVar, cVar2, iVar);
    }
}
