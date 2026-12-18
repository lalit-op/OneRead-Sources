package z9;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ka.q;
import ka.z;
import y9.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19835j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<y9.a> f19839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<y9.a> f19840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19842q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19843r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f19844s;
    public byte t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f19845u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f19847w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f19830y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f19831z = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, UnknownRecord.BITMAP_00E9, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, ShapeTypes.BORDER_CALLOUT_2, ShapeTypes.BORDER_CALLOUT_3, ShapeTypes.ACCENT_BORDER_CALLOUT_1, ShapeTypes.ACCENT_BORDER_CALLOUT_2, ShapeTypes.ACCENT_BORDER_CALLOUT_3, ShapeTypes.WEDGE_RECT_CALLOUT, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, ShapeTypes.WEDGE_ELLIPSE_CALLOUT, ShapeTypes.CLOUD_CALLOUT, ShapeTypes.CLOUD, ShapeTypes.RIBBON, 231, 247, 209, 241, 9632};
    public static final int[] C = {ShapeTypes.GEAR_9, ShapeTypes.MATH_PLUS, 189, 191, 8482, ShapeTypes.ACTION_BUTTON_HOME, ShapeTypes.ACTION_BUTTON_HELP, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] D = {193, 201, 211, 218, 220, 252, 8216, ShapeTypes.ACTION_BUTTON_BLANK, 42, 39, 8212, ShapeTypes.ACTION_BUTTON_RETURN, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, UnknownRecord.PHONETICPR_00EF, 212, 217, 249, 219, ShapeTypes.ACTION_BUTTON_SOUND, ShapeTypes.CHART_PLUS};
    public static final int[] E = {195, 227, 205, 204, 236, 210, 242, 213, 245, ShapeTypes.RIBBON_2, ShapeTypes.ELLIPSE_RIBBON_2, 92, 94, 95, ShapeTypes.ELLIPSE_RIBBON, ShapeTypes.LEFT_RIGHT_RIBBON, 196, 228, 214, 246, 223, ShapeTypes.ACTION_BUTTON_FORWARD_NEXT, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f19832g = new q();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<C0243a> f19837l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0243a f19838m = new C0243a(0, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f19846v = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f19836k = 16000000;

    /* JADX INFO: renamed from: z9.a$a, reason: collision with other inner class name */
    public static final class C0243a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f19848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f19849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final StringBuilder f19850c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f19851e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f19852f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f19853g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f19854h;

        /* JADX INFO: renamed from: z9.a$a$a, reason: collision with other inner class name */
        public static class C0244a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f19855a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f19856b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f19857c;

            public C0244a(int i10, boolean z10, int i11) {
                this.f19855a = i10;
                this.f19856b = z10;
                this.f19857c = i11;
            }
        }

        public C0243a(int i10, int i11) {
            ArrayList arrayList = new ArrayList();
            this.f19848a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f19849b = arrayList2;
            StringBuilder sb2 = new StringBuilder();
            this.f19850c = sb2;
            this.f19853g = i10;
            arrayList.clear();
            arrayList2.clear();
            sb2.setLength(0);
            this.d = 15;
            this.f19851e = 0;
            this.f19852f = 0;
            this.f19854h = i11;
        }

        public final void a(char c4) {
            StringBuilder sb2 = this.f19850c;
            if (sb2.length() < 32) {
                sb2.append(c4);
            }
        }

        public final void b() {
            C0244a c0244a;
            int i10;
            StringBuilder sb2 = this.f19850c;
            int length = sb2.length();
            if (length <= 0) {
                return;
            }
            sb2.delete(length - 1, length);
            ArrayList arrayList = this.f19848a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0 || (i10 = (c0244a = (C0244a) arrayList.get(size)).f19857c) != length) {
                    return;
                } else {
                    c0244a.f19857c = i10 - 1;
                }
            }
        }

        public final y9.a c(int i10) {
            float f10;
            int i11 = this.f19851e + this.f19852f;
            int i12 = 32 - i11;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i13 = 0;
            while (true) {
                ArrayList arrayList = this.f19849b;
                if (i13 >= arrayList.size()) {
                    break;
                }
                CharSequence charSequenceSubSequence = (CharSequence) arrayList.get(i13);
                int i14 = z.f13456a;
                if (charSequenceSubSequence.length() > i12) {
                    charSequenceSubSequence = charSequenceSubSequence.subSequence(0, i12);
                }
                spannableStringBuilder.append(charSequenceSubSequence);
                spannableStringBuilder.append('\n');
                i13++;
            }
            SpannableString spannableStringD = d();
            int i15 = z.f13456a;
            int length = spannableStringD.length();
            SpannableString spannableStringSubSequence = spannableStringD;
            if (length > i12) {
                spannableStringSubSequence = spannableStringD.subSequence(0, i12);
            }
            spannableStringBuilder.append((CharSequence) spannableStringSubSequence);
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length2 = i12 - spannableStringBuilder.length();
            int i16 = i11 - length2;
            if (i10 == Integer.MIN_VALUE) {
                if (this.f19853g != 2 || (Math.abs(i16) >= 3 && length2 >= 0)) {
                    i10 = (this.f19853g != 2 || i16 <= 0) ? 0 : 2;
                } else {
                    i10 = 1;
                }
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i11 = 32 - length2;
                }
                f10 = ((i11 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i17 = this.d;
            if (i17 > 7) {
                i17 = (i17 - 15) - 2;
            } else if (this.f19853g == 1) {
                i17 -= this.f19854h - 1;
            }
            y9.a.C0223a c0223a = new y9.a.C0223a();
            c0223a.f19065a = spannableStringBuilder;
            c0223a.f19067c = Layout.Alignment.ALIGN_NORMAL;
            c0223a.f19068e = i17;
            c0223a.f19069f = 1;
            c0223a.f19071h = f10;
            c0223a.f19072i = i10;
            return c0223a.a();
        }

        public final SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f19850c);
            int length = spannableStringBuilder.length();
            int i10 = 0;
            int i11 = -1;
            int i12 = -1;
            int i13 = 0;
            int i14 = -1;
            boolean z10 = false;
            int i15 = -1;
            while (true) {
                ArrayList arrayList = this.f19848a;
                if (i10 >= arrayList.size()) {
                    break;
                }
                C0244a c0244a = (C0244a) arrayList.get(i10);
                boolean z11 = c0244a.f19856b;
                int i16 = c0244a.f19855a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i15 = a.A[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0244a.f19857c;
                i10++;
                if (i17 != (i10 < arrayList.size() ? ((C0244a) arrayList.get(i10)).f19857c : length)) {
                    if (i11 != -1 && !z11) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i11, i17, 33);
                        i11 = -1;
                    } else if (i11 == -1 && z11) {
                        i11 = i17;
                    }
                    if (i12 != -1 && !z10) {
                        spannableStringBuilder.setSpan(new StyleSpan(2), i12, i17, 33);
                        i12 = -1;
                    } else if (i12 == -1 && z10) {
                        i12 = i17;
                    }
                    if (i15 != i14) {
                        if (i14 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i14), i13, i17, 33);
                        }
                        i14 = i15;
                        i13 = i17;
                    }
                }
            }
            if (i11 != -1 && i11 != length) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, length, 33);
            }
            if (i12 != -1 && i12 != length) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, length, 33);
            }
            if (i13 != length && i14 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i14), i13, length, 33);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final boolean e() {
            return this.f19848a.isEmpty() && this.f19849b.isEmpty() && this.f19850c.length() == 0;
        }
    }

    public a(int i10, String str) {
        this.f19833h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f19835j = 0;
            this.f19834i = 0;
        } else if (i10 != 2) {
            if (i10 == 3) {
                this.f19835j = 0;
            } else if (i10 != 4) {
                Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                this.f19835j = 0;
                this.f19834i = 0;
            } else {
                this.f19835j = 1;
            }
            this.f19834i = 1;
        } else {
            this.f19835j = 1;
            this.f19834i = 0;
        }
        k(0);
        j();
        this.f19847w = true;
        this.x = -9223372036854775807L;
    }

    @Override // z9.d
    public final e e() {
        List<y9.a> list = this.f19839n;
        this.f19840o = list;
        list.getClass();
        return new e(list, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:195:0x0270  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba A[FALL_THROUGH] */
    @Override // z9.d
    public final void f(d.a aVar) {
        boolean z10;
        boolean z11;
        C0243a c0243a;
        int i10;
        ByteBuffer byteBuffer = aVar.f5991c;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        q qVar = this.f19832g;
        qVar.z(iLimit, bArrArray);
        boolean z12 = false;
        while (true) {
            int i11 = qVar.f13438c - qVar.f13437b;
            int i12 = this.f19833h;
            if (i11 < i12) {
                if (z12) {
                    int i13 = this.f19841p;
                    if (i13 == 1 || i13 == 3) {
                        this.f19839n = i();
                        this.x = this.f19901e;
                        return;
                    }
                    return;
                }
                return;
            }
            byte bR = i12 == 2 ? (byte) -4 : (byte) qVar.r();
            int iR = qVar.r();
            int iR2 = qVar.r();
            if ((bR & 2) == 0 && (bR & 1) == this.f19834i) {
                byte b10 = (byte) (iR & ShapeTypes.VERTICAL_SCROLL);
                byte b11 = (byte) (iR2 & ShapeTypes.VERTICAL_SCROLL);
                if (b10 != 0 || b11 != 0) {
                    boolean z13 = this.f19843r;
                    if ((bR & 4) == 4) {
                        boolean[] zArr = F;
                        if (zArr[iR] && zArr[iR2]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f19843r = z10;
                    if (z10) {
                        if (!((b10 & 240) == 16)) {
                            this.f19844s = false;
                        } else if (this.f19844s && this.t == b10 && this.f19845u == b11) {
                            this.f19844s = false;
                            z11 = true;
                        } else {
                            this.f19844s = true;
                            this.t = b10;
                            this.f19845u = b11;
                        }
                        z11 = false;
                    } else {
                        this.f19844s = false;
                        z11 = false;
                    }
                    if (!z11) {
                        if (z10) {
                            if (1 <= b10 && b10 <= 15) {
                                this.f19847w = false;
                            } else if ((b10 & 247) == 20) {
                                if (b11 != 32 && b11 != 47) {
                                    switch (b11) {
                                        default:
                                            switch (b11) {
                                                case 42:
                                                case 43:
                                                    this.f19847w = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.f19847w = true;
                                            break;
                                    }
                                } else {
                                    this.f19847w = true;
                                }
                            }
                            if (this.f19847w) {
                                int i14 = b10 & 224;
                                if (i14 == 0) {
                                    this.f19846v = (b10 >> 3) & 1;
                                }
                                if (this.f19846v == this.f19835j) {
                                    if (i14 == 0) {
                                        int i15 = b10 & 247;
                                        if (i15 == 17 && (b11 & 240) == 48) {
                                            c0243a = this.f19838m;
                                            i10 = C[b11 & 15];
                                        } else {
                                            int i16 = b10 & 246;
                                            if (i16 == 18 && (b11 & 224) == 32) {
                                                this.f19838m.b();
                                                c0243a = this.f19838m;
                                                i10 = (b10 & 1) == 0 ? D[b11 & 31] : E[b11 & 31];
                                            } else if (i15 == 17 && (b11 & 240) == 32) {
                                                this.f19838m.a(' ');
                                                boolean z14 = (b11 & 1) == 1;
                                                C0243a c0243a2 = this.f19838m;
                                                c0243a2.f19848a.add(new C0243a.C0244a((b11 >> 1) & 7, z14, c0243a2.f19850c.length()));
                                            } else if ((b10 & 240) == 16 && (b11 & 192) == 64) {
                                                int i17 = f19830y[b10 & 7];
                                                if ((b11 & 32) != 0) {
                                                    i17++;
                                                }
                                                C0243a c0243a3 = this.f19838m;
                                                if (i17 != c0243a3.d) {
                                                    if (this.f19841p != 1 && !c0243a3.e()) {
                                                        C0243a c0243a4 = new C0243a(this.f19841p, this.f19842q);
                                                        this.f19838m = c0243a4;
                                                        this.f19837l.add(c0243a4);
                                                    }
                                                    this.f19838m.d = i17;
                                                }
                                                boolean z15 = (b11 & 16) == 16;
                                                boolean z16 = (b11 & 1) == 1;
                                                int i18 = (b11 >> 1) & 7;
                                                C0243a c0243a5 = this.f19838m;
                                                c0243a5.f19848a.add(new C0243a.C0244a(z15 ? 8 : i18, z16, c0243a5.f19850c.length()));
                                                if (z15) {
                                                    this.f19838m.f19851e = f19831z[i18];
                                                }
                                            } else if (i15 == 23 && b11 >= 33 && b11 <= 35) {
                                                this.f19838m.f19852f = b11 - 32;
                                            } else if (i16 == 20 && (b11 & 240) == 32) {
                                                if (b11 == 32) {
                                                    k(2);
                                                } else if (b11 != 41) {
                                                    switch (b11) {
                                                        case 37:
                                                            k(1);
                                                            this.f19842q = 2;
                                                            this.f19838m.f19854h = 2;
                                                            break;
                                                        case 38:
                                                            k(1);
                                                            this.f19842q = 3;
                                                            this.f19838m.f19854h = 3;
                                                            break;
                                                        case 39:
                                                            k(1);
                                                            this.f19842q = 4;
                                                            this.f19838m.f19854h = 4;
                                                            break;
                                                        default:
                                                            int i19 = this.f19841p;
                                                            if (i19 != 0) {
                                                                if (b11 != 33) {
                                                                    switch (b11) {
                                                                        case 44:
                                                                            this.f19839n = Collections.emptyList();
                                                                            int i20 = this.f19841p;
                                                                            if (i20 == 1 || i20 == 3) {
                                                                                j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i19 == 1 && !this.f19838m.e()) {
                                                                                C0243a c0243a6 = this.f19838m;
                                                                                ArrayList arrayList = c0243a6.f19849b;
                                                                                arrayList.add(c0243a6.d());
                                                                                c0243a6.f19850c.setLength(0);
                                                                                c0243a6.f19848a.clear();
                                                                                int iMin = Math.min(c0243a6.f19854h, c0243a6.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            j();
                                                                            break;
                                                                        case 47:
                                                                            this.f19839n = i();
                                                                            j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f19838m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    k(3);
                                                }
                                            }
                                        }
                                        c0243a.a((char) i10);
                                    } else {
                                        C0243a c0243a7 = this.f19838m;
                                        int[] iArr = B;
                                        c0243a7.a((char) iArr[(b10 & 127) - 32]);
                                        if ((b11 & 224) != 0) {
                                            c0243a = this.f19838m;
                                            i10 = iArr[(b11 & 127) - 32];
                                            c0243a.a((char) i10);
                                        }
                                    }
                                    z12 = true;
                                }
                            }
                        } else if (z13) {
                            j();
                            z12 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // z9.d, w8.d
    public final void flush() {
        super.flush();
        this.f19839n = null;
        this.f19840o = null;
        k(0);
        this.f19842q = 4;
        this.f19838m.f19854h = 4;
        j();
        this.f19843r = false;
        this.f19844s = false;
        this.t = (byte) 0;
        this.f19845u = (byte) 0;
        this.f19846v = 0;
        this.f19847w = true;
        this.x = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    @Override // z9.d, w8.d
    /* JADX INFO: renamed from: g */
    public final j b() {
        boolean z10;
        j jVarPollFirst;
        j jVarB = super.b();
        if (jVarB != null) {
            return jVarB;
        }
        long j10 = this.f19836k;
        if (j10 != -9223372036854775807L) {
            long j11 = this.x;
            if (j11 != -9223372036854775807L && this.f19901e - j11 >= j10) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (!z10 || (jVarPollFirst = this.f19899b.pollFirst()) == null) {
            return null;
        }
        this.f19839n = Collections.emptyList();
        this.x = -9223372036854775807L;
        jVarPollFirst.i(this.f19901e, e(), Long.MAX_VALUE);
        return jVarPollFirst;
    }

    @Override // z9.d
    public final boolean h() {
        return this.f19839n != this.f19840o;
    }

    public final List<y9.a> i() {
        ArrayList<C0243a> arrayList = this.f19837l;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            y9.a aVarC = arrayList.get(i10).c(Integer.MIN_VALUE);
            arrayList2.add(aVarC);
            if (aVarC != null) {
                iMin = Math.min(iMin, aVarC.f19056i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            y9.a aVarC2 = (y9.a) arrayList2.get(i11);
            if (aVarC2 != null) {
                if (aVarC2.f19056i != iMin) {
                    aVarC2 = arrayList.get(i11).c(iMin);
                    aVarC2.getClass();
                }
                arrayList3.add(aVarC2);
            }
        }
        return arrayList3;
    }

    public final void j() {
        C0243a c0243a = this.f19838m;
        c0243a.f19853g = this.f19841p;
        c0243a.f19848a.clear();
        c0243a.f19849b.clear();
        c0243a.f19850c.setLength(0);
        c0243a.d = 15;
        c0243a.f19851e = 0;
        c0243a.f19852f = 0;
        ArrayList<C0243a> arrayList = this.f19837l;
        arrayList.clear();
        arrayList.add(this.f19838m);
    }

    public final void k(int i10) {
        int i11 = this.f19841p;
        if (i11 == i10) {
            return;
        }
        this.f19841p = i10;
        if (i10 != 3) {
            j();
            if (i11 == 3 || i10 == 1 || i10 == 0) {
                this.f19839n = Collections.emptyList();
                return;
            }
            return;
        }
        int i12 = 0;
        while (true) {
            ArrayList<C0243a> arrayList = this.f19837l;
            if (i12 >= arrayList.size()) {
                return;
            }
            arrayList.get(i12).f19853g = i10;
            i12++;
        }
    }

    @Override // z9.d, w8.d
    public final void release() {
    }
}
