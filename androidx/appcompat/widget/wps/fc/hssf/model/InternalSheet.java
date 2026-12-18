package androidx.appcompat.widget.wps.fc.hssf.model;

import a.i;
import androidx.appcompat.widget.wps.fc.hssf.formula.FormulaShifter;
import androidx.appcompat.widget.wps.fc.hssf.record.BOFRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CalcCountRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CalcModeRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.ColumnInfoRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ContinueRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.DefaultColWidthRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.DefaultRowHeightRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.DeltaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.DimensionsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.DrawingRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.EOFRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.EscherAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.GridsetRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.GutsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.IterationRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NoteRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ObjRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.PaneRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.PrintGridlinesRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.PrintHeadersRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordBase;
import androidx.appcompat.widget.wps.fc.hssf.record.RefModeRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.RowRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.SCLRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.SaveRecalcRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.SelectionRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.TextObjectRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.UncalcedRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.WSBoolRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.WindowTwoRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.ChartSubstreamRecordAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.ColumnInfoRecordsAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.ConditionalFormattingTable;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.CustomViewSettingsRecordAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.DataValidityTable;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.MergedCellsTable;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.PageSettingsBlock;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RowRecordsAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.WorksheetProtectionBlock;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartRecord;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFChart;
import androidx.appcompat.widget.wps.fc.hssf.util.ColumnInfo;
import androidx.appcompat.widget.wps.fc.hssf.util.HSSFPaneInformation;
import androidx.appcompat.widget.wps.fc.ss.util.HSSFCellRangeAddress;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class InternalSheet {
    public static final short BottomMargin = 3;
    public static final short LeftMargin = 0;
    public static final byte PANE_LOWER_LEFT = 2;
    public static final byte PANE_LOWER_RIGHT = 0;
    public static final byte PANE_UPPER_LEFT = 3;
    public static final byte PANE_UPPER_RIGHT = 1;
    public static final short RightMargin = 1;
    public static final short TopMargin = 2;
    private static POILogger log = POILogFactory.getLogger(InternalSheet.class);
    ColumnInfoRecordsAggregate _columnInfos;
    private DataValidityTable _dataValidityTable;
    private DimensionsRecord _dimensions;
    private GutsRecord _gutsRecord;
    protected boolean _isUncalced;
    private final MergedCellsTable _mergedCellsTable;
    private final WorksheetProtectionBlock _protectionBlock;
    private PageSettingsBlock _psBlock;
    private List<RecordBase> _records;
    protected final RowRecordsAggregate _rowsAggregate;
    protected SelectionRecord _selection;
    private ConditionalFormattingTable condFormatting;
    protected DefaultColWidthRecord defaultcolwidth;
    protected DefaultRowHeightRecord defaultrowheight;
    protected GridsetRecord gridset;
    protected PrintGridlinesRecord printGridlines;
    private Iterator<RowRecord> rowRecIterator;
    private int sheetType;
    protected WindowTwoRecord windowTwo;

    public static final class RecordCloner implements RecordAggregate.RecordVisitor {
        private final List<Record> _destList;

        public RecordCloner(List<Record> list) {
            this._destList = list;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate.RecordVisitor
        public void visitRecord(Record record) {
            this._destList.add((Record) record.clone());
        }
    }

    private InternalSheet() {
        this.printGridlines = null;
        this.gridset = null;
        this.defaultcolwidth = new DefaultColWidthRecord();
        this.defaultrowheight = new DefaultRowHeightRecord();
        WorksheetProtectionBlock worksheetProtectionBlock = new WorksheetProtectionBlock();
        this._protectionBlock = worksheetProtectionBlock;
        this.windowTwo = null;
        this._selection = null;
        this._dataValidityTable = null;
        this.rowRecIterator = null;
        this._isUncalced = false;
        this.sheetType = 16;
        MergedCellsTable mergedCellsTable = new MergedCellsTable();
        this._mergedCellsTable = mergedCellsTable;
        ArrayList arrayList = new ArrayList(32);
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "Sheet createsheet from scratch called");
        }
        arrayList.add(createBOF());
        arrayList.add(createCalcMode());
        arrayList.add(createCalcCount());
        arrayList.add(createRefMode());
        arrayList.add(createIteration());
        arrayList.add(createDelta());
        arrayList.add(createSaveRecalc());
        arrayList.add(createPrintHeaders());
        PrintGridlinesRecord printGridlinesRecordCreatePrintGridlines = createPrintGridlines();
        this.printGridlines = printGridlinesRecordCreatePrintGridlines;
        arrayList.add(printGridlinesRecordCreatePrintGridlines);
        GridsetRecord gridsetRecordCreateGridset = createGridset();
        this.gridset = gridsetRecordCreateGridset;
        arrayList.add(gridsetRecordCreateGridset);
        GutsRecord gutsRecordCreateGuts = createGuts();
        this._gutsRecord = gutsRecordCreateGuts;
        arrayList.add(gutsRecordCreateGuts);
        DefaultRowHeightRecord defaultRowHeightRecordCreateDefaultRowHeight = createDefaultRowHeight();
        this.defaultrowheight = defaultRowHeightRecordCreateDefaultRowHeight;
        arrayList.add(defaultRowHeightRecordCreateDefaultRowHeight);
        arrayList.add(createWSBool());
        PageSettingsBlock pageSettingsBlock = new PageSettingsBlock();
        this._psBlock = pageSettingsBlock;
        arrayList.add(pageSettingsBlock);
        arrayList.add(worksheetProtectionBlock);
        DefaultColWidthRecord defaultColWidthRecordCreateDefaultColWidth = createDefaultColWidth();
        this.defaultcolwidth = defaultColWidthRecordCreateDefaultColWidth;
        arrayList.add(defaultColWidthRecordCreateDefaultColWidth);
        ColumnInfoRecordsAggregate columnInfoRecordsAggregate = new ColumnInfoRecordsAggregate();
        arrayList.add(columnInfoRecordsAggregate);
        this._columnInfos = columnInfoRecordsAggregate;
        DimensionsRecord dimensionsRecordCreateDimensions = createDimensions();
        this._dimensions = dimensionsRecordCreateDimensions;
        arrayList.add(dimensionsRecordCreateDimensions);
        RowRecordsAggregate rowRecordsAggregate = new RowRecordsAggregate();
        this._rowsAggregate = rowRecordsAggregate;
        arrayList.add(rowRecordsAggregate);
        WindowTwoRecord windowTwoRecordCreateWindowTwo = createWindowTwo();
        this.windowTwo = windowTwoRecordCreateWindowTwo;
        arrayList.add(windowTwoRecordCreateWindowTwo);
        SelectionRecord selectionRecordCreateSelection = createSelection();
        this._selection = selectionRecordCreateSelection;
        arrayList.add(selectionRecordCreateSelection);
        arrayList.add(mergedCellsTable);
        arrayList.add(EOFRecord.instance);
        this._records = arrayList;
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "Sheet createsheet from scratch exit");
        }
    }

    private InternalSheet(RecordStream recordStream, c cVar) {
        Object customViewSettingsRecordAggregate;
        RowRecordsAggregate rowRecordsAggregate = null;
        this.printGridlines = null;
        this.gridset = null;
        this.defaultcolwidth = new DefaultColWidthRecord();
        this.defaultrowheight = new DefaultRowHeightRecord();
        this._protectionBlock = new WorksheetProtectionBlock();
        this.windowTwo = null;
        this._selection = null;
        this._dataValidityTable = null;
        this.rowRecIterator = null;
        this._isUncalced = false;
        this.sheetType = 16;
        this._mergedCellsTable = new MergedCellsTable();
        ArrayList arrayList = new ArrayList(128);
        this._records = arrayList;
        if (recordStream.peekNextSid() != 2057) {
            throw new RuntimeException("BOF record expected");
        }
        BOFRecord bOFRecord = (BOFRecord) recordStream.getNext();
        if (bOFRecord.getType() != 16) {
            this.sheetType = bOFRecord.getType();
        }
        arrayList.add(bOFRecord);
        int iFindFirstRecordLocBySid = -1;
        while (recordStream.hasNext()) {
            if (cVar != null && cVar.isAborted()) {
                throw new AbortReaderError("abort Reader");
            }
            int iPeekNextSid = recordStream.peekNextSid();
            if (iPeekNextSid == 432) {
                ConditionalFormattingTable conditionalFormattingTable = new ConditionalFormattingTable(recordStream);
                this.condFormatting = conditionalFormattingTable;
                customViewSettingsRecordAggregate = conditionalFormattingTable;
            } else if (iPeekNextSid == 125) {
                ColumnInfoRecordsAggregate columnInfoRecordsAggregate = new ColumnInfoRecordsAggregate(recordStream);
                this._columnInfos = columnInfoRecordsAggregate;
                customViewSettingsRecordAggregate = columnInfoRecordsAggregate;
            } else if (iPeekNextSid == 434) {
                DataValidityTable dataValidityTable = new DataValidityTable(recordStream);
                this._dataValidityTable = dataValidityTable;
                customViewSettingsRecordAggregate = dataValidityTable;
            } else if (RecordOrderer.isRowBlockRecord(iPeekNextSid)) {
                if (rowRecordsAggregate != null) {
                    throw new RuntimeException("row/cell records found in the wrong place");
                }
                RowBlocksReader rowBlocksReader = new RowBlocksReader(recordStream);
                this._mergedCellsTable.addRecords(rowBlocksReader.getLooseMergedCells());
                RowRecordsAggregate rowRecordsAggregate2 = new RowRecordsAggregate(rowBlocksReader.getPlainRecordStream(), rowBlocksReader.getSharedFormulaManager());
                arrayList.add(rowRecordsAggregate2);
                rowRecordsAggregate = rowRecordsAggregate2;
            } else if (CustomViewSettingsRecordAggregate.isBeginRecord(iPeekNextSid)) {
                customViewSettingsRecordAggregate = new CustomViewSettingsRecordAggregate(recordStream);
            } else if (PageSettingsBlock.isComponentRecord(iPeekNextSid)) {
                PageSettingsBlock pageSettingsBlock = this._psBlock;
                if (pageSettingsBlock == null) {
                    PageSettingsBlock pageSettingsBlock2 = new PageSettingsBlock(recordStream);
                    this._psBlock = pageSettingsBlock2;
                    arrayList.add(pageSettingsBlock2);
                } else {
                    pageSettingsBlock.addLateRecords(recordStream);
                }
                this._psBlock.positionRecords(arrayList);
            } else if (WorksheetProtectionBlock.isComponentRecord(iPeekNextSid)) {
                this._protectionBlock.addRecords(recordStream);
            } else if (iPeekNextSid == 229) {
                this._mergedCellsTable.read(recordStream);
            } else if (iPeekNextSid == 2057) {
                spillAggregate(new ChartSubstreamRecordAggregate(recordStream), arrayList);
            } else {
                Record next = recordStream.getNext();
                if (iPeekNextSid == 523) {
                    continue;
                } else if (iPeekNextSid == 94) {
                    this._isUncalced = true;
                } else {
                    if (iPeekNextSid != 2152 && iPeekNextSid != 2151) {
                        if (iPeekNextSid == 10) {
                            arrayList.add(next);
                            break;
                        }
                        if (iPeekNextSid == 512) {
                            if (this._columnInfos == null) {
                                ColumnInfoRecordsAggregate columnInfoRecordsAggregate2 = new ColumnInfoRecordsAggregate();
                                this._columnInfos = columnInfoRecordsAggregate2;
                                arrayList.add(columnInfoRecordsAggregate2);
                            }
                            this._dimensions = (DimensionsRecord) next;
                            iFindFirstRecordLocBySid = arrayList.size();
                        } else if (iPeekNextSid == 85) {
                            this.defaultcolwidth = (DefaultColWidthRecord) next;
                        } else if (iPeekNextSid == 549) {
                            this.defaultrowheight = (DefaultRowHeightRecord) next;
                        } else if (iPeekNextSid == 43) {
                            this.printGridlines = (PrintGridlinesRecord) next;
                        } else if (iPeekNextSid == 130) {
                            this.gridset = (GridsetRecord) next;
                        } else if (iPeekNextSid == 29) {
                            this._selection = (SelectionRecord) next;
                        } else if (iPeekNextSid == 574) {
                            this.windowTwo = (WindowTwoRecord) next;
                        } else if (iPeekNextSid == 128) {
                            this._gutsRecord = (GutsRecord) next;
                        }
                    }
                    arrayList.add(next);
                }
            }
            arrayList.add(customViewSettingsRecordAggregate);
        }
        if (this.windowTwo == null) {
            throw new RuntimeException("WINDOW2 was not found");
        }
        if (this._dimensions == null) {
            if (rowRecordsAggregate == null) {
                rowRecordsAggregate = new RowRecordsAggregate();
            } else {
                log.log(POILogger.WARN, "DIMENSION record not found even though row/cells present");
            }
            iFindFirstRecordLocBySid = findFirstRecordLocBySid((short) 574);
            DimensionsRecord dimensionsRecordCreateDimensions = rowRecordsAggregate.createDimensions();
            this._dimensions = dimensionsRecordCreateDimensions;
            arrayList.add(iFindFirstRecordLocBySid, dimensionsRecordCreateDimensions);
        }
        if (rowRecordsAggregate == null) {
            rowRecordsAggregate = new RowRecordsAggregate();
            arrayList.add(iFindFirstRecordLocBySid + 1, rowRecordsAggregate);
        }
        this._rowsAggregate = rowRecordsAggregate;
        RecordOrderer.addNewSheetRecord(arrayList, this._mergedCellsTable);
        RecordOrderer.addNewSheetRecord(arrayList, this._protectionBlock);
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "sheet createSheet (existing file) exited");
        }
    }

    public static BOFRecord createBOF() {
        BOFRecord bOFRecord = new BOFRecord();
        bOFRecord.setVersion(BOFRecord.VERSION);
        bOFRecord.setType(16);
        bOFRecord.setBuild(3515);
        bOFRecord.setBuildYear(BOFRecord.BUILD_YEAR);
        bOFRecord.setHistoryBitMask(193);
        bOFRecord.setRequiredVersion(6);
        return bOFRecord;
    }

    private static CalcCountRecord createCalcCount() {
        CalcCountRecord calcCountRecord = new CalcCountRecord();
        calcCountRecord.setIterations((short) 100);
        return calcCountRecord;
    }

    private static CalcModeRecord createCalcMode() {
        CalcModeRecord calcModeRecord = new CalcModeRecord();
        calcModeRecord.setCalcMode((short) 1);
        return calcModeRecord;
    }

    private static DefaultColWidthRecord createDefaultColWidth() {
        DefaultColWidthRecord defaultColWidthRecord = new DefaultColWidthRecord();
        defaultColWidthRecord.setColWidth(8);
        return defaultColWidthRecord;
    }

    private static DefaultRowHeightRecord createDefaultRowHeight() {
        DefaultRowHeightRecord defaultRowHeightRecord = new DefaultRowHeightRecord();
        defaultRowHeightRecord.setOptionFlags((short) 0);
        defaultRowHeightRecord.setRowHeight((short) 255);
        return defaultRowHeightRecord;
    }

    private static DeltaRecord createDelta() {
        return new DeltaRecord(0.001d);
    }

    private static DimensionsRecord createDimensions() {
        DimensionsRecord dimensionsRecord = new DimensionsRecord();
        dimensionsRecord.setFirstCol((short) 0);
        dimensionsRecord.setLastRow(1);
        dimensionsRecord.setFirstRow(0);
        dimensionsRecord.setLastCol((short) 1);
        return dimensionsRecord;
    }

    private static GridsetRecord createGridset() {
        GridsetRecord gridsetRecord = new GridsetRecord();
        gridsetRecord.setGridset(true);
        return gridsetRecord;
    }

    private static GutsRecord createGuts() {
        GutsRecord gutsRecord = new GutsRecord();
        gutsRecord.setLeftRowGutter((short) 0);
        gutsRecord.setTopColGutter((short) 0);
        gutsRecord.setRowLevelMax((short) 0);
        gutsRecord.setColLevelMax((short) 0);
        return gutsRecord;
    }

    private static IterationRecord createIteration() {
        return new IterationRecord(false);
    }

    private static PrintGridlinesRecord createPrintGridlines() {
        PrintGridlinesRecord printGridlinesRecord = new PrintGridlinesRecord();
        printGridlinesRecord.setPrintGridlines(false);
        return printGridlinesRecord;
    }

    private static PrintHeadersRecord createPrintHeaders() {
        PrintHeadersRecord printHeadersRecord = new PrintHeadersRecord();
        printHeadersRecord.setPrintHeaders(false);
        return printHeadersRecord;
    }

    private static RefModeRecord createRefMode() {
        RefModeRecord refModeRecord = new RefModeRecord();
        refModeRecord.setMode((short) 1);
        return refModeRecord;
    }

    private static SaveRecalcRecord createSaveRecalc() {
        SaveRecalcRecord saveRecalcRecord = new SaveRecalcRecord();
        saveRecalcRecord.setRecalc(true);
        return saveRecalcRecord;
    }

    private static SelectionRecord createSelection() {
        return new SelectionRecord(0, 0);
    }

    public static InternalSheet createSheet() {
        return new InternalSheet();
    }

    public static InternalSheet createSheet(RecordStream recordStream) {
        return new InternalSheet(recordStream, null);
    }

    public static InternalSheet createSheet(RecordStream recordStream, c cVar) {
        return new InternalSheet(recordStream, cVar);
    }

    private static WSBoolRecord createWSBool() {
        WSBoolRecord wSBoolRecord = new WSBoolRecord();
        wSBoolRecord.setWSBool1((byte) 4);
        wSBoolRecord.setWSBool2((byte) -63);
        return wSBoolRecord;
    }

    private static WindowTwoRecord createWindowTwo() {
        WindowTwoRecord windowTwoRecord = new WindowTwoRecord();
        windowTwoRecord.setOptions((short) 1718);
        windowTwoRecord.setTopRow((short) 0);
        windowTwoRecord.setLeftCol((short) 0);
        windowTwoRecord.setHeaderColor(64);
        windowTwoRecord.setPageBreakZoom((short) 0);
        windowTwoRecord.setNormalZoom((short) 0);
        return windowTwoRecord;
    }

    private GutsRecord getGutsRecord() {
        if (this._gutsRecord == null) {
            GutsRecord gutsRecordCreateGuts = createGuts();
            RecordOrderer.addNewSheetRecord(this._records, gutsRecordCreateGuts);
            this._gutsRecord = gutsRecordCreateGuts;
        }
        return this._gutsRecord;
    }

    private MergedCellsTable getMergedRecords() {
        return this._mergedCellsTable;
    }

    private int getSizeOfInitialSheetRecords(int i10) {
        int recordSize = 0;
        for (int i11 = i10 + 1; i11 < this._records.size(); i11++) {
            RecordBase recordBase = this._records.get(i11);
            if (recordBase instanceof RowRecordsAggregate) {
                break;
            }
            recordSize += recordBase.getRecordSize();
        }
        return this._isUncalced ? recordSize + UncalcedRecord.getStaticRecordSize() : recordSize;
    }

    private void recalcRowGutter() {
        Iterator<RowRecord> iterator = this._rowsAggregate.getIterator();
        int iMax = 0;
        while (iterator.hasNext()) {
            iMax = Math.max((int) iterator.next().getOutlineLevel(), iMax);
        }
        GutsRecord gutsRecord = getGutsRecord();
        gutsRecord.setRowLevelMax((short) (iMax + 1));
        gutsRecord.setLeftRowGutter((short) ((iMax * 12) + 29));
    }

    private void setColumn(int i10, Short sh2, Integer num, Integer num2, Boolean bool, Boolean bool2) {
        this._columnInfos.setColumn(i10, sh2, num, num2, bool, bool2);
    }

    private static void spillAggregate(RecordAggregate recordAggregate, final List<RecordBase> list) {
        recordAggregate.visitContainedRecords(new RecordAggregate.RecordVisitor() { // from class: androidx.appcompat.widget.wps.fc.hssf.model.InternalSheet.1
            @Override // androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate.RecordVisitor
            public void visitRecord(Record record) {
                list.add(record);
            }
        });
    }

    public int addMergedRegion(int i10, int i11, int i12, int i13) {
        if (i12 < i10) {
            throw new IllegalArgumentException(i.h("The 'to' row (", i12, ") must not be less than the 'from' row (", i10, ")"));
        }
        if (i13 < i11) {
            throw new IllegalArgumentException(i.h("The 'to' col (", i13, ") must not be less than the 'from' col (", i11, ")"));
        }
        MergedCellsTable mergedRecords = getMergedRecords();
        mergedRecords.addArea(i10, i11, i12, i13);
        return mergedRecords.getNumberOfMergedRegions() - 1;
    }

    public void addRow(RowRecord rowRecord) {
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "addRow ");
        }
        DimensionsRecord dimensionsRecord = this._dimensions;
        if (rowRecord.getRowNumber() >= dimensionsRecord.getLastRow()) {
            dimensionsRecord.setLastRow(rowRecord.getRowNumber() + 1);
        }
        if (rowRecord.getRowNumber() < dimensionsRecord.getFirstRow()) {
            dimensionsRecord.setFirstRow(rowRecord.getRowNumber());
        }
        RowRecord row = this._rowsAggregate.getRow(rowRecord.getRowNumber());
        if (row != null) {
            this._rowsAggregate.removeRow(row);
        }
        this._rowsAggregate.insertRow(rowRecord);
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "exit addRow");
        }
    }

    public void addValueRecord(int i10, CellValueRecordInterface cellValueRecordInterface) {
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "add value record  row" + i10);
        }
        DimensionsRecord dimensionsRecord = this._dimensions;
        if (cellValueRecordInterface.getColumn() > dimensionsRecord.getLastCol()) {
            dimensionsRecord.setLastCol((short) (cellValueRecordInterface.getColumn() + 1));
        }
        if (cellValueRecordInterface.getColumn() < dimensionsRecord.getFirstCol()) {
            dimensionsRecord.setFirstCol(cellValueRecordInterface.getColumn());
        }
        this._rowsAggregate.insertCell(cellValueRecordInterface);
    }

    public int aggregateDrawingRecords(DrawingManager2 drawingManager2, boolean z10) {
        int iFindFirstRecordLocBySid = findFirstRecordLocBySid((short) 236);
        if (iFindFirstRecordLocBySid == -1) {
            if (!z10) {
                return -1;
            }
            EscherAggregate escherAggregate = new EscherAggregate(drawingManager2);
            int iFindFirstRecordLocBySid2 = findFirstRecordLocBySid(EscherAggregate.sid);
            if (iFindFirstRecordLocBySid2 == -1) {
                iFindFirstRecordLocBySid2 = findFirstRecordLocBySid((short) 574);
            } else {
                getRecords().remove(iFindFirstRecordLocBySid2);
            }
            getRecords().add(iFindFirstRecordLocBySid2, escherAggregate);
            return iFindFirstRecordLocBySid2;
        }
        List<RecordBase> records = getRecords();
        EscherAggregate escherAggregateCreateAggregate = EscherAggregate.createAggregate(records, iFindFirstRecordLocBySid, drawingManager2);
        int iShapeContainRecords = iFindFirstRecordLocBySid;
        while (true) {
            int i10 = iShapeContainRecords + 1;
            if (i10 >= records.size() || !(((records.get(iShapeContainRecords) instanceof DrawingRecord) || (records.get(iShapeContainRecords) instanceof ContinueRecord)) && ((records.get(i10) instanceof ObjRecord) || (records.get(i10) instanceof TextObjectRecord)))) {
                break;
            }
            iShapeContainRecords += EscherAggregate.shapeContainRecords(records, iShapeContainRecords);
        }
        int i11 = iShapeContainRecords - 1;
        for (int i12 = 0; i12 < (i11 - iFindFirstRecordLocBySid) + 1; i12++) {
            records.remove(iFindFirstRecordLocBySid);
        }
        records.add(iFindFirstRecordLocBySid, escherAggregateCreateAggregate);
        return iFindFirstRecordLocBySid;
    }

    public InternalSheet cloneSheet() {
        ArrayList arrayList = new ArrayList(this._records.size());
        for (int i10 = 0; i10 < this._records.size(); i10++) {
            RecordBase recordBase = this._records.get(i10);
            if (recordBase instanceof RecordAggregate) {
                ((RecordAggregate) recordBase).visitContainedRecords(new RecordCloner(arrayList));
            } else {
                arrayList.add((Record) ((Record) recordBase).clone());
            }
        }
        return createSheet(new RecordStream(arrayList, 0));
    }

    public void createFreezePane(int i10, int i11, int i12, int i13) {
        SelectionRecord selectionRecord;
        byte activePane;
        int iFindFirstRecordLocBySid = findFirstRecordLocBySid((short) 65);
        if (iFindFirstRecordLocBySid != -1) {
            this._records.remove(iFindFirstRecordLocBySid);
        }
        if (i10 == 0 && i11 == 0) {
            this.windowTwo.setFreezePanes(false);
            this.windowTwo.setFreezePanesNoSplit(false);
            selectionRecord = (SelectionRecord) findFirstRecordBySid((short) 29);
            activePane = 3;
        } else {
            int iFindFirstRecordLocBySid2 = findFirstRecordLocBySid((short) 574);
            PaneRecord paneRecord = new PaneRecord();
            paneRecord.setX((short) i10);
            paneRecord.setY((short) i11);
            paneRecord.setTopRow((short) i12);
            paneRecord.setLeftColumn((short) i13);
            if (i11 == 0) {
                paneRecord.setTopRow((short) 0);
                paneRecord.setActivePane((short) 1);
            } else if (i10 == 0) {
                paneRecord.setLeftColumn((short) 0);
                paneRecord.setActivePane((short) 2);
            } else {
                paneRecord.setActivePane((short) 0);
            }
            this._records.add(iFindFirstRecordLocBySid2 + 1, paneRecord);
            this.windowTwo.setFreezePanes(true);
            this.windowTwo.setFreezePanesNoSplit(true);
            selectionRecord = (SelectionRecord) findFirstRecordBySid((short) 29);
            activePane = (byte) paneRecord.getActivePane();
        }
        selectionRecord.setPane(activePane);
    }

    public void createSplitPane(int i10, int i11, int i12, int i13, int i14) {
        int iFindFirstRecordLocBySid = findFirstRecordLocBySid((short) 65);
        if (iFindFirstRecordLocBySid != -1) {
            this._records.remove(iFindFirstRecordLocBySid);
        }
        int iFindFirstRecordLocBySid2 = findFirstRecordLocBySid((short) 574);
        PaneRecord paneRecord = new PaneRecord();
        paneRecord.setX((short) i10);
        paneRecord.setY((short) i11);
        paneRecord.setTopRow((short) i12);
        paneRecord.setLeftColumn((short) i13);
        paneRecord.setActivePane((short) i14);
        this._records.add(iFindFirstRecordLocBySid2 + 1, paneRecord);
        this.windowTwo.setFreezePanes(false);
        this.windowTwo.setFreezePanesNoSplit(false);
        ((SelectionRecord) findFirstRecordBySid((short) 29)).setPane((byte) 0);
    }

    public void dispose() {
        this._records.clear();
        this.printGridlines = null;
        this.gridset = null;
        this._gutsRecord = null;
        this.defaultcolwidth = null;
        this.defaultrowheight = null;
        this._psBlock = null;
        this.windowTwo = null;
        this._selection = null;
        this._dimensions = null;
        this._dataValidityTable = null;
        this.condFormatting = null;
        this.rowRecIterator = null;
        this._rowsAggregate.dispose();
    }

    public Record findFirstRecordBySid(short s10) {
        int iFindFirstRecordLocBySid = findFirstRecordLocBySid(s10);
        if (iFindFirstRecordLocBySid < 0) {
            return null;
        }
        return (Record) this._records.get(iFindFirstRecordLocBySid);
    }

    public int findFirstRecordLocBySid(short s10) {
        int size = this._records.size();
        for (int i10 = 0; i10 < size; i10++) {
            RecordBase recordBase = this._records.get(i10);
            if ((recordBase instanceof Record) && ((Record) recordBase).getSid() == s10) {
                return i10;
            }
        }
        return -1;
    }

    public short getActiveCellCol() {
        SelectionRecord selectionRecord = this._selection;
        if (selectionRecord == null) {
            return (short) 0;
        }
        return (short) selectionRecord.getActiveCellCol();
    }

    public int getActiveCellRow() {
        SelectionRecord selectionRecord = this._selection;
        if (selectionRecord == null) {
            return 0;
        }
        return selectionRecord.getActiveCellRow();
    }

    public Iterator<CellValueRecordInterface> getCellValueIterator() {
        return this._rowsAggregate.getCellValueIterator();
    }

    public HSSFChart getChart() {
        int iFindFirstRecordLocBySid;
        if (this.sheetType != 32 || (iFindFirstRecordLocBySid = findFirstRecordLocBySid(ChartRecord.sid)) < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            RecordBase recordBase = this._records.get(iFindFirstRecordLocBySid);
            if (recordBase instanceof WorksheetProtectionBlock) {
                HSSFChart hSSFChart = new HSSFChart(null, null, null, null);
                HSSFChart.convertRecordsToChart(arrayList, hSSFChart);
                return hSSFChart;
            }
            arrayList.add((Record) recordBase);
            iFindFirstRecordLocBySid++;
        }
    }

    public List<ColumnInfo> getColumnInfo() {
        ColumnInfoRecordsAggregate columnInfoRecordsAggregate = this._columnInfos;
        if (columnInfoRecordsAggregate == null) {
            return null;
        }
        int numColumns = columnInfoRecordsAggregate.getNumColumns();
        ArrayList arrayList = new ArrayList(5);
        for (int i10 = 0; i10 < numColumns; i10++) {
            ColumnInfoRecord colInfo = this._columnInfos.getColInfo(i10);
            arrayList.add(new ColumnInfo(colInfo.getFirstColumn(), colInfo.getLastColumn(), colInfo.getColumnWidth(), colInfo.getXFIndex(), colInfo.getHidden()));
        }
        return arrayList;
    }

    public int getColumnPixelWidth(int i10) {
        ColumnInfoRecord columnInfoRecordFindColumnInfo = this._columnInfos.findColumnInfo(i10);
        if (columnInfoRecordFindColumnInfo != null) {
            return columnInfoRecordFindColumnInfo.getColPixelWidth();
        }
        return 80;
    }

    public int getColumnWidth(int i10) {
        ColumnInfoRecord columnInfoRecordFindColumnInfo = this._columnInfos.findColumnInfo(i10);
        return columnInfoRecordFindColumnInfo != null ? columnInfoRecordFindColumnInfo.getColumnWidth() : this.defaultcolwidth.getColWidth() * 256;
    }

    public ConditionalFormattingTable getConditionalFormattingTable() {
        if (this.condFormatting == null) {
            ConditionalFormattingTable conditionalFormattingTable = new ConditionalFormattingTable();
            this.condFormatting = conditionalFormattingTable;
            RecordOrderer.addNewSheetRecord(this._records, conditionalFormattingTable);
        }
        return this.condFormatting;
    }

    public int getDefaultColumnWidth() {
        return this.defaultcolwidth.getColWidth();
    }

    public short getDefaultRowHeight() {
        return this.defaultrowheight.getRowHeight();
    }

    public GridsetRecord getGridsetRecord() {
        return this.gridset;
    }

    public short getLeftCol() {
        WindowTwoRecord windowTwoRecord = this.windowTwo;
        if (windowTwoRecord == null) {
            return (short) 0;
        }
        return windowTwoRecord.getLeftCol();
    }

    public HSSFCellRangeAddress getMergedRegionAt(int i10) {
        MergedCellsTable mergedRecords = getMergedRecords();
        if (i10 >= mergedRecords.getNumberOfMergedRegions()) {
            return null;
        }
        return mergedRecords.get(i10);
    }

    public RowRecord getNextRow() {
        if (this.rowRecIterator == null) {
            this.rowRecIterator = this._rowsAggregate.getIterator();
        }
        if (!this.rowRecIterator.hasNext()) {
            return null;
        }
        RowRecord next = this.rowRecIterator.next();
        this.rowRecIterator.remove();
        return next;
    }

    public NoteRecord[] getNoteRecords() {
        ArrayList arrayList = new ArrayList();
        for (int size = this._records.size() - 1; size >= 0; size--) {
            RecordBase recordBase = this._records.get(size);
            if (recordBase instanceof NoteRecord) {
                arrayList.add((NoteRecord) recordBase);
            }
        }
        if (arrayList.size() < 1) {
            return NoteRecord.EMPTY_ARRAY;
        }
        NoteRecord[] noteRecordArr = new NoteRecord[arrayList.size()];
        arrayList.toArray(noteRecordArr);
        return noteRecordArr;
    }

    public int getNumMergedRegions() {
        return getMergedRecords().getNumberOfMergedRegions();
    }

    public DataValidityTable getOrCreateDataValidityTable() {
        if (this._dataValidityTable == null) {
            DataValidityTable dataValidityTable = new DataValidityTable();
            RecordOrderer.addNewSheetRecord(this._records, dataValidityTable);
            this._dataValidityTable = dataValidityTable;
        }
        return this._dataValidityTable;
    }

    public PageSettingsBlock getPageSettings() {
        if (this._psBlock == null) {
            PageSettingsBlock pageSettingsBlock = new PageSettingsBlock();
            this._psBlock = pageSettingsBlock;
            RecordOrderer.addNewSheetRecord(this._records, pageSettingsBlock);
        }
        return this._psBlock;
    }

    public HSSFPaneInformation getPaneInformation() {
        PaneRecord paneRecord = (PaneRecord) findFirstRecordBySid((short) 65);
        if (paneRecord == null) {
            return null;
        }
        return new HSSFPaneInformation(paneRecord.getX(), paneRecord.getY(), paneRecord.getTopRow(), paneRecord.getLeftColumn(), (byte) paneRecord.getActivePane(), this.windowTwo.getFreezePanes());
    }

    public PrintGridlinesRecord getPrintGridlines() {
        return this.printGridlines;
    }

    public WorksheetProtectionBlock getProtectionBlock() {
        return this._protectionBlock;
    }

    public List<RecordBase> getRecords() {
        return this._records;
    }

    public RowRecord getRow(int i10) {
        return this._rowsAggregate.getRow(i10);
    }

    public RowRecordsAggregate getRowsAggregate() {
        return this._rowsAggregate;
    }

    public SelectionRecord getSelection() {
        return this._selection;
    }

    public short getTopRow() {
        WindowTwoRecord windowTwoRecord = this.windowTwo;
        if (windowTwoRecord == null) {
            return (short) 0;
        }
        return windowTwoRecord.getTopRow();
    }

    public boolean getUncalced() {
        return this._isUncalced;
    }

    @Deprecated
    public CellValueRecordInterface[] getValueRecords() {
        return this._rowsAggregate.getValueRecords();
    }

    public WindowTwoRecord getWindowTwo() {
        return this.windowTwo;
    }

    public short getXFIndexForColAt(short s10) {
        ColumnInfoRecord columnInfoRecordFindColumnInfo = this._columnInfos.findColumnInfo(s10);
        if (columnInfoRecordFindColumnInfo != null) {
            return (short) columnInfoRecordFindColumnInfo.getXFIndex();
        }
        return (short) 15;
    }

    public void groupColumnRange(int i10, int i11, boolean z10) {
        this._columnInfos.groupColumnRange(i10, i11, z10);
        int maxOutlineLevel = this._columnInfos.getMaxOutlineLevel();
        GutsRecord gutsRecord = getGutsRecord();
        gutsRecord.setColLevelMax((short) (maxOutlineLevel + 1));
        gutsRecord.setTopColGutter(maxOutlineLevel == 0 ? (short) 0 : (short) (((maxOutlineLevel - 1) * 12) + 29));
    }

    public void groupRowRange(int i10, int i11, boolean z10) {
        while (i10 <= i11) {
            RowRecord row = getRow(i10);
            if (row == null) {
                row = RowRecordsAggregate.createRow(i10);
                addRow(row);
            }
            short outlineLevel = row.getOutlineLevel();
            row.setOutlineLevel((short) Math.min(7, Math.max(0, z10 ? outlineLevel + 1 : outlineLevel - 1)));
            i10++;
        }
        recalcRowGutter();
    }

    public boolean isChartSheet() {
        return this.sheetType == 32;
    }

    public boolean isColumnHidden(int i10) {
        ColumnInfoRecord columnInfoRecordFindColumnInfo = this._columnInfos.findColumnInfo(i10);
        if (columnInfoRecordFindColumnInfo == null) {
            return false;
        }
        return columnInfoRecordFindColumnInfo.getHidden();
    }

    public boolean isDisplayFormulas() {
        return this.windowTwo.getDisplayFormulas();
    }

    public boolean isDisplayGridlines() {
        return this.windowTwo.getDisplayGridlines();
    }

    public boolean isDisplayRowColHeadings() {
        return this.windowTwo.getDisplayRowColHeadings();
    }

    public boolean isGridsPrinted() {
        if (this.gridset == null) {
            this.gridset = createGridset();
            this._records.add(findFirstRecordLocBySid((short) 10), this.gridset);
        }
        return !this.gridset.getGridset();
    }

    public void preSerialize() {
        for (RecordBase recordBase : getRecords()) {
            if (recordBase instanceof EscherAggregate) {
                recordBase.getRecordSize();
            }
        }
    }

    public void removeMergedRegion(int i10) {
        MergedCellsTable mergedRecords = getMergedRecords();
        if (i10 >= mergedRecords.getNumberOfMergedRegions()) {
            return;
        }
        mergedRecords.remove(i10);
    }

    public void removeRow(RowRecord rowRecord) {
        this._rowsAggregate.removeRow(rowRecord);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void removeValueRecord(int i10, CellValueRecordInterface cellValueRecordInterface) {
        log.logFormatted(POILogger.DEBUG, "remove value record row %", new int[]{i10});
        this._rowsAggregate.removeCell(cellValueRecordInterface);
    }

    public void replaceValueRecord(CellValueRecordInterface cellValueRecordInterface) {
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "replaceValueRecord ");
        }
        this._rowsAggregate.removeCell(cellValueRecordInterface);
        this._rowsAggregate.insertCell(cellValueRecordInterface);
    }

    public void setActiveCellCol(short s10) {
        SelectionRecord selectionRecord = this._selection;
        if (selectionRecord != null) {
            selectionRecord.setActiveCellCol(s10);
        }
    }

    public void setActiveCellRow(int i10) {
        SelectionRecord selectionRecord = this._selection;
        if (selectionRecord != null) {
            selectionRecord.setActiveCellRow(i10);
        }
    }

    public void setColumnGroupCollapsed(int i10, boolean z10) {
        if (z10) {
            this._columnInfos.collapseColumn(i10);
        } else {
            this._columnInfos.expandColumn(i10);
        }
    }

    public void setColumnHidden(int i10, boolean z10) {
        setColumn(i10, null, null, null, Boolean.valueOf(z10), null);
    }

    public void setColumnPixelWidth(int i10, int i11) {
        ColumnInfoRecord columnInfoRecordFindColumnInfo = this._columnInfos.findColumnInfo(i10);
        if (columnInfoRecordFindColumnInfo != null) {
            columnInfoRecordFindColumnInfo.setColPixelWidth(i11);
        }
    }

    public void setColumnWidth(int i10, int i11) {
        if (i11 > 65280) {
            throw new IllegalArgumentException("The maximum column width for an individual cell is 255 characters.");
        }
        setColumn(i10, null, Integer.valueOf(i11), null, null, null);
    }

    public void setDefaultColumnStyle(int i10, int i11) {
        setColumn(i10, Short.valueOf((short) i11), null, null, null, null);
    }

    public void setDefaultColumnWidth(int i10) {
        this.defaultcolwidth.setColWidth(i10);
    }

    public void setDefaultRowHeight(short s10) {
        this.defaultrowheight.setRowHeight(s10);
    }

    public void setDimensions(int i10, short s10, int i11, short s11) {
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "Sheet.setDimensions");
            POILogger pOILogger = log;
            int i12 = POILogger.DEBUG;
            StringBuffer stringBuffer = new StringBuffer("firstrow");
            stringBuffer.append(i10);
            stringBuffer.append("firstcol");
            stringBuffer.append((int) s10);
            stringBuffer.append("lastrow");
            stringBuffer.append(i11);
            stringBuffer.append("lastcol");
            stringBuffer.append((int) s11);
            pOILogger.log(i12, stringBuffer.toString());
        }
        this._dimensions.setFirstCol(s10);
        this._dimensions.setFirstRow(i10);
        this._dimensions.setLastCol(s11);
        this._dimensions.setLastRow(i11);
        if (log.check(POILogger.DEBUG)) {
            log.log(POILogger.DEBUG, "Sheet.setDimensions exiting");
        }
    }

    public void setDisplayFormulas(boolean z10) {
        this.windowTwo.setDisplayFormulas(z10);
    }

    public void setDisplayGridlines(boolean z10) {
        this.windowTwo.setDisplayGridlines(z10);
    }

    public void setDisplayRowColHeadings(boolean z10) {
        this.windowTwo.setDisplayRowColHeadings(z10);
    }

    public void setGridsPrinted(boolean z10) {
        this.gridset.setGridset(!z10);
    }

    public void setLeftCol(short s10) {
        WindowTwoRecord windowTwoRecord = this.windowTwo;
        if (windowTwoRecord != null) {
            windowTwoRecord.setLeftCol(s10);
        }
    }

    public void setPrintGridlines(PrintGridlinesRecord printGridlinesRecord) {
        this.printGridlines = printGridlinesRecord;
    }

    public void setSCLRecord(SCLRecord sCLRecord) {
        int iFindFirstRecordLocBySid = findFirstRecordLocBySid(SCLRecord.sid);
        if (iFindFirstRecordLocBySid != -1) {
            this._records.set(iFindFirstRecordLocBySid, sCLRecord);
        } else {
            this._records.add(findFirstRecordLocBySid((short) 574) + 1, sCLRecord);
        }
    }

    public void setSelected(boolean z10) {
        this.windowTwo.setSelected(z10);
    }

    public void setSelection(SelectionRecord selectionRecord) {
        this._selection = selectionRecord;
    }

    public void setTopRow(short s10) {
        WindowTwoRecord windowTwoRecord = this.windowTwo;
        if (windowTwoRecord != null) {
            windowTwoRecord.setTopRow(s10);
        }
    }

    public void setUncalced(boolean z10) {
        this._isUncalced = z10;
    }

    public void updateFormulasAfterCellShift(FormulaShifter formulaShifter, int i10) {
        getRowsAggregate().updateFormulasAfterRowShift(formulaShifter, i10);
        if (this.condFormatting != null) {
            getConditionalFormattingTable().updateFormulasAfterCellShift(formulaShifter, i10);
        }
    }

    public void visitContainedRecords(RecordAggregate.RecordVisitor recordVisitor, int i10) {
        RecordAggregate.PositionTrackingVisitor positionTrackingVisitor = new RecordAggregate.PositionTrackingVisitor(recordVisitor, i10);
        boolean z10 = false;
        for (int i11 = 0; i11 < this._records.size(); i11++) {
            RecordBase recordBase = this._records.get(i11);
            if (recordBase instanceof RecordAggregate) {
                ((RecordAggregate) recordBase).visitContainedRecords(positionTrackingVisitor);
            } else {
                positionTrackingVisitor.visitRecord((Record) recordBase);
            }
            if ((recordBase instanceof BOFRecord) && !z10) {
                if (this._isUncalced) {
                    positionTrackingVisitor.visitRecord(new UncalcedRecord());
                }
                if (this._rowsAggregate != null) {
                    int sizeOfInitialSheetRecords = getSizeOfInitialSheetRecords(i11);
                    positionTrackingVisitor.visitRecord(this._rowsAggregate.createIndexRecord(positionTrackingVisitor.getPosition(), sizeOfInitialSheetRecords));
                }
                z10 = true;
            }
        }
    }
}
