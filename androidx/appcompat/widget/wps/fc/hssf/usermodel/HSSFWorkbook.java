package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import a.i;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.a;
import androidx.appcompat.widget.wps.fc.codec.DigestUtils;
import androidx.appcompat.widget.wps.fc.ddf.EscherBSERecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherBitmapBlip;
import androidx.appcompat.widget.wps.fc.ddf.EscherBlipRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.hssf.OldExcelFormatException;
import androidx.appcompat.widget.wps.fc.hssf.formula.FormulaShifter;
import androidx.appcompat.widget.wps.fc.hssf.formula.SheetNameFormatter;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemFuncPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.udf.AggregatingUDFFinder;
import androidx.appcompat.widget.wps.fc.hssf.formula.udf.UDFFinder;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalSheet;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.model.RecordStream;
import androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.DrawingGroupRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.EmbeddedObjectRefSubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ExtendedFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.LabelRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.LabelSSTRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NameRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ObjRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.RecalcIdRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordBase;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory;
import androidx.appcompat.widget.wps.fc.hssf.record.SubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString;
import androidx.appcompat.widget.wps.fc.hssf.util.CellReference;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DirectoryNode;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSFileSystem;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IRow;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Sheet;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook;
import androidx.appcompat.widget.wps.fc.ss.util.WorkbookUtil;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFWorkbook extends a implements Workbook {
    public static final int INITIAL_CAPACITY = 3;
    private static final short MAX_COLUMN = 255;
    private static final int MAX_ROW = 65535;
    private static final int MAX_STYLES = 4030;
    protected List<HSSFSheet> _sheets;
    private UDFFinder _udfFinder;
    private Hashtable fonts;
    private HSSFDataFormat formatter;
    private IRow.MissingCellPolicy missingCellPolicy;
    private ArrayList<HSSFName> names;
    private HSSFPalette palette;
    private boolean preserveNodes;
    private InternalWorkbook workbook;
    private static final Pattern COMMA_PATTERN = Pattern.compile(",");
    private static final String[] WORKBOOK_DIR_ENTRY_NAMES = {"Workbook", "WORKBOOK"};

    public static final class SheetRecordCollector implements RecordAggregate.RecordVisitor {
        private int _totalSize = 0;
        private List _list = new ArrayList(128);

        public int getTotalSize() {
            return this._totalSize;
        }

        public int serialize(int i10, byte[] bArr) {
            int size = this._list.size();
            int iSerialize = 0;
            for (int i11 = 0; i11 < size; i11++) {
                iSerialize += ((Record) this._list.get(i11)).serialize(i10 + iSerialize, bArr);
            }
            return iSerialize;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate.RecordVisitor
        public void visitRecord(Record record) {
            this._list.add(record);
            this._totalSize = record.getRecordSize() + this._totalSize;
        }
    }

    public HSSFWorkbook() {
        this(InternalWorkbook.createWorkbook());
    }

    private HSSFWorkbook(InternalWorkbook internalWorkbook) {
        super((DirectoryNode) null);
        this.missingCellPolicy = IRow.RETURN_NULL_AND_BLANK;
        this._udfFinder = UDFFinder.DEFAULT;
        this.workbook = internalWorkbook;
        this._sheets = new ArrayList(3);
        this.names = new ArrayList<>(3);
    }

    public HSSFWorkbook(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem, boolean z10) {
        this(directoryNode, z10);
    }

    public HSSFWorkbook(DirectoryNode directoryNode, boolean z10) {
        super(directoryNode);
        this.missingCellPolicy = IRow.RETURN_NULL_AND_BLANK;
        this._udfFinder = UDFFinder.DEFAULT;
        String workbookDirEntryName = getWorkbookDirEntryName(directoryNode);
        this.preserveNodes = z10;
        if (!z10) {
            this.directory = null;
        }
        this._sheets = new ArrayList(3);
        this.names = new ArrayList<>(3);
        List<Record> listCreateRecords = RecordFactory.createRecords(directoryNode.createDocumentInputStream(workbookDirEntryName));
        InternalWorkbook internalWorkbookCreateWorkbook = InternalWorkbook.createWorkbook(listCreateRecords);
        this.workbook = internalWorkbookCreateWorkbook;
        setPropertiesFromWorkbook(internalWorkbookCreateWorkbook);
        int numRecords = this.workbook.getNumRecords();
        convertLabelRecords(listCreateRecords, numRecords);
        RecordStream recordStream = new RecordStream(listCreateRecords, numRecords);
        while (recordStream.hasNext()) {
            this._sheets.add(new HSSFSheet(this, InternalSheet.createSheet(recordStream)));
        }
        for (int i10 = 0; i10 < this.workbook.getNumNames(); i10++) {
        }
    }

    public HSSFWorkbook(POIFSFileSystem pOIFSFileSystem) {
        this(pOIFSFileSystem, false);
    }

    public HSSFWorkbook(POIFSFileSystem pOIFSFileSystem, boolean z10) {
        this(pOIFSFileSystem.getRoot(), pOIFSFileSystem, z10);
    }

    public HSSFWorkbook(InputStream inputStream) {
        this(inputStream, true);
    }

    public HSSFWorkbook(InputStream inputStream, boolean z10) {
        this(new POIFSFileSystem(inputStream), z10);
    }

    private void convertLabelRecords(List list, int i10) {
        while (i10 < list.size()) {
            Record record = (Record) list.get(i10);
            if (record.getSid() == 516) {
                LabelRecord labelRecord = (LabelRecord) record;
                list.remove(i10);
                LabelSSTRecord labelSSTRecord = new LabelSSTRecord();
                int iAddSSTString = this.workbook.addSSTString(new UnicodeString(labelRecord.getValue()));
                labelSSTRecord.setRow(labelRecord.getRow());
                labelSSTRecord.setColumn(labelRecord.getColumn());
                labelSSTRecord.setXFIndex(labelRecord.getXFIndex());
                labelSSTRecord.setSSTIndex(iAddSSTString);
                list.add(i10, labelSSTRecord);
            }
            i10++;
        }
    }

    public static HSSFWorkbook create(InternalWorkbook internalWorkbook) {
        return new HSSFWorkbook(internalWorkbook);
    }

    private int findExistingBuiltinNameRecordIdx(int i10, byte b10) {
        for (int i11 = 0; i11 < this.names.size(); i11++) {
            NameRecord nameRecord = this.workbook.getNameRecord(i11);
            if (nameRecord == null) {
                throw new RuntimeException("Unable to find all defined names to iterate over");
            }
            if (nameRecord.isBuiltInName() && nameRecord.getBuiltInName() == b10 && nameRecord.getSheetNumber() - 1 == i10) {
                return i11;
            }
        }
        return -1;
    }

    private void getAllEmbeddedObjects(List<RecordBase> list, List<HSSFObjectData> list2) {
        for (RecordBase recordBase : list) {
            if (recordBase instanceof ObjRecord) {
                ObjRecord objRecord = (ObjRecord) recordBase;
                Iterator<SubRecord> it = objRecord.getSubRecords().iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof EmbeddedObjectRefSubRecord) {
                        list2.add(new HSSFObjectData(objRecord, this.directory));
                    }
                }
            }
        }
    }

    private HSSFSheet[] getSheets() {
        HSSFSheet[] hSSFSheetArr = new HSSFSheet[this._sheets.size()];
        this._sheets.toArray(hSSFSheetArr);
        return hSSFSheetArr;
    }

    private String getUniqueSheetName(String str) {
        int i10;
        String strE;
        int iLastIndexOf = str.lastIndexOf(40);
        if (iLastIndexOf <= 0 || !str.endsWith(")")) {
            i10 = 2;
        } else {
            try {
                i10 = Integer.parseInt(str.substring(iLastIndexOf + 1, str.length() - 1).trim()) + 1;
                try {
                    str = str.substring(0, iLastIndexOf).trim();
                } catch (NumberFormatException unused) {
                }
            } catch (NumberFormatException unused2) {
                i10 = 2;
            }
        }
        while (true) {
            int i11 = i10 + 1;
            String string = Integer.toString(i10);
            if (string.length() + str.length() + 2 < 31) {
                strE = str + " (" + string + ")";
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str.substring(0, (31 - string.length()) - 2));
                sb2.append("(");
                strE = d.e(sb2, string, ")");
            }
            if (this.workbook.getSheetIndex(strE) == -1) {
                return strE;
            }
            i10 = i11;
        }
    }

    private static String getWorkbookDirEntryName(DirectoryNode directoryNode) {
        for (String str : WORKBOOK_DIR_ENTRY_NAMES) {
            try {
                directoryNode.getEntry(str);
                return str;
            } catch (FileNotFoundException unused) {
            }
        }
        try {
            directoryNode.getEntry("Book");
            throw new OldExcelFormatException("The supplied spreadsheet seems to be Excel 5.0/7.0 (BIFF5) format. POI only supports BIFF8 format (from Excel versions 97/2000/XP/2003)");
        } catch (FileNotFoundException unused2) {
            throw new IllegalArgumentException("The supplied POIFSFileSystem does not contain a BIFF8 'Workbook' entry. Is it really an excel file?");
        }
    }

    private void searchForPictures(List<EscherRecord> list, List<HSSFPictureData> list2) {
        EscherBlipRecord blipRecord;
        for (EscherRecord escherRecord : list) {
            if ((escherRecord instanceof EscherBSERecord) && (blipRecord = ((EscherBSERecord) escherRecord).getBlipRecord()) != null) {
                list2.add(new HSSFPictureData(blipRecord));
            }
            searchForPictures(escherRecord.getChildRecords(), list2);
        }
    }

    private void setPropertiesFromWorkbook(InternalWorkbook internalWorkbook) {
        this.workbook = internalWorkbook;
    }

    private void validateSheetIndex(int i10) {
        int size = this._sheets.size() - 1;
        if (i10 < 0 || i10 > size) {
            throw new IllegalArgumentException(i.h("Sheet index (", i10, ") is out of range (0..", size, ")"));
        }
    }

    public int addPicture(byte[] bArr, int i10) {
        short s10;
        initDrawings();
        byte[] bArrMd5 = DigestUtils.md5(bArr);
        EscherBitmapBlip escherBitmapBlip = new EscherBitmapBlip();
        escherBitmapBlip.setRecordId((short) (i10 - 4072));
        switch (i10) {
            case 2:
                s10 = 15680;
                break;
            case 3:
                s10 = 8544;
                break;
            case 4:
                s10 = 21536;
                break;
            case 5:
                s10 = HSSFPictureData.MSOBI_JPEG;
                break;
            case 6:
                s10 = HSSFPictureData.MSOBI_PNG;
                break;
            case 7:
                s10 = HSSFPictureData.MSOBI_DIB;
                break;
            default:
                escherBitmapBlip.setUID(bArrMd5);
                escherBitmapBlip.setMarker((byte) -1);
                escherBitmapBlip.setPictureData(bArr);
                EscherBSERecord escherBSERecord = new EscherBSERecord();
                escherBSERecord.setRecordId(EscherBSERecord.RECORD_ID);
                escherBSERecord.setOptions((short) ((i10 << 4) | 2));
                byte b10 = (byte) i10;
                escherBSERecord.setBlipTypeMacOS(b10);
                escherBSERecord.setBlipTypeWin32(b10);
                escherBSERecord.setUid(bArrMd5);
                escherBSERecord.setTag((short) 255);
                escherBSERecord.setSize(bArr.length + 25);
                escherBSERecord.setRef(1);
                escherBSERecord.setOffset(0);
                escherBSERecord.setBlipRecord(escherBitmapBlip);
                return this.workbook.addBSERecord(escherBSERecord);
        }
        escherBitmapBlip.setOptions(s10);
        escherBitmapBlip.setUID(bArrMd5);
        escherBitmapBlip.setMarker((byte) -1);
        escherBitmapBlip.setPictureData(bArr);
        EscherBSERecord escherBSERecord2 = new EscherBSERecord();
        escherBSERecord2.setRecordId(EscherBSERecord.RECORD_ID);
        escherBSERecord2.setOptions((short) ((i10 << 4) | 2));
        byte b11 = (byte) i10;
        escherBSERecord2.setBlipTypeMacOS(b11);
        escherBSERecord2.setBlipTypeWin32(b11);
        escherBSERecord2.setUid(bArrMd5);
        escherBSERecord2.setTag((short) 255);
        escherBSERecord2.setSize(bArr.length + 25);
        escherBSERecord2.setRef(1);
        escherBSERecord2.setOffset(0);
        escherBSERecord2.setBlipRecord(escherBitmapBlip);
        return this.workbook.addBSERecord(escherBSERecord2);
    }

    public int addSSTString(String str) {
        return this.workbook.addSSTString(new UnicodeString(str));
    }

    public void addToolPack(UDFFinder uDFFinder) {
        ((AggregatingUDFFinder) this._udfFinder).add(uDFFinder);
    }

    public HSSFSheet cloneSheet(int i10) {
        validateSheetIndex(i10);
        HSSFSheet hSSFSheet = this._sheets.get(i10);
        String sheetName = this.workbook.getSheetName(i10);
        HSSFSheet hSSFSheetCloneSheet = hSSFSheet.cloneSheet(this);
        hSSFSheetCloneSheet.setSelected(false);
        hSSFSheetCloneSheet.setActive(false);
        String uniqueSheetName = getUniqueSheetName(sheetName);
        int size = this._sheets.size();
        this._sheets.add(hSSFSheetCloneSheet);
        this.workbook.setSheetName(size, uniqueSheetName);
        findExistingBuiltinNameRecordIdx(i10, (byte) 13);
        this.workbook.cloneDrawings(hSSFSheetCloneSheet.getSheet());
        return hSSFSheetCloneSheet;
    }

    public HSSFCellStyle createCellStyle() {
        if (this.workbook.getNumExFormats() == MAX_STYLES) {
            throw new IllegalStateException("The maximum number of cell styles was exceeded. You can define up to 4000 styles in a .xls workbook");
        }
        return new HSSFCellStyle((short) (getNumCellStyles() - 1), this.workbook.createCellXF(), this);
    }

    public HSSFDataFormat createDataFormat() {
        if (this.formatter == null) {
            this.formatter = new HSSFDataFormat(this.workbook);
        }
        return this.formatter;
    }

    public HSSFFont createFont() {
        this.workbook.createNewFont();
        short numberOfFonts = (short) (getNumberOfFonts() - 1);
        if (numberOfFonts > 3) {
            numberOfFonts = (short) (numberOfFonts + 1);
        }
        if (numberOfFonts != Short.MAX_VALUE) {
            return getFontAt(numberOfFonts);
        }
        throw new IllegalArgumentException("Maximum number of fonts was exceeded");
    }

    public HSSFName createName() {
        return null;
    }

    public HSSFSheet createSheet() {
        HSSFSheet hSSFSheet = new HSSFSheet(this);
        this._sheets.add(hSSFSheet);
        this.workbook.setSheetName(this._sheets.size() - 1, "Sheet" + (this._sheets.size() - 1));
        boolean z10 = this._sheets.size() == 1;
        hSSFSheet.setSelected(z10);
        hSSFSheet.setActive(z10);
        return hSSFSheet;
    }

    public HSSFSheet createSheet(String str) {
        if (str == null) {
            throw new IllegalArgumentException("sheetName must not be null");
        }
        if (this.workbook.doesContainsSheetName(str, this._sheets.size())) {
            throw new IllegalArgumentException("The workbook already contains a sheet of this name");
        }
        HSSFSheet hSSFSheet = new HSSFSheet(this);
        this.workbook.setSheetName(this._sheets.size(), str);
        this._sheets.add(hSSFSheet);
        boolean z10 = this._sheets.size() == 1;
        hSSFSheet.setSelected(z10);
        hSSFSheet.setActive(z10);
        return hSSFSheet;
    }

    public void dumpDrawingGroupRecords(boolean z10) {
        DrawingGroupRecord drawingGroupRecord = (DrawingGroupRecord) this.workbook.findFirstRecordBySid(DrawingGroupRecord.sid);
        drawingGroupRecord.decode();
        List<EscherRecord> escherRecords = drawingGroupRecord.getEscherRecords();
        PrintWriter printWriter = new PrintWriter(System.out);
        for (EscherRecord escherRecord : escherRecords) {
            if (z10) {
                System.out.println(escherRecord.toString());
            } else {
                escherRecord.display(printWriter, 0);
            }
        }
        printWriter.flush();
    }

    public HSSFFont findFont(short s10, short s11, short s12, String str, boolean z10, boolean z11, short s13, byte b10) {
        for (short s14 = 0; s14 <= getNumberOfFonts(); s14 = (short) (s14 + 1)) {
            if (s14 != 4) {
                HSSFFont fontAt = getFontAt(s14);
                if (fontAt.getBoldweight() == s10 && fontAt.getColor() == s11 && fontAt.getFontHeight() == s12 && fontAt.getFontName().equals(str) && fontAt.getItalic() == z10 && fontAt.getStrikeout() == z11 && fontAt.getTypeOffset() == s13 && fontAt.getUnderline() == b10) {
                    return fontAt;
                }
            }
        }
        return null;
    }

    public String findSheetNameFromExternSheet(int i10) {
        return this.workbook.findSheetNameFromExternSheet(i10);
    }

    public int getActiveSheetIndex() {
        return this.workbook.getWindowOne().getActiveSheetIndex();
    }

    public List<HSSFObjectData> getAllEmbeddedObjects() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getNumberOfSheets(); i10++) {
            getAllEmbeddedObjects(getSheetAt(i10).getSheet().getRecords(), arrayList);
        }
        return arrayList;
    }

    public List<HSSFPictureData> getAllPictures() {
        ArrayList arrayList = new ArrayList();
        for (Record record : this.workbook.getRecords()) {
            if (record instanceof AbstractEscherHolderRecord) {
                AbstractEscherHolderRecord abstractEscherHolderRecord = (AbstractEscherHolderRecord) record;
                abstractEscherHolderRecord.decode();
                searchForPictures(abstractEscherHolderRecord.getEscherRecords(), arrayList);
            }
        }
        return arrayList;
    }

    public boolean getBackupFlag() {
        return this.workbook.getBackupRecord().getBackup() != 0;
    }

    public byte[] getBytes() {
        HSSFSheet[] sheets = getSheets();
        int length = sheets.length;
        for (HSSFSheet hSSFSheet : sheets) {
            hSSFSheet.getSheet().preSerialize();
        }
        int size = this.workbook.getSize();
        SheetRecordCollector[] sheetRecordCollectorArr = new SheetRecordCollector[length];
        for (int i10 = 0; i10 < length; i10++) {
            this.workbook.setSheetBof(i10, size);
            SheetRecordCollector sheetRecordCollector = new SheetRecordCollector();
            sheets[i10].getSheet().visitContainedRecords(sheetRecordCollector, size);
            size += sheetRecordCollector.getTotalSize();
            sheetRecordCollectorArr[i10] = sheetRecordCollector;
        }
        byte[] bArr = new byte[size];
        int iSerialize = this.workbook.serialize(0, bArr);
        for (int i11 = 0; i11 < length; i11++) {
            SheetRecordCollector sheetRecordCollector2 = sheetRecordCollectorArr[i11];
            int iSerialize2 = sheetRecordCollector2.serialize(iSerialize, bArr);
            if (iSerialize2 != sheetRecordCollector2.getTotalSize()) {
                StringBuilder sbI = a.a.i("Actual serialized sheet size (", iSerialize2, ") differs from pre-calculated size (");
                sbI.append(sheetRecordCollector2.getTotalSize());
                sbI.append(") for sheet (");
                sbI.append(i11);
                sbI.append(")");
                throw new IllegalStateException(sbI.toString());
            }
            iSerialize += iSerialize2;
        }
        return bArr;
    }

    public HSSFCellStyle getCellStyleAt(short s10) {
        ExtendedFormatRecord exFormatAt = this.workbook.getExFormatAt(s10);
        if (exFormatAt != null) {
            return new HSSFCellStyle(s10, exFormatAt, this);
        }
        return null;
    }

    public HSSFCreationHelper getCreationHelper() {
        return new HSSFCreationHelper(this);
    }

    public HSSFPalette getCustomPalette() {
        if (this.palette == null) {
            this.palette = new HSSFPalette(this.workbook.getCustomPalette());
        }
        return this.palette;
    }

    public short getDisplayedTab() {
        return (short) getFirstVisibleTab();
    }

    public int getExternalSheetIndex(int i10) {
        return this.workbook.checkExternSheet(i10);
    }

    public int getFirstVisibleTab() {
        return this.workbook.getWindowOne().getFirstVisibleTab();
    }

    public HSSFFont getFontAt(short s10) {
        if (this.fonts == null) {
            this.fonts = new Hashtable();
        }
        Short shValueOf = Short.valueOf(s10);
        if (this.fonts.containsKey(shValueOf)) {
            return (HSSFFont) this.fonts.get(shValueOf);
        }
        HSSFFont hSSFFont = new HSSFFont(s10, this.workbook.getFontRecordAt(s10));
        this.fonts.put(shValueOf, hSSFFont);
        return hSSFFont;
    }

    public boolean getForceFormulaRecalculation() {
        RecalcIdRecord recalcIdRecord = (RecalcIdRecord) getWorkbook().findFirstRecordBySid((short) 449);
        return (recalcIdRecord == null || recalcIdRecord.getEngineId() == 0) ? false : true;
    }

    public IRow.MissingCellPolicy getMissingCellPolicy() {
        return this.missingCellPolicy;
    }

    public HSSFName getName(String str) {
        int nameIndex = getNameIndex(str);
        if (nameIndex < 0) {
            return null;
        }
        return this.names.get(nameIndex);
    }

    public HSSFName getNameAt(int i10) {
        int size = this.names.size();
        if (size < 1) {
            throw new IllegalStateException("There are no defined names in this workbook");
        }
        if (i10 >= 0 && i10 <= size) {
            return this.names.get(i10);
        }
        StringBuilder sbI = a.a.i("Specified name index ", i10, " is outside the allowable range (0..");
        sbI.append(size - 1);
        sbI.append(").");
        throw new IllegalArgumentException(sbI.toString());
    }

    public int getNameIndex(String str) {
        for (int i10 = 0; i10 < this.names.size(); i10++) {
            if (getNameName(i10).equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return -1;
    }

    public String getNameName(int i10) {
        return getNameAt(i10).getNameName();
    }

    public NameRecord getNameRecord(int i10) {
        return getWorkbook().getNameRecord(i10);
    }

    public short getNumCellStyles() {
        return (short) this.workbook.getNumExFormats();
    }

    public short getNumberOfFonts() {
        return (short) this.workbook.getNumberOfFontRecords();
    }

    public int getNumberOfNames() {
        return this.names.size();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook
    public int getNumberOfSheets() {
        return this._sheets.size();
    }

    public String getPrintArea(int i10) {
        this.workbook.getSpecificBuiltinRecord((byte) 6, i10 + 1);
        return null;
    }

    public String getSSTString(int i10) {
        return this.workbook.getSSTString(i10).getString();
    }

    public int getSSTUniqueStringSize() {
        return this.workbook.getSSTUniqueStringSize();
    }

    public short getSelectedTab() {
        return (short) getActiveSheetIndex();
    }

    public HSSFSheet getSheet(String str) {
        HSSFSheet hSSFSheet = null;
        for (int i10 = 0; i10 < this._sheets.size(); i10++) {
            if (this.workbook.getSheetName(i10).equalsIgnoreCase(str)) {
                hSSFSheet = this._sheets.get(i10);
            }
        }
        return hSSFSheet;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook
    public HSSFSheet getSheetAt(int i10) {
        validateSheetIndex(i10);
        return this._sheets.get(i10);
    }

    public int getSheetIndex(Sheet sheet) {
        for (int i10 = 0; i10 < this._sheets.size(); i10++) {
            if (this._sheets.get(i10) == sheet) {
                return i10;
            }
        }
        return -1;
    }

    public int getSheetIndex(String str) {
        return this.workbook.getSheetIndex(str);
    }

    public int getSheetIndexFromExternSheetIndex(int i10) {
        return this.workbook.getSheetIndexFromExternSheetIndex(i10);
    }

    public String getSheetName(int i10) {
        validateSheetIndex(i10);
        return this.workbook.getSheetName(i10);
    }

    public UDFFinder getUDFFinder() {
        return this._udfFinder;
    }

    public InternalWorkbook getWorkbook() {
        return this.workbook;
    }

    public void initDrawings() {
        if (this.workbook.findDrawingGroup() == null) {
            this.workbook.createDrawingGroup();
            return;
        }
        for (int i10 = 0; i10 < getNumberOfSheets(); i10++) {
            getSheetAt(i10).getDrawingPatriarch();
        }
    }

    public void insertChartRecord() {
        this.workbook.getRecords().add(this.workbook.findFirstRecordLocBySid((short) 252), new UnknownRecord(235, new byte[]{15, 0, 0, -16, 82, 0, 0, 0, 0, 0, 6, -16, 24, 0, 0, 0, 1, 8, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 3, 0, 0, 0, Field.MACROBUTTON, 0, 11, -16, 18, 0, 0, 0, -65, 0, 8, 0, 8, 0, -127, 1, 9, 0, 0, 8, -64, 1, 64, 0, 0, 8, 64, 0, 30, -15, 16, 0, 0, 0, 13, 0, 0, 8, 12, 0, 0, 8, 23, 0, 0, 8, -9, 0, 0, 16}));
    }

    public boolean isEmpty() {
        return this._sheets.size() == 0;
    }

    public boolean isHidden() {
        return this.workbook.getWindowOne().getHidden();
    }

    public boolean isSheetHidden(int i10) {
        validateSheetIndex(i10);
        return this.workbook.isSheetHidden(i10);
    }

    public boolean isSheetVeryHidden(int i10) {
        validateSheetIndex(i10);
        return this.workbook.isSheetVeryHidden(i10);
    }

    public boolean isUsing1904DateWindowing() {
        return this.workbook.isUsing1904DateWindowing();
    }

    public boolean isWriteProtected() {
        return this.workbook.isWriteProtected();
    }

    public void removeName(int i10) {
        this.names.remove(i10);
        this.workbook.removeName(i10);
    }

    public void removeName(String str) {
        removeName(getNameIndex(str));
    }

    public void removePrintArea(int i10) {
        getWorkbook().removeBuiltinRecord((byte) 6, i10 + 1);
    }

    public void removeSheetAt(int i10) {
        validateSheetIndex(i10);
        boolean zIsActive = getSheetAt(i10).isActive();
        boolean zIsSelected = getSheetAt(i10).isSelected();
        this._sheets.remove(i10);
        this.workbook.removeSheet(i10);
        int size = this._sheets.size();
        boolean z10 = true;
        if (size < 1) {
            return;
        }
        if (i10 >= size) {
            i10 = size - 1;
        }
        if (zIsActive) {
            setActiveSheet(i10);
        }
        if (zIsSelected) {
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    z10 = false;
                    break;
                } else if (getSheetAt(i11).isSelected()) {
                    break;
                } else {
                    i11++;
                }
            }
            if (z10) {
                return;
            }
            setSelectedTab(i10);
        }
    }

    public void resetFontCache() {
        this.fonts = new Hashtable();
    }

    public String resolveNameXText(int i10, int i11) {
        return this.workbook.resolveNameXText(i10, i11);
    }

    public void setActiveSheet(int i10) {
        validateSheetIndex(i10);
        int size = this._sheets.size();
        int i11 = 0;
        while (i11 < size) {
            getSheetAt(i11).setActive(i11 == i10);
            i11++;
        }
        this.workbook.getWindowOne().setActiveSheetIndex(i10);
    }

    public void setBackupFlag(boolean z10) {
        this.workbook.getBackupRecord().setBackup(z10 ? (short) 1 : (short) 0);
    }

    public void setDisplayedTab(short s10) {
        setFirstVisibleTab(s10);
    }

    public void setFirstVisibleTab(int i10) {
        this.workbook.getWindowOne().setFirstVisibleTab(i10);
    }

    public void setForceFormulaRecalculation(boolean z10) {
        getWorkbook().getRecalcId().setEngineId(0);
    }

    public void setHidden(boolean z10) {
        this.workbook.getWindowOne().setHidden(z10);
    }

    public void setMissingCellPolicy(IRow.MissingCellPolicy missingCellPolicy) {
        this.missingCellPolicy = missingCellPolicy;
    }

    public void setPrintArea(int i10, int i11, int i12, int i13, int i14) {
        String asString = new CellReference(i13, i11, true, true).formatAsString();
        CellReference cellReference = new CellReference(i14, i12, true, true);
        StringBuilder sbK = a.a.k(asString, ":");
        sbK.append(cellReference.formatAsString());
        setPrintArea(i10, sbK.toString());
    }

    public void setPrintArea(int i10, String str) {
        int i11 = i10 + 1;
        if (this.workbook.getSpecificBuiltinRecord((byte) 6, i11) == null) {
            this.workbook.createBuiltInName((byte) 6, i11);
        }
        String[] strArrSplit = COMMA_PATTERN.split(str);
        StringBuffer stringBuffer = new StringBuffer(32);
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            if (i12 > 0) {
                stringBuffer.append(",");
            }
            SheetNameFormatter.appendFormat(stringBuffer, getSheetName(i10));
            stringBuffer.append("!");
            stringBuffer.append(strArrSplit[i12]);
        }
    }

    public void setRepeatingRowsAndColumns(int i10, int i11, int i12, int i13, int i14) {
        ArrayList arrayList;
        boolean z10;
        ArrayList arrayList2;
        if (i11 == -1 && i12 != -1) {
            throw new IllegalArgumentException("Invalid column range specification");
        }
        if (i13 == -1 && i14 != -1) {
            throw new IllegalArgumentException("Invalid row range specification");
        }
        if (i11 < -1 || i11 >= 255) {
            throw new IllegalArgumentException("Invalid column range specification");
        }
        if (i12 < -1 || i12 >= 255) {
            throw new IllegalArgumentException("Invalid column range specification");
        }
        if (i13 < -1 || i13 > 65535) {
            throw new IllegalArgumentException("Invalid row range specification");
        }
        if (i14 < -1 || i14 > 65535) {
            throw new IllegalArgumentException("Invalid row range specification");
        }
        if (i11 > i12) {
            throw new IllegalArgumentException("Invalid column range specification");
        }
        if (i13 > i14) {
            throw new IllegalArgumentException("Invalid row range specification");
        }
        HSSFSheet sheetAt = getSheetAt(i10);
        short sCheckExternSheet = getWorkbook().checkExternSheet(i10);
        boolean z11 = (i11 == -1 || i12 == -1 || i13 == -1 || i14 == -1) ? false : true;
        boolean z12 = i11 == -1 && i12 == -1 && i13 == -1 && i14 == -1;
        int iFindExistingBuiltinNameRecordIdx = findExistingBuiltinNameRecordIdx(i10, (byte) 7);
        if (z12) {
            if (iFindExistingBuiltinNameRecordIdx >= 0) {
                this.workbook.removeName(iFindExistingBuiltinNameRecordIdx);
                return;
            }
            return;
        }
        NameRecord nameRecordCreateBuiltInName = iFindExistingBuiltinNameRecordIdx < 0 ? this.workbook.createBuiltInName((byte) 7, i10 + 1) : this.workbook.getNameRecord(iFindExistingBuiltinNameRecordIdx);
        ArrayList arrayList3 = new ArrayList();
        if (z11) {
            arrayList3.add(new MemFuncPtg(23));
        }
        if (i11 >= 0) {
            z10 = true;
            arrayList = arrayList3;
            arrayList.add(new Area3DPtg(0, 65535, i11, i12, false, false, false, false, sCheckExternSheet));
        } else {
            arrayList = arrayList3;
            z10 = true;
        }
        if (i13 >= 0) {
            arrayList2 = arrayList;
            arrayList2.add(new Area3DPtg(i13, i14, 0, FunctionEval.FunctionID.EXTERNAL_FUNC, false, false, false, false, sCheckExternSheet));
        } else {
            arrayList2 = arrayList;
        }
        if (z11) {
            arrayList2.add(UnionPtg.instance);
        }
        Ptg[] ptgArr = new Ptg[arrayList2.size()];
        arrayList2.toArray(ptgArr);
        nameRecordCreateBuiltInName.setNameDefinition(ptgArr);
        sheetAt.getPrintSetup().setValidSettings(false);
        sheetAt.setActive(z10);
    }

    public void setSelectedTab(int i10) {
        validateSheetIndex(i10);
        int size = this._sheets.size();
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i11 >= size) {
                this.workbook.getWindowOne().setNumSelectedTabs((short) 1);
                return;
            }
            HSSFSheet sheetAt = getSheetAt(i11);
            if (i11 != i10) {
                z10 = false;
            }
            sheetAt.setSelected(z10);
            i11++;
        }
    }

    public void setSelectedTab(short s10) {
        setSelectedTab((int) s10);
    }

    public void setSelectedTabs(int[] iArr) {
        boolean z10;
        for (int i10 : iArr) {
            validateSheetIndex(i10);
        }
        int size = this._sheets.size();
        for (int i11 = 0; i11 < size; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 >= iArr.length) {
                    z10 = false;
                    break;
                } else {
                    if (iArr[i12] == i11) {
                        z10 = true;
                        break;
                    }
                    i12++;
                }
            }
            getSheetAt(i11).setSelected(z10);
        }
        this.workbook.getWindowOne().setNumSelectedTabs((short) iArr.length);
    }

    public void setSheetHidden(int i10, int i11) {
        validateSheetIndex(i10);
        WorkbookUtil.validateSheetState(i11);
        this.workbook.setSheetHidden(i10, i11);
    }

    public void setSheetHidden(int i10, boolean z10) {
        validateSheetIndex(i10);
        this.workbook.setSheetHidden(i10, z10);
    }

    public void setSheetName(int i10, String str) {
        if (str == null) {
            throw new IllegalArgumentException("sheetName must not be null");
        }
        if (this.workbook.doesContainsSheetName(str, i10)) {
            throw new IllegalArgumentException("The workbook already contains a sheet with this name");
        }
        validateSheetIndex(i10);
        this.workbook.setSheetName(i10, str);
    }

    public void setSheetOrder(String str, int i10) {
        int sheetIndex = getSheetIndex(str);
        List<HSSFSheet> list = this._sheets;
        list.add(i10, list.remove(sheetIndex));
        this.workbook.setSheetOrder(str, i10);
        FormulaShifter formulaShifterCreateForSheetShift = FormulaShifter.createForSheetShift(sheetIndex, i10);
        Iterator<HSSFSheet> it = this._sheets.iterator();
        while (it.hasNext()) {
            it.next().getSheet().updateFormulasAfterCellShift(formulaShifterCreateForSheetShift, -1);
        }
        this.workbook.updateNamesAfterCellShift(formulaShifterCreateForSheetShift);
    }

    public void unwriteProtectWorkbook() {
        this.workbook.unwriteProtectWorkbook();
    }

    @Override // androidx.appcompat.widget.wps.fc.a
    public void write(OutputStream outputStream) throws IOException {
        byte[] bytes = getBytes();
        POIFSFileSystem pOIFSFileSystem = new POIFSFileSystem();
        ArrayList arrayList = new ArrayList(1);
        pOIFSFileSystem.createDocument(new ByteArrayInputStream(bytes), "Workbook");
        writeProperties(pOIFSFileSystem, arrayList);
        if (this.preserveNodes) {
            arrayList.add("Workbook");
            arrayList.add("WORKBOOK");
            copyNodes(this.directory, pOIFSFileSystem.getRoot(), arrayList);
            pOIFSFileSystem.getRoot().setStorageClsid(this.directory.getStorageClsid());
        }
        pOIFSFileSystem.writeFilesystem(outputStream);
    }

    public void writeProtectWorkbook(String str, String str2) {
        this.workbook.writeProtectWorkbook(str, str2);
    }
}
