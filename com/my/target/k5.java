package com.my.target;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.my.target.common.models.VideoData;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
public class k5 {
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba  */
    public static u9.n a(Uri uri, Context context) {
        String str;
        String path;
        char c4;
        String strQ;
        Matcher matcher;
        String strGroup;
        com.google.android.exoplayer2.drm.d dVarA;
        boolean z10;
        char c10;
        int i10 = ka.z.f13456a;
        char c11 = 0;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "?";
        }
        String str2 = Build.VERSION.RELEASE;
        StringBuilder sbF = a.a.f(a.j.f(str2, a.j.f(str, 46)), "myTarget/", str, " (Linux;Android ", str2);
        sbF.append(") ExoPlayerLib/2.17.1");
        ja.o oVar = new ja.o(context, sbF.toString());
        String scheme = uri.getScheme();
        char c12 = 4;
        if (scheme == null) {
            path = uri.getPath();
            if (path != null) {
                strQ = a0.a.Q(path);
                if (!strQ.endsWith(".mpd")) {
                    if (strQ.endsWith(VideoData.M3U8)) {
                        c11 = 2;
                    } else {
                        matcher = ka.z.f13462h.matcher(strQ);
                        if (matcher.matches()) {
                            strGroup = matcher.group(2);
                            if (strGroup == null) {
                                c11 = 1;
                            } else if (!strGroup.contains("format=mpd-time-csf")) {
                                if (strGroup.contains("format=m3u8-aapl")) {
                                    c11 = 2;
                                } else {
                                    c11 = 1;
                                }
                            }
                        } else {
                            c11 = 4;
                        }
                    }
                }
                c12 = c11;
            }
            c4 = c12;
        } else {
            if ("rtsp" != scheme) {
                if (4 == scheme.length()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= 4) {
                            z10 = true;
                        } else {
                            char cCharAt = "rtsp".charAt(i11);
                            char cCharAt2 = scheme.charAt(i11);
                            if (cCharAt == cCharAt2 || ((c10 = (char) ((cCharAt | ' ') - 97)) < 26 && c10 == ((char) ((cCharAt2 | ' ') - 97)))) {
                                i11++;
                            }
                        }
                    }
                }
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                c4 = 3;
            } else {
                path = uri.getPath();
                if (path != null) {
                    strQ = a0.a.Q(path);
                    if (!strQ.endsWith(".mpd")) {
                        if (strQ.endsWith(VideoData.M3U8)) {
                            c11 = 2;
                        } else {
                            matcher = ka.z.f13462h.matcher(strQ);
                            if (matcher.matches()) {
                                strGroup = matcher.group(2);
                                if (strGroup == null) {
                                    c11 = 1;
                                } else if (!strGroup.contains("format=mpd-time-csf")) {
                                    if (strGroup.contains("format=m3u8-aapl")) {
                                        c11 = 2;
                                    } else {
                                        c11 = 1;
                                    }
                                }
                            } else {
                                c11 = 4;
                            }
                        }
                    }
                    c12 = c11;
                }
                c4 = c12;
            }
        }
        if (c4 != 2) {
            alldocumentreader.office.viewer.filereader.viewer.pdf.g0 g0Var = new alldocumentreader.office.viewer.filereader.viewer.pdf.g0(new y8.f(), 6);
            Object obj = new Object();
            com.google.android.exoplayer2.upstream.a aVar = new com.google.android.exoplayer2.upstream.a();
            com.google.android.exoplayer2.a0 a0Var = com.google.android.exoplayer2.n0.f6344f;
            com.google.android.exoplayer2.n0.a aVar2 = new com.google.android.exoplayer2.n0.a();
            aVar2.f6350b = uri;
            com.google.android.exoplayer2.n0 n0VarA = aVar2.a();
            n0VarA.f6346b.getClass();
            n0VarA.f6346b.getClass();
            com.google.android.exoplayer2.n0.d dVar = n0VarA.f6346b.f6386c;
            if (dVar == null || ka.z.f13456a < 18) {
                dVarA = com.google.android.exoplayer2.drm.d.f6067a;
            } else {
                synchronized (obj) {
                    dVarA = ka.z.a(dVar, null) ? null : com.google.android.exoplayer2.drm.a.a(dVar);
                    dVarA.getClass();
                }
            }
            return new u9.w(n0VarA, oVar, g0Var, dVarA, aVar, 1048576);
        }
        com.google.android.exoplayer2.source.hls.c cVar = new com.google.android.exoplayer2.source.hls.c(oVar);
        HlsMediaSource.Factory factory = new HlsMediaSource.Factory(cVar);
        com.google.android.exoplayer2.a0 a0Var2 = com.google.android.exoplayer2.n0.f6344f;
        com.google.android.exoplayer2.n0.a aVar3 = new com.google.android.exoplayer2.n0.a();
        aVar3.f6350b = uri;
        com.google.android.exoplayer2.n0 n0VarA2 = aVar3.a();
        com.google.android.exoplayer2.n0.g gVar = n0VarA2.f6346b;
        gVar.getClass();
        x9.a aVar4 = factory.f6519b;
        List<t9.c> list = gVar.d;
        x9.d bVar = aVar4;
        if (!list.isEmpty()) {
            bVar = new x9.b(aVar4, list);
        }
        com.google.android.exoplayer2.source.hls.d dVar2 = factory.f6518a;
        kotlinx.coroutines.u uVar = factory.d;
        com.google.android.exoplayer2.drm.d dVarB = factory.f6521e.b(n0VarA2);
        com.google.android.exoplayer2.upstream.a aVar5 = factory.f6522f;
        factory.f6520c.getClass();
        return new HlsMediaSource(n0VarA2, cVar, dVar2, uVar, dVarB, aVar5, new com.google.android.exoplayer2.source.hls.playlist.a(cVar, aVar5, bVar), factory.f6525i, factory.f6523g, factory.f6524h);
    }
}
