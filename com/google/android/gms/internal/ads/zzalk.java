package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzalk implements zzajy {
    private final zzalj zzc;
    private final Map zza = new LinkedHashMap(16, 0.75f, true);
    private long zzb = 0;
    private final int zzd = 5242880;

    public zzalk(zzalj zzaljVar, int i10) {
        this.zzc = zzaljVar;
    }

    public zzalk(File file, int i10) {
        this.zzc = new zzalg(this, file);
    }

    public static int zze(InputStream inputStream) {
        return (zzn(inputStream) << 24) | zzn(inputStream) | (zzn(inputStream) << 8) | (zzn(inputStream) << 16);
    }

    public static long zzf(InputStream inputStream) {
        return (((long) zzn(inputStream)) & 255) | ((((long) zzn(inputStream)) & 255) << 8) | ((((long) zzn(inputStream)) & 255) << 16) | ((((long) zzn(inputStream)) & 255) << 24) | ((((long) zzn(inputStream)) & 255) << 32) | ((((long) zzn(inputStream)) & 255) << 40) | ((((long) zzn(inputStream)) & 255) << 48) | ((((long) zzn(inputStream)) & 255) << 56);
    }

    public static String zzh(zzali zzaliVar) {
        return new String(zzm(zzaliVar, zzf(zzaliVar)), "UTF-8");
    }

    public static void zzj(OutputStream outputStream, int i10) throws IOException {
        outputStream.write(i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
        outputStream.write((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        outputStream.write((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        outputStream.write((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
    }

    public static void zzk(OutputStream outputStream, long j10) throws IOException {
        outputStream.write((byte) j10);
        outputStream.write((byte) (j10 >>> 8));
        outputStream.write((byte) (j10 >>> 16));
        outputStream.write((byte) (j10 >>> 24));
        outputStream.write((byte) (j10 >>> 32));
        outputStream.write((byte) (j10 >>> 40));
        outputStream.write((byte) (j10 >>> 48));
        outputStream.write((byte) (j10 >>> 56));
    }

    public static void zzl(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        zzk(outputStream, length);
        outputStream.write(bytes, 0, length);
    }

    public static byte[] zzm(zzali zzaliVar, long j10) throws IOException {
        long jZza = zzaliVar.zza();
        if (j10 >= 0 && j10 <= jZza) {
            int i10 = (int) j10;
            if (i10 == j10) {
                byte[] bArr = new byte[i10];
                new DataInputStream(zzaliVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j10 + ", maxLength=" + jZza);
    }

    private static int zzn(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        if (i10 != -1) {
            return i10;
        }
        throw new EOFException();
    }

    private final void zzo(String str, zzalh zzalhVar) {
        if (this.zza.containsKey(str)) {
            this.zzb = (zzalhVar.zza - ((zzalh) this.zza.get(str)).zza) + this.zzb;
        } else {
            this.zzb += zzalhVar.zza;
        }
        this.zza.put(str, zzalhVar);
    }

    private final void zzp(String str) {
        zzalh zzalhVar = (zzalh) this.zza.remove(str);
        if (zzalhVar != null) {
            this.zzb -= zzalhVar.zza;
        }
    }

    private static final String zzq(String str) {
        int length = str.length() / 2;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final synchronized zzajx zza(String str) {
        zzalh zzalhVar = (zzalh) this.zza.get(str);
        if (zzalhVar == null) {
            return null;
        }
        File fileZzg = zzg(str);
        try {
            zzali zzaliVar = new zzali(new BufferedInputStream(new FileInputStream(fileZzg)), fileZzg.length());
            try {
                zzalh zzalhVarZza = zzalh.zza(zzaliVar);
                if (!TextUtils.equals(str, zzalhVarZza.zzb)) {
                    zzala.zza("%s: key=%s, found=%s", fileZzg.getAbsolutePath(), str, zzalhVarZza.zzb);
                    zzp(str);
                    zzaliVar.close();
                    return null;
                }
                byte[] bArrZzm = zzm(zzaliVar, zzaliVar.zza());
                zzajx zzajxVar = new zzajx();
                zzajxVar.zza = bArrZzm;
                zzajxVar.zzb = zzalhVar.zzc;
                zzajxVar.zzc = zzalhVar.zzd;
                zzajxVar.zzd = zzalhVar.zze;
                zzajxVar.zze = zzalhVar.zzf;
                zzajxVar.zzf = zzalhVar.zzg;
                List<zzakg> list = zzalhVar.zzh;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (zzakg zzakgVar : list) {
                    treeMap.put(zzakgVar.zza(), zzakgVar.zzb());
                }
                zzajxVar.zzg = treeMap;
                zzajxVar.zzh = Collections.unmodifiableList(zzalhVar.zzh);
                zzaliVar.close();
                return zzajxVar;
            } catch (Throwable th2) {
                zzaliVar.close();
                throw th2;
            }
        } catch (IOException e4) {
            zzala.zza("%s: %s", fileZzg.getAbsolutePath(), e4.toString());
            zzi(str);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final synchronized void zzb() {
        File fileZza = this.zzc.zza();
        if (!fileZza.exists()) {
            if (fileZza.mkdirs()) {
                return;
            }
            zzala.zzb("Unable to create cache dir %s", fileZza.getAbsolutePath());
            return;
        }
        File[] fileArrListFiles = fileZza.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                try {
                    long length = file.length();
                    zzali zzaliVar = new zzali(new BufferedInputStream(new FileInputStream(file)), length);
                    try {
                        zzalh zzalhVarZza = zzalh.zza(zzaliVar);
                        zzalhVarZza.zza = length;
                        zzo(zzalhVarZza.zzb, zzalhVarZza);
                        zzaliVar.close();
                    } catch (Throwable th2) {
                        zzaliVar.close();
                        throw th2;
                    }
                } catch (IOException unused) {
                    file.delete();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final synchronized void zzc(String str, boolean z10) {
        zzajx zzajxVarZza = zza(str);
        if (zzajxVarZza != null) {
            zzajxVarZza.zzf = 0L;
            zzajxVarZza.zze = 0L;
            zzd(str, zzajxVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final synchronized void zzd(String str, zzajx zzajxVar) {
        long j10 = this.zzb;
        int length = zzajxVar.zza.length;
        long j11 = j10 + ((long) length);
        int i10 = this.zzd;
        if (j11 > i10 && length > i10 * 0.9f) {
            return;
        }
        File fileZzg = zzg(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileZzg));
            zzalh zzalhVar = new zzalh(str, zzajxVar);
            try {
                zzj(bufferedOutputStream, 538247942);
                zzl(bufferedOutputStream, zzalhVar.zzb);
                String str2 = zzalhVar.zzc;
                if (str2 == null) {
                    str2 = "";
                }
                zzl(bufferedOutputStream, str2);
                zzk(bufferedOutputStream, zzalhVar.zzd);
                zzk(bufferedOutputStream, zzalhVar.zze);
                zzk(bufferedOutputStream, zzalhVar.zzf);
                zzk(bufferedOutputStream, zzalhVar.zzg);
                List<zzakg> list = zzalhVar.zzh;
                if (list != null) {
                    zzj(bufferedOutputStream, list.size());
                    for (zzakg zzakgVar : list) {
                        zzl(bufferedOutputStream, zzakgVar.zza());
                        zzl(bufferedOutputStream, zzakgVar.zzb());
                    }
                } else {
                    zzj(bufferedOutputStream, 0);
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.write(zzajxVar.zza);
                bufferedOutputStream.close();
                zzalhVar.zza = fileZzg.length();
                zzo(str, zzalhVar);
                if (this.zzb >= this.zzd) {
                    if (zzala.zzb) {
                        zzala.zzd("Pruning old cache entries.", new Object[0]);
                    }
                    long j12 = this.zzb;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Iterator it = this.zza.entrySet().iterator();
                    int i11 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            jElapsedRealtime = jElapsedRealtime;
                            break;
                        }
                        zzalh zzalhVar2 = (zzalh) ((Map.Entry) it.next()).getValue();
                        if (zzg(zzalhVar2.zzb).delete()) {
                            this.zzb -= zzalhVar2.zza;
                        } else {
                            String str3 = zzalhVar2.zzb;
                            zzala.zza("Could not delete cache entry for key=%s, filename=%s", str3, zzq(str3));
                        }
                        it.remove();
                        i11++;
                        if (this.zzb < this.zzd * 0.9f) {
                            break;
                        } else {
                            jElapsedRealtime = jElapsedRealtime;
                        }
                    }
                    if (zzala.zzb) {
                        zzala.zzd("pruned %d files, %d bytes, %d ms", Integer.valueOf(i11), Long.valueOf(this.zzb - j12), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                }
            } catch (IOException e4) {
                zzala.zza("%s", e4.toString());
                bufferedOutputStream.close();
                zzala.zza("Failed to write header for %s", fileZzg.getAbsolutePath());
                throw new IOException();
            }
        } catch (IOException unused) {
            if (!fileZzg.delete()) {
                zzala.zza("Could not clean up file %s", fileZzg.getAbsolutePath());
            }
            if (!this.zzc.zza().exists()) {
                zzala.zza("Re-initializing cache after external clearing.", new Object[0]);
                this.zza.clear();
                this.zzb = 0L;
                zzb();
            }
        }
    }

    public final File zzg(String str) {
        return new File(this.zzc.zza(), zzq(str));
    }

    public final synchronized void zzi(String str) {
        boolean zDelete = zzg(str).delete();
        zzp(str);
        if (zDelete) {
            return;
        }
        zzala.zza("Could not delete cache entry for key=%s, filename=%s", str, zzq(str));
    }
}
