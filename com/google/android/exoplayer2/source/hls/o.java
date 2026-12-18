package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.q;
import ka.w;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import y8.t;
import y8.u;

/* JADX INFO: loaded from: classes.dex */
public final class o implements y8.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f6645g = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f6646h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f6648b;
    public y8.j d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6651f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f6649c = new q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6650e = new byte[1024];

    public o(String str, w wVar) {
        this.f6647a = str;
        this.f6648b = wVar;
    }

    @RequiresNonNull({"output"})
    public final y8.w a(long j10) {
        y8.w wVarR = this.d.r(0, 3);
        j0.a aVar = new j0.a();
        aVar.f6205k = "text/vtt";
        aVar.f6198c = this.f6647a;
        aVar.f6209o = j10;
        wVarR.d(aVar.a());
        this.d.m();
        return wVarR;
    }

    @Override // y8.h
    public final int b(y8.i iVar, t tVar) throws ParserException {
        String strD;
        this.d.getClass();
        int length = (int) iVar.getLength();
        int i10 = this.f6651f;
        byte[] bArr = this.f6650e;
        if (i10 == bArr.length) {
            this.f6650e = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f6650e;
        int i11 = this.f6651f;
        int i12 = iVar.read(bArr2, i11, bArr2.length - i11);
        if (i12 != -1) {
            int i13 = this.f6651f + i12;
            this.f6651f = i13;
            if (length == -1 || i13 != length) {
                return 0;
            }
        }
        q qVar = new q(this.f6650e);
        ha.h.d(qVar);
        String strD2 = qVar.d();
        long j10 = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strD2)) {
                while (true) {
                    String strD3 = qVar.d();
                    if (strD3 == null) {
                        break;
                    }
                    if (ha.h.f12224a.matcher(strD3).matches()) {
                        do {
                            strD = qVar.d();
                            if (strD == null) {
                                break;
                            }
                        } while (!strD.isEmpty());
                    } else {
                        Matcher matcher2 = ha.f.f12201a.matcher(strD3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    a(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = ha.h.c(strGroup);
                long jB = this.f6648b.b(((((j10 + jC2) - jC) * 90000) / 1000000) % 8589934592L);
                y8.w wVarA = a(jB - jC2);
                byte[] bArr3 = this.f6650e;
                int i14 = this.f6651f;
                q qVar2 = this.f6649c;
                qVar2.z(i14, bArr3);
                wVarA.b(this.f6651f, qVar2);
                wVarA.c(jB, 1, this.f6651f, 0, null);
                return -1;
            }
            if (strD2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f6645g.matcher(strD2);
                if (!matcher3.find()) {
                    throw ParserException.createForMalformedContainer(strD2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strD2) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "), null);
                }
                Matcher matcher4 = f6646h.matcher(strD2);
                if (!matcher4.find()) {
                    throw ParserException.createForMalformedContainer(strD2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strD2) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "), null);
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = ha.h.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                j10 = (Long.parseLong(strGroup3) * 1000000) / 90000;
            }
            strD2 = qVar.d();
        }
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) {
        y8.e eVar = (y8.e) iVar;
        eVar.e(this.f6650e, 0, 6, false);
        byte[] bArr = this.f6650e;
        q qVar = this.f6649c;
        qVar.z(6, bArr);
        if (ha.h.a(qVar)) {
            return true;
        }
        eVar.e(this.f6650e, 6, 3, false);
        qVar.z(9, this.f6650e);
        return ha.h.a(qVar);
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        this.d = jVar;
        jVar.u(new u.b(-9223372036854775807L));
    }

    @Override // y8.h
    public final void release() {
    }
}
