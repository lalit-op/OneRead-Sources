package androidx.appcompat.widget.wps.fc.xls;

import androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.AreaEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemFuncPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NameXPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ref3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.record.FormulaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.FormulaRecordAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ObjectLinkRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesTextRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ValueRangeRecord;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFCell;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFChart;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFDataFormat;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFFormulaEvaluator;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFName;
import androidx.appcompat.widget.wps.ss.util.format.NumericFormatter;
import androidx.appcompat.widget.wps.thirdpart.achartengine.chart.ColumnBarChart;
import androidx.appcompat.widget.wps.thirdpart.achartengine.chart.PointStyle;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.CategorySeries;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYMultipleSeriesDataset;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYSeries;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.DefaultRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.SimpleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYMultipleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYSeriesRenderer;
import c3.a;
import c3.e;
import i2.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import m2.c;
import n2.b;
import n2.d;
import r2.f;

/* JADX INFO: loaded from: classes.dex */
public class ChartConverter {
    private static ChartConverter converter = new ChartConverter();
    private a chart;
    private Map<SeriesTextRecord, Record> chartSeriesText;
    double maxY;
    double minY;
    private InternalWorkbook workbook;

    private XYMultipleSeriesRenderer buildXYMultipleSeriesRenderer(c cVar, HSSFChart hSSFChart) {
        return buildXYMultipleSeriesRenderer(cVar, hSSFChart, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    private XYMultipleSeriesRenderer buildXYMultipleSeriesRenderer(c cVar, HSSFChart hSSFChart, PointStyle[] pointStyleArr) {
        int i10;
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = new XYMultipleSeriesRenderer();
        xYMultipleSeriesRenderer.setXTitleTextSize(16.0f);
        xYMultipleSeriesRenderer.setYTitleTextSize(16.0f);
        xYMultipleSeriesRenderer.setChartTitleTextSize(20.0f);
        xYMultipleSeriesRenderer.setLabelsTextSize(15.0f);
        xYMultipleSeriesRenderer.setLegendTextSize(15.0f);
        xYMultipleSeriesRenderer.setShowGridH(true);
        short chartType = getChartType(hSSFChart);
        if (chartType == 0 || chartType == 1) {
            i10 = 24;
        } else if (chartType == 2) {
            i10 = 32;
        } else if (chartType == 3) {
            i10 = 24;
        } else if (chartType != 4) {
            i10 = 0;
        } else {
            i10 = 32;
        }
        HSSFChart.HSSFSeries[] series = hSSFChart.getSeries();
        if (pointStyleArr == null || pointStyleArr.length <= 0) {
            for (int i11 = 0; i11 < series.length; i11++) {
                XYSeriesRenderer xYSeriesRenderer = new XYSeriesRenderer();
                xYSeriesRenderer.setColor(cVar.f14675a.g(i11 + 24, false));
                xYMultipleSeriesRenderer.addSeriesRenderer(xYSeriesRenderer);
            }
        } else {
            int length = 0;
            for (int i12 = 0; i12 < series.length; i12++) {
                XYSeriesRenderer xYSeriesRenderer2 = new XYSeriesRenderer();
                xYSeriesRenderer2.setPointStyle(pointStyleArr[length]);
                length = (length + 1) % pointStyleArr.length;
                xYSeriesRenderer2.setColor(cVar.f14675a.g(i12 + i10, false));
                xYMultipleSeriesRenderer.addSeriesRenderer(xYSeriesRenderer2);
            }
        }
        if (series.length > 0) {
            Ptg[] formulaOfLink = series[0].getDataCategoryLabels().getFormulaOfLink();
            if (formulaOfLink.length > 0) {
                Ptg ptg = formulaOfLink[0];
                if (ptg instanceof Area3DPtg) {
                    Area3DPtg area3DPtg = (Area3DPtg) ptg;
                    EvaluationWorkbook.ExternalSheet externalSheet = this.workbook.getExternalSheet(area3DPtg.getExternSheetIndex());
                    d dVarK = externalSheet == null ? cVar.f14675a.k(this.workbook.getSheetIndexFromExternSheetIndex(area3DPtg.getExternSheetIndex())) : cVar.f14675a.l(externalSheet.getSheetName());
                    if (area3DPtg.getFirstRow() == area3DPtg.getLastRow()) {
                        b bVarH = dVarK.h(area3DPtg.getFirstRow());
                        int firstColumn = area3DPtg.getFirstColumn();
                        int i13 = 1;
                        while (firstColumn <= area3DPtg.getLastColumn()) {
                            xYMultipleSeriesRenderer.addXTextLabel(i13, (bVarH == null || bVarH.e(firstColumn, true) == null) ? String.valueOf((firstColumn - area3DPtg.getFirstColumn()) + 1) : getFormatContents(dVarK, bVarH.e(firstColumn, true)));
                            firstColumn++;
                            i13++;
                        }
                    } else if (area3DPtg.getFirstColumn() == area3DPtg.getLastColumn()) {
                        int firstRow = area3DPtg.getFirstRow();
                        int i14 = 1;
                        while (firstRow <= area3DPtg.getLastRow()) {
                            b bVarH2 = dVarK.h(firstRow);
                            xYMultipleSeriesRenderer.addXTextLabel(i14, (bVarH2 == null || bVarH2.e(area3DPtg.getFirstColumn(), true) == null) ? String.valueOf((firstRow - area3DPtg.getFirstRow()) + 1) : getFormatContents(dVarK, bVarH2.e(area3DPtg.getFirstColumn(), true)));
                            firstRow++;
                            i14++;
                        }
                    }
                }
            }
        }
        for (SeriesTextRecord seriesTextRecord : this.chartSeriesText.keySet()) {
            Record record = this.chartSeriesText.get(seriesTextRecord);
            if (record instanceof ObjectLinkRecord) {
                short anchorId = ((ObjectLinkRecord) record).getAnchorId();
                if (anchorId == 1) {
                    xYMultipleSeriesRenderer.setChartTitle(seriesTextRecord.getText());
                } else if (anchorId == 2) {
                    xYMultipleSeriesRenderer.setYTitle(seriesTextRecord.getText());
                } else if (anchorId == 3) {
                    xYMultipleSeriesRenderer.setXTitle(seriesTextRecord.getText());
                }
            }
        }
        return xYMultipleSeriesRenderer;
    }

    private a convertToAChart(c cVar, HSSFChart hSSFChart) {
        XYMultipleSeriesDataset xYMultipleSeriesDataset;
        XYMultipleSeriesDataset xYMultipleSeriesDataset2;
        XYMultipleSeriesDataset xYMultipleSeriesDataset3;
        PointStyle[] pointStyleArr = {PointStyle.DIAMOND, PointStyle.SQUARE, PointStyle.TRIANGLE, PointStyle.X, PointStyle.CIRCLE};
        short chartType = getChartType(hSSFChart);
        if (chartType == 2) {
            XYMultipleSeriesRenderer xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer = buildXYMultipleSeriesRenderer(cVar, hSSFChart, pointStyleArr);
            if (xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer == null || (xYMultipleSeriesDataset = getXYMultipleSeriesDataset(cVar, hSSFChart, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer, (short) 2)) == null) {
                return null;
            }
            setChartSettings(xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer, xYMultipleSeriesDataset, hSSFChart);
            xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer.setYLabels(10);
            b3.a.a(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
            return new c3.b(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
        }
        if (chartType == 3) {
            DefaultRenderer defaultRendererBuildDefaultRenderer = buildDefaultRenderer(cVar, hSSFChart);
            if (defaultRendererBuildDefaultRenderer == null) {
                return null;
            }
            defaultRendererBuildDefaultRenderer.setZoomEnabled(true);
            CategorySeries categorySeriesBuildCategoryDataset = buildCategoryDataset(cVar, hSSFChart);
            if (categorySeriesBuildCategoryDataset == null) {
                return null;
            }
            if (categorySeriesBuildCategoryDataset.getItemCount() == defaultRendererBuildDefaultRenderer.getSeriesRendererCount()) {
                return new c3.c(categorySeriesBuildCategoryDataset, defaultRendererBuildDefaultRenderer);
            }
            throw new IllegalArgumentException("Dataset and renderer should be not null and the dataset number of items should be equal to the number of series renderers");
        }
        if (chartType != 4) {
            try {
                XYMultipleSeriesRenderer xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer2 = buildXYMultipleSeriesRenderer(cVar, hSSFChart);
                if (xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer2 == null || (xYMultipleSeriesDataset2 = getXYMultipleSeriesDataset(cVar, hSSFChart, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer2, (short) 1)) == null) {
                    return null;
                }
                setChartSettings(xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer2, xYMultipleSeriesDataset2, hSSFChart);
                ColumnBarChart.Type type = ColumnBarChart.Type.DEFAULT;
                b3.a.a(xYMultipleSeriesDataset2, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer2);
                return new ColumnBarChart(xYMultipleSeriesDataset2, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer2, type);
            } catch (Exception unused) {
                return null;
            }
        }
        XYMultipleSeriesRenderer xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3 = buildXYMultipleSeriesRenderer(cVar, hSSFChart, pointStyleArr);
        if (xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3 == null || (xYMultipleSeriesDataset3 = getXYMultipleSeriesDataset(cVar, hSSFChart, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3, (short) 4)) == null) {
            return null;
        }
        setChartSettings(xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3, xYMultipleSeriesDataset3, hSSFChart);
        for (int i10 = 0; i10 < xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3.getSeriesRendererCount(); i10++) {
            ((XYSeriesRenderer) xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3.getSeriesRendererAt(i10)).setFillPoints(true);
        }
        b3.a.a(xYMultipleSeriesDataset3, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3);
        return new e(xYMultipleSeriesDataset3, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer3);
    }

    private void dispose() {
        this.workbook = null;
        this.chart = null;
        this.chartSeriesText = null;
    }

    private ValueEval evaluate(c cVar, HSSFName hSSFName) {
        m2.a aVar;
        short s10;
        int i10 = cVar.f14676b;
        int i11 = cVar.f14677c;
        while (true) {
            if (i10 > i11) {
                aVar = null;
                break;
            }
            m2.b bVar = (m2.b) cVar.h(cVar.f14677c);
            int i12 = bVar.f14667b;
            if (i12 > 0) {
                s10 = (short) (i12 - 1);
            } else {
                int i13 = bVar.f14668c;
                s10 = i13 < HSSFCell.LAST_COLUMN_NUMBER ? (short) (i13 + 1) : (short) -1;
            }
            if (s10 >= 0) {
                aVar = new m2.a(cVar, i10, s10);
                break;
            }
            i10++;
        }
        if (aVar == null) {
            return null;
        }
        Ptg[] refersToFormulaDefinition = hSSFName.getRefersToFormulaDefinition();
        aVar.r(2, aVar.f14270i.getRow(), aVar.f14270i.getColumn(), aVar.f14270i.getXFIndex());
        FormulaRecordAggregate formulaRecordAggregate = (FormulaRecordAggregate) aVar.f14270i;
        FormulaRecord formulaRecord = formulaRecordAggregate.getFormulaRecord();
        formulaRecord.setOptions((short) 2);
        formulaRecord.setValue(0.0d);
        if (formulaRecordAggregate.getXFIndex() == 0) {
            formulaRecordAggregate.setXFIndex((short) 15);
        }
        formulaRecordAggregate.setParsedExpression(refersToFormulaDefinition);
        ValueEval valueEvalEvaluateFormulaValueEval = new HSSFFormulaEvaluator((m2.e) cVar.f14675a).evaluateFormulaValueEval(aVar);
        aVar.a();
        return valueEvalEvaluateFormulaValueEval;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r5 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return getFormatContents(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r5 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String getCategory(n2.d r4, androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area3DPtg r5, int r6) {
        /*
            r3 = this;
            int r0 = r5.getFirstColumn()
            int r1 = r5.getLastColumn()
            r2 = 1
            if (r0 != r1) goto L2b
            int r0 = r5.getFirstRow()
            int r0 = r0 + r6
            n2.b r0 = r4.h(r0)
            if (r0 == 0) goto L25
            int r5 = r5.getFirstColumn()
            n2.a r5 = r0.e(r5, r2)
            if (r5 == 0) goto L25
        L20:
            java.lang.String r4 = r3.getFormatContents(r4, r5)
            goto L4d
        L25:
            int r6 = r6 + r2
            java.lang.String r4 = java.lang.String.valueOf(r6)
            goto L4d
        L2b:
            int r0 = r5.getFirstRow()
            int r1 = r5.getLastRow()
            if (r0 != r1) goto L4b
            int r0 = r5.getFirstRow()
            n2.b r0 = r4.h(r0)
            if (r0 == 0) goto L25
            int r5 = r5.getFirstColumn()
            int r5 = r5 + r6
            n2.a r5 = r0.e(r5, r2)
            if (r5 == 0) goto L25
            goto L20
        L4b:
            java.lang.String r4 = ""
        L4d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.xls.ChartConverter.getCategory(n2.d, androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area3DPtg, int):java.lang.String");
    }

    private double getCellNumericValue(d dVar, n2.a aVar) {
        if (aVar != null && aVar.f14661b == 0) {
            return aVar.f();
        }
        return 0.0d;
    }

    private List<Double> getData(c cVar, Ptg[] ptgArr) {
        if (ptgArr == null || ptgArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Ptg ptg = ptgArr[0];
        if (ptg instanceof Area3DPtg) {
            Area3DPtg area3DPtg = (Area3DPtg) ptg;
            EvaluationWorkbook.ExternalSheet externalSheet = this.workbook.getExternalSheet(area3DPtg.getExternSheetIndex());
            d dVarK = externalSheet == null ? cVar.f14675a.k(this.workbook.getSheetIndexFromExternSheetIndex(area3DPtg.getExternSheetIndex())) : cVar.f14675a.l(externalSheet.getSheetName());
            if (area3DPtg.getFirstRow() == area3DPtg.getLastRow()) {
                b bVarH = dVarK.h(area3DPtg.getFirstRow());
                for (int firstColumn = area3DPtg.getFirstColumn(); firstColumn <= area3DPtg.getLastColumn(); firstColumn++) {
                    arrayList.add(Double.valueOf(bVarH != null ? getCellNumericValue(dVarK, bVarH.e(firstColumn, true)) : 0.0d));
                }
            } else if (area3DPtg.getFirstColumn() == area3DPtg.getLastColumn()) {
                for (int firstRow = area3DPtg.getFirstRow(); firstRow <= area3DPtg.getLastRow(); firstRow++) {
                    b bVarH2 = dVarK.h(firstRow);
                    arrayList.add(Double.valueOf(bVarH2 != null ? getCellNumericValue(dVarK, bVarH2.e(area3DPtg.getFirstColumn(), true)) : 0.0d));
                }
            }
        } else if (ptg instanceof MemFuncPtg) {
            for (Ptg ptg2 : ptgArr) {
                if (ptg2 instanceof Ref3DPtg) {
                    Ref3DPtg ref3DPtg = (Ref3DPtg) ptg2;
                    EvaluationWorkbook.ExternalSheet externalSheet2 = this.workbook.getExternalSheet(ref3DPtg.getExternSheetIndex());
                    d dVarK2 = externalSheet2 == null ? cVar.f14675a.k(this.workbook.getSheetIndexFromExternSheetIndex(ref3DPtg.getExternSheetIndex())) : cVar.f14675a.l(externalSheet2.getSheetName());
                    b bVarH3 = dVarK2.h(ref3DPtg.getRow());
                    arrayList.add(Double.valueOf(bVarH3 != null ? getCellNumericValue(dVarK2, bVarH3.e(ref3DPtg.getColumn(), true)) : 0.0d));
                }
            }
        } else if (ptg instanceof NameXPtg) {
            try {
                ValueEval valueEvalEvaluate = evaluate(cVar, ((m2.e) cVar.f14675a).p(((NameXPtg) ptg).getNameIndex()));
                if (valueEvalEvaluate instanceof AreaEval) {
                    AreaEval areaEval = (AreaEval) valueEvalEvaluate;
                    if (areaEval.getFirstRow() == areaEval.getLastRow()) {
                        for (int firstColumn2 = areaEval.getFirstColumn(); firstColumn2 <= areaEval.getLastColumn(); firstColumn2++) {
                            arrayList.add(Double.valueOf(((NumberEval) areaEval.getAbsoluteValue(areaEval.getFirstRow(), firstColumn2)).getNumberValue()));
                        }
                    } else if (areaEval.getFirstColumn() == areaEval.getLastColumn()) {
                        for (int firstRow2 = areaEval.getFirstRow(); firstRow2 <= areaEval.getLastRow(); firstRow2++) {
                            arrayList.add(Double.valueOf(((NumberEval) areaEval.getAbsoluteValue(firstRow2, areaEval.getFirstColumn())).getNumberValue()));
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                return null;
            }
        } else if (ptgArr.length > 0 && (ptg instanceof Ref3DPtg)) {
            Ref3DPtg ref3DPtg2 = (Ref3DPtg) ptg;
            EvaluationWorkbook.ExternalSheet externalSheet3 = this.workbook.getExternalSheet(ref3DPtg2.getExternSheetIndex());
            d dVarK3 = externalSheet3 == null ? cVar.f14675a.k(this.workbook.getSheetIndexFromExternSheetIndex(ref3DPtg2.getExternSheetIndex())) : cVar.f14675a.l(externalSheet3.getSheetName());
            b bVarH4 = dVarK3.h(ref3DPtg2.getRow());
            arrayList.add(Double.valueOf(bVarH4 != null ? getCellNumericValue(dVarK3, bVarH4.e(ref3DPtg2.getColumn(), true)) : 0.0d));
        }
        return arrayList;
    }

    private String getFormatContents(d dVar, n2.a aVar) {
        Object obj;
        r2.e eVarC = aVar.c();
        short s10 = aVar.f14661b;
        if (s10 != 0) {
            if (s10 == 1) {
                Object objI = dVar.f14675a.i(aVar.i());
                return objI instanceof k ? ((k) objI).getText() : (String) objI;
            }
            if (s10 != 4) {
                return "";
            }
            return String.valueOf((s10 != 4 || (obj = aVar.f14664f) == null) ? false : ((Boolean) obj).booleanValue());
        }
        InternalWorkbook internalWorkbook = this.workbook;
        if (eVarC.f15693a == null) {
            eVarC.f15693a = new f();
        }
        String formatCode = HSSFDataFormat.getFormatCode(internalWorkbook, eVarC.f15693a.f15697a);
        NumericFormatter numericFormatter = NumericFormatter.f2756b;
        numericFormatter.getClass();
        short sF = NumericFormatter.f(formatCode);
        return sF == 10 ? NumericFormatter.d(formatCode, aVar.d(dVar.f14675a.f14697b)) : numericFormatter.c(formatCode, aVar.f(), sF);
    }

    private XYMultipleSeriesDataset getXYMultipleSeriesDataset(c cVar, HSSFChart hSSFChart, XYMultipleSeriesRenderer xYMultipleSeriesRenderer, short s10) {
        List<Double> arrayList;
        int i10;
        XYMultipleSeriesDataset xYMultipleSeriesDataset = new XYMultipleSeriesDataset();
        HSSFChart.HSSFSeries[] series = hSSFChart.getSeries();
        SimpleSeriesRenderer[] seriesRenderers = xYMultipleSeriesRenderer.getSeriesRenderers();
        int length = series.length;
        int i11 = 0;
        while (i11 < length) {
            String seriesTitle = series[i11].getSeriesTitle() != null ? series[i11].getSeriesTitle() : "Series " + (i11 + 1);
            boolean z10 = true;
            if (s10 == 4) {
                arrayList = new ArrayList<>();
                Ptg[] formulaOfLink = series[i11].getDataCategoryLabels().getFormulaOfLink();
                if (formulaOfLink.length > 0) {
                    arrayList = getData(cVar, formulaOfLink);
                    int i12 = 0;
                    while (i12 < arrayList.size() - 1) {
                        double dDoubleValue = arrayList.get(i12).doubleValue();
                        i12++;
                        if (Math.abs(dDoubleValue - arrayList.get(i12).doubleValue()) < 9.999999717180685E-10d) {
                            z10 = false;
                            break;
                        }
                    }
                }
            } else {
                arrayList = null;
            }
            Ptg[] formulaOfLink2 = series[i11].getDataValues().getFormulaOfLink();
            if (formulaOfLink2.length <= 0) {
                xYMultipleSeriesRenderer.removeSeriesRenderer(seriesRenderers[i11]);
                hSSFChart.removeSeries(series[i11]);
            } else {
                List<Double> data = getData(cVar, formulaOfLink2);
                if (s10 != 4 || !z10) {
                    i10 = i11;
                    CategorySeries categorySeries = new CategorySeries(seriesTitle);
                    for (Double d : data) {
                        categorySeries.add(d.doubleValue());
                        this.minY = Math.min(d.doubleValue(), this.minY);
                        this.maxY = Math.max(d.doubleValue(), this.maxY);
                    }
                    xYMultipleSeriesDataset.addSeries(categorySeries.toXYSeries());
                } else if (arrayList != null && data != null && arrayList.size() == data.size()) {
                    XYSeries xYSeries = new XYSeries(seriesTitle);
                    int i13 = 0;
                    while (i13 < arrayList.size()) {
                        xYSeries.add(arrayList.get(i13).doubleValue(), data.get(i13).doubleValue());
                        this.minY = Math.min(data.get(i13).doubleValue(), this.minY);
                        this.maxY = Math.max(data.get(i13).doubleValue(), this.maxY);
                        i13++;
                        i11 = i11;
                    }
                    i10 = i11;
                    xYMultipleSeriesDataset.addSeries(xYSeries);
                }
                i11 = i10 + 1;
            }
            i10 = i11;
            i11 = i10 + 1;
        }
        return xYMultipleSeriesDataset;
    }

    public static ChartConverter instance() {
        return converter;
    }

    private void setChartSettings(XYMultipleSeriesRenderer xYMultipleSeriesRenderer, XYMultipleSeriesDataset xYMultipleSeriesDataset, HSSFChart hSSFChart) {
        double maxX;
        ValueRangeRecord valueRangeRecord;
        int iMax = -1;
        for (int i10 = 0; i10 < xYMultipleSeriesDataset.getSeriesCount(); i10++) {
            iMax = Math.max(iMax, xYMultipleSeriesDataset.getSeriesAt(i10).getItemCount());
        }
        List<ValueRangeRecord> valueRangeRecord2 = hSSFChart.getValueRangeRecord();
        int size = valueRangeRecord2.size();
        short chartType = getChartType(hSSFChart);
        if (size > 0) {
            if (chartType != 4) {
                xYMultipleSeriesRenderer.setXAxisMin(0.5d);
                xYMultipleSeriesRenderer.setXAxisMax(((double) iMax) + 0.5d);
                valueRangeRecord = valueRangeRecord2.get(0);
            } else {
                double minX = xYMultipleSeriesDataset.getSeriesAt(0).getMinX();
                double maxX2 = xYMultipleSeriesDataset.getSeriesAt(0).getMaxX();
                ValueRangeRecord valueRangeRecord3 = valueRangeRecord2.get(0);
                if (!valueRangeRecord3.isAutomaticMinimum()) {
                    minX = valueRangeRecord3.getMinimumAxisValue();
                }
                if (!valueRangeRecord3.isAutomaticMaximum()) {
                    maxX2 = valueRangeRecord3.getMaximumAxisValue();
                }
                xYMultipleSeriesRenderer.setXAxisMin(minX);
                xYMultipleSeriesRenderer.setXAxisMax(maxX2);
                valueRangeRecord = valueRangeRecord2.get(1);
            }
            ValueRangeRecord valueRangeRecord4 = valueRangeRecord;
            if (!valueRangeRecord4.isAutomaticMinimum()) {
                this.minY = valueRangeRecord4.getMinimumAxisValue();
            }
            if (!valueRangeRecord4.isAutomaticMaximum()) {
                this.maxY = valueRangeRecord4.getMaximumAxisValue();
            }
        } else {
            if (chartType != 4) {
                xYMultipleSeriesRenderer.setXAxisMin(0.5d);
                maxX = ((double) iMax) + 0.5d;
            } else {
                double minX2 = xYMultipleSeriesDataset.getSeriesAt(0).getMinX();
                maxX = xYMultipleSeriesDataset.getSeriesAt(0).getMaxX();
                xYMultipleSeriesRenderer.setXAxisMin(minX2);
            }
            xYMultipleSeriesRenderer.setXAxisMax(maxX);
        }
        xYMultipleSeriesRenderer.setYAxisMin(this.minY);
        xYMultipleSeriesRenderer.setYAxisMax(this.maxY);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    /* JADX WARN: Code duplicated, block: B:49:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:56:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    public CategorySeries buildCategoryDataset(d dVar, HSSFChart hSSFChart) {
        b bVarH;
        int firstColumn;
        double cellNumericValue;
        int firstRow;
        b bVarH2;
        double cellNumericValue2;
        new CategorySeries("");
        if (hSSFChart.getSeries().length > 0) {
            HSSFChart.HSSFSeries hSSFSeries = hSSFChart.getSeries()[0];
            CategorySeries categorySeries = hSSFSeries.getSeriesTitle() != null ? new CategorySeries(hSSFSeries.getSeriesTitle()) : new CategorySeries("");
            Ptg[] formulaOfLink = hSSFSeries.getDataCategoryLabels().getFormulaOfLink();
            Ptg[] formulaOfLink2 = hSSFSeries.getDataValues().getFormulaOfLink();
            if (formulaOfLink2.length > 0) {
                Ptg ptg = formulaOfLink2[0];
                if (ptg instanceof Area3DPtg) {
                    Area3DPtg area3DPtg = (Area3DPtg) ptg;
                    EvaluationWorkbook.ExternalSheet externalSheet = this.workbook.getExternalSheet(area3DPtg.getExternSheetIndex());
                    d dVarK = externalSheet == null ? dVar.f14675a.k(this.workbook.getSheetIndexFromExternSheetIndex(area3DPtg.getExternSheetIndex())) : dVar.f14675a.l(externalSheet.getSheetName());
                    if (formulaOfLink.length > 0) {
                        Ptg ptg2 = formulaOfLink[0];
                        if (ptg2 instanceof Area3DPtg) {
                            Area3DPtg area3DPtg2 = (Area3DPtg) ptg2;
                            if (area3DPtg.getFirstColumn() == area3DPtg.getLastColumn()) {
                                for (int firstRow2 = area3DPtg.getFirstRow(); firstRow2 <= area3DPtg.getLastRow(); firstRow2++) {
                                    String category = getCategory(dVarK, area3DPtg2, firstRow2 - area3DPtg.getFirstRow());
                                    b bVarH3 = dVarK.h(firstRow2);
                                    categorySeries.add(category, bVarH3 != null ? getCellNumericValue(dVarK, bVarH3.e(area3DPtg.getFirstColumn(), true)) : 0.0d);
                                }
                            } else if (area3DPtg.getFirstRow() == area3DPtg.getLastRow()) {
                                b bVarH4 = dVarK.h(area3DPtg.getFirstRow());
                                for (int firstColumn2 = area3DPtg.getFirstColumn(); firstColumn2 <= area3DPtg.getLastColumn(); firstColumn2++) {
                                    categorySeries.add(getCategory(dVarK, area3DPtg2, firstColumn2 - area3DPtg.getFirstColumn()), bVarH4 != null ? getCellNumericValue(dVarK, bVarH4.e(firstColumn2, true)) : 0.0d);
                                }
                            }
                        } else if (area3DPtg.getFirstColumn() == area3DPtg.getLastColumn()) {
                            for (firstRow = area3DPtg.getFirstRow(); firstRow <= area3DPtg.getLastRow(); firstRow++) {
                                bVarH2 = dVarK.h(firstRow);
                                if (bVarH2 != null) {
                                    cellNumericValue2 = getCellNumericValue(dVarK, bVarH2.e(area3DPtg.getFirstColumn(), true));
                                } else {
                                    cellNumericValue2 = 0.0d;
                                }
                                categorySeries.add(cellNumericValue2);
                            }
                        } else if (area3DPtg.getFirstRow() == area3DPtg.getLastRow()) {
                            bVarH = dVarK.h(area3DPtg.getFirstRow());
                            for (firstColumn = area3DPtg.getFirstColumn(); firstColumn <= area3DPtg.getLastColumn(); firstColumn++) {
                                if (bVarH != null) {
                                    cellNumericValue = getCellNumericValue(dVarK, bVarH.e(firstColumn, true));
                                } else {
                                    cellNumericValue = 0.0d;
                                }
                                categorySeries.add(cellNumericValue);
                            }
                        }
                    } else if (area3DPtg.getFirstColumn() == area3DPtg.getLastColumn()) {
                        while (firstRow <= area3DPtg.getLastRow()) {
                            bVarH2 = dVarK.h(firstRow);
                            if (bVarH2 != null) {
                                cellNumericValue2 = getCellNumericValue(dVarK, bVarH2.e(area3DPtg.getFirstColumn(), true));
                            } else {
                                cellNumericValue2 = 0.0d;
                            }
                            categorySeries.add(cellNumericValue2);
                        }
                    } else if (area3DPtg.getFirstRow() == area3DPtg.getLastRow()) {
                        bVarH = dVarK.h(area3DPtg.getFirstRow());
                        while (firstColumn <= area3DPtg.getLastColumn()) {
                            if (bVarH != null) {
                                cellNumericValue = getCellNumericValue(dVarK, bVarH.e(firstColumn, true));
                            } else {
                                cellNumericValue = 0.0d;
                            }
                            categorySeries.add(cellNumericValue);
                        }
                    }
                    return categorySeries;
                }
            }
        }
        return null;
    }

    public DefaultRenderer buildDefaultRenderer(d dVar, HSSFChart hSSFChart) {
        DefaultRenderer defaultRenderer = new DefaultRenderer();
        defaultRenderer.setLabelsTextSize(15.0f);
        defaultRenderer.setLegendTextSize(15.0f);
        defaultRenderer.setShowGridH(true);
        if (hSSFChart.getMarginColorFormat() != null) {
            defaultRenderer.setBackgroundColor(dVar.f14675a.g(hSSFChart.getMarginColorFormat().getForecolorIndex(), false));
        }
        HSSFChart.HSSFSeries[] series = hSSFChart.getSeries();
        if (series.length > 0) {
            Ptg[] formulaOfLink = series[0].getDataValues().getFormulaOfLink();
            if (formulaOfLink.length > 0) {
                Ptg ptg = formulaOfLink[0];
                if (ptg instanceof Area3DPtg) {
                    Area3DPtg area3DPtg = (Area3DPtg) ptg;
                    if (area3DPtg.getFirstColumn() == area3DPtg.getLastColumn()) {
                        for (int firstRow = area3DPtg.getFirstRow(); firstRow <= area3DPtg.getLastRow(); firstRow++) {
                            SimpleSeriesRenderer simpleSeriesRenderer = new SimpleSeriesRenderer();
                            simpleSeriesRenderer.setColor(dVar.f14675a.g((firstRow - area3DPtg.getFirstRow()) + 24, false));
                            defaultRenderer.addSeriesRenderer(simpleSeriesRenderer);
                        }
                    } else if (area3DPtg.getFirstRow() == area3DPtg.getLastRow()) {
                        for (int firstColumn = area3DPtg.getFirstColumn(); firstColumn <= area3DPtg.getLastColumn(); firstColumn++) {
                            SimpleSeriesRenderer simpleSeriesRenderer2 = new SimpleSeriesRenderer();
                            simpleSeriesRenderer2.setColor(dVar.f14675a.g((firstColumn - area3DPtg.getFirstColumn()) + 24, false));
                            defaultRenderer.addSeriesRenderer(simpleSeriesRenderer2);
                        }
                    }
                }
            }
        }
        for (SeriesTextRecord seriesTextRecord : this.chartSeriesText.keySet()) {
            Record record = this.chartSeriesText.get(seriesTextRecord);
            if ((record instanceof ObjectLinkRecord) && ((ObjectLinkRecord) record).getAnchorId() == 1) {
                defaultRenderer.setChartTitle(seriesTextRecord.getText());
            }
        }
        return defaultRenderer;
    }

    public a converter(c cVar, HSSFChart hSSFChart) {
        this.workbook = ((m2.e) cVar.f14675a).f14277n;
        this.minY = Double.MAX_VALUE;
        this.maxY = -1.7976931348623157E308d;
        this.chartSeriesText = hSSFChart.getSeriesText();
        a aVarConvertToAChart = convertToAChart(cVar, hSSFChart);
        dispose();
        return aVarConvertToAChart;
    }

    public a getAChart() {
        return this.chart;
    }

    public short getChartType(HSSFChart hSSFChart) {
        int iOrdinal = hSSFChart.getType().ordinal();
        if (iOrdinal == HSSFChart.HSSFChartType.Area.ordinal()) {
            return (short) 0;
        }
        if (iOrdinal == HSSFChart.HSSFChartType.Bar.ordinal()) {
            return (short) 1;
        }
        if (iOrdinal == HSSFChart.HSSFChartType.Line.ordinal()) {
            return (short) 2;
        }
        if (iOrdinal == HSSFChart.HSSFChartType.Pie.ordinal()) {
            return (short) 3;
        }
        return iOrdinal == HSSFChart.HSSFChartType.Scatter.ordinal() ? (short) 4 : (short) 10;
    }
}
