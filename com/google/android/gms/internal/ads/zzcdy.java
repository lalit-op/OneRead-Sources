package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class zzcdy extends zzfa implements zzgd {
    private static final Pattern zzb = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final zzgc zzf;
    private zzfl zzg;
    private HttpURLConnection zzh;
    private final Queue zzi;
    private InputStream zzj;
    private boolean zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private final long zzr;
    private final long zzs;

    public zzcdy(String str, zzgi zzgiVar, int i10, int i11, long j10, long j11) {
        super(true);
        zzdl.zzc(str);
        this.zze = str;
        this.zzf = new zzgc();
        this.zzc = i10;
        this.zzd = i11;
        this.zzi = new ArrayDeque();
        this.zzr = j10;
        this.zzs = j11;
        if (zzgiVar != null) {
            zzf(zzgiVar);
        }
    }

    private final void zzl() {
        while (!this.zzi.isEmpty()) {
            try {
                ((HttpURLConnection) this.zzi.remove()).disconnect();
            } catch (Exception e4) {
                zzbza.zzh("Unexpected error while disconnecting", e4);
            }
        }
        this.zzh = null;
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) throws zzfz {
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.zzm;
            long j11 = this.zzn;
            if (j10 - j11 == 0) {
                return -1;
            }
            long j12 = this.zzo + j11;
            long j13 = i11;
            long j14 = this.zzs;
            long j15 = j12 + j13 + j14;
            long j16 = this.zzq;
            long j17 = j16 + 1;
            if (j15 > j17) {
                long j18 = this.zzp;
                if (j16 < j18) {
                    long jMin = Math.min(j18, Math.max(((this.zzr + j17) - j14) - 1, (-1) + j17 + j13));
                    zzk(j17, jMin, 2);
                    this.zzq = jMin;
                    j16 = jMin;
                }
            }
            int i12 = this.zzj.read(bArr, i10, (int) Math.min(j13, ((j16 + 1) - this.zzo) - this.zzn));
            if (i12 == -1) {
                throw new EOFException();
            }
            this.zzn += (long) i12;
            zzg(i12);
            return i12;
        } catch (IOException e4) {
            throw new zzfz(e4, this.zzg, 2000, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) throws zzfz {
        long jMax;
        this.zzg = zzflVar;
        this.zzn = 0L;
        long j10 = zzflVar.zzf;
        long j11 = zzflVar.zzg;
        long jMin = j11 == -1 ? this.zzr : Math.min(this.zzr, j11);
        this.zzo = j10;
        HttpURLConnection httpURLConnectionZzk = zzk(j10, (jMin + j10) - 1, 1);
        this.zzh = httpURLConnectionZzk;
        String headerField = httpURLConnectionZzk.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = zzb.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long j12 = Long.parseLong(matcher.group(2));
                    long j13 = Long.parseLong(matcher.group(3));
                    long j14 = zzflVar.zzg;
                    if (j14 != -1) {
                        this.zzm = j14;
                        jMax = Math.max(j12, (this.zzo + j14) - 1);
                    } else {
                        this.zzm = j13 - this.zzo;
                        jMax = j13 - 1;
                    }
                    this.zzp = jMax;
                    this.zzq = j12;
                    this.zzk = true;
                    zzj(zzflVar);
                    return this.zzm;
                } catch (NumberFormatException unused) {
                    zzbza.zzg("Unexpected Content-Range [" + headerField + "]");
                }
            }
        }
        throw new zzcdw(headerField, zzflVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzh;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() {
        try {
            InputStream inputStream = this.zzj;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    throw new zzfz(e4, this.zzg, 2000, 3);
                }
            }
            this.zzj = null;
            zzl();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
        } catch (Throwable th2) {
            this.zzj = null;
            zzl();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfa, com.google.android.gms.internal.ads.zzfg
    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzh;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public final HttpURLConnection zzk(long j10, long j11, int i10) throws zzfz {
        String string = this.zzg.zza.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            httpURLConnection.setConnectTimeout(this.zzc);
            httpURLConnection.setReadTimeout(this.zzd);
            for (Map.Entry entry : this.zzf.zza().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setRequestProperty("Range", "bytes=" + j10 + "-" + j11);
            httpURLConnection.setRequestProperty("User-Agent", this.zze);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.zzi.add(httpURLConnection);
            String string2 = this.zzg.zza.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.zzl = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    zzl();
                    throw new zzcdx(this.zzl, headerFields, this.zzg, i10);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.zzj != null) {
                        inputStream = new SequenceInputStream(this.zzj, inputStream);
                    }
                    this.zzj = inputStream;
                    return httpURLConnection;
                } catch (IOException e4) {
                    zzl();
                    throw new zzfz(e4, this.zzg, 2000, i10);
                }
            } catch (IOException e10) {
                zzl();
                throw new zzfz("Unable to connect to ".concat(String.valueOf(string2)), e10, this.zzg, 2000, i10);
            }
        } catch (IOException e11) {
            throw new zzfz("Unable to connect to ".concat(String.valueOf(string)), e11, this.zzg, 2000, i10);
        }
    }
}
