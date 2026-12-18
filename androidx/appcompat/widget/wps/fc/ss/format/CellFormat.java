package androidx.appcompat.widget.wps.fc.ss.format;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class CellFormat {
    private final String format;
    private final CellFormatPart negNumFmt;
    private final CellFormatPart posNumFmt;
    private final CellFormatPart textFmt;
    private final CellFormatPart zeroNumFmt;
    private static final Pattern ONE_PART = Pattern.compile(CellFormatPart.FORMAT_PAT.pattern() + "(;|$)", 6);
    private static final CellFormatPart DEFAULT_TEXT_FORMAT = new CellFormatPart("@");
    public static final CellFormat GENERAL_FORMAT = new CellFormat("General") { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellFormat.1
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormat
        public CellFormatResult apply(Object obj) {
            String string;
            if (obj == null) {
                string = "";
            } else {
                string = obj instanceof Number ? CellNumberFormatter.SIMPLE_NUMBER.format(obj) : obj.toString();
            }
            return new CellFormatResult(true, string, -1);
        }
    };
    private static final Map<String, CellFormat> formatCache = new WeakHashMap();

    private CellFormat(String str) {
        CellFormatPart cellFormatPart;
        Object obj;
        this.format = str;
        Matcher matcher = ONE_PART.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            try {
                String strGroup = matcher.group();
                arrayList.add(new CellFormatPart(strGroup.endsWith(";") ? strGroup.substring(0, strGroup.length() - 1) : strGroup));
            } catch (RuntimeException e4) {
                CellFormatter.logger.log(Level.WARNING, "Invalid format: " + CellFormatter.quote(matcher.group()), (Throwable) e4);
                arrayList.add(null);
            }
        }
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    this.posNumFmt = (CellFormatPart) arrayList.get(0);
                    this.zeroNumFmt = (CellFormatPart) arrayList.get(1);
                    this.negNumFmt = (CellFormatPart) arrayList.get(2);
                    cellFormatPart = (CellFormatPart) arrayList.get(3);
                } else {
                    this.posNumFmt = (CellFormatPart) arrayList.get(0);
                    this.zeroNumFmt = (CellFormatPart) arrayList.get(1);
                    obj = arrayList.get(2);
                }
                this.textFmt = cellFormatPart;
            }
            CellFormatPart cellFormatPart2 = (CellFormatPart) arrayList.get(0);
            this.zeroNumFmt = cellFormatPart2;
            this.posNumFmt = cellFormatPart2;
            obj = arrayList.get(1);
            this.negNumFmt = (CellFormatPart) obj;
        } else {
            CellFormatPart cellFormatPart3 = (CellFormatPart) arrayList.get(0);
            this.negNumFmt = cellFormatPart3;
            this.zeroNumFmt = cellFormatPart3;
            this.posNumFmt = cellFormatPart3;
        }
        cellFormatPart = DEFAULT_TEXT_FORMAT;
        this.textFmt = cellFormatPart;
    }

    public static CellFormat getInstance(String str) {
        Map<String, CellFormat> map = formatCache;
        CellFormat cellFormat = map.get(str);
        if (cellFormat == null) {
            cellFormat = str.equals("General") ? GENERAL_FORMAT : new CellFormat(str);
            map.put(str, cellFormat);
        }
        return cellFormat;
    }

    public static int ultimateType(ICell iCell) {
        int cellType = iCell.getCellType();
        return cellType == 2 ? iCell.getCachedFormulaResultType() : cellType;
    }

    public CellFormatResult apply(ICell iCell) {
        Object objValueOf;
        int iUltimateType = ultimateType(iCell);
        if (iUltimateType == 0) {
            objValueOf = Double.valueOf(iCell.getNumericCellValue());
        } else if (iUltimateType == 1) {
            objValueOf = iCell.getStringCellValue();
        } else if (iUltimateType != 3) {
            objValueOf = iUltimateType != 4 ? "?" : Boolean.toString(iCell.getBooleanCellValue());
        } else {
            objValueOf = "";
        }
        return apply(objValueOf);
    }

    public CellFormatResult apply(Object obj) {
        if (!(obj instanceof Number)) {
            return this.textFmt.apply(obj);
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue > 0.0d) {
            return this.posNumFmt.apply(obj);
        }
        return dDoubleValue < 0.0d ? this.negNumFmt.apply(Double.valueOf(-dDoubleValue)) : this.zeroNumFmt.apply(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CellFormat) {
            return this.format.equals(((CellFormat) obj).format);
        }
        return false;
    }

    public int hashCode() {
        return this.format.hashCode();
    }
}
