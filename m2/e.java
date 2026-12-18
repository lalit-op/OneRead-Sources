package m2;

import android.os.Message;
import androidx.appcompat.widget.wps.fc.hssf.OldExcelFormatException;
import androidx.appcompat.widget.wps.fc.hssf.formula.udf.UDFFinder;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalSheet;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.model.RecordStream;
import androidx.appcompat.widget.wps.fc.hssf.record.ExtendedFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.FontRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.LabelRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NameRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.PaletteRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFDataFormat;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFName;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DirectoryNode;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSFileSystem;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Sheet;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook;
import androidx.appcompat.widget.wps.fc.xls.SSReader;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.r;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import r2.f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n2.e implements Workbook {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f14275r = {"Workbook", "WORKBOOK"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public UDFFinder f14276m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public InternalWorkbook f14277n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<HSSFName> f14278o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14279p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public SSReader f14280q;

    public static class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f14281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map<Integer, n2.d> f14282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SSReader f14283c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g f14284e;

        public a(e eVar, Map<Integer, n2.d> map, int i10, SSReader sSReader) {
            this.f14281a = eVar;
            this.f14282b = map;
            this.d = i10;
            this.f14283c = sSReader;
            this.f14284e = sSReader.getControl();
        }

        public final void a() {
            Iterator<Integer> it = this.f14282b.keySet().iterator();
            while (it.hasNext()) {
                ((c) this.f14281a.k(it.next().intValue())).s(this.f14283c);
            }
            Iterator<Integer> it2 = this.f14282b.keySet().iterator();
            while (it2.hasNext()) {
                e eVar = this.f14281a;
                g gVar = this.f14284e;
                c cVar = (c) eVar.f14698c.get(Integer.valueOf(it2.next().intValue()));
                try {
                    if (cVar.j() != 2) {
                        cVar.t(gVar);
                        cVar.o((short) 2);
                    }
                } catch (Exception unused) {
                    cVar.o((short) 2);
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            r rVarC;
            int i10 = this.d;
            try {
                if (i10 >= 0) {
                    try {
                        SSReader sSReader = this.f14283c;
                        if (sSReader != null) {
                            sSReader.abortCurrentReading();
                            Thread.sleep(50L);
                            ((c) this.f14281a.k(i10)).s(this.f14283c);
                            a();
                        }
                    } catch (OutOfMemoryError e4) {
                        e = e4;
                        this.f14281a.o();
                        this.f14283c.dispose();
                        rVarC = this.f14283c.getControl().c();
                        rVarC.c().a(true, e);
                    } catch (Throwable th2) {
                        e = th2;
                        this.f14281a.o();
                        this.f14283c.dispose();
                        rVarC = this.f14283c.getControl().c();
                        rVarC.c().a(true, e);
                    }
                }
            } finally {
                this.f14281a = null;
                this.f14282b = null;
                this.f14283c = null;
                this.f14284e = null;
            }
        }
    }

    public e(FileInputStream fileInputStream, SSReader sSReader) {
        super(true);
        this.f14276m = UDFFinder.DEFAULT;
        this.f14280q = sSReader;
        DirectoryNode root = new POIFSFileSystem(fileInputStream).getRoot();
        List<Record> listCreateRecords = RecordFactory.createRecords(root.createDocumentInputStream(q(root)), sSReader);
        InternalWorkbook internalWorkbookCreateWorkbook = InternalWorkbook.createWorkbook(listCreateRecords, sSReader);
        this.f14277n = internalWorkbookCreateWorkbook;
        int numRecords = internalWorkbookCreateWorkbook.getNumRecords();
        int sSTUniqueStringSize = this.f14277n.getSSTUniqueStringSize();
        for (int i10 = 0; i10 < sSTUniqueStringSize; i10++) {
            this.f14702h.put(Integer.valueOf(i10), this.f14277n.getSSTString(i10));
        }
        for (int i11 = numRecords; i11 < listCreateRecords.size(); i11++) {
            Record record = listCreateRecords.get(i11);
            if (record.getSid() == 516) {
                ConcurrentHashMap concurrentHashMap = this.f14702h;
                concurrentHashMap.put(Integer.valueOf(concurrentHashMap.size()), ((LabelRecord) record).getValue());
            }
        }
        this.f14697b = this.f14277n.isUsing1904DateWindowing();
        PaletteRecord customPalette = this.f14277n.getCustomPalette();
        b(8, a0.b.r(0, 0, 0));
        byte[] color = customPalette.getColor(9);
        int i12 = 9;
        while (color != null) {
            int i13 = i12 + 1;
            b(i12, a0.b.q(color[0], color[1], color[2]));
            color = customPalette.getColor(i13);
            i12 = i13;
        }
        InternalWorkbook internalWorkbook = this.f14277n;
        int numberOfFontRecords = internalWorkbook.getNumberOfFontRecords();
        numberOfFontRecords = numberOfFontRecords <= 4 ? numberOfFontRecords - 1 : numberOfFontRecords;
        for (int i14 = 0; i14 <= numberOfFontRecords; i14++) {
            FontRecord fontRecordAt = internalWorkbook.getFontRecordAt(i14);
            h2.a aVar = new h2.a();
            aVar.f11736a = fontRecordAt.getFontName();
            aVar.f11737b = (short) (fontRecordAt.getFontHeight() / 20);
            short colorPaletteIndex = fontRecordAt.getColorPaletteIndex();
            aVar.f11739e = colorPaletteIndex == Short.MAX_VALUE ? (short) 8 : colorPaletteIndex;
            aVar.f11738c = fontRecordAt.isItalic();
            aVar.d = fontRecordAt.getBoldWeight() > 400;
            aVar.f11740f = (byte) fontRecordAt.getSuperSubScript();
            aVar.f11742h = fontRecordAt.isStruckout();
            aVar.f11741g = fontRecordAt.getUnderline();
            this.d.put(Integer.valueOf(i14), aVar);
        }
        short numExFormats = (short) internalWorkbook.getNumExFormats();
        short s10 = 0;
        while (s10 < numExFormats) {
            ExtendedFormatRecord exFormatAt = internalWorkbook.getExFormatAt(s10);
            if (exFormatAt != null) {
                r2.e eVar = new r2.e();
                short formatIndex = exFormatAt.getFormatIndex();
                if (eVar.f15693a == null) {
                    eVar.f15693a = new f();
                }
                eVar.f15693a.f15697a = formatIndex;
                String formatCode = HSSFDataFormat.getFormatCode(internalWorkbook, exFormatAt.getFormatIndex());
                if (eVar.f15693a == null) {
                    eVar.f15693a = new f();
                }
                eVar.f15693a.f15698b = formatCode;
                eVar.f15694b = exFormatAt.getFontIndex();
                exFormatAt.isHidden();
                exFormatAt.isLocked();
                eVar.m(exFormatAt.getWrapText());
                short alignment = exFormatAt.getAlignment();
                eVar.a();
                eVar.f15695c.f15684a = alignment;
                short verticalAlignment = exFormatAt.getVerticalAlignment();
                eVar.a();
                eVar.f15695c.f15685b = verticalAlignment;
                exFormatAt.getRotation();
                eVar.a();
                eVar.f15695c.getClass();
                short indent = exFormatAt.getIndent();
                eVar.a();
                eVar.f15695c.d = indent;
                short borderLeft = exFormatAt.getBorderLeft();
                eVar.b();
                eVar.d.f15690a.f15687a = borderLeft;
                short leftBorderPaletteIdx = exFormatAt.getLeftBorderPaletteIdx();
                leftBorderPaletteIdx = leftBorderPaletteIdx == 64 ? (short) 8 : leftBorderPaletteIdx;
                eVar.b();
                eVar.d.f15690a.f15688b = leftBorderPaletteIdx;
                short borderRight = exFormatAt.getBorderRight();
                eVar.b();
                eVar.d.f15692c.f15687a = borderRight;
                short rightBorderPaletteIdx = exFormatAt.getRightBorderPaletteIdx();
                rightBorderPaletteIdx = rightBorderPaletteIdx == 64 ? (short) 8 : rightBorderPaletteIdx;
                eVar.b();
                eVar.d.f15692c.f15688b = rightBorderPaletteIdx;
                short borderTop = exFormatAt.getBorderTop();
                eVar.b();
                eVar.d.f15691b.f15687a = borderTop;
                short topBorderPaletteIdx = exFormatAt.getTopBorderPaletteIdx();
                topBorderPaletteIdx = topBorderPaletteIdx == 64 ? (short) 8 : topBorderPaletteIdx;
                eVar.b();
                eVar.d.f15691b.f15688b = topBorderPaletteIdx;
                short borderBottom = exFormatAt.getBorderBottom();
                eVar.b();
                eVar.d.d.f15687a = borderBottom;
                short bottomBorderPaletteIdx = exFormatAt.getBottomBorderPaletteIdx();
                bottomBorderPaletteIdx = bottomBorderPaletteIdx == 64 ? (short) 8 : bottomBorderPaletteIdx;
                eVar.b();
                eVar.d.d.f15688b = bottomBorderPaletteIdx;
                g(exFormatAt.getFillBackground(), false);
                eVar.c();
                eVar.f15696e.getClass();
                short fillForeground = exFormatAt.getFillForeground();
                int iG = g(fillForeground == 64 ? (short) 9 : fillForeground, false);
                eVar.c();
                eVar.f15696e.d = iG;
                byte adtlFillPattern = (byte) (exFormatAt.getAdtlFillPattern() - 1);
                eVar.c();
                eVar.f15696e.f15138c = adtlFillPattern;
                this.f14701g.put(Integer.valueOf(s10), eVar);
                s10 = (short) (s10 + 1);
            }
        }
        RecordStream recordStream = new RecordStream(listCreateRecords, numRecords);
        int i15 = 0;
        while (recordStream.hasNext()) {
            InternalSheet internalSheetCreateSheet = InternalSheet.createSheet(recordStream, sSReader);
            c cVar = new c(this, internalSheetCreateSheet);
            cVar.f14686m = this.f14277n.getSheetName(i15);
            if (internalSheetCreateSheet.isChartSheet()) {
                cVar.f14683j = (short) 1;
            }
            this.f14698c.put(Integer.valueOf(i15), cVar);
            i15++;
        }
        listCreateRecords.clear();
        this.f14278o = new ArrayList<>(3);
        for (int i16 = 0; i16 < this.f14277n.getNumNames(); i16++) {
            NameRecord nameRecord = this.f14277n.getNameRecord(i16);
            this.f14278o.add(new HSSFName(this, nameRecord, this.f14277n.getNameCommentRecord(nameRecord)));
        }
        this.f14696a = new d(this, this);
        Message message = new Message();
        message.what = 0;
        message.obj = 0;
        this.f14696a.handleMessage(message);
    }

    public static String q(DirectoryNode directoryNode) {
        String[] strArr = f14275r;
        for (int i10 = 0; i10 < 2; i10++) {
            String str = strArr[i10];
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

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook
    public final int getNumberOfSheets() {
        return this.f14698c.size();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook
    public final Sheet getSheetAt(int i10) {
        if (i10 < 0 || i10 >= this.f14698c.size()) {
            return null;
        }
        return (c) this.f14698c.get(Integer.valueOf(i10));
    }

    @Override // n2.e
    public final int m(n2.d dVar) {
        for (int i10 = 0; i10 < this.f14698c.size(); i10++) {
            if (this.f14698c.get(Integer.valueOf(i10)) == dVar) {
                return i10;
            }
        }
        return -1;
    }

    public final void o() {
        if (this.f14696a != null) {
            Message message = new Message();
            message.what = 4;
            this.f14696a.handleMessage(message);
            this.f14696a = null;
        }
        ConcurrentHashMap concurrentHashMap = this.f14698c;
        if (concurrentHashMap != null) {
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                ((n2.d) it.next()).d();
            }
            this.f14698c.clear();
            this.f14698c = null;
        }
        ConcurrentHashMap concurrentHashMap2 = this.d;
        if (concurrentHashMap2 != null) {
            Iterator it2 = concurrentHashMap2.values().iterator();
            while (it2.hasNext()) {
                ((h2.a) it2.next()).f11736a = null;
            }
            this.d.clear();
            this.d = null;
        }
        ConcurrentHashMap concurrentHashMap3 = this.f14699e;
        if (concurrentHashMap3 != null) {
            concurrentHashMap3.clear();
            this.f14699e = null;
        }
        ConcurrentHashMap concurrentHashMap4 = this.f14700f;
        if (concurrentHashMap4 != null) {
            concurrentHashMap4.clear();
            this.f14700f = null;
        }
        ConcurrentHashMap concurrentHashMap5 = this.f14701g;
        if (concurrentHashMap5 != null) {
            for (r2.e eVar : concurrentHashMap5.values()) {
                eVar.f15693a = null;
                eVar.f15696e = null;
                r2.d dVar = eVar.d;
                if (dVar != null) {
                    if (dVar.f15690a != null) {
                        dVar.f15690a = null;
                    }
                    if (dVar.f15691b != null) {
                        dVar.f15691b = null;
                    }
                    if (dVar.f15692c != null) {
                        dVar.f15692c = null;
                    }
                    if (dVar.d != null) {
                        dVar.d = null;
                    }
                    eVar.d = null;
                }
                if (eVar.f15695c != null) {
                    eVar.f15695c = null;
                }
            }
            this.f14701g.clear();
            this.f14701g = null;
        }
        ConcurrentHashMap concurrentHashMap6 = this.f14702h;
        if (concurrentHashMap6 != null) {
            concurrentHashMap6.clear();
            this.f14702h = null;
        }
        ConcurrentHashMap concurrentHashMap7 = this.f14703i;
        if (concurrentHashMap7 != null) {
            concurrentHashMap7.clear();
            this.f14703i = null;
        }
        ConcurrentHashMap concurrentHashMap8 = this.f14704j;
        if (concurrentHashMap8 != null) {
            concurrentHashMap8.clear();
            this.f14704j = null;
        }
        this.f14277n = null;
        ArrayList<HSSFName> arrayList = this.f14278o;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<HSSFName> it3 = this.f14278o.iterator();
            while (it3.hasNext()) {
                it3.next().dispose();
            }
            this.f14278o.clear();
            this.f14278o = null;
        }
        this.f14276m = null;
        this.f14280q = null;
    }

    public final HSSFName p(int i10) {
        int size = this.f14278o.size();
        if (size < 1) {
            throw new IllegalStateException("There are no defined names in this workbook");
        }
        if (i10 >= 0 && i10 <= size) {
            return this.f14278o.get(i10);
        }
        StringBuilder sbI = a.a.i("Specified name index ", i10, " is outside the allowable range (0..");
        sbI.append(size - 1);
        sbI.append(").");
        throw new IllegalArgumentException(sbI.toString());
    }
}
