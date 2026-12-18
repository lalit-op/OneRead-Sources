package ga;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.charset.Charset;
import java.util.List;
import ka.q;
import ka.z;
import y9.e;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f11613m = new q();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f11614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f11615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f11616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f11617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f11618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f11619s;

    public a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f11615o = 0;
            this.f11616p = -1;
            this.f11617q = "sans-serif";
            this.f11614n = false;
            this.f11618r = 0.85f;
            this.f11619s = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f11615o = bArr[24];
        this.f11616p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f11617q = "Serif".equals(z.m(43, bArr.length - 43, bArr)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f11619s = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f11614n = z10;
        if (z10) {
            this.f11618r = z.g(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f11618r = 0.85f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x0036  */
    public static void i(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        StyleSpan styleSpan;
        boolean z10;
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z11 = (i10 & 1) != 0;
            boolean z12 = (i10 & 2) != 0;
            if (!z11) {
                if (z12) {
                    styleSpan = new StyleSpan(2);
                }
                z10 = (i10 & 4) != 0;
                if (z10) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
                }
                if (!z10 || z11 || z12) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
                return;
            }
            styleSpan = z12 ? new StyleSpan(3) : new StyleSpan(1);
            spannableStringBuilder.setSpan(styleSpan, i12, i13, i15);
            if ((i10 & 4) != 0) {
            }
            if (z10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z10) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    @Override // y9.e
    public final f h(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException {
        Charset charset;
        String strP;
        int i11;
        int i12;
        int i13;
        float f10;
        int i14;
        q qVar = this.f11613m;
        qVar.z(i10, bArr);
        int i15 = 2;
        int i16 = 1;
        if (!(qVar.f13438c - qVar.f13437b >= 2)) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
        int iW = qVar.w();
        int i17 = 8;
        if (iW == 0) {
            strP = "";
        } else {
            int i18 = qVar.f13438c;
            int i19 = qVar.f13437b;
            if (i18 - i19 >= 2) {
                byte[] bArr2 = qVar.f13436a;
                char c4 = (char) ((bArr2[i19 + 1] & 255) | ((bArr2[i19] & 255) << 8));
                if (c4 == 65279 || c4 == 65534) {
                    charset = com.google.common.base.b.f8161e;
                } else {
                    charset = com.google.common.base.b.f8160c;
                }
            } else {
                charset = com.google.common.base.b.f8160c;
            }
            strP = qVar.p(iW, charset);
        }
        if (strP.isEmpty()) {
            return b.f11620b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strP);
        i(spannableStringBuilder, this.f11615o, 0, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        int i20 = this.f11616p;
        if (i20 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(((i20 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 24) | (i20 >>> 8)), 0, length, 16711713);
        }
        int length2 = spannableStringBuilder.length();
        String str = this.f11617q;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length2, 16711713);
        }
        float fG = this.f11618r;
        while (true) {
            int i21 = qVar.f13438c;
            int i22 = qVar.f13437b;
            if (i21 - i22 < i17) {
                float f11 = fG;
                y9.a.C0223a c0223a = new y9.a.C0223a();
                c0223a.f19065a = spannableStringBuilder;
                c0223a.f19068e = f11;
                c0223a.f19069f = 0;
                c0223a.f19070g = 0;
                return new b(c0223a.a());
            }
            int iC = qVar.c();
            int iC2 = qVar.c();
            if (iC2 == 1937013100) {
                if (!(qVar.f13438c - qVar.f13437b >= i15)) {
                    throw new SubtitleDecoderException("Unexpected subtitle format.");
                }
                int iW2 = qVar.w();
                int i23 = 0;
                while (i23 < iW2) {
                    if (!(qVar.f13438c - qVar.f13437b >= 12)) {
                        throw new SubtitleDecoderException("Unexpected subtitle format.");
                    }
                    int iW3 = qVar.w();
                    int iW4 = qVar.w();
                    qVar.C(i15);
                    int iR = qVar.r();
                    qVar.C(i16);
                    int iC3 = qVar.c();
                    if (iW4 > spannableStringBuilder.length()) {
                        int length3 = spannableStringBuilder.length();
                        StringBuilder sb2 = new StringBuilder(68);
                        sb2.append("Truncating styl end (");
                        sb2.append(iW4);
                        sb2.append(") to cueText.length() (");
                        sb2.append(length3);
                        sb2.append(").");
                        Log.w("Tx3gDecoder", sb2.toString());
                        iW4 = spannableStringBuilder.length();
                    }
                    int i24 = iW4;
                    if (iW3 >= i24) {
                        StringBuilder sb3 = new StringBuilder(60);
                        sb3.append("Ignoring styl with start (");
                        sb3.append(iW3);
                        sb3.append(") >= end (");
                        sb3.append(i24);
                        sb3.append(").");
                        Log.w("Tx3gDecoder", sb3.toString());
                        i14 = i22;
                        i12 = i23;
                        i13 = iW2;
                        f10 = fG;
                    } else {
                        i12 = i23;
                        i13 = iW2;
                        f10 = fG;
                        i14 = i22;
                        i(spannableStringBuilder, iR, this.f11615o, iW3, i24, 0);
                        if (iC3 != i20) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan((iC3 >>> 8) | ((iC3 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 24)), iW3, i24, 33);
                        }
                    }
                    i23 = i12 + 1;
                    iW2 = i13;
                    fG = f10;
                    i22 = i14;
                    i15 = 2;
                    i16 = 1;
                }
                i11 = i22;
            } else {
                float f12 = fG;
                i11 = i22;
                if (iC2 == 1952608120 && this.f11614n) {
                    i15 = 2;
                    if (!(qVar.f13438c - qVar.f13437b >= 2)) {
                        throw new SubtitleDecoderException("Unexpected subtitle format.");
                    }
                    fG = z.g(qVar.w() / this.f11619s, 0.0f, 0.95f);
                } else {
                    i15 = 2;
                    fG = f12;
                }
            }
            qVar.B(i11 + iC);
            i16 = 1;
            i17 = 8;
        }
    }
}
