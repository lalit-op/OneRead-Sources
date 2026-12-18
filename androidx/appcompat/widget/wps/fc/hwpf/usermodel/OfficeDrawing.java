package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.system.g;
import v1.b;

/* JADX INFO: loaded from: classes.dex */
public interface OfficeDrawing {

    public enum HorizontalPositioning {
        ABSOLUTE,
        CENTER,
        INSIDE,
        LEFT,
        OUTSIDE,
        RIGHT
    }

    public enum HorizontalRelativeElement {
        CHAR,
        MARGIN,
        PAGE,
        TEXT
    }

    public enum VerticalPositioning {
        ABSOLUTE,
        BOTTOM,
        CENTER,
        INSIDE,
        OUTSIDE,
        TOP
    }

    public enum VerticalRelativeElement {
        LINE,
        MARGIN,
        PAGE,
        TEXT
    }

    HWPFShape getAutoShape();

    byte getHorizontalPositioning();

    byte getHorizontalRelative();

    byte[] getPictureData(g gVar);

    byte[] getPictureData(g gVar, int i10);

    b getPictureEffectInfor();

    int getRectangleBottom();

    int getRectangleLeft();

    int getRectangleRight();

    int getRectangleTop();

    int getShapeId();

    String getTempFilePath(g gVar);

    byte getVerticalPositioning();

    byte getVerticalRelativeElement();

    int getWrap();

    boolean isAnchorLock();

    boolean isBelowText();
}
