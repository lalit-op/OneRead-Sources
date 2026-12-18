package com.google.android.exoplayer2.extractor.flv;

import alldocumentreader.office.viewer.filereader.utils.d;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import ka.o;
import ka.q;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f6086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f6087c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6090g;

    public b(w wVar) {
        super(wVar);
        this.f6086b = new q(o.f13407a);
        this.f6087c = new q(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public final boolean a(q qVar) throws TagPayloadReader.UnsupportedFormatException {
        int iR = qVar.r();
        int i10 = (iR >> 4) & 15;
        int i11 = iR & 15;
        if (i11 != 7) {
            throw new TagPayloadReader.UnsupportedFormatException(d.a(39, "Video format not supported: ", i11));
        }
        this.f6090g = i10;
        return i10 != 5;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public final boolean b(long j10, q qVar) throws ParserException {
        int iR = qVar.r();
        byte[] bArr = qVar.f13436a;
        int i10 = qVar.f13437b;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (((bArr[i10] & 255) << 24) >> 8) | ((bArr[i11] & 255) << 8);
        int i14 = i12 + 1;
        qVar.f13437b = i14;
        long j11 = (((long) ((bArr[i12] & 255) | i13)) * 1000) + j10;
        w wVar = this.f6082a;
        if (iR == 0 && !this.f6088e) {
            q qVar2 = new q(new byte[qVar.f13438c - i14]);
            qVar.b(0, qVar.f13438c - qVar.f13437b, qVar2.f13436a);
            la.a aVarA = la.a.a(qVar2);
            this.d = aVarA.f13802b;
            j0.a aVar = new j0.a();
            aVar.f6205k = "video/avc";
            aVar.f6202h = aVarA.f13805f;
            aVar.f6210p = aVarA.f13803c;
            aVar.f6211q = aVarA.d;
            aVar.t = aVarA.f13804e;
            aVar.f6207m = aVarA.f13801a;
            wVar.d(aVar.a());
            this.f6088e = true;
            return false;
        }
        if (iR != 1 || !this.f6088e) {
            return false;
        }
        int i15 = this.f6090g == 1 ? 1 : 0;
        if (!this.f6089f && i15 == 0) {
            return false;
        }
        q qVar3 = this.f6087c;
        byte[] bArr2 = qVar3.f13436a;
        bArr2[0] = 0;
        bArr2[1] = 0;
        bArr2[2] = 0;
        int i16 = 4 - this.d;
        int i17 = 0;
        while (qVar.f13438c - qVar.f13437b > 0) {
            qVar.b(i16, this.d, qVar3.f13436a);
            qVar3.B(0);
            int iU = qVar3.u();
            q qVar4 = this.f6086b;
            qVar4.B(0);
            wVar.b(4, qVar4);
            wVar.b(iU, qVar);
            i17 = i17 + 4 + iU;
        }
        this.f6082a.c(j11, i15, i17, 0, null);
        this.f6089f = true;
        return true;
    }
}
