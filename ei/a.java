package ei;

import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends i6.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10776c;
    public AesVersion d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AesKeyStrength f10778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CompressionMethod f10779g;

    public a() {
        super(3);
        this.f12388b = HeaderSignature.AES_EXTRA_DATA_RECORD;
        this.f10776c = 7;
        this.d = AesVersion.TWO;
        this.f10777e = "AE";
        this.f10778f = AesKeyStrength.KEY_STRENGTH_256;
        this.f10779g = CompressionMethod.DEFLATE;
    }
}
