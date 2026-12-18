package l6;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.google.ads.ADRequestList;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d0<DocumentData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f13758a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f13759b = JsonReader.a.a("t", "f", ADRequestList.SELF, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // l6.d0
    public final DocumentData j(JsonReader jsonReader, float f10) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.b();
        DocumentData.Justification justification2 = justification;
        String strI = null;
        String strI2 = null;
        float fD = 0.0f;
        int iG = 0;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        int iA = 0;
        int iA2 = 0;
        float fD4 = 0.0f;
        boolean zU = true;
        while (jsonReader.r()) {
            switch (jsonReader.N(f13759b)) {
                case 0:
                    strI = jsonReader.I();
                    break;
                case 1:
                    strI2 = jsonReader.I();
                    break;
                case 2:
                    fD = (float) jsonReader.D();
                    break;
                case 3:
                    int iG2 = jsonReader.G();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iG2 <= justification2.ordinal() && iG2 >= 0) {
                        justification2 = DocumentData.Justification.values()[iG2];
                    }
                    break;
                case 4:
                    iG = jsonReader.G();
                    break;
                case 5:
                    fD2 = (float) jsonReader.D();
                    break;
                case 6:
                    fD3 = (float) jsonReader.D();
                    break;
                case 7:
                    iA = m.a(jsonReader);
                    break;
                case 8:
                    iA2 = m.a(jsonReader);
                    break;
                case 9:
                    fD4 = (float) jsonReader.D();
                    break;
                case 10:
                    zU = jsonReader.u();
                    break;
                default:
                    jsonReader.P();
                    jsonReader.R();
                    break;
            }
        }
        jsonReader.m();
        return new DocumentData(strI, strI2, fD, justification2, iG, fD2, fD3, iA, iA2, fD4, zU);
    }
}
