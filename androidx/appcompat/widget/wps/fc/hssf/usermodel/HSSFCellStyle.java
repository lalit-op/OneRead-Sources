package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.record.ExtendedFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.FontRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.StyleRecord;
import androidx.appcompat.widget.wps.fc.hssf.util.HSSFColor;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IFont;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFCellStyle implements ICellStyle {
    private ExtendedFormatRecord _format;
    private short _index;
    private InternalWorkbook _workbook;

    public HSSFCellStyle(short s10, ExtendedFormatRecord extendedFormatRecord, InternalWorkbook internalWorkbook) {
        this._workbook = internalWorkbook;
        this._index = s10;
        this._format = extendedFormatRecord;
    }

    public HSSFCellStyle(short s10, ExtendedFormatRecord extendedFormatRecord, HSSFWorkbook hSSFWorkbook) {
        this(s10, extendedFormatRecord, hSSFWorkbook.getWorkbook());
    }

    private void checkDefaultBackgroundFills() {
        if (this._format.getFillForeground() == 64) {
            if (this._format.getFillBackground() != 65) {
                setFillBackgroundColor((short) 65);
            }
        } else {
            if (this._format.getFillBackground() != 65 || this._format.getFillForeground() == 64) {
                return;
            }
            setFillBackgroundColor((short) 64);
        }
    }

    public void cloneStyleFrom(HSSFCellStyle hSSFCellStyle) {
        this._format.cloneStyleFrom(hSSFCellStyle._format);
        InternalWorkbook internalWorkbook = this._workbook;
        if (internalWorkbook != hSSFCellStyle._workbook) {
            setDataFormat((short) internalWorkbook.createFormat(hSSFCellStyle.getDataFormatString()));
            FontRecord fontRecordCreateNewFont = this._workbook.createNewFont();
            fontRecordCreateNewFont.cloneStyleFrom(hSSFCellStyle._workbook.getFontRecordAt(hSSFCellStyle.getFontIndex()));
            setFont(new HSSFFont((short) this._workbook.getFontIndex(fontRecordCreateNewFont), fontRecordCreateNewFont));
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void cloneStyleFrom(ICellStyle iCellStyle) {
        if (!(iCellStyle instanceof HSSFCellStyle)) {
            throw new IllegalArgumentException("Can only clone from one HSSFCellStyle to another, not between HSSFCellStyle and XSSFCellStyle");
        }
        cloneStyleFrom((HSSFCellStyle) iCellStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof HSSFCellStyle)) {
            return false;
        }
        HSSFCellStyle hSSFCellStyle = (HSSFCellStyle) obj;
        ExtendedFormatRecord extendedFormatRecord = this._format;
        if (extendedFormatRecord == null) {
            if (hSSFCellStyle._format != null) {
                return false;
            }
        } else if (!extendedFormatRecord.equals(hSSFCellStyle._format)) {
            return false;
        }
        return this._index == hSSFCellStyle._index;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getAlignment() {
        return this._format.getAlignment();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getBorderBottom() {
        return this._format.getBorderBottom();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getBorderLeft() {
        return this._format.getBorderLeft();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getBorderRight() {
        return this._format.getBorderRight();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getBorderTop() {
        return this._format.getBorderTop();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getBottomBorderColor() {
        return this._format.getBottomBorderPaletteIdx();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getDataFormat() {
        return this._format.getFormatIndex();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public String getDataFormatString() {
        return getDataFormatString(this._workbook);
    }

    public String getDataFormatString(InternalWorkbook internalWorkbook) {
        return HSSFDataFormat.getFormatCode(internalWorkbook, this._format.getFormatIndex());
    }

    public String getDataFormatString(Workbook workbook) {
        return getDataFormat() == -1 ? "General" : new HSSFDataFormat(((HSSFWorkbook) workbook).getWorkbook()).getFormat(getDataFormat());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getFillBackgroundColor() {
        short fillBackground = this._format.getFillBackground();
        if (fillBackground == 65) {
            return (short) 64;
        }
        return fillBackground;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public HSSFColor getFillBackgroundColorColor() {
        return new HSSFPalette(this._workbook.getCustomPalette()).getColor(getFillBackgroundColor());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getFillForegroundColor() {
        return this._format.getFillForeground();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public HSSFColor getFillForegroundColorColor() {
        return new HSSFPalette(this._workbook.getCustomPalette()).getColor(getFillForegroundColor());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getFillPattern() {
        return this._format.getAdtlFillPattern();
    }

    public HSSFFont getFont(Workbook workbook) {
        return ((HSSFWorkbook) workbook).getFontAt(getFontIndex());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getFontIndex() {
        return this._format.getFontIndex();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public boolean getHidden() {
        return this._format.isHidden();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getIndention() {
        return this._format.getIndent();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getIndex() {
        return this._index;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getLeftBorderColor() {
        return this._format.getLeftBorderPaletteIdx();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public boolean getLocked() {
        return this._format.isLocked();
    }

    public HSSFCellStyle getParentStyle() {
        short parentIndex = this._format.getParentIndex();
        if (parentIndex == 0 || parentIndex == 4095) {
            return null;
        }
        return new HSSFCellStyle(parentIndex, this._workbook.getExFormatAt(parentIndex), this._workbook);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getRightBorderColor() {
        return this._format.getRightBorderPaletteIdx();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getRotation() {
        short rotation = this._format.getRotation();
        return (rotation != 255 && rotation > 90) ? (short) (90 - rotation) : rotation;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getTopBorderColor() {
        return this._format.getTopBorderPaletteIdx();
    }

    public String getUserStyleName() {
        StyleRecord styleRecord = this._workbook.getStyleRecord(this._index);
        if (styleRecord == null || styleRecord.isBuiltin()) {
            return null;
        }
        return styleRecord.getName();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public short getVerticalAlignment() {
        return this._format.getVerticalAlignment();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public boolean getWrapText() {
        return this._format.getWrapText();
    }

    public int hashCode() {
        ExtendedFormatRecord extendedFormatRecord = this._format;
        return (((extendedFormatRecord == null ? 0 : extendedFormatRecord.hashCode()) + 31) * 31) + this._index;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setAlignment(short s10) {
        this._format.setIndentNotParentAlignment(true);
        this._format.setAlignment(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setBorderBottom(short s10) {
        this._format.setIndentNotParentBorder(true);
        this._format.setBorderBottom(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setBorderLeft(short s10) {
        this._format.setIndentNotParentBorder(true);
        this._format.setBorderLeft(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setBorderRight(short s10) {
        this._format.setIndentNotParentBorder(true);
        this._format.setBorderRight(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setBorderTop(short s10) {
        this._format.setIndentNotParentBorder(true);
        this._format.setBorderTop(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setBottomBorderColor(short s10) {
        this._format.setBottomBorderPaletteIdx(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setDataFormat(short s10) {
        this._format.setFormatIndex(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setFillBackgroundColor(short s10) {
        this._format.setFillBackground(s10);
        checkDefaultBackgroundFills();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setFillForegroundColor(short s10) {
        this._format.setFillForeground(s10);
        checkDefaultBackgroundFills();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setFillPattern(short s10) {
        this._format.setAdtlFillPattern(s10);
    }

    public void setFont(HSSFFont hSSFFont) {
        this._format.setIndentNotParentFont(true);
        this._format.setFontIndex(hSSFFont.getIndex());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setFont(IFont iFont) {
        setFont((HSSFFont) iFont);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setHidden(boolean z10) {
        this._format.setIndentNotParentCellOptions(true);
        this._format.setHidden(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setIndention(short s10) {
        this._format.setIndent(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setLeftBorderColor(short s10) {
        this._format.setLeftBorderPaletteIdx(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setLocked(boolean z10) {
        this._format.setIndentNotParentCellOptions(true);
        this._format.setLocked(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setRightBorderColor(short s10) {
        this._format.setRightBorderPaletteIdx(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setRotation(short s10) {
        if (s10 != 255) {
            if (s10 < 0 && s10 >= -90) {
                s10 = (short) (90 - s10);
            } else if (s10 < -90 || s10 > 90) {
                throw new IllegalArgumentException("The rotation must be between -90 and 90 degrees, or 0xff");
            }
        }
        this._format.setRotation(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setTopBorderColor(short s10) {
        this._format.setTopBorderPaletteIdx(s10);
    }

    public void setUserStyleName(String str) {
        StyleRecord styleRecord = this._workbook.getStyleRecord(this._index);
        if (styleRecord == null) {
            styleRecord = this._workbook.createStyleRecord(this._index);
        }
        if (styleRecord.isBuiltin() && this._index <= 20) {
            throw new IllegalArgumentException("Unable to set user specified style names for built in styles!");
        }
        styleRecord.setName(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setVerticalAlignment(short s10) {
        this._format.setVerticalAlignment(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle
    public void setWrapText(boolean z10) {
        this._format.setIndentNotParentAlignment(true);
        this._format.setWrapText(z10);
    }

    public void verifyBelongsToWorkbook(HSSFWorkbook hSSFWorkbook) {
        if (hSSFWorkbook.getWorkbook() != this._workbook) {
            throw new IllegalArgumentException("This Style does not belong to the supplied Workbook. Are you trying to assign a style from one workbook to the cell of a differnt workbook?");
        }
    }
}
