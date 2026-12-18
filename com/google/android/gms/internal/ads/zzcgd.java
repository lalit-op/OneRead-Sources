package com.google.android.gms.internal.ads;

import alldocumentreader.office.viewer.filereader.utils.o;
import android.content.Context;
import com.google.android.gms.ads.nonagon.signalgeneration.s;
import com.google.android.gms.ads.nonagon.signalgeneration.w;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcgd implements zzclp {

    @GuardedBy("AppComponent.class")
    @Nullable
    private static zzcgd zza;

    private static synchronized zzcgd zzC(Context context, @Nullable zzbnf zzbnfVar, int i10, boolean z10, int i11, zzchg zzchgVar) {
        zzcgd zzcgdVar = zza;
        if (zzcgdVar != null) {
            return zzcgdVar;
        }
        zzbar.zzc(context);
        zzezq zzezqVarZzd = zzezq.zzd(context);
        zzbzg zzbzgVarZzc = zzezqVarZzd.zzc(ModuleDescriptor.MODULE_VERSION, false, i11);
        zzezqVarZzd.zze(zzbnfVar);
        zzciu zzciuVar = new zzciu(null);
        zzcge zzcgeVar = new zzcge();
        zzcgeVar.zzd(zzbzgVarZzc);
        zzcgeVar.zzc(context);
        zzciuVar.zzb(new zzcgg(zzcgeVar, null));
        zzciuVar.zzc(new zzckh(zzchgVar, null));
        zzcgd zzcgdVarZza = zzciuVar.zza();
        q qVar = q.B;
        qVar.f17163g.zzs(context, zzbzgVarZzc);
        qVar.f17165i.zzi(context);
        qVar.f17160c.w(context);
        qVar.f17160c.v(context);
        o.t(context);
        qVar.f17162f.zzd(context);
        qVar.f17179y.a(context);
        zzbxg.zzd(context);
        zzbaj zzbajVar = zzbar.zzfL;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzas)).booleanValue()) {
                new zzdzx(context, zzbzgVarZzc, new zzawe(new zzawk(context)), new zzdzb(new zzdyx(context), zzcgdVarZza.zzz()), UUID.randomUUID().toString(), zzcgdVarZza.zzx()).zzb(qVar.f17163g.zzh().zzP());
            }
        }
        zza = zzcgdVarZza;
        return zzcgdVarZza;
    }

    public static zzcgd zza(Context context, @Nullable zzbnf zzbnfVar, int i10) {
        return zzC(context, zzbnfVar, ModuleDescriptor.MODULE_VERSION, false, i10, new zzchg());
    }

    public abstract Executor zzA();

    public abstract ScheduledExecutorService zzB();

    public abstract zzcks zzb();

    public abstract zzcnx zzc();

    public abstract zzcpg zzd();

    public abstract zzcxd zze();

    public abstract zzddv zzf();

    public abstract zzder zzg();

    public abstract zzdly zzh();

    public abstract zzdqq zzi();

    public abstract zzdsf zzj();

    public abstract zzdsz zzk();

    public abstract zzean zzl();

    public abstract s zzm();

    public abstract w zzn();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.c zzo();

    @Override // com.google.android.gms.internal.ads.zzclp
    public final zzeqf zzp(zzbtn zzbtnVar, int i10) {
        return zzq(new zzesh(zzbtnVar, i10));
    }

    public abstract zzeqf zzq(zzesh zzeshVar);

    public abstract zzetc zzr();

    public abstract zzeuq zzs();

    public abstract zzewh zzt();

    public abstract zzexv zzu();

    public abstract zzezj zzv();

    public abstract zzezt zzw();

    public abstract zzfdk zzx();

    public abstract zzfep zzy();

    public abstract zzfuu zzz();
}
