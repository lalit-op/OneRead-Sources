package com.google.android.exoplayer2.extractor.flv;

import alldocumentreader.office.viewer.filereader.utils.d;
import com.google.android.exoplayer2.j0;
import java.util.Collections;
import ka.q;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f6083e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6085c;
    public int d;

    public a(w wVar) {
        super(wVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public final boolean a(q qVar) throws TagPayloadReader.UnsupportedFormatException {
        j0.a aVar;
        int i10;
        if (this.f6084b) {
            qVar.C(1);
        } else {
            int iR = qVar.r();
            int i11 = (iR >> 4) & 15;
            this.d = i11;
            w wVar = this.f6082a;
            if (i11 == 2) {
                i10 = f6083e[(iR >> 2) & 3];
                aVar = new j0.a();
                aVar.f6205k = "audio/mpeg";
                aVar.x = 1;
            } else {
                if (i11 == 7 || i11 == 8) {
                    String str = i11 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                    aVar = new j0.a();
                    aVar.f6205k = str;
                    aVar.x = 1;
                    i10 = 8000;
                } else if (i11 != 10) {
                    throw new TagPayloadReader.UnsupportedFormatException(d.a(39, "Audio format not supported: ", this.d));
                }
                this.f6084b = true;
            }
            aVar.f6217y = i10;
            wVar.d(aVar.a());
            this.f6085c = true;
            this.f6084b = true;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public final boolean b(long j10, q qVar) {
        int i10;
        int i11 = this.d;
        w wVar = this.f6082a;
        if (i11 == 2) {
            i10 = qVar.f13438c;
        } else {
            int iR = qVar.r();
            if (iR == 0 && !this.f6085c) {
                int i12 = qVar.f13438c - qVar.f13437b;
                byte[] bArr = new byte[i12];
                qVar.b(0, i12, bArr);
                v8.a.C0210a c0210aC = v8.a.c(bArr);
                j0.a aVar = new j0.a();
                aVar.f6205k = "audio/mp4a-latm";
                aVar.f6202h = c0210aC.f17017c;
                aVar.x = c0210aC.f17016b;
                aVar.f6217y = c0210aC.f17015a;
                aVar.f6207m = Collections.singletonList(bArr);
                wVar.d(aVar.a());
                this.f6085c = true;
                return false;
            }
            if (this.d == 10 && iR != 1) {
                return false;
            }
            i10 = qVar.f13438c;
        }
        int i13 = i10 - qVar.f13437b;
        wVar.b(i13, qVar);
        this.f6082a.c(j10, 1, i13, 0, null);
        return true;
    }
}
