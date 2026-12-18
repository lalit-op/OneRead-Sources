package net.lingala.zip4j.model;

import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* JADX INFO: loaded from: classes2.dex */
public final class ZipParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CompressionMethod f14894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CompressionLevel f14895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14896c;
    public EncryptionMethod d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AesKeyStrength f14897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AesVersion f14898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f14899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f14900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14901i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f14902j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f14903k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14904l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f14905m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f14906n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f14907o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SymbolicLinkAction f14908p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f14909q;

    public enum SymbolicLinkAction {
        INCLUDE_LINK_ONLY,
        INCLUDE_LINKED_FILE_ONLY,
        INCLUDE_LINK_AND_LINKED_FILE
    }

    public ZipParameters() {
        this.f14894a = CompressionMethod.DEFLATE;
        this.f14895b = CompressionLevel.NORMAL;
        this.f14896c = false;
        this.d = EncryptionMethod.NONE;
        this.f14897e = AesKeyStrength.KEY_STRENGTH_256;
        this.f14898f = AesVersion.TWO;
        this.f14902j = System.currentTimeMillis();
        this.f14903k = -1L;
        this.f14904l = true;
        this.f14905m = true;
        this.f14908p = SymbolicLinkAction.INCLUDE_LINKED_FILE_ONLY;
    }

    public ZipParameters(ZipParameters zipParameters) {
        this.f14894a = CompressionMethod.DEFLATE;
        this.f14895b = CompressionLevel.NORMAL;
        this.f14896c = false;
        this.d = EncryptionMethod.NONE;
        this.f14897e = AesKeyStrength.KEY_STRENGTH_256;
        this.f14898f = AesVersion.TWO;
        this.f14902j = System.currentTimeMillis();
        this.f14903k = -1L;
        this.f14904l = true;
        this.f14905m = true;
        this.f14908p = SymbolicLinkAction.INCLUDE_LINKED_FILE_ONLY;
        this.f14894a = zipParameters.f14894a;
        this.f14895b = zipParameters.f14895b;
        this.f14896c = zipParameters.f14896c;
        this.d = zipParameters.d;
        this.f14897e = zipParameters.f14897e;
        this.f14898f = zipParameters.f14898f;
        this.f14899g = zipParameters.f14899g;
        this.f14900h = zipParameters.f14900h;
        this.f14901i = zipParameters.f14901i;
        this.f14902j = zipParameters.f14902j;
        this.f14903k = zipParameters.f14903k;
        this.f14904l = zipParameters.f14904l;
        this.f14905m = zipParameters.f14905m;
        this.f14906n = zipParameters.f14906n;
        this.f14907o = zipParameters.f14907o;
        this.f14908p = zipParameters.f14908p;
        this.f14909q = zipParameters.f14909q;
    }

    public final Object clone() {
        return super.clone();
    }
}
