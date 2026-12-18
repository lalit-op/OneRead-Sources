package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public class zzald implements zzakh {
    protected final zzalf zza;

    @Deprecated
    protected final zzalc zzb;
    private final zzalc zzc;

    public zzald(zzalc zzalcVar) {
        zzalf zzalfVar = new zzalf(4096);
        this.zzc = zzalcVar;
        this.zzb = zzalcVar;
        this.zza = zzalfVar;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x02db  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:164:0x0336  */
    /* JADX WARN: Code duplicated, block: B:175:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0389 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzakh
    public zzakk zza(zzako zzakoVar) throws Throwable {
        zzalm zzalmVar;
        byte[] bArr;
        int iZzb;
        zzalr zzalrVar;
        zzakk zzakkVar;
        zzalr zzalrVar2;
        int iZzb2;
        Map mapEmptyMap;
        byte[] byteArray;
        byte[] bArrZzb;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            boolean z10 = true;
            try {
                zzajx zzajxVarZzd = zzakoVar.zzd();
                if (zzajxVarZzd == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str = zzajxVarZzd.zzb;
                    if (str != null) {
                        map.put("If-None-Match", str);
                    }
                    long j10 = zzajxVarZzd.zzd;
                    if (j10 > 0) {
                        map.put("If-Modified-Since", zzall.zzc(j10));
                    }
                    mapEmptyMap = map;
                }
                String strZzk = zzakoVar.zzk();
                HashMap map2 = new HashMap();
                map2.putAll(mapEmptyMap);
                map2.putAll(zzakoVar.zzl());
                URL url = new URL(strZzk);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
                int iZzb3 = zzakoVar.zzb();
                httpURLConnection.setConnectTimeout(iZzb3);
                httpURLConnection.setReadTimeout(iZzb3);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                "https".equals(url.getProtocol());
                try {
                    for (String str2 : map2.keySet()) {
                        httpURLConnection.setRequestProperty(str2, (String) map2.get(str2));
                    }
                    if (zzakoVar.zza() != 0) {
                        httpURLConnection.setRequestMethod("POST");
                        byte[] bArrZzx = zzakoVar.zzx();
                        if (bArrZzx != null) {
                            httpURLConnection.setDoOutput(true);
                            if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                            }
                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            dataOutputStream.write(bArrZzx);
                            dataOutputStream.close();
                        }
                    } else {
                        httpURLConnection.setRequestMethod("GET");
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == -1) {
                        try {
                            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
                        } catch (Throwable th2) {
                            th = th2;
                            z10 = false;
                            if (!z10) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                    zzakoVar.zza();
                    if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                        zzalmVar = new zzalm(responseCode, zzalp.zza(httpURLConnection.getHeaderFields()), -1, null);
                        httpURLConnection.disconnect();
                    } else {
                        try {
                            zzalmVar = new zzalm(responseCode, zzalp.zza(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new zzaln(httpURLConnection));
                        } catch (Throwable th3) {
                            th = th3;
                            if (!z10) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (IOException e4) {
                                    e = e4;
                                    zzalmVar = null;
                                    bArr = null;
                                    if (e instanceof SocketTimeoutException) {
                                        zzalrVar = new zzalr("socket", new zzakw(), null);
                                    } else {
                                        if (!(e instanceof MalformedURLException)) {
                                            throw new RuntimeException("Bad URL ".concat(String.valueOf(zzakoVar.zzk())), e);
                                        }
                                        if (zzalmVar != null) {
                                            throw new zzakl(e);
                                        }
                                        iZzb = zzalmVar.zzb();
                                        zzala.zzb("Unexpected response code %d for %s", Integer.valueOf(iZzb), zzakoVar.zzk());
                                        if (bArr != null) {
                                            zzakkVar = new zzakk(iZzb, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzalmVar.zzd());
                                            if (iZzb == 401) {
                                            }
                                            zzalrVar = new zzalr("auth", new zzajw(zzakkVar), null);
                                        } else {
                                            zzalrVar = new zzalr("network", new zzakj(), null);
                                        }
                                    }
                                    zzalrVar2 = zzalrVar;
                                    zzakc zzakcVarZzy = zzakoVar.zzy();
                                    iZzb2 = zzakoVar.zzb();
                                    try {
                                        zzakcVarZzy.zzc(zzalrVar2.zzb);
                                        zzakoVar.zzm(String.format("%s-retry [timeout=%s]", zzalrVar2.zza, Integer.valueOf(iZzb2)));
                                    } catch (zzakx e10) {
                                        zzakoVar.zzm(String.format("%s-timeout-giveup [timeout=%s]", zzalrVar2.zza, Integer.valueOf(iZzb2)));
                                        throw e10;
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                    try {
                        int iZzb4 = zzalmVar.zzb();
                        List listZzd = zzalmVar.zzd();
                        if (iZzb4 == 304) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            zzajx zzajxVarZzd2 = zzakoVar.zzd();
                            if (zzajxVarZzd2 == null) {
                                return new zzakk(304, (byte[]) null, true, jElapsedRealtime2, listZzd);
                            }
                            TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                            if (!listZzd.isEmpty()) {
                                Iterator it = listZzd.iterator();
                                while (it.hasNext()) {
                                    treeSet.add(((zzakg) it.next()).zza());
                                }
                            }
                            ArrayList arrayList = new ArrayList(listZzd);
                            List list = zzajxVarZzd2.zzh;
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    for (zzakg zzakgVar : zzajxVarZzd2.zzh) {
                                        if (!treeSet.contains(zzakgVar.zza())) {
                                            arrayList.add(zzakgVar);
                                        }
                                    }
                                }
                            } else if (!zzajxVarZzd2.zzg.isEmpty()) {
                                for (Map.Entry entry : zzajxVarZzd2.zzg.entrySet()) {
                                    if (!treeSet.contains(entry.getKey())) {
                                        arrayList.add(new zzakg((String) entry.getKey(), (String) entry.getValue()));
                                    }
                                }
                            }
                            return new zzakk(304, zzajxVarZzd2.zza, true, jElapsedRealtime2, (List) arrayList);
                        }
                        InputStream inputStreamZzc = zzalmVar.zzc();
                        if (inputStreamZzc != null) {
                            int iZza = zzalmVar.zza();
                            try {
                                zzalf zzalfVar = this.zza;
                                zzals zzalsVar = new zzals(zzalfVar, iZza);
                                try {
                                    bArrZzb = zzalfVar.zzb(1024);
                                    while (true) {
                                        try {
                                            int i10 = inputStreamZzc.read(bArrZzb);
                                            if (i10 == -1) {
                                                break;
                                            }
                                            zzalsVar.write(bArrZzb, 0, i10);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            try {
                                                inputStreamZzc.close();
                                            } catch (IOException unused) {
                                                zzala.zzd("Error occurred when closing InputStream", new Object[0]);
                                            }
                                            zzalfVar.zza(bArrZzb);
                                            zzalsVar.close();
                                            throw th;
                                        }
                                        if (e instanceof SocketTimeoutException) {
                                            zzalrVar = new zzalr("socket", new zzakw(), null);
                                        } else {
                                            if (!(e instanceof MalformedURLException)) {
                                                throw new RuntimeException("Bad URL ".concat(String.valueOf(zzakoVar.zzk())), e);
                                            }
                                            if (zzalmVar != null) {
                                                throw new zzakl(e);
                                            }
                                            iZzb = zzalmVar.zzb();
                                            zzala.zzb("Unexpected response code %d for %s", Integer.valueOf(iZzb), zzakoVar.zzk());
                                            if (bArr != null) {
                                                zzakkVar = new zzakk(iZzb, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzalmVar.zzd());
                                                if (iZzb == 401 && iZzb != 403) {
                                                    if (iZzb < 400 || iZzb > 499) {
                                                        throw new zzakv(zzakkVar);
                                                    }
                                                    throw new zzakb(zzakkVar);
                                                }
                                                zzalrVar = new zzalr("auth", new zzajw(zzakkVar), null);
                                            } else {
                                                zzalrVar = new zzalr("network", new zzakj(), null);
                                            }
                                        }
                                        zzalrVar2 = zzalrVar;
                                        zzakc zzakcVarZzy2 = zzakoVar.zzy();
                                        iZzb2 = zzakoVar.zzb();
                                        zzakcVarZzy2.zzc(zzalrVar2.zzb);
                                        zzakoVar.zzm(String.format("%s-retry [timeout=%s]", zzalrVar2.zza, Integer.valueOf(iZzb2)));
                                    }
                                    byteArray = zzalsVar.toByteArray();
                                    try {
                                        inputStreamZzc.close();
                                    } catch (IOException unused2) {
                                        zzala.zzd("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    zzalfVar.zza(bArrZzb);
                                    zzalsVar.close();
                                } catch (Throwable th5) {
                                    th = th5;
                                    bArrZzb = null;
                                }
                            } catch (IOException e11) {
                                e = e11;
                                bArr = null;
                            }
                        } else {
                            byteArray = new byte[0];
                        }
                        try {
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (zzala.zzb || jElapsedRealtime3 > 3000) {
                                Object[] objArr = new Object[5];
                                objArr[0] = zzakoVar;
                                objArr[1] = Long.valueOf(jElapsedRealtime3);
                                objArr[2] = byteArray != null ? Integer.valueOf(byteArray.length) : "null";
                                objArr[3] = Integer.valueOf(iZzb4);
                                objArr[4] = Integer.valueOf(zzakoVar.zzy().zza());
                                zzala.zza("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                            }
                            if (iZzb4 < 200 || iZzb4 > 299) {
                                throw new IOException();
                            }
                            return new zzakk(iZzb4, byteArray, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzd);
                        } catch (IOException e12) {
                            e = e12;
                            bArr = byteArray;
                        }
                    } catch (IOException e13) {
                        e = e13;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (IOException e14) {
                e = e14;
            }
        }
    }
}
