package z9;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f19859g = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i9.b f19860h = new i9.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19861i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19862j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b[] f19863k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f19864l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<y9.a> f19865m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<y9.a> f19866n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0245c f19867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19868p;

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final z9.b f19869c = new z9.b(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y9.a f19870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19871b;

        public a(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f10, int i10, float f11, int i11, boolean z10, int i12, int i13) {
            y9.a.C0223a c0223a = new y9.a.C0223a();
            c0223a.f19065a = spannableStringBuilder;
            c0223a.f19067c = alignment;
            c0223a.f19068e = f10;
            c0223a.f19069f = 0;
            c0223a.f19070g = i10;
            c0223a.f19071h = f11;
            c0223a.f19072i = i11;
            c0223a.f19075l = -3.4028235E38f;
            if (z10) {
                c0223a.f19078o = i12;
                c0223a.f19077n = true;
            }
            this.f19870a = c0223a.a();
            this.f19871b = i13;
        }
    }

    public static final class b {
        public static final int[] A;
        public static final boolean[] B;
        public static final int[] C;
        public static final int[] D;
        public static final int[] E;
        public static final int[] F;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f19872w = c(2, 2, 2, 0);
        public static final int x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int[] f19873y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int[] f19874z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f19875a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SpannableStringBuilder f19876b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f19877c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f19878e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f19879f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f19880g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f19881h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f19882i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f19883j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f19884k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f19885l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f19886m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f19887n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f19888o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f19889p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f19890q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f19891r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f19892s;
        public int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f19893u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f19894v;

        static {
            int iC = c(0, 0, 0, 0);
            x = iC;
            int iC2 = c(0, 0, 0, 3);
            f19873y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f19874z = new int[]{0, 0, 0, 0, 0, 0, 2};
            A = new int[]{3, 3, 3, 3, 3, 3, 1};
            B = new boolean[]{false, false, false, true, true, true, false};
            C = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
            D = new int[]{0, 1, 2, 3, 4, 3, 4};
            E = new int[]{0, 0, 0, 0, 0, 3, 3};
            F = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
        }

        public b() {
            d();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0021  */
        public static int c(int i10, int i11, int i12, int i13) {
            int i14;
            ka.a.d(i10, 4);
            ka.a.d(i11, 4);
            ka.a.d(i12, 4);
            ka.a.d(i13, 4);
            int i15 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            if (i13 == 0 || i13 == 1) {
                i14 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            } else if (i13 == 2) {
                i14 = ShapeTypes.VERTICAL_SCROLL;
            } else if (i13 != 3) {
                i14 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            } else {
                i14 = 0;
            }
            int i16 = i10 > 1 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0;
            int i17 = i11 > 1 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0;
            if (i12 <= 1) {
                i15 = 0;
            }
            return Color.argb(i14, i16, i17, i15);
        }

        public final void a(char c4) {
            SpannableStringBuilder spannableStringBuilder = this.f19876b;
            if (c4 != '\n') {
                spannableStringBuilder.append(c4);
                return;
            }
            ArrayList arrayList = this.f19875a;
            arrayList.add(b());
            spannableStringBuilder.clear();
            if (this.f19889p != -1) {
                this.f19889p = 0;
            }
            if (this.f19890q != -1) {
                this.f19890q = 0;
            }
            if (this.f19891r != -1) {
                this.f19891r = 0;
            }
            if (this.t != -1) {
                this.t = 0;
            }
            while (true) {
                if ((!this.f19884k || arrayList.size() < this.f19883j) && arrayList.size() < 15) {
                    return;
                } else {
                    arrayList.remove(0);
                }
            }
        }

        public final SpannableString b() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f19876b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f19889p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f19889p, length, 33);
                }
                if (this.f19890q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f19890q, length, 33);
                }
                if (this.f19891r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f19892s), this.f19891r, length, 33);
                }
                if (this.t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f19893u), this.t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final void d() {
            this.f19875a.clear();
            this.f19876b.clear();
            this.f19889p = -1;
            this.f19890q = -1;
            this.f19891r = -1;
            this.t = -1;
            this.f19894v = 0;
            this.f19877c = false;
            this.d = false;
            this.f19878e = 4;
            this.f19879f = false;
            this.f19880g = 0;
            this.f19881h = 0;
            this.f19882i = 0;
            this.f19883j = 15;
            this.f19884k = true;
            this.f19885l = 0;
            this.f19886m = 0;
            this.f19887n = 0;
            int i10 = x;
            this.f19888o = i10;
            this.f19892s = f19872w;
            this.f19893u = i10;
        }

        public final void e(boolean z10, boolean z11) {
            int i10 = this.f19889p;
            SpannableStringBuilder spannableStringBuilder = this.f19876b;
            if (i10 != -1) {
                if (!z10) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f19889p, spannableStringBuilder.length(), 33);
                    this.f19889p = -1;
                }
            } else if (z10) {
                this.f19889p = spannableStringBuilder.length();
            }
            if (this.f19890q == -1) {
                if (z11) {
                    this.f19890q = spannableStringBuilder.length();
                }
            } else {
                if (z11) {
                    return;
                }
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f19890q, spannableStringBuilder.length(), 33);
                this.f19890q = -1;
            }
        }

        public final void f(int i10, int i11) {
            int i12 = this.f19891r;
            SpannableStringBuilder spannableStringBuilder = this.f19876b;
            if (i12 != -1 && this.f19892s != i10) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f19892s), this.f19891r, spannableStringBuilder.length(), 33);
            }
            if (i10 != f19872w) {
                this.f19891r = spannableStringBuilder.length();
                this.f19892s = i10;
            }
            if (this.t != -1 && this.f19893u != i11) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f19893u), this.t, spannableStringBuilder.length(), 33);
            }
            if (i11 != x) {
                this.t = spannableStringBuilder.length();
                this.f19893u = i11;
            }
        }
    }

    /* JADX INFO: renamed from: z9.c$c, reason: collision with other inner class name */
    public static final class C0245c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f19897c;
        public int d = 0;

        public C0245c(int i10, int i11) {
            this.f19895a = i10;
            this.f19896b = i11;
            this.f19897c = new byte[(i11 * 2) - 1];
        }
    }

    public c(int i10, List<byte[]> list) {
        this.f19862j = i10 == -1 ? 1 : i10;
        if (list != null && (list.size() != 1 || list.get(0).length != 1 || list.get(0)[0] != 1)) {
        }
        this.f19863k = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f19863k[i11] = new b();
        }
        this.f19864l = this.f19863k[0];
    }

    @Override // z9.d
    public final e e() {
        List<y9.a> list = this.f19865m;
        this.f19866n = list;
        list.getClass();
        return new e(list, 0);
    }

    @Override // z9.d
    public final void f(d.a aVar) {
        ByteBuffer byteBuffer = aVar.f5991c;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        q qVar = this.f19859g;
        qVar.z(iLimit, bArrArray);
        while (qVar.f13438c - qVar.f13437b >= 3) {
            int iR = qVar.r() & 7;
            int i10 = iR & 3;
            boolean z10 = (iR & 4) == 4;
            byte bR = (byte) qVar.r();
            byte bR2 = (byte) qVar.r();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        i();
                        int i11 = (bR & 192) >> 6;
                        int i12 = this.f19861i;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            k();
                            int i13 = this.f19861i;
                            StringBuilder sb2 = new StringBuilder(71);
                            sb2.append("Sequence number discontinuity. previous=");
                            sb2.append(i13);
                            sb2.append(" current=");
                            sb2.append(i11);
                            Log.w("Cea708Decoder", sb2.toString());
                        }
                        this.f19861i = i11;
                        int i14 = bR & Field.BARCODE;
                        if (i14 == 0) {
                            i14 = 64;
                        }
                        C0245c c0245c = new C0245c(i11, i14);
                        this.f19867o = c0245c;
                        int i15 = c0245c.d;
                        c0245c.d = i15 + 1;
                        c0245c.f19897c[i15] = bR2;
                    } else {
                        ka.a.c(i10 == 2);
                        C0245c c0245c2 = this.f19867o;
                        if (c0245c2 == null) {
                            Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            int i16 = c0245c2.d;
                            int i17 = i16 + 1;
                            byte[] bArr = c0245c2.f19897c;
                            bArr[i16] = bR;
                            c0245c2.d = i17 + 1;
                            bArr[i17] = bR2;
                        }
                    }
                    C0245c c0245c3 = this.f19867o;
                    if (c0245c3.d == (c0245c3.f19896b * 2) - 1) {
                        i();
                    }
                }
            }
        }
    }

    @Override // z9.d, w8.d
    public final void flush() {
        super.flush();
        this.f19865m = null;
        this.f19866n = null;
        this.f19868p = 0;
        this.f19864l = this.f19863k[0];
        k();
        this.f19867o = null;
    }

    @Override // z9.d
    public final boolean h() {
        return this.f19865m != this.f19866n;
    }

    /* JADX WARN: Code duplicated, block: B:95:0x02e7 A[PHI: r16 r17
  0x02e7: PHI (r16v14 int) = (r16v12 int), (r16v15 int) binds: [B:94:0x02e5, B:83:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x02e7: PHI (r17v10 java.lang.String) = (r17v8 java.lang.String), (r17v11 java.lang.String) binds: [B:94:0x02e5, B:83:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void i() {
        String str;
        int i10;
        b bVar;
        char c4;
        int iG;
        b bVar2;
        char c10;
        String str2;
        b bVar3;
        C0245c c0245c = this.f19867o;
        if (c0245c == null) {
            return;
        }
        int i11 = c0245c.d;
        int i12 = 2;
        int i13 = (c0245c.f19896b * 2) - 1;
        String str3 = "Cea708Decoder";
        if (i11 != i13) {
            StringBuilder sb2 = new StringBuilder(ShapeTypes.ACCENT_BORDER_CALLOUT_2);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append(i13);
            sb2.append(", but current index is ");
            sb2.append(i11);
            sb2.append(" (sequence number ");
            sb2.append(c0245c.f19895a);
            sb2.append(");");
            Log.d("Cea708Decoder", sb2.toString());
        }
        C0245c c0245c2 = this.f19867o;
        byte[] bArr = c0245c2.f19897c;
        int i14 = c0245c2.d;
        i9.b bVar4 = this.f19860h;
        bVar4.j(i14, bArr);
        int i15 = 3;
        int iG2 = bVar4.g(3);
        int iG3 = bVar4.g(5);
        if (iG2 == 7) {
            bVar4.m(2);
            iG2 = bVar4.g(6);
            if (iG2 < 7) {
                a.a.m(44, "Invalid extended service number: ", iG2, "Cea708Decoder");
            }
        }
        if (iG3 == 0) {
            if (iG2 != 0) {
                StringBuilder sb3 = new StringBuilder(59);
                sb3.append("serviceNumber is non-zero (");
                sb3.append(iG2);
                sb3.append(") when blockSize is 0");
                Log.w("Cea708Decoder", sb3.toString());
            }
        } else if (iG2 == this.f19862j) {
            int i16 = 8;
            int iE = (iG3 * 8) + bVar4.e();
            boolean z10 = false;
            while (bVar4.b() > 0 && bVar4.e() < iE) {
                int iG4 = bVar4.g(i16);
                int i17 = 24;
                if (iG4 == 16) {
                    str = str3;
                    i10 = iE;
                    int iG5 = bVar4.g(8);
                    if (iG5 > 31) {
                        if (iG5 <= 127) {
                            if (iG5 == 32) {
                                bVar2 = this.f19864l;
                                c10 = ' ';
                            } else if (iG5 == 33) {
                                bVar2 = this.f19864l;
                                c10 = 160;
                            } else if (iG5 == 37) {
                                bVar2 = this.f19864l;
                                c10 = 8230;
                            } else if (iG5 == 42) {
                                bVar2 = this.f19864l;
                                c10 = 352;
                            } else if (iG5 == 44) {
                                bVar2 = this.f19864l;
                                c10 = 338;
                            } else if (iG5 == 63) {
                                bVar2 = this.f19864l;
                                c10 = 376;
                            } else if (iG5 == 57) {
                                bVar2 = this.f19864l;
                                c10 = 8482;
                            } else if (iG5 == 58) {
                                bVar2 = this.f19864l;
                                c10 = 353;
                            } else if (iG5 == 60) {
                                bVar2 = this.f19864l;
                                c10 = 339;
                            } else if (iG5 != 61) {
                                switch (iG5) {
                                    case 48:
                                        bVar2 = this.f19864l;
                                        c10 = 9608;
                                        break;
                                    case 49:
                                        bVar2 = this.f19864l;
                                        c10 = 8216;
                                        break;
                                    case 50:
                                        bVar2 = this.f19864l;
                                        c10 = 8217;
                                        break;
                                    case 51:
                                        bVar2 = this.f19864l;
                                        c10 = 8220;
                                        break;
                                    case 52:
                                        bVar2 = this.f19864l;
                                        c10 = 8221;
                                        break;
                                    case 53:
                                        bVar2 = this.f19864l;
                                        c10 = 8226;
                                        break;
                                    default:
                                        switch (iG5) {
                                            case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                                                bVar2 = this.f19864l;
                                                c10 = 8539;
                                                break;
                                            case ShapeTypes.WEDGE_ELLIPSE_CALLOUT /* 119 */:
                                                bVar2 = this.f19864l;
                                                c10 = 8540;
                                                break;
                                            case ShapeTypes.CLOUD_CALLOUT /* 120 */:
                                                bVar2 = this.f19864l;
                                                c10 = 8541;
                                                break;
                                            case ShapeTypes.CLOUD /* 121 */:
                                                bVar2 = this.f19864l;
                                                c10 = 8542;
                                                break;
                                            case ShapeTypes.RIBBON /* 122 */:
                                                bVar2 = this.f19864l;
                                                c10 = 9474;
                                                break;
                                            case ShapeTypes.RIBBON_2 /* 123 */:
                                                bVar2 = this.f19864l;
                                                c10 = 9488;
                                                break;
                                            case ShapeTypes.ELLIPSE_RIBBON /* 124 */:
                                                bVar2 = this.f19864l;
                                                c10 = 9492;
                                                break;
                                            case ShapeTypes.ELLIPSE_RIBBON_2 /* 125 */:
                                                bVar2 = this.f19864l;
                                                c10 = 9472;
                                                break;
                                            case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
                                                bVar2 = this.f19864l;
                                                c10 = 9496;
                                                break;
                                            case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                                                bVar2 = this.f19864l;
                                                c10 = 9484;
                                                break;
                                            default:
                                                a.a.m(33, "Invalid G2 character: ", iG5, str);
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                bVar2 = this.f19864l;
                                c10 = 8480;
                            }
                            bVar2.a(c10);
                        } else if (iG5 <= 159) {
                            if (iG5 <= 135) {
                                iG = 32;
                            } else if (iG5 <= 143) {
                                iG = 40;
                            } else if (iG5 <= 159) {
                                bVar4.m(2);
                                iG = bVar4.g(6) * 8;
                            }
                            bVar4.m(iG);
                        } else if (iG5 <= 255) {
                            if (iG5 == 160) {
                                bVar = this.f19864l;
                                c4 = 13252;
                            } else {
                                a.a.m(33, "Invalid G3 character: ", iG5, str);
                                bVar = this.f19864l;
                                c4 = '_';
                            }
                            bVar.a(c4);
                        } else {
                            a.a.m(37, "Invalid extended command: ", iG5, str);
                        }
                        z10 = true;
                    } else if (iG5 > 7) {
                        if (iG5 <= 15) {
                            i17 = 8;
                        } else if (iG5 <= 23) {
                            i17 = 16;
                        } else if (iG5 <= 31) {
                        }
                        bVar4.m(i17);
                    }
                } else if (iG4 <= 31) {
                    if (iG4 != 0) {
                        if (iG4 == i15) {
                            this.f19865m = j();
                        } else if (iG4 != i16) {
                            switch (iG4) {
                                case 12:
                                    k();
                                    break;
                                case 13:
                                    this.f19864l.a('\n');
                                    break;
                                case 14:
                                    break;
                                default:
                                    if (iG4 >= 17 && iG4 <= 23) {
                                        StringBuilder sb4 = new StringBuilder(55);
                                        sb4.append("Currently unsupported COMMAND_EXT1 Command: ");
                                        sb4.append(iG4);
                                        Log.w(str3, sb4.toString());
                                        bVar4.m(i16);
                                    } else if (iG4 < 24 || iG4 > 31) {
                                        a.a.m(31, "Invalid C0 command: ", iG4, str3);
                                    } else {
                                        StringBuilder sb5 = new StringBuilder(54);
                                        sb5.append("Currently unsupported COMMAND_P16 Command: ");
                                        sb5.append(iG4);
                                        Log.w(str3, sb5.toString());
                                        bVar4.m(16);
                                    }
                                    break;
                            }
                        } else {
                            SpannableStringBuilder spannableStringBuilder = this.f19864l.f19876b;
                            int length = spannableStringBuilder.length();
                            if (length > 0) {
                                spannableStringBuilder.delete(length - 1, length);
                            }
                        }
                    }
                    str = str3;
                    i10 = iE;
                } else {
                    if (iG4 <= 127) {
                        this.f19864l.a(iG4 == 127 ? (char) 9835 : (char) (iG4 & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    } else {
                        if (iG4 <= 159) {
                            b[] bVarArr = this.f19863k;
                            switch (iG4) {
                                case 128:
                                case 129:
                                case ShapeTypes.DOUBLE_WAVE /* 130 */:
                                case ShapeTypes.PLUS /* 131 */:
                                case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
                                case ShapeTypes.FLOW_CHART_DECISION /* 133 */:
                                case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                                case ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS /* 135 */:
                                    str2 = str3;
                                    i10 = iE;
                                    int i18 = iG4 - 128;
                                    if (this.f19868p != i18) {
                                        this.f19868p = i18;
                                        bVar3 = bVarArr[i18];
                                        this.f19864l = bVar3;
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                                    str2 = str3;
                                    i10 = iE;
                                    int i19 = 1;
                                    for (int i20 = 8; i19 <= i20; i20 = 8) {
                                        if (bVar4.f()) {
                                            b bVar5 = bVarArr[8 - i19];
                                            bVar5.f19875a.clear();
                                            bVar5.f19876b.clear();
                                            bVar5.f19889p = -1;
                                            bVar5.f19890q = -1;
                                            bVar5.f19891r = -1;
                                            bVar5.t = -1;
                                            bVar5.f19894v = 0;
                                        }
                                        i19++;
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_DOCUMENT /* 137 */:
                                    str2 = str3;
                                    i10 = iE;
                                    int i21 = 1;
                                    for (int i22 = 8; i21 <= i22; i22 = 8) {
                                        if (bVar4.f()) {
                                            bVarArr[8 - i21].d = true;
                                        }
                                        i21++;
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_MULTIDOCUMENT /* 138 */:
                                    str2 = str3;
                                    i10 = iE;
                                    int i23 = 1;
                                    for (int i24 = 8; i23 <= i24; i24 = 8) {
                                        if (bVar4.f()) {
                                            bVarArr[8 - i23].d = false;
                                        }
                                        i23++;
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_TERMINATOR /* 139 */:
                                    str2 = str3;
                                    i10 = iE;
                                    int i25 = 1;
                                    for (int i26 = 8; i25 <= i26; i26 = 8) {
                                        if (bVar4.f()) {
                                            b bVar6 = bVarArr[8 - i25];
                                            bVar6.d = !bVar6.d;
                                        }
                                        i25++;
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_PREPARATION /* 140 */:
                                    str2 = str3;
                                    i10 = iE;
                                    int i27 = 1;
                                    for (int i28 = 8; i27 <= i28; i28 = 8) {
                                        if (bVar4.f()) {
                                            bVarArr[8 - i27].d();
                                        }
                                        i27++;
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_MANUAL_INPUT /* 141 */:
                                    str2 = str3;
                                    i10 = iE;
                                    bVar4.m(8);
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_MANUAL_OPERATION /* 142 */:
                                    break;
                                case ShapeTypes.FLOW_CHART_CONNECTOR /* 143 */:
                                    str2 = str3;
                                    i10 = iE;
                                    k();
                                    str = str2;
                                    break;
                                case 144:
                                    str2 = str3;
                                    i10 = iE;
                                    if (this.f19864l.f19877c) {
                                        bVar4.g(4);
                                        bVar4.g(2);
                                        bVar4.g(2);
                                        boolean zF = bVar4.f();
                                        boolean zF2 = bVar4.f();
                                        bVar4.g(3);
                                        bVar4.g(3);
                                        this.f19864l.e(zF, zF2);
                                    } else {
                                        bVar4.m(16);
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_PUNCHED_TAPE /* 145 */:
                                    str2 = str3;
                                    i10 = iE;
                                    if (this.f19864l.f19877c) {
                                        int iC = b.c(bVar4.g(2), bVar4.g(2), bVar4.g(2), bVar4.g(2));
                                        int iC2 = b.c(bVar4.g(2), bVar4.g(2), bVar4.g(2), bVar4.g(2));
                                        bVar4.m(2);
                                        b.c(bVar4.g(2), bVar4.g(2), bVar4.g(2), 0);
                                        this.f19864l.f(iC, iC2);
                                    } else {
                                        bVar4.m(i17);
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_SUMMING_JUNCTION /* 146 */:
                                    str2 = str3;
                                    i10 = iE;
                                    if (this.f19864l.f19877c) {
                                        bVar4.m(4);
                                        int iG6 = bVar4.g(4);
                                        bVar4.m(2);
                                        bVar4.g(6);
                                        b bVar7 = this.f19864l;
                                        if (bVar7.f19894v != iG6) {
                                            bVar7.a('\n');
                                        }
                                        bVar7.f19894v = iG6;
                                    } else {
                                        bVar4.m(16);
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_OR /* 147 */:
                                case 148:
                                case ShapeTypes.FLOW_CHART_SORT /* 149 */:
                                case ShapeTypes.FLOW_CHART_EXTRACT /* 150 */:
                                default:
                                    i10 = iE;
                                    str = str3;
                                    a.a.m(31, "Invalid C1 command: ", iG4, str);
                                    break;
                                case ShapeTypes.FLOW_CHART_MERGE /* 151 */:
                                    str2 = str3;
                                    i10 = iE;
                                    if (this.f19864l.f19877c) {
                                        int iC3 = b.c(bVar4.g(2), bVar4.g(2), bVar4.g(2), bVar4.g(2));
                                        bVar4.g(2);
                                        b.c(bVar4.g(2), bVar4.g(2), bVar4.g(2), 0);
                                        bVar4.f();
                                        bVar4.f();
                                        bVar4.g(2);
                                        bVar4.g(2);
                                        int iG7 = bVar4.g(2);
                                        bVar4.m(8);
                                        b bVar8 = this.f19864l;
                                        bVar8.f19888o = iC3;
                                        bVar8.f19885l = iG7;
                                    } else {
                                        i17 = 32;
                                        bVar4.m(i17);
                                    }
                                    str = str2;
                                    break;
                                case ShapeTypes.FLOW_CHART_OFFLINE_STORAGE /* 152 */:
                                case 153:
                                case ShapeTypes.FLOW_CHART_MAGNETIC_TAPE /* 154 */:
                                case ShapeTypes.FLOW_CHART_MAGNETIC_DISK /* 155 */:
                                case ShapeTypes.FLOW_CHART_MAGNETIC_DRUM /* 156 */:
                                case ShapeTypes.FLOW_CHART_DISPLAY /* 157 */:
                                case ShapeTypes.FLOW_CHART_DELAY /* 158 */:
                                case ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS /* 159 */:
                                    int i29 = iG4 - 152;
                                    b bVar9 = bVarArr[i29];
                                    bVar4.m(i12);
                                    boolean zF3 = bVar4.f();
                                    boolean zF4 = bVar4.f();
                                    bVar4.f();
                                    int iG8 = bVar4.g(i15);
                                    boolean zF5 = bVar4.f();
                                    int iG9 = bVar4.g(7);
                                    int iG10 = bVar4.g(i16);
                                    int iG11 = bVar4.g(4);
                                    int iG12 = bVar4.g(4);
                                    bVar4.m(i12);
                                    i10 = iE;
                                    bVar4.g(6);
                                    bVar4.m(i12);
                                    int iG13 = bVar4.g(3);
                                    int iG14 = bVar4.g(3);
                                    str2 = str3;
                                    bVar9.f19877c = true;
                                    bVar9.d = zF3;
                                    bVar9.f19884k = zF4;
                                    bVar9.f19878e = iG8;
                                    bVar9.f19879f = zF5;
                                    bVar9.f19880g = iG9;
                                    bVar9.f19881h = iG10;
                                    bVar9.f19882i = iG11;
                                    int i30 = iG12 + 1;
                                    if (bVar9.f19883j != i30) {
                                        bVar9.f19883j = i30;
                                        while (true) {
                                            ArrayList arrayList = bVar9.f19875a;
                                            if ((zF4 && arrayList.size() >= bVar9.f19883j) || arrayList.size() >= 15) {
                                                arrayList.remove(0);
                                            }
                                        }
                                    }
                                    if (iG13 != 0 && bVar9.f19886m != iG13) {
                                        bVar9.f19886m = iG13;
                                        int i31 = iG13 - 1;
                                        int i32 = b.C[i31];
                                        boolean z11 = b.B[i31];
                                        int i33 = b.f19874z[i31];
                                        int i34 = b.A[i31];
                                        int i35 = b.f19873y[i31];
                                        bVar9.f19888o = i32;
                                        bVar9.f19885l = i35;
                                    }
                                    if (iG14 != 0 && bVar9.f19887n != iG14) {
                                        bVar9.f19887n = iG14;
                                        int i36 = iG14 - 1;
                                        int i37 = b.E[i36];
                                        int i38 = b.D[i36];
                                        bVar9.e(false, false);
                                        bVar9.f(b.f19872w, b.F[i36]);
                                    }
                                    if (this.f19868p != i29) {
                                        this.f19868p = i29;
                                        bVar3 = bVarArr[i29];
                                        this.f19864l = bVar3;
                                    }
                                    str = str2;
                                    break;
                            }
                        } else {
                            str = str3;
                            i10 = iE;
                            if (iG4 <= 255) {
                                this.f19864l.a((char) (iG4 & FunctionEval.FunctionID.EXTERNAL_FUNC));
                            } else {
                                a.a.m(33, "Invalid base command: ", iG4, str);
                            }
                        }
                        z10 = true;
                    }
                    str2 = str3;
                    i10 = iE;
                    str = str2;
                    z10 = true;
                }
                i15 = 3;
                i16 = 8;
                str3 = str;
                iE = i10;
                i12 = 2;
            }
            if (z10) {
                this.f19865m = j();
            }
        }
        this.f19867o = null;
    }

    public final List<y9.a> j() {
        Layout.Alignment alignment;
        float f10;
        float f11;
        a aVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            b[] bVarArr = this.f19863k;
            b bVar = bVarArr[i10];
            if (!(!bVar.f19877c || (bVar.f19875a.isEmpty() && bVar.f19876b.length() == 0))) {
                b bVar2 = bVarArr[i10];
                if (bVar2.d) {
                    boolean z10 = bVar2.f19877c;
                    ArrayList arrayList2 = bVar2.f19875a;
                    if (!z10 || (arrayList2.isEmpty() && bVar2.f19876b.length() == 0)) {
                        aVar = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i11));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) bVar2.b());
                        int i12 = bVar2.f19885l;
                        if (i12 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i12 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i12 != 2) {
                            if (i12 != 3) {
                                throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.a(43, "Unexpected justification value: ", bVar2.f19885l));
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        if (bVar2.f19879f) {
                            f10 = bVar2.f19881h / 99.0f;
                            f11 = bVar2.f19880g / 99.0f;
                        } else {
                            f10 = bVar2.f19881h / 209.0f;
                            f11 = bVar2.f19880g / 74.0f;
                        }
                        float f12 = (f10 * 0.9f) + 0.05f;
                        float f13 = (f11 * 0.9f) + 0.05f;
                        int i13 = bVar2.f19882i;
                        int i14 = i13 / 3;
                        int i15 = i14 == 0 ? 0 : i14 == 1 ? 1 : 2;
                        int i16 = i13 % 3;
                        int i17 = i16 == 0 ? 0 : i16 == 1 ? 1 : 2;
                        int i18 = bVar2.f19888o;
                        aVar = new a(spannableStringBuilder, alignment2, f13, i15, f12, i17, i18 != b.x, i18, bVar2.f19878e);
                    }
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, a.f19869c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            arrayList3.add(((a) arrayList.get(i19)).f19870a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void k() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f19863k[i10].d();
        }
    }
}
