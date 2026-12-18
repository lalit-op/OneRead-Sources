package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONObject;
import va.q;
import wa.g1;
import wa.o3;
import wa.s1;
import wa.u;
import ya.h1;
import ya.o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcks extends g1 {
    private final Context zza;
    private final zzbzg zzb;
    private final zzdnd zzc;
    private final zzeav zzd;
    private final zzegx zze;
    private final zzdrk zzf;
    private final zzbxf zzg;
    private final zzdni zzh;
    private final zzdsf zzi;
    private final zzbde zzj;
    private final zzfep zzk;
    private final zzezq zzl;
    private final zzbas zzm;

    @GuardedBy("this")
    private boolean zzn = false;

    public zzcks(Context context, zzbzg zzbzgVar, zzdnd zzdndVar, zzeav zzeavVar, zzegx zzegxVar, zzdrk zzdrkVar, zzbxf zzbxfVar, zzdni zzdniVar, zzdsf zzdsfVar, zzbde zzbdeVar, zzfep zzfepVar, zzezq zzezqVar, zzbas zzbasVar) {
        this.zza = context;
        this.zzb = zzbzgVar;
        this.zzc = zzdndVar;
        this.zzd = zzeavVar;
        this.zze = zzegxVar;
        this.zzf = zzdrkVar;
        this.zzg = zzbxfVar;
        this.zzh = zzdniVar;
        this.zzi = zzdsfVar;
        this.zzj = zzbdeVar;
        this.zzk = zzfepVar;
        this.zzl = zzezqVar;
        this.zzm = zzbasVar;
    }

    public final void zzb() {
        q qVar = q.B;
        if (qVar.f17163g.zzh().zzO()) {
            if (qVar.f17169m.f(this.zza, qVar.f17163g.zzh().zzl(), this.zzb.zza)) {
                return;
            }
            qVar.f17163g.zzh().c(false);
            qVar.f17163g.zzh().zzA("");
        }
    }

    public final void zzc(Runnable runnable) {
        l.d("Adapters must be initialized on the main thread.");
        Map mapZze = q.B.f17163g.zzh().zzh().zze();
        if (mapZze.isEmpty()) {
            return;
        }
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                zzbza.zzk("Could not initialize rewarded ads.", th2);
                return;
            }
        }
        if (this.zzc.zzd()) {
            HashMap map = new HashMap();
            Iterator it = mapZze.values().iterator();
            while (it.hasNext()) {
                for (zzbmz zzbmzVar : ((zzbna) it.next()).zza) {
                    String str = zzbmzVar.zzk;
                    for (String str2 : zzbmzVar.zzc) {
                        if (!map.containsKey(str2)) {
                            map.put(str2, new ArrayList());
                        }
                        if (str != null) {
                            ((List) map.get(str2)).add(str);
                        }
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                try {
                    zzeaw zzeawVarZza = this.zzd.zza(str3, jSONObject);
                    if (zzeawVarZza != null) {
                        zzezs zzezsVar = (zzezs) zzeawVarZza.zzb;
                        if (!zzezsVar.zzC() && zzezsVar.zzB()) {
                            zzezsVar.zzj(this.zza, (zzecr) zzeawVarZza.zzc, (List) entry.getValue());
                            zzbza.zze("Initialized rewarded video mediation adapter " + str3);
                        }
                    }
                } catch (zzezc e4) {
                    zzbza.zzk("Failed to initialize rewarded video mediation adapter \"" + str3 + "\"", e4);
                }
            }
        }
    }

    public final /* synthetic */ void zzd() {
        zzfaa.zzb(this.zza, true);
    }

    @Override // wa.h1
    public final synchronized float zze() {
        return q.B.f17164h.a();
    }

    @Override // wa.h1
    public final String zzf() {
        return this.zzb.zza;
    }

    @Override // wa.h1
    public final List zzg() {
        return this.zzf.zzg();
    }

    @Override // wa.h1
    public final void zzh(String str) {
        this.zze.zzf(str);
    }

    @Override // wa.h1
    public final void zzi() {
        this.zzf.zzl();
    }

    @Override // wa.h1
    public final void zzj(boolean z10) throws RemoteException {
        try {
            zzfkw.zzi(this.zza).zzn(z10);
        } catch (IOException e4) {
            throw new RemoteException(e4.getMessage());
        }
    }

    @Override // wa.h1
    public final synchronized void zzk() {
        if (this.zzn) {
            zzbza.zzj("Mobile ads is initialized already.");
            return;
        }
        zzbar.zzc(this.zza);
        this.zzm.zza();
        q qVar = q.B;
        qVar.f17163g.zzs(this.zza, this.zzb);
        qVar.f17165i.zzi(this.zza);
        this.zzn = true;
        this.zzf.zzr();
        this.zze.zzd();
        zzbaj zzbajVar = zzbar.zzdA;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            this.zzh.zzc();
        }
        this.zzi.zzg();
        if (((Boolean) uVar.f17802c.zzb(zzbar.zziu)).booleanValue()) {
            zzbzn.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcko
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzb();
                }
            });
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzjk)).booleanValue()) {
            zzbzn.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckn
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzw();
                }
            });
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzcu)).booleanValue()) {
            zzbzn.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckp
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzd();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // wa.h1
    public final void zzl(String str, sb.a aVar) {
        String strA;
        Runnable runnable;
        zzbar.zzc(this.zza);
        zzbaj zzbajVar = zzbar.zzdE;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            h1 h1Var = q.B.f17160c;
            strA = h1.A(this.zza);
        } else {
            strA = "";
        }
        boolean z10 = true;
        String str2 = true == TextUtils.isEmpty(strA) ? str : strA;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        zzbaj zzbajVar2 = zzbar.zzdz;
        zzbap zzbapVar = uVar.f17802c;
        boolean zBooleanValue = ((Boolean) zzbapVar.zzb(zzbajVar2)).booleanValue();
        zzbaj zzbajVar3 = zzbar.zzaK;
        boolean zBooleanValue2 = zBooleanValue | ((Boolean) zzbapVar.zzb(zzbajVar3)).booleanValue();
        if (((Boolean) zzbapVar.zzb(zzbajVar3)).booleanValue()) {
            final Runnable runnable2 = (Runnable) sb.b.I(aVar);
            runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzckq
                @Override // java.lang.Runnable
                public final void run() {
                    final zzcks zzcksVar = this.zza;
                    final Runnable runnable3 = runnable2;
                    zzbzn.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckr
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzcksVar.zzc(runnable3);
                        }
                    });
                }
            };
        } else {
            runnable = null;
            z10 = zBooleanValue2;
        }
        zzckq zzckqVar = runnable;
        if (z10) {
            q.B.f17167k.a(this.zza, this.zzb, true, null, str2, null, zzckqVar, this.zzk);
        }
    }

    @Override // wa.h1
    public final void zzm(s1 s1Var) {
        this.zzi.zzh(s1Var, zzdse.API);
    }

    @Override // wa.h1
    public final void zzn(sb.a aVar, String str) {
        String str2;
        if (aVar == null) {
            str2 = "Wrapped context is null. Failed to open debug menu.";
        } else {
            Context context = (Context) sb.b.I(aVar);
            if (context != null) {
                o oVar = new o(context);
                oVar.d = str;
                oVar.f19195e = this.zzb.zza;
                oVar.b();
                return;
            }
            str2 = "Context is null. Failed to open debug menu.";
        }
        zzbza.zzg(str2);
    }

    @Override // wa.h1
    public final void zzo(zzbnf zzbnfVar) {
        this.zzl.zze(zzbnfVar);
    }

    @Override // wa.h1
    public final synchronized void zzp(boolean z10) {
        q.B.f17164h.b(z10);
    }

    @Override // wa.h1
    public final synchronized void zzq(float f10) {
        q.B.f17164h.c(f10);
    }

    @Override // wa.h1
    public final synchronized void zzr(String str) {
        zzbar.zzc(this.zza);
        if (!TextUtils.isEmpty(str)) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzdz)).booleanValue()) {
                q.B.f17167k.a(this.zza, this.zzb, true, null, str, null, null, this.zzk);
            }
        }
    }

    @Override // wa.h1
    public final void zzs(zzbjs zzbjsVar) {
        this.zzf.zzs(zzbjsVar);
    }

    @Override // wa.h1
    public final void zzt(String str) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziD)).booleanValue()) {
            q.B.f17163g.zzw(str);
        }
    }

    @Override // wa.h1
    public final void zzu(o3 o3Var) {
        this.zzg.zzq(this.zza, o3Var);
    }

    @Override // wa.h1
    public final synchronized boolean zzv() {
        return q.B.f17164h.d();
    }

    public final /* synthetic */ void zzw() {
        this.zzj.zza(new zzbsk());
    }
}
