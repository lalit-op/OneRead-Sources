package d9;

import a.i;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import ka.n;
import ka.o;
import ka.q;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import y8.h;
import y8.j;
import y8.t;
import y8.u;
import y8.w;
import y8.x;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final byte[] f10265b0 = {Field.EQ, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, Field.DDE, Field.DDE, Field.USERADDRESS, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] c0 = z.w("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final byte[] f10266d0 = {Field.INCLUDETEXT, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final byte[] f10267e0 = {Field.CONTROL, Field.FILESIZE, Field.SECTIONPAGES, 86, Field.ADVANCE, Field.ADVANCE, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, Field.DDEAUTO, 48, 48, 48, 32, Field.DDE, Field.DDE, Field.USERADDRESS, 32, 48, 48, 58, 48, 48, 58, 48, 48, Field.DDEAUTO, 48, 48, 48, 10};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final UUID f10268f0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Map<String, Integer> f10269g0;
    public long A;
    public long B;
    public e C;
    public e D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public byte Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10270a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public j f10271a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f10272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<b> f10273c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f10274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f10275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f10276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f10277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f10278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f10279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f10280k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q f10281l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f10282m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q f10283n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f10284o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f10285p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f10286q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f10287r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f10288s;
    public long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f10289u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10290v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10291w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10292y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10293z;

    public final class a implements d9.b {
        public a() {
        }
    }

    public static final class b {
        public byte[] N;
        public x T;
        public boolean U;
        public w X;
        public int Y;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f10296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10297c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f10300g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f10301h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f10302i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public w.a f10303j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f10304k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public com.google.android.exoplayer2.drm.b f10305l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f10306m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f10307n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f10308o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f10309p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f10310q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f10311r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f10312s = 0.0f;
        public float t = 0.0f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f10313u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public byte[] f10314v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f10315w = -1;
        public boolean x = false;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f10316y = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f10317z = -1;
        public int A = -1;
        public int B = 1000;
        public int C = 200;
        public float D = -1.0f;
        public float E = -1.0f;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public int O = 1;
        public int P = -1;
        public int Q = 8000;
        public long R = 0;
        public long S = 0;
        public boolean V = true;
        public String W = "eng";

        @EnsuresNonNull({"codecPrivate"})
        public final byte[] a(String str) throws ParserException {
            byte[] bArr = this.f10304k;
            if (bArr != null) {
                return bArr;
            }
            String strValueOf = String.valueOf(str);
            throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(strValueOf) : new String("Missing CodecPrivate for codec "), null);
        }
    }

    static {
        HashMap map = new HashMap();
        i.l(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090", ShapeTypes.MATH_EQUAL, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f10269g0 = Collections.unmodifiableMap(map);
    }

    public d() {
        d9.a aVar = new d9.a();
        this.f10286q = -1L;
        this.f10287r = -9223372036854775807L;
        this.f10288s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.f10293z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f10270a = aVar;
        aVar.d = new a();
        this.d = true;
        this.f10272b = new f();
        this.f10273c = new SparseArray<>();
        this.f10276g = new q(4);
        this.f10277h = new q(ByteBuffer.allocate(4).putInt(-1).array());
        this.f10278i = new q(4);
        this.f10274e = new q(o.f13407a);
        this.f10275f = new q(4);
        this.f10279j = new q();
        this.f10280k = new q();
        this.f10281l = new q(8);
        this.f10282m = new q();
        this.f10283n = new q();
        this.L = new int[1];
    }

    public static byte[] i(long j10, String str, long j11) {
        ka.a.c(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) (i10 * 3600)) * 1000000);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) (i11 * 60)) * 1000000);
        int i12 = (int) (j13 / 1000000);
        return z.w(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    public final void a(int i10) throws ParserException {
        if (this.C == null || this.D == null) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Element ");
            sb2.append(i10);
            sb2.append(" must be in a Cues");
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:178:0x039a  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:184:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:188:0x03d3 A[LOOP:6: B:185:0x03b6->B:188:0x03d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x03df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:194:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:196:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:198:0x0402  */
    /* JADX WARN: Code duplicated, block: B:202:0x0425 A[LOOP:9: B:201:0x0423->B:202:0x0425, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x0447  */
    /* JADX WARN: Code duplicated, block: B:207:0x0453 A[LOOP:8: B:197:0x0400->B:207:0x0453, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:225:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:231:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:474:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:476:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:477:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:479:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:481:0x09ca  */
    /* JADX WARN: Code duplicated, block: B:487:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:507:0x04d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x048a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:523:0x09d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x09d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:536:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x0492 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x045d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x040f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v119 */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // y8.h
    public final int b(y8.i iVar, t tVar) throws ParserException {
        int i10;
        boolean z10;
        b bVar;
        int i11;
        int i12;
        String str;
        q qVar;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        int i17;
        ?? r3;
        int i18;
        q qVar2;
        int i19;
        int i20;
        int i21;
        q qVar3;
        long j10;
        int i22;
        int i23;
        q qVar4;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        long j11;
        t tVar2;
        long position;
        boolean z11;
        long j12;
        t tVar3 = tVar;
        boolean z12 = false;
        this.F = false;
        boolean z13 = true;
        boolean z14 = true;
        while (true) {
            int i32 = -1;
            if (z14 && !this.F) {
                d9.a aVar = (d9.a) this.f10270a;
                ka.a.f(aVar.d);
                boolean z15 = z12;
                while (true) {
                    ArrayDeque<d9.a.C0098a> arrayDeque = aVar.f10258b;
                    d9.a.C0098a c0098aPeek = arrayDeque.peek();
                    if (c0098aPeek == null || iVar.getPosition() < c0098aPeek.f10264b) {
                        int i33 = aVar.f10260e;
                        int i34 = 8;
                        int i35 = 4;
                        byte[] bArr = aVar.f10257a;
                        f fVar = aVar.f10259c;
                        if (i33 == 0) {
                            long jB = fVar.b(iVar, z13, z15, 4);
                            if (jB == -2) {
                                iVar.i();
                                while (true) {
                                    iVar.a(z15 ? 1 : 0, i35, bArr);
                                    byte b10 = bArr[z15 ? 1 : 0];
                                    int i36 = 0;
                                    while (true) {
                                        if (i36 < i34) {
                                            long j13 = f.d[i36] & ((long) b10);
                                            i36++;
                                            if (j13 == 0) {
                                                i34 = 8;
                                            }
                                        } else {
                                            i36 = -1;
                                        }
                                    }
                                    if (i36 != i32 && i36 <= 4) {
                                        int iA = (int) f.a(bArr, i36, z15);
                                        d.this.getClass();
                                        if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                            iVar.j(i36);
                                            j11 = iA;
                                            z13 = true;
                                        }
                                    }
                                    iVar.j(1);
                                    i34 = 8;
                                    i35 = 4;
                                }
                            } else {
                                j11 = jB;
                            }
                            if (j11 == -1) {
                                z10 = false;
                                z14 = false;
                            } else {
                                aVar.f10261f = (int) j11;
                                aVar.f10260e = z13 ? 1 : 0;
                            }
                            if (z14) {
                                position = iVar.getPosition();
                                if (this.f10292y) {
                                    this.A = position;
                                    tVar2 = tVar;
                                    tVar2.f19022a = this.f10293z;
                                    this.f10292y = z10;
                                } else {
                                    tVar2 = tVar;
                                    if (this.f10290v) {
                                        j12 = this.A;
                                        if (j12 != -1) {
                                            tVar2.f19022a = j12;
                                            this.A = -1L;
                                        }
                                        if (z11) {
                                            return 1;
                                        }
                                    }
                                    z11 = false;
                                    if (z11) {
                                        return 1;
                                    }
                                }
                                z11 = true;
                                if (z11) {
                                    return 1;
                                }
                            } else {
                                tVar2 = tVar;
                            }
                            tVar3 = tVar2;
                            z12 = false;
                            z13 = true;
                        }
                        if (aVar.f10260e == z13) {
                            aVar.f10262g = fVar.b(iVar, z15, z13, 8);
                            aVar.f10260e = 2;
                        }
                        d9.b bVar2 = aVar.d;
                        int i37 = aVar.f10261f;
                        d.this.getClass();
                        int i38 = 3;
                        switch (i37) {
                            case ShapeTypes.PLUS /* 131 */:
                            case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                            case ShapeTypes.FLOW_CHART_MAGNETIC_DISK /* 155 */:
                            case ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS /* 159 */:
                            case ShapeTypes.MATH_PLUS /* 176 */:
                            case ShapeTypes.MATH_DIVIDE /* 179 */:
                            case ShapeTypes.CHART_STAR /* 186 */:
                            case 215:
                            case 231:
                            case 238:
                            case 241:
                            case 251:
                            case 16871:
                            case 16980:
                            case 17029:
                            case 17143:
                            case 18401:
                            case 18408:
                            case 20529:
                            case 20530:
                            case 21420:
                            case 21432:
                            case 21680:
                            case 21682:
                            case 21690:
                            case 21930:
                            case 21945:
                            case 21946:
                            case 21947:
                            case 21948:
                            case 21949:
                            case 21998:
                            case 22186:
                            case 22203:
                            case 25188:
                            case 30321:
                            case 2352003:
                            case 2807729:
                                i10 = 2;
                                break;
                            case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                            case 17026:
                            case 21358:
                            case 2274716:
                                i10 = 3;
                                break;
                            case 160:
                            case ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS /* 166 */:
                            case ShapeTypes.GEAR_9 /* 174 */:
                            case ShapeTypes.SQUARE_TABS /* 183 */:
                            case ShapeTypes.CHART_PLUS /* 187 */:
                            case 224:
                            case 225:
                            case 16868:
                            case 18407:
                            case 19899:
                            case 20532:
                            case 20533:
                            case 21936:
                            case 21968:
                            case 25152:
                            case 28032:
                            case 30113:
                            case 30320:
                            case 290298740:
                            case 357149030:
                            case 374648427:
                            case 408125543:
                            case 440786851:
                            case 475249515:
                            case 524531317:
                                i10 = 1;
                                break;
                            case ShapeTypes.ACTION_BUTTON_BLANK /* 161 */:
                            case ShapeTypes.ACTION_BUTTON_HELP /* 163 */:
                            case ShapeTypes.ACTION_BUTTON_FORWARD_NEXT /* 165 */:
                            case 16877:
                            case 16981:
                            case 18402:
                            case 21419:
                            case 25506:
                            case 30322:
                                i10 = 4;
                                break;
                            case ShapeTypes.MATH_NOT_EQUAL /* 181 */:
                            case 17545:
                            case 21969:
                            case 21970:
                            case 21971:
                            case 21972:
                            case 21973:
                            case 21974:
                            case 21975:
                            case 21976:
                            case 21977:
                            case 21978:
                            case 30323:
                            case 30324:
                            case 30325:
                                i10 = 5;
                                break;
                            default:
                                i10 = 0;
                                break;
                        }
                        if (i10 != 0) {
                            if (i10 == 1) {
                                long position2 = iVar.getPosition();
                                arrayDeque.push(new d9.a.C0098a(aVar.f10261f, aVar.f10262g + position2));
                                d9.b bVar3 = aVar.d;
                                int i39 = aVar.f10261f;
                                long j14 = aVar.f10262g;
                                d dVar = d.this;
                                ka.a.f(dVar.f10271a0);
                                if (i39 == 160) {
                                    z10 = false;
                                    dVar.Q = false;
                                } else if (i39 == 174) {
                                    z10 = false;
                                    dVar.f10289u = new b();
                                } else if (i39 == 187) {
                                    z10 = false;
                                    dVar.E = false;
                                } else if (i39 == 19899) {
                                    dVar.f10291w = -1;
                                    dVar.x = -1L;
                                } else if (i39 == 20533) {
                                    dVar.c(i39);
                                    dVar.f10289u.f10301h = true;
                                } else if (i39 == 21968) {
                                    dVar.c(i39);
                                    dVar.f10289u.x = true;
                                } else if (i39 == 408125543) {
                                    long j15 = dVar.f10286q;
                                    if (j15 != -1 && j15 != position2) {
                                        throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
                                    }
                                    dVar.f10286q = position2;
                                    dVar.f10285p = j14;
                                } else if (i39 == 475249515) {
                                    dVar.C = new e(2);
                                    dVar.D = new e(2);
                                } else if (i39 == 524531317 && !dVar.f10290v) {
                                    if (!dVar.d || dVar.f10293z == -1) {
                                        dVar.f10271a0.u(new u.b(dVar.t));
                                        dVar.f10290v = true;
                                    } else {
                                        dVar.f10292y = true;
                                    }
                                }
                                aVar.f10260e = z10 ? 1 : 0;
                                z14 = true;
                                if (z14) {
                                    position = iVar.getPosition();
                                    if (this.f10292y) {
                                        this.A = position;
                                        tVar2 = tVar;
                                        tVar2.f19022a = this.f10293z;
                                        this.f10292y = z10;
                                    } else {
                                        tVar2 = tVar;
                                        if (this.f10290v) {
                                            j12 = this.A;
                                            if (j12 != -1) {
                                                tVar2.f19022a = j12;
                                                this.A = -1L;
                                            }
                                            if (z11) {
                                                return 1;
                                            }
                                        }
                                        z11 = false;
                                        if (z11) {
                                            return 1;
                                        }
                                    }
                                    z11 = true;
                                    if (z11) {
                                        return 1;
                                    }
                                } else {
                                    tVar2 = tVar;
                                }
                                tVar3 = tVar2;
                                z12 = false;
                                z13 = true;
                            } else if (i10 == 2) {
                                long j16 = aVar.f10262g;
                                if (j16 > 8) {
                                    StringBuilder sb2 = new StringBuilder(42);
                                    sb2.append("Invalid integer size: ");
                                    sb2.append(j16);
                                    throw ParserException.createForMalformedContainer(sb2.toString(), null);
                                }
                                d9.b bVar4 = aVar.d;
                                int i40 = aVar.f10261f;
                                int i41 = (int) j16;
                                iVar.readFully(bArr, 0, i41);
                                int i42 = 0;
                                long j17 = 0;
                                while (i42 < i41) {
                                    j17 = (j17 << 8) | ((long) (bArr[i42] & 255));
                                    i42++;
                                    bArr = bArr;
                                }
                                d dVar2 = d.this;
                                dVar2.getClass();
                                if (i40 != 20529) {
                                    if (i40 != 20530) {
                                        switch (i40) {
                                            case ShapeTypes.PLUS /* 131 */:
                                                dVar2.c(i40);
                                                dVar2.f10289u.d = (int) j17;
                                                break;
                                            case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                                                dVar2.c(i40);
                                                dVar2.f10289u.V = j17 == 1;
                                                break;
                                            case ShapeTypes.FLOW_CHART_MAGNETIC_DISK /* 155 */:
                                                dVar2.I = dVar2.l(j17);
                                                break;
                                            case ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS /* 159 */:
                                                dVar2.c(i40);
                                                dVar2.f10289u.O = (int) j17;
                                                break;
                                            case ShapeTypes.MATH_PLUS /* 176 */:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10306m = (int) j17;
                                                break;
                                            case ShapeTypes.MATH_DIVIDE /* 179 */:
                                                dVar2.a(i40);
                                                dVar2.C.a(dVar2.l(j17));
                                                break;
                                            case ShapeTypes.CHART_STAR /* 186 */:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10307n = (int) j17;
                                                break;
                                            case 215:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10297c = (int) j17;
                                                break;
                                            case 231:
                                                dVar2.B = dVar2.l(j17);
                                                break;
                                            case 238:
                                                dVar2.P = (int) j17;
                                                break;
                                            case 241:
                                                if (!dVar2.E) {
                                                    dVar2.a(i40);
                                                    dVar2.D.a(j17);
                                                    dVar2.E = true;
                                                }
                                                break;
                                            case 251:
                                                dVar2.Q = true;
                                                break;
                                            case 16871:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10300g = (int) j17;
                                                break;
                                            case 16980:
                                                if (j17 != 3) {
                                                    StringBuilder sb3 = new StringBuilder(50);
                                                    sb3.append("ContentCompAlgo ");
                                                    sb3.append(j17);
                                                    sb3.append(" not supported");
                                                    throw ParserException.createForMalformedContainer(sb3.toString(), null);
                                                }
                                                break;
                                            case 17029:
                                                if (j17 < 1 || j17 > 2) {
                                                    StringBuilder sb4 = new StringBuilder(53);
                                                    sb4.append("DocTypeReadVersion ");
                                                    sb4.append(j17);
                                                    sb4.append(" not supported");
                                                    throw ParserException.createForMalformedContainer(sb4.toString(), null);
                                                }
                                                break;
                                            case 17143:
                                                if (j17 != 1) {
                                                    StringBuilder sb5 = new StringBuilder(50);
                                                    sb5.append("EBMLReadVersion ");
                                                    sb5.append(j17);
                                                    sb5.append(" not supported");
                                                    throw ParserException.createForMalformedContainer(sb5.toString(), null);
                                                }
                                                break;
                                            case 18401:
                                                if (j17 != 5) {
                                                    StringBuilder sb6 = new StringBuilder(49);
                                                    sb6.append("ContentEncAlgo ");
                                                    sb6.append(j17);
                                                    sb6.append(" not supported");
                                                    throw ParserException.createForMalformedContainer(sb6.toString(), null);
                                                }
                                                break;
                                            case 18408:
                                                if (j17 != 1) {
                                                    StringBuilder sb7 = new StringBuilder(56);
                                                    sb7.append("AESSettingsCipherMode ");
                                                    sb7.append(j17);
                                                    sb7.append(" not supported");
                                                    throw ParserException.createForMalformedContainer(sb7.toString(), null);
                                                }
                                                break;
                                            case 21420:
                                                dVar2.x = j17 + dVar2.f10286q;
                                                break;
                                            case 21432:
                                                int i43 = (int) j17;
                                                dVar2.c(i40);
                                                if (i43 == 0) {
                                                    bVar = dVar2.f10289u;
                                                    i11 = 0;
                                                } else if (i43 == 1) {
                                                    bVar = dVar2.f10289u;
                                                    i11 = 2;
                                                } else if (i43 == 3) {
                                                    dVar2.f10289u.f10315w = 1;
                                                } else if (i43 == 15) {
                                                    dVar2.f10289u.f10315w = 3;
                                                }
                                                bVar.f10315w = i11;
                                                break;
                                            case 21680:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10308o = (int) j17;
                                                break;
                                            case 21682:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10310q = (int) j17;
                                                break;
                                            case 21690:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10309p = (int) j17;
                                                break;
                                            case 21930:
                                                dVar2.c(i40);
                                                dVar2.f10289u.U = j17 == 1;
                                                break;
                                            case 21998:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10299f = (int) j17;
                                                break;
                                            case 22186:
                                                dVar2.c(i40);
                                                dVar2.f10289u.R = j17;
                                                break;
                                            case 22203:
                                                dVar2.c(i40);
                                                dVar2.f10289u.S = j17;
                                                break;
                                            case 25188:
                                                dVar2.c(i40);
                                                dVar2.f10289u.P = (int) j17;
                                                break;
                                            case 30321:
                                                dVar2.c(i40);
                                                int i44 = (int) j17;
                                                if (i44 == 0) {
                                                    dVar2.f10289u.f10311r = 0;
                                                } else if (i44 == 1) {
                                                    dVar2.f10289u.f10311r = 1;
                                                } else if (i44 == 2) {
                                                    dVar2.f10289u.f10311r = 2;
                                                } else if (i44 == 3) {
                                                    dVar2.f10289u.f10311r = 3;
                                                }
                                                break;
                                            case 2352003:
                                                dVar2.c(i40);
                                                dVar2.f10289u.f10298e = (int) j17;
                                                break;
                                            case 2807729:
                                                dVar2.f10287r = j17;
                                                break;
                                            default:
                                                switch (i40) {
                                                    case 21945:
                                                        dVar2.c(i40);
                                                        int i45 = (int) j17;
                                                        if (i45 == 1) {
                                                            dVar2.f10289u.A = 2;
                                                        } else if (i45 == 2) {
                                                            dVar2.f10289u.A = 1;
                                                        }
                                                        break;
                                                    case 21946:
                                                        dVar2.c(i40);
                                                        int i46 = (int) j17;
                                                        if (i46 != 1) {
                                                            if (i46 == 16) {
                                                                i38 = 6;
                                                            } else if (i46 == 18) {
                                                                i38 = 7;
                                                            } else if (i46 != 6 && i46 != 7) {
                                                                i38 = -1;
                                                            }
                                                        }
                                                        if (i38 != -1) {
                                                            dVar2.f10289u.f10317z = i38;
                                                        }
                                                        break;
                                                    case 21947:
                                                        dVar2.c(i40);
                                                        b bVar5 = dVar2.f10289u;
                                                        bVar5.x = true;
                                                        int i47 = (int) j17;
                                                        if (i47 == 1) {
                                                            i12 = 1;
                                                        } else if (i47 != 9) {
                                                            i12 = (i47 == 4 || i47 == 5 || i47 == 6 || i47 == 7) ? 2 : -1;
                                                        } else {
                                                            i12 = 6;
                                                        }
                                                        if (i12 != -1) {
                                                            bVar5.f10316y = i12;
                                                        }
                                                        break;
                                                    case 21948:
                                                        dVar2.c(i40);
                                                        dVar2.f10289u.B = (int) j17;
                                                        break;
                                                    case 21949:
                                                        dVar2.c(i40);
                                                        dVar2.f10289u.C = (int) j17;
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (j17 != 1) {
                                        StringBuilder sb8 = new StringBuilder(55);
                                        sb8.append("ContentEncodingScope ");
                                        sb8.append(j17);
                                        sb8.append(" not supported");
                                        throw ParserException.createForMalformedContainer(sb8.toString(), null);
                                    }
                                } else if (j17 != 0) {
                                    StringBuilder sb9 = new StringBuilder(55);
                                    sb9.append("ContentEncodingOrder ");
                                    sb9.append(j17);
                                    sb9.append(" not supported");
                                    throw ParserException.createForMalformedContainer(sb9.toString(), null);
                                }
                            } else if (i10 == 3) {
                                long j18 = aVar.f10262g;
                                if (j18 > 2147483647L) {
                                    StringBuilder sb10 = new StringBuilder(41);
                                    sb10.append("String element size: ");
                                    sb10.append(j18);
                                    throw ParserException.createForMalformedContainer(sb10.toString(), null);
                                }
                                d9.b bVar6 = aVar.d;
                                int i48 = aVar.f10261f;
                                int i49 = (int) j18;
                                if (i49 == 0) {
                                    str = "";
                                } else {
                                    byte[] bArr2 = new byte[i49];
                                    iVar.readFully(bArr2, 0, i49);
                                    while (i49 > 0) {
                                        int i50 = i49 - 1;
                                        if (bArr2[i50] == 0) {
                                            i49 = i50;
                                        } else {
                                            str = new String(bArr2, 0, i49);
                                        }
                                    }
                                    str = new String(bArr2, 0, i49);
                                }
                                d dVar3 = d.this;
                                dVar3.getClass();
                                if (i48 == 134) {
                                    dVar3.c(i48);
                                    dVar3.f10289u.f10296b = str;
                                } else if (i48 != 17026) {
                                    if (i48 == 21358) {
                                        dVar3.c(i48);
                                        dVar3.f10289u.f10295a = str;
                                    } else if (i48 == 2274716) {
                                        dVar3.c(i48);
                                        dVar3.f10289u.W = str;
                                    }
                                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                    StringBuilder sb11 = new StringBuilder(str.length() + 22);
                                    sb11.append("DocType ");
                                    sb11.append(str);
                                    sb11.append(" not supported");
                                    throw ParserException.createForMalformedContainer(sb11.toString(), null);
                                }
                            } else if (i10 == 4) {
                                d9.b bVar7 = aVar.d;
                                int i51 = aVar.f10261f;
                                int i52 = (int) aVar.f10262g;
                                d dVar4 = d.this;
                                SparseArray<b> sparseArray = dVar4.f10273c;
                                if (i51 == 161 || i51 == 163) {
                                    int i53 = dVar4.G;
                                    q qVar5 = dVar4.f10276g;
                                    if (i53 == 0) {
                                        f fVar2 = dVar4.f10272b;
                                        dVar4.M = (int) fVar2.b(iVar, z15, true, 8);
                                        dVar4.N = fVar2.f10322c;
                                        dVar4.I = -9223372036854775807L;
                                        dVar4.G = 1;
                                        qVar = qVar5;
                                        qVar.y(z15 ? 1 : 0);
                                    } else {
                                        qVar = qVar5;
                                    }
                                    b bVar8 = sparseArray.get(dVar4.M);
                                    if (bVar8 == null) {
                                        iVar.j(i52 - dVar4.N);
                                        dVar4.G = z15 ? 1 : 0;
                                    } else {
                                        bVar8.X.getClass();
                                        if (dVar4.G == 1) {
                                            dVar4.j(iVar, 3);
                                            int i54 = (qVar.f13436a[2] & 6) >> 1;
                                            if (i54 == 0) {
                                                dVar4.K = 1;
                                                int[] iArr2 = dVar4.L;
                                                if (iArr2 == null) {
                                                    iArr2 = new int[1];
                                                } else if (iArr2.length < 1) {
                                                    iArr2 = new int[Math.max(iArr2.length * 2, 1)];
                                                }
                                                dVar4.L = iArr2;
                                                iArr2[z15 ? 1 : 0] = (i52 - dVar4.N) - 3;
                                            } else {
                                                dVar4.j(iVar, 4);
                                                int i55 = (qVar.f13436a[3] & FunctionEval.FunctionID.EXTERNAL_FUNC) + 1;
                                                dVar4.K = i55;
                                                int[] iArr3 = dVar4.L;
                                                if (iArr3 == null) {
                                                    iArr3 = new int[i55];
                                                } else {
                                                    if (iArr3.length < i55) {
                                                        int length = iArr3.length;
                                                        i13 = 2;
                                                        iArr = new int[Math.max(length * 2, i55)];
                                                    }
                                                    dVar4.L = iArr;
                                                    if (i54 == i13) {
                                                        int i56 = (i52 - dVar4.N) - 4;
                                                        int i57 = dVar4.K;
                                                        Arrays.fill(iArr, z15 ? 1 : 0, i57, i56 / i57);
                                                    } else {
                                                        i14 = 1;
                                                        if (i54 == 1) {
                                                            i25 = 0;
                                                            i26 = 0;
                                                            i27 = 4;
                                                            while (true) {
                                                                i28 = dVar4.K - 1;
                                                                if (i25 < i28) {
                                                                    dVar4.L[i25] = z15 ? 1 : 0;
                                                                    while (true) {
                                                                        i27 += i14;
                                                                        dVar4.j(iVar, i27);
                                                                        i29 = qVar.f13436a[i27 - 1] & 255;
                                                                        int[] iArr4 = dVar4.L;
                                                                        i30 = iArr4[i25] + i29;
                                                                        iArr4[i25] = i30;
                                                                        if (i29 != 255) {
                                                                            break;
                                                                        }
                                                                        i14 = 1;
                                                                    }
                                                                    i26 += i30;
                                                                    i25++;
                                                                    i14 = 1;
                                                                } else {
                                                                    dVar4.L[i28] = ((i52 - dVar4.N) - i27) - i26;
                                                                }
                                                            }
                                                        } else {
                                                            if (i54 == 3) {
                                                                StringBuilder sb12 = new StringBuilder(36);
                                                                sb12.append("Unexpected lacing value: ");
                                                                sb12.append(i54);
                                                                throw ParserException.createForMalformedContainer(sb12.toString(), null);
                                                            }
                                                            i15 = 0;
                                                            i16 = 0;
                                                            i17 = 4;
                                                            r3 = z15;
                                                            while (true) {
                                                                i18 = dVar4.K - 1;
                                                                if (i15 < i18) {
                                                                    dVar4.L[i15] = r3;
                                                                    i17++;
                                                                    dVar4.j(iVar, i17);
                                                                    i19 = i17 - 1;
                                                                    if (qVar.f13436a[i19] != 0) {
                                                                        throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                                                                    }
                                                                    i20 = 8;
                                                                    i21 = 0;
                                                                    while (true) {
                                                                        if (i21 < i20) {
                                                                            i22 = 1 << (7 - i21);
                                                                            if ((qVar.f13436a[i19] & i22) != 0) {
                                                                                i23 = i17 + i21;
                                                                                dVar4.j(iVar, i23);
                                                                                qVar4 = qVar;
                                                                                j10 = qVar.f13436a[i19] & 255 & (~i22);
                                                                                i24 = i19 + 1;
                                                                                while (i24 < i23) {
                                                                                    q qVar6 = qVar4;
                                                                                    j10 = (j10 << 8) | ((long) (qVar6.f13436a[i24] & 255));
                                                                                    i24++;
                                                                                    i23 = i23;
                                                                                    qVar4 = qVar6;
                                                                                }
                                                                                qVar3 = qVar4;
                                                                                int i58 = i23;
                                                                                if (i15 > 0) {
                                                                                    j10 -= (1 << ((i21 * 7) + 6)) - 1;
                                                                                }
                                                                                i17 = i58;
                                                                            } else {
                                                                                i21++;
                                                                                i20 = 8;
                                                                            }
                                                                        } else {
                                                                            qVar3 = qVar;
                                                                            j10 = 0;
                                                                        }
                                                                    }
                                                                    if (j10 >= -2147483648L || j10 > 2147483647L) {
                                                                        throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                                                                    }
                                                                    int i59 = (int) j10;
                                                                    int[] iArr5 = dVar4.L;
                                                                    if (i15 != 0) {
                                                                        i59 += iArr5[i15 - 1];
                                                                    }
                                                                    iArr5[i15] = i59;
                                                                    i16 += i59;
                                                                    i15++;
                                                                    qVar = qVar3;
                                                                    r3 = 0;
                                                                } else {
                                                                    qVar2 = qVar;
                                                                    dVar4.L[i18] = ((i52 - dVar4.N) - i17) - i16;
                                                                }
                                                            }
                                                        }
                                                        byte[] bArr3 = qVar2.f13436a;
                                                        dVar4.H = dVar4.l((bArr3[1] & 255) | (bArr3[0] << 8)) + dVar4.B;
                                                        if (bVar8.d != 2 || (i51 == 163 && (qVar2.f13436a[2] & 128) == 128)) {
                                                            i31 = 1;
                                                        } else {
                                                            i31 = 0;
                                                        }
                                                        dVar4.O = i31;
                                                        dVar4.G = 2;
                                                        dVar4.J = 0;
                                                    }
                                                }
                                                iArr = iArr3;
                                                i13 = 2;
                                                dVar4.L = iArr;
                                                if (i54 == i13) {
                                                    int i510 = (i52 - dVar4.N) - 4;
                                                    int i511 = dVar4.K;
                                                    Arrays.fill(iArr, z15 ? 1 : 0, i511, i510 / i511);
                                                } else {
                                                    i14 = 1;
                                                    if (i54 == 1) {
                                                        i25 = 0;
                                                        i26 = 0;
                                                        i27 = 4;
                                                        while (true) {
                                                            i28 = dVar4.K - 1;
                                                            if (i25 < i28) {
                                                                dVar4.L[i25] = z15 ? 1 : 0;
                                                                while (true) {
                                                                    i27 += i14;
                                                                    dVar4.j(iVar, i27);
                                                                    i29 = qVar.f13436a[i27 - 1] & 255;
                                                                    int[] iArr6 = dVar4.L;
                                                                    i30 = iArr6[i25] + i29;
                                                                    iArr6[i25] = i30;
                                                                    if (i29 != 255) {
                                                                        break;
                                                                    }
                                                                    i14 = 1;
                                                                }
                                                                i26 += i30;
                                                                i25++;
                                                                i14 = 1;
                                                            } else {
                                                                dVar4.L[i28] = ((i52 - dVar4.N) - i27) - i26;
                                                            }
                                                        }
                                                    } else {
                                                        if (i54 == 3) {
                                                            StringBuilder sb13 = new StringBuilder(36);
                                                            sb13.append("Unexpected lacing value: ");
                                                            sb13.append(i54);
                                                            throw ParserException.createForMalformedContainer(sb13.toString(), null);
                                                        }
                                                        i15 = 0;
                                                        i16 = 0;
                                                        i17 = 4;
                                                        r3 = z15;
                                                        while (true) {
                                                            i18 = dVar4.K - 1;
                                                            if (i15 < i18) {
                                                                dVar4.L[i15] = r3;
                                                                i17++;
                                                                dVar4.j(iVar, i17);
                                                                i19 = i17 - 1;
                                                                if (qVar.f13436a[i19] != 0) {
                                                                    throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                                                                }
                                                                i20 = 8;
                                                                i21 = 0;
                                                                while (true) {
                                                                    if (i21 < i20) {
                                                                        i22 = 1 << (7 - i21);
                                                                        if ((qVar.f13436a[i19] & i22) != 0) {
                                                                            i23 = i17 + i21;
                                                                            dVar4.j(iVar, i23);
                                                                            qVar4 = qVar;
                                                                            j10 = qVar.f13436a[i19] & 255 & (~i22);
                                                                            i24 = i19 + 1;
                                                                            while (i24 < i23) {
                                                                                q qVar7 = qVar4;
                                                                                j10 = (j10 << 8) | ((long) (qVar7.f13436a[i24] & 255));
                                                                                i24++;
                                                                                i23 = i23;
                                                                                qVar4 = qVar7;
                                                                            }
                                                                            qVar3 = qVar4;
                                                                            int i512 = i23;
                                                                            if (i15 > 0) {
                                                                                j10 -= (1 << ((i21 * 7) + 6)) - 1;
                                                                            }
                                                                            i17 = i512;
                                                                        } else {
                                                                            i21++;
                                                                            i20 = 8;
                                                                        }
                                                                    } else {
                                                                        qVar3 = qVar;
                                                                        j10 = 0;
                                                                    }
                                                                }
                                                                if (j10 >= -2147483648L) {
                                                                }
                                                                throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                                                            }
                                                            qVar2 = qVar;
                                                            dVar4.L[i18] = ((i52 - dVar4.N) - i17) - i16;
                                                            iArr5[i15] = i59;
                                                            i16 += i59;
                                                            i15++;
                                                            qVar = qVar3;
                                                            r3 = 0;
                                                        }
                                                    }
                                                    byte[] bArr4 = qVar2.f13436a;
                                                    dVar4.H = dVar4.l((bArr4[1] & 255) | (bArr4[0] << 8)) + dVar4.B;
                                                    if (bVar8.d != 2) {
                                                        i31 = 1;
                                                    } else {
                                                        i31 = 1;
                                                    }
                                                    dVar4.O = i31;
                                                    dVar4.G = 2;
                                                    dVar4.J = 0;
                                                }
                                            }
                                            qVar2 = qVar;
                                            byte[] bArr5 = qVar2.f13436a;
                                            dVar4.H = dVar4.l((bArr5[1] & 255) | (bArr5[0] << 8)) + dVar4.B;
                                            if (bVar8.d != 2) {
                                                i31 = 1;
                                            } else {
                                                i31 = 1;
                                            }
                                            dVar4.O = i31;
                                            dVar4.G = 2;
                                            dVar4.J = 0;
                                        }
                                        if (i51 == 163) {
                                            while (true) {
                                                int i60 = dVar4.J;
                                                if (i60 < dVar4.K) {
                                                    dVar4.d(bVar8, ((long) ((dVar4.J * bVar8.f10298e) / 1000)) + dVar4.H, dVar4.O, dVar4.m(dVar4.L[i60], iVar, bVar8), 0);
                                                    dVar4.J++;
                                                } else {
                                                    dVar4.G = 0;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                int i61 = dVar4.J;
                                                if (i61 < dVar4.K) {
                                                    int[] iArr7 = dVar4.L;
                                                    iArr7[i61] = dVar4.m(iArr7[i61], iVar, bVar8);
                                                    dVar4.J++;
                                                }
                                            }
                                        }
                                    }
                                } else if (i51 != 165) {
                                    if (i51 == 16877) {
                                        dVar4.c(i51);
                                        b bVar9 = dVar4.f10289u;
                                        int i62 = bVar9.f10300g;
                                        if (i62 == 1685485123 || i62 == 1685480259) {
                                            byte[] bArr6 = new byte[i52];
                                            bVar9.N = bArr6;
                                            iVar.readFully(bArr6, z15 ? 1 : 0, i52);
                                        } else {
                                            iVar.j(i52);
                                        }
                                    } else if (i51 == 16981) {
                                        dVar4.c(i51);
                                        byte[] bArr7 = new byte[i52];
                                        dVar4.f10289u.f10302i = bArr7;
                                        iVar.readFully(bArr7, z15 ? 1 : 0, i52);
                                    } else if (i51 == 18402) {
                                        byte[] bArr8 = new byte[i52];
                                        iVar.readFully(bArr8, z15 ? 1 : 0, i52);
                                        dVar4.c(i51);
                                        dVar4.f10289u.f10303j = new w.a(1, bArr8, z15 ? 1 : 0, z15 ? 1 : 0);
                                    } else if (i51 == 21419) {
                                        q qVar8 = dVar4.f10278i;
                                        Arrays.fill(qVar8.f13436a, z15 ? (byte) 1 : (byte) 0);
                                        iVar.readFully(qVar8.f13436a, 4 - i52, i52);
                                        qVar8.B(z15 ? 1 : 0);
                                        dVar4.f10291w = (int) qVar8.s();
                                    } else if (i51 == 25506) {
                                        dVar4.c(i51);
                                        byte[] bArr9 = new byte[i52];
                                        dVar4.f10289u.f10304k = bArr9;
                                        iVar.readFully(bArr9, z15 ? 1 : 0, i52);
                                    } else {
                                        if (i51 != 30322) {
                                            StringBuilder sb14 = new StringBuilder(26);
                                            sb14.append("Unexpected id: ");
                                            sb14.append(i51);
                                            throw ParserException.createForMalformedContainer(sb14.toString(), null);
                                        }
                                        dVar4.c(i51);
                                        byte[] bArr10 = new byte[i52];
                                        dVar4.f10289u.f10314v = bArr10;
                                        iVar.readFully(bArr10, z15 ? 1 : 0, i52);
                                    }
                                } else if (dVar4.G == 2) {
                                    b bVar10 = sparseArray.get(dVar4.M);
                                    if (dVar4.P == 4 && "V_VP9".equals(bVar10.f10296b)) {
                                        q qVar9 = dVar4.f10283n;
                                        qVar9.y(i52);
                                        iVar.readFully(qVar9.f13436a, z15 ? 1 : 0, i52);
                                    } else {
                                        iVar.j(i52);
                                    }
                                }
                            } else {
                                if (i10 != 5) {
                                    StringBuilder sb15 = new StringBuilder(32);
                                    sb15.append("Invalid element type ");
                                    sb15.append(i10);
                                    throw ParserException.createForMalformedContainer(sb15.toString(), null);
                                }
                                long j19 = aVar.f10262g;
                                if (j19 != 4 && j19 != 8) {
                                    StringBuilder sb16 = new StringBuilder(40);
                                    sb16.append("Invalid float size: ");
                                    sb16.append(j19);
                                    throw ParserException.createForMalformedContainer(sb16.toString(), null);
                                }
                                d9.b bVar11 = aVar.d;
                                int i63 = aVar.f10261f;
                                int i64 = (int) j19;
                                iVar.readFully(bArr, z15 ? 1 : 0, i64);
                                long j20 = 0;
                                for (int i65 = 0; i65 < i64; i65++) {
                                    j20 = (j20 << 8) | ((long) (bArr[i65] & 255));
                                }
                                double dIntBitsToFloat = i64 == 4 ? Float.intBitsToFloat((int) j20) : Double.longBitsToDouble(j20);
                                d dVar5 = d.this;
                                if (i63 == 181) {
                                    dVar5.c(i63);
                                    dVar5.f10289u.Q = (int) dIntBitsToFloat;
                                } else if (i63 != 17545) {
                                    switch (i63) {
                                        case 21969:
                                            dVar5.c(i63);
                                            dVar5.f10289u.D = (float) dIntBitsToFloat;
                                            break;
                                        case 21970:
                                            dVar5.c(i63);
                                            dVar5.f10289u.E = (float) dIntBitsToFloat;
                                            break;
                                        case 21971:
                                            dVar5.c(i63);
                                            dVar5.f10289u.F = (float) dIntBitsToFloat;
                                            break;
                                        case 21972:
                                            dVar5.c(i63);
                                            dVar5.f10289u.G = (float) dIntBitsToFloat;
                                            break;
                                        case 21973:
                                            dVar5.c(i63);
                                            dVar5.f10289u.H = (float) dIntBitsToFloat;
                                            break;
                                        case 21974:
                                            dVar5.c(i63);
                                            dVar5.f10289u.I = (float) dIntBitsToFloat;
                                            break;
                                        case 21975:
                                            dVar5.c(i63);
                                            dVar5.f10289u.J = (float) dIntBitsToFloat;
                                            break;
                                        case 21976:
                                            dVar5.c(i63);
                                            dVar5.f10289u.K = (float) dIntBitsToFloat;
                                            break;
                                        case 21977:
                                            dVar5.c(i63);
                                            dVar5.f10289u.L = (float) dIntBitsToFloat;
                                            break;
                                        case 21978:
                                            dVar5.c(i63);
                                            dVar5.f10289u.M = (float) dIntBitsToFloat;
                                            break;
                                        default:
                                            switch (i63) {
                                                case 30323:
                                                    dVar5.c(i63);
                                                    dVar5.f10289u.f10312s = (float) dIntBitsToFloat;
                                                    break;
                                                case 30324:
                                                    dVar5.c(i63);
                                                    dVar5.f10289u.t = (float) dIntBitsToFloat;
                                                    break;
                                                case 30325:
                                                    dVar5.c(i63);
                                                    dVar5.f10289u.f10313u = (float) dIntBitsToFloat;
                                                    break;
                                                default:
                                                    dVar5.getClass();
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    dVar5.f10288s = (long) dIntBitsToFloat;
                                }
                                aVar.f10260e = z15 ? 1 : 0;
                            }
                            z10 = false;
                            aVar.f10260e = z10 ? 1 : 0;
                            z14 = true;
                            if (z14) {
                                position = iVar.getPosition();
                                if (this.f10292y) {
                                    this.A = position;
                                    tVar2 = tVar;
                                    tVar2.f19022a = this.f10293z;
                                    this.f10292y = z10;
                                } else {
                                    tVar2 = tVar;
                                    if (this.f10290v) {
                                        j12 = this.A;
                                        if (j12 != -1) {
                                            tVar2.f19022a = j12;
                                            this.A = -1L;
                                        }
                                        if (z11) {
                                            return 1;
                                        }
                                    }
                                    z11 = false;
                                    if (z11) {
                                        return 1;
                                    }
                                }
                                z11 = true;
                                if (z11) {
                                    return 1;
                                }
                            } else {
                                tVar2 = tVar;
                            }
                            tVar3 = tVar2;
                            z12 = false;
                            z13 = true;
                        } else {
                            iVar.j((int) aVar.f10262g);
                            z15 = false;
                            aVar.f10260e = 0;
                            tVar3 = tVar3;
                            z13 = true;
                            i32 = -1;
                        }
                    } else {
                        d.this.h(arrayDeque.pop().f10263a);
                    }
                    z10 = false;
                    z14 = true;
                    if (z14) {
                        position = iVar.getPosition();
                        if (this.f10292y) {
                            this.A = position;
                            tVar2 = tVar;
                            tVar2.f19022a = this.f10293z;
                            this.f10292y = z10;
                        } else {
                            tVar2 = tVar;
                            if (this.f10290v) {
                                j12 = this.A;
                                if (j12 != -1) {
                                    tVar2.f19022a = j12;
                                    this.A = -1L;
                                }
                                if (z11) {
                                    return 1;
                                }
                            }
                            z11 = false;
                            if (z11) {
                                return 1;
                            }
                        }
                        z11 = true;
                        if (z11) {
                            return 1;
                        }
                    } else {
                        tVar2 = tVar;
                    }
                    tVar3 = tVar2;
                    z12 = false;
                    z13 = true;
                }
            }
        }
        if (z14) {
            return 0;
        }
        int i66 = 0;
        while (true) {
            SparseArray<b> sparseArray2 = this.f10273c;
            if (i66 >= sparseArray2.size()) {
                return -1;
            }
            b bVarValueAt = sparseArray2.valueAt(i66);
            bVarValueAt.X.getClass();
            x xVar = bVarValueAt.T;
            if (xVar != null) {
                xVar.a(bVarValueAt.X, bVarValueAt.f10303j);
            }
            i66++;
        }
    }

    @EnsuresNonNull({"currentTrack"})
    public final void c(int i10) throws ParserException {
        if (this.f10289u != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(43);
        sb2.append("Element ");
        sb2.append(i10);
        sb2.append(" must be in a TrackEntry");
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @RequiresNonNull({"#1.output"})
    public final void d(b bVar, long j10, int i10, int i11, int i12) {
        byte b10;
        byte[] bArrI;
        int i13;
        int i14;
        String str;
        int i15;
        int i16;
        x xVar = bVar.T;
        if (xVar != null) {
            xVar.b(bVar.X, j10, i10, i11, i12, bVar.f10303j);
        } else {
            if ("S_TEXT/UTF8".equals(bVar.f10296b) || "S_TEXT/ASS".equals(bVar.f10296b) || "S_TEXT/WEBVTT".equals(bVar.f10296b)) {
                if (this.K > 1) {
                    str = "Skipping subtitle sample in laced block.";
                } else {
                    long j11 = this.I;
                    if (j11 == -9223372036854775807L) {
                        str = "Skipping subtitle sample with no duration.";
                    } else {
                        String str2 = bVar.f10296b;
                        q qVar = this.f10280k;
                        byte[] bArr = qVar.f13436a;
                        str2.getClass();
                        int iHashCode = str2.hashCode();
                        if (iHashCode != 738597099) {
                            if (iHashCode != 1045209816) {
                                if (iHashCode == 1422270023 && str2.equals("S_TEXT/UTF8")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (str2.equals("S_TEXT/WEBVTT")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                        } else if (str2.equals("S_TEXT/ASS")) {
                            b10 = 0;
                        } else {
                            b10 = -1;
                        }
                        if (b10 == 0) {
                            bArrI = i(j11, "%01d:%02d:%02d:%02d", 10000L);
                            i13 = 21;
                        } else if (b10 == 1) {
                            bArrI = i(j11, "%02d:%02d:%02d.%03d", 1000L);
                            i13 = 25;
                        } else {
                            if (b10 != 2) {
                                throw new IllegalArgumentException();
                            }
                            bArrI = i(j11, "%02d:%02d:%02d,%03d", 1000L);
                            i13 = 19;
                        }
                        System.arraycopy(bArrI, 0, bArr, i13, bArrI.length);
                        for (int i17 = qVar.f13437b; i17 < qVar.f13438c; i17++) {
                            if (qVar.f13436a[i17] == 0) {
                                qVar.A(i17);
                                break;
                            }
                        }
                        bVar.X.b(qVar.f13438c, qVar);
                        i14 = i11 + qVar.f13438c;
                    }
                }
                Log.w("MatroskaExtractor", str);
                i14 = i11;
            } else {
                i14 = i11;
            }
            if ((i10 & 268435456) == 0) {
                i15 = i10;
                i16 = i14;
            } else if (this.K > 1) {
                i16 = i14;
                i15 = i10 & (-268435457);
            } else {
                q qVar2 = this.f10283n;
                int i18 = qVar2.f13438c;
                bVar.X.e(qVar2, i18);
                i14 += i18;
                i15 = i10;
                i16 = i14;
            }
            bVar.X.c(j10, i15, i16, i12, bVar.f10303j);
        }
        this.F = true;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) throws EOFException, InterruptedIOException {
        e eVar = new e(0);
        y8.e eVar2 = (y8.e) iVar;
        long j10 = eVar2.f18990c;
        long j11 = 1024;
        if (j10 != -1 && j10 <= 1024) {
            j11 = j10;
        }
        int i10 = (int) j11;
        eVar2.e(((q) eVar.f10319b).f13436a, 0, 4, false);
        eVar.f10318a = 4;
        for (long jS = ((q) eVar.f10319b).s(); jS != 440786851; jS = ((long) (((q) eVar.f10319b).f13436a[0] & 255)) | ((jS << 8) & (-256))) {
            int i11 = eVar.f10318a + 1;
            eVar.f10318a = i11;
            if (i11 == i10) {
                return false;
            }
            eVar2.e(((q) eVar.f10319b).f13436a, 0, 1, false);
        }
        long jC = eVar.c(eVar2);
        long j12 = eVar.f10318a;
        if (jC == Long.MIN_VALUE) {
            return false;
        }
        if (j10 != -1 && j12 + jC >= j10) {
            return false;
        }
        while (true) {
            long j13 = eVar.f10318a;
            long j14 = j12 + jC;
            if (j13 >= j14) {
                return j13 == j14;
            }
            if (eVar.c(eVar2) == Long.MIN_VALUE) {
                return false;
            }
            long jC2 = eVar.c(eVar2);
            if (jC2 < 0 || jC2 > 2147483647L) {
                return false;
            }
            if (jC2 != 0) {
                int i12 = (int) jC2;
                eVar2.k(i12, false);
                eVar.f10318a += i12;
            }
        }
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.B = -9223372036854775807L;
        this.G = 0;
        d9.a aVar = (d9.a) this.f10270a;
        aVar.f10260e = 0;
        aVar.f10258b.clear();
        f fVar = aVar.f10259c;
        fVar.f10321b = 0;
        fVar.f10322c = 0;
        f fVar2 = this.f10272b;
        fVar2.f10321b = 0;
        fVar2.f10322c = 0;
        k();
        int i10 = 0;
        while (true) {
            SparseArray<b> sparseArray = this.f10273c;
            if (i10 >= sparseArray.size()) {
                return;
            }
            x xVar = sparseArray.valueAt(i10).T;
            if (xVar != null) {
                xVar.f19034b = false;
                xVar.f19035c = 0;
            }
            i10++;
        }
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f10271a0 = jVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:214:0x0346  */
    /* JADX WARN: Code duplicated, block: B:354:0x050b  */
    /* JADX WARN: Code duplicated, block: B:485:0x0813  */
    /* JADX WARN: Code duplicated, block: B:487:0x081b  */
    /* JADX WARN: Code duplicated, block: B:488:0x0834  */
    /* JADX WARN: Code duplicated, block: B:489:0x0838  */
    /* JADX WARN: Code duplicated, block: B:502:0x0864  */
    /* JADX WARN: Code duplicated, block: B:507:0x087b  */
    /* JADX WARN: Code duplicated, block: B:508:0x087d  */
    /* JADX WARN: Code duplicated, block: B:511:0x088a  */
    /* JADX WARN: Code duplicated, block: B:512:0x0897  */
    /* JADX WARN: Code duplicated, block: B:514:0x089d  */
    /* JADX WARN: Code duplicated, block: B:516:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:518:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:521:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:523:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:526:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:529:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:532:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:534:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:554:0x099c  */
    /* JADX WARN: Code duplicated, block: B:556:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:559:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:561:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:562:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:565:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:584:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:586:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:588:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:604:0x0a70  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [d9.d$b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v47, types: [boolean] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void h(int i10) throws ParserException {
        byte b10;
        boolean z10;
        byte b11;
        List<byte[]> listSingletonList;
        int i11;
        boolean z11;
        String strConcat;
        List<byte[]> list;
        String str;
        String str2;
        ArrayList arrayList;
        int i12;
        List<byte[]> list2;
        String str3;
        String str4;
        String str5;
        int i13;
        ArrayList arrayList2;
        Pair pair;
        Pair pair2;
        String str6;
        String str7;
        List<byte[]> list3;
        String str8;
        String str9;
        String str10;
        String string;
        int i14;
        StringBuilder sb2;
        String str11;
        String str12;
        List<byte[]> listOf;
        List<byte[]> list4;
        byte[] bArr;
        int i15;
        j0.a aVar;
        int i16;
        int i17;
        int i18;
        float f10;
        la.b bVar;
        String str13;
        int iIntValue;
        int i19;
        Map<String, Integer> map;
        byte[] bArr2;
        int i20;
        int i21;
        int i22;
        String str14;
        la.c cVarA;
        List<byte[]> list5;
        List<byte[]> list6;
        u bVar2;
        int i23;
        int i24;
        ka.a.f(this.f10271a0);
        SparseArray<b> sparseArray = this.f10273c;
        int i25 = 0;
        if (i10 == 160) {
            if (this.G != 2) {
                return;
            }
            int i26 = 0;
            for (int i27 = 0; i27 < this.K; i27++) {
                i26 += this.L[i27];
            }
            b bVar3 = sparseArray.get(this.M);
            bVar3.X.getClass();
            int i28 = 0;
            while (i28 < this.K) {
                long j10 = this.H + ((long) ((bVar3.f10298e * i28) / 1000));
                int i29 = this.O;
                if (i28 == 0 && !this.Q) {
                    i29 |= 1;
                }
                int i30 = this.L[i28];
                int i31 = i26 - i30;
                d(bVar3, j10, i29, i30, i31);
                i28++;
                i26 = i31;
            }
            this.G = 0;
            return;
        }
        if (i10 != 174) {
            if (i10 == 19899) {
                int i32 = this.f10291w;
                if (i32 != -1) {
                    long j11 = this.x;
                    if (j11 != -1) {
                        if (i32 == 475249515) {
                            this.f10293z = j11;
                            return;
                        }
                        return;
                    }
                }
                throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
            }
            if (i10 == 25152) {
                c(i10);
                b bVar4 = this.f10289u;
                if (bVar4.f10301h) {
                    w.a aVar2 = bVar4.f10303j;
                    if (aVar2 == null) {
                        throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    bVar4.f10305l = new com.google.android.exoplayer2.drm.b(null, true, new com.google.android.exoplayer2.drm.b.C0058b(com.google.android.exoplayer2.i.f6151a, null, "video/webm", aVar2.f19031b));
                    return;
                }
                return;
            }
            if (i10 == 28032) {
                c(i10);
                b bVar5 = this.f10289u;
                if (bVar5.f10301h && bVar5.f10302i != null) {
                    throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
                }
                return;
            }
            if (i10 == 357149030) {
                if (this.f10287r == -9223372036854775807L) {
                    this.f10287r = 1000000L;
                }
                long j12 = this.f10288s;
                if (j12 != -9223372036854775807L) {
                    this.t = l(j12);
                    return;
                }
                return;
            }
            if (i10 == 374648427) {
                if (sparseArray.size() == 0) {
                    throw ParserException.createForMalformedContainer("No valid tracks were found", null);
                }
                this.f10271a0.m();
                return;
            }
            if (i10 != 475249515) {
                return;
            }
            if (!this.f10290v) {
                j jVar = this.f10271a0;
                e eVar = this.C;
                e eVar2 = this.D;
                if (this.f10286q == -1 || this.t == -9223372036854775807L || eVar == null || (i23 = eVar.f10318a) == 0 || eVar2 == null || eVar2.f10318a != i23) {
                    bVar2 = new u.b(this.t);
                } else {
                    int[] iArrCopyOf = new int[i23];
                    long[] jArrCopyOf = new long[i23];
                    long[] jArrCopyOf2 = new long[i23];
                    long[] jArrCopyOf3 = new long[i23];
                    for (int i33 = 0; i33 < i23; i33++) {
                        jArrCopyOf3[i33] = eVar.b(i33);
                        jArrCopyOf[i33] = eVar2.b(i33) + this.f10286q;
                    }
                    while (true) {
                        i24 = i23 - 1;
                        if (i25 >= i24) {
                            break;
                        }
                        int i34 = i25 + 1;
                        iArrCopyOf[i25] = (int) (jArrCopyOf[i34] - jArrCopyOf[i25]);
                        jArrCopyOf2[i25] = jArrCopyOf3[i34] - jArrCopyOf3[i25];
                        i25 = i34;
                    }
                    iArrCopyOf[i24] = (int) ((this.f10286q + this.f10285p) - jArrCopyOf[i24]);
                    long j13 = this.t - jArrCopyOf3[i24];
                    jArrCopyOf2[i24] = j13;
                    if (j13 <= 0) {
                        StringBuilder sb3 = new StringBuilder(72);
                        sb3.append("Discarding last cue point with unexpected duration: ");
                        sb3.append(j13);
                        Log.w("MatroskaExtractor", sb3.toString());
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i24);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i24);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i24);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i24);
                    }
                    bVar2 = new y8.c(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                jVar.u(bVar2);
                this.f10290v = true;
            }
            this.C = null;
            this.D = null;
            return;
        }
        ?? r0 = this.f10289u;
        ka.a.f(r0);
        String str15 = r0.f10296b;
        if (str15 == null) {
            throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
        }
        int iS = 4;
        switch (str15.hashCode()) {
            case -2095576542:
                if (str15.equals("V_MPEG4/ISO/AP")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                break;
            case -2095575984:
                if (str15.equals("V_MPEG4/ISO/SP")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
                break;
            case -1985379776:
                if (str15.equals("A_MS/ACM")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
                break;
            case -1784763192:
                if (str15.equals("A_TRUEHD")) {
                    b10 = 3;
                } else {
                    b10 = -1;
                }
                break;
            case -1730367663:
                if (str15.equals("A_VORBIS")) {
                    b10 = 4;
                } else {
                    b10 = -1;
                }
                break;
            case -1482641358:
                if (str15.equals("A_MPEG/L2")) {
                    b10 = 5;
                } else {
                    b10 = -1;
                }
                break;
            case -1482641357:
                if (str15.equals("A_MPEG/L3")) {
                    b10 = 6;
                } else {
                    b10 = -1;
                }
                break;
            case -1373388978:
                if (str15.equals("V_MS/VFW/FOURCC")) {
                    b10 = 7;
                } else {
                    b10 = -1;
                }
                break;
            case -933872740:
                if (str15.equals("S_DVBSUB")) {
                    b10 = 8;
                } else {
                    b10 = -1;
                }
                break;
            case -538363189:
                if (str15.equals("V_MPEG4/ISO/ASP")) {
                    b10 = 9;
                } else {
                    b10 = -1;
                }
                break;
            case -538363109:
                if (str15.equals("V_MPEG4/ISO/AVC")) {
                    b10 = 10;
                } else {
                    b10 = -1;
                }
                break;
            case -425012669:
                if (str15.equals("S_VOBSUB")) {
                    b10 = 11;
                } else {
                    b10 = -1;
                }
                break;
            case -356037306:
                if (str15.equals("A_DTS/LOSSLESS")) {
                    b10 = 12;
                } else {
                    b10 = -1;
                }
                break;
            case 62923557:
                if (str15.equals("A_AAC")) {
                    b10 = 13;
                } else {
                    b10 = -1;
                }
                break;
            case 62923603:
                if (str15.equals("A_AC3")) {
                    b10 = 14;
                } else {
                    b10 = -1;
                }
                break;
            case 62927045:
                if (str15.equals("A_DTS")) {
                    b10 = 15;
                } else {
                    b10 = -1;
                }
                break;
            case 82318131:
                if (str15.equals("V_AV1")) {
                    b10 = 16;
                } else {
                    b10 = -1;
                }
                break;
            case 82338133:
                if (str15.equals("V_VP8")) {
                    b10 = 17;
                } else {
                    b10 = -1;
                }
                break;
            case 82338134:
                if (str15.equals("V_VP9")) {
                    b10 = 18;
                } else {
                    b10 = -1;
                }
                break;
            case 99146302:
                if (str15.equals("S_HDMV/PGS")) {
                    b10 = 19;
                } else {
                    b10 = -1;
                }
                break;
            case 444813526:
                if (str15.equals("V_THEORA")) {
                    b10 = 20;
                } else {
                    b10 = -1;
                }
                break;
            case 542569478:
                if (str15.equals("A_DTS/EXPRESS")) {
                    b10 = 21;
                } else {
                    b10 = -1;
                }
                break;
            case 635596514:
                if (str15.equals("A_PCM/FLOAT/IEEE")) {
                    b10 = 22;
                } else {
                    b10 = -1;
                }
                break;
            case 725948237:
                if (str15.equals("A_PCM/INT/BIG")) {
                    b10 = 23;
                } else {
                    b10 = -1;
                }
                break;
            case 725957860:
                if (str15.equals("A_PCM/INT/LIT")) {
                    b10 = 24;
                } else {
                    b10 = -1;
                }
                break;
            case 738597099:
                if (str15.equals("S_TEXT/ASS")) {
                    b10 = 25;
                } else {
                    b10 = -1;
                }
                break;
            case 855502857:
                if (str15.equals("V_MPEGH/ISO/HEVC")) {
                    b10 = 26;
                } else {
                    b10 = -1;
                }
                break;
            case 1045209816:
                if (str15.equals("S_TEXT/WEBVTT")) {
                    b10 = Field.NUMWORDS;
                } else {
                    b10 = -1;
                }
                break;
            case 1422270023:
                if (str15.equals("S_TEXT/UTF8")) {
                    b10 = Field.NUMCHARS;
                } else {
                    b10 = -1;
                }
                break;
            case 1809237540:
                if (str15.equals("V_MPEG2")) {
                    b10 = 29;
                } else {
                    b10 = -1;
                }
                break;
            case 1950749482:
                if (str15.equals("A_EAC3")) {
                    b10 = 30;
                } else {
                    b10 = -1;
                }
                break;
            case 1950789798:
                if (str15.equals("A_FLAC")) {
                    b10 = 31;
                } else {
                    b10 = -1;
                }
                break;
            case 1951062397:
                if (str15.equals("A_OPUS")) {
                    b10 = 32;
                } else {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
                z10 = true;
                break;
            default:
                z10 = false;
                break;
        }
        if (z10) {
            j jVar2 = this.f10271a0;
            int i35 = r0.f10297c;
            String str16 = r0.f10296b;
            str16.getClass();
            switch (str16) {
                case "V_MPEG4/ISO/AP":
                    b11 = 0;
                    break;
                case "V_MPEG4/ISO/SP":
                    b11 = 1;
                    break;
                case "A_MS/ACM":
                    b11 = 2;
                    break;
                case "A_TRUEHD":
                    b11 = 3;
                    break;
                case "A_VORBIS":
                    b11 = 4;
                    break;
                case "A_MPEG/L2":
                    b11 = 5;
                    break;
                case "A_MPEG/L3":
                    b11 = 6;
                    break;
                case "V_MS/VFW/FOURCC":
                    b11 = 7;
                    break;
                case "S_DVBSUB":
                    b11 = 8;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b11 = 9;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b11 = 10;
                    break;
                case "S_VOBSUB":
                    b11 = 11;
                    break;
                case "A_DTS/LOSSLESS":
                    b11 = 12;
                    break;
                case "A_AAC":
                    b11 = 13;
                    break;
                case "A_AC3":
                    b11 = 14;
                    break;
                case "A_DTS":
                    b11 = 15;
                    break;
                case "V_AV1":
                    b11 = 16;
                    break;
                case "V_VP8":
                    b11 = 17;
                    break;
                case "V_VP9":
                    b11 = 18;
                    break;
                case "S_HDMV/PGS":
                    b11 = 19;
                    break;
                case "V_THEORA":
                    b11 = 20;
                    break;
                case "A_DTS/EXPRESS":
                    b11 = 21;
                    break;
                case "A_PCM/FLOAT/IEEE":
                    b11 = 22;
                    break;
                case "A_PCM/INT/BIG":
                    b11 = 23;
                    break;
                case "A_PCM/INT/LIT":
                    b11 = 24;
                    break;
                case "S_TEXT/ASS":
                    b11 = 25;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b11 = 26;
                    break;
                case "S_TEXT/WEBVTT":
                    b11 = Field.NUMWORDS;
                    break;
                case "S_TEXT/UTF8":
                    b11 = Field.NUMCHARS;
                    break;
                case "V_MPEG2":
                    b11 = 29;
                    break;
                case "A_EAC3":
                    b11 = 30;
                    break;
                case "A_FLAC":
                    b11 = 31;
                    break;
                case "A_OPUS":
                    b11 = 32;
                    break;
                default:
                    b11 = -1;
                    break;
            }
            String str17 = "video/x-unknown";
            String str18 = "audio/raw";
            String str19 = "audio/x-unknown";
            switch (b11) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr3 = r0.f10304k;
                    str19 = "video/mp4v-es";
                    listSingletonList = bArr3 == null ? null : Collections.singletonList(bArr3);
                    str18 = str19;
                    i11 = -1;
                    list2 = listSingletonList;
                    str3 = null;
                    list5 = list2;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null && (cVarA = la.c.a(new q(bArr))) != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i36 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i37 = i36 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17 || (i20 = r0.f10309p) == i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = (r0.f10307n * i18) / (r0.f10306m * i20);
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f || r0.E == -1.0f || r0.F == -1.0f || r0.G == -1.0f || r0.H == -1.0f || r0.I == -1.0f || r0.J == -1.0f || r0.K == -1.0f || r0.L == -1.0f || r0.M == -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = new byte[25];
                                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder.put((byte) 0);
                                byteBufferOrder.putShort((short) ((r0.D * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((r0.E * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((r0.F * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((r0.G * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((r0.H * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((r0.I * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((r0.J * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((r0.K * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) (r0.L + 0.5f));
                                byteBufferOrder.putShort((short) (r0.M + 0.5f));
                                byteBufferOrder.putShort((short) r0.B);
                                byteBufferOrder.putShort((short) r0.C);
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0 || Float.compare(r0.f10312s, 0.0f) != 0 || Float.compare(r0.t, 0.0f) != 0) {
                            i19 = iIntValue;
                        } else if (Float.compare(r0.f10313u, 0.0f) == 0) {
                            i19 = 0;
                        } else if (Float.compare(r0.t, 90.0f) == 0) {
                            i19 = 90;
                        } else if (Float.compare(r0.t, -180.0f) == 0 || Float.compare(r0.t, 180.0f) == 0) {
                            i19 = ShapeTypes.MATH_EQUAL;
                        } else if (Float.compare(r0.t, -90.0f) == 0) {
                            i19 = 270;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18) && !"text/x-ssa".equals(str18) && !"text/vtt".equals(str18) && !"application/vobsub".equals(str18) && !"application/pgs".equals(str18) && !"application/dvbsubs".equals(str18)) {
                            throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null && !f10269g0.containsKey(str14)) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i37;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA = aVar.a();
                    w wVarR = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR;
                    wVarR.d(j0VarA);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 2:
                    q qVar = new q(r0.a(r0.f10296b));
                    try {
                        int iJ = qVar.j();
                        if (iJ != 1) {
                            if (iJ == 65534) {
                                qVar.B(24);
                                long jK = qVar.k();
                                UUID uuid = f10268f0;
                                if (jK != uuid.getMostSignificantBits() || qVar.k() != uuid.getLeastSignificantBits()) {
                                }
                                if (z11) {
                                    iS = z.s(r0.P);
                                    if (iS == 0) {
                                        int i38 = r0.P;
                                        StringBuilder sb4 = new StringBuilder(75);
                                        sb4.append("Unsupported PCM bit depth: ");
                                        sb4.append(i38);
                                        sb4.append(". Setting mimeType to audio/x-unknown");
                                        strConcat = sb4.toString();
                                    } else {
                                        i11 = -1;
                                        list = null;
                                        str = null;
                                    }
                                    bArr = r0.N;
                                    if (bArr != null) {
                                        str = cVarA.f13811a;
                                        str18 = "video/dolby-vision";
                                    }
                                    int i39 = r0.V | 0;
                                    if (r0.U) {
                                        i15 = 2;
                                    } else {
                                        i15 = 0;
                                    }
                                    int i310 = i39 | i15;
                                    aVar = new j0.a();
                                    if (n.i(str18)) {
                                        aVar.x = r0.O;
                                        aVar.f6217y = r0.Q;
                                        aVar.f6218z = iS;
                                        i16 = 1;
                                    } else if (n.k(str18)) {
                                        if (r0.f10310q == 0) {
                                            i21 = r0.f10308o;
                                            i17 = -1;
                                            if (i21 == -1) {
                                                i21 = r0.f10306m;
                                            }
                                            r0.f10308o = i21;
                                            i22 = r0.f10309p;
                                            if (i22 == -1) {
                                                i22 = r0.f10307n;
                                            }
                                            r0.f10309p = i22;
                                        } else {
                                            i17 = -1;
                                        }
                                        i18 = r0.f10308o;
                                        if (i18 != i17) {
                                            f10 = -1.0f;
                                        } else {
                                            f10 = -1.0f;
                                        }
                                        if (r0.x) {
                                            if (r0.D != -1.0f) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = null;
                                            }
                                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                                        } else {
                                            bVar = null;
                                        }
                                        str13 = r0.f10295a;
                                        if (str13 != null) {
                                            map = f10269g0;
                                            if (map.containsKey(str13)) {
                                                iIntValue = map.get(r0.f10295a).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (r0.f10311r == 0) {
                                            i19 = iIntValue;
                                        } else {
                                            i19 = iIntValue;
                                        }
                                        aVar.f6210p = r0.f10306m;
                                        aVar.f6211q = r0.f10307n;
                                        aVar.t = f10;
                                        aVar.f6213s = i19;
                                        aVar.f6214u = r0.f10314v;
                                        aVar.f6215v = r0.f10315w;
                                        aVar.f6216w = bVar;
                                        i16 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str18)) {
                                        }
                                        i16 = 3;
                                    }
                                    str14 = r0.f10295a;
                                    if (str14 != null) {
                                        aVar.f6197b = r0.f10295a;
                                    }
                                    aVar.b(i35);
                                    aVar.f6205k = str18;
                                    aVar.f6206l = i11;
                                    aVar.f6198c = r0.W;
                                    aVar.d = i310;
                                    aVar.f6207m = list;
                                    aVar.f6202h = str;
                                    aVar.f6208n = r0.f10305l;
                                    j0 j0VarA2 = aVar.a();
                                    w wVarR2 = jVar2.r(r0.f10297c, i16);
                                    r0.X = wVarR2;
                                    wVarR2.d(j0VarA2);
                                    sparseArray.put(r0.f10297c, (b) r0);
                                } else {
                                    strConcat = "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown");
                                }
                                Log.w("MatroskaExtractor", strConcat);
                                listSingletonList = null;
                                str18 = str19;
                                i11 = -1;
                                list2 = listSingletonList;
                                str3 = null;
                                list5 = list2;
                                str = str3;
                                list = list5;
                                iS = -1;
                                bArr = r0.N;
                                if (bArr != null) {
                                    str = cVarA.f13811a;
                                    str18 = "video/dolby-vision";
                                }
                                int i311 = r0.V | 0;
                                if (r0.U) {
                                    i15 = 2;
                                } else {
                                    i15 = 0;
                                }
                                int i312 = i311 | i15;
                                aVar = new j0.a();
                                if (n.i(str18)) {
                                    aVar.x = r0.O;
                                    aVar.f6217y = r0.Q;
                                    aVar.f6218z = iS;
                                    i16 = 1;
                                } else if (n.k(str18)) {
                                    if (r0.f10310q == 0) {
                                        i21 = r0.f10308o;
                                        i17 = -1;
                                        if (i21 == -1) {
                                            i21 = r0.f10306m;
                                        }
                                        r0.f10308o = i21;
                                        i22 = r0.f10309p;
                                        if (i22 == -1) {
                                            i22 = r0.f10307n;
                                        }
                                        r0.f10309p = i22;
                                    } else {
                                        i17 = -1;
                                    }
                                    i18 = r0.f10308o;
                                    if (i18 != i17) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (r0.x) {
                                        if (r0.D != -1.0f) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = null;
                                        }
                                        bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                                    } else {
                                        bVar = null;
                                    }
                                    str13 = r0.f10295a;
                                    if (str13 != null) {
                                        map = f10269g0;
                                        if (map.containsKey(str13)) {
                                            iIntValue = map.get(r0.f10295a).intValue();
                                        } else {
                                            iIntValue = -1;
                                        }
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (r0.f10311r == 0) {
                                        i19 = iIntValue;
                                    } else {
                                        i19 = iIntValue;
                                    }
                                    aVar.f6210p = r0.f10306m;
                                    aVar.f6211q = r0.f10307n;
                                    aVar.t = f10;
                                    aVar.f6213s = i19;
                                    aVar.f6214u = r0.f10314v;
                                    aVar.f6215v = r0.f10315w;
                                    aVar.f6216w = bVar;
                                    i16 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str18)) {
                                    }
                                    i16 = 3;
                                }
                                str14 = r0.f10295a;
                                if (str14 != null) {
                                    aVar.f6197b = r0.f10295a;
                                }
                                aVar.b(i35);
                                aVar.f6205k = str18;
                                aVar.f6206l = i11;
                                aVar.f6198c = r0.W;
                                aVar.d = i312;
                                aVar.f6207m = list;
                                aVar.f6202h = str;
                                aVar.f6208n = r0.f10305l;
                                j0 j0VarA3 = aVar.a();
                                w wVarR3 = jVar2.r(r0.f10297c, i16);
                                r0.X = wVarR3;
                                wVarR3.d(j0VarA3);
                                sparseArray.put(r0.f10297c, (b) r0);
                            }
                            z11 = false;
                            if (z11) {
                                iS = z.s(r0.P);
                                if (iS == 0) {
                                    int i313 = r0.P;
                                    StringBuilder sb5 = new StringBuilder(75);
                                    sb5.append("Unsupported PCM bit depth: ");
                                    sb5.append(i313);
                                    sb5.append(". Setting mimeType to audio/x-unknown");
                                    strConcat = sb5.toString();
                                } else {
                                    i11 = -1;
                                    list = null;
                                    str = null;
                                }
                                bArr = r0.N;
                                if (bArr != null) {
                                    str = cVarA.f13811a;
                                    str18 = "video/dolby-vision";
                                }
                                int i314 = r0.V | 0;
                                if (r0.U) {
                                    i15 = 2;
                                } else {
                                    i15 = 0;
                                }
                                int i315 = i314 | i15;
                                aVar = new j0.a();
                                if (n.i(str18)) {
                                    aVar.x = r0.O;
                                    aVar.f6217y = r0.Q;
                                    aVar.f6218z = iS;
                                    i16 = 1;
                                } else if (n.k(str18)) {
                                    if (r0.f10310q == 0) {
                                        i21 = r0.f10308o;
                                        i17 = -1;
                                        if (i21 == -1) {
                                            i21 = r0.f10306m;
                                        }
                                        r0.f10308o = i21;
                                        i22 = r0.f10309p;
                                        if (i22 == -1) {
                                            i22 = r0.f10307n;
                                        }
                                        r0.f10309p = i22;
                                    } else {
                                        i17 = -1;
                                    }
                                    i18 = r0.f10308o;
                                    if (i18 != i17) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (r0.x) {
                                        if (r0.D != -1.0f) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = null;
                                        }
                                        bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                                    } else {
                                        bVar = null;
                                    }
                                    str13 = r0.f10295a;
                                    if (str13 != null) {
                                        map = f10269g0;
                                        if (map.containsKey(str13)) {
                                            iIntValue = map.get(r0.f10295a).intValue();
                                        } else {
                                            iIntValue = -1;
                                        }
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (r0.f10311r == 0) {
                                        i19 = iIntValue;
                                    } else {
                                        i19 = iIntValue;
                                    }
                                    aVar.f6210p = r0.f10306m;
                                    aVar.f6211q = r0.f10307n;
                                    aVar.t = f10;
                                    aVar.f6213s = i19;
                                    aVar.f6214u = r0.f10314v;
                                    aVar.f6215v = r0.f10315w;
                                    aVar.f6216w = bVar;
                                    i16 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str18)) {
                                    }
                                    i16 = 3;
                                }
                                str14 = r0.f10295a;
                                if (str14 != null) {
                                    aVar.f6197b = r0.f10295a;
                                }
                                aVar.b(i35);
                                aVar.f6205k = str18;
                                aVar.f6206l = i11;
                                aVar.f6198c = r0.W;
                                aVar.d = i315;
                                aVar.f6207m = list;
                                aVar.f6202h = str;
                                aVar.f6208n = r0.f10305l;
                                j0 j0VarA4 = aVar.a();
                                w wVarR4 = jVar2.r(r0.f10297c, i16);
                                r0.X = wVarR4;
                                wVarR4.d(j0VarA4);
                                sparseArray.put(r0.f10297c, (b) r0);
                            } else {
                                strConcat = "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown");
                            }
                            Log.w("MatroskaExtractor", strConcat);
                            listSingletonList = null;
                            str18 = str19;
                            i11 = -1;
                            list2 = listSingletonList;
                            str3 = null;
                            list5 = list2;
                            str = str3;
                            list = list5;
                            iS = -1;
                            bArr = r0.N;
                            if (bArr != null) {
                                str = cVarA.f13811a;
                                str18 = "video/dolby-vision";
                            }
                            int i316 = r0.V | 0;
                            if (r0.U) {
                                i15 = 2;
                            } else {
                                i15 = 0;
                            }
                            int i317 = i316 | i15;
                            aVar = new j0.a();
                            if (n.i(str18)) {
                                aVar.x = r0.O;
                                aVar.f6217y = r0.Q;
                                aVar.f6218z = iS;
                                i16 = 1;
                            } else if (n.k(str18)) {
                                if (r0.f10310q == 0) {
                                    i21 = r0.f10308o;
                                    i17 = -1;
                                    if (i21 == -1) {
                                        i21 = r0.f10306m;
                                    }
                                    r0.f10308o = i21;
                                    i22 = r0.f10309p;
                                    if (i22 == -1) {
                                        i22 = r0.f10307n;
                                    }
                                    r0.f10309p = i22;
                                } else {
                                    i17 = -1;
                                }
                                i18 = r0.f10308o;
                                if (i18 != i17) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (r0.x) {
                                    if (r0.D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                                } else {
                                    bVar = null;
                                }
                                str13 = r0.f10295a;
                                if (str13 != null) {
                                    map = f10269g0;
                                    if (map.containsKey(str13)) {
                                        iIntValue = map.get(r0.f10295a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r0.f10311r == 0) {
                                    i19 = iIntValue;
                                } else {
                                    i19 = iIntValue;
                                }
                                aVar.f6210p = r0.f10306m;
                                aVar.f6211q = r0.f10307n;
                                aVar.t = f10;
                                aVar.f6213s = i19;
                                aVar.f6214u = r0.f10314v;
                                aVar.f6215v = r0.f10315w;
                                aVar.f6216w = bVar;
                                i16 = 2;
                            } else {
                                if ("application/x-subrip".equals(str18)) {
                                }
                                i16 = 3;
                            }
                            str14 = r0.f10295a;
                            if (str14 != null) {
                                aVar.f6197b = r0.f10295a;
                            }
                            aVar.b(i35);
                            aVar.f6205k = str18;
                            aVar.f6206l = i11;
                            aVar.f6198c = r0.W;
                            aVar.d = i317;
                            aVar.f6207m = list;
                            aVar.f6202h = str;
                            aVar.f6208n = r0.f10305l;
                            j0 j0VarA5 = aVar.a();
                            w wVarR5 = jVar2.r(r0.f10297c, i16);
                            r0.X = wVarR5;
                            wVarR5.d(j0VarA5);
                            sparseArray.put(r0.f10297c, (b) r0);
                            break;
                        }
                        z11 = true;
                        if (z11) {
                            iS = z.s(r0.P);
                            if (iS == 0) {
                                int i318 = r0.P;
                                StringBuilder sb6 = new StringBuilder(75);
                                sb6.append("Unsupported PCM bit depth: ");
                                sb6.append(i318);
                                sb6.append(". Setting mimeType to audio/x-unknown");
                                strConcat = sb6.toString();
                            } else {
                                i11 = -1;
                                list = null;
                                str = null;
                            }
                            bArr = r0.N;
                            if (bArr != null) {
                                str = cVarA.f13811a;
                                str18 = "video/dolby-vision";
                            }
                            int i319 = r0.V | 0;
                            if (r0.U) {
                                i15 = 2;
                            } else {
                                i15 = 0;
                            }
                            int i3110 = i319 | i15;
                            aVar = new j0.a();
                            if (n.i(str18)) {
                                aVar.x = r0.O;
                                aVar.f6217y = r0.Q;
                                aVar.f6218z = iS;
                                i16 = 1;
                            } else if (n.k(str18)) {
                                if (r0.f10310q == 0) {
                                    i21 = r0.f10308o;
                                    i17 = -1;
                                    if (i21 == -1) {
                                        i21 = r0.f10306m;
                                    }
                                    r0.f10308o = i21;
                                    i22 = r0.f10309p;
                                    if (i22 == -1) {
                                        i22 = r0.f10307n;
                                    }
                                    r0.f10309p = i22;
                                } else {
                                    i17 = -1;
                                }
                                i18 = r0.f10308o;
                                if (i18 != i17) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (r0.x) {
                                    if (r0.D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                                } else {
                                    bVar = null;
                                }
                                str13 = r0.f10295a;
                                if (str13 != null) {
                                    map = f10269g0;
                                    if (map.containsKey(str13)) {
                                        iIntValue = map.get(r0.f10295a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r0.f10311r == 0) {
                                    i19 = iIntValue;
                                } else {
                                    i19 = iIntValue;
                                }
                                aVar.f6210p = r0.f10306m;
                                aVar.f6211q = r0.f10307n;
                                aVar.t = f10;
                                aVar.f6213s = i19;
                                aVar.f6214u = r0.f10314v;
                                aVar.f6215v = r0.f10315w;
                                aVar.f6216w = bVar;
                                i16 = 2;
                            } else {
                                if ("application/x-subrip".equals(str18)) {
                                }
                                i16 = 3;
                            }
                            str14 = r0.f10295a;
                            if (str14 != null) {
                                aVar.f6197b = r0.f10295a;
                            }
                            aVar.b(i35);
                            aVar.f6205k = str18;
                            aVar.f6206l = i11;
                            aVar.f6198c = r0.W;
                            aVar.d = i3110;
                            aVar.f6207m = list;
                            aVar.f6202h = str;
                            aVar.f6208n = r0.f10305l;
                            j0 j0VarA6 = aVar.a();
                            w wVarR6 = jVar2.r(r0.f10297c, i16);
                            r0.X = wVarR6;
                            wVarR6.d(j0VarA6);
                            sparseArray.put(r0.f10297c, (b) r0);
                        } else {
                            strConcat = "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown");
                        }
                        Log.w("MatroskaExtractor", strConcat);
                        listSingletonList = null;
                        str18 = str19;
                        i11 = -1;
                        list2 = listSingletonList;
                        str3 = null;
                        list5 = list2;
                        str = str3;
                        list = list5;
                        iS = -1;
                        bArr = r0.N;
                        if (bArr != null) {
                            str = cVarA.f13811a;
                            str18 = "video/dolby-vision";
                        }
                        int i3111 = r0.V | 0;
                        if (r0.U) {
                            i15 = 2;
                        } else {
                            i15 = 0;
                        }
                        int i3112 = i3111 | i15;
                        aVar = new j0.a();
                        if (n.i(str18)) {
                            aVar.x = r0.O;
                            aVar.f6217y = r0.Q;
                            aVar.f6218z = iS;
                            i16 = 1;
                        } else if (n.k(str18)) {
                            if (r0.f10310q == 0) {
                                i21 = r0.f10308o;
                                i17 = -1;
                                if (i21 == -1) {
                                    i21 = r0.f10306m;
                                }
                                r0.f10308o = i21;
                                i22 = r0.f10309p;
                                if (i22 == -1) {
                                    i22 = r0.f10307n;
                                }
                                r0.f10309p = i22;
                            } else {
                                i17 = -1;
                            }
                            i18 = r0.f10308o;
                            if (i18 != i17) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (r0.x) {
                                if (r0.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                            } else {
                                bVar = null;
                            }
                            str13 = r0.f10295a;
                            if (str13 != null) {
                                map = f10269g0;
                                if (map.containsKey(str13)) {
                                    iIntValue = map.get(r0.f10295a).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r0.f10311r == 0) {
                                i19 = iIntValue;
                            } else {
                                i19 = iIntValue;
                            }
                            aVar.f6210p = r0.f10306m;
                            aVar.f6211q = r0.f10307n;
                            aVar.t = f10;
                            aVar.f6213s = i19;
                            aVar.f6214u = r0.f10314v;
                            aVar.f6215v = r0.f10315w;
                            aVar.f6216w = bVar;
                            i16 = 2;
                        } else {
                            if ("application/x-subrip".equals(str18)) {
                            }
                            i16 = 3;
                        }
                        str14 = r0.f10295a;
                        if (str14 != null) {
                            aVar.f6197b = r0.f10295a;
                        }
                        aVar.b(i35);
                        aVar.f6205k = str18;
                        aVar.f6206l = i11;
                        aVar.f6198c = r0.W;
                        aVar.d = i3112;
                        aVar.f6207m = list;
                        aVar.f6202h = str;
                        aVar.f6208n = r0.f10305l;
                        j0 j0VarA7 = aVar.a();
                        w wVarR7 = jVar2.r(r0.f10297c, i16);
                        r0.X = wVarR7;
                        wVarR7.d(j0VarA7);
                        sparseArray.put(r0.f10297c, (b) r0);
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
                    }
                    break;
                case 3:
                    r0.T = new x();
                    str2 = "audio/true-hd";
                    arrayList = null;
                    i12 = -1;
                    str18 = str2;
                    i11 = i12;
                    list2 = arrayList;
                    str3 = null;
                    list5 = list2;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3113 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3114 = i3113 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3114;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA8 = aVar.a();
                    w wVarR8 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR8;
                    wVarR8.d(j0VarA8);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 4:
                    byte[] bArrA = r0.a(r0.f10296b);
                    try {
                        try {
                            if (bArrA[0] != 2) {
                                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                            }
                            int i40 = 1;
                            int i41 = 0;
                            while (true) {
                                int i42 = bArrA[i40] & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                if (i42 != 255) {
                                    int i43 = i40 + 1;
                                    int i44 = i41 + i42;
                                    int i45 = 0;
                                    while (true) {
                                        int i46 = bArrA[i43] & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                        if (i46 != 255) {
                                            int i47 = i43 + 1;
                                            int i48 = i45 + i46;
                                            if (bArrA[i47] != 1) {
                                                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                            }
                                            byte[] bArr4 = new byte[i44];
                                            System.arraycopy(bArrA, i47, bArr4, 0, i44);
                                            int i49 = i47 + i44;
                                            if (bArrA[i49] != 3) {
                                                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                            }
                                            int i50 = i49 + i48;
                                            if (bArrA[i50] != 5) {
                                                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                            }
                                            byte[] bArr5 = new byte[bArrA.length - i50];
                                            System.arraycopy(bArrA, i50, bArr5, 0, bArrA.length - i50);
                                            ArrayList arrayList3 = new ArrayList(2);
                                            arrayList3.add(bArr4);
                                            arrayList3.add(bArr5);
                                            str2 = "audio/vorbis";
                                            i12 = 8192;
                                            arrayList = arrayList3;
                                            str18 = str2;
                                            i11 = i12;
                                            list2 = arrayList;
                                            str3 = null;
                                            list5 = list2;
                                            str = str3;
                                            list = list5;
                                            iS = -1;
                                            bArr = r0.N;
                                            if (bArr != null) {
                                                str = cVarA.f13811a;
                                                str18 = "video/dolby-vision";
                                            }
                                            int i3115 = r0.V | 0;
                                            if (r0.U) {
                                                i15 = 2;
                                            } else {
                                                i15 = 0;
                                            }
                                            int i3116 = i3115 | i15;
                                            aVar = new j0.a();
                                            if (n.i(str18)) {
                                                aVar.x = r0.O;
                                                aVar.f6217y = r0.Q;
                                                aVar.f6218z = iS;
                                                i16 = 1;
                                            } else if (n.k(str18)) {
                                                if (r0.f10310q == 0) {
                                                    i21 = r0.f10308o;
                                                    i17 = -1;
                                                    if (i21 == -1) {
                                                        i21 = r0.f10306m;
                                                    }
                                                    r0.f10308o = i21;
                                                    i22 = r0.f10309p;
                                                    if (i22 == -1) {
                                                        i22 = r0.f10307n;
                                                    }
                                                    r0.f10309p = i22;
                                                } else {
                                                    i17 = -1;
                                                }
                                                i18 = r0.f10308o;
                                                if (i18 != i17) {
                                                    f10 = -1.0f;
                                                } else {
                                                    f10 = -1.0f;
                                                }
                                                if (r0.x) {
                                                    if (r0.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                                                } else {
                                                    bVar = null;
                                                }
                                                str13 = r0.f10295a;
                                                if (str13 != null) {
                                                    map = f10269g0;
                                                    if (map.containsKey(str13)) {
                                                        iIntValue = map.get(r0.f10295a).intValue();
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r0.f10311r == 0) {
                                                    i19 = iIntValue;
                                                } else {
                                                    i19 = iIntValue;
                                                }
                                                aVar.f6210p = r0.f10306m;
                                                aVar.f6211q = r0.f10307n;
                                                aVar.t = f10;
                                                aVar.f6213s = i19;
                                                aVar.f6214u = r0.f10314v;
                                                aVar.f6215v = r0.f10315w;
                                                aVar.f6216w = bVar;
                                                i16 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str18)) {
                                                }
                                                i16 = 3;
                                            }
                                            str14 = r0.f10295a;
                                            if (str14 != null) {
                                                aVar.f6197b = r0.f10295a;
                                            }
                                            aVar.b(i35);
                                            aVar.f6205k = str18;
                                            aVar.f6206l = i11;
                                            aVar.f6198c = r0.W;
                                            aVar.d = i3116;
                                            aVar.f6207m = list;
                                            aVar.f6202h = str;
                                            aVar.f6208n = r0.f10305l;
                                            j0 j0VarA9 = aVar.a();
                                            w wVarR9 = jVar2.r(r0.f10297c, i16);
                                            r0.X = wVarR9;
                                            wVarR9.d(j0VarA9);
                                            sparseArray.put(r0.f10297c, (b) r0);
                                        } else {
                                            i45 += FunctionEval.FunctionID.EXTERNAL_FUNC;
                                            i43++;
                                        }
                                    }
                                } else {
                                    i41 += FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i40++;
                                }
                                break;
                            }
                        } catch (ArrayIndexOutOfBoundsException unused2) {
                        }
                    } catch (ArrayIndexOutOfBoundsException unused3) {
                        r0 = 0;
                    }
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", r0);
                case 5:
                    str4 = "audio/mpeg-L2";
                    str5 = str4;
                    i13 = 4096;
                    arrayList2 = null;
                    str3 = null;
                    int i51 = i13;
                    str9 = str5;
                    i11 = i51;
                    list6 = arrayList2;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3117 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3118 = i3117 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3118;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA10 = aVar.a();
                    w wVarR10 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR10;
                    wVarR10.d(j0VarA10);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 6:
                    str4 = "audio/mpeg";
                    str5 = str4;
                    i13 = 4096;
                    arrayList2 = null;
                    str3 = null;
                    int i52 = i13;
                    str9 = str5;
                    i11 = i52;
                    list6 = arrayList2;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3119 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i31110 = i3119 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i31110;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA11 = aVar.a();
                    w wVarR11 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR11;
                    wVarR11.d(j0VarA11);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 7:
                    byte[] bArrA2 = r0.a(r0.f10296b);
                    try {
                        ka.a.c(16 <= bArrA2.length);
                        long j14 = ((((long) bArrA2[17]) & 255) << 8) | (((long) bArrA2[16]) & 255) | ((((long) bArrA2[18]) & 255) << 16) | ((((long) bArrA2[19]) & 255) << 24);
                        if (j14 == 1482049860) {
                            pair2 = new Pair("video/divx", null);
                        } else if (j14 == 859189832) {
                            pair2 = new Pair("video/3gpp", null);
                        } else {
                            if (j14 == 826496599) {
                                int i53 = 40;
                                while (true) {
                                    if (i53 >= bArrA2.length - 4) {
                                        throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
                                    }
                                    if (bArrA2[i53] == 0 && bArrA2[i53 + 1] == 0 && bArrA2[i53 + 2] == 1) {
                                        if (bArrA2[i53 + 3] == 15) {
                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrA2, i53, bArrA2.length)));
                                        }
                                    }
                                    i53++;
                                }
                            } else {
                                Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                pair = new Pair("video/x-unknown", null);
                            }
                            pair2 = pair;
                        }
                        str6 = (String) pair2.first;
                        listOf = (List) pair2.second;
                        str9 = str6;
                        str10 = null;
                        list4 = listOf;
                        str3 = str10;
                        i11 = -1;
                        list6 = list4;
                        str18 = str9;
                        list5 = list6;
                        str = str3;
                        list = list5;
                        iS = -1;
                        bArr = r0.N;
                        if (bArr != null) {
                            str = cVarA.f13811a;
                            str18 = "video/dolby-vision";
                        }
                        int i31111 = r0.V | 0;
                        if (r0.U) {
                            i15 = 2;
                        } else {
                            i15 = 0;
                        }
                        int i31112 = i31111 | i15;
                        aVar = new j0.a();
                        if (n.i(str18)) {
                            aVar.x = r0.O;
                            aVar.f6217y = r0.Q;
                            aVar.f6218z = iS;
                            i16 = 1;
                        } else if (n.k(str18)) {
                            if (r0.f10310q == 0) {
                                i21 = r0.f10308o;
                                i17 = -1;
                                if (i21 == -1) {
                                    i21 = r0.f10306m;
                                }
                                r0.f10308o = i21;
                                i22 = r0.f10309p;
                                if (i22 == -1) {
                                    i22 = r0.f10307n;
                                }
                                r0.f10309p = i22;
                            } else {
                                i17 = -1;
                            }
                            i18 = r0.f10308o;
                            if (i18 != i17) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (r0.x) {
                                if (r0.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                            } else {
                                bVar = null;
                            }
                            str13 = r0.f10295a;
                            if (str13 != null) {
                                map = f10269g0;
                                if (map.containsKey(str13)) {
                                    iIntValue = map.get(r0.f10295a).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r0.f10311r == 0) {
                                i19 = iIntValue;
                            } else {
                                i19 = iIntValue;
                            }
                            aVar.f6210p = r0.f10306m;
                            aVar.f6211q = r0.f10307n;
                            aVar.t = f10;
                            aVar.f6213s = i19;
                            aVar.f6214u = r0.f10314v;
                            aVar.f6215v = r0.f10315w;
                            aVar.f6216w = bVar;
                            i16 = 2;
                        } else {
                            if ("application/x-subrip".equals(str18)) {
                            }
                            i16 = 3;
                        }
                        str14 = r0.f10295a;
                        if (str14 != null) {
                            aVar.f6197b = r0.f10295a;
                        }
                        aVar.b(i35);
                        aVar.f6205k = str18;
                        aVar.f6206l = i11;
                        aVar.f6198c = r0.W;
                        aVar.d = i31112;
                        aVar.f6207m = list;
                        aVar.f6202h = str;
                        aVar.f6208n = r0.f10305l;
                        j0 j0VarA12 = aVar.a();
                        w wVarR12 = jVar2.r(r0.f10297c, i16);
                        r0.X = wVarR12;
                        wVarR12.d(j0VarA12);
                        sparseArray.put(r0.f10297c, (b) r0);
                    } catch (ArrayIndexOutOfBoundsException unused4) {
                        throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
                    }
                    break;
                case 8:
                    byte[] bArr6 = new byte[4];
                    System.arraycopy(r0.a(r0.f10296b), 0, bArr6, 0, 4);
                    ImmutableList immutableListOf = ImmutableList.of(bArr6);
                    str6 = "application/dvbsubs";
                    listOf = immutableListOf;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i31113 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i31114 = i31113 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i31114;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA13 = aVar.a();
                    w wVarR13 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR13;
                    wVarR13.d(j0VarA13);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 10:
                    la.a aVarA = la.a.a(new q(r0.a(r0.f10296b)));
                    r0.Y = aVarA.f13802b;
                    str7 = "video/avc";
                    list3 = aVarA.f13801a;
                    str8 = aVarA.f13805f;
                    str18 = str7;
                    str12 = str8;
                    iS = -1;
                    str = str12;
                    list = list3;
                    i11 = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i31115 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i31116 = i31115 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i31116;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA14 = aVar.a();
                    w wVarR14 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR14;
                    wVarR14.d(j0VarA14);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 11:
                    str6 = "application/vobsub";
                    listOf = ImmutableList.of(r0.a(r0.f10296b));
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i31117 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i31118 = i31117 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i31118;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA15 = aVar.a();
                    w wVarR15 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR15;
                    wVarR15.d(j0VarA15);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 12:
                    str17 = "audio/vnd.dts.hd";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i31119 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311110 = i31119 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311110;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA16 = aVar.a();
                    w wVarR16 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR16;
                    wVarR16.d(j0VarA16);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 13:
                    List<byte[]> listSingletonList2 = Collections.singletonList(r0.a(r0.f10296b));
                    v8.a.C0210a c0210aC = v8.a.c(r0.f10304k);
                    r0.Q = c0210aC.f17015a;
                    r0.O = c0210aC.f17016b;
                    str9 = "audio/mp4a-latm";
                    str10 = c0210aC.f17017c;
                    list4 = listSingletonList2;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311111 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311112 = i311111 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311112;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA17 = aVar.a();
                    w wVarR17 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR17;
                    wVarR17.d(j0VarA17);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 14:
                    str17 = "audio/ac3";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311113 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311114 = i311113 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311114;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA18 = aVar.a();
                    w wVarR18 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR18;
                    wVarR18.d(j0VarA18);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 15:
                case 21:
                    str17 = "audio/vnd.dts";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311115 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311116 = i311115 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311116;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA19 = aVar.a();
                    w wVarR19 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR19;
                    wVarR19.d(j0VarA19);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 16:
                    str17 = "video/av01";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311117 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311118 = i311117 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311118;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA110 = aVar.a();
                    w wVarR110 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR110;
                    wVarR110.d(j0VarA110);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 17:
                    str17 = "video/x-vnd.on2.vp8";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311119 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3111110 = i311119 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3111110;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA111 = aVar.a();
                    w wVarR111 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR111;
                    wVarR111.d(j0VarA111);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 18:
                    str17 = "video/x-vnd.on2.vp9";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3111111 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3111112 = i3111111 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3111112;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA112 = aVar.a();
                    w wVarR112 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR112;
                    wVarR112.d(j0VarA112);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 19:
                    str17 = "application/pgs";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3111113 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3111114 = i3111113 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3111114;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA113 = aVar.a();
                    w wVarR113 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR113;
                    wVarR113.d(j0VarA113);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 20:
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3111115 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3111116 = i3111115 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3111116;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA114 = aVar.a();
                    w wVarR114 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR114;
                    wVarR114.d(j0VarA114);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 22:
                    int i54 = r0.P;
                    if (i54 != 32) {
                        StringBuilder sb7 = new StringBuilder(90);
                        sb7.append("Unsupported floating point PCM bit depth: ");
                        sb7.append(i54);
                        sb7.append(". Setting mimeType to audio/x-unknown");
                        string = sb7.toString();
                        Log.w("MatroskaExtractor", string);
                        str6 = str19;
                        listOf = null;
                        str9 = str6;
                        str10 = null;
                        list4 = listOf;
                        str3 = str10;
                        i11 = -1;
                        list6 = list4;
                        str18 = str9;
                        list5 = list6;
                        str = str3;
                        list = list5;
                        iS = -1;
                        bArr = r0.N;
                        if (bArr != null) {
                            str = cVarA.f13811a;
                            str18 = "video/dolby-vision";
                        }
                        int i3111117 = r0.V | 0;
                        if (r0.U) {
                            i15 = 2;
                        } else {
                            i15 = 0;
                        }
                        int i3111118 = i3111117 | i15;
                        aVar = new j0.a();
                        if (n.i(str18)) {
                            aVar.x = r0.O;
                            aVar.f6217y = r0.Q;
                            aVar.f6218z = iS;
                            i16 = 1;
                        } else if (n.k(str18)) {
                            if (r0.f10310q == 0) {
                                i21 = r0.f10308o;
                                i17 = -1;
                                if (i21 == -1) {
                                    i21 = r0.f10306m;
                                }
                                r0.f10308o = i21;
                                i22 = r0.f10309p;
                                if (i22 == -1) {
                                    i22 = r0.f10307n;
                                }
                                r0.f10309p = i22;
                            } else {
                                i17 = -1;
                            }
                            i18 = r0.f10308o;
                            if (i18 != i17) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (r0.x) {
                                if (r0.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                            } else {
                                bVar = null;
                            }
                            str13 = r0.f10295a;
                            if (str13 != null) {
                                map = f10269g0;
                                if (map.containsKey(str13)) {
                                    iIntValue = map.get(r0.f10295a).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r0.f10311r == 0) {
                                i19 = iIntValue;
                            } else {
                                i19 = iIntValue;
                            }
                            aVar.f6210p = r0.f10306m;
                            aVar.f6211q = r0.f10307n;
                            aVar.t = f10;
                            aVar.f6213s = i19;
                            aVar.f6214u = r0.f10314v;
                            aVar.f6215v = r0.f10315w;
                            aVar.f6216w = bVar;
                            i16 = 2;
                        } else {
                            if ("application/x-subrip".equals(str18)) {
                            }
                            i16 = 3;
                        }
                        str14 = r0.f10295a;
                        if (str14 != null) {
                            aVar.f6197b = r0.f10295a;
                        }
                        aVar.b(i35);
                        aVar.f6205k = str18;
                        aVar.f6206l = i11;
                        aVar.f6198c = r0.W;
                        aVar.d = i3111118;
                        aVar.f6207m = list;
                        aVar.f6202h = str;
                        aVar.f6208n = r0.f10305l;
                        j0 j0VarA115 = aVar.a();
                        w wVarR115 = jVar2.r(r0.f10297c, i16);
                        r0.X = wVarR115;
                        wVarR115.d(j0VarA115);
                        sparseArray.put(r0.f10297c, (b) r0);
                    }
                    str12 = null;
                    list3 = null;
                    str = str12;
                    list = list3;
                    i11 = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3111119 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i31111110 = i3111119 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i31111110;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA116 = aVar.a();
                    w wVarR116 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR116;
                    wVarR116.d(j0VarA116);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 23:
                    i14 = r0.P;
                    if (i14 == 8) {
                        iS = 3;
                    } else if (i14 != 16) {
                        sb2 = new StringBuilder(86);
                        str11 = "Unsupported big endian PCM bit depth: ";
                        sb2.append(str11);
                        sb2.append(i14);
                        sb2.append(". Setting mimeType to audio/x-unknown");
                        string = sb2.toString();
                        Log.w("MatroskaExtractor", string);
                        str6 = str19;
                        listOf = null;
                        str9 = str6;
                        str10 = null;
                        list4 = listOf;
                        str3 = str10;
                        i11 = -1;
                        list6 = list4;
                        str18 = str9;
                        list5 = list6;
                        str = str3;
                        list = list5;
                        iS = -1;
                        bArr = r0.N;
                        if (bArr != null) {
                            str = cVarA.f13811a;
                            str18 = "video/dolby-vision";
                        }
                        int i31111111 = r0.V | 0;
                        if (r0.U) {
                            i15 = 2;
                        } else {
                            i15 = 0;
                        }
                        int i31111112 = i31111111 | i15;
                        aVar = new j0.a();
                        if (n.i(str18)) {
                            aVar.x = r0.O;
                            aVar.f6217y = r0.Q;
                            aVar.f6218z = iS;
                            i16 = 1;
                        } else if (n.k(str18)) {
                            if (r0.f10310q == 0) {
                                i21 = r0.f10308o;
                                i17 = -1;
                                if (i21 == -1) {
                                    i21 = r0.f10306m;
                                }
                                r0.f10308o = i21;
                                i22 = r0.f10309p;
                                if (i22 == -1) {
                                    i22 = r0.f10307n;
                                }
                                r0.f10309p = i22;
                            } else {
                                i17 = -1;
                            }
                            i18 = r0.f10308o;
                            if (i18 != i17) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (r0.x) {
                                if (r0.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                            } else {
                                bVar = null;
                            }
                            str13 = r0.f10295a;
                            if (str13 != null) {
                                map = f10269g0;
                                if (map.containsKey(str13)) {
                                    iIntValue = map.get(r0.f10295a).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r0.f10311r == 0) {
                                i19 = iIntValue;
                            } else {
                                i19 = iIntValue;
                            }
                            aVar.f6210p = r0.f10306m;
                            aVar.f6211q = r0.f10307n;
                            aVar.t = f10;
                            aVar.f6213s = i19;
                            aVar.f6214u = r0.f10314v;
                            aVar.f6215v = r0.f10315w;
                            aVar.f6216w = bVar;
                            i16 = 2;
                        } else {
                            if ("application/x-subrip".equals(str18)) {
                            }
                            i16 = 3;
                        }
                        str14 = r0.f10295a;
                        if (str14 != null) {
                            aVar.f6197b = r0.f10295a;
                        }
                        aVar.b(i35);
                        aVar.f6205k = str18;
                        aVar.f6206l = i11;
                        aVar.f6198c = r0.W;
                        aVar.d = i31111112;
                        aVar.f6207m = list;
                        aVar.f6202h = str;
                        aVar.f6208n = r0.f10305l;
                        j0 j0VarA117 = aVar.a();
                        w wVarR117 = jVar2.r(r0.f10297c, i16);
                        r0.X = wVarR117;
                        wVarR117.d(j0VarA117);
                        sparseArray.put(r0.f10297c, (b) r0);
                    } else {
                        iS = 268435456;
                    }
                    str12 = null;
                    list3 = null;
                    str = str12;
                    list = list3;
                    i11 = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i31111113 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i31111114 = i31111113 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i31111114;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA118 = aVar.a();
                    w wVarR118 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR118;
                    wVarR118.d(j0VarA118);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 24:
                    iS = z.s(r0.P);
                    if (iS == 0) {
                        i14 = r0.P;
                        sb2 = new StringBuilder(89);
                        str11 = "Unsupported little endian PCM bit depth: ";
                        sb2.append(str11);
                        sb2.append(i14);
                        sb2.append(". Setting mimeType to audio/x-unknown");
                        string = sb2.toString();
                        Log.w("MatroskaExtractor", string);
                        str6 = str19;
                        listOf = null;
                        str9 = str6;
                        str10 = null;
                        list4 = listOf;
                        str3 = str10;
                        i11 = -1;
                        list6 = list4;
                        str18 = str9;
                        list5 = list6;
                        str = str3;
                        list = list5;
                        iS = -1;
                        bArr = r0.N;
                        if (bArr != null) {
                            str = cVarA.f13811a;
                            str18 = "video/dolby-vision";
                        }
                        int i31111115 = r0.V | 0;
                        if (r0.U) {
                            i15 = 2;
                        } else {
                            i15 = 0;
                        }
                        int i31111116 = i31111115 | i15;
                        aVar = new j0.a();
                        if (n.i(str18)) {
                            aVar.x = r0.O;
                            aVar.f6217y = r0.Q;
                            aVar.f6218z = iS;
                            i16 = 1;
                        } else if (n.k(str18)) {
                            if (r0.f10310q == 0) {
                                i21 = r0.f10308o;
                                i17 = -1;
                                if (i21 == -1) {
                                    i21 = r0.f10306m;
                                }
                                r0.f10308o = i21;
                                i22 = r0.f10309p;
                                if (i22 == -1) {
                                    i22 = r0.f10307n;
                                }
                                r0.f10309p = i22;
                            } else {
                                i17 = -1;
                            }
                            i18 = r0.f10308o;
                            if (i18 != i17) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (r0.x) {
                                if (r0.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                            } else {
                                bVar = null;
                            }
                            str13 = r0.f10295a;
                            if (str13 != null) {
                                map = f10269g0;
                                if (map.containsKey(str13)) {
                                    iIntValue = map.get(r0.f10295a).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r0.f10311r == 0) {
                                i19 = iIntValue;
                            } else {
                                i19 = iIntValue;
                            }
                            aVar.f6210p = r0.f10306m;
                            aVar.f6211q = r0.f10307n;
                            aVar.t = f10;
                            aVar.f6213s = i19;
                            aVar.f6214u = r0.f10314v;
                            aVar.f6215v = r0.f10315w;
                            aVar.f6216w = bVar;
                            i16 = 2;
                        } else {
                            if ("application/x-subrip".equals(str18)) {
                            }
                            i16 = 3;
                        }
                        str14 = r0.f10295a;
                        if (str14 != null) {
                            aVar.f6197b = r0.f10295a;
                        }
                        aVar.b(i35);
                        aVar.f6205k = str18;
                        aVar.f6206l = i11;
                        aVar.f6198c = r0.W;
                        aVar.d = i31111116;
                        aVar.f6207m = list;
                        aVar.f6202h = str;
                        aVar.f6208n = r0.f10305l;
                        j0 j0VarA119 = aVar.a();
                        w wVarR119 = jVar2.r(r0.f10297c, i16);
                        r0.X = wVarR119;
                        wVarR119.d(j0VarA119);
                        sparseArray.put(r0.f10297c, (b) r0);
                    }
                    str12 = null;
                    list3 = null;
                    str = str12;
                    list = list3;
                    i11 = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i31111117 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i31111118 = i31111117 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i31111118;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1110 = aVar.a();
                    w wVarR1110 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1110;
                    wVarR1110.d(j0VarA1110);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 25:
                    str6 = "text/x-ssa";
                    listOf = ImmutableList.of(c0, r0.a(r0.f10296b));
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i31111119 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311111110 = i31111119 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311111110;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1111 = aVar.a();
                    w wVarR1111 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1111;
                    wVarR1111.d(j0VarA1111);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 26:
                    la.f fVarA = la.f.a(new q(r0.a(r0.f10296b)));
                    r0.Y = fVarA.f13832b;
                    str7 = "video/hevc";
                    list3 = fVarA.f13831a;
                    str8 = fVarA.d;
                    str18 = str7;
                    str12 = str8;
                    iS = -1;
                    str = str12;
                    list = list3;
                    i11 = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311111111 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311111112 = i311111111 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311111112;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1112 = aVar.a();
                    w wVarR1112 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1112;
                    wVarR1112.d(j0VarA1112);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 27:
                    str17 = "text/vtt";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311111113 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311111114 = i311111113 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311111114;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1113 = aVar.a();
                    w wVarR1113 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1113;
                    wVarR1113.d(j0VarA1113);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 28:
                    str17 = "application/x-subrip";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311111115 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311111116 = i311111115 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311111116;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1114 = aVar.a();
                    w wVarR1114 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1114;
                    wVarR1114.d(j0VarA1114);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 29:
                    str17 = "video/mpeg2";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311111117 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i311111118 = i311111117 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i311111118;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1115 = aVar.a();
                    w wVarR1115 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1115;
                    wVarR1115.d(j0VarA1115);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 30:
                    str17 = "audio/eac3";
                    str19 = str17;
                    str6 = str19;
                    listOf = null;
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i311111119 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3111111110 = i311111119 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3111111110;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1116 = aVar.a();
                    w wVarR1116 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1116;
                    wVarR1116.d(j0VarA1116);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 31:
                    str6 = "audio/flac";
                    listOf = Collections.singletonList(r0.a(r0.f10296b));
                    str9 = str6;
                    str10 = null;
                    list4 = listOf;
                    str3 = str10;
                    i11 = -1;
                    list6 = list4;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3111111111 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3111111112 = i3111111111 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3111111112;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1117 = aVar.a();
                    w wVarR1117 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1117;
                    wVarR1117.d(j0VarA1117);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                case 32:
                    ArrayList arrayList4 = new ArrayList(3);
                    arrayList4.add(r0.a(r0.f10296b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(r0.R).array());
                    arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r0.S).array());
                    str5 = "audio/opus";
                    i13 = 5760;
                    arrayList2 = arrayList4;
                    str3 = null;
                    int i55 = i13;
                    str9 = str5;
                    i11 = i55;
                    list6 = arrayList2;
                    str18 = str9;
                    list5 = list6;
                    str = str3;
                    list = list5;
                    iS = -1;
                    bArr = r0.N;
                    if (bArr != null) {
                        str = cVarA.f13811a;
                        str18 = "video/dolby-vision";
                    }
                    int i3111111113 = r0.V | 0;
                    if (r0.U) {
                        i15 = 2;
                    } else {
                        i15 = 0;
                    }
                    int i3111111114 = i3111111113 | i15;
                    aVar = new j0.a();
                    if (n.i(str18)) {
                        aVar.x = r0.O;
                        aVar.f6217y = r0.Q;
                        aVar.f6218z = iS;
                        i16 = 1;
                    } else if (n.k(str18)) {
                        if (r0.f10310q == 0) {
                            i21 = r0.f10308o;
                            i17 = -1;
                            if (i21 == -1) {
                                i21 = r0.f10306m;
                            }
                            r0.f10308o = i21;
                            i22 = r0.f10309p;
                            if (i22 == -1) {
                                i22 = r0.f10307n;
                            }
                            r0.f10309p = i22;
                        } else {
                            i17 = -1;
                        }
                        i18 = r0.f10308o;
                        if (i18 != i17) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (r0.x) {
                            if (r0.D != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            bVar = new la.b(r0.f10316y, r0.A, r0.f10317z, bArr2);
                        } else {
                            bVar = null;
                        }
                        str13 = r0.f10295a;
                        if (str13 != null) {
                            map = f10269g0;
                            if (map.containsKey(str13)) {
                                iIntValue = map.get(r0.f10295a).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            iIntValue = -1;
                        }
                        if (r0.f10311r == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        aVar.f6210p = r0.f10306m;
                        aVar.f6211q = r0.f10307n;
                        aVar.t = f10;
                        aVar.f6213s = i19;
                        aVar.f6214u = r0.f10314v;
                        aVar.f6215v = r0.f10315w;
                        aVar.f6216w = bVar;
                        i16 = 2;
                    } else {
                        if ("application/x-subrip".equals(str18)) {
                        }
                        i16 = 3;
                    }
                    str14 = r0.f10295a;
                    if (str14 != null) {
                        aVar.f6197b = r0.f10295a;
                    }
                    aVar.b(i35);
                    aVar.f6205k = str18;
                    aVar.f6206l = i11;
                    aVar.f6198c = r0.W;
                    aVar.d = i3111111114;
                    aVar.f6207m = list;
                    aVar.f6202h = str;
                    aVar.f6208n = r0.f10305l;
                    j0 j0VarA1118 = aVar.a();
                    w wVarR1118 = jVar2.r(r0.f10297c, i16);
                    r0.X = wVarR1118;
                    wVarR1118.d(j0VarA1118);
                    sparseArray.put(r0.f10297c, (b) r0);
                    break;
                default:
                    throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
            }
        }
        this.f10289u = null;
    }

    public final void j(y8.i iVar, int i10) {
        q qVar = this.f10276g;
        if (qVar.f13438c >= i10) {
            return;
        }
        byte[] bArr = qVar.f13436a;
        if (bArr.length < i10) {
            qVar.a(Math.max(bArr.length * 2, i10));
        }
        byte[] bArr2 = qVar.f13436a;
        int i11 = qVar.f13438c;
        iVar.readFully(bArr2, i11, i10 - i11);
        qVar.A(i10);
    }

    public final void k() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.f10279j.y(0);
    }

    public final long l(long j10) throws ParserException {
        long j11 = this.f10287r;
        if (j11 != -9223372036854775807L) {
            return z.E(j10, j11, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @RequiresNonNull({"#2.output"})
    public final int m(int i10, y8.i iVar, b bVar) throws ParserException {
        int iA;
        int iA2;
        int i11;
        if ("S_TEXT/UTF8".equals(bVar.f10296b)) {
            n(iVar, f10265b0, i10);
        } else if ("S_TEXT/ASS".equals(bVar.f10296b)) {
            n(iVar, f10266d0, i10);
        } else if ("S_TEXT/WEBVTT".equals(bVar.f10296b)) {
            n(iVar, f10267e0, i10);
        } else {
            w wVar = bVar.X;
            boolean z10 = this.U;
            q qVar = this.f10279j;
            if (!z10) {
                boolean z11 = bVar.f10301h;
                q qVar2 = this.f10276g;
                if (z11) {
                    this.O &= -1073741825;
                    if (!this.V) {
                        iVar.readFully(qVar2.f13436a, 0, 1);
                        this.R++;
                        byte b10 = qVar2.f13436a[0];
                        if ((b10 & 128) == 128) {
                            throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                        }
                        this.Y = b10;
                        this.V = true;
                    }
                    byte b11 = this.Y;
                    if ((b11 & 1) == 1) {
                        boolean z12 = (b11 & 2) == 2;
                        this.O |= 1073741824;
                        if (!this.Z) {
                            q qVar3 = this.f10281l;
                            iVar.readFully(qVar3.f13436a, 0, 8);
                            this.R += 8;
                            this.Z = true;
                            qVar2.f13436a[0] = (byte) ((z12 ? 128 : 0) | 8);
                            qVar2.B(0);
                            wVar.e(qVar2, 1);
                            this.S++;
                            qVar3.B(0);
                            wVar.e(qVar3, 8);
                            this.S += 8;
                        }
                        if (z12) {
                            if (!this.W) {
                                iVar.readFully(qVar2.f13436a, 0, 1);
                                this.R++;
                                qVar2.B(0);
                                this.X = qVar2.r();
                                this.W = true;
                            }
                            int i12 = this.X * 4;
                            qVar2.y(i12);
                            iVar.readFully(qVar2.f13436a, 0, i12);
                            this.R += i12;
                            short s10 = (short) ((this.X / 2) + 1);
                            int i13 = (s10 * 6) + 2;
                            ByteBuffer byteBuffer = this.f10284o;
                            if (byteBuffer == null || byteBuffer.capacity() < i13) {
                                this.f10284o = ByteBuffer.allocate(i13);
                            }
                            this.f10284o.position(0);
                            this.f10284o.putShort(s10);
                            int i14 = 0;
                            int i15 = 0;
                            while (true) {
                                i11 = this.X;
                                if (i14 >= i11) {
                                    break;
                                }
                                int iU = qVar2.u();
                                if (i14 % 2 == 0) {
                                    this.f10284o.putShort((short) (iU - i15));
                                } else {
                                    this.f10284o.putInt(iU - i15);
                                }
                                i14++;
                                i15 = iU;
                            }
                            int i16 = (i10 - this.R) - i15;
                            int i17 = i11 % 2;
                            ByteBuffer byteBuffer2 = this.f10284o;
                            if (i17 == 1) {
                                byteBuffer2.putInt(i16);
                            } else {
                                byteBuffer2.putShort((short) i16);
                                this.f10284o.putInt(0);
                            }
                            byte[] bArrArray = this.f10284o.array();
                            q qVar4 = this.f10282m;
                            qVar4.z(i13, bArrArray);
                            wVar.e(qVar4, i13);
                            this.S += i13;
                        }
                    }
                } else {
                    byte[] bArr = bVar.f10302i;
                    if (bArr != null) {
                        qVar.z(bArr.length, bArr);
                    }
                }
                if (bVar.f10299f > 0) {
                    this.O |= 268435456;
                    this.f10283n.y(0);
                    qVar2.y(4);
                    byte[] bArr2 = qVar2.f13436a;
                    bArr2[0] = (byte) ((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    bArr2[1] = (byte) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    bArr2[2] = (byte) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    bArr2[3] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    wVar.e(qVar2, 4);
                    this.S += 4;
                }
                this.U = true;
            }
            int i18 = i10 + qVar.f13438c;
            if (!"V_MPEG4/ISO/AVC".equals(bVar.f10296b) && !"V_MPEGH/ISO/HEVC".equals(bVar.f10296b)) {
                if (bVar.T != null) {
                    ka.a.e(qVar.f13438c == 0);
                    bVar.T.c(iVar);
                }
                while (true) {
                    int i19 = this.R;
                    if (i19 >= i18) {
                        break;
                    }
                    int i20 = i18 - i19;
                    int i21 = qVar.f13438c - qVar.f13437b;
                    if (i21 > 0) {
                        iA2 = Math.min(i20, i21);
                        wVar.b(iA2, qVar);
                    } else {
                        iA2 = wVar.a(iVar, i20, false);
                    }
                    this.R += iA2;
                    this.S += iA2;
                }
            } else {
                q qVar5 = this.f10275f;
                byte[] bArr3 = qVar5.f13436a;
                bArr3[0] = 0;
                bArr3[1] = 0;
                bArr3[2] = 0;
                int i22 = bVar.Y;
                int i23 = 4 - i22;
                while (this.R < i18) {
                    int i24 = this.T;
                    if (i24 == 0) {
                        int iMin = Math.min(i22, qVar.f13438c - qVar.f13437b);
                        iVar.readFully(bArr3, i23 + iMin, i22 - iMin);
                        if (iMin > 0) {
                            qVar.b(i23, iMin, bArr3);
                        }
                        this.R += i22;
                        qVar5.B(0);
                        this.T = qVar5.u();
                        q qVar6 = this.f10274e;
                        qVar6.B(0);
                        wVar.b(4, qVar6);
                        this.S += 4;
                    } else {
                        int i25 = qVar.f13438c - qVar.f13437b;
                        if (i25 > 0) {
                            iA = Math.min(i24, i25);
                            wVar.b(iA, qVar);
                        } else {
                            iA = wVar.a(iVar, i24, false);
                        }
                        this.R += iA;
                        this.S += iA;
                        this.T -= iA;
                    }
                }
            }
            if ("A_VORBIS".equals(bVar.f10296b)) {
                q qVar7 = this.f10277h;
                qVar7.B(0);
                wVar.b(4, qVar7);
                this.S += 4;
            }
        }
        int i26 = this.S;
        k();
        return i26;
    }

    public final void n(y8.i iVar, byte[] bArr, int i10) {
        int length = bArr.length + i10;
        q qVar = this.f10280k;
        byte[] bArr2 = qVar.f13436a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i10);
            qVar.z(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        iVar.readFully(qVar.f13436a, bArr.length, i10);
        qVar.B(0);
        qVar.A(length);
    }

    @Override // y8.h
    public final void release() {
    }
}
