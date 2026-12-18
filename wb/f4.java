package wb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzeh;
import com.google.android.gms.internal.measurement.zzei;
import com.google.android.gms.internal.measurement.zzej;
import com.google.android.gms.internal.measurement.zzek;
import com.google.android.gms.internal.measurement.zzel;
import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzet;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.internal.measurement.zzfc;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzfj;
import com.google.android.gms.internal.measurement.zzgr;
import com.google.android.gms.internal.measurement.zzgt;
import com.google.android.gms.internal.measurement.zzll;
import com.google.android.gms.internal.measurement.zzt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends z6 implements e {
    public final t3.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t3.b f17975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t3.b f17976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t3.b f17977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t3.b f17978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t3.b f17979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e4 f17980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c2.a f17981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t3.b f17982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t3.b f17983m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t3.b f17984n;

    public f4(d7 d7Var) {
        super(d7Var);
        this.d = new t3.b();
        this.f17975e = new t3.b();
        this.f17976f = new t3.b();
        this.f17977g = new t3.b();
        this.f17978h = new t3.b();
        this.f17982l = new t3.b();
        this.f17983m = new t3.b();
        this.f17984n = new t3.b();
        this.f17979i = new t3.b();
        this.f17980j = new e4(this);
        this.f17981k = new c2.a(this);
    }

    public static final t3.b k(zzff zzffVar) {
        t3.b bVar = new t3.b();
        if (zzffVar != null) {
            for (zzfj zzfjVar : zzffVar.zzp()) {
                bVar.put(zzfjVar.zzb(), zzfjVar.zzc());
            }
        }
        return bVar;
    }

    @Override // wb.e
    public final String d(String str, String str2) throws Throwable {
        b();
        i(str);
        Map map = (Map) this.d.getOrDefault(str, null);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // wb.z6
    public final void f() {
    }

    public final zzff g(String str, byte[] bArr) {
        l4 l4Var = this.f18367a;
        if (bArr == null) {
            return zzff.zzg();
        }
        try {
            zzff zzffVar = (zzff) ((zzfe) f7.u(zzff.zze(), bArr)).zzaD();
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.c(zzffVar.zzu() ? Long.valueOf(zzffVar.zzc()) : null, "Parsed config. version, gmp_app_id", zzffVar.zzt() ? zzffVar.zzh() : null);
            return zzffVar;
        } catch (zzll | RuntimeException e4) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18038i.c(i3.l(str), "Unable to merge remote config. appId", e4);
            return zzff.zzg();
        }
    }

    public final void h(String str, zzfe zzfeVar) {
        HashSet hashSet = new HashSet();
        t3.b bVar = new t3.b();
        t3.b bVar2 = new t3.b();
        t3.b bVar3 = new t3.b();
        Iterator it = zzfeVar.zzg().iterator();
        while (it.hasNext()) {
            hashSet.add(((zzfb) it.next()).zzb());
        }
        for (int i10 = 0; i10 < zzfeVar.zza(); i10++) {
            zzfc zzfcVar = (zzfc) zzfeVar.zzb(i10).zzbB();
            boolean zIsEmpty = zzfcVar.zzc().isEmpty();
            l4 l4Var = this.f18367a;
            if (zIsEmpty) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.a("EventConfig contained null event name");
            } else {
                String strZzc = zzfcVar.zzc();
                String strS0 = a.m.S0(zzfcVar.zzc(), a0.b.Y, a0.b.f88a0);
                if (!TextUtils.isEmpty(strS0)) {
                    zzfcVar.zzb(strS0);
                    zzfeVar.zzd(i10, zzfcVar);
                }
                if (zzfcVar.zzf() && zzfcVar.zzd()) {
                    bVar.put(strZzc, Boolean.TRUE);
                }
                if (zzfcVar.zzg() && zzfcVar.zze()) {
                    bVar2.put(zzfcVar.zzc(), Boolean.TRUE);
                }
                if (zzfcVar.zzh()) {
                    if (zzfcVar.zza() < 2 || zzfcVar.zza() > 65535) {
                        i3 i3Var2 = l4Var.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18038i.c(zzfcVar.zzc(), "Invalid sampling rate. Event name, sample rate", Integer.valueOf(zzfcVar.zza()));
                    } else {
                        bVar3.put(zzfcVar.zzc(), Integer.valueOf(zzfcVar.zza()));
                    }
                }
            }
        }
        this.f17975e.put(str, hashSet);
        this.f17976f.put(str, bVar);
        this.f17977g.put(str, bVar2);
        this.f17979i.put(str, bVar3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x010e  */
    public final void i(String str) throws Throwable {
        Cursor cursorQuery;
        t2.c cVar;
        t3.b bVar;
        t3.b bVar2;
        t3.b bVar3;
        t3.b bVar4;
        c();
        b();
        com.google.android.gms.common.internal.l.e(str);
        t3.b bVar5 = this.f17978h;
        Cursor cursor = null;
        if (bVar5.getOrDefault(str, null) == 0) {
            j jVar = this.f18495b.f17928c;
            d7.D(jVar);
            l4 l4Var = jVar.f18367a;
            com.google.android.gms.common.internal.l.e(str);
            jVar.b();
            jVar.c();
            try {
                cursorQuery = jVar.v().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (cursorQuery.moveToNext()) {
                                i3 i3Var = l4Var.f18131i;
                                l4.g(i3Var);
                                i3Var.f18035f.b(i3.l(str), "Got multiple records for app config, expected one. appId");
                            }
                            if (blob != null) {
                                cVar = new t2.c(blob, string, string2);
                                cursorQuery.close();
                            }
                            bVar = this.f17984n;
                            bVar2 = this.f17983m;
                            bVar3 = this.f17982l;
                            bVar4 = this.d;
                            if (cVar != null) {
                                zzfe zzfeVar = (zzfe) g(str, (byte[]) cVar.f16159a).zzbB();
                                h(str, zzfeVar);
                                bVar4.put(str, k((zzff) zzfeVar.zzaD()));
                                bVar5.put(str, (zzff) zzfeVar.zzaD());
                                j(str, (zzff) zzfeVar.zzaD());
                                bVar3.put(str, zzfeVar.zze());
                                bVar2.put(str, (String) cVar.f16160b);
                                bVar.put(str, (String) cVar.f16161c);
                                return;
                            }
                            bVar4.put(str, null);
                            this.f17976f.put(str, null);
                            this.f17975e.put(str, null);
                            this.f17977g.put(str, null);
                            bVar5.put(str, null);
                            bVar3.put(str, null);
                            bVar2.put(str, null);
                            bVar.put(str, null);
                            this.f17979i.put(str, null);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                    i3 i3Var2 = l4Var.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18035f.c(i3.l(str), "Error querying remote config. appId", e);
                    if (cursorQuery != null) {
                    }
                    cVar = null;
                    bVar = this.f17984n;
                    bVar2 = this.f17983m;
                    bVar3 = this.f17982l;
                    bVar4 = this.d;
                    if (cVar != null) {
                        zzfe zzfeVar2 = (zzfe) g(str, (byte[]) cVar.f16159a).zzbB();
                        h(str, zzfeVar2);
                        bVar4.put(str, k((zzff) zzfeVar2.zzaD()));
                        bVar5.put(str, (zzff) zzfeVar2.zzaD());
                        j(str, (zzff) zzfeVar2.zzaD());
                        bVar3.put(str, zzfeVar2.zze());
                        bVar2.put(str, (String) cVar.f16160b);
                        bVar.put(str, (String) cVar.f16161c);
                        return;
                    }
                    bVar4.put(str, null);
                    this.f17976f.put(str, null);
                    this.f17975e.put(str, null);
                    this.f17977g.put(str, null);
                    bVar5.put(str, null);
                    bVar3.put(str, null);
                    bVar2.put(str, null);
                    bVar.put(str, null);
                    this.f17979i.put(str, null);
                }
            } catch (SQLiteException e10) {
                e = e10;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            cursorQuery.close();
            cVar = null;
            bVar = this.f17984n;
            bVar2 = this.f17983m;
            bVar3 = this.f17982l;
            bVar4 = this.d;
            if (cVar != null) {
                zzfe zzfeVar3 = (zzfe) g(str, (byte[]) cVar.f16159a).zzbB();
                h(str, zzfeVar3);
                bVar4.put(str, k((zzff) zzfeVar3.zzaD()));
                bVar5.put(str, (zzff) zzfeVar3.zzaD());
                j(str, (zzff) zzfeVar3.zzaD());
                bVar3.put(str, zzfeVar3.zze());
                bVar2.put(str, (String) cVar.f16160b);
                bVar.put(str, (String) cVar.f16161c);
                return;
            }
            bVar4.put(str, null);
            this.f17976f.put(str, null);
            this.f17975e.put(str, null);
            this.f17977g.put(str, null);
            bVar5.put(str, null);
            bVar3.put(str, null);
            bVar2.put(str, null);
            bVar.put(str, null);
            this.f17979i.put(str, null);
        }
    }

    public final void j(String str, zzff zzffVar) {
        int iZza = zzffVar.zza();
        e4 e4Var = this.f17980j;
        if (iZza == 0) {
            e4Var.remove(str);
            return;
        }
        l4 l4Var = this.f18367a;
        i3 i3Var = l4Var.f18131i;
        i3 i3Var2 = l4Var.f18131i;
        l4.g(i3Var);
        i3Var.f18043n.b(Integer.valueOf(zzffVar.zza()), "EES programs found");
        zzgt zzgtVar = (zzgt) zzffVar.zzo().get(0);
        try {
            zzc zzcVar = new zzc();
            int i10 = 1;
            zzcVar.zzd("internal.remoteConfig", new ya.r0(i10, this, str));
            zzcVar.zzd("internal.appMetadata", new com.google.android.gms.ads.nonagon.signalgeneration.f0(i10, this, str));
            zzcVar.zzd("internal.logger", new Callable() { // from class: wb.d4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new zzt(this.f17920a.f17981k);
                }
            });
            zzcVar.zzc(zzgtVar);
            e4Var.put(str, zzcVar);
            l4.g(i3Var2);
            i3Var2.f18043n.c(str, "EES program loaded for appId, activities", Integer.valueOf(zzgtVar.zza().zza()));
            for (zzgr zzgrVar : zzgtVar.zza().zzd()) {
                l4.g(i3Var2);
                i3Var2.f18043n.b(zzgrVar.zzb(), "EES program activity");
            }
        } catch (zzd unused) {
            l4.g(i3Var2);
            i3Var2.f18035f.b(str, "Failed to load EES program. appId");
        }
    }

    public final int l(String str, String str2) throws Throwable {
        Integer num;
        b();
        i(str);
        Map map = (Map) this.f17979i.getOrDefault(str, null);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzff m(String str) throws Throwable {
        c();
        b();
        com.google.android.gms.common.internal.l.e(str);
        i(str);
        return (zzff) this.f17978h.getOrDefault(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n(String str) {
        zzff zzffVar;
        return (TextUtils.isEmpty(str) || (zzffVar = (zzff) this.f17978h.getOrDefault(str, null)) == null || zzffVar.zza() == 0) ? false : true;
    }

    public final boolean o(String str, String str2) throws Throwable {
        Boolean bool;
        b();
        i(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f17977g.getOrDefault(str, null);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean p(String str, String str2) throws Throwable {
        Boolean bool;
        b();
        i(str);
        if ("1".equals(d(str, "measurement.upload.blacklist_internal")) && k7.P(str2)) {
            return true;
        }
        if ("1".equals(d(str, "measurement.upload.blacklist_public")) && k7.Q(str2)) {
            return true;
        }
        Map map = (Map) this.f17976f.getOrDefault(str, null);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void q(String str, String str2, String str3, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        l4 l4Var;
        byte[] bArrZzbx;
        String str4;
        g3 g3Var;
        String str5;
        g3 g3Var2;
        String str6;
        zzfe zzfeVar;
        boolean z10;
        c();
        b();
        com.google.android.gms.common.internal.l.e(str);
        zzfe zzfeVar2 = (zzfe) g(str, bArr).zzbB();
        h(str, zzfeVar2);
        j(str, (zzff) zzfeVar2.zzaD());
        t3.b bVar = this.f17978h;
        bVar.put(str, (zzff) zzfeVar2.zzaD());
        this.f17982l.put(str, zzfeVar2.zze());
        this.f17983m.put(str, str2);
        this.f17984n.put(str, str3);
        this.d.put(str, k((zzff) zzfeVar2.zzaD()));
        d7 d7Var = this.f18495b;
        j jVar = d7Var.f17928c;
        d7.D(jVar);
        ArrayList<zzei> arrayList = new ArrayList(zzfeVar2.zzf());
        String str7 = "app_id=? and audience_id=?";
        int i10 = 0;
        while (i10 < arrayList.size()) {
            zzeh zzehVar = (zzeh) ((zzei) arrayList.get(i10)).zzbB();
            if (zzehVar.zza() != 0) {
                int i11 = 0;
                while (i11 < zzehVar.zza()) {
                    zzej zzejVar = (zzej) zzehVar.zze(i11).zzbB();
                    zzej zzejVar2 = (zzej) zzejVar.clone();
                    d7 d7Var2 = d7Var;
                    String strS0 = a.m.S0(zzejVar.zze(), a0.b.Y, a0.b.f88a0);
                    if (strS0 != null) {
                        zzejVar2.zzb(strS0);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z11 = z10;
                    int i12 = 0;
                    while (i12 < zzejVar.zza()) {
                        zzem zzemVarZzd = zzejVar.zzd(i12);
                        zzej zzejVar3 = zzejVar;
                        zzfe zzfeVar3 = zzfeVar2;
                        String str8 = str7;
                        String strS1 = a.m.S0(zzemVarZzd.zze(), a.m.F, a.m.G);
                        if (strS1 != null) {
                            zzel zzelVar = (zzel) zzemVarZzd.zzbB();
                            zzelVar.zza(strS1);
                            zzejVar2.zzc(i12, (zzem) zzelVar.zzaD());
                            z11 = true;
                        }
                        i12++;
                        zzejVar = zzejVar3;
                        zzfeVar2 = zzfeVar3;
                        str7 = str8;
                    }
                    zzfe zzfeVar4 = zzfeVar2;
                    String str9 = str7;
                    if (z11) {
                        zzehVar.zzc(i11, zzejVar2);
                        arrayList.set(i10, (zzei) zzehVar.zzaD());
                    }
                    i11++;
                    d7Var = d7Var2;
                    zzfeVar2 = zzfeVar4;
                    str7 = str9;
                }
                zzfeVar = zzfeVar2;
            } else {
                zzfeVar = zzfeVar2;
            }
            d7 d7Var3 = d7Var;
            String str10 = str7;
            if (zzehVar.zzb() != 0) {
                for (int i13 = 0; i13 < zzehVar.zzb(); i13++) {
                    zzet zzetVarZzf = zzehVar.zzf(i13);
                    String strS2 = a.m.S0(zzetVarZzf.zze(), rb.a.f15828b0, rb.a.c0);
                    if (strS2 != null) {
                        zzes zzesVar = (zzes) zzetVarZzf.zzbB();
                        zzesVar.zza(strS2);
                        zzehVar.zzd(i13, zzesVar);
                        arrayList.set(i10, (zzei) zzehVar.zzaD());
                    }
                }
            }
            i10++;
            bVar = bVar;
            d7Var = d7Var3;
            zzfeVar2 = zzfeVar;
            str7 = str10;
        }
        zzfe zzfeVar5 = zzfeVar2;
        t3.b bVar2 = bVar;
        d7 d7Var4 = d7Var;
        String str11 = str7;
        jVar.c();
        jVar.b();
        com.google.android.gms.common.internal.l.e(str);
        SQLiteDatabase sQLiteDatabaseV = jVar.v();
        sQLiteDatabaseV.beginTransaction();
        try {
            jVar.c();
            jVar.b();
            com.google.android.gms.common.internal.l.e(str);
            SQLiteDatabase sQLiteDatabaseV2 = jVar.v();
            sQLiteDatabaseV2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseV2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                l4Var = jVar.f18367a;
                if (!zHasNext) {
                    break;
                }
                zzei zzeiVar = (zzei) it.next();
                jVar.c();
                jVar.b();
                com.google.android.gms.common.internal.l.e(str);
                com.google.android.gms.common.internal.l.h(zzeiVar);
                if (zzeiVar.zzk()) {
                    int iZza = zzeiVar.zza();
                    Iterator it2 = zzeiVar.zzg().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            Iterator it3 = zzeiVar.zzh().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    Iterator it4 = zzeiVar.zzg().iterator();
                                    while (true) {
                                        Iterator it5 = it;
                                        String str12 = "app_id";
                                        if (it4.hasNext()) {
                                            zzek zzekVar = (zzek) it4.next();
                                            jVar.c();
                                            jVar.b();
                                            com.google.android.gms.common.internal.l.e(str);
                                            com.google.android.gms.common.internal.l.h(zzekVar);
                                            if (zzekVar.zzg().isEmpty()) {
                                                i3 i3Var = l4Var.f18131i;
                                                l4.g(i3Var);
                                                i3Var.f18038i.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", i3.l(str), Integer.valueOf(iZza), String.valueOf(zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null));
                                                sQLiteDatabase = sQLiteDatabaseV;
                                                try {
                                                    jVar.c();
                                                    jVar.b();
                                                    com.google.android.gms.common.internal.l.e(str);
                                                    SQLiteDatabase sQLiteDatabaseV3 = jVar.v();
                                                    str4 = str11;
                                                    sQLiteDatabaseV3.delete("property_filters", str4, new String[]{str, String.valueOf(iZza)});
                                                    sQLiteDatabaseV3.delete("event_filters", str4, new String[]{str, String.valueOf(iZza)});
                                                    str11 = str4;
                                                    it = it5;
                                                    sQLiteDatabaseV = sQLiteDatabase;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            } else {
                                                Iterator it6 = it4;
                                                byte[] bArrZzbx2 = zzekVar.zzbx();
                                                sQLiteDatabase = sQLiteDatabaseV;
                                                ContentValues contentValues = new ContentValues();
                                                contentValues.put("app_id", str);
                                                contentValues.put("audience_id", Integer.valueOf(iZza));
                                                contentValues.put("filter_id", zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null);
                                                contentValues.put("event_name", zzekVar.zzg());
                                                contentValues.put("session_scoped", zzekVar.zzq() ? Boolean.valueOf(zzekVar.zzn()) : null);
                                                contentValues.put("data", bArrZzbx2);
                                                try {
                                                    if (jVar.v().insertWithOnConflict("event_filters", null, contentValues, 5) == -1) {
                                                        i3 i3Var2 = l4Var.f18131i;
                                                        l4.g(i3Var2);
                                                        i3Var2.f18035f.b(i3.l(str), "Failed to insert event filter (got -1). appId");
                                                    }
                                                    it = it5;
                                                    it4 = it6;
                                                    sQLiteDatabaseV = sQLiteDatabase;
                                                } catch (SQLiteException e4) {
                                                    e = e4;
                                                    i3 i3Var3 = l4Var.f18131i;
                                                    l4.g(i3Var3);
                                                    g3Var = i3Var3.f18035f;
                                                    str5 = "Error storing event filter. appId";
                                                    g3Var.c(i3.l(str), str5, e);
                                                    jVar.c();
                                                    jVar.b();
                                                    com.google.android.gms.common.internal.l.e(str);
                                                    SQLiteDatabase sQLiteDatabaseV4 = jVar.v();
                                                    str4 = str11;
                                                    sQLiteDatabaseV4.delete("property_filters", str4, new String[]{str, String.valueOf(iZza)});
                                                    sQLiteDatabaseV4.delete("event_filters", str4, new String[]{str, String.valueOf(iZza)});
                                                    str11 = str4;
                                                    it = it5;
                                                    sQLiteDatabaseV = sQLiteDatabase;
                                                }
                                            }
                                        } else {
                                            sQLiteDatabase = sQLiteDatabaseV;
                                            Iterator it7 = zzeiVar.zzh().iterator();
                                            while (true) {
                                                if (it7.hasNext()) {
                                                    zzet zzetVar = (zzet) it7.next();
                                                    jVar.c();
                                                    jVar.b();
                                                    com.google.android.gms.common.internal.l.e(str);
                                                    com.google.android.gms.common.internal.l.h(zzetVar);
                                                    if (zzetVar.zze().isEmpty()) {
                                                        i3 i3Var4 = l4Var.f18131i;
                                                        l4.g(i3Var4);
                                                        i3Var4.f18038i.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", i3.l(str), Integer.valueOf(iZza), String.valueOf(zzetVar.zzj() ? Integer.valueOf(zzetVar.zza()) : null));
                                                    } else {
                                                        byte[] bArrZzbx3 = zzetVar.zzbx();
                                                        ContentValues contentValues2 = new ContentValues();
                                                        contentValues2.put(str12, str);
                                                        Iterator it8 = it7;
                                                        contentValues2.put("audience_id", Integer.valueOf(iZza));
                                                        contentValues2.put("filter_id", zzetVar.zzj() ? Integer.valueOf(zzetVar.zza()) : null);
                                                        String str13 = str12;
                                                        contentValues2.put("property_name", zzetVar.zze());
                                                        contentValues2.put("session_scoped", zzetVar.zzk() ? Boolean.valueOf(zzetVar.zzi()) : null);
                                                        contentValues2.put("data", bArrZzbx3);
                                                        try {
                                                            if (jVar.v().insertWithOnConflict("property_filters", null, contentValues2, 5) == -1) {
                                                                i3 i3Var5 = l4Var.f18131i;
                                                                l4.g(i3Var5);
                                                                i3Var5.f18035f.b(i3.l(str), "Failed to insert property filter (got -1). appId");
                                                            } else {
                                                                it7 = it8;
                                                                str12 = str13;
                                                            }
                                                        } catch (SQLiteException e10) {
                                                            e = e10;
                                                            i3 i3Var6 = l4Var.f18131i;
                                                            l4.g(i3Var6);
                                                            g3Var = i3Var6.f18035f;
                                                            str5 = "Error storing property filter. appId";
                                                            g3Var.c(i3.l(str), str5, e);
                                                        }
                                                    }
                                                    jVar.c();
                                                    jVar.b();
                                                    com.google.android.gms.common.internal.l.e(str);
                                                    SQLiteDatabase sQLiteDatabaseV5 = jVar.v();
                                                    str4 = str11;
                                                    sQLiteDatabaseV5.delete("property_filters", str4, new String[]{str, String.valueOf(iZza)});
                                                    sQLiteDatabaseV5.delete("event_filters", str4, new String[]{str, String.valueOf(iZza)});
                                                } else {
                                                    str4 = str11;
                                                }
                                                str11 = str4;
                                                it = it5;
                                                sQLiteDatabaseV = sQLiteDatabase;
                                            }
                                        }
                                    }
                                } else if (!((zzet) it3.next()).zzj()) {
                                    i3 i3Var7 = l4Var.f18131i;
                                    l4.g(i3Var7);
                                    g3Var2 = i3Var7.f18038i;
                                    str6 = "Property filter with no ID. Audience definition ignored. appId, audienceId";
                                }
                            }
                        } else if (!((zzek) it2.next()).zzp()) {
                            i3 i3Var8 = l4Var.f18131i;
                            l4.g(i3Var8);
                            g3Var2 = i3Var8.f18038i;
                            str6 = "Event filter with no ID. Audience definition ignored. appId, audienceId";
                        }
                        g3Var2.c(i3.l(str), str6, Integer.valueOf(iZza));
                    }
                } else {
                    i3 i3Var9 = l4Var.f18131i;
                    l4.g(i3Var9);
                    i3Var9.f18038i.b(i3.l(str), "Audience with no ID. appId");
                }
                th = th2;
                sQLiteDatabase.endTransaction();
                throw th;
            }
            sQLiteDatabase = sQLiteDatabaseV;
            ArrayList arrayList2 = new ArrayList();
            for (zzei zzeiVar2 : arrayList) {
                arrayList2.add(zzeiVar2.zzk() ? Integer.valueOf(zzeiVar2.zza()) : null);
            }
            com.google.android.gms.common.internal.l.e(str);
            jVar.c();
            jVar.b();
            SQLiteDatabase sQLiteDatabaseV6 = jVar.v();
            try {
                long jQ = jVar.q("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, l4Var.f18129g.e(str, w2.G)));
                if (jQ > iMax) {
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            sQLiteDatabaseV6.delete("audience_filter_values", "audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in " + ("(" + TextUtils.join(",", arrayList3) + ")") + " order by rowid desc limit -1 offset ?)", new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList2.get(i14);
                        if (num == null) {
                            break;
                        }
                        arrayList3.add(Integer.toString(num.intValue()));
                        i14++;
                    }
                }
            } catch (SQLiteException e11) {
                i3 i3Var10 = l4Var.f18131i;
                l4.g(i3Var10);
                i3Var10.f18035f.c(i3.l(str), "Database error querying filters. appId", e11);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            try {
                zzfeVar5.zzc();
                bArrZzbx = ((zzff) zzfeVar5.zzaD()).zzbx();
            } catch (RuntimeException e12) {
                i3 i3Var11 = this.f18367a.f18131i;
                l4.g(i3Var11);
                i3Var11.f18038i.c(i3.l(str), "Unable to serialize reduced-size config. Storing full config instead. appId", e12);
                bArrZzbx = bArr;
            }
            j jVar2 = d7Var4.f17928c;
            d7.D(jVar2);
            l4 l4Var2 = jVar2.f18367a;
            com.google.android.gms.common.internal.l.e(str);
            jVar2.b();
            jVar2.c();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("remote_config", bArrZzbx);
            contentValues3.put("config_last_modified_time", str2);
            contentValues3.put("e_tag", str3);
            try {
                if (jVar2.v().update("apps", contentValues3, "app_id = ?", new String[]{str}) == 0) {
                    i3 i3Var12 = l4Var2.f18131i;
                    l4.g(i3Var12);
                    i3Var12.f18035f.b(i3.l(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e13) {
                i3 i3Var13 = l4Var2.f18131i;
                l4.g(i3Var13);
                i3Var13.f18035f.c(i3.l(str), "Error storing remote config. appId", e13);
            }
            bVar2.put(str, (zzff) zzfeVar5.zzaD());
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = sQLiteDatabaseV;
        }
    }
}
