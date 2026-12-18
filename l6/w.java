package l6;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes.dex */
public final class w implements d0<n6.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f13787a = new w();

    @Override // l6.d0
    public final n6.d j(JsonReader jsonReader, float f10) {
        boolean z10 = jsonReader.J() == JsonReader.Token.BEGIN_ARRAY;
        if (z10) {
            jsonReader.a();
        }
        float fD = (float) jsonReader.D();
        float fD2 = (float) jsonReader.D();
        while (jsonReader.r()) {
            jsonReader.R();
        }
        if (z10) {
            jsonReader.h();
        }
        return new n6.d((fD / 100.0f) * f10, (fD2 / 100.0f) * f10);
    }
}
