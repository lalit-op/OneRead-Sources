package f3;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f10861a = Logger.getLogger("org.freehep.graphicsio.emf");

    public class a implements androidx.appcompat.widget.wps.java.awt.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f10862a;

        public a(float f10, int i10, int i11, float f11, float[] fArr) {
            this.f10862a = new m(f10, f11, i10, i11, fArr);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.c
        public final void a(GeneralPath generalPath) {
            Rectangle2D bounds2D = generalPath.getBounds2D();
            float f10 = this.f10862a.f10901a;
            AffineTransform affineTransform = new AffineTransform();
            if (bounds2D.getWidth() > 0.0d) {
                affineTransform.scale((bounds2D.getWidth() - ((double) f10)) / bounds2D.getWidth(), 1.0d);
            }
            if (bounds2D.getHeight() > 0.0d) {
                affineTransform.scale(1.0d, (bounds2D.getHeight() - ((double) f10)) / bounds2D.getHeight());
            }
            androidx.appcompat.widget.wps.java.awt.b bVarCreateTransformedShape = affineTransform.createTransformedShape(generalPath);
            Rectangle2D bounds2D2 = bVarCreateTransformedShape.getBounds2D();
            double d = f10 / 2.0f;
            AffineTransform.getTranslateInstance((bounds2D.getX() - bounds2D2.getX()) + d, (bounds2D.getY() - bounds2D2.getY()) + d).createTransformedShape(bVarCreateTransformedShape);
        }
    }

    public static androidx.appcompat.widget.wps.java.awt.c b(e3.d dVar, int i10, int[] iArr, float f10) {
        if ((i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) == 6) {
            return new a(f10, c(i10), e(i10), dVar.f10551q, d(iArr, i10));
        }
        return new m(f10, dVar.f10551q, c(i10), e(i10), d(iArr, i10));
    }

    public static int c(int i10) {
        int i11 = i10 & 3840;
        if (i11 == 0) {
            return 1;
        }
        if (i11 == 256) {
            return 2;
        }
        if (i11 == 512) {
            return 0;
        }
        f10861a.warning(alldocumentreader.office.viewer.filereader.utils.d.b("got unsupported pen style ", i10));
        return 1;
    }

    public static float[] d(int[] iArr, int i10) {
        switch (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) {
            case 0:
                return null;
            case 1:
                return new float[]{5.0f, 5.0f};
            case 2:
                return new float[]{1.0f, 2.0f};
            case 3:
                return new float[]{5.0f, 2.0f, 1.0f, 2.0f};
            case 4:
                return new float[]{5.0f, 2.0f, 1.0f, 2.0f, 1.0f, 2.0f};
            case 7:
                if (iArr != null && iArr.length > 0) {
                    float[] fArr = new float[iArr.length];
                    for (int i11 = 0; i11 < iArr.length; i11++) {
                        fArr[i11] = iArr[i11];
                    }
                    return fArr;
                }
            case 5:
            case 6:
                return null;
            default:
                f10861a.warning(alldocumentreader.office.viewer.filereader.utils.d.b("got unsupported pen style ", i10));
                return null;
        }
    }

    public static int e(int i10) {
        int i11 = 61440 & i10;
        if (i11 == 0) {
            return 1;
        }
        if (i11 == 4096) {
            return 2;
        }
        if (i11 == 8192) {
            return 0;
        }
        f10861a.warning(alldocumentreader.office.viewer.filereader.utils.d.b("got unsupported pen style ", i10));
        return 1;
    }
}
