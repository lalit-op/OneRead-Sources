package ai;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bi.b f294a;

    public e(long j10, long j11, byte[] bArr, char[] cArr) throws ZipException {
        byte bA;
        bi.b bVar = new bi.b();
        this.f294a = bVar;
        if (cArr == null || cArr.length <= 0) {
            throw new ZipException("Wrong password!", ZipException.Type.WRONG_PASSWORD);
        }
        bVar.b(cArr);
        int i10 = 0;
        byte b10 = bArr[0];
        while (i10 < 12) {
            i10++;
            if (i10 == 12 && (bA = (byte) (bVar.a() ^ b10)) != ((byte) (j10 >> 24)) && bA != ((byte) (j11 >> 8))) {
                throw new ZipException("Wrong password!", ZipException.Type.WRONG_PASSWORD);
            }
            bVar.c((byte) (bVar.a() ^ b10));
            if (i10 != 12) {
                b10 = bArr[i10];
            }
        }
    }

    @Override // ai.c
    public final int a(int i10, int i11, byte[] bArr) throws ZipException {
        if (i10 < 0 || i11 < 0) {
            throw new ZipException("one of the input parameters were null in standard decrypt data");
        }
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            int i13 = bArr[i12] & 255;
            bi.b bVar = this.f294a;
            byte bA = (byte) ((i13 ^ bVar.a()) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            bVar.c(bA);
            bArr[i12] = bA;
        }
        return i11;
    }
}
