package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.drm.h;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ka.q;
import ka.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {
    public static final androidx.appcompat.widget.wps.fc.codec.a d = new androidx.appcompat.widget.wps.fc.codec.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f6073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaDrm f6074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6075c;

    public static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, x xVar) {
            x.a aVar = xVar.f16519a;
            aVar.getClass();
            LogSessionId logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            LogSessionId logSessionId2 = aVar.f16521a;
            if (logSessionId2.equals(logSessionId)) {
                return;
            }
            MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
            playbackComponent.getClass();
            playbackComponent.setLogSessionId(logSessionId2);
        }
    }

    public h(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = com.google.android.exoplayer2.i.f6152b;
        ka.a.b("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.f6073a = uuid;
        MediaDrm mediaDrm = new MediaDrm((z.f13456a >= 27 || !com.google.android.exoplayer2.i.f6153c.equals(uuid)) ? uuid : uuid2);
        this.f6074b = mediaDrm;
        this.f6075c = 1;
        if (com.google.android.exoplayer2.i.d.equals(uuid) && "ASUS_Z00AD".equals(z.d)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final Map<String, String> a(byte[] bArr) {
        return this.f6074b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final g.d b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f6074b.getProvisionRequest();
        return new g.d(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final w8.b c(byte[] bArr) {
        int i10 = z.f13456a;
        UUID uuid = this.f6073a;
        boolean z10 = i10 < 21 && com.google.android.exoplayer2.i.d.equals(uuid) && "L3".equals(this.f6074b.getPropertyString("securityLevel"));
        if (i10 < 27 && com.google.android.exoplayer2.i.f6153c.equals(uuid)) {
            uuid = com.google.android.exoplayer2.i.f6152b;
        }
        return new x8.e(uuid, bArr, z10);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final byte[] d() {
        return this.f6074b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final void e(byte[] bArr, byte[] bArr2) {
        this.f6074b.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final void f(byte[] bArr) {
        this.f6074b.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final byte[] g(byte[] bArr, byte[] bArr2) {
        if (com.google.android.exoplayer2.i.f6153c.equals(this.f6073a) && z.f13456a < 27) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr2, com.google.common.base.b.f8160c));
                StringBuilder sb2 = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    if (i10 != 0) {
                        sb2.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    sb2.append("{\"k\":\"");
                    sb2.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb2.append("\",\"kid\":\"");
                    sb2.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb2.append("\",\"kty\":\"");
                    sb2.append(jSONObject2.getString("kty"));
                    sb2.append("\"}");
                }
                sb2.append("]}");
                bArr2 = z.w(sb2.toString());
            } catch (JSONException e4) {
                String str = new String(bArr2, com.google.common.base.b.f8160c);
                ka.a.g("ClearKeyUtil", str.length() != 0 ? "Failed to adjust response data: ".concat(str) : new String("Failed to adjust response data: "), e4);
            }
        }
        return this.f6074b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final void h(byte[] bArr) throws DeniedByServerException {
        this.f6074b.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final void i(final DefaultDrmSessionManager.b bVar) {
        this.f6074b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: x8.f
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                h hVar = this.f18738a;
                g.b bVar2 = bVar;
                hVar.getClass();
                DefaultDrmSessionManager.c cVar = DefaultDrmSessionManager.this.f6043y;
                cVar.getClass();
                cVar.obtainMessage(i10, bArr).sendToTarget();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:122:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:83:0x0198  */
    /* JADX WARN: Code duplicated, block: B:85:0x019e  */
    @Override // com.google.android.exoplayer2.drm.g
    @SuppressLint({"WrongConstant"})
    public final g.a j(byte[] bArr, List<b.C0058b> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        b.C0058b c0058b;
        byte[] bArr2;
        String str;
        byte[] bArrC;
        int i11;
        f9.h.a aVarB;
        int i12;
        int i13;
        boolean z10;
        UUID uuid = this.f6073a;
        if (list != null) {
            if (!com.google.android.exoplayer2.i.d.equals(uuid)) {
                c0058b = list.get(0);
            } else if (z.f13456a < 28 || list.size() <= 1) {
                i11 = 0;
                while (true) {
                    if (i11 < list.size()) {
                        b.C0058b c0058b2 = list.get(i11);
                        byte[] bArr3 = c0058b2.f6061e;
                        bArr3.getClass();
                        aVarB = f9.h.b(bArr3);
                        if (aVarB == null) {
                            i12 = -1;
                        } else {
                            i12 = aVarB.f11200b;
                        }
                        i13 = z.f13456a;
                        if ((i13 >= 23 && i12 == 0) || (i13 >= 23 && i12 == 1)) {
                            c0058b = c0058b2;
                        }
                    } else {
                        c0058b = list.get(0);
                    }
                }
            } else {
                b.C0058b c0058b3 = list.get(0);
                int i14 = 0;
                int length = 0;
                while (true) {
                    if (i14 >= list.size()) {
                        z10 = true;
                        break;
                    }
                    b.C0058b c0058b4 = list.get(i14);
                    byte[] bArr4 = c0058b4.f6061e;
                    bArr4.getClass();
                    if (z.a(c0058b4.d, c0058b3.d) && z.a(c0058b4.f6060c, c0058b3.f6060c)) {
                        if (f9.h.b(bArr4) != null) {
                            length += bArr4.length;
                            i14++;
                        }
                    }
                    z10 = false;
                    break;
                }
                if (z10) {
                    byte[] bArr5 = new byte[length];
                    int i15 = 0;
                    for (int i16 = 0; i16 < list.size(); i16++) {
                        byte[] bArr6 = list.get(i16).f6061e;
                        bArr6.getClass();
                        int length2 = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i15, length2);
                        i15 += length2;
                    }
                    c0058b = new b.C0058b(c0058b3.f6059b, c0058b3.f6060c, c0058b3.d, bArr5);
                } else {
                    i11 = 0;
                    while (true) {
                        if (i11 < list.size()) {
                            b.C0058b c0058b5 = list.get(i11);
                            byte[] bArr7 = c0058b5.f6061e;
                            bArr7.getClass();
                            aVarB = f9.h.b(bArr7);
                            if (aVarB == null) {
                                i12 = -1;
                            } else {
                                i12 = aVarB.f11200b;
                            }
                            i13 = z.f13456a;
                            i11 = i13 >= 23 ? i11 + 1 : i11 + 1;
                            c0058b = c0058b5;
                        } else {
                            c0058b = list.get(0);
                        }
                    }
                }
            }
            byte[] bArrA = c0058b.f6061e;
            bArrA.getClass();
            UUID uuid2 = com.google.android.exoplayer2.i.f6154e;
            if (uuid2.equals(uuid)) {
                byte[] bArrC2 = f9.h.c(uuid, bArrA);
                if (bArrC2 != null) {
                    bArrA = bArrC2;
                }
                q qVar = new q(bArrA);
                int iE = qVar.e();
                short sG = qVar.g();
                short sG2 = qVar.g();
                if (sG == 1 && sG2 == 1) {
                    short sG3 = qVar.g();
                    Charset charset = com.google.common.base.b.d;
                    String strP = qVar.p(sG3, charset);
                    if (!strP.contains("<LA_URL>")) {
                        int iIndexOf = strP.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            Log.w("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String strSubstring = strP.substring(0, iIndexOf);
                        String strSubstring2 = strP.substring(iIndexOf);
                        String strF = a.i.f(a.j.f(strSubstring2, a.j.f(strSubstring, 26)), strSubstring, "<LA_URL>https://x</LA_URL>", strSubstring2);
                        int i17 = iE + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i17);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i17);
                        byteBufferAllocate.putShort(sG);
                        byteBufferAllocate.putShort(sG2);
                        byteBufferAllocate.putShort((short) (strF.length() * 2));
                        byteBufferAllocate.put(strF.getBytes(charset));
                        bArrA = byteBufferAllocate.array();
                    }
                } else {
                    Log.i("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArrA = f9.h.a(uuid2, bArrA);
            }
            int i18 = z.f13456a;
            if (i18 < 23 && com.google.android.exoplayer2.i.d.equals(uuid)) {
                bArrC = f9.h.c(uuid, bArrA);
                if (bArrC != null) {
                    bArrA = bArrC;
                }
            } else if (uuid2.equals(uuid) && "Amazon".equals(z.f13458c)) {
                String str2 = z.d;
                if ("AFTB".equals(str2) || "AFTS".equals(str2) || "AFTM".equals(str2) || "AFTT".equals(str2)) {
                    bArrC = f9.h.c(uuid, bArrA);
                    if (bArrC != null) {
                        bArrA = bArrC;
                    }
                }
            }
            String str3 = c0058b.d;
            if (i18 < 26 && com.google.android.exoplayer2.i.f6153c.equals(uuid) && ("video/mp4".equals(str3) || "audio/mp4".equals(str3))) {
                str3 = "cenc";
            }
            str = str3;
            bArr2 = bArrA;
        } else {
            c0058b = null;
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f6074b.getKeyRequest(bArr, bArr2, str, i10, map);
        byte[] data = keyRequest.getData();
        if (com.google.android.exoplayer2.i.f6153c.equals(uuid) && z.f13456a < 27) {
            data = z.w(new String(data, com.google.common.base.b.f8160c).replace('+', '-').replace('/', '_'));
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && c0058b != null) {
            String str4 = c0058b.f6060c;
            if (!TextUtils.isEmpty(str4)) {
                defaultUrl = str4;
            }
        }
        if (z.f13456a >= 23) {
            keyRequest.getRequestType();
        }
        return new g.a(defaultUrl, data);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final int k() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final void l(byte[] bArr, x xVar) {
        if (z.f13456a >= 31) {
            a.b(this.f6074b, bArr, xVar);
        }
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final boolean m(String str, byte[] bArr) {
        if (z.f13456a >= 31) {
            return a.a(this.f6074b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f6073a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final synchronized void release() {
        int i10 = this.f6075c - 1;
        this.f6075c = i10;
        if (i10 == 0) {
            this.f6074b.release();
        }
    }
}
