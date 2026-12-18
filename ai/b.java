package ai;

import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bi.a f285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s2.b f286b;
    public boolean d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f293j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecureRandom f287c = new SecureRandom();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f288e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f289f = 0;

    public b(char[] cArr, AesKeyStrength aesKeyStrength) throws ZipException {
        if (cArr == null || cArr.length == 0) {
            throw new ZipException("input password is empty or null");
        }
        if (aesKeyStrength != AesKeyStrength.KEY_STRENGTH_128 && aesKeyStrength != AesKeyStrength.KEY_STRENGTH_256) {
            throw new ZipException("Invalid AES key strength");
        }
        this.d = false;
        this.f291h = new byte[16];
        this.f290g = new byte[16];
        int saltLength = aesKeyStrength.getSaltLength();
        if (saltLength != 8 && saltLength != 16) {
            throw new ZipException("invalid salt size, cannot generate salt");
        }
        int i10 = saltLength == 8 ? 2 : 4;
        byte[] bArr = new byte[saltLength];
        for (int i11 = 0; i11 < i10; i11++) {
            int iNextInt = this.f287c.nextInt();
            int i12 = i11 * 4;
            bArr[i12] = (byte) (iNextInt >> 24);
            bArr[i12 + 1] = (byte) (iNextInt >> 16);
            bArr[i12 + 2] = (byte) (iNextInt >> 8);
            bArr[i12 + 3] = (byte) iNextInt;
        }
        this.f293j = bArr;
        byte[] bArrU = a0.a.u(bArr, cArr, aesKeyStrength);
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArrU, aesKeyStrength.getMacLength() + aesKeyStrength.getKeyLength(), bArr2, 0, 2);
        this.f292i = bArr2;
        int keyLength = aesKeyStrength.getKeyLength();
        byte[] bArr3 = new byte[keyLength];
        System.arraycopy(bArrU, 0, bArr3, 0, keyLength);
        this.f285a = new bi.a(bArr3);
        int macLength = aesKeyStrength.getMacLength();
        byte[] bArr4 = new byte[macLength];
        System.arraycopy(bArrU, aesKeyStrength.getKeyLength(), bArr4, 0, macLength);
        s2.b bVar = new s2.b("HmacSHA1");
        try {
            ((Mac) bVar.f15975c).init(new SecretKeySpec(bArr4, (String) bVar.d));
            this.f286b = bVar;
        } catch (InvalidKeyException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // ai.d
    public final int b(int i10, int i11, byte[] bArr) throws ZipException {
        int i12;
        if (this.d) {
            throw new ZipException("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)");
        }
        if (i11 % 16 != 0) {
            this.d = true;
        }
        int i13 = i10;
        while (true) {
            int i14 = i10 + i11;
            if (i13 >= i14) {
                return i11;
            }
            int i15 = i13 + 16;
            this.f289f = i15 <= i14 ? 16 : i14 - i13;
            int i16 = this.f288e;
            byte[] bArr2 = this.f290g;
            a0.a.H(i16, bArr2);
            bi.a aVar = this.f285a;
            byte[] bArr3 = this.f291h;
            aVar.a(bArr2, bArr3);
            int i17 = 0;
            while (true) {
                i12 = this.f289f;
                if (i17 >= i12) {
                    break;
                }
                int i18 = i13 + i17;
                bArr[i18] = (byte) (bArr[i18] ^ bArr3[i17]);
                i17++;
            }
            s2.b bVar = this.f286b;
            bVar.getClass();
            try {
                ((Mac) bVar.f15975c).update(bArr, i13, i12);
                this.f288e++;
                i13 = i15;
            } catch (IllegalStateException e4) {
                throw new RuntimeException(e4);
            }
        }
    }
}
