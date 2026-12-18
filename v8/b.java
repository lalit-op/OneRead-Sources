package v8;

import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f17018a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f17019b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f17020c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f17021e = {32, 40, 48, 56, 64, 80, 96, ShapeTypes.BORDER_CALLOUT_2, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f17022f = {69, 87, 104, ShapeTypes.CLOUD, ShapeTypes.FLOW_CHART_TERMINATOR, ShapeTypes.GEAR_9, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, Constants.CP_WINDOWS_1253, 1393};

    public static int a(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0 || i10 >= 3 || i11 < 0 || i12 >= 19) {
            return -1;
        }
        int i13 = f17019b[i10];
        if (i13 == 44100) {
            return ((i11 % 2) + f17022f[i12]) * 2;
        }
        int i14 = f17021e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }
}
