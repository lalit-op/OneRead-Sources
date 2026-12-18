package androidx.appcompat.widget.wps.fc.xls.Reader.drawing;

import a.m;
import android.graphics.Color;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.system.g;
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
import c3.b;
import c3.d;
import c3.e;
import c3.f;
import com.google.ads.ADRequestList;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o2.c;

/* JADX INFO: loaded from: classes.dex */
public class ChartReader {
    private static final short AxisPosition_Bottom = 0;
    private static final short AxisPosition_Left = 1;
    private static final short AxisPosition_Right = 2;
    private static final short AxisPosition_Top = 3;
    private Element chart;
    private boolean hasMaxX;
    private boolean hasMaxY;
    private boolean hasMinX;
    private boolean hasMinY;
    private double maxX;
    private double maxY;
    private double minX;
    private double minY;
    private Map<String, Integer> schemeColor;
    private short type;
    private static final String[] themeIndex = {"accent1", "accent2", "accent3", "accent4", "accent5", "accent6"};
    private static final double[] tints = {-0.25d, 0.0d, 0.4d, 0.6d, 0.8d, -0.5d};
    private static ChartReader reader = new ChartReader();

    /* JADX WARN: Code duplicated, block: B:22:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:24:0x00da  */
    /* JADX WARN: Code duplicated, block: B:33:0x0118  */
    /* JADX WARN: Code duplicated, block: B:36:0x0120  */
    /* JADX WARN: Code duplicated, block: B:39:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x012c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0132  */
    /* JADX WARN: Code duplicated, block: B:43:0x013b  */
    /* JADX WARN: Code duplicated, block: B:44:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0140  */
    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    /* JADX WARN: Code duplicated, block: B:50:0x0153  */
    /* JADX WARN: Code duplicated, block: B:51:0x015b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0160  */
    private a buildAChart(Element element, float f10, byte b10) {
        XYMultipleSeriesRenderer xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer;
        XYMultipleSeriesDataset xYMultipleSeriesDataset;
        a columnBarChart;
        CategorySeries categorySeries;
        Element element2;
        List<c> title;
        String title2;
        float fMax;
        Element element3 = element.element("plotArea");
        PointStyle[] pointStyleArr = {PointStyle.DIAMOND, PointStyle.SQUARE, PointStyle.TRIANGLE, PointStyle.X, PointStyle.CIRCLE};
        getChartInfo(element3);
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = null;
        switch (this.type) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer = buildXYMultipleSeriesRenderer(element3, f10, b10);
                xYMultipleSeriesDataset = getXYMultipleSeriesDataset(this.chart, this.type, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
                ColumnBarChart.Type type = ColumnBarChart.Type.DEFAULT;
                b3.a.a(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
                columnBarChart = new ColumnBarChart(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer, type);
                xYMultipleSeriesRenderer = xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer;
                categorySeries = null;
                element2 = element.element("title");
                if (element2 != null) {
                    title = getTitle(element2);
                    title2 = "";
                    if (title != null || title.size() <= 0) {
                        fMax = 0.0f;
                    } else {
                        fMax = 0.0f;
                        for (int i10 = 0; i10 < title.size(); i10++) {
                            StringBuilder sbH = a.a.h(title2);
                            sbH.append(title.get(i10).f14950a);
                            title2 = sbH.toString();
                            if (title.get(i10).f14951b != null) {
                                fMax = Math.max(fMax, (int) title.get(i10).f14951b.f11737b);
                            }
                        }
                    }
                    xYMultipleSeriesRenderer.setShowChartTitle(true);
                    if (fMax == 0.0f) {
                        fMax = f10;
                    }
                    xYMultipleSeriesRenderer.setChartTitleTextSize(fMax);
                    if (title2.length() == 0) {
                        if (xYMultipleSeriesDataset != null) {
                            if (xYMultipleSeriesDataset.getSeriesCount() == 1) {
                                title2 = xYMultipleSeriesDataset.getSeriesAt(0).getTitle();
                            } else {
                                title2 = "Chart Title";
                            }
                        } else if (categorySeries != null) {
                            title2 = categorySeries.getTitle();
                        }
                    }
                    xYMultipleSeriesRenderer.setChartTitle(title2);
                } else {
                    xYMultipleSeriesRenderer.setShowChartTitle(false);
                }
                if (element.element("legend") != null) {
                    processLegend(element.element("legend"), xYMultipleSeriesRenderer, columnBarChart);
                } else {
                    xYMultipleSeriesRenderer.setShowLegend(false);
                }
                if (columnBarChart != null) {
                    columnBarChart.f4862a = this.schemeColor.get("tx1").intValue();
                }
                return columnBarChart;
            case 2:
                xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer = buildXYMultipleSeriesRenderer(element3, f10, b10);
                xYMultipleSeriesDataset = getXYMultipleSeriesDataset(this.chart, this.type, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer, pointStyleArr);
                xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer.setYLabels(10);
                b3.a.a(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
                columnBarChart = new b(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
                xYMultipleSeriesRenderer = xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer;
                categorySeries = null;
                element2 = element.element("title");
                if (element2 != null) {
                    title = getTitle(element2);
                    title2 = "";
                    if (title != null) {
                        fMax = 0.0f;
                    } else {
                        fMax = 0.0f;
                    }
                    xYMultipleSeriesRenderer.setShowChartTitle(true);
                    if (fMax == 0.0f) {
                        fMax = f10;
                    }
                    xYMultipleSeriesRenderer.setChartTitleTextSize(fMax);
                    if (title2.length() == 0) {
                        if (xYMultipleSeriesDataset != null) {
                            if (xYMultipleSeriesDataset.getSeriesCount() == 1) {
                                title2 = xYMultipleSeriesDataset.getSeriesAt(0).getTitle();
                            } else {
                                title2 = "Chart Title";
                            }
                        } else if (categorySeries != null) {
                            title2 = categorySeries.getTitle();
                        }
                    }
                    xYMultipleSeriesRenderer.setChartTitle(title2);
                } else {
                    xYMultipleSeriesRenderer.setShowChartTitle(false);
                }
                if (element.element("legend") != null) {
                    processLegend(element.element("legend"), xYMultipleSeriesRenderer, columnBarChart);
                } else {
                    xYMultipleSeriesRenderer.setShowLegend(false);
                }
                if (columnBarChart != null) {
                    columnBarChart.f4862a = this.schemeColor.get("tx1").intValue();
                }
                return columnBarChart;
            case 3:
                DefaultRenderer defaultRendererBuildDefaultRenderer = buildDefaultRenderer();
                defaultRendererBuildDefaultRenderer.setZoomEnabled(true);
                CategorySeries categorySeriesBuildCategoryDataset = buildCategoryDataset(this.chart, defaultRendererBuildDefaultRenderer);
                if (categorySeriesBuildCategoryDataset == null || categorySeriesBuildCategoryDataset.getItemCount() != defaultRendererBuildDefaultRenderer.getSeriesRendererCount()) {
                    throw new IllegalArgumentException("Dataset and renderer should be not null and the dataset number of items should be equal to the number of series renderers");
                }
                columnBarChart = new c3.c(categorySeriesBuildCategoryDataset, defaultRendererBuildDefaultRenderer);
                xYMultipleSeriesRenderer = defaultRendererBuildDefaultRenderer;
                categorySeries = categorySeriesBuildCategoryDataset;
                xYMultipleSeriesDataset = null;
                element2 = element.element("title");
                if (element2 != null) {
                    title = getTitle(element2);
                    title2 = "";
                    if (title != null) {
                        fMax = 0.0f;
                    } else {
                        fMax = 0.0f;
                    }
                    xYMultipleSeriesRenderer.setShowChartTitle(true);
                    if (fMax == 0.0f) {
                        fMax = f10;
                    }
                    xYMultipleSeriesRenderer.setChartTitleTextSize(fMax);
                    if (title2.length() == 0) {
                        if (xYMultipleSeriesDataset != null) {
                            if (xYMultipleSeriesDataset.getSeriesCount() == 1) {
                                title2 = xYMultipleSeriesDataset.getSeriesAt(0).getTitle();
                            } else {
                                title2 = "Chart Title";
                            }
                        } else if (categorySeries != null) {
                            title2 = categorySeries.getTitle();
                        }
                    }
                    xYMultipleSeriesRenderer.setChartTitle(title2);
                } else {
                    xYMultipleSeriesRenderer.setShowChartTitle(false);
                }
                if (element.element("legend") != null) {
                    processLegend(element.element("legend"), xYMultipleSeriesRenderer, columnBarChart);
                } else {
                    xYMultipleSeriesRenderer.setShowLegend(false);
                }
                if (columnBarChart != null) {
                    columnBarChart.f4862a = this.schemeColor.get("tx1").intValue();
                }
                return columnBarChart;
            case 4:
                xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer = buildXYMultipleSeriesRenderer(element3, f10, b10);
                xYMultipleSeriesDataset = getXYMultipleSeriesDataset(this.chart, this.type, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer, pointStyleArr);
                xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer.setXLabels(10);
                xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer.setYLabels(10);
                for (int i11 = 0; i11 < xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer.getSeriesRendererCount(); i11++) {
                    ((XYSeriesRenderer) xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer.getSeriesRendererAt(i11)).setFillPoints(true);
                }
                b3.a.a(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
                columnBarChart = new e(xYMultipleSeriesDataset, xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer);
                xYMultipleSeriesRenderer = xYMultipleSeriesRendererBuildXYMultipleSeriesRenderer;
                categorySeries = null;
                element2 = element.element("title");
                if (element2 != null) {
                    title = getTitle(element2);
                    title2 = "";
                    if (title != null) {
                        fMax = 0.0f;
                    } else {
                        fMax = 0.0f;
                    }
                    xYMultipleSeriesRenderer.setShowChartTitle(true);
                    if (fMax == 0.0f) {
                        fMax = f10;
                    }
                    xYMultipleSeriesRenderer.setChartTitleTextSize(fMax);
                    if (title2.length() == 0) {
                        if (xYMultipleSeriesDataset != null) {
                            if (xYMultipleSeriesDataset.getSeriesCount() == 1) {
                                title2 = xYMultipleSeriesDataset.getSeriesAt(0).getTitle();
                            } else {
                                title2 = "Chart Title";
                            }
                        } else if (categorySeries != null) {
                            title2 = categorySeries.getTitle();
                        }
                    }
                    xYMultipleSeriesRenderer.setChartTitle(title2);
                } else {
                    xYMultipleSeriesRenderer.setShowChartTitle(false);
                }
                if (element.element("legend") != null) {
                    processLegend(element.element("legend"), xYMultipleSeriesRenderer, columnBarChart);
                } else {
                    xYMultipleSeriesRenderer.setShowLegend(false);
                }
                if (columnBarChart != null) {
                    columnBarChart.f4862a = this.schemeColor.get("tx1").intValue();
                }
                return columnBarChart;
            default:
                categorySeries = null;
                xYMultipleSeriesDataset = null;
                columnBarChart = null;
                element2 = element.element("title");
                if (element2 != null) {
                    title = getTitle(element2);
                    title2 = "";
                    if (title != null) {
                        fMax = 0.0f;
                    } else {
                        fMax = 0.0f;
                    }
                    xYMultipleSeriesRenderer.setShowChartTitle(true);
                    if (fMax == 0.0f) {
                        fMax = f10;
                    }
                    xYMultipleSeriesRenderer.setChartTitleTextSize(fMax);
                    if (title2.length() == 0) {
                        if (xYMultipleSeriesDataset != null) {
                            if (xYMultipleSeriesDataset.getSeriesCount() == 1) {
                                title2 = xYMultipleSeriesDataset.getSeriesAt(0).getTitle();
                            } else {
                                title2 = "Chart Title";
                            }
                        } else if (categorySeries != null) {
                            title2 = categorySeries.getTitle();
                        }
                    }
                    xYMultipleSeriesRenderer.setChartTitle(title2);
                } else {
                    xYMultipleSeriesRenderer.setShowChartTitle(false);
                }
                if (element.element("legend") != null) {
                    processLegend(element.element("legend"), xYMultipleSeriesRenderer, columnBarChart);
                } else {
                    xYMultipleSeriesRenderer.setShowLegend(false);
                }
                if (columnBarChart != null) {
                    columnBarChart.f4862a = this.schemeColor.get("tx1").intValue();
                }
                return columnBarChart;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    private XYMultipleSeriesRenderer buildXYMultipleSeriesRenderer(Element element, float f10, byte b10) {
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = new XYMultipleSeriesRenderer();
        xYMultipleSeriesRenderer.setXTitleTextSize(f10);
        xYMultipleSeriesRenderer.setYTitleTextSize(f10);
        xYMultipleSeriesRenderer.setLabelsTextSize(f10);
        List listElements = element.elements("valAx");
        List listElements2 = element.elements("catAx");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < listElements.size(); i10++) {
            arrayList.add((Element) listElements.get(i10));
        }
        for (int i11 = 0; i11 < listElements2.size(); i11++) {
            arrayList.add((Element) listElements2.get(i11));
        }
        List<c> title = null;
        List<c> title2 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            Element element2 = ((Element) arrayList.get(i12)).element("axPos");
            if (element2 != null) {
                short axisPosition = getAxisPosition(element2);
                if (axisPosition == 0) {
                    title = getTitle(((Element) arrayList.get(i12)).element("title"));
                    if (((Element) arrayList.get(i12)).element("majorGridlines") == null || ((Element) arrayList.get(i12)).element("minorGridlines") != null) {
                        xYMultipleSeriesRenderer.setShowGridV(true);
                    }
                } else if (axisPosition == 1 || axisPosition == 2) {
                    title2 = getTitle(((Element) arrayList.get(i12)).element("title"));
                    if (((Element) arrayList.get(i12)).element("majorGridlines") != null || ((Element) arrayList.get(i12)).element("minorGridlines") != null) {
                        xYMultipleSeriesRenderer.setShowGridH(true);
                    }
                } else if (axisPosition == 3) {
                    title = getTitle(((Element) arrayList.get(i12)).element("title"));
                    if (((Element) arrayList.get(i12)).element("majorGridlines") == null) {
                        xYMultipleSeriesRenderer.setShowGridV(true);
                    } else {
                        xYMultipleSeriesRenderer.setShowGridV(true);
                    }
                }
                getMaxMinValue(((Element) arrayList.get(i12)).element("scaling"), axisPosition);
            }
        }
        if (title != null && title.size() > 0) {
            xYMultipleSeriesRenderer.setXTitle(title.get(0).f14950a);
        }
        if (title2 != null && title2.size() > 0) {
            xYMultipleSeriesRenderer.setYTitle(title2.get(0).f14950a);
        }
        xYMultipleSeriesRenderer.setLabelsColor(this.schemeColor.get("tx1").intValue());
        xYMultipleSeriesRenderer.setGridColor(this.schemeColor.get("tx1").intValue());
        xYMultipleSeriesRenderer.setAxesColor(this.schemeColor.get("tx1").intValue());
        return xYMultipleSeriesRenderer;
    }

    private void dispose() {
        this.schemeColor = null;
        this.chart = null;
    }

    private short getAxisPosition(Element element) {
        String strAttributeValue;
        if (element != null && (strAttributeValue = element.attributeValue("val")) != null) {
            if ("b".equalsIgnoreCase(strAttributeValue)) {
                return (short) 0;
            }
            if ("l".equalsIgnoreCase(strAttributeValue)) {
                return (short) 1;
            }
            if (ADRequestList.ORDER_R.equalsIgnoreCase(strAttributeValue)) {
                return (short) 2;
            }
            if ("t".equalsIgnoreCase(strAttributeValue)) {
                return (short) 3;
            }
        }
        return (short) 1;
    }

    private void getChartInfo(Element element) {
        short s10;
        String str = "barChart";
        short s11 = 1;
        if (element.element("barChart") == null) {
            str = "bar3DChart";
            if (element.element("bar3DChart") == null) {
                str = "pieChart";
                s11 = 3;
                if (element.element("pieChart") == null) {
                    str = "pie3DChart";
                    if (element.element("pie3DChart") == null) {
                        str = "ofPieChart";
                        if (element.element("ofPieChart") == null) {
                            str = "lineChart";
                            s11 = 2;
                            if (element.element("lineChart") == null) {
                                str = "line3DChart";
                                if (element.element("line3DChart") == null) {
                                    str = "scatterChart";
                                    s11 = 4;
                                    if (element.element("scatterChart") == null) {
                                        String str2 = "areaChart";
                                        short s12 = 0;
                                        if (element.element("areaChart") == null) {
                                            str2 = "area3DChart";
                                            if (element.element("area3DChart") == null) {
                                                if (element.element("stockChart") != null) {
                                                    this.chart = element.element("stockChart");
                                                    s10 = 5;
                                                } else {
                                                    str2 = "surfaceChart";
                                                    s12 = 6;
                                                    if (element.element("surfaceChart") == null) {
                                                        str2 = "surface3DChart";
                                                        if (element.element("surface3DChart") == null) {
                                                            if (element.element("doughnutChart") != null) {
                                                                this.chart = element.element("doughnutChart");
                                                                s10 = 7;
                                                            } else {
                                                                str = "bubbleChart";
                                                                if (element.element("bubbleChart") == null) {
                                                                    if (element.element("radarChart") == null) {
                                                                        return;
                                                                    }
                                                                    this.chart = element.element("radarChart");
                                                                    s10 = 9;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                this.type = s10;
                                                return;
                                            }
                                        }
                                        this.chart = element.element(str2);
                                        this.type = s12;
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        this.chart = element.element(str);
        this.type = s11;
    }

    private int getColor(Element element) {
        String strAttributeValue;
        if (element.element("srgbClr") != null) {
            strAttributeValue = element.element("srgbClr").attributeValue("val");
            if (strAttributeValue.length() > 6) {
                strAttributeValue = strAttributeValue.substring(strAttributeValue.length() - 6);
            }
        } else {
            if (element.element("schemeClr") != null) {
                Element element2 = element.element("schemeClr");
                int iIntValue = this.schemeColor.get(element2.attributeValue("val")).intValue();
                if (element2.element("lumMod") == null) {
                    return iIntValue;
                }
                double d = element2.element("lumOff") != null ? ((double) Integer.parseInt(element2.element("lumOff").attributeValue("val"))) / 100000.0d : (((double) Integer.parseInt(element2.element("lumMod").attributeValue("val"))) / 100000.0d) - 1.0d;
                return Color.rgb(a0.b.f(d, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
            if (element.element("sysClr") == null) {
                return -1;
            }
            strAttributeValue = element.element("sysClr").attributeValue("lastClr");
        }
        return Integer.parseInt(strAttributeValue, 16) | (-16777216);
    }

    private void getMaxMinValue(Element element, short s10) {
        if (s10 != 0) {
            if (s10 == 1 || s10 == 2) {
                if (element.element("max") != null) {
                    this.hasMaxY = true;
                    this.maxY = Double.parseDouble(element.element("max").attributeValue("val"));
                }
                if (element.element("min") != null) {
                    this.hasMinY = true;
                    this.minY = Double.parseDouble(element.element("min").attributeValue("val"));
                    return;
                }
                return;
            }
            if (s10 != 3) {
                return;
            }
        }
        if (element.element("max") != null) {
            this.hasMaxX = true;
            this.maxX = Double.parseDouble(element.element("max").attributeValue("val"));
        }
        if (element.element("min") != null) {
            this.hasMinX = true;
            this.minX = Double.parseDouble(element.element("min").attributeValue("val"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ee  */
    private Object getSeries(Element element, short s10) {
        String seriesTitle;
        Element element2;
        if (getSeriesTitle(element.element("tx")) != null) {
            seriesTitle = getSeriesTitle(element.element("tx"));
        } else {
            seriesTitle = "Series " + (Integer.parseInt(element.element("order").attributeValue("val")) + 1);
        }
        Element element3 = null;
        if (s10 == 4) {
            Element element4 = (element.element("xVal") == null || element.element("xVal").element("numRef") == null) ? null : element.element("xVal").element("numRef").element("numCache");
            if (element.element("yVal") == null) {
                element2 = null;
            } else if (element.element("yVal").element("numRef") != null) {
                element2 = element.element("yVal").element("numRef").element("numCache");
            } else if (element.element("yVal").element("numLit") != null) {
                element2 = element.element("yVal").element("numLit");
            } else {
                element2 = null;
            }
            if (element4 != null && element2 != null) {
                XYSeries xYSeries = new XYSeries(seriesTitle);
                Iterator it = element4.elements("pt").iterator();
                Iterator it2 = element2.elements("pt").iterator();
                while (it.hasNext() && it2.hasNext()) {
                    xYSeries.add(Double.parseDouble(((Element) it.next()).element("v").getText()), Double.parseDouble(((Element) it2.next()).element("v").getText()));
                }
                return xYSeries;
            }
            if (element2 != null) {
                CategorySeries categorySeries = new CategorySeries(seriesTitle);
                Iterator it3 = element2.elements("pt").iterator();
                while (it3.hasNext()) {
                    categorySeries.add(Double.parseDouble(((Element) it3.next()).element("v").getText()));
                }
                return categorySeries;
            }
        } else if (element.element("val") != null) {
            CategorySeries categorySeries2 = new CategorySeries(seriesTitle);
            if (element.element("val").element("numRef") != null) {
                element3 = element.element("val").element("numRef").element("numCache");
            } else if (element.element("val").element("numLit") != null) {
                element3 = element.element("val").element("numLit");
            }
            Iterator it4 = element3.elements("pt").iterator();
            while (it4.hasNext()) {
                categorySeries2.add(Double.parseDouble(((Element) it4.next()).element("v").getText()));
            }
            return categorySeries2;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r5.element("v") != null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String getSeriesTitle(androidx.appcompat.widget.wps.fc.dom4j.Element r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "strRef"
            androidx.appcompat.widget.wps.fc.dom4j.Element r2 = r5.element(r1)
            java.lang.String r3 = "v"
            if (r2 == 0) goto L2d
            androidx.appcompat.widget.wps.fc.dom4j.Element r5 = r5.element(r1)
            java.lang.String r1 = "strCache"
            androidx.appcompat.widget.wps.fc.dom4j.Element r5 = r5.element(r1)
            java.lang.String r1 = "pt"
            androidx.appcompat.widget.wps.fc.dom4j.Element r2 = r5.element(r1)
            if (r2 == 0) goto L34
            androidx.appcompat.widget.wps.fc.dom4j.Element r5 = r5.element(r1)
        L24:
            androidx.appcompat.widget.wps.fc.dom4j.Element r5 = r5.element(r3)
            java.lang.String r5 = r5.getText()
            return r5
        L2d:
            androidx.appcompat.widget.wps.fc.dom4j.Element r1 = r5.element(r3)
            if (r1 == 0) goto L34
            goto L24
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.xls.Reader.drawing.ChartReader.getSeriesTitle(androidx.appcompat.widget.wps.fc.dom4j.Element):java.lang.String");
    }

    private float getTextSize(Element element) {
        Element element2;
        Element element3;
        Element element4;
        String strAttributeValue;
        if (element == null || (element2 = element.element("p")) == null || (element3 = element2.element("pPr")) == null || (element4 = element3.element("defRPr")) == null || (strAttributeValue = element4.attributeValue("sz")) == null || strAttributeValue.length() <= 0) {
            return 12.0f;
        }
        return Integer.parseInt(strAttributeValue) / 100.0f;
    }

    private List<c> getTitle(Element element) {
        if (element == null || element.element("tx") == null || element.element("tx").element("rich") == null) {
            return null;
        }
        Element element2 = element.element("tx").element("rich");
        Element element3 = element2.element("bodyPr");
        short verticalByString = element3 != null ? DrawingReader.getVerticalByString(element3.attributeValue("anchor")) : (short) -1;
        Iterator it = element2.elements("p").iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            c textParagraph = DrawingReader.getTextParagraph((Element) it.next());
            if (textParagraph != null) {
                if (verticalByString > -1) {
                    textParagraph.f14952c.f15685b = verticalByString;
                }
                arrayList.add(textParagraph);
            }
        }
        return arrayList;
    }

    private XYMultipleSeriesDataset getXYMultipleSeriesDataset(Element element, short s10, XYMultipleSeriesRenderer xYMultipleSeriesRenderer) {
        return getXYMultipleSeriesDataset(element, s10, xYMultipleSeriesRenderer, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x0067 A[SYNTHETIC] */
    private XYMultipleSeriesDataset getXYMultipleSeriesDataset(Element element, short s10, XYMultipleSeriesRenderer xYMultipleSeriesRenderer, PointStyle[] pointStyleArr) {
        XYSeries xYSeries;
        XYMultipleSeriesDataset xYMultipleSeriesDataset = new XYMultipleSeriesDataset();
        List listElements = element.elements("ser");
        int size = listElements.size();
        for (int i10 = 0; i10 < size; i10++) {
            setSeriesRendererProp(xYMultipleSeriesRenderer, (Element) listElements.get(i10), pointStyleArr);
            Object series = getSeries((Element) listElements.get(i10), s10);
            if (series == null) {
                return null;
            }
            if (series instanceof CategorySeries) {
                xYSeries = ((CategorySeries) series).toXYSeries();
            } else {
                if (series instanceof XYSeries) {
                    xYSeries = (XYSeries) series;
                }
                if (!this.hasMaxY) {
                    this.maxY = Math.max(this.maxY, xYMultipleSeriesDataset.getSeriesAt(i10).getMaxY());
                }
                if (!this.hasMinY) {
                    this.minY = Math.min(this.minY, xYMultipleSeriesDataset.getSeriesAt(i10).getMinY());
                }
            }
            xYMultipleSeriesDataset.addSeries(xYSeries);
            if (!this.hasMaxY) {
                this.maxY = Math.max(this.maxY, xYMultipleSeriesDataset.getSeriesAt(i10).getMaxY());
            }
            if (!this.hasMinY) {
                this.minY = Math.min(this.minY, xYMultipleSeriesDataset.getSeriesAt(i10).getMinY());
            }
        }
        double dMin = 2.147483647E9d;
        double dMax = -2.147483648E9d;
        for (int i11 = 0; i11 < xYMultipleSeriesDataset.getSeriesCount(); i11++) {
            dMin = Math.min(dMin, xYMultipleSeriesDataset.getSeriesAt(i11).getMinX());
            dMax = Math.max(dMax, xYMultipleSeriesDataset.getSeriesAt(i11).getMaxX());
        }
        if (!this.hasMinX) {
            if (s10 != 4) {
                xYMultipleSeriesRenderer.setXAxisMin(0.5d);
            }
            if (this.hasMaxX) {
                xYMultipleSeriesRenderer.setXAxisMax(this.maxX);
            } else {
                if (s10 != 4) {
                    dMax += 0.5d;
                }
                xYMultipleSeriesRenderer.setXAxisMax(dMax);
            }
            if (Math.abs(this.minY - Double.MAX_VALUE) < 0.10000000149011612d) {
                this.minY = 0.0d;
            }
            if (Math.abs(this.maxY - Double.MIN_VALUE) < 0.10000000149011612d) {
                this.maxY = 0.0d;
            }
            xYMultipleSeriesRenderer.setYAxisMin(this.minY);
            xYMultipleSeriesRenderer.setYAxisMax(this.maxY);
            return xYMultipleSeriesDataset;
        }
        dMin = this.minX;
        xYMultipleSeriesRenderer.setXAxisMin(dMin);
        if (this.hasMaxX) {
            xYMultipleSeriesRenderer.setXAxisMax(this.maxX);
        } else {
            if (s10 != 4) {
                dMax += 0.5d;
            }
            xYMultipleSeriesRenderer.setXAxisMax(dMax);
        }
        if (Math.abs(this.minY - Double.MAX_VALUE) < 0.10000000149011612d) {
            this.minY = 0.0d;
        }
        if (Math.abs(this.maxY - Double.MIN_VALUE) < 0.10000000149011612d) {
            this.maxY = 0.0d;
        }
        xYMultipleSeriesRenderer.setYAxisMin(this.minY);
        xYMultipleSeriesRenderer.setYAxisMax(this.maxY);
        return xYMultipleSeriesDataset;
    }

    public static ChartReader instance() {
        return reader;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    private void processLegend(Element element, DefaultRenderer defaultRenderer, a aVar) {
        if (element == null || defaultRenderer == null) {
            return;
        }
        byte b10 = 1;
        defaultRenderer.setShowLegend(true);
        if (element.element("legendPos") != null) {
            String strAttributeValue = element.element("legendPos").attributeValue("val");
            if ("l".equalsIgnoreCase(strAttributeValue)) {
                b10 = 0;
            } else if (!"t".equalsIgnoreCase(strAttributeValue)) {
                if ("b".equalsIgnoreCase(strAttributeValue)) {
                    b10 = 3;
                } else {
                    b10 = 2;
                }
            }
        } else {
            b10 = 2;
        }
        aVar.f4863b = b10;
        float defaultFontSize = defaultRenderer.getDefaultFontSize();
        if (element.element("txPr") != null) {
            defaultFontSize = getTextSize(element.element("txPr"));
        }
        defaultRenderer.setLegendTextSize(defaultFontSize);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a9 A[PHI: r10
  0x00a9: PHI (r10v3 java.lang.String) = (r10v2 java.lang.String), (r10v1 java.lang.String) binds: [B:18:0x00a7, B:13:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b6  */
    private void setSeriesRendererProp(XYMultipleSeriesRenderer xYMultipleSeriesRenderer, Element element, PointStyle[] pointStyleArr) {
        Element element2;
        int i10 = Integer.parseInt(element.element("order").attributeValue("val"));
        XYSeriesRenderer xYSeriesRenderer = new XYSeriesRenderer();
        String[] strArr = themeIndex;
        int iIntValue = this.schemeColor.get(strArr[i10 % strArr.length]).intValue();
        double d = tints[i10 / strArr.length];
        xYSeriesRenderer.setColor(Color.rgb(a0.b.f(d, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
        int i11 = 1;
        if (pointStyleArr != null && pointStyleArr.length > 0) {
            xYSeriesRenderer.setPointStyle(pointStyleArr[i10 % (pointStyleArr.length - 1)]);
        }
        xYMultipleSeriesRenderer.addSeriesRenderer(xYSeriesRenderer);
        String str = "cat";
        if (element.element("cat") == null) {
            str = "xVal";
            if (element.element("xVal") == null || element.element("xVal").element("strRef") == null) {
                element2 = null;
            } else {
                element2 = element.element(str).element("strRef").element("strCache");
            }
        } else if (element.element("cat").element("numRef") != null) {
            element2 = element.element("cat").element("numRef").element("numCache");
        } else if (element.element("cat").element("strRef") != null) {
            element2 = element.element(str).element("strRef").element("strCache");
        } else {
            element2 = null;
        }
        if (element2 != null) {
            Iterator it = element2.elements("pt").iterator();
            while (it.hasNext()) {
                xYMultipleSeriesRenderer.addXTextLabel(i11, ((Element) it.next()).element("v").getText());
                i11++;
            }
        }
    }

    public CategorySeries buildCategoryDataset(Element element, DefaultRenderer defaultRenderer) {
        if (element.element("ser") == null) {
            return null;
        }
        new CategorySeries("");
        Element element2 = element.element("ser");
        CategorySeries categorySeries = element2.element("tx") != null ? new CategorySeries(getSeriesTitle(element2.element("tx"))) : new CategorySeries("");
        ArrayList arrayList = new ArrayList(10);
        if (element2.element("cat") != null) {
            Iterator it = element2.element("cat").element("strRef").element("strCache").elements("pt").iterator();
            while (it.hasNext()) {
                arrayList.add(((Element) it.next()).element("v").getText());
            }
        }
        ArrayList arrayList2 = new ArrayList(10);
        if (element2.element("val") != null) {
            Iterator it2 = element2.element("val").element("numRef").element("numCache").elements("pt").iterator();
            while (it2.hasNext()) {
                arrayList2.add(Double.valueOf(Double.parseDouble(((Element) it2.next()).element("v").getText())));
            }
        }
        int i10 = 0;
        if (arrayList.size() <= 0 || arrayList.size() != arrayList2.size()) {
            while (i10 < arrayList2.size()) {
                SimpleSeriesRenderer simpleSeriesRenderer = new SimpleSeriesRenderer();
                String[] strArr = themeIndex;
                int iIntValue = this.schemeColor.get(strArr[i10 % strArr.length]).intValue();
                double d = tints[i10 / strArr.length];
                simpleSeriesRenderer.setColor(Color.rgb(a0.b.f(d, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
                defaultRenderer.addSeriesRenderer(simpleSeriesRenderer);
                categorySeries.add(((Double) arrayList2.get(i10)).doubleValue());
                i10++;
            }
        } else {
            while (i10 < arrayList.size()) {
                SimpleSeriesRenderer simpleSeriesRenderer2 = new SimpleSeriesRenderer();
                String[] strArr2 = themeIndex;
                int iIntValue2 = this.schemeColor.get(strArr2[i10 % strArr2.length]).intValue();
                double d10 = tints[i10 / strArr2.length];
                simpleSeriesRenderer2.setColor(Color.rgb(a0.b.f(d10, Color.red(iIntValue2) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d10, Color.green(iIntValue2) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d10, Color.blue(iIntValue2) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
                defaultRenderer.addSeriesRenderer(simpleSeriesRenderer2);
                categorySeries.add((String) arrayList.get(i10), ((Double) arrayList2.get(i10)).doubleValue());
                i10++;
            }
        }
        return categorySeries;
    }

    public DefaultRenderer buildDefaultRenderer() {
        DefaultRenderer defaultRenderer = new DefaultRenderer();
        defaultRenderer.setShowGridH(true);
        defaultRenderer.setLabelsColor(this.schemeColor.get("tx1").intValue());
        defaultRenderer.setAxesColor(this.schemeColor.get("tx1").intValue());
        return defaultRenderer;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:20:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public a read(g gVar, ZipPackage zipPackage, PackagePart packagePart, Map<String, Integer> map, byte b10) throws IOException {
        p1.b bVar;
        r1.c cVar;
        r1.c cVarR;
        float textSize;
        a aVarBuildAChart;
        Element element;
        r1.c cVarR2;
        this.schemeColor = map;
        this.type = (short) 10;
        DefaultRenderer defaultRenderer = null;
        p1.b bVarN0 = null;
        this.chart = null;
        this.maxX = Double.MIN_VALUE;
        this.minX = Double.MAX_VALUE;
        this.maxY = Double.MIN_VALUE;
        this.minY = Double.MAX_VALUE;
        this.hasMaxX = false;
        this.hasMinX = false;
        this.hasMaxY = false;
        this.hasMinY = false;
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = packagePart.getInputStream();
        Document document = sAXReader.read(inputStream);
        inputStream.close();
        Element rootElement = document.getRootElement();
        Element element2 = rootElement.element("spPr");
        if (element2 != null) {
            if (element2.element("noFill") == null) {
                bVar = m.n0(gVar, zipPackage, packagePart, element2, map);
                if (bVar == null) {
                    bVar = new p1.b();
                    bVar.f15138c = (byte) 0;
                    bVar.d = -1;
                }
            } else {
                bVar = null;
            }
            if (element2.element("ln") != null) {
                cVarR = rb.a.r(gVar, zipPackage, packagePart, element2.element("ln"), map);
            } else {
                cVar = new r1.c();
                p1.b bVar2 = new p1.b();
                bVar2.f15138c = (byte) 0;
                bVar2.d = -9145228;
                cVar.f15682b = bVar2;
            }
            textSize = getTextSize(rootElement.element("txPr"));
            aVarBuildAChart = buildAChart(rootElement.element("chart"), textSize, b10);
            if (aVarBuildAChart instanceof f) {
                element = rootElement.element("chart").element("plotArea").element("spPr");
                if (element != null) {
                    bVarN0 = element.element("noFill") == null ? m.n0(gVar, zipPackage, packagePart, element, map) : null;
                    cVarR2 = rb.a.r(gVar, zipPackage, packagePart, element.element("ln"), map);
                } else {
                    cVarR2 = null;
                }
                XYMultipleSeriesRenderer xYMultipleSeriesRenderer = ((f) aVarBuildAChart).f4869e;
                xYMultipleSeriesRenderer.setSeriesBackgroundColor(bVarN0);
                xYMultipleSeriesRenderer.setSeriesFrame(cVarR2);
                defaultRenderer = xYMultipleSeriesRenderer;
            } else if (aVarBuildAChart instanceof d) {
                defaultRenderer = ((d) aVarBuildAChart).f4866e;
            }
            if (defaultRenderer != null) {
                defaultRenderer.setDefaultFontSize(textSize);
                defaultRenderer.setBackgroundAndFill(bVar);
                defaultRenderer.setChartFrame(cVarR);
            }
            dispose();
            return aVarBuildAChart;
        }
        bVar = new p1.b();
        bVar.f15138c = (byte) 0;
        bVar.d = -1;
        cVar = new r1.c();
        p1.b bVar3 = new p1.b();
        bVar3.f15138c = (byte) 0;
        bVar3.d = -9145228;
        cVar.f15682b = bVar3;
        cVar.f15680a = 1;
        cVarR = cVar;
        textSize = getTextSize(rootElement.element("txPr"));
        aVarBuildAChart = buildAChart(rootElement.element("chart"), textSize, b10);
        if (aVarBuildAChart instanceof f) {
            element = rootElement.element("chart").element("plotArea").element("spPr");
            if (element != null) {
                if (element.element("noFill") == null) {
                }
                cVarR2 = rb.a.r(gVar, zipPackage, packagePart, element.element("ln"), map);
            } else {
                cVarR2 = null;
            }
            XYMultipleSeriesRenderer xYMultipleSeriesRenderer2 = ((f) aVarBuildAChart).f4869e;
            xYMultipleSeriesRenderer2.setSeriesBackgroundColor(bVarN0);
            xYMultipleSeriesRenderer2.setSeriesFrame(cVarR2);
            defaultRenderer = xYMultipleSeriesRenderer2;
        } else if (aVarBuildAChart instanceof d) {
            defaultRenderer = ((d) aVarBuildAChart).f4866e;
        }
        if (defaultRenderer != null) {
            defaultRenderer.setDefaultFontSize(textSize);
            defaultRenderer.setBackgroundAndFill(bVar);
            defaultRenderer.setChartFrame(cVarR);
        }
        dispose();
        return aVarBuildAChart;
    }
}
