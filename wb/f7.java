package wb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzet;
import com.google.android.gms.internal.measurement.zzey;
import com.google.android.gms.internal.measurement.zzfp;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzgi;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzgm;
import com.google.android.gms.internal.measurement.zzkn;
import com.google.android.gms.internal.measurement.zzkx;
import com.google.android.gms.internal.measurement.zzmh;
import com.google.android.gms.internal.measurement.zzpw;
import com.google.android.gms.internal.measurement.zzqr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class f7 extends z6 {
    public f7(d7 d7Var) {
        super(d7Var);
    }

    public static boolean B(int i10, List list) {
        if (i10 < list.size() * 64) {
            return ((1 << (i10 % 64)) & ((Long) list.get(i10 / 64)).longValue()) != 0;
        }
        return false;
    }

    public static boolean D(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static final void F(zzfs zzfsVar, String str, Long l10) {
        List listZzp = zzfsVar.zzp();
        int i10 = 0;
        while (true) {
            if (i10 >= listZzp.size()) {
                i10 = -1;
                break;
            } else if (str.equals(((zzfx) listZzp.get(i10)).zzg())) {
                break;
            } else {
                i10++;
            }
        }
        zzfw zzfwVarZze = zzfx.zze();
        zzfwVarZze.zzj(str);
        if (l10 instanceof Long) {
            zzfwVarZze.zzi(l10.longValue());
        }
        if (i10 >= 0) {
            zzfsVar.zzj(i10, zzfwVarZze);
        } else {
            zzfsVar.zze(zzfwVarZze);
        }
    }

    public static final zzfx g(zzft zzftVar, String str) {
        for (zzfx zzfxVar : zzftVar.zzi()) {
            if (zzfxVar.zzg().equals(str)) {
                return zzfxVar;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v9, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable h(zzft zzftVar, String str) {
        zzfx zzfxVarG = g(zzftVar, str);
        if (zzfxVarG == null) {
            return null;
        }
        if (zzfxVarG.zzy()) {
            return zzfxVarG.zzh();
        }
        if (zzfxVarG.zzw()) {
            return Long.valueOf(zzfxVarG.zzd());
        }
        if (zzfxVarG.zzu()) {
            return Double.valueOf(zzfxVarG.zza());
        }
        if (zzfxVarG.zzc() <= 0) {
            return null;
        }
        List<zzfx> listZzi = zzfxVarG.zzi();
        ArrayList arrayList = new ArrayList();
        for (zzfx zzfxVar : listZzi) {
            if (zzfxVar != null) {
                Bundle bundle = new Bundle();
                for (zzfx zzfxVar2 : zzfxVar.zzi()) {
                    if (zzfxVar2.zzy()) {
                        bundle.putString(zzfxVar2.zzg(), zzfxVar2.zzh());
                    } else if (zzfxVar2.zzw()) {
                        bundle.putLong(zzfxVar2.zzg(), zzfxVar2.zzd());
                    } else if (zzfxVar2.zzu()) {
                        bundle.putDouble(zzfxVar2.zzg(), zzfxVar2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static final void k(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    public static final String l(boolean z10, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("Dynamic ");
        }
        if (z11) {
            sb2.append("Sequence ");
        }
        if (z12) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    public static final void m(StringBuilder sb2, String str, zzgi zzgiVar) {
        if (zzgiVar == null) {
            return;
        }
        k(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (zzgiVar.zzb() != 0) {
            k(sb2, 4);
            sb2.append("results: ");
            int i10 = 0;
            for (Long l10 : zzgiVar.zzi()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i10 = i11;
            }
            sb2.append('\n');
        }
        if (zzgiVar.zzd() != 0) {
            k(sb2, 4);
            sb2.append("status: ");
            int i12 = 0;
            for (Long l11 : zzgiVar.zzk()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (zzgiVar.zza() != 0) {
            k(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i14 = 0;
            for (zzfr zzfrVar : zzgiVar.zzh()) {
                int i15 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(", ");
                }
                sb2.append(zzfrVar.zzh() ? Integer.valueOf(zzfrVar.zza()) : null);
                sb2.append(":");
                sb2.append(zzfrVar.zzg() ? Long.valueOf(zzfrVar.zzb()) : null);
                i14 = i15;
            }
            sb2.append("}\n");
        }
        if (zzgiVar.zzc() != 0) {
            k(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i16 = 0;
            for (zzgk zzgkVar : zzgiVar.zzj()) {
                int i17 = i16 + 1;
                if (i16 != 0) {
                    sb2.append(", ");
                }
                sb2.append(zzgkVar.zzi() ? Integer.valueOf(zzgkVar.zzb()) : null);
                sb2.append(": [");
                Iterator it = zzgkVar.zzf().iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i19 = i18 + 1;
                    if (i18 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i18 = i19;
                }
                sb2.append("]");
                i16 = i17;
            }
            sb2.append("}\n");
        }
        k(sb2, 3);
        sb2.append("}\n");
    }

    public static final void n(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        k(sb2, i10 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    public static final void o(StringBuilder sb2, int i10, String str, zzer zzerVar) {
        String str2;
        if (zzerVar == null) {
            return;
        }
        k(sb2, i10);
        sb2.append(str);
        sb2.append(" {\n");
        if (zzerVar.zzg()) {
            int iZzm = zzerVar.zzm();
            if (iZzm == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iZzm == 2) {
                str2 = "LESS_THAN";
            } else if (iZzm != 3) {
                str2 = iZzm != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            n(sb2, i10, "comparison_type", str2);
        }
        if (zzerVar.zzi()) {
            n(sb2, i10, "match_as_float", Boolean.valueOf(zzerVar.zzf()));
        }
        if (zzerVar.zzh()) {
            n(sb2, i10, "comparison_value", zzerVar.zzc());
        }
        if (zzerVar.zzk()) {
            n(sb2, i10, "min_comparison_value", zzerVar.zze());
        }
        if (zzerVar.zzj()) {
            n(sb2, i10, "max_comparison_value", zzerVar.zzd());
        }
        k(sb2, i10);
        sb2.append("}\n");
    }

    public static int p(zzgc zzgcVar, String str) {
        for (int i10 = 0; i10 < zzgcVar.zzb(); i10++) {
            if (str.equals(zzgcVar.zzap(i10).zzf())) {
                return i10;
            }
        }
        return -1;
    }

    public static Bundle r(Map map, boolean z10) {
        String string;
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                string = null;
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                string = obj.toString();
            } else if (z10) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(r((Map) arrayList.get(i10), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
            bundle.putString(str, string);
        }
        return bundle;
    }

    public static s t(zzaa zzaaVar) {
        Object obj;
        Bundle bundleR = r(zzaaVar.zze(), true);
        String string = (!bundleR.containsKey("_o") || (obj = bundleR.get("_o")) == null) ? "app" : obj.toString();
        String strS0 = a.m.S0(zzaaVar.zzd(), a0.b.Y, a0.b.f88a0);
        if (strS0 == null) {
            strS0 = zzaaVar.zzd();
        }
        return new s(strS0, new q(bundleR), string, zzaaVar.zza());
    }

    public static zzmh u(zzkx zzkxVar, byte[] bArr) {
        zzkn zzknVarZza = zzkn.zza();
        return zzknVarZza != null ? zzkxVar.zzaz(bArr, zzknVarZza) : zzkxVar.zzay(bArr);
    }

    public static ArrayList y(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 * 64) + i11;
                if (i12 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i12)) {
                    j10 |= 1 << i11;
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static HashMap z(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z11 = obj instanceof Parcelable[];
            if (z11 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    if (z11) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(z((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            Object obj2 = arrayList2.get(i10);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(z((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(z((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public final void A(zzfw zzfwVar, Object obj) {
        zzfwVar.zzg();
        zzfwVar.zze();
        zzfwVar.zzd();
        zzfwVar.zzf();
        if (obj instanceof String) {
            zzfwVar.zzk((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzfwVar.zzi(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzfwVar.zzh(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.b(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                zzfw zzfwVarZze = zzfx.zze();
                for (String str : bundle.keySet()) {
                    zzfw zzfwVarZze2 = zzfx.zze();
                    zzfwVarZze2.zzj(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        zzfwVarZze2.zzi(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        zzfwVarZze2.zzk((String) obj2);
                    } else if (obj2 instanceof Double) {
                        zzfwVarZze2.zzh(((Double) obj2).doubleValue());
                    }
                    zzfwVarZze.zzc(zzfwVarZze2);
                }
                if (zzfwVarZze.zza() > 0) {
                    arrayList.add((zzfx) zzfwVarZze.zzaD());
                }
            }
        }
        zzfwVar.zzb(arrayList);
    }

    public final boolean C(long j10, long j11) {
        if (j10 == 0 || j11 <= 0) {
            return true;
        }
        this.f18367a.f18136n.getClass();
        return Math.abs(System.currentTimeMillis() - j10) > j11;
    }

    public final byte[] E(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.b(e4, "Failed to gzip content");
            throw e4;
        }
    }

    @Override // wb.z6
    public final void f() {
    }

    public final void i(StringBuilder sb2, int i10, List list) {
        if (list == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfx zzfxVar = (zzfx) it.next();
            if (zzfxVar != null) {
                k(sb2, i11);
                sb2.append("param {\n");
                n(sb2, i11, "name", zzfxVar.zzx() ? this.f18367a.f18135m.e(zzfxVar.zzg()) : null);
                n(sb2, i11, "string_value", zzfxVar.zzy() ? zzfxVar.zzh() : null);
                n(sb2, i11, "int_value", zzfxVar.zzw() ? Long.valueOf(zzfxVar.zzd()) : null);
                n(sb2, i11, "double_value", zzfxVar.zzu() ? Double.valueOf(zzfxVar.zza()) : null);
                if (zzfxVar.zzc() > 0) {
                    i(sb2, i11, zzfxVar.zzi());
                }
                k(sb2, i11);
                sb2.append("}\n");
            }
        }
    }

    public final void j(StringBuilder sb2, int i10, zzem zzemVar) {
        String str;
        if (zzemVar == null) {
            return;
        }
        k(sb2, i10);
        sb2.append("filter {\n");
        if (zzemVar.zzh()) {
            n(sb2, i10, "complement", Boolean.valueOf(zzemVar.zzg()));
        }
        if (zzemVar.zzj()) {
            n(sb2, i10, "param_name", this.f18367a.f18135m.e(zzemVar.zze()));
        }
        if (zzemVar.zzk()) {
            int i11 = i10 + 1;
            zzey zzeyVarZzd = zzemVar.zzd();
            if (zzeyVarZzd != null) {
                k(sb2, i11);
                sb2.append("string_filter {\n");
                if (zzeyVarZzd.zzi()) {
                    switch (zzeyVarZzd.zzj()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    n(sb2, i11, "match_type", str);
                }
                if (zzeyVarZzd.zzh()) {
                    n(sb2, i11, "expression", zzeyVarZzd.zzd());
                }
                if (zzeyVarZzd.zzg()) {
                    n(sb2, i11, "case_sensitive", Boolean.valueOf(zzeyVarZzd.zzf()));
                }
                if (zzeyVarZzd.zza() > 0) {
                    k(sb2, i11 + 1);
                    sb2.append("expression_list {\n");
                    for (String str2 : zzeyVarZzd.zze()) {
                        k(sb2, i11 + 2);
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                k(sb2, i11);
                sb2.append("}\n");
            }
        }
        if (zzemVar.zzi()) {
            o(sb2, i10 + 1, "number_filter", zzemVar.zzc());
        }
        k(sb2, i10);
        sb2.append("}\n");
    }

    public final long q(byte[] bArr) {
        com.google.android.gms.common.internal.l.h(bArr);
        l4 l4Var = this.f18367a;
        k7 k7Var = l4Var.f18134l;
        l4.e(k7Var);
        k7Var.b();
        MessageDigest messageDigestK = k7.k();
        if (messageDigestK != null) {
            return k7.g0(messageDigestK.digest(bArr));
        }
        i3 i3Var = l4Var.f18131i;
        l4.g(i3Var);
        i3Var.f18035f.a("Failed to get MD5");
        return 0L;
    }

    public final Parcelable s(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String v(zzgb zzgbVar) {
        if (zzgbVar == null) {
            return "";
        }
        StringBuilder sbH = a.a.h("\nbatch {\n");
        for (zzgd zzgdVar : zzgbVar.zzd()) {
            if (zzgdVar != null) {
                k(sbH, 1);
                sbH.append("bundle {\n");
                if (zzgdVar.zzbl()) {
                    n(sbH, 1, "protocol_version", Integer.valueOf(zzgdVar.zzd()));
                }
                zzqr.zzc();
                l4 l4Var = this.f18367a;
                if (l4Var.f18129g.k(zzgdVar.zzy(), w2.f18397l0) && zzgdVar.zzbo()) {
                    n(sbH, 1, "session_stitching_token", zzgdVar.zzL());
                }
                n(sbH, 1, "platform", zzgdVar.zzJ());
                if (zzgdVar.zzbh()) {
                    n(sbH, 1, "gmp_version", Long.valueOf(zzgdVar.zzm()));
                }
                if (zzgdVar.zzbt()) {
                    n(sbH, 1, "uploading_gmp_version", Long.valueOf(zzgdVar.zzs()));
                }
                if (zzgdVar.zzbf()) {
                    n(sbH, 1, "dynamite_version", Long.valueOf(zzgdVar.zzj()));
                }
                if (zzgdVar.zzbc()) {
                    n(sbH, 1, "config_version", Long.valueOf(zzgdVar.zzh()));
                }
                n(sbH, 1, "gmp_app_id", zzgdVar.zzG());
                n(sbH, 1, "admob_app_id", zzgdVar.zzx());
                n(sbH, 1, "app_id", zzgdVar.zzy());
                n(sbH, 1, "app_version", zzgdVar.zzB());
                if (zzgdVar.zzba()) {
                    n(sbH, 1, "app_version_major", Integer.valueOf(zzgdVar.zza()));
                }
                n(sbH, 1, "firebase_instance_id", zzgdVar.zzF());
                if (zzgdVar.zzbe()) {
                    n(sbH, 1, "dev_cert_hash", Long.valueOf(zzgdVar.zzi()));
                }
                n(sbH, 1, "app_store", zzgdVar.zzA());
                if (zzgdVar.zzbs()) {
                    n(sbH, 1, "upload_timestamp_millis", Long.valueOf(zzgdVar.zzr()));
                }
                if (zzgdVar.zzbp()) {
                    n(sbH, 1, "start_timestamp_millis", Long.valueOf(zzgdVar.zzp()));
                }
                if (zzgdVar.zzbg()) {
                    n(sbH, 1, "end_timestamp_millis", Long.valueOf(zzgdVar.zzk()));
                }
                if (zzgdVar.zzbk()) {
                    n(sbH, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzgdVar.zzo()));
                }
                if (zzgdVar.zzbj()) {
                    n(sbH, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzgdVar.zzn()));
                }
                n(sbH, 1, "app_instance_id", zzgdVar.zzz());
                n(sbH, 1, "resettable_device_id", zzgdVar.zzK());
                n(sbH, 1, "ds_id", zzgdVar.zzE());
                if (zzgdVar.zzbi()) {
                    n(sbH, 1, "limited_ad_tracking", Boolean.valueOf(zzgdVar.zzaY()));
                }
                n(sbH, 1, "os_version", zzgdVar.zzI());
                n(sbH, 1, "device_model", zzgdVar.zzD());
                n(sbH, 1, "user_default_language", zzgdVar.zzM());
                if (zzgdVar.zzbr()) {
                    n(sbH, 1, "time_zone_offset_minutes", Integer.valueOf(zzgdVar.zzf()));
                }
                if (zzgdVar.zzbb()) {
                    n(sbH, 1, "bundle_sequential_index", Integer.valueOf(zzgdVar.zzb()));
                }
                if (zzgdVar.zzbn()) {
                    n(sbH, 1, "service_upload", Boolean.valueOf(zzgdVar.zzaZ()));
                }
                n(sbH, 1, "health_monitor", zzgdVar.zzH());
                if (zzgdVar.zzbm()) {
                    n(sbH, 1, "retry_counter", Integer.valueOf(zzgdVar.zze()));
                }
                if (zzgdVar.zzbd()) {
                    n(sbH, 1, "consent_signals", zzgdVar.zzC());
                }
                zzpw.zzc();
                if (l4Var.f18129g.k(null, w2.f18416x0) && zzgdVar.zzbq()) {
                    n(sbH, 1, "target_os_version", Long.valueOf(zzgdVar.zzq()));
                }
                List<zzgm> listZzP = zzgdVar.zzP();
                d3 d3Var = l4Var.f18135m;
                if (listZzP != null) {
                    for (zzgm zzgmVar : listZzP) {
                        if (zzgmVar != null) {
                            k(sbH, 2);
                            sbH.append("user_property {\n");
                            n(sbH, 2, "set_timestamp_millis", zzgmVar.zzs() ? Long.valueOf(zzgmVar.zzc()) : null);
                            n(sbH, 2, "name", d3Var.f(zzgmVar.zzf()));
                            n(sbH, 2, "string_value", zzgmVar.zzg());
                            n(sbH, 2, "int_value", zzgmVar.zzr() ? Long.valueOf(zzgmVar.zzb()) : null);
                            n(sbH, 2, "double_value", zzgmVar.zzq() ? Double.valueOf(zzgmVar.zza()) : null);
                            k(sbH, 2);
                            sbH.append("}\n");
                        }
                    }
                }
                List<zzfp> listZzN = zzgdVar.zzN();
                if (listZzN != null) {
                    for (zzfp zzfpVar : listZzN) {
                        if (zzfpVar != null) {
                            k(sbH, 2);
                            sbH.append("audience_membership {\n");
                            if (zzfpVar.zzk()) {
                                n(sbH, 2, "audience_id", Integer.valueOf(zzfpVar.zza()));
                            }
                            if (zzfpVar.zzm()) {
                                n(sbH, 2, "new_audience", Boolean.valueOf(zzfpVar.zzj()));
                            }
                            m(sbH, "current_data", zzfpVar.zzd());
                            if (zzfpVar.zzn()) {
                                m(sbH, "previous_data", zzfpVar.zze());
                            }
                            k(sbH, 2);
                            sbH.append("}\n");
                        }
                    }
                }
                List<zzft> listZzO = zzgdVar.zzO();
                if (listZzO != null) {
                    for (zzft zzftVar : listZzO) {
                        if (zzftVar != null) {
                            k(sbH, 2);
                            sbH.append("event {\n");
                            n(sbH, 2, "name", d3Var.d(zzftVar.zzh()));
                            if (zzftVar.zzu()) {
                                n(sbH, 2, "timestamp_millis", Long.valueOf(zzftVar.zzd()));
                            }
                            if (zzftVar.zzt()) {
                                n(sbH, 2, "previous_timestamp_millis", Long.valueOf(zzftVar.zzc()));
                            }
                            if (zzftVar.zzs()) {
                                n(sbH, 2, "count", Integer.valueOf(zzftVar.zza()));
                            }
                            if (zzftVar.zzb() != 0) {
                                i(sbH, 2, zzftVar.zzi());
                            }
                            k(sbH, 2);
                            sbH.append("}\n");
                        }
                    }
                }
                k(sbH, 1);
                sbH.append("}\n");
            }
        }
        sbH.append("}\n");
        return sbH.toString();
    }

    public final String w(zzet zzetVar) {
        StringBuilder sbH = a.a.h("\nproperty_filter {\n");
        if (zzetVar.zzj()) {
            n(sbH, 0, "filter_id", Integer.valueOf(zzetVar.zza()));
        }
        n(sbH, 0, "property_name", this.f18367a.f18135m.f(zzetVar.zze()));
        String strL = l(zzetVar.zzg(), zzetVar.zzh(), zzetVar.zzi());
        if (!strL.isEmpty()) {
            n(sbH, 0, "filter_type", strL);
        }
        j(sbH, 1, zzetVar.zzb());
        sbH.append("}\n");
        return sbH.toString();
    }

    public final List x(List list, List list2) {
        int i10;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            l4 l4Var = this.f18367a;
            if (iIntValue < 0) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.b(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue2 = num.intValue() / 64;
                if (iIntValue2 >= arrayList.size()) {
                    i3 i3Var2 = l4Var.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18038i.c(num, "Ignoring bit index greater than bitSet size", Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue2, Long.valueOf(((Long) arrayList.get(iIntValue2)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }
}
