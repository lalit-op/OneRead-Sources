package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import va.q;
import wa.u;
import ya.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccx extends zzccu {
    public static final /* synthetic */ int zzd = 0;
    private static final Set zze = Collections.synchronizedSet(new HashSet());
    private static final DecimalFormat zzf = new DecimalFormat("#,###");
    private File zzg;
    private boolean zzh;

    public zzccx(zzcbj zzcbjVar) {
        super(zzcbjVar);
        File cacheDir = this.zza.getCacheDir();
        if (cacheDir == null) {
            zzbza.zzj("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(cacheDir, "admobVideoStreams");
        this.zzg = file;
        if (!file.isDirectory() && !this.zzg.mkdirs()) {
            zzbza.zzj("Could not create preload cache directory at ".concat(String.valueOf(this.zzg.getAbsolutePath())));
            this.zzg = null;
        } else {
            if (this.zzg.setReadable(true, false) && this.zzg.setExecutable(true, false)) {
                return;
            }
            zzbza.zzj("Could not set cache file permissions at ".concat(String.valueOf(this.zzg.getAbsolutePath())));
            this.zzg = null;
        }
    }

    private final File zza(File file) {
        return new File(this.zzg, String.valueOf(file.getName()).concat(".done"));
    }

    @Override // com.google.android.gms.internal.ads.zzccu
    public final void zzf() {
        this.zzh = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.google.android.gms.internal.ads.zzccu, com.google.android.gms.internal.ads.zzccx] */
    @Override // com.google.android.gms.internal.ads.zzccu
    public final boolean zzt(final String str) {
        int i10;
        ?? r15;
        ?? r3;
        FileOutputStream fileOutputStream;
        String str2;
        int responseCode;
        boolean zDelete;
        FileOutputStream fileOutputStream2 = null;
        if (this.zzg == null) {
            zzg(str, null, "noCacheDir", null);
            return false;
        }
        do {
            File file = this.zzg;
            if (file == null) {
                i10 = 0;
            } else {
                i10 = 0;
                for (File file2 : file.listFiles()) {
                    if (!file2.getName().endsWith(".done")) {
                        i10++;
                    }
                }
            }
            zzbaj zzbajVar = zzbar.zzs;
            u uVar = u.d;
            if (i10 <= ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue()) {
                File file3 = new File(this.zzg, zzbyt.zze(str));
                File fileZza = zza(file3);
                if (file3.isFile() && fileZza.isFile()) {
                    int length = (int) file3.length();
                    zzbza.zze("Stream cache hit at ".concat(String.valueOf(str)));
                    zzh(str, file3.getAbsolutePath(), length);
                    return true;
                }
                String strValueOf = String.valueOf(this.zzg.getAbsolutePath());
                String strValueOf2 = String.valueOf(str);
                Set set = zze;
                String strConcat = strValueOf.concat(strValueOf2);
                synchronized (set) {
                    if (set.contains(strConcat)) {
                        zzbza.zzj("Stream cache already in progress at " + str);
                        zzg(str, file3.getAbsolutePath(), "inProgress", null);
                        return false;
                    }
                    set.add(strConcat);
                    String str3 = "error";
                    try {
                        HttpURLConnection httpURLConnectionZzn = zzfka.zza().zzn(new zzfkl() { // from class: com.google.android.gms.internal.ads.zzccw
                            @Override // com.google.android.gms.internal.ads.zzfkl
                            public final URLConnection zza() throws IOException {
                                String str4 = str;
                                int i11 = zzccx.zzd;
                                zzbzt zzbztVar = q.B.f17171o;
                                int iIntValue = ((Integer) u.d.f17802c.zzb(zzbar.zzx)).intValue();
                                URL url = new URL(str4);
                                int i12 = 0;
                                while (true) {
                                    i12++;
                                    if (i12 > 20) {
                                        throw new IOException("Too many redirects (20)");
                                    }
                                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                                    uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
                                    uRLConnectionOpenConnection.setReadTimeout(iIntValue);
                                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                                        throw new IOException("Invalid protocol.");
                                    }
                                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                    zzbyz zzbyzVar = new zzbyz(null);
                                    zzbyzVar.zzc(httpURLConnection, null);
                                    httpURLConnection.setInstanceFollowRedirects(false);
                                    int responseCode2 = httpURLConnection.getResponseCode();
                                    zzbyzVar.zze(httpURLConnection, responseCode2);
                                    if (responseCode2 / 100 != 3) {
                                        return httpURLConnection;
                                    }
                                    String headerField = httpURLConnection.getHeaderField("Location");
                                    if (headerField == null) {
                                        throw new IOException("Missing Location header in redirect");
                                    }
                                    URL url2 = new URL(url, headerField);
                                    String protocol = url2.getProtocol();
                                    if (protocol == null) {
                                        throw new IOException("Protocol is null");
                                    }
                                    if (!protocol.equals("http") && !protocol.equals("https")) {
                                        throw new IOException("Unsupported scheme: ".concat(protocol));
                                    }
                                    zzbza.zze("Redirecting to ".concat(headerField));
                                    httpURLConnection.disconnect();
                                    url = url2;
                                }
                            }
                        }, 265, -1);
                        if (!(httpURLConnectionZzn instanceof HttpURLConnection) || (responseCode = httpURLConnectionZzn.getResponseCode()) < 400) {
                            int contentLength = httpURLConnectionZzn.getContentLength();
                            if (contentLength < 0) {
                                zzbza.zzj("Stream cache aborted, missing content-length header at " + str);
                                zzg(str, file3.getAbsolutePath(), "contentLengthMissing", null);
                                set.remove(strConcat);
                                return false;
                            }
                            String str4 = zzf.format(contentLength);
                            int iIntValue = ((Integer) uVar.f17802c.zzb(zzbar.zzt)).intValue();
                            if (contentLength > iIntValue) {
                                zzbza.zzj("Content length " + str4 + " exceeds limit at " + str);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("File too big for full file cache. Size: ");
                                sb2.append(str4);
                                zzg(str, file3.getAbsolutePath(), "sizeExceeded", sb2.toString());
                                set.remove(strConcat);
                                return false;
                            }
                            zzbza.zze("Caching " + str4 + " bytes from " + str);
                            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(httpURLConnectionZzn.getInputStream());
                            FileOutputStream fileOutputStream3 = new FileOutputStream(file3);
                            try {
                                FileChannel channel = fileOutputStream3.getChannel();
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                q.B.f17166j.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                m0 m0Var = new m0(((Long) uVar.f17802c.zzb(zzbar.zzw)).longValue());
                                long jLongValue = ((Long) uVar.f17802c.zzb(zzbar.zzv)).longValue();
                                ?? r10 = 0;
                                while (true) {
                                    int i11 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                    if (i11 < 0) {
                                        fileOutputStream = fileOutputStream3;
                                        str2 = str3;
                                        fileOutputStream.close();
                                        if (zzbza.zzm(3)) {
                                            zzbza.zze("Preloaded " + zzf.format((long) r10) + " bytes from " + str);
                                        }
                                        file3.setReadable(true, false);
                                        if (fileZza.isFile()) {
                                            fileZza.setLastModified(System.currentTimeMillis());
                                        } else {
                                            try {
                                                fileZza.createNewFile();
                                            } catch (IOException unused) {
                                            }
                                        }
                                        zzh(str, file3.getAbsolutePath(), r10);
                                        zze.remove(strConcat);
                                        return true;
                                    }
                                    ?? r11 = r10 + i11;
                                    try {
                                        try {
                                            if (r11 > iIntValue) {
                                                String str5 = "File too big for full file cache. Size: " + Integer.toString(r11);
                                                throw new IOException("stream cache file size limit exceeded");
                                            }
                                            byteBufferAllocate.flip();
                                            while (channel.write(byteBufferAllocate) > 0) {
                                            }
                                            byteBufferAllocate.clear();
                                            if (System.currentTimeMillis() - jCurrentTimeMillis > 1000 * jLongValue) {
                                                String str6 = "Timeout exceeded. Limit: " + Long.toString(jLongValue) + " sec";
                                                throw new IOException("stream cache time limit exceeded");
                                            }
                                            if (this.zzh) {
                                                throw new IOException("abort requested");
                                            }
                                            if (m0Var.a()) {
                                                str2 = str3;
                                                fileOutputStream = fileOutputStream3;
                                                try {
                                                    try {
                                                        zzbyt.zza.post(new zzcco(this, str, file3.getAbsolutePath(), r11, contentLength, false));
                                                    } catch (RuntimeException e4) {
                                                        e = e4;
                                                    }
                                                } catch (IOException e10) {
                                                    e = e10;
                                                }
                                            } else {
                                                fileOutputStream = fileOutputStream3;
                                                str2 = str3;
                                            }
                                            r10 = r11;
                                            readableByteChannelNewChannel = readableByteChannelNewChannel;
                                            m0Var = m0Var;
                                            str3 = str2;
                                            byteBufferAllocate = byteBufferAllocate;
                                            channel = channel;
                                            fileOutputStream3 = fileOutputStream;
                                            iIntValue = iIntValue;
                                            contentLength = contentLength;
                                        } catch (IOException | RuntimeException e11) {
                                            e = e11;
                                            r15 = r11;
                                            r3 = byteBufferAllocate;
                                            fileOutputStream2 = fileOutputStream;
                                        }
                                    } catch (IOException | RuntimeException e12) {
                                        e = e12;
                                        r15 = r11;
                                    }
                                    r15 = str2;
                                    fileOutputStream2 = fileOutputStream;
                                    r3 = 0;
                                }
                            } catch (IOException | RuntimeException e13) {
                                e = e13;
                                fileOutputStream = fileOutputStream3;
                                str2 = str3;
                            }
                        } else {
                            r15 = "badUrl";
                            try {
                                r3 = "HTTP request failed. Code: " + Integer.toString(responseCode);
                                try {
                                    throw new IOException("HTTP status code " + responseCode + " at " + str);
                                } catch (IOException e14) {
                                    e = e14;
                                } catch (RuntimeException e15) {
                                    e = e15;
                                }
                            } catch (IOException | RuntimeException e16) {
                                e = e16;
                                r3 = 0;
                            }
                        }
                    } catch (IOException | RuntimeException e17) {
                        e = e17;
                        r15 = "error";
                        r3 = 0;
                        fileOutputStream2 = null;
                    }
                    if (e instanceof RuntimeException) {
                        q.B.f17163g.zzu(e, "VideoStreamFullFileCache.preload");
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException | NullPointerException unused2) {
                    }
                    if (this.zzh) {
                        zzbza.zzi("Preload aborted for URL \"" + str + "\"");
                    } else {
                        zzbza.zzk("Preload failed for URL \"" + str + "\"", e);
                    }
                    if (file3.exists() && !file3.delete()) {
                        zzbza.zzj("Could not delete partial cache file at ".concat(String.valueOf(file3.getAbsolutePath())));
                    }
                    zzg(str, file3.getAbsolutePath(), r15, r3);
                    zze.remove(strConcat);
                    return false;
                }
            }
            File file4 = this.zzg;
            if (file4 == null) {
                break;
            }
            long j10 = Long.MAX_VALUE;
            File file5 = null;
            for (File file6 : file4.listFiles()) {
                if (!file6.getName().endsWith(".done")) {
                    long jLastModified = file6.lastModified();
                    if (jLastModified < j10) {
                        file5 = file6;
                        j10 = jLastModified;
                    }
                }
            }
            if (file5 != null) {
                zDelete = file5.delete();
                File fileZza2 = zza(file5);
                if (fileZza2.isFile()) {
                    zDelete &= fileZza2.delete();
                }
            } else {
                zDelete = false;
            }
        } while (zDelete);
        zzbza.zzj("Unable to expire stream cache");
        zzg(str, null, "expireFailed", null);
        return false;
    }
}
