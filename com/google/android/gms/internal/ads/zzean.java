package com.google.android.gms.internal.ads;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import d4.k;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import va.q;
import wa.u;
import ya.h0;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzean extends zzbqu {
    private final Context zza;
    private final zzdpi zzb;
    private final zzbzf zzc;
    private final zzeaf zzd;
    private final zzfdk zze;

    public zzean(Context context, zzeaf zzeafVar, zzbzf zzbzfVar, zzdpi zzdpiVar, zzfdk zzfdkVar) {
        this.zza = context;
        this.zzb = zzdpiVar;
        this.zzc = zzbzfVar;
        this.zzd = zzeafVar;
        this.zze = zzfdkVar;
    }

    public static void zzc(Context context, zzdpi zzdpiVar, zzfdk zzfdkVar, zzeaf zzeafVar, String str, String str2) {
        zzd(context, zzdpiVar, zzfdkVar, zzeafVar, str, str2, new HashMap());
    }

    public static void zzd(Context context, zzdpi zzdpiVar, zzfdk zzfdkVar, zzeaf zzeafVar, String str, String str2, Map map) {
        String strZzf;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
            zzfdj zzfdjVarZzb = zzfdj.zzb(str2);
            zzfdjVarZzb.zza("gqi", str);
            q qVar = q.B;
            zzfdjVarZzb.zza("device_connectivity", true == qVar.f17163g.zzx(context) ? "online" : "offline");
            qVar.f17166j.getClass();
            zzfdjVarZzb.zza("event_timestamp", String.valueOf(System.currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                zzfdjVarZzb.zza((String) entry.getKey(), (String) entry.getValue());
            }
            strZzf = zzfdkVar.zza(zzfdjVarZzb);
        } else {
            zzdph zzdphVarZza = zzdpiVar.zza();
            zzdphVarZza.zzb("gqi", str);
            zzdphVarZza.zzb("action", str2);
            q qVar2 = q.B;
            zzdphVarZza.zzb("device_connectivity", true == qVar2.f17163g.zzx(context) ? "online" : "offline");
            qVar2.f17166j.getClass();
            zzdphVarZza.zzb("event_timestamp", String.valueOf(System.currentTimeMillis()));
            for (Map.Entry entry2 : map.entrySet()) {
                zzdphVarZza.zzb((String) entry2.getKey(), (String) entry2.getValue());
            }
            strZzf = zzdphVarZza.zzf();
        }
        q.B.f17166j.getClass();
        zzeafVar.zzd(new zzeah(System.currentTimeMillis(), str, strZzf, 2));
    }

    public static void zzh(final Activity activity, final com.google.android.gms.ads.internal.overlay.b bVar, final h0 h0Var, final zzeaf zzeafVar, final zzdpi zzdpiVar, final zzfdk zzfdkVar, final String str, final String str2) {
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        AlertDialog.Builder builderF = h1.f(activity);
        final Resources resourcesZzd = qVar.f17163g.zzd();
        builderF.setTitle(resourcesZzd == null ? "Open ad when you're back online." : resourcesZzd.getString(R.string.offline_opt_in_title)).setMessage(resourcesZzd == null ? "We'll send you a notification with a link to the advertiser site." : resourcesZzd.getString(R.string.offline_opt_in_message)).setPositiveButton(resourcesZzd == null ? "OK" : resourcesZzd.getString(R.string.offline_opt_in_confirm), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzeaj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                zzdpi zzdpiVar2 = zzdpiVar;
                Activity activity2 = activity;
                zzfdk zzfdkVar2 = zzfdkVar;
                zzeaf zzeafVar2 = zzeafVar;
                String str3 = str;
                h0 h0Var2 = h0Var;
                String str4 = str2;
                Resources resources = resourcesZzd;
                final com.google.android.gms.ads.internal.overlay.b bVar2 = bVar;
                if (zzdpiVar2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", "confirm");
                    zzean.zzd(activity2, zzdpiVar2, zzfdkVar2, zzeafVar2, str3, "dialog_click", map);
                }
                try {
                    if (!h0Var2.zzf(new sb.b(activity2), str4, str3)) {
                        zzeafVar2.zzc(str3);
                        if (zzdpiVar2 != null) {
                            zzean.zzc(activity2, zzdpiVar2, zzfdkVar2, zzeafVar2, str3, "offline_notification_worker_not_scheduled");
                        }
                    }
                } catch (RemoteException e4) {
                    zzbza.zzh("Failed to schedule offline notification poster.", e4);
                }
                h1 h1Var2 = q.B.f17160c;
                AlertDialog.Builder builderF2 = h1.f(activity2);
                builderF2.setMessage(resources == null ? "You'll get a notification with the link when you're back online" : resources.getString(R.string.offline_opt_in_confirmation)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzeai
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface2) {
                        com.google.android.gms.ads.internal.overlay.b bVar3 = bVar2;
                        if (bVar3 != null) {
                            bVar3.zzb();
                        }
                    }
                });
                AlertDialog alertDialogCreate = builderF2.create();
                alertDialogCreate.show();
                Timer timer = new Timer();
                timer.schedule(new zzeam(alertDialogCreate, timer, bVar2), 3000L);
            }
        }).setNegativeButton(resourcesZzd == null ? "No thanks" : resourcesZzd.getString(R.string.offline_opt_in_decline), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzeak
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                zzeaf zzeafVar2 = zzeafVar;
                String str3 = str;
                zzdpi zzdpiVar2 = zzdpiVar;
                Activity activity2 = activity;
                zzfdk zzfdkVar2 = zzfdkVar;
                com.google.android.gms.ads.internal.overlay.b bVar2 = bVar;
                zzeafVar2.zzc(str3);
                if (zzdpiVar2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", "dismiss");
                    zzean.zzd(activity2, zzdpiVar2, zzfdkVar2, zzeafVar2, str3, "dialog_click", map);
                }
                if (bVar2 != null) {
                    bVar2.zzb();
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzeal
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                zzeaf zzeafVar2 = zzeafVar;
                String str3 = str;
                zzdpi zzdpiVar2 = zzdpiVar;
                Activity activity2 = activity;
                zzfdk zzfdkVar2 = zzfdkVar;
                com.google.android.gms.ads.internal.overlay.b bVar2 = bVar;
                zzeafVar2.zzc(str3);
                if (zzdpiVar2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", "dismiss");
                    zzean.zzd(activity2, zzdpiVar2, zzfdkVar2, zzeafVar2, str3, "dialog_click", map);
                }
                if (bVar2 != null) {
                    bVar2.zzb();
                }
            }
        });
        builderF.create().show();
    }

    private final void zzi(String str, String str2, Map map) {
        zzd(this.zza, this.zzb, this.zze, this.zzd, str, str2, map);
    }

    private static final PendingIntent zzj(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdService");
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        return zzfla.zza(context, 0, intent, zzfla.zza | 1073741824, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzbqv
    public final void zze(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            boolean zZzx = q.B.f17163g.zzx(this.zza);
            HashMap map = new HashMap();
            char c4 = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                map.put("offline_notification_action", "offline_notification_clicked");
                c4 = true == zZzx ? (char) 1 : (char) 2;
                map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Context context = this.zza;
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    map.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    map.put("olaa", "olaf");
                }
            } else {
                map.put("offline_notification_action", "offline_notification_dismissed");
            }
            zzi(stringExtra2, "offline_notification_action", map);
            try {
                SQLiteDatabase writableDatabase = this.zzd.getWritableDatabase();
                if (c4 == 1) {
                    this.zzd.zzg(writableDatabase, this.zzc, stringExtra2);
                } else {
                    zzeaf.zzi(writableDatabase, stringExtra2);
                }
            } catch (SQLiteException e4) {
                zzbza.zzg("Failed to get writable offline buffering database: ".concat(e4.toString()));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqv
    public final void zzf() {
        zzeaf zzeafVar = this.zzd;
        final zzbzf zzbzfVar = this.zzc;
        zzeafVar.zze(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzeab
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj) {
                zzeaf.zzb(zzbzfVar, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbqv
    public final void zzg(sb.a aVar, String str, String str2) {
        String str3;
        Context context = (Context) sb.b.I(aVar);
        q qVar = q.B;
        qVar.f17161e.b(context);
        PendingIntent pendingIntentZzj = zzj(context, "offline_notification_clicked", str2, str);
        PendingIntent pendingIntentZzj2 = zzj(context, "offline_notification_dismissed", str2, str);
        Resources resourcesZzd = qVar.f17163g.zzd();
        k kVar = new k(context, "offline_notification_channel");
        kVar.f10200e = k.b(resourcesZzd == null ? "View the ad you saved when you were offline" : resourcesZzd.getString(R.string.offline_notification_title));
        kVar.f10201f = k.b(resourcesZzd == null ? "Tap to open ad" : resourcesZzd.getString(R.string.offline_notification_text));
        Notification notification = kVar.f10210o;
        notification.flags |= 16;
        notification.deleteIntent = pendingIntentZzj2;
        kVar.f10202g = pendingIntentZzj;
        notification.icon = context.getApplicationInfo().icon;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str2, 54321, kVar.a());
            str3 = "offline_notification_impression";
        } catch (IllegalArgumentException e4) {
            map.put("notification_not_shown_reason", e4.getMessage());
            str3 = "offline_notification_failed";
        }
        zzi(str2, str3, map);
    }
}
