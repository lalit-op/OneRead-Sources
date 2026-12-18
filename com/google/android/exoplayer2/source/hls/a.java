package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import ja.x;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ja.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ja.h f6526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f6528c;
    public CipherInputStream d;

    public a(ja.h hVar, byte[] bArr, byte[] bArr2) {
        this.f6526a = hVar;
        this.f6527b = bArr;
        this.f6528c = bArr2;
    }

    @Override // ja.h
    public final void b(x xVar) {
        xVar.getClass();
        this.f6526a.b(xVar);
    }

    @Override // ja.h
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.f6526a.close();
        }
    }

    @Override // ja.h
    public final Map<String, List<String>> h() {
        return this.f6526a.h();
    }

    @Override // ja.h
    public final Uri l() {
        return this.f6526a.l();
    }

    @Override // ja.h
    public final long m(ja.j jVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f6527b, "AES"), new IvParameterSpec(this.f6528c));
                ja.i iVar = new ja.i(this.f6526a, jVar);
                this.d = new CipherInputStream(iVar, cipher);
                iVar.a();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e4) {
                throw new RuntimeException(e4);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        this.d.getClass();
        int i12 = this.d.read(bArr, i10, i11);
        if (i12 < 0) {
            return -1;
        }
        return i12;
    }
}
