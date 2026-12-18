package lib.zj.pdfeditor;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public class Annotation extends RectF {
    public final Type type;

    public enum Type {
        TEXT,
        LINK,
        FREETEXT,
        LINE,
        SQUARE,
        CIRCLE,
        POLYGON,
        POLYLINE,
        HIGHLIGHT,
        UNDERLINE,
        SQUIGGLY,
        STRIKEOUT,
        STAMP,
        CARET,
        INK,
        POPUP,
        FILEATTACHMENT,
        SOUND,
        MOVIE,
        WIDGET,
        SCREEN,
        PRINTERMARK,
        TRAPNET,
        WATERMARK,
        A3D,
        UNKNOWN
    }

    public Annotation(float f10, float f11, float f12, float f13, int i10) {
        super(f10, f11, f12, f13);
        this.type = i10 == -1 ? Type.UNKNOWN : Type.values()[i10];
    }
}
