package m2;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalSheet;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.record.BlankRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.EscherAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.HyperlinkRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordBase;
import androidx.appcompat.widget.wps.fc.hssf.record.RowRecord;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFChart;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFPatriarch;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShape;
import androidx.appcompat.widget.wps.fc.hssf.util.ColumnInfo;
import androidx.appcompat.widget.wps.fc.hssf.util.HSSFPaneInformation;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Sheet;
import androidx.appcompat.widget.wps.fc.ss.util.HSSFCellRangeAddress;
import androidx.appcompat.widget.wps.fc.xls.ChartConverter;
import androidx.appcompat.widget.wps.fc.xls.SSReader;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.DefaultRenderer;
import c3.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w1.h;

/* JADX INFO: loaded from: classes.dex */
public final class c extends n2.d implements Sheet {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public InternalSheet f14271y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f14272z;

    public c(e eVar, InternalSheet internalSheet) {
        this.f14271y = internalSheet;
        this.f14675a = eVar;
        int numMergedRegions = internalSheet.getNumMergedRegions();
        for (int i10 = 0; i10 < numMergedRegions; i10++) {
            HSSFCellRangeAddress mergedRegionAt = internalSheet.getMergedRegionAt(i10);
            this.f14689p.add(new l2.a(mergedRegionAt.getFirstRow(), mergedRegionAt.getFirstColumn(), mergedRegionAt.getLastRow(), mergedRegionAt.getLastColumn()));
            this.f14689p.size();
        }
        HSSFPaneInformation paneInformation = internalSheet.getPaneInformation();
        if (paneInformation != null) {
            paneInformation.getHorizontalSplitTopRow();
            paneInformation.getVerticalSplitLeftColumn();
            paneInformation.isFreezePane();
        }
        List<ColumnInfo> columnInfo = internalSheet.getColumnInfo();
        if (columnInfo != null) {
            for (ColumnInfo columnInfo2 : columnInfo) {
                q2.a aVar = new q2.a(columnInfo2.getFirstCol(), columnInfo2.getLastCol(), (int) ((((double) columnInfo2.getColWidth()) / 256.0d) * 6.0d * ((double) x1.a.f18670f)), columnInfo2.getStyle(), columnInfo2.isHidden());
                if (this.f14690q == null) {
                    this.f14690q = new ArrayList();
                }
                this.f14690q.add(aVar);
            }
        }
    }

    public static void q(HSSFShape hSSFShape, w1.b bVar) {
        float rotation = hSSFShape.getRotation();
        if (hSSFShape.getFlipH()) {
            bVar.f17401e = true;
            rotation = -rotation;
        }
        if (hSSFShape.getFlipV()) {
            bVar.f17402f = true;
            rotation = -rotation;
        }
        if ((bVar instanceof h) && ((rotation == 45.0f || rotation == 135.0f || rotation == 225.0f) && !bVar.f17401e && !bVar.f17402f)) {
            rotation -= 90.0f;
        }
        bVar.f17403g = rotation;
    }

    @Override // n2.d
    public final void d() {
        super.d();
        InternalSheet internalSheet = this.f14271y;
        if (internalSheet != null) {
            internalSheet.dispose();
            this.f14271y = null;
        }
    }

