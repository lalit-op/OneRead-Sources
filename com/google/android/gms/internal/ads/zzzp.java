package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzp implements zzaab {
    private static final int[] zza = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};
    private static final zzzo zzc = new zzzo(new zzzn() { // from class: com.google.android.gms.internal.ads.zzzl
        @Override // com.google.android.gms.internal.ads.zzzn
        public final Constructor zza() {
            if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzzu.class).getConstructor(Integer.TYPE);
            }
            return null;
        }
    });
    private static final zzzo zzd = new zzzo(new zzzn() { // from class: com.google.android.gms.internal.ads.zzzm
        @Override // com.google.android.gms.internal.ads.zzzn
        public final Constructor zza() {
            return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(zzzu.class).getConstructor(new Class[0]);
        }
    });
    private zzfqk zze;

    private final void zzc(int i10, List list) {
        zzzu zzahcVar;
        switch (i10) {
            case 0:
                zzahcVar = new zzahc();
                break;
            case 1:
                zzahcVar = new zzahf();
                break;
            case 2:
                zzahcVar = new zzahi(0);
                break;
            case 3:
                zzahcVar = new zzabj(0);
                break;
            case 4:
                zzzu zzzuVarZza = zzc.zza(0);
                if (zzzuVarZza != null) {
                    list.add(zzzuVarZza);
                    return;
                }
                zzahcVar = new zzaca(0);
                break;
            case 5:
                zzahcVar = new zzacd();
                break;
            case 6:
                zzahcVar = new zzaeu(0);
                break;
            case 7:
                zzahcVar = new zzafc(0);
                break;
            case 8:
                list.add(new zzafx(0, null));
                zzahcVar = new zzagc(0);
                break;
            case 9:
                zzahcVar = new zzagq();
                break;
            case 10:
                zzahcVar = new zzail();
                break;
            case 11:
                if (this.zze == null) {
                    this.zze = zzfqk.zzo();
                }
                zzahcVar = new zzaiv(1, new zzeu(0L), new zzahk(0, this.zze), 112800);
                break;
            case 12:
                zzahcVar = new zzajh();
                break;
            case 13:
            default:
                return;
            case 14:
                zzahcVar = new zzaci();
                break;
            case 15:
                zzzu zzzuVarZza2 = zzd.zza(new Object[0]);
                if (zzzuVarZza2 != null) {
                    list.add(zzzuVarZza2);
                    return;
                }
                return;
            case 16:
                zzahcVar = new zzabo();
                break;
        }
        list.add(zzahcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaab
    public final synchronized zzzu[] zza() {
        return zzb(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    @Override // com.google.android.gms.internal.ads.zzaab
    public final synchronized zzzu[] zzb(Uri uri, Map map) {
        ArrayList arrayList;
        int i10;
        arrayList = new ArrayList(16);
        List list = (List) map.get("Content-Type");
        String str = null;
        if (list != null && !list.isEmpty()) {
            str = (String) list.get(0);
        }
        int i11 = 14;
        if (str != null) {
            switch (zzbt.zze(str)) {
                case "audio/ac3":
                case "audio/eac3":
                case "audio/eac3-joc":
                    i10 = 0;
                    break;
                case "audio/ac4":
                    i10 = 1;
                    break;
                case "audio/amr":
                case "audio/3gpp":
                case "audio/amr-wb":
                    i10 = 3;
                    break;
                case "audio/flac":
                    i10 = 4;
                    break;
                case "video/x-flv":
                    i10 = 5;
                    break;
                case "audio/midi":
                    i10 = 15;
                    break;
                case "video/x-matroska":
                case "audio/x-matroska":
                case "video/webm":
                case "audio/webm":
                case "application/webm":
                    i10 = 6;
                    break;
                case "audio/mpeg":
                    i10 = 7;
                    break;
                case "video/mp4":
                case "audio/mp4":
                case "application/mp4":
                    i10 = 8;
                    break;
                case "audio/ogg":
                    i10 = 9;
                    break;
                case "video/mp2p":
                    i10 = 10;
                    break;
                case "video/mp2t":
                    i10 = 11;
                    break;
                case "audio/wav":
                    i10 = 12;
                    break;
                case "text/vtt":
                    i10 = 13;
                    break;
                case "image/jpeg":
                    i10 = 14;
                    break;
                case "video/x-msvideo":
                    i10 = 16;
                    break;
                default:
                    i10 = -1;
                    break;
            }
        } else {
            i10 = -1;
        }
        if (i10 != -1) {
            zzc(i10, arrayList);
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            i11 = -1;
        } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            i11 = 0;
        } else if (lastPathSegment.endsWith(".ac4")) {
            i11 = 1;
        } else if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            i11 = 2;
        } else if (lastPathSegment.endsWith(".amr")) {
            i11 = 3;
        } else if (lastPathSegment.endsWith(".flac")) {
            i11 = 4;
        } else if (lastPathSegment.endsWith(".flv")) {
            i11 = 5;
        } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            i11 = 15;
        } else if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            i11 = 6;
        } else if (lastPathSegment.endsWith(".mp3")) {
            i11 = 7;
        } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            i11 = 8;
        } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            i11 = 9;
        } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            i11 = 10;
        } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            i11 = 11;
        } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            i11 = 12;
        } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            i11 = 13;
        } else if (!lastPathSegment.endsWith(".jpg") && !lastPathSegment.endsWith(".jpeg")) {
            if (lastPathSegment.endsWith(".avi")) {
                i11 = 16;
            } else {
                i11 = -1;
            }
        }
        if (i11 != -1 && i11 != i10) {
            zzc(i11, arrayList);
        }
        int[] iArr = zza;
        for (int i12 = 0; i12 < 16; i12++) {
            int i13 = iArr[i12];
            if (i13 != i10 && i13 != i11) {
                zzc(i13, arrayList);
            }
        }
        return (zzzu[]) arrayList.toArray(new zzzu[arrayList.size()]);
    }
}
