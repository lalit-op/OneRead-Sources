package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.RichTextString;

/* JADX INFO: loaded from: classes.dex */
public class HSSFTextbox extends HSSFSimpleShape {
    public static final short HORIZONTAL_ALIGNMENT_CENTERED = 2;
    public static final short HORIZONTAL_ALIGNMENT_DISTRIBUTED = 7;
    public static final short HORIZONTAL_ALIGNMENT_JUSTIFIED = 4;
    public static final short HORIZONTAL_ALIGNMENT_LEFT = 1;
    public static final short HORIZONTAL_ALIGNMENT_RIGHT = 3;
    public static final short OBJECT_TYPE_TEXT = 6;
    public static final short VERTICAL_ALIGNMENT_BOTTOM = 3;
    public static final short VERTICAL_ALIGNMENT_CENTER = 2;
    public static final short VERTICAL_ALIGNMENT_DISTRIBUTED = 7;
    public static final short VERTICAL_ALIGNMENT_JUSTIFY = 4;
    public static final short VERTICAL_ALIGNMENT_TOP = 1;
    private int fontColor;
    private short halign;
    private boolean isWordArt;
    private boolean isWrapLine;
    private int marginBottom;
    private int marginLeft;
    private int marginRight;
    private int marginTop;
    HSSFRichTextString string;
    private short valign;

    public HSSFTextbox(EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape, HSSFAnchor hSSFAnchor) {
        super(escherContainerRecord, hSSFShape, hSSFAnchor);
        this.string = new HSSFRichTextString("");
        setShapeType(6);
        this.halign = (short) 1;
        this.valign = (short) 1;
        this.marginLeft = Math.round(c.D(escherContainerRecord));
        this.marginTop = Math.round(c.F(escherContainerRecord));
        this.marginRight = Math.round(c.E(escherContainerRecord));
        this.marginBottom = Math.round(c.C(escherContainerRecord));
        this.isWrapLine = c.K(escherContainerRecord);
    }

    public int getFontColor() {
        return this.fontColor;
    }

    public short getHorizontalAlignment() {
        return this.halign;
    }

    public int getMarginBottom() {
        return this.marginBottom;
    }

    public int getMarginLeft() {
        return this.marginLeft;
    }

    public int getMarginRight() {
        return this.marginRight;
    }

    public int getMarginTop() {
        return this.marginTop;
    }

    public HSSFRichTextString getString() {
        return this.string;
    }

    public short getVerticalAlignment() {
        return this.valign;
    }

    public boolean isTextboxWrapLine() {
        return this.isWrapLine;
    }

    public boolean isWordArt() {
        return this.isWordArt;
    }

    public void setFontColor(int i10) {
        this.fontColor = i10;
    }

    public void setHorizontalAlignment(short s10) {
        this.halign = s10;
    }

    public void setMarginBottom(int i10) {
        this.marginBottom = i10;
    }

    public void setMarginLeft(int i10) {
        this.marginLeft = i10;
    }

    public void setMarginRight(int i10) {
        this.marginRight = i10;
    }

    public void setMarginTop(int i10) {
        this.marginTop = i10;
    }

    public void setString(RichTextString richTextString) {
        HSSFRichTextString hSSFRichTextString = (HSSFRichTextString) richTextString;
        if (hSSFRichTextString.numFormattingRuns() == 0) {
            hSSFRichTextString.applyFont((short) 0);
        }
        this.string = hSSFRichTextString;
    }

    public void setVerticalAlignment(short s10) {
        this.valign = s10;
    }

    public void setWordArt(boolean z10) {
        this.isWordArt = z10;
    }
}
