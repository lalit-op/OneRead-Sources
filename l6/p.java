package l6;

import android.graphics.Color;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.google.ads.ADRequestList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f13775a = JsonReader.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", ADRequestList.ORDER_H, "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f13776b = JsonReader.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f13777c = JsonReader.a.a("nm");

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13778a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f13778a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13778a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x0252  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r4v12 */
    public static Layer a(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) {
        com.airbnb.lottie.parser.moshi.a aVar2;
        String str;
        byte b10;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        aVar.b();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        boolean z10 = false;
        Layer.MatteType matteType2 = matteType;
        String strI = "UNSET";
        long jG = 0;
        long jG2 = -1;
        float fD = 0.0f;
        float fD2 = 0.0f;
        String strI2 = null;
        Layer.LayerType layerType = null;
        String strI3 = null;
        i6.i iVarA = null;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        float fD3 = 1.0f;
        float fD4 = 0.0f;
        int iC3 = 0;
        int iC4 = 0;
        i6.c cVar = null;
        i6.h hVar = null;
        i6.b bVarY = null;
        boolean zU = false;
        com.airbnb.lottie.parser.moshi.a aVar3 = aVar;
        while (aVar.r()) {
            int i10 = 2;
            switch (aVar3.N(f13775a)) {
                case 0:
                    aVar2 = aVar;
                    strI = aVar.I();
                    aVar3 = aVar2;
                    break;
                case 1:
                    aVar2 = aVar;
                    jG = aVar.G();
                    aVar3 = aVar2;
                    break;
                case 2:
                    aVar2 = aVar;
                    strI3 = aVar.I();
                    aVar3 = aVar2;
                    break;
                case 3:
                    aVar2 = aVar;
                    int iG = aVar.G();
                    Layer.LayerType layerType2 = Layer.LayerType.UNKNOWN;
                    layerType = iG < layerType2.ordinal() ? Layer.LayerType.values()[iG] : layerType2;
                    aVar3 = aVar2;
                    break;
                case 4:
                    aVar2 = aVar;
                    jG2 = aVar.G();
                    aVar3 = aVar2;
                    break;
                case 5:
                    aVar2 = aVar;
                    iC = (int) (m6.g.c() * aVar.G());
                    aVar3 = aVar2;
                    break;
                case 6:
                    aVar2 = aVar;
                    iC2 = (int) (m6.g.c() * aVar.G());
                    aVar3 = aVar2;
                    break;
                case 7:
                    aVar2 = aVar;
                    color = Color.parseColor(aVar.I());
                    aVar3 = aVar2;
                    break;
                case 8:
                    aVar2 = aVar;
                    iVarA = c.a(aVar, eVar);
                    aVar3 = aVar2;
                    break;
                case 9:
                    aVar2 = aVar;
                    int iG2 = aVar.G();
                    if (iG2 >= Layer.MatteType.values().length) {
                        eVar.a("Unsupported matte type: " + iG2);
                    } else {
                        matteType2 = Layer.MatteType.values()[iG2];
                        int i11 = a.f13778a[matteType2.ordinal()];
                        if (i11 != 1) {
                            str = i11 == 2 ? "Unsupported matte type: Luma Inverted" : "Unsupported matte type: Luma";
                            eVar.f4915o++;
                        }
                        eVar.a(str);
                        eVar.f4915o++;
                    }
                    aVar3 = aVar2;
                    break;
                case 10:
                    Mask.MaskMode maskMode = null;
                    aVar.a();
                    while (aVar.r()) {
                        aVar.b();
                        Mask.MaskMode maskMode2 = maskMode;
                        Mask.MaskMode maskMode3 = maskMode2;
                        i6.d dVarZ = maskMode3;
                        boolean zU2 = false;
                        i6.a aVar4 = maskMode3;
                        while (aVar.r()) {
                            String strA0 = aVar.a0();
                            strA0.getClass();
                            int iHashCode = strA0.hashCode();
                            if (iHashCode != 111) {
                                if (iHashCode != 3588) {
                                    if (iHashCode != 104433) {
                                        if (iHashCode == 3357091 && strA0.equals("mode")) {
                                            b10 = 3;
                                        } else {
                                            b10 = -1;
                                        }
                                    } else if (strA0.equals("inv")) {
                                        b10 = 2;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (strA0.equals("pt")) {
                                    b10 = 1;
                                } else {
                                    b10 = -1;
                                }
                            } else if (strA0.equals("o")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            if (b10 == 0) {
                                dVarZ = rb.a.Z(aVar, eVar);
                            } else if (b10 == 1) {
                                aVar4 = new i6.a(o.a(m6.g.c(), eVar, x.f13788a, aVar), 1);
                            } else if (b10 == 2) {
                                zU2 = aVar.u();
                            } else if (b10 == 3) {
                                String strI4 = aVar.I();
                                strI4.getClass();
                                switch (strI4) {
                                    case "a":
                                        maskMode2 = Mask.MaskMode.MASK_MODE_ADD;
                                        break;
                                    case "i":
                                        eVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                        maskMode2 = Mask.MaskMode.MASK_MODE_INTERSECT;
                                        break;
                                    case "n":
                                        maskMode2 = Mask.MaskMode.MASK_MODE_NONE;
                                        break;
                                    case "s":
                                        maskMode2 = Mask.MaskMode.MASK_MODE_SUBTRACT;
                                        break;
                                    default:
                                        m6.c.b("Unknown mask mode " + strA0 + ". Defaulting to Add.");
                                        maskMode2 = Mask.MaskMode.MASK_MODE_ADD;
                                        break;
                                }
                            } else {
                                aVar.R();
                            }
                            aVar4 = aVar4;
                            dVarZ = dVarZ;
                        }
                        aVar.m();
                        arrayList.add(new Mask(maskMode2, aVar4, dVarZ, zU2));
                        maskMode = null;
                    }
                    aVar2 = aVar;
                    eVar.f4915o += arrayList.size();
                    aVar.h();
                    aVar3 = aVar2;
                    break;
                case 11:
                    aVar.a();
                    while (aVar.r()) {
                        j6.b bVarA = f.a(aVar, eVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    aVar.h();
                    aVar2 = aVar;
                    aVar3 = aVar2;
                    break;
                case 12:
                    aVar.b();
                    while (aVar.r()) {
                        int iN = aVar3.N(f13776b);
                        if (iN == 0) {
                            cVar = new i6.c(o.a(1.0f, eVar, g.f13758a, aVar3), 1);
                        } else if (iN != 1) {
                            aVar.P();
                            aVar.R();
                        } else {
                            aVar.a();
                            if (aVar.r()) {
                                JsonReader.a aVar5 = b.f13748a;
                                aVar.b();
                                i6.h hVar2 = null;
                                while (aVar.r()) {
                                    if (aVar3.N(b.f13748a) != 0) {
                                        aVar.P();
                                        aVar.R();
                                    } else {
                                        aVar.b();
                                        i6.b bVarY2 = null;
                                        i6.a aVarX = null;
                                        i6.b bVarY3 = null;
                                        i6.a aVarX2 = null;
                                        while (aVar.r()) {
                                            int iN2 = aVar3.N(b.f13749b);
                                            if (iN2 == 0) {
                                                aVarX = rb.a.X(aVar, eVar);
                                            } else if (iN2 == 1) {
                                                aVarX2 = rb.a.X(aVar, eVar);
                                            } else if (iN2 == i10) {
                                                bVarY2 = rb.a.Y(aVar3, eVar, true);
                                            } else if (iN2 != 3) {
                                                aVar.P();
                                                aVar.R();
                                            } else {
                                                bVarY3 = rb.a.Y(aVar3, eVar, true);
                                            }
                                            i10 = 2;
                                        }
                                        aVar.m();
                                        hVar2 = new i6.h(aVarX, aVarX2, bVarY2, bVarY3);
                                        i10 = 2;
                                    }
                                }
                                aVar.m();
                                if (hVar2 == null) {
                                    hVar2 = new i6.h(null, null, null, null);
                                }
                                hVar = hVar2;
                            }
                            while (aVar.r()) {
                                aVar.R();
                            }
                            aVar.h();
                        }
                        i10 = 2;
                    }
                    aVar.m();
                    break;
                case 13:
                    aVar.a();
                    ArrayList arrayList3 = new ArrayList();
                    while (aVar.r()) {
                        aVar.b();
                        while (aVar.r()) {
                            if (aVar3.N(f13777c) != 0) {
                                aVar.P();
                                aVar.R();
                            } else {
                                arrayList3.add(aVar.I());
                            }
                        }
                        aVar.m();
                    }
                    aVar.h();
                    eVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    aVar2 = aVar;
                    aVar3 = aVar2;
                    break;
                case 14:
                    fD3 = (float) aVar.D();
                    break;
                case 15:
                    fD4 = (float) aVar.D();
                    break;
                case 16:
                    iC3 = (int) (m6.g.c() * aVar.G());
                    break;
                case 17:
                    iC4 = (int) (m6.g.c() * aVar.G());
                    break;
                case 18:
                    fD = (float) aVar.D();
                    break;
                case 19:
                    fD2 = (float) aVar.D();
                    break;
                case 20:
                    bVarY = rb.a.Y(aVar3, eVar, z10);
                    break;
                case 21:
                    strI2 = aVar.I();
                    break;
                case 22:
                    zU = aVar.u();
                    break;
                default:
                    aVar2 = aVar;
                    aVar.P();
                    aVar.R();
                    aVar3 = aVar2;
                    break;
            }
            z10 = false;
        }
        aVar.m();
        float f10 = fD / fD3;
        float f11 = fD2 / fD3;
        ArrayList arrayList4 = new ArrayList();
        if (f10 > 0.0f) {
            arrayList4.add(new n6.a(eVar, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(f10)));
        }
        if (f11 <= 0.0f) {
            f11 = eVar.f4912l;
        }
        arrayList4.add(new n6.a(eVar, fValueOf, fValueOf, null, f10, Float.valueOf(f11)));
        arrayList4.add(new n6.a(eVar, fValueOf2, fValueOf2, null, f11, Float.valueOf(Float.MAX_VALUE)));
        if (strI.endsWith(".ai") || "ai".equals(strI2)) {
            eVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList2, eVar, strI, jG, layerType, jG2, strI3, arrayList, iVarA, iC, iC2, color, fD3, fD4, iC3, iC4, cVar, hVar, arrayList4, matteType2, bVarY, zU);
    }
}
