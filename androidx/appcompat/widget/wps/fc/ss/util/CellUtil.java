package androidx.appcompat.widget.wps.fc.ss.util;

import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IFont;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IRow;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Sheet;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class CellUtil {
    public static final String ALIGNMENT = "alignment";
    public static final String BORDER_BOTTOM = "borderBottom";
    public static final String BORDER_LEFT = "borderLeft";
    public static final String BORDER_RIGHT = "borderRight";
    public static final String BORDER_TOP = "borderTop";
    public static final String BOTTOM_BORDER_COLOR = "bottomBorderColor";
    public static final String DATA_FORMAT = "dataFormat";
    public static final String FILL_BACKGROUND_COLOR = "fillBackgroundColor";
    public static final String FILL_FOREGROUND_COLOR = "fillForegroundColor";
    public static final String FILL_PATTERN = "fillPattern";
    public static final String FONT = "font";
    public static final String HIDDEN = "hidden";
    public static final String INDENTION = "indention";
    public static final String LEFT_BORDER_COLOR = "leftBorderColor";
    public static final String LOCKED = "locked";
    public static final String RIGHT_BORDER_COLOR = "rightBorderColor";
    public static final String ROTATION = "rotation";
    public static final String TOP_BORDER_COLOR = "topBorderColor";
    public static final String VERTICAL_ALIGNMENT = "verticalAlignment";
    public static final String WRAP_TEXT = "wrapText";
    private static UnicodeMapping[] unicodeMappings = {um("alpha", "α"), um("beta", "β"), um("gamma", "γ"), um("delta", "δ"), um("epsilon", "ε"), um("zeta", "ζ"), um("eta", "η"), um("theta", "θ"), um("iota", "ι"), um("kappa", "κ"), um("lambda", "λ"), um("mu", "μ"), um("nu", "ν"), um("xi", "ξ"), um("omicron", "ο")};

    public static final class UnicodeMapping {
        public final String entityName;
        public final String resolvedValue;

        public UnicodeMapping(String str, String str2) {
            this.entityName = a.i("&", str, ";");
            this.resolvedValue = str2;
        }
    }

    private CellUtil() {
    }

    public static ICell createCell(IRow iRow, int i10, String str) {
        return createCell(iRow, i10, str, null);
    }

    public static ICell createCell(IRow iRow, int i10, String str, ICellStyle iCellStyle) {
        return null;
    }

    private static boolean getBoolean(Map<String, Object> map, String str) {
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public static ICell getCell(IRow iRow, int i10) {
        ICell cell = iRow.getCell(i10);
        return cell == null ? iRow.createCell(i10) : cell;
    }

    private static Map<String, Object> getFormatProperties(ICellStyle iCellStyle) {
        HashMap map = new HashMap();
        putShort(map, ALIGNMENT, iCellStyle.getAlignment());
        putShort(map, BORDER_BOTTOM, iCellStyle.getBorderBottom());
        putShort(map, BORDER_LEFT, iCellStyle.getBorderLeft());
        putShort(map, BORDER_RIGHT, iCellStyle.getBorderRight());
        putShort(map, BORDER_TOP, iCellStyle.getBorderTop());
        putShort(map, BOTTOM_BORDER_COLOR, iCellStyle.getBottomBorderColor());
        putShort(map, DATA_FORMAT, iCellStyle.getDataFormat());
        putShort(map, FILL_BACKGROUND_COLOR, iCellStyle.getFillBackgroundColor());
        putShort(map, FILL_FOREGROUND_COLOR, iCellStyle.getFillForegroundColor());
        putShort(map, FILL_PATTERN, iCellStyle.getFillPattern());
        putShort(map, FONT, iCellStyle.getFontIndex());
        putBoolean(map, HIDDEN, iCellStyle.getHidden());
        putShort(map, INDENTION, iCellStyle.getIndention());
        putShort(map, LEFT_BORDER_COLOR, iCellStyle.getLeftBorderColor());
        putBoolean(map, LOCKED, iCellStyle.getLocked());
        putShort(map, RIGHT_BORDER_COLOR, iCellStyle.getRightBorderColor());
        putShort(map, ROTATION, iCellStyle.getRotation());
        putShort(map, TOP_BORDER_COLOR, iCellStyle.getTopBorderColor());
        putShort(map, VERTICAL_ALIGNMENT, iCellStyle.getVerticalAlignment());
        putBoolean(map, WRAP_TEXT, iCellStyle.getWrapText());
        return map;
    }

    public static IRow getRow(int i10, Sheet sheet) {
        return null;
    }

    private static short getShort(Map<String, Object> map, String str) {
        Object obj = map.get(str);
        if (obj instanceof Short) {
            return ((Short) obj).shortValue();
        }
        return (short) 0;
    }

    private static void putBoolean(Map<String, Object> map, String str, boolean z10) {
        map.put(str, Boolean.valueOf(z10));
    }

    private static void putShort(Map<String, Object> map, String str, short s10) {
        map.put(str, Short.valueOf(s10));
    }

    public static void setAlignment(ICell iCell, Workbook workbook, short s10) {
        setCellStyleProperty(iCell, workbook, ALIGNMENT, Short.valueOf(s10));
    }

    public static void setCellStyleProperty(ICell iCell, Workbook workbook, String str, Object obj) {
    }

    public static void setFont(ICell iCell, Workbook workbook, IFont iFont) {
        setCellStyleProperty(iCell, workbook, FONT, Short.valueOf(iFont.getIndex()));
    }

    private static void setFormatProperties(ICellStyle iCellStyle, Workbook workbook, Map<String, Object> map) {
    }

    public static ICell translateUnicodeValues(ICell iCell) {
        String string = iCell.getRichStringCellValue().getString();
        String lowerCase = string.toLowerCase();
        int i10 = 0;
        while (true) {
            UnicodeMapping[] unicodeMappingArr = unicodeMappings;
            if (i10 >= unicodeMappingArr.length) {
                return iCell;
            }
            UnicodeMapping unicodeMapping = unicodeMappingArr[i10];
            String str = unicodeMapping.entityName;
            if (lowerCase.indexOf(str) != -1) {
                string = string.replaceAll(str, unicodeMapping.resolvedValue);
            }
            i10++;
        }
    }

    private static UnicodeMapping um(String str, String str2) {
        return new UnicodeMapping(str, str2);
    }
}
