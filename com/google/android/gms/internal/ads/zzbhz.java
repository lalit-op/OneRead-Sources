package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.ads.ADRequestList;
import d4.o;
import java.lang.reflect.InvocationTargetException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import va.q;
import wa.u;
import xa.g;
import xa.p;
import ya.h0;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhz implements zzbhp {
    private final va.b zza;
    private final zzdpi zzb;
    private final zzfdk zzc;
    private final zzbpz zze;
    private final zzeaf zzf;
    private p zzg = null;
    private final zzbzf zzd = new zzbzf(null);

    public zzbhz(va.b bVar, zzbpz zzbpzVar, zzeaf zzeafVar, zzdpi zzdpiVar, zzfdk zzfdkVar) {
        this.zza = bVar;
        this.zze = zzbpzVar;
        this.zzf = zzeafVar;
        this.zzb = zzdpiVar;
        this.zzc = zzfdkVar;
    }

    public static int zzb(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    public static Uri zzc(Context context, zzapw zzapwVar, Uri uri, View view, Activity activity) {
        if (zzapwVar == null) {
            return uri;
        }
        try {
            return zzapwVar.zze(uri) ? zzapwVar.zza(uri, context, view, activity) : uri;
        } catch (zzapx unused) {
            return uri;
        } catch (Exception e4) {
            q.B.f17163g.zzu(e4, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            return uri;
        }
    }

    public static Uri zzd(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e4) {
            zzbza.zzh("Error adding click uptime parameter to url: ".concat(String.valueOf(uri.toString())), e4);
        }
        return uri;
    }

    public static boolean zzf(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0124  */
    /* JADX WARN: Code duplicated, block: B:47:0x0130  */
    private final void zzh(wa.a aVar, Map map, boolean z10, String str, boolean z11) {
        Uri.Builder builderScheme;
        ArrayList arrayList;
        Intent intentZza;
        Intent intentZza2;
        ResolveInfo resolveInfoZzd;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoZzc;
        boolean z12 = true;
        zzi(true);
        zzcei zzceiVar = (zzcei) aVar;
        Context context = zzceiVar.getContext();
        zzapw zzapwVarZzI = zzceiVar.zzI();
        View viewZzF = zzceiVar.zzF();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        Intent intentZzb = null;
        Uri uriBuild = null;
        if (!TextUtils.isEmpty(str2)) {
            Uri uriZzd = zzd(zzc(context, zzapwVarZzI, Uri.parse(str2), viewZzF, null));
            boolean z13 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z14 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeb)).booleanValue()) {
                    z12 = false;
                }
            }
            if ("http".equalsIgnoreCase(uriZzd.getScheme())) {
                builderScheme = uriZzd.buildUpon().scheme("https");
            } else if ("https".equalsIgnoreCase(uriZzd.getScheme())) {
                builderScheme = uriZzd.buildUpon().scheme("http");
            } else {
                arrayList = new ArrayList();
                intentZza = zzbhy.zza(uriZzd, context, zzapwVarZzI, viewZzF);
                intentZza2 = zzbhy.zza(uriBuild, context, zzapwVarZzI, viewZzF);
                if (z12) {
                    q qVar = q.B;
                    h1 h1Var = qVar.f17160c;
                    h1.z(context, intentZza);
                    h1 h1Var2 = qVar.f17160c;
                    h1.z(context, intentZza2);
                }
                resolveInfoZzd = zzbhy.zzd(intentZza, arrayList, context, zzapwVarZzI, viewZzF);
                if (resolveInfoZzd != null) {
                    intentZzb = zzbhy.zzb(intentZza, resolveInfoZzd, context, zzapwVarZzI, viewZzF);
                } else if (intentZza2 == null && (resolveInfoZzc = zzbhy.zzc(intentZza2, context, zzapwVarZzI, viewZzF)) != null) {
                    intentZzb = zzbhy.zzb(intentZza, resolveInfoZzc, context, zzapwVarZzI, viewZzF);
                    if (zzbhy.zzc(intentZzb, context, zzapwVarZzI, viewZzF) == null) {
                        if (!arrayList.isEmpty()) {
                            intentZzb = intentZza;
                        } else if (!z14) {
                            if (z13) {
                                intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
                            } else {
                                intentZzb = intentZza;
                            }
                        } else if (z13) {
                            intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
                        } else {
                            intentZzb = intentZza;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    intentZzb = intentZza;
                } else if (!z14 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size) {
                            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i10);
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                int i11 = i10 + 1;
                                if (!it.hasNext()) {
                                    i10 = i11;
                                } else if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                    intentZzb = zzbhy.zzb(intentZza, resolveInfo, context, zzapwVarZzI, viewZzF);
                                }
                            }
                        } else if (z13) {
                            intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
                        } else {
                            intentZzb = intentZza;
                        }
                    }
                } else if (z13) {
                    intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
                } else {
                    intentZzb = intentZza;
                }
            }
            uriBuild = builderScheme.build();
            arrayList = new ArrayList();
            intentZza = zzbhy.zza(uriZzd, context, zzapwVarZzI, viewZzF);
            intentZza2 = zzbhy.zza(uriBuild, context, zzapwVarZzI, viewZzF);
            if (z12) {
                q qVar2 = q.B;
                h1 h1Var3 = qVar2.f17160c;
                h1.z(context, intentZza);
                h1 h1Var4 = qVar2.f17160c;
                h1.z(context, intentZza2);
            }
            resolveInfoZzd = zzbhy.zzd(intentZza, arrayList, context, zzapwVarZzI, viewZzF);
            if (resolveInfoZzd != null) {
                intentZzb = zzbhy.zzb(intentZza, resolveInfoZzd, context, zzapwVarZzI, viewZzF);
            } else if (intentZza2 == null) {
                if (!arrayList.isEmpty()) {
                    intentZzb = intentZza;
                } else if (!z14) {
                    if (z13) {
                        intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
                    } else {
                        intentZzb = intentZza;
                    }
                } else if (z13) {
                    intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
                } else {
                    intentZzb = intentZza;
                }
            } else if (!arrayList.isEmpty()) {
                intentZzb = intentZza;
            } else if (!z14) {
                if (z13) {
                    intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
                } else {
                    intentZzb = intentZza;
                }
            } else if (z13) {
                intentZzb = zzbhy.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzapwVarZzI, viewZzF);
            } else {
                intentZzb = intentZza;
            }
        }
        if (!z10 || this.zzf == null || intentZzb == null || !zzj(aVar, zzceiVar.getContext(), intentZzb.getData().toString(), str)) {
            try {
                ((zzcfn) aVar).zzaD(new g(intentZzb, this.zzg), z11);
            } catch (ActivityNotFoundException e4) {
                zzbza.zzj(e4.getMessage());
            }
        }
    }

    private final void zzi(boolean z10) {
        zzbpz zzbpzVar = this.zze;
        if (zzbpzVar != null) {
            zzbpzVar.zza(z10);
        }
    }

    private final boolean zzj(wa.a aVar, Context context, String str, String str2) {
        boolean zAreNotificationsEnabled;
        String str3;
        zzdpi zzdpiVar = this.zzb;
        if (zzdpiVar != null) {
            zzean.zzc(context, zzdpiVar, this.zzc, this.zzf, str2, "offline_open");
        }
        if (q.B.f17163g.zzx(context)) {
            this.zzf.zzh(this.zzd, str2);
            return false;
        }
        h0 h0VarF = h1.F(context);
        o oVar = new o(context);
        if (Build.VERSION.SDK_INT >= 24) {
            zAreNotificationsEnabled = oVar.f10217a.areNotificationsEnabled();
        } else {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i10 = applicationInfo.uid;
            try {
                Class<?> cls = Class.forName(AppOpsManager.class.getName());
                Class<?> cls2 = Integer.TYPE;
                zAreNotificationsEnabled = ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i10), packageName)).intValue() == 0;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            }
        }
        boolean zC = q.B.f17161e.c(context);
        zzcei zzceiVar = (zzcei) aVar;
        boolean z10 = zzceiVar.zzO().zzi() && zzceiVar.zzi() == null;
        if (zAreNotificationsEnabled && !zC && h0VarF != null && !z10 && ((Boolean) u.d.f17802c.zzb(zzbar.zzhK)).booleanValue()) {
            if (zzceiVar.zzO().zzi()) {
                zzean.zzh(zzceiVar.zzi(), null, h0VarF, this.zzf, this.zzb, this.zzc, str2, str);
            } else {
                ((zzcfn) aVar).zzaE(h0VarF, this.zzf, this.zzb, this.zzc, str2, str, 14);
            }
            zzdpi zzdpiVar2 = this.zzb;
            if (zzdpiVar2 != null) {
                zzean.zzc(context, zzdpiVar2, this.zzc, this.zzf, str2, "dialog_impression");
            }
            aVar.onAdClicked();
            return true;
        }
        this.zzf.zzc(str2);
        if (this.zzb != null) {
            HashMap map = new HashMap();
            if (!zAreNotificationsEnabled) {
                str3 = "notifications_disabled";
            } else if (zC) {
                str3 = "notification_channel_disabled";
            } else if (h0VarF == null) {
                str3 = "work_manager_unavailable";
            } else if (((Boolean) u.d.f17802c.zzb(zzbar.zzhK)).booleanValue()) {
                if (z10) {
                    str3 = "fullscreen_no_activity";
                }
                zzean.zzd(context, this.zzb, this.zzc, this.zzf, str2, "dialog_not_shown", map);
            } else {
                str3 = "notification_flow_disabled";
            }
            map.put("dialog_not_shown_reason", str3);
            zzean.zzd(context, this.zzb, this.zzc, this.zzf, str2, "dialog_not_shown", map);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(int i10) {
        if (this.zzb == null) {
            return;
        }
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
            zzdph zzdphVarZza = this.zzb.zza();
            zzdphVarZza.zzb("action", "cct_action");
            zzdphVarZza.zzb("cct_open_status", zzbbr.zza(i10));
            zzdphVarZza.zzg();
            return;
        }
        zzfdk zzfdkVar = this.zzc;
        String strZza = zzbbr.zza(i10);
        zzfdj zzfdjVarZzb = zzfdj.zzb("cct_action");
        zzfdjVarZzb.zza("cct_open_status", strZza);
        zzfdkVar.zzb(zzfdjVarZzb);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x02fe  */
    @Override // com.google.android.gms.internal.ads.zzbhp
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final void zza(wa.a aVar, Map map) {
        String str;
        boolean z10;
        zzcei zzceiVar = (zzcei) aVar;
        String strZzc = zzbxh.zzc((String) map.get("u"), zzceiVar.getContext(), true);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            zzbza.zzj("Action missing from an open GMSG.");
            return;
        }
        va.b bVar = this.zza;
        if (bVar != null && !bVar.b()) {
            this.zza.a(strZzc);
            return;
        }
        zzeyc zzeycVarZzD = zzceiVar.zzD();
        zzeyf zzeyfVarZzP = zzceiVar.zzP();
        boolean z11 = false;
        if (zzeycVarZzD == null || zzeyfVarZzP == null) {
            str = "";
            z10 = false;
        } else {
            z10 = zzeycVarZzD.zzaj;
            str = zzeyfVarZzP.zzb;
        }
        zzbaj zzbajVar = zzbar.zzjd;
        u uVar = u.d;
        boolean z12 = (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("0")) ? false : true;
        if ("expand".equalsIgnoreCase(str2)) {
            if (zzceiVar.zzaA()) {
                zzbza.zzj("Cannot expand WebView that is already expanded.");
                return;
            } else {
                zzi(false);
                ((zzcfn) aVar).zzaF(zzf(map), zzb(map), z12);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            zzi(false);
            if (strZzc != null) {
                ((zzcfn) aVar).zzaG(zzf(map), zzb(map), strZzc, z12);
                return;
            } else {
                ((zzcfn) aVar).zzaH(zzf(map), zzb(map), (String) map.get("html"), (String) map.get("baseurl"), z12);
                return;
            }
        }
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            Context context = zzceiVar.getContext();
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzed)).booleanValue()) {
                if (((Boolean) uVar.f17802c.zzb(zzbar.zzej)).booleanValue()) {
                    x0.a("User opt out chrome custom tab.");
                } else {
                    if (!((Boolean) uVar.f17802c.zzb(zzbar.zzeh)).booleanValue()) {
                        z11 = true;
                        break;
                    }
                    String str3 = (String) uVar.f17802c.zzb(zzbar.zzei);
                    if (!str3.isEmpty() && context != null) {
                        String packageName = context.getPackageName();
                        Iterator it = zzfoh.zzc(zzfng.zzc(';')).zzd(str3).iterator();
                        while (it.hasNext()) {
                            if (((String) it.next()).equals(packageName)) {
                                z11 = true;
                                break;
                            }
                        }
                    }
                }
            }
            boolean zZzg = zzbbs.zzg(zzceiVar.getContext());
            if (z11) {
                if (zZzg) {
                    zzi(true);
                    if (TextUtils.isEmpty(strZzc)) {
                        zzbza.zzj("Cannot open browser with null or empty url");
                        zzk(7);
                        return;
                    }
                    Uri uriZzd = zzd(zzc(zzceiVar.getContext(), zzceiVar.zzI(), Uri.parse(strZzc), zzceiVar.zzF(), zzceiVar.zzi()));
                    if (z10 && this.zzf != null && zzj(aVar, zzceiVar.getContext(), uriZzd.toString(), str)) {
                        return;
                    }
                    this.zzg = new zzbhw(this);
                    ((zzcfn) aVar).zzaD(new g(null, uriZzd.toString(), null, null, null, null, null, null, new sb.b(this.zzg).asBinder(), true), z12);
                    return;
                }
                zzk(4);
            }
            map.put("use_first_package", "true");
            map.put("use_running_process", "true");
            zzh(aVar, map, z10, str, z12);
            return;
        }
        if ("app".equalsIgnoreCase(str2) && "true".equalsIgnoreCase((String) map.get("system_browser"))) {
            zzh(aVar, map, z10, str, z12);
            return;
        }
        if ("open_app".equalsIgnoreCase(str2)) {
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzhC)).booleanValue()) {
                zzi(true);
                String str4 = (String) map.get("p");
                if (str4 == null) {
                    zzbza.zzj("Package name missing from open app action.");
                    return;
                }
                if (z10 && this.zzf != null && zzj(aVar, zzceiVar.getContext(), str4, str)) {
                    return;
                }
                PackageManager packageManager = zzceiVar.getContext().getPackageManager();
                if (packageManager == null) {
                    zzbza.zzj("Cannot get package manager from open app action.");
                    return;
                }
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str4);
                if (launchIntentForPackage != null) {
                    ((zzcfn) aVar).zzaD(new g(launchIntentForPackage, this.zzg), z12);
                    return;
                }
                return;
            }
            return;
        }
        zzi(true);
        String str5 = (String) map.get("intent_url");
        Intent uri = null;
        if (!TextUtils.isEmpty(str5)) {
            try {
                uri = Intent.parseUri(str5, 0);
            } catch (URISyntaxException e4) {
                zzbza.zzh("Error parsing the url: ".concat(String.valueOf(str5)), e4);
            }
        }
        Intent intent = uri;
        if (intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            if (!Uri.EMPTY.equals(data)) {
                Uri uriZzd2 = zzd(zzc(zzceiVar.getContext(), zzceiVar.zzI(), data, zzceiVar.zzF(), zzceiVar.zzi()));
                if (TextUtils.isEmpty(intent.getType())) {
                    intent.setData(uriZzd2);
                } else {
                    if (((Boolean) u.d.f17802c.zzb(zzbar.zzhD)).booleanValue()) {
                        intent.setDataAndType(uriZzd2, intent.getType());
                    } else {
                        intent.setData(uriZzd2);
                    }
                }
            }
        }
        boolean z13 = ((Boolean) u.d.f17802c.zzb(zzbar.zzhO)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map.containsKey("event_id");
        HashMap map2 = new HashMap();
        if (z13) {
            this.zzg = new zzbhx(this, z12, aVar, map2, map);
            z12 = false;
        }
        if (intent != null) {
            if (!z10 || this.zzf == null || !zzj(aVar, zzceiVar.getContext(), intent.getData().toString(), str)) {
                ((zzcfn) aVar).zzaD(new g(intent, this.zzg), z12);
                return;
            } else {
                if (z13) {
                    map2.put((String) map.get("event_id"), Boolean.TRUE);
                    ((zzbki) aVar).zzd("openIntentAsync", map2);
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(strZzc)) {
            strZzc = zzd(zzc(zzceiVar.getContext(), zzceiVar.zzI(), Uri.parse(strZzc), zzceiVar.zzF(), zzceiVar.zzi())).toString();
        }
        if (!z10 || this.zzf == null || !zzj(aVar, zzceiVar.getContext(), strZzc, str)) {
            ((zzcfn) aVar).zzaD(new g((String) map.get("i"), strZzc, (String) map.get(ADRequestList.ORDER_M), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), this.zzg), z12);
        } else if (z13) {
            map2.put((String) map.get("event_id"), Boolean.TRUE);
            ((zzbki) aVar).zzd("openIntentAsync", map2);
        }
    }
}
