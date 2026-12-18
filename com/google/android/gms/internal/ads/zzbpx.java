package com.google.android.gms.internal.ads;

import alldocumentreader.office.viewer.filereader.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import java.util.Map;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpx extends zzbqf {
    private final Map zza;
    private final Context zzb;
    private final String zzc;
    private final long zzd;
    private final long zze;
    private final String zzf;
    private final String zzg;

    public zzbpx(zzcei zzceiVar, Map map) {
        super(zzceiVar, "createCalendarEvent");
        this.zza = map;
        this.zzb = zzceiVar.zzi();
        this.zzc = zze("description");
        this.zzf = zze("summary");
        this.zzd = zzd("start_ticks");
        this.zze = zzd("end_ticks");
        this.zzg = zze("location");
    }

    private final long zzd(String str) {
        String str2 = (String) this.zza.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private final String zze(String str) {
        return TextUtils.isEmpty((CharSequence) this.zza.get(str)) ? "" : (String) this.zza.get(str);
    }

    public final Intent zzb() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.zzc);
        data.putExtra("eventLocation", this.zzg);
        data.putExtra("description", this.zzf);
        long j10 = this.zzd;
        if (j10 > -1) {
            data.putExtra("beginTime", j10);
        }
        long j11 = this.zze;
        if (j11 > -1) {
            data.putExtra("endTime", j11);
        }
        data.setFlags(268435456);
        return data;
    }

    public final void zzc() {
        Context context = this.zzb;
        if (context == null) {
            zzg("Activity context is not available.");
            return;
        }
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        if (!new zzbab(context).zzb()) {
            zzg("This feature is not available on the device.");
            return;
        }
        h1 h1Var2 = qVar.f17160c;
        AlertDialog.Builder builderF = h1.f(this.zzb);
        Resources resourcesZzd = qVar.f17163g.zzd();
        builderF.setTitle(resourcesZzd != null ? resourcesZzd.getString(R.string.f334s5) : "Create calendar event");
        builderF.setMessage(resourcesZzd != null ? resourcesZzd.getString(R.string.f335s6) : "Allow Ad to create a calendar event?");
        builderF.setPositiveButton(resourcesZzd != null ? resourcesZzd.getString(R.string.f332s3) : "Accept", new zzbpv(this));
        builderF.setNegativeButton(resourcesZzd != null ? resourcesZzd.getString(R.string.f333s4) : "Decline", new zzbpw(this));
        builderF.create().show();
    }
}
