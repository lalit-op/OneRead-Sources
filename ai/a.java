package ai;

import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bi.a f281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s2.b f282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f283c = 1;
    public final byte[] d = new byte[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f284e = new byte[16];

    public a(ei.a aVar, byte[] bArr, byte[] bArr2, char[] cArr) throws ZipException {
        if (cArr == null || cArr.length <= 0) {
            throw new ZipException("empty or null password provided for AES decryption", ZipException.Type.WRONG_PASSWORD);
        }
        AesKeyStrength aesKeyStrength = aVar.f10778f;
        byte[] bArrU = a0.a.u(bArr, cArr, aesKeyStrength);
        byte[] bArr3 = new byte[2];
        System.arraycopy(bArrU, aesKeyStrength.getMacLength() + aesKeyStrength.getKeyLength(), bArr3, 0, 2);
        if (!Arrays.equals(bArr2, bArr3)) {
            throw new ZipException("Wrong Password", ZipException.Type.WRONG_PASSWORD);
        }
        int keyLength = aesKeyStrength.getKeyLength();
        byte[] bArr4 = new byte[keyLength];
        System.arraycopy(bArrU, 0, bArr4, 0, keyLength);
        this.f281a = new bi.a(bArr4);
        int macLength = aesKeyStrength.getMacLength();
        byte[] bArr5 = new byte[macLength];
        System.arraycopy(bArrU, aesKeyStrength.getKeyLength(), bArr5, 0, macLength);
        s2.b bVar = new s2.b("HmacSHA1");
        try {
            ((Mac) bVar.f15975c).init(new SecretKeySpec(bArr5, (String) bVar.d));
            this.f282b = bVar;
        } catch (InvalidKeyException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // ai.c
    public final int a(int i10, int i11, byte[] bArr) throws ZipException {
        int i12 = i10;
        while (true) {
            int i13 = i10 + i11;
            if (i12 >= i13) {
                return i11;
            }
            int i14 = i12 + 16;
            int i15 = i14 <= i13 ? 16 : i13 - i12;
            s2.b bVar = this.f282b;
            bVar.getClass();
            try {
                ((Mac) bVar.f15975c).update(bArr, i12, i15);
                int i16 = this.f283c;
                byte[] bArr2 = this.d;
                a0.a.H(i16, bArr2);
                bi.a aVar = this.f281a;
                byte[] bArr3 = this.f284e;
                aVar.a(bArr2, bArr3);
                for (int i17 = 0; i17 < i15; i17++) {
                    int i18 = i12 + i17;
                    bArr[i18] = (byte) (bArr[i18] ^ bArr3[i17]);
                }
                this.f283c++;
                i12 = i14;
            } catch (IllegalStateException e4) {
                throw new RuntimeException(e4);
            }
        }
    }
}
