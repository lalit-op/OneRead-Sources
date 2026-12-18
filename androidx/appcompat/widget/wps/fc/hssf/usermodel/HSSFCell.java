package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import a.a;
import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ExpPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalSheet;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.record.BlankRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.BoolErrRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.CommonObjectDataSubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.DrawingRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ExtendedFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.FormulaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.HyperlinkRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.LabelSSTRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NoteRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NumberRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ObjRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordBase;
import androidx.appcompat.widget.wps.fc.hssf.record.SubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.TextObjectRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.FormulaRecordAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString;
import androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Comment;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ErrorConstants;
import androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaError;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink;
import androidx.appcompat.widget.wps.fc.ss.usermodel.RichTextString;
import androidx.appcompat.widget.wps.fc.ss.util.CellReference;
import androidx.appcompat.widget.wps.fc.ss.util.HSSFCellRangeAddress;
import androidx.appcompat.widget.wps.fc.ss.util.NumberToTextConverter;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;
import androidx.appcompat.widget.wps.ss.util.DateUtil;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HSSFCell implements ICell {
    public static final short ENCODING_COMPRESSED_UNICODE = 0;
    public static final short ENCODING_UNCHANGED = -1;
    public static final short ENCODING_UTF_16 = 1;
    private static final String FILE_FORMAT_NAME = "BIFF8";
    private static final String LAST_COLUMN_NAME;
    public static final int LAST_COLUMN_NUMBER;
    private static POILogger log = POILogFactory.getLogger(HSSFCell.class);
    private final HSSFWorkbook _book;
    private int _cellType;
    private HSSFComment _comment;
    private CellValueRecordInterface _record;
    private final HSSFSheet _sheet;
    private HSSFRichTextString _stringValue;
    private int rangeAddressIndex = -1;

    static {
        SpreadsheetVersion spreadsheetVersion = SpreadsheetVersion.EXCEL97;
        LAST_COLUMN_NUMBER = spreadsheetVersion.getLastColumnIndex();
        LAST_COLUMN_NAME = spreadsheetVersion.getLastColumnName();
    }

    public HSSFCell(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, int i10, short s10) {
        checkBounds(s10);
        this._stringValue = null;
        this._book = hSSFWorkbook;
        this._sheet = hSSFSheet;
        setCellType(3, false, i10, s10, hSSFSheet.getSheet().getXFIndexForColAt(s10));
    }

    public HSSFCell(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, int i10, short s10, int i11) {
        checkBounds(s10);
        this._cellType = -1;
        this._stringValue = null;
        this._book = hSSFWorkbook;
        this._sheet = hSSFSheet;
        setCellType(i11, false, i10, s10, hSSFSheet.getSheet().getXFIndexForColAt(s10));
    }

    public HSSFCell(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, CellValueRecordInterface cellValueRecordInterface) {
        this._record = cellValueRecordInterface;
        int iDetermineType = determineType(cellValueRecordInterface);
        this._cellType = iDetermineType;
        this._stringValue = null;
        this._book = hSSFWorkbook;
        this._sheet = hSSFSheet;
        if (iDetermineType == 1) {
            this._stringValue = new HSSFRichTextString(hSSFWorkbook.getWorkbook(), (LabelSSTRecord) cellValueRecordInterface);
        } else {
            if (iDetermineType != 2) {
                return;
            }
            this._stringValue = new HSSFRichTextString(((FormulaRecordAggregate) cellValueRecordInterface).getStringValue());
        }
    }

    private short applyUserCellStyle(HSSFCellStyle hSSFCellStyle) {
        if (hSSFCellStyle.getUserStyleName() == null) {
            throw new IllegalArgumentException("Expected user-defined style");
        }
        InternalWorkbook workbook = this._book.getWorkbook();
        int numExFormats = workbook.getNumExFormats();
        short s10 = 0;
        while (true) {
            if (s10 >= numExFormats) {
                s10 = -1;
                break;
            }
            ExtendedFormatRecord exFormatAt = workbook.getExFormatAt(s10);
            if (exFormatAt.getXFType() == 0 && exFormatAt.getParentIndex() == hSSFCellStyle.getIndex()) {
                break;
            }
            s10 = (short) (s10 + 1);
        }
        if (s10 != -1) {
            return s10;
        }
        ExtendedFormatRecord extendedFormatRecordCreateCellXF = workbook.createCellXF();
        extendedFormatRecordCreateCellXF.cloneStyleFrom(workbook.getExFormatAt(hSSFCellStyle.getIndex()));
        extendedFormatRecordCreateCellXF.setIndentionOptions((short) 0);
        extendedFormatRecordCreateCellXF.setXFType((short) 0);
        extendedFormatRecordCreateCellXF.setParentIndex(hSSFCellStyle.getIndex());
        return (short) numExFormats;
    }

    private static void checkBounds(int i10) {
        if (i10 < 0 || i10 > LAST_COLUMN_NUMBER) {
            StringBuilder sbI = a.i("Invalid column index (", i10, ").  Allowable column range for BIFF8 is (0..");
            sbI.append(LAST_COLUMN_NUMBER);
            sbI.append(") or ('A'..'");
            throw new IllegalArgumentException(d.e(sbI, LAST_COLUMN_NAME, "')"));
        }
    }

    private static void checkFormulaCachedValueType(int i10, FormulaRecord formulaRecord) {
        int cachedResultType = formulaRecord.getCachedResultType();
        if (cachedResultType != i10) {
            throw typeMismatch(i10, cachedResultType, true);
        }
    }

    private boolean convertCellValueToBoolean() {
        int i10 = this._cellType;
        if (i10 == 0) {
            return ((NumberRecord) this._record).getValue() != 0.0d;
        }
        if (i10 == 1) {
            return Boolean.valueOf(this._book.getWorkbook().getSSTString(((LabelSSTRecord) this._record).getSSTIndex()).getString()).booleanValue();
        }
        if (i10 == 2) {
            FormulaRecord formulaRecord = ((FormulaRecordAggregate) this._record).getFormulaRecord();
            checkFormulaCachedValueType(4, formulaRecord);
            return formulaRecord.getCachedBooleanValue();
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return ((BoolErrRecord) this._record).getBooleanValue();
            }
            if (i10 != 5) {
                throw new RuntimeException(j.j(new StringBuilder("Unexpected cell type ("), this._cellType, ")"));
            }
        }
        return false;
    }

    private String convertCellValueToString() {
        int i10 = this._cellType;
        if (i10 == 0) {
            return NumberToTextConverter.toText(((NumberRecord) this._record).getValue());
        }
        if (i10 == 1) {
            return this._book.getWorkbook().getSSTString(((LabelSSTRecord) this._record).getSSTIndex()).getString();
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return "";
            }
            if (i10 == 4) {
                return ((BoolErrRecord) this._record).getBooleanValue() ? "TRUE" : "FALSE";
            }
            if (i10 == 5) {
                return ErrorConstants.getText(((BoolErrRecord) this._record).getErrorValue());
            }
            throw new IllegalStateException(j.j(new StringBuilder("Unexpected cell type ("), this._cellType, ")"));
        }
        FormulaRecordAggregate formulaRecordAggregate = (FormulaRecordAggregate) this._record;
        FormulaRecord formulaRecord = formulaRecordAggregate.getFormulaRecord();
        int cachedResultType = formulaRecord.getCachedResultType();
        if (cachedResultType == 0) {
            return NumberToTextConverter.toText(formulaRecord.getValue());
        }
        if (cachedResultType == 1) {
            return formulaRecordAggregate.getStringValue();
        }
        if (cachedResultType == 4) {
            return formulaRecord.getCachedBooleanValue() ? "TRUE" : "FALSE";
        }
        if (cachedResultType == 5) {
            return ErrorConstants.getText(formulaRecord.getCachedErrorValue());
        }
        throw new IllegalStateException(j.j(new StringBuilder("Unexpected formula result type ("), this._cellType, ")"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int determineType(CellValueRecordInterface cellValueRecordInterface) {
        if (cellValueRecordInterface instanceof FormulaRecordAggregate) {
            return 2;
        }
        Record record = (Record) cellValueRecordInterface;
        short sid = record.getSid();
        if (sid == 253) {
            return 1;
        }
        if (sid == 513) {
            return 3;
        }
        if (sid == 515) {
            return 0;
        }
        if (sid == 517) {
            return ((BoolErrRecord) record).isBoolean() ? 4 : 5;
        }
        throw new RuntimeException("Bad cell value rec (" + cellValueRecordInterface.getClass().getName() + ")");
    }

    public static HSSFComment findCellComment(InternalSheet internalSheet, int i10, int i11) {
        HSSFComment hSSFComment;
        TextObjectRecord textObjectRecord;
        HashMap map = new HashMap();
        Iterator<RecordBase> it = internalSheet.getRecords().iterator();
        int i12 = 0;
        while (true) {
            hSSFComment = null;
            if (!it.hasNext()) {
                break;
            }
            RecordBase next = it.next();
            if (next instanceof NoteRecord) {
                NoteRecord noteRecord = (NoteRecord) next;
                if (noteRecord.getRow() == i10 && noteRecord.getColumn() == i11) {
                    if (i12 < map.size() && (textObjectRecord = (TextObjectRecord) map.get(Integer.valueOf(noteRecord.getShapeId()))) != null) {
                        hSSFComment = new HSSFComment(noteRecord, textObjectRecord);
                        hSSFComment.setRow(noteRecord.getRow());
                        hSSFComment.setColumn(noteRecord.getColumn());
                        hSSFComment.setAuthor(noteRecord.getAuthor());
                        hSSFComment.setVisible(noteRecord.getFlags() == 2);
                        hSSFComment.setString(textObjectRecord.getStr());
                        break;
                    }
                    POILogger pOILogger = log;
                    int i13 = POILogger.WARN;
                    StringBuilder sb2 = new StringBuilder("Failed to match NoteRecord and TextObjectRecord, row: ");
                    sb2.append(i10);
                    sb2.append(", column: ");
                    sb2.append(i11);
                    pOILogger.log(i13, sb2.toString());
                    break;
                }
                i12++;
            } else if (next instanceof ObjRecord) {
                SubRecord subRecord = ((ObjRecord) next).getSubRecords().get(0);
                if (subRecord instanceof CommonObjectDataSubRecord) {
                    CommonObjectDataSubRecord commonObjectDataSubRecord = (CommonObjectDataSubRecord) subRecord;
                    if (commonObjectDataSubRecord.getObjectType() == 25) {
                        while (it.hasNext()) {
                            RecordBase next2 = it.next();
                            if (next2 instanceof TextObjectRecord) {
                                map.put(Integer.valueOf(commonObjectDataSubRecord.getObjectId()), (TextObjectRecord) next2);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return hSSFComment;
    }

    private static String getCellTypeName(int i10) {
        if (i10 == 0) {
            return "numeric";
        }
        if (i10 == 1) {
            return "text";
        }
        if (i10 == 2) {
            return "formula";
        }
        if (i10 == 3) {
            return "blank";
        }
        if (i10 != 4) {
            return i10 != 5 ? j.h("#unknown cell type (", i10, ")#") : "error";
        }
        return "boolean";
    }

    private void notifyFormulaChanging() {
        CellValueRecordInterface cellValueRecordInterface = this._record;
        if (cellValueRecordInterface instanceof FormulaRecordAggregate) {
            ((FormulaRecordAggregate) cellValueRecordInterface).notifyFormulaChanging();
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.appcompat.widget.wps.fc.hssf.record.LabelSSTRecord] */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.appcompat.widget.wps.fc.hssf.record.aggregates.FormulaRecordAggregate] */
    private void setCellType(int i10, boolean z10, int i11, short s10, short s11) {
        int i12;
        CellValueRecordInterface cellValueRecordInterface;
        ?? CreateFormula;
        if (i10 > 5) {
            throw new RuntimeException("I have no idea what type that is!");
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    if (i10 != this._cellType) {
                        CreateFormula = this._sheet.getSheet().getRowsAggregate().createFormula(i11, s10);
                    } else {
                        FormulaRecordAggregate formulaRecordAggregate = (FormulaRecordAggregate) this._record;
                        formulaRecordAggregate.setRow(i11);
                        formulaRecordAggregate.setColumn(s10);
                        CreateFormula = formulaRecordAggregate;
                    }
                    if (z10) {
                        CreateFormula.getFormulaRecord().setValue(getNumericCellValue());
                    }
                    CreateFormula.setXFIndex(s11);
                } else if (i10 == 3) {
                    BlankRecord blankRecord = i10 != this._cellType ? new BlankRecord() : (BlankRecord) this._record;
                    blankRecord.setColumn(s10);
                    blankRecord.setXFIndex(s11);
                    blankRecord.setRow(i11);
                    this._record = blankRecord;
                } else if (i10 == 4) {
                    BoolErrRecord boolErrRecord = i10 != this._cellType ? new BoolErrRecord() : (BoolErrRecord) this._record;
                    boolErrRecord.setColumn(s10);
                    cellValueRecordInterface = boolErrRecord;
                    if (z10) {
                        boolErrRecord.setValue(convertCellValueToBoolean());
                        cellValueRecordInterface = boolErrRecord;
                    }
                } else if (i10 == 5) {
                    BoolErrRecord boolErrRecord2 = i10 != this._cellType ? new BoolErrRecord() : (BoolErrRecord) this._record;
                    boolErrRecord2.setColumn(s10);
                    cellValueRecordInterface = boolErrRecord2;
                    if (z10) {
                        boolErrRecord2.setValue((byte) 15);
                        cellValueRecordInterface = boolErrRecord2;
                    }
                }
                i12 = this._cellType;
                if (i10 != i12 && i12 != -1) {
                    this._sheet.getSheet().replaceValueRecord(this._record);
                }
                this._cellType = i10;
            }
            if (i10 == this._cellType) {
                CreateFormula = (LabelSSTRecord) this._record;
            } else {
                LabelSSTRecord labelSSTRecord = new LabelSSTRecord();
                labelSSTRecord.setColumn(s10);
                labelSSTRecord.setRow(i11);
                labelSSTRecord.setXFIndex(s11);
                CreateFormula = labelSSTRecord;
            }
            if (z10) {
                int iAddSSTString = this._book.getWorkbook().addSSTString(new UnicodeString(convertCellValueToString()));
                CreateFormula.setSSTIndex(iAddSSTString);
                UnicodeString sSTString = this._book.getWorkbook().getSSTString(iAddSSTString);
                HSSFRichTextString hSSFRichTextString = new HSSFRichTextString();
                this._stringValue = hSSFRichTextString;
                hSSFRichTextString.setUnicodeString(sSTString);
            }
            this._record = CreateFormula;
            i12 = this._cellType;
            if (i10 != i12) {
                this._sheet.getSheet().replaceValueRecord(this._record);
            }
            this._cellType = i10;
        }
        NumberRecord numberRecord = i10 != this._cellType ? new NumberRecord() : (NumberRecord) this._record;
        numberRecord.setColumn(s10);
        cellValueRecordInterface = numberRecord;
        if (z10) {
            numberRecord.setValue(getNumericCellValue());
            cellValueRecordInterface = numberRecord;
        }
        cellValueRecordInterface.setXFIndex(s11);
        cellValueRecordInterface.setRow(i11);
        this._record = cellValueRecordInterface;
        i12 = this._cellType;
        if (i10 != i12) {
            this._sheet.getSheet().replaceValueRecord(this._record);
        }
        this._cellType = i10;
    }

    private static RuntimeException typeMismatch(int i10, int i11, boolean z10) {
        StringBuilder sb2 = new StringBuilder("Cannot get a ");
        sb2.append(getCellTypeName(i10));
        sb2.append(" value from a ");
        sb2.append(getCellTypeName(i11));
        sb2.append(" ");
        return new IllegalStateException(d.e(sb2, z10 ? "formula " : "", "cell"));
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public HSSFCellRangeAddress getArrayFormulaRange() {
        if (this._cellType == 2) {
            return ((FormulaRecordAggregate) this._record).getArrayFormulaRange();
        }
        throw new IllegalStateException(androidx.appcompat.widget.wps.fc.codec.a.i("Cell ", new CellReference(this).formatAsString(), " is not part of an array formula."));
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public boolean getBooleanCellValue() {
        int i10 = this._cellType;
        if (i10 == 2) {
            FormulaRecord formulaRecord = ((FormulaRecordAggregate) this._record).getFormulaRecord();
            checkFormulaCachedValueType(4, formulaRecord);
            return formulaRecord.getCachedBooleanValue();
        }
        if (i10 == 3) {
            return false;
        }
        if (i10 == 4) {
            return ((BoolErrRecord) this._record).getBooleanValue();
        }
        throw typeMismatch(4, i10, false);
    }

    public InternalWorkbook getBoundWorkbook() {
        return this._book.getWorkbook();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public int getCachedFormulaResultType() {
        if (this._cellType == 2) {
            return ((FormulaRecordAggregate) this._record).getFormulaRecord().getCachedResultType();
        }
        throw new IllegalStateException("Only formula cells have cached results");
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public HSSFComment getCellComment() {
        if (this._comment == null) {
            this._comment = findCellComment(this._sheet.getSheet(), this._record.getRow(), this._record.getColumn());
        }
        return this._comment;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public String getCellFormula() {
        if (this._record instanceof FormulaRecordAggregate) {
            return null;
        }
        throw typeMismatch(2, this._cellType, true);
    }

    public short getCellNum() {
        return (short) getColumnIndex();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public HSSFCellStyle getCellStyle() {
        short xFIndex = this._record.getXFIndex();
        return new HSSFCellStyle(xFIndex, this._book.getWorkbook().getExFormatAt(xFIndex), this._book);
    }

    public int getCellStyleIndex() {
        return this._record.getXFIndex();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public int getCellType() {
        return this._cellType;
    }

    public CellValueRecordInterface getCellValueRecord() {
        return this._record;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public int getColumnIndex() {
        return this._record.getColumn() & 65535;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public Date getDateCellValue() {
        if (this._cellType == 3) {
            return null;
        }
        return DateUtil.getJavaDate(getNumericCellValue(), this._book.getWorkbook().isUsing1904DateWindowing());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public byte getErrorCellValue() {
        int i10 = this._cellType;
        if (i10 != 2) {
            if (i10 == 5) {
                return ((BoolErrRecord) this._record).getErrorValue();
            }
            throw typeMismatch(5, i10, false);
        }
        FormulaRecord formulaRecord = ((FormulaRecordAggregate) this._record).getFormulaRecord();
        checkFormulaCachedValueType(5, formulaRecord);
        return (byte) formulaRecord.getCachedErrorValue();
    }

    public int getFormulaCachedValueType() {
        return ((FormulaRecordAggregate) this._record).getFormulaRecord().getCachedResultType();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public HSSFHyperlink getHyperlink() {
        for (RecordBase recordBase : this._sheet.getSheet().getRecords()) {
            if (recordBase instanceof HyperlinkRecord) {
                HyperlinkRecord hyperlinkRecord = (HyperlinkRecord) recordBase;
                if (hyperlinkRecord.getFirstColumn() == this._record.getColumn() && hyperlinkRecord.getFirstRow() == this._record.getRow()) {
                    return new HSSFHyperlink(hyperlinkRecord);
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public double getNumericCellValue() {
        int i10 = this._cellType;
        if (i10 == 0) {
            return ((NumberRecord) this._record).getValue();
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return 0.0d;
            }
            throw typeMismatch(0, i10, false);
        }
        FormulaRecord formulaRecord = ((FormulaRecordAggregate) this._record).getFormulaRecord();
        checkFormulaCachedValueType(0, formulaRecord);
        return formulaRecord.getValue();
    }

    public int getRangeAddressIndex() {
        return this.rangeAddressIndex;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public HSSFRichTextString getRichStringCellValue() {
        int i10 = this._cellType;
        if (i10 == 1) {
            return this._stringValue;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return new HSSFRichTextString("");
            }
            throw typeMismatch(1, i10, false);
        }
        FormulaRecordAggregate formulaRecordAggregate = (FormulaRecordAggregate) this._record;
        checkFormulaCachedValueType(1, formulaRecordAggregate.getFormulaRecord());
        String stringValue = formulaRecordAggregate.getStringValue();
        return new HSSFRichTextString(stringValue != null ? stringValue : "");
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public HSSFRow getRow() {
        return this._sheet.getRow(getRowIndex());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public int getRowIndex() {
        return this._record.getRow();
    }

    public int getSSTStringIndex() {
        return getRichStringCellValue().getSSTIndex();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public HSSFSheet getSheet() {
        return this._sheet;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public String getStringCellValue() {
        return getRichStringCellValue().getString();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public boolean isPartOfArrayFormulaGroup() {
        if (this._cellType != 2) {
            return false;
        }
        return ((FormulaRecordAggregate) this._record).isPartOfArrayFormula();
    }

    public void notifyArrayFormulaChanging() {
        notifyArrayFormulaChanging("Cell " + new CellReference(this).formatAsString() + " is part of a multi-cell array formula. You cannot change part of an array.");
    }

    public void notifyArrayFormulaChanging(String str) {
        if (getArrayFormulaRange().getNumberOfCells() > 1) {
            throw new IllegalStateException(str);
        }
        getRow().getSheet().removeArrayFormula(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void removeCellComment() {
        HSSFComment hSSFCommentFindCellComment = findCellComment(this._sheet.getSheet(), this._record.getRow(), this._record.getColumn());
        this._comment = null;
        if (hSSFCommentFindCellComment == null) {
            return;
        }
        List<RecordBase> records = this._sheet.getSheet().getRecords();
        records.remove(hSSFCommentFindCellComment.getNoteRecord());
        if (hSSFCommentFindCellComment.getTextObjectRecord() != null) {
            TextObjectRecord textObjectRecord = hSSFCommentFindCellComment.getTextObjectRecord();
            int iIndexOf = records.indexOf(textObjectRecord);
            int i10 = iIndexOf - 3;
            if (records.get(i10) instanceof DrawingRecord) {
                int i11 = iIndexOf - 2;
                if (records.get(i11) instanceof ObjRecord) {
                    int i12 = iIndexOf - 1;
                    if (records.get(i12) instanceof DrawingRecord) {
                        records.remove(i12);
                        records.remove(i11);
                        records.remove(i10);
                        records.remove(textObjectRecord);
                        return;
                    }
                }
            }
            throw new IllegalStateException("Found the wrong records before the TextObjectRecord, can't remove comment");
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setAsActiveCell() {
        int row = this._record.getRow();
        short column = this._record.getColumn();
        this._sheet.getSheet().setActiveCellRow(row);
        this._sheet.getSheet().setActiveCellCol(column);
    }

    public void setCellArrayFormula(HSSFCellRangeAddress hSSFCellRangeAddress) {
        setCellType(2, false, this._record.getRow(), this._record.getColumn(), this._record.getXFIndex());
        ((FormulaRecordAggregate) this._record).setParsedExpression(new Ptg[]{new ExpPtg(hSSFCellRangeAddress.getFirstRow(), hSSFCellRangeAddress.getFirstColumn())});
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellComment(Comment comment) {
        if (comment == null) {
            removeCellComment();
            return;
        }
        comment.setRow(this._record.getRow());
        comment.setColumn(this._record.getColumn());
        this._comment = (HSSFComment) comment;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellErrorValue(byte b10) {
        int row = this._record.getRow();
        short column = this._record.getColumn();
        short xFIndex = this._record.getXFIndex();
        int i10 = this._cellType;
        if (i10 == 2) {
            ((FormulaRecordAggregate) this._record).setCachedErrorResult(b10);
            return;
        }
        if (i10 != 5) {
            setCellType(5, false, row, column, xFIndex);
        }
        ((BoolErrRecord) this._record).setValue(b10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellFormula(String str) {
        if (isPartOfArrayFormulaGroup()) {
            notifyArrayFormulaChanging();
        }
        int row = this._record.getRow();
        short column = this._record.getColumn();
        short xFIndex = this._record.getXFIndex();
        if (str != null) {
            this._book.getSheetIndex(this._sheet);
        } else {
            notifyFormulaChanging();
            setCellType(3, false, row, column, xFIndex);
        }
    }

    public void setCellFormula(Ptg[] ptgArr) {
        if (isPartOfArrayFormulaGroup()) {
            notifyArrayFormulaChanging();
        }
        setCellType(2, false, this._record.getRow(), this._record.getColumn(), this._record.getXFIndex());
        FormulaRecordAggregate formulaRecordAggregate = (FormulaRecordAggregate) this._record;
        FormulaRecord formulaRecord = formulaRecordAggregate.getFormulaRecord();
        formulaRecord.setOptions((short) 2);
        formulaRecord.setValue(0.0d);
        if (formulaRecordAggregate.getXFIndex() == 0) {
            formulaRecordAggregate.setXFIndex((short) 15);
        }
        formulaRecordAggregate.setParsedExpression(ptgArr);
    }

    public void setCellNum(short s10) {
        this._record.setColumn(s10);
    }

    public void setCellStyle(HSSFCellStyle hSSFCellStyle) {
        hSSFCellStyle.verifyBelongsToWorkbook(this._book);
        this._record.setXFIndex(hSSFCellStyle.getUserStyleName() != null ? applyUserCellStyle(hSSFCellStyle) : hSSFCellStyle.getIndex());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellStyle(ICellStyle iCellStyle) {
        setCellStyle((HSSFCellStyle) iCellStyle);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellType(int i10) {
        notifyFormulaChanging();
        if (isPartOfArrayFormulaGroup()) {
            notifyArrayFormulaChanging();
        }
        setCellType(i10, true, this._record.getRow(), this._record.getColumn(), this._record.getXFIndex());
    }

    public void setCellType(int i10, boolean z10) {
        notifyFormulaChanging();
        if (isPartOfArrayFormulaGroup()) {
            notifyArrayFormulaChanging();
        }
        setCellType(i10, z10, this._record.getRow(), this._record.getColumn(), this._record.getXFIndex());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellValue(double d) {
        FormulaError formulaError;
        if (Double.isInfinite(d)) {
            formulaError = FormulaError.DIV0;
        } else {
            if (!Double.isNaN(d)) {
                int row = this._record.getRow();
                short column = this._record.getColumn();
                short xFIndex = this._record.getXFIndex();
                int i10 = this._cellType;
                if (i10 != 0) {
                    if (i10 == 2) {
                        ((FormulaRecordAggregate) this._record).setCachedDoubleResult(d);
                        return;
                    }
                    setCellType(0, false, row, column, xFIndex);
                }
                ((NumberRecord) this._record).setValue(d);
                return;
            }
            formulaError = FormulaError.NUM;
        }
        setCellErrorValue(formulaError.getCode());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellValue(RichTextString richTextString) {
        HSSFRichTextString hSSFRichTextString = (HSSFRichTextString) richTextString;
        int row = this._record.getRow();
        short column = this._record.getColumn();
        short xFIndex = this._record.getXFIndex();
        if (hSSFRichTextString == null) {
            notifyFormulaChanging();
            setCellType(3, false, row, column, xFIndex);
            return;
        }
        if (hSSFRichTextString.length() > SpreadsheetVersion.EXCEL97.getMaxTextLength()) {
            throw new IllegalArgumentException("The maximum length of cell contents (text) is 32,767 characters");
        }
        int i10 = this._cellType;
        if (i10 == 2) {
            ((FormulaRecordAggregate) this._record).setCachedStringResult(hSSFRichTextString.getString());
            this._stringValue = new HSSFRichTextString(richTextString.getString());
            return;
        }
        if (i10 != 1) {
            setCellType(1, false, row, column, xFIndex);
        }
        int iAddSSTString = this._book.getWorkbook().addSSTString(hSSFRichTextString.getUnicodeString());
        ((LabelSSTRecord) this._record).setSSTIndex(iAddSSTString);
        this._stringValue = hSSFRichTextString;
        hSSFRichTextString.setWorkbookReferences(this._book.getWorkbook(), (LabelSSTRecord) this._record);
        this._stringValue.setUnicodeString(this._book.getWorkbook().getSSTString(iAddSSTString));
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellValue(String str) {
        setCellValue(str == null ? null : new HSSFRichTextString(str));
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellValue(Calendar calendar) {
        setCellValue(DateUtil.getExcelDate(calendar, this._book.getWorkbook().isUsing1904DateWindowing()));
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellValue(Date date) {
        setCellValue(DateUtil.getExcelDate(date, this._book.getWorkbook().isUsing1904DateWindowing()));
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setCellValue(boolean z10) {
        int row = this._record.getRow();
        short column = this._record.getColumn();
        short xFIndex = this._record.getXFIndex();
        int i10 = this._cellType;
        if (i10 == 2) {
            ((FormulaRecordAggregate) this._record).setCachedBooleanResult(z10);
            return;
        }
        if (i10 != 4) {
            setCellType(4, false, row, column, xFIndex);
        }
        ((BoolErrRecord) this._record).setValue(z10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ICell
    public void setHyperlink(IHyperlink iHyperlink) {
        String str;
        HSSFHyperlink hSSFHyperlink = (HSSFHyperlink) iHyperlink;
        hSSFHyperlink.setFirstRow(this._record.getRow());
        hSSFHyperlink.setLastRow(this._record.getRow());
        hSSFHyperlink.setFirstColumn(this._record.getColumn());
        hSSFHyperlink.setLastColumn(this._record.getColumn());
        int type = hSSFHyperlink.getType();
        if (type == 1) {
            str = "url";
            hSSFHyperlink.setLabel(str);
        } else {
            if (type == 2) {
                str = "place";
            } else if (type == 3) {
                str = "url";
            } else if (type == 4) {
                str = "file";
            }
            hSSFHyperlink.setLabel(str);
        }
        List<RecordBase> records = this._sheet.getSheet().getRecords();
        records.add(records.size() - 1, hSSFHyperlink.record);
    }

    public void setRangeAddressIndex(int i10) {
        this.rangeAddressIndex = i10;
    }

    public String toString() {
        int cellType = getCellType();
        if (cellType == 0) {
            return String.valueOf(getNumericCellValue());
        }
        if (cellType == 1) {
            return getStringCellValue();
        }
        if (cellType == 2) {
            return getCellFormula();
        }
        if (cellType == 3) {
            return "";
        }
        if (cellType == 4) {
            return getBooleanCellValue() ? "TRUE" : "FALSE";
        }
        if (cellType == 5) {
            return ErrorEval.getText(((BoolErrRecord) this._record).getErrorValue());
        }
        return "Unknown Cell Type: " + getCellType();
    }

    public void updateCellNum(short s10) {
        this._record.setColumn(s10);
    }
}
