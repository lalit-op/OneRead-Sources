package androidx.appcompat.widget.wps.fc.hssf.record;

import androidx.appcompat.widget.wps.fc.hssf.record.chart.AreaFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AreaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AxisLineFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AxisOptionsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AxisParentRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AxisRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AxisUsedRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.BarRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.BeginRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.CatLabRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.CategorySeriesAxisRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartEndBlockRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartEndObjectRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartFRTInfoRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartStartBlockRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartStartObjectRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartTitleFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataLabelExtensionRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DefaultDataLabelTextPropertiesRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.EndRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.FontBasisRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.FontIndexRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.FrameRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.LegendRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.LineFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.LinkedDataRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.NumberFormatIndexRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ObjectLinkRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.PlotAreaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.PlotGrowthRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesLabelsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesListRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesTextRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesToChartGroupRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SheetPropertiesRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.TextRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.TickRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ValueRangeRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.pivottable.DataItemRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.pivottable.ExtendedPivotTableViewFieldsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.pivottable.PageItemRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.pivottable.StreamIDRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.pivottable.ViewDefinitionRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.pivottable.ViewFieldsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.pivottable.ViewSourceRecord;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.c;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RecordFactory {
    private static final Class<?>[] CONSTRUCTOR_ARGS = {RecordInputStream.class};
    private static final int NUM_RECORDS = 512;
    private static short[] _allKnownRecordSIDs;
    private static final Map<Integer, I_RecordCreator> _recordCreatorsById;
    private static final Class<? extends Record>[] recordClasses;

    public interface I_RecordCreator {
        Record create(RecordInputStream recordInputStream);

        Class<? extends Record> getRecordClass();
    }

    public static final class ReflectionConstructorRecordCreator implements I_RecordCreator {
        private final Constructor<? extends Record> _c;

        public ReflectionConstructorRecordCreator(Constructor<? extends Record> constructor) {
            this._c = constructor;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory.I_RecordCreator
        public Record create(RecordInputStream recordInputStream) {
            try {
                return this._c.newInstance(recordInputStream);
            } catch (IllegalAccessException e4) {
                throw new RuntimeException(e4);
            } catch (IllegalArgumentException e10) {
                throw new RuntimeException(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                throw new RecordFormatException("Unable to construct record instance", e12.getTargetException());
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory.I_RecordCreator
        public Class<? extends Record> getRecordClass() {
            return this._c.getDeclaringClass();
        }
    }

    public static final class ReflectionMethodRecordCreator implements I_RecordCreator {
        private final Method _m;

        public ReflectionMethodRecordCreator(Method method) {
            this._m = method;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory.I_RecordCreator
        public Record create(RecordInputStream recordInputStream) {
            try {
                return (Record) this._m.invoke(null, recordInputStream);
            } catch (IllegalAccessException e4) {
                throw new RuntimeException(e4);
            } catch (IllegalArgumentException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RecordFormatException("Unable to construct record instance", e11.getTargetException());
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory.I_RecordCreator
        public Class<? extends Record> getRecordClass() {
            return this._m.getDeclaringClass();
        }
    }

    static {
        Class<? extends Record>[] clsArr = {ArrayRecord.class, AutoFilterInfoRecord.class, BackupRecord.class, BlankRecord.class, BOFRecord.class, BookBoolRecord.class, BoolErrRecord.class, BottomMarginRecord.class, BoundSheetRecord.class, CalcCountRecord.class, CalcModeRecord.class, CFHeaderRecord.class, CFRuleRecord.class, ChartRecord.class, ChartTitleFormatRecord.class, CodepageRecord.class, ColumnInfoRecord.class, ContinueRecord.class, CountryRecord.class, CRNCountRecord.class, CRNRecord.class, DateWindow1904Record.class, DBCellRecord.class, DefaultColWidthRecord.class, DefaultRowHeightRecord.class, DeltaRecord.class, DimensionsRecord.class, DrawingGroupRecord.class, DrawingRecord.class, DrawingSelectionRecord.class, DSFRecord.class, DVALRecord.class, DVRecord.class, EOFRecord.class, ExtendedFormatRecord.class, ExternalNameRecord.class, ExternSheetRecord.class, ExtSSTRecord.class, FeatRecord.class, FeatHdrRecord.class, FilePassRecord.class, FileSharingRecord.class, FnGroupCountRecord.class, FontRecord.class, FooterRecord.class, FormatRecord.class, FormulaRecord.class, GridsetRecord.class, GutsRecord.class, HCenterRecord.class, HeaderRecord.class, HeaderFooterRecord.class, HideObjRecord.class, HorizontalPageBreakRecord.class, HyperlinkRecord.class, IndexRecord.class, InterfaceEndRecord.class, InterfaceHdrRecord.class, IterationRecord.class, LabelRecord.class, LabelSSTRecord.class, LeftMarginRecord.class, LegendRecord.class, MergeCellsRecord.class, MMSRecord.class, MulBlankRecord.class, MulRKRecord.class, NameRecord.class, NameCommentRecord.class, NoteRecord.class, NumberRecord.class, ObjectProtectRecord.class, ObjRecord.class, PaletteRecord.class, PaneRecord.class, PasswordRecord.class, PasswordRev4Record.class, PrecisionRecord.class, PrintGridlinesRecord.class, PrintHeadersRecord.class, PrintSetupRecord.class, ProtectionRev4Record.class, ProtectRecord.class, RecalcIdRecord.class, RefModeRecord.class, RefreshAllRecord.class, RightMarginRecord.class, RKRecord.class, RowRecord.class, SaveRecalcRecord.class, ScenarioProtectRecord.class, SelectionRecord.class, SeriesRecord.class, SeriesTextRecord.class, SharedFormulaRecord.class, SSTRecord.class, StringRecord.class, StyleRecord.class, SupBookRecord.class, TabIdRecord.class, TableRecord.class, TableStylesRecord.class, TextObjectRecord.class, TopMarginRecord.class, UncalcedRecord.class, UseSelFSRecord.class, UserSViewBegin.class, UserSViewEnd.class, ValueRangeRecord.class, VCenterRecord.class, VerticalPageBreakRecord.class, WindowOneRecord.class, WindowProtectRecord.class, WindowTwoRecord.class, WriteAccessRecord.class, WriteProtectRecord.class, WSBoolRecord.class, BeginRecord.class, ChartFRTInfoRecord.class, ChartStartBlockRecord.class, ChartEndBlockRecord.class, ChartStartObjectRecord.class, ChartEndObjectRecord.class, CatLabRecord.class, DataFormatRecord.class, EndRecord.class, LinkedDataRecord.class, SeriesToChartGroupRecord.class, AreaFormatRecord.class, AreaRecord.class, AxisLineFormatRecord.class, AxisOptionsRecord.class, AxisParentRecord.class, AxisRecord.class, AxisUsedRecord.class, BarRecord.class, CategorySeriesAxisRecord.class, DatRecord.class, DefaultDataLabelTextPropertiesRecord.class, FontBasisRecord.class, FontIndexRecord.class, FrameRecord.class, LineFormatRecord.class, NumberFormatIndexRecord.class, PlotAreaRecord.class, PlotGrowthRecord.class, SeriesLabelsRecord.class, SeriesListRecord.class, SheetPropertiesRecord.class, TickRecord.class, UnitsRecord.class, DataItemRecord.class, ExtendedPivotTableViewFieldsRecord.class, PageItemRecord.class, StreamIDRecord.class, ViewDefinitionRecord.class, ViewFieldsRecord.class, ViewSourceRecord.class, DataLabelExtensionRecord.class, TextRecord.class, ObjectLinkRecord.class};
        recordClasses = clsArr;
        _recordCreatorsById = recordsToMap(clsArr);
    }

    public static BlankRecord[] convertBlankRecords(MulBlankRecord mulBlankRecord) {
        BlankRecord[] blankRecordArr = new BlankRecord[mulBlankRecord.getNumColumns()];
        for (int i10 = 0; i10 < mulBlankRecord.getNumColumns(); i10++) {
            BlankRecord blankRecord = new BlankRecord();
            blankRecord.setColumn((short) (mulBlankRecord.getFirstColumn() + i10));
            blankRecord.setRow(mulBlankRecord.getRow());
            blankRecord.setXFIndex(mulBlankRecord.getXFAt(i10));
            blankRecordArr[i10] = blankRecord;
        }
        return blankRecordArr;
    }

    public static NumberRecord[] convertRKRecords(MulRKRecord mulRKRecord) {
        NumberRecord[] numberRecordArr = new NumberRecord[mulRKRecord.getNumColumns()];
        for (int i10 = 0; i10 < mulRKRecord.getNumColumns(); i10++) {
            NumberRecord numberRecord = new NumberRecord();
            numberRecord.setColumn((short) (mulRKRecord.getFirstColumn() + i10));
            numberRecord.setRow(mulRKRecord.getRow());
            numberRecord.setXFIndex(mulRKRecord.getXFAt(i10));
            numberRecord.setValue(mulRKRecord.getRKNumberAt(i10));
            numberRecordArr[i10] = numberRecord;
        }
        return numberRecordArr;
    }

    public static NumberRecord convertToNumberRecord(RKRecord rKRecord) {
        NumberRecord numberRecord = new NumberRecord();
        numberRecord.setColumn(rKRecord.getColumn());
        numberRecord.setRow(rKRecord.getRow());
        numberRecord.setXFIndex(rKRecord.getXFIndex());
        numberRecord.setValue(rKRecord.getRKNumber());
        return numberRecord;
    }

    public static Record[] createRecord(RecordInputStream recordInputStream) {
        Record recordCreateSingleRecord = createSingleRecord(recordInputStream);
        if (recordCreateSingleRecord instanceof DBCellRecord) {
            return new Record[]{null};
        }
        if (recordCreateSingleRecord instanceof RKRecord) {
            return new Record[]{convertToNumberRecord((RKRecord) recordCreateSingleRecord)};
        }
        return recordCreateSingleRecord instanceof MulRKRecord ? convertRKRecords((MulRKRecord) recordCreateSingleRecord) : new Record[]{recordCreateSingleRecord};
    }

    public static List<Record> createRecords(InputStream inputStream) {
        return createRecords(inputStream, null);
    }

    public static List<Record> createRecords(InputStream inputStream, c cVar) {
        ArrayList arrayList = new ArrayList(512);
        RecordFactoryInputStream recordFactoryInputStream = new RecordFactoryInputStream(inputStream, true);
        while (true) {
            Record recordNextRecord = recordFactoryInputStream.nextRecord();
            if (recordNextRecord == null) {
                recordFactoryInputStream.dispose();
                return arrayList;
            }
            if (cVar != null && cVar.isAborted()) {
                throw new AbortReaderError("abort Reader");
            }
            arrayList.add(recordNextRecord);
        }
    }

    public static Record createSingleRecord(RecordInputStream recordInputStream) {
        I_RecordCreator i_RecordCreator = _recordCreatorsById.get(Integer.valueOf(recordInputStream.getSid()));
        return i_RecordCreator == null ? new UnknownRecord(recordInputStream) : i_RecordCreator.create(recordInputStream);
    }

    public static short[] getAllKnownRecordSIDs() {
        if (_allKnownRecordSIDs == null) {
            Map<Integer, I_RecordCreator> map = _recordCreatorsById;
            short[] sArr = new short[map.size()];
            Iterator<Integer> it = map.keySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                sArr[i10] = it.next().shortValue();
                i10++;
            }
            Arrays.sort(sArr);
            _allKnownRecordSIDs = sArr;
        }
        return (short[]) _allKnownRecordSIDs.clone();
    }

    public static Class<? extends Record> getRecordClass(int i10) {
        I_RecordCreator i_RecordCreator = _recordCreatorsById.get(Integer.valueOf(i10));
        if (i_RecordCreator == null) {
            return null;
        }
        return i_RecordCreator.getRecordClass();
    }

    private static I_RecordCreator getRecordCreator(Class<? extends Record> cls) {
        try {
            try {
                return new ReflectionConstructorRecordCreator(cls.getConstructor(CONSTRUCTOR_ARGS));
            } catch (NoSuchMethodException unused) {
                return new ReflectionMethodRecordCreator(cls.getDeclaredMethod("create", CONSTRUCTOR_ARGS));
            }
        } catch (NoSuchMethodException unused2) {
            throw new RuntimeException("Failed to find constructor or create method for (" + cls.getName() + ").");
        }
    }

    private static Map<Integer, I_RecordCreator> recordsToMap(Class<? extends Record>[] clsArr) {
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet((clsArr.length * 3) / 2);
        for (Class<? extends Record> cls : clsArr) {
            if (!Record.class.isAssignableFrom(cls)) {
                throw new RuntimeException("Invalid record sub-class (" + cls.getName() + ")");
            }
            if (Modifier.isAbstract(cls.getModifiers())) {
                throw new RuntimeException("Invalid record class (" + cls.getName() + ") - must not be abstract");
            }
            if (!hashSet.add(cls)) {
                throw new RuntimeException("duplicate record class (" + cls.getName() + ")");
            }
            try {
                short s10 = cls.getField("sid").getShort(null);
                Integer numValueOf = Integer.valueOf(s10);
                if (map.containsKey(numValueOf)) {
                    throw new RuntimeException("duplicate record sid 0x" + Integer.toHexString(s10).toUpperCase() + " for classes (" + cls.getName() + ") and (" + ((I_RecordCreator) map.get(numValueOf)).getRecordClass().getName() + ")");
                }
                map.put(numValueOf, getRecordCreator(cls));
            } catch (Exception unused) {
                throw new RecordFormatException("Unable to determine record types");
            }
        }
        return map;
    }
}