    public final p1.b p(HSSFShape hSSFShape, g gVar) {
        if (hSSFShape == null) {
            return null;
        }
        if (hSSFShape.isGradientTile()) {
            return hSSFShape.getGradientTileBackground((e) this.f14675a, gVar);
        }
        if (hSSFShape.getFillType() != 3) {
            p1.b bVar = new p1.b();
            bVar.f15138c = (byte) 0;
            bVar.d = hSSFShape.getFillColor();
            return bVar;
        }
        byte[] bGPictureData = hSSFShape.getBGPictureData();
        if (bGPictureData == null) {
            return null;
        }
        u1.a aVar = new u1.a();
        aVar.f16387b = bGPictureData;
        int iD = gVar.c().g().d(aVar);
        p1.b bVar2 = new p1.b();
        bVar2.f15138c = (byte) 3;
        bVar2.f15139e = iD;
        return bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:203:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:204:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:212:0x0512  */
    /* JADX WARN: Code duplicated, block: B:213:0x0514  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0317, code lost:
    
        if (r18 == null) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03fb, code lost:
    
        if (r18 == null) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x05ea, code lost:
    
        if (r18 == null) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x05ec, code lost:
    
        r16.f14691r.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x05f2, code lost:
    
        r18.n(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x05f5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0259, code lost:
    
        if (r18 == null) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02a7, code lost:
    
        if (r18 == null) goto L233;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(androidx.appcompat.widget.wps.system.g r17, w1.f r18, androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShapeGroup r19, androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShape r20, androidx.appcompat.widget.wps.java.awt.Rectangle r21) {
        /*
            Method dump skipped, instruction units count: 1526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m2.c.r(androidx.appcompat.widget.wps.system.g, w1.f, androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShapeGroup, androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShape, androidx.appcompat.widget.wps.java.awt.Rectangle):void");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5 A[PHI: r2
  0x00c5: PHI (r2v19 m2.b) = (r2v16 m2.b), (r2v2 m2.b) binds: [B:41:0x00a2, B:37:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0117  */
    public final void s(SSReader sSReader) {
        b bVar;
        boolean z10;
        if (this.f14683j == 1 || this.f14272z) {
            return;
        }
        InternalSheet internalSheet = this.f14271y;
        while (true) {
            RowRecord nextRow = internalSheet.getNextRow();
            if (nextRow == null) {
                Iterator<CellValueRecordInterface> cellValueIterator = internalSheet.getCellValueIterator();
                b bVar2 = null;
                while (cellValueIterator.hasNext()) {
                    if (sSReader.isAborted()) {
                        throw new AbortReaderError("abort Reader");
                    }
                    CellValueRecordInterface next = cellValueIterator.next();
                    cellValueIterator.remove();
                    if (bVar2 == null || bVar2.d != next.getRow()) {
                        if (bVar2 != null) {
                            bVar2.f14671g.c((short) 1, Boolean.TRUE);
                        }
                        bVar2 = (b) h(next.getRow());
                        if (bVar2 == null) {
                            RowRecord rowRecord = new RowRecord(next.getRow());
                            n2.b bVarH = h(rowRecord.getRowNumber());
                            if (bVarH != null) {
                                bVar = (b) bVarH;
                            } else {
                                bVar = new b(this.f14675a, this, rowRecord);
                                a(bVar);
                            }
                        } else {
                            bVar = bVar2;
                        }
                    } else {
                        bVar = bVar2;
                    }
                    n2.a aVar = bVar.f14672h.get(Short.valueOf(next.getColumn()));
                    if (aVar != null) {
                    } else {
                        if (a.l(next) != 3) {
                            z10 = true;
                        } else {
                            n2.e eVar = bVar.f14666a.f14675a;
                            if (n2.e.n(eVar.f(next.getXFIndex())) || n2.e.n(eVar.f(bVar.f14669e)) || n2.e.n(eVar.f(bVar.f14666a.f(next.getColumn())))) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                        if (z10) {
                            a aVar2 = new a(bVar.f14666a, next);
                            short column = next.getColumn();
                            if (column < bVar.f14667b) {
                                bVar.f14667b = column;
                            } else if (column > bVar.f14668c) {
                                bVar.f14668c = column;
                            }
                            bVar.a(aVar2);
                        }
                    }
                }
                if (bVar2 != null) {
                    bVar2.f14671g.c((short) 1, Boolean.TRUE);
                }
                int size = this.f14689p.size();
                for (int i10 = 0; i10 < size; i10++) {
                    l2.a aVarG = g(i10);
                    int i11 = aVarG.f13711c;
                    int i12 = aVarG.f13709a;
                    if (i11 - i12 != 65535 && aVarG.d - aVarG.f13710b != 255) {
                        while (i12 <= aVarG.f13711c) {
                            n2.b bVarH2 = h(i12);
                            if (bVarH2 == null) {
                                b bVar3 = new b(this.f14675a, this, new RowRecord(i12));
                                bVar3.f14670f = 18.0f;
                                a(bVar3);
                                bVarH2 = bVar3;
                            }
                            for (int i13 = aVarG.f13710b; i13 <= aVarG.d; i13++) {
                                n2.a aVarE = bVarH2.e(i13, true);
                                if (aVarE == null) {
                                    BlankRecord blankRecord = new BlankRecord();
                                    blankRecord.setRow(i12);
                                    blankRecord.setColumn((short) i13);
                                    blankRecord.setXFIndex((short) bVarH2.f14669e);
                                    a aVar3 = new a(this, blankRecord);
                                    bVarH2.a(aVar3);
                                    aVarE = aVar3;
                                }
                                aVarE.f14665g.b((short) 1, Integer.valueOf(i10));
                            }
                            i12++;
                        }
                    }
                }
                try {
                    for (RecordBase recordBase : this.f14271y.getRecords()) {
                        if (recordBase instanceof HyperlinkRecord) {
                            HyperlinkRecord hyperlinkRecord = (HyperlinkRecord) recordBase;
                            t1.a aVar4 = new t1.a();
                            if (hyperlinkRecord.isFileLink()) {
                                aVar4.f16145a = 4;
                            } else if (hyperlinkRecord.isDocumentLink()) {
                                aVar4.f16145a = 2;
                            } else if (hyperlinkRecord.getAddress() == null || !hyperlinkRecord.getAddress().startsWith("mailto:")) {
                                aVar4.f16145a = 1;
                            } else {
                                aVar4.f16145a = 3;
                            }
                            aVar4.f16146b = hyperlinkRecord.getAddress();
                            hyperlinkRecord.getLabel();
                            n2.b bVarH3 = h(hyperlinkRecord.getFirstRow());
                            if (bVarH3 == null) {
                                b bVar4 = new b(this.f14675a, this, new RowRecord(hyperlinkRecord.getFirstRow()));
                                bVar4.f14670f = 18.0f;
                                this.f14688o.put(Integer.valueOf(hyperlinkRecord.getFirstRow()), bVar4);
                                bVarH3 = bVar4;
                            }
                            n2.a aVarE2 = bVarH3.e(hyperlinkRecord.getFirstColumn(), true);
                            if (aVarE2 == null) {
                                BlankRecord blankRecord2 = new BlankRecord();
                                blankRecord2.setRow(hyperlinkRecord.getFirstRow());
                                blankRecord2.setColumn((short) hyperlinkRecord.getFirstColumn());
                                blankRecord2.setXFIndex((short) bVarH3.f14669e);
                                a aVar5 = new a(this, blankRecord2);
                                bVarH3.a(aVar5);
                                aVarE2 = aVar5;
                            }
                            aVarE2.f14665g.b((short) 3, aVar4);
                        }
                    }
                } catch (Exception unused) {
                }
                this.f14272z = true;
                return;
            }
            if (sSReader.isAborted()) {
                throw new AbortReaderError("abort Reader");
            }
            n2.b bVarH4 = h(nextRow.getRowNumber());
            if (bVarH4 != null) {
            } else {
                if (nextRow.getFirstCol() == nextRow.getLastCol() && nextRow.getHeight() == 255) {
                    int xFIndex = nextRow.getXFIndex();
                    if (xFIndex > this.f14675a.f14701g.size()) {
                        xFIndex &= FunctionEval.FunctionID.EXTERNAL_FUNC;
                    }
                    i10 = n2.e.n(this.f14675a.f(xFIndex)) ? 1 : 0;
                }
                if (i10 != 0) {
                    a(new b(this.f14675a, this, nextRow));
                }
            }
        }
    }

    public final void t(g gVar) {
        HSSFPatriarch hSSFPatriarch;
        short s10 = this.f14683j;
        DefaultRenderer defaultRenderer = null;
        if (s10 == 0) {
            InternalSheet internalSheet = this.f14271y;
            InternalWorkbook internalWorkbook = ((e) this.f14675a).f14277n;
            internalWorkbook.findDrawingGroup();
            EscherAggregate escherAggregate = (internalWorkbook.getDrawingManager() == null || internalSheet.aggregateDrawingRecords(internalWorkbook.getDrawingManager(), false) == -1) ? null : (EscherAggregate) internalSheet.findFirstRecordBySid(EscherAggregate.sid);
            if (escherAggregate == null) {
                hSSFPatriarch = null;
            } else {
                hSSFPatriarch = new HSSFPatriarch(this, escherAggregate);
                escherAggregate.setPatriarch(hSSFPatriarch);
                escherAggregate.convertRecordsToUserModel((e) this.f14675a);
            }
            if (hSSFPatriarch != null) {
                for (HSSFShape hSSFShape : hSSFPatriarch.getChildren()) {
                    if (((e) this.f14675a).f14280q.isAborted()) {
                        throw new AbortReaderError("abort Reader");
                    }
                    r(gVar, null, null, hSSFShape, null);
                }
                hSSFPatriarch.dispose();
            }
            this.f14271y = null;
            return;
        }
        if (s10 == 1) {
            if (((e) this.f14675a).f14280q.isAborted()) {
                throw new AbortReaderError("abort Reader");
            }
            HSSFChart chart = this.f14271y.getChart();
            w1.a aVar = new w1.a();
            c3.a aVarConverter = ChartConverter.instance().converter(this, chart);
            if (aVarConverter != null) {
                if (aVarConverter instanceof f) {
                    defaultRenderer = ((f) aVarConverter).f4869e;
                } else if (aVarConverter instanceof c3.d) {
                    defaultRenderer = ((c3.d) aVarConverter).f4866e;
                }
                if (defaultRenderer != null && !chart.isNoBorder()) {
                    defaultRenderer.setChartFrame(chart.getLine());
                }
                aVar.f17397k = aVarConverter;
                this.f14691r.add(aVar);
            }
        }
    }
}
