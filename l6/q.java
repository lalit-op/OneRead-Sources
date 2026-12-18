package l6;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.google.ads.ADRequestList;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f13779a = JsonReader.a.a("w", ADRequestList.ORDER_H, "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f13780b = JsonReader.a.a(FacebookMediationAdapter.KEY_ID, "layers", "w", ADRequestList.ORDER_H, "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f13781c = JsonReader.a.a("list");
    public static final JsonReader.a d = JsonReader.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0046. Please report as an issue. */
    public static c6.e a(com.airbnb.lottie.parser.moshi.a aVar) throws JsonEncodingException, EOFException {
        float f10;
        float f11;
        int i10;
        float f12;
        t3.e<Layer> eVar;
        float fC = m6.g.c();
        t3.e<Layer> eVar2 = new t3.e<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        t3.i<h6.c> iVar = new t3.i<>();
        c6.e eVar3 = new c6.e();
        aVar.b();
        int iG = 0;
        float fD = 0.0f;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        int iG2 = 0;
        while (aVar.r()) {
            float f13 = fD;
            switch (aVar.N(f13779a)) {
                case 0:
                    iG2 = aVar.G();
                    eVar2 = eVar2;
                    fD = f13;
                    fC = fC;
                    fD2 = fD2;
                    arrayList2 = arrayList2;
                    fD3 = fD3;
                    map3 = map3;
                    iVar = iVar;
                    break;
                case 1:
                    iG = aVar.G();
                    eVar2 = eVar2;
                    fD = f13;
                    fC = fC;
                    fD2 = fD2;
                    arrayList2 = arrayList2;
                    fD3 = fD3;
                    map3 = map3;
                    iVar = iVar;
                    break;
                case 2:
                    fD2 = (float) aVar.D();
                    fD = f13;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 3:
                    fD3 = ((float) aVar.D()) - 0.01f;
                    fD = f13;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 4:
                    fC = fC;
                    map3 = map3;
                    arrayList2 = arrayList2;
                    iVar = iVar;
                    iG = iG;
                    eVar2 = eVar2;
                    fD = (float) aVar.D();
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 5:
                    fC = fC;
                    map3 = map3;
                    arrayList2 = arrayList2;
                    iVar = iVar;
                    iG = iG;
                    f10 = fD2;
                    f11 = fD3;
                    eVar2 = eVar2;
                    String[] strArrSplit = aVar.I().split("\\.");
                    int i11 = Integer.parseInt(strArrSplit[0]);
                    int i12 = Integer.parseInt(strArrSplit[1]);
                    if (!(i11 >= 4 && (i11 > 4 || (i12 >= 4 && (i12 > 4 || Integer.parseInt(strArrSplit[2]) >= 0))))) {
                        eVar3.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fD = f13;
                    fD2 = f10;
                    fD3 = f11;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 6:
                    fC = fC;
                    t3.e<Layer> eVar4 = eVar2;
                    map3 = map3;
                    arrayList2 = arrayList2;
                    iVar = iVar;
                    iG = iG;
                    f10 = fD2;
                    f11 = fD3;
                    aVar.a();
                    int i13 = 0;
                    while (aVar.r()) {
                        Layer layerA = p.a(aVar, eVar3);
                        if (layerA.f5268e == Layer.LayerType.IMAGE) {
                            i13++;
                        }
                        arrayList.add(layerA);
                        t3.e<Layer> eVar5 = eVar4;
                        eVar5.f(layerA.d, layerA);
                        if (i13 > 4) {
                            m6.c.b("You have " + i13 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        eVar4 = eVar5;
                    }
                    eVar2 = eVar4;
                    aVar.h();
                    fD = f13;
                    fD2 = f10;
                    fD3 = f11;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 7:
                    arrayList2 = arrayList2;
                    f10 = fD2;
                    f11 = fD3;
                    aVar.a();
                    while (aVar.r()) {
                        ArrayList arrayList3 = new ArrayList();
                        t3.e eVar6 = new t3.e();
                        aVar.b();
                        HashMap map4 = map3;
                        String strI = null;
                        String strI2 = null;
                        int iG3 = 0;
                        int iG4 = 0;
                        while (aVar.r()) {
                            iVar = iVar;
                            int iN = aVar.N(f13780b);
                            if (iN != 0) {
                                i10 = iG;
                                if (iN == 1) {
                                    aVar.a();
                                    while (aVar.r()) {
                                        Layer layerA2 = p.a(aVar, eVar3);
                                        eVar6.f(layerA2.d, layerA2);
                                        arrayList3.add(layerA2);
                                        fC = fC;
                                        eVar2 = eVar2;
                                    }
                                    f12 = fC;
                                    eVar = eVar2;
                                    aVar.h();
                                } else if (iN == 2) {
                                    iG3 = aVar.G();
                                } else if (iN == 3) {
                                    iG4 = aVar.G();
                                } else if (iN == 4) {
                                    strI2 = aVar.I();
                                } else if (iN != 5) {
                                    aVar.P();
                                    aVar.R();
                                    f12 = fC;
                                    eVar = eVar2;
                                } else {
                                    aVar.I();
                                }
                                fC = f12;
                                iG = i10;
                                eVar2 = eVar;
                            } else {
                                i10 = iG;
                                strI = aVar.I();
                            }
                            iG = i10;
                        }
                        float f14 = fC;
                        t3.e<Layer> eVar7 = eVar2;
                        t3.i<h6.c> iVar2 = iVar;
                        int i14 = iG;
                        aVar.m();
                        if (strI2 != null) {
                            map2.put(strI, new c6.m(iG3, iG4, strI, strI2));
                        } else {
                            map.put(strI, arrayList3);
                        }
                        fC = f14;
                        map3 = map4;
                        iVar = iVar2;
                        iG = i14;
                        eVar2 = eVar7;
                    }
                    fC = fC;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    aVar.h();
                    eVar2 = eVar2;
                    fD = f13;
                    fD2 = f10;
                    fD3 = f11;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 8:
                    f10 = fD2;
                    f11 = fD3;
                    aVar.b();
                    while (aVar.r()) {
                        if (aVar.N(f13781c) != 0) {
                            aVar.P();
                            aVar.R();
                        } else {
                            aVar.a();
                            while (aVar.r()) {
                                JsonReader.a aVar2 = i.f13762a;
                                aVar.b();
                                String strI3 = null;
                                String strI4 = null;
                                String strI5 = null;
                                while (aVar.r()) {
                                    int iN2 = aVar.N(i.f13762a);
                                    ArrayList arrayList4 = arrayList2;
                                    if (iN2 != 0) {
                                        if (iN2 == 1) {
                                            strI4 = aVar.I();
                                        } else if (iN2 == 2) {
                                            strI5 = aVar.I();
                                        } else if (iN2 != 3) {
                                            aVar.P();
                                            aVar.R();
                                        } else {
                                            aVar.D();
                                        }
                                        arrayList2 = arrayList4;
                                    } else {
                                        strI3 = aVar.I();
                                    }
                                }
                                aVar.m();
                                map3.put(strI4, new h6.b(strI3, strI4, strI5));
                                arrayList2 = arrayList2;
                            }
                            aVar.h();
                        }
                    }
                    arrayList2 = arrayList2;
                    aVar.m();
                    iVar = iVar;
                    iG = iG;
                    eVar2 = eVar2;
                    fD = f13;
                    fD2 = f10;
                    fD3 = f11;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 9:
                    f10 = fD2;
                    f11 = fD3;
                    aVar.a();
                    while (aVar.r()) {
                        JsonReader.a aVar3 = h.f13760a;
                        ArrayList arrayList5 = new ArrayList();
                        aVar.b();
                        double D = 0.0d;
                        String strI6 = null;
                        String strI7 = null;
                        char cCharAt = 0;
                        while (aVar.r()) {
                            int iN3 = aVar.N(h.f13760a);
                            if (iN3 == 0) {
                                cCharAt = aVar.I().charAt(0);
                            } else if (iN3 == 1) {
                                aVar.D();
                            } else if (iN3 == 2) {
                                D = aVar.D();
                            } else if (iN3 == 3) {
                                strI6 = aVar.I();
                            } else if (iN3 == 4) {
                                strI7 = aVar.I();
                            } else if (iN3 != 5) {
                                aVar.P();
                                aVar.R();
                            } else {
                                aVar.b();
                                while (aVar.r()) {
                                    if (aVar.N(h.f13761b) != 0) {
                                        aVar.P();
                                        aVar.R();
                                    } else {
                                        aVar.a();
                                        while (aVar.r()) {
                                            arrayList5.add((j6.i) f.a(aVar, eVar3));
                                        }
                                        aVar.h();
                                    }
                                }
                                aVar.m();
                            }
                        }
                        aVar.m();
                        h6.c cVar = new h6.c(arrayList5, cCharAt, D, strI6, strI7);
                        iVar.e(cVar.hashCode(), cVar);
                    }
                    aVar.h();
                    arrayList2 = arrayList2;
                    iVar = iVar;
                    iG = iG;
                    eVar2 = eVar2;
                    fD = f13;
                    fD2 = f10;
                    fD3 = f11;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                case 10:
                    aVar.a();
                    while (aVar.r()) {
                        aVar.b();
                        String strI8 = null;
                        float fD4 = 0.0f;
                        float fD5 = 0.0f;
                        while (aVar.r()) {
                            int iN4 = aVar.N(d);
                            float f15 = fD3;
                            if (iN4 != 0) {
                                if (iN4 == 1) {
                                    fD4 = (float) aVar.D();
                                } else if (iN4 != 2) {
                                    aVar.P();
                                    aVar.R();
                                } else {
                                    fD5 = (float) aVar.D();
                                }
                                fD2 = fD2;
                            } else {
                                strI8 = aVar.I();
                            }
                            fD3 = f15;
                        }
                        aVar.m();
                        arrayList2.add(new h6.g(strI8, fD4, fD5));
                        fD2 = fD2;
                        fD3 = fD3;
                    }
                    f10 = fD2;
                    f11 = fD3;
                    aVar.h();
                    arrayList2 = arrayList2;
                    iVar = iVar;
                    iG = iG;
                    eVar2 = eVar2;
                    fD = f13;
                    fD2 = f10;
                    fD3 = f11;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
                default:
                    fC = fC;
                    map3 = map3;
                    arrayList2 = arrayList2;
                    iVar = iVar;
                    iG = iG;
                    f10 = fD2;
                    f11 = fD3;
                    eVar2 = eVar2;
                    aVar.P();
                    aVar.R();
                    fD = f13;
                    fD2 = f10;
                    fD3 = f11;
                    eVar2 = eVar2;
                    fC = fC;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    iVar = iVar;
                    iG = iG;
                    break;
            }
        }
        float f16 = fC;
        eVar3.f4910j = new Rect(0, 0, (int) (iG2 * f16), (int) (iG * f16));
        eVar3.f4911k = fD2;
        eVar3.f4912l = fD3;
        eVar3.f4913m = fD;
        eVar3.f4909i = arrayList;
        eVar3.f4908h = eVar2;
        eVar3.f4904c = map;
        eVar3.d = map2;
        eVar3.f4907g = iVar;
        eVar3.f4905e = map3;
        eVar3.f4906f = arrayList2;
        return eVar3;
    }
}
