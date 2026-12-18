package androidx.appcompat.widget.wps.fc.ppt;

import a.m;
import android.graphics.Paint;
import androidx.appcompat.widget.wps.fc.hslf.HSLFSlideShow;
import androidx.appcompat.widget.wps.fc.hslf.model.AutoShape;
import androidx.appcompat.widget.wps.fc.hslf.model.Fill;
import androidx.appcompat.widget.wps.fc.hslf.model.HeadersFooters;
import androidx.appcompat.widget.wps.fc.hslf.model.Hyperlink;
import androidx.appcompat.widget.wps.fc.hslf.model.Line;
import androidx.appcompat.widget.wps.fc.hslf.model.Notes;
import androidx.appcompat.widget.wps.fc.hslf.model.Shape;
import androidx.appcompat.widget.wps.fc.hslf.model.ShapeGroup;
import androidx.appcompat.widget.wps.fc.hslf.model.Sheet;
import androidx.appcompat.widget.wps.fc.hslf.model.SimpleShape;
import androidx.appcompat.widget.wps.fc.hslf.model.Slide;
import androidx.appcompat.widget.wps.fc.hslf.model.SlideMaster;
import androidx.appcompat.widget.wps.fc.hslf.model.Table;
import androidx.appcompat.widget.wps.fc.hslf.model.TableCell;
import androidx.appcompat.widget.wps.fc.hslf.model.TextBox;
import androidx.appcompat.widget.wps.fc.hslf.model.TextShape;
import androidx.appcompat.widget.wps.fc.hslf.model.TitleMaster;
import androidx.appcompat.widget.wps.fc.hslf.record.BinaryTagDataBlob;
import androidx.appcompat.widget.wps.fc.hslf.record.ClientVisualElementContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.DocumentAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.OEPlaceholderAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.PositionDependentRecordContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.SlideAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.SlideProgBinaryTagContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.SlideProgTagsContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TextRulerAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeAnimateBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeColorBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeCommandBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeEffectBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeMotionBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeNodeAttributeContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeNodeContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeRotationBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeScaleBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeSetBehaviorContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.TimeVariant;
import androidx.appcompat.widget.wps.fc.hslf.record.VisualShapeAtom;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.RichTextRun;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.SlideShow;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AreaFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import androidx.appcompat.widget.wps.fc.ppt.bulletnumber.BulletNumberManage;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import androidx.appcompat.widget.wps.ss.util.format.NumericFormatter;
import androidx.appcompat.widget.wps.system.c;
import androidx.appcompat.widget.wps.system.g;
import c2.d;
import c2.f;
import i2.e;
import i2.h;
import i2.i;
import i2.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1.b;
import w1.l;
import w1.n;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class PPTReader extends c {
    public static final int DEFAULT_CELL_HEIGHT = 40;
    public static final int DEFAULT_CELL_WIDTH = 100;
    public static final int FIRST_READ_SLIDE_NUM = 2;
    public static final float POINT_PER_LINE_PER_FONTSIZE = 1.2f;
    private int currentReaderIndex;
    private String filePath;
    private boolean hasProcessedMasterDateTime;
    private boolean hasProcessedMasterFooter;
    private boolean hasProcessedMasterSlideNumber;
    private boolean isGetThumbnail;
    private int maxFontSize;
    private d model;
    private int number;
    private int offset;
    private HeadersFooters poiHeadersFooters;
    private SlideShow poiSlideShow;
    private Map<Integer, Integer> slideMasterIndexs;
    private boolean tableShape;
    private Map<Integer, Integer> titleMasterIndexs;

    public PPTReader(g gVar, String str) {
        this(gVar, str, false);
    }

    public PPTReader(g gVar, String str, boolean z10) {
        this.number = 1;
        this.filePath = str;
        this.control = gVar;
        this.isGetThumbnail = z10;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    private b converFill(f fVar, Fill fill) {
        int[] shaderColors;
        float[] shaderPositions;
        b bVar;
        Color fillbackColor;
        p1.c fVar2 = null;
        if (fill == null) {
            return null;
        }
        int fillType = fill.getFillType();
        if (fillType == 9) {
            return fVar.f4854h;
        }
        if (fillType == 0) {
            if (fill.getForegroundColor() == null) {
                return null;
            }
            bVar = new b();
            bVar.f15138c = (byte) 0;
            fillbackColor = fill.getForegroundColor();
        } else {
            if (fillType == 7 || fillType == 4 || fillType == 5 || fillType == 6) {
                int fillAngle = fill.getFillAngle();
                if (fillAngle == -135) {
                    fillAngle = 45;
                } else if (fillAngle == -90) {
                    fillAngle += 90;
                } else if (fillAngle == -45) {
                    fillAngle = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
                } else if (fillAngle == 0) {
                    fillAngle += 90;
                }
                int fillFocus = fill.getFillFocus();
                Color foregroundColor = fill.getForegroundColor();
                Color fillbackColor2 = fill.getFillbackColor();
                if (fill.isShaderPreset()) {
                    shaderColors = fill.getShaderColors();
                    shaderPositions = fill.getShaderPositions();
                } else {
                    shaderColors = null;
                    shaderPositions = null;
                }
                if (shaderColors == null) {
                    shaderColors = new int[2];
                    shaderColors[0] = foregroundColor == null ? -1 : foregroundColor.getRGB();
                    shaderColors[1] = fillbackColor2 != null ? fillbackColor2.getRGB() : -1;
                }
                if (shaderPositions == null) {
                    shaderPositions = new float[]{0.0f, 1.0f};
                }
                if (fillType == 7) {
                    fVar2 = new p1.d(fillAngle, shaderColors, shaderPositions);
                } else if (fillType == 4 || fillType == 5 || fillType == 6) {
                    fVar2 = new p1.f(fill.getRadialGradientPositionType(), shaderColors, shaderPositions);
                }
                if (fVar2 != null) {
                    fVar2.f15142e = fillFocus;
                }
                b bVar2 = new b();
                bVar2.f15138c = (byte) fillType;
                bVar2.f15140f = fVar2;
                return bVar2;
            }
            if (fillType == 2) {
                b bVar3 = new b();
                bVar3.f15138c = (byte) 2;
                PictureData pictureData = fill.getPictureData();
                if (pictureData == null) {
                    return bVar3;
                }
                bVar3.f15140f = new p1.g(this.control.c().g().i(this.control.c().g().b(pictureData)), 0, 1.0f, 1.0f);
                return bVar3;
            }
            if (fillType == 3) {
                PictureData pictureData2 = fill.getPictureData();
                if (pictureData2 == null) {
                    return null;
                }
                b bVar4 = new b();
                bVar4.f15138c = (byte) 3;
                bVar4.f15139e = this.control.c().g().b(pictureData2);
                return bVar4;
            }
            if (fillType != 1 || fill.getFillbackColor() == null) {
                return null;
            }
            bVar = new b();
            bVar.f15138c = (byte) 0;
            fillbackColor = fill.getFillbackColor();
        }
        bVar.d = converterColor(fillbackColor);
        return bVar;
    }

    private int converterColor(Color color) {
        return color.getRGB();
    }

    private int getBorderColor(Line line) {
        Color lineColor;
        if (line == null || (lineColor = line.getLineColor()) == null) {
            return -16777216;
        }
        return converterColor(lineColor);
    }

    private int getGroupShapeID(int i10, Map<Integer, List<Integer>> map) {
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            List<Integer> list = map.get(Integer.valueOf(iIntValue));
            if (list != null && list.contains(Integer.valueOf(i10))) {
                return iIntValue;
            }
        }
        return -1;
    }

    private int getParaIndex(f fVar, VisualShapeAtom visualShapeAtom) {
        ArrayList arrayList = fVar.f4851e;
        w1.g[] gVarArr = (w1.g[]) arrayList.toArray(new w1.g[arrayList.size()]);
        int length = gVarArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            w1.g gVar = gVarArr[i11];
            if ((gVar instanceof n) && gVar.c() == visualShapeAtom.getTargetElementID()) {
                k kVar = ((n) gVarArr[i11]).f17438l;
                long j10 = 0;
                while (true) {
                    i iVar = (i) kVar.b(j10);
                    if (iVar == null) {
                        return -2;
                    }
                    j10 = iVar.f12265b;
                    if (iVar.f12264a == visualShapeAtom.getData1() && (j10 == visualShapeAtom.getData2() || j10 == visualShapeAtom.getData2() - 1)) {
                        break;
                    }
                    i10++;
                }
                return i10;
            }
        }
        return -2;
    }

    private r1.c getShapeLine(SimpleShape simpleShape) {
        return getShapeLine(simpleShape, false);
    }

    private r1.c getShapeLine(SimpleShape simpleShape, boolean z10) {
        if (simpleShape == null || !simpleShape.hasLine()) {
            if (!z10) {
                return null;
            }
            r1.c cVar = new r1.c();
            b bVar = new b();
            bVar.d = -16777216;
            cVar.f15682b = bVar;
            return cVar;
        }
        int iRound = (int) Math.round(simpleShape.getLineWidth() * ((double) a.f18670f));
        boolean z11 = simpleShape.getLineDashing() > 0;
        Color lineColor = simpleShape.getLineColor();
        if (lineColor == null) {
            return null;
        }
        r1.c cVar2 = new r1.c();
        b bVar2 = new b();
        bVar2.d = converterColor(lineColor);
        cVar2.f15682b = bVar2;
        cVar2.f15683c = z11;
        cVar2.f15680a = iRound;
        return cVar2;
    }

    private boolean isTitleSlide(Slide slide) {
        int placeholderId;
        SlideAtom slideAtom = slide.getSlideRecord().getSlideAtom();
        int geometryType = (slideAtom == null || slideAtom.getSSlideLayoutAtom() == null) ? 0 : slideAtom.getSSlideLayoutAtom().getGeometryType();
        if (geometryType == 0) {
            return true;
        }
        if (geometryType != 16) {
            return false;
        }
        for (Shape shape : slide.getShapes()) {
            if (!(shape instanceof TextShape)) {
                return false;
            }
            OEPlaceholderAtom placeholderAtom = ((TextShape) shape).getPlaceholderAtom();
            if (placeholderAtom != null && (placeholderId = placeholderAtom.getPlaceholderId()) != 15 && placeholderId != 16 && placeholderId != -1) {
                return false;
            }
        }
        return true;
    }

    private List<a2.c> processAnimation(f fVar, TimeNodeContainer timeNodeContainer) {
        a2.c cVarProcessSingleAnimation;
        try {
            ArrayList arrayList = new ArrayList();
            Record[] childRecords = timeNodeContainer.getChildRecords();
            if (childRecords == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Record record : childRecords) {
                if (record instanceof TimeNodeContainer) {
                    arrayList2.add((TimeNodeContainer) record);
                }
            }
            if (arrayList2.size() > 1) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Record recordFindFirstOfType = ((TimeNodeContainer) it.next()).findFirstOfType(TimeNodeContainer.RECORD_ID);
                    if (recordFindFirstOfType != null && (cVarProcessSingleAnimation = processSingleAnimation(fVar, (TimeNodeContainer) recordFindFirstOfType)) != null) {
                        arrayList.add(cVarProcessSingleAnimation);
                    }
                }
            } else if (arrayList2.size() == 1) {
                TimeNodeContainer timeNodeContainer2 = (TimeNodeContainer) arrayList2.get(0);
                arrayList2.clear();
                for (Record record2 : timeNodeContainer2.getChildRecords()) {
                    if (record2 instanceof TimeNodeContainer) {
                        arrayList2.add((TimeNodeContainer) record2);
                    }
                }
                if (arrayList2.size() == 1) {
                    a2.c cVarProcessSingleAnimation2 = processSingleAnimation(fVar, (TimeNodeContainer) arrayList2.get(0));
                    if (cVarProcessSingleAnimation2 != null) {
                        arrayList.add(cVarProcessSingleAnimation2);
                    }
                } else if (arrayList2.size() > 1) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        a2.c cVarProcessSingleAnimation3 = processSingleAnimation(fVar, (TimeNodeContainer) it2.next());
                        if (cVarProcessSingleAnimation3 != null) {
                            arrayList.add(cVarProcessSingleAnimation3);
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    private n processCurrentSlideHeadersFooters(n nVar, String str) {
        k kVar;
        if (nVar == null || str == null || str.length() <= 0 || (kVar = nVar.f17438l) == null || kVar.f12265b - kVar.f12264a <= 0) {
            return null;
        }
        n nVar2 = new n();
        nVar2.d = nVar.d;
        nVar2.f17437k = nVar.f17437k;
        k kVar2 = new k();
        kVar2.f12264a = 0L;
        kVar2.f12265b = str.length();
        kVar2.f12266c = ((i2.b) nVar.f17438l.f12266c).clone();
        nVar2.f17438l = kVar2;
        i iVar = (i) nVar.f17438l.d.d(0);
        i iVar2 = new i();
        iVar2.f12264a = 0L;
        iVar2.f12265b = str.length();
        iVar2.f12266c = ((i2.b) iVar.f12266c).clone();
        kVar2.a(iVar2);
        h hVar = (h) iVar.b(0);
        String text = hVar.getText();
        if (text != null && text.contains("*")) {
            str = text.replace("*", str);
        }
        h hVar2 = new h(str);
        hVar2.f12264a = 0L;
        hVar2.f12265b = str.length();
        hVar2.f12266c = ((i2.b) hVar.f12266c).clone();
        iVar2.a(hVar2);
        return nVar2;
    }

    private void processGroupShape(f fVar) {
        HashMap map = fVar.f4856j;
        if (map == null) {
            return;
        }
        int iF = fVar.f();
        for (int i10 = 0; i10 < iF; i10++) {
            w1.g gVarE = fVar.e(i10);
            gVarE.g(getGroupShapeID(gVarE.c(), map));
        }
    }

    private void processNormalTextShape(n nVar, TextShape textShape, Rectangle rectangle, int i10, int i11) {
        int i12;
        String text = textShape.getText();
        if (text == null || text.trim().length() <= 0) {
            return;
        }
        k kVar = new k();
        nVar.f17438l = kVar;
        e eVar = kVar.f12266c;
        float f10 = rectangle.width;
        float f11 = a.f18673i;
        ((i2.b) eVar).e((short) 8192, (int) (f10 * f11));
        ((i2.b) eVar).e((short) 8193, (int) (rectangle.height * f11));
        ((i2.b) eVar).e((short) 8194, (int) (textShape.getMarginLeft() * 20.0f));
        ((i2.b) eVar).e((short) 8195, (int) (textShape.getMarginRight() * 20.0f));
        ((i2.b) eVar).e((short) 8196, (int) (textShape.getMarginTop() * 20.0f));
        ((i2.b) eVar).e((short) 8197, (int) (textShape.getMarginBottom() * 20.0f));
        int verticalAlignment = textShape.getVerticalAlignment();
        switch (verticalAlignment) {
            case 0:
            case 3:
            case 6:
            case 8:
            default:
                i12 = 0;
                break;
            case 1:
            case 4:
                i12 = 1;
                break;
            case 2:
            case 5:
            case 7:
            case 9:
                i12 = 2;
                break;
        }
        if (verticalAlignment == 3 || verticalAlignment == 8 || verticalAlignment == 4 || verticalAlignment == 5 || verticalAlignment == 9) {
            ((i2.b) eVar).e((short) 8201, 1);
        }
        ((i2.b) eVar).e((short) 8198, i12);
        this.offset = 0;
        kVar.f12264a = 0;
        int length = text.length();
        Hyperlink[] hyperlinks = textShape.getTextRun().getHyperlinks();
        int i13 = 0;
        if (textShape.getTextRun().getRunType() != 0) {
            for (int i14 = 0; i14 < length && !this.abortReader; i14++) {
                if (text.charAt(i14) == '\n') {
                    int i15 = i14 + 1;
                    if (i15 < length) {
                        processParagraph(kVar, textShape, text, hyperlinks, i13, i15, i11);
                        i13 = i15;
                    }
                }
            }
        }
        processParagraph(kVar, textShape, text, hyperlinks, i13, length, i11);
        kVar.f12265b = this.offset;
        BulletNumberManage.instance().clearData();
    }

    private void processNotes(f fVar, Notes notes) {
        TextShape textShape;
        OEPlaceholderAtom placeholderAtom;
        String text;
        if (notes != null) {
            String str = "";
            for (Shape shape : notes.getShapes()) {
                if (this.abortReader) {
                    break;
                }
                if (((shape instanceof AutoShape) || (shape instanceof TextBox)) && (placeholderAtom = (textShape = (TextShape) shape).getPlaceholderAtom()) != null && placeholderAtom.getPlaceholderId() == 12 && (text = textShape.getText()) != null && text.length() > 0) {
                    str = androidx.appcompat.widget.wps.fc.codec.a.h(str, text) + '\n';
                }
            }
            if (str.trim().length() > 0) {
                fVar.f4853g = new c2.e(str.trim(), 0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x027a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0285 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0287  */
    private void processParagraph(k kVar, TextShape textShape, String str, Hyperlink[] hyperlinkArr, int i10, int i11, int i12) {
        float f10;
        i2.b bVar;
        float f11;
        int spaceAfter;
        float f12;
        int i13;
        i2.b bVar2;
        RichTextRun richTextRun;
        boolean z10;
        int i14;
        int iB;
        String strSubstring;
        int i15;
        String strSubstring2;
        int iAddBulletNumber;
        int i16 = i10;
        int i17 = i11;
        i iVar = new i();
        iVar.f12264a = this.offset;
        e eVar = iVar.f12266c;
        RichTextRun richTextRunAt = textShape.getTextRun().getRichTextRunAt(i16);
        i2.b bVar3 = (i2.b) eVar;
        bVar3.e(DataFormatRecord.sid, richTextRunAt.getAlignment());
        int lineSpacing = richTextRunAt.getLineSpacing();
        if (lineSpacing >= 0) {
            if (lineSpacing == 0) {
                lineSpacing = 100;
            }
            bVar3.e(AreaFormatRecord.sid, 5);
            f10 = lineSpacing / 100.0f;
        } else {
            bVar3.e(AreaFormatRecord.sid, 4);
            f10 = (int) (((-lineSpacing) / 8) * 20.0f);
        }
        m.w0(eVar, f10);
        if (this.tableShape) {
            if (i16 == 0) {
                ((i2.b) iVar.f12266c).e((short) 4100, 0);
            }
            if (i17 == str.length()) {
                ((i2.b) iVar.f12266c).e((short) 4101, 0);
            }
        }
        int textOffset = (int) (richTextRunAt.getTextOffset() * 20.0f);
        int bulletOffset = (int) (richTextRunAt.getBulletOffset() * 20.0f);
        int indentLevel = richTextRunAt.getIndentLevel();
        TextRulerAtom textRuler = textShape.getTextRun().getTextRuler();
        if (textRuler != null) {
            int i18 = textRuler.getBulletOffsets()[indentLevel];
            if (i18 >= 0) {
                float f13 = i18;
                boolean z11 = a.f18666a;
                textOffset = (int) a.a.a(f13, 72.0f, 576.0f, 20.0f);
            }
            int i19 = textRuler.getTextOffsets()[indentLevel];
            if (i19 >= 0) {
                float f14 = i19;
                boolean z12 = a.f18666a;
                bulletOffset = (int) a.a.a(f14, 72.0f, 576.0f, 20.0f);
            }
        }
        int i20 = bulletOffset - textOffset;
        bVar3.e((short) 4104, i20);
        if (i20 < 0) {
            bVar3.e(UnitsRecord.sid, bulletOffset);
        } else {
            bVar3.e(UnitsRecord.sid, textOffset);
        }
        if (richTextRunAt.isBullet() && !"\n".equals(str.substring(i16, i17)) && (iAddBulletNumber = BulletNumberManage.instance().addBulletNumber(this.control, indentLevel, textShape.getTextRun().getNumberingType(i16), textShape.getTextRun().getNumberingStart(i16), richTextRunAt.getBulletChar())) >= 0) {
            bVar3.e((short) 4110, iAddBulletNumber);
        }
        int i21 = 1;
        boolean z13 = textShape.getTextRun().getRunType() == 0;
        while (i16 < i17 && !this.abortReader) {
            RichTextRun richTextRunAt2 = textShape.getTextRun().getRichTextRunAt(i16);
            if (richTextRunAt2 == null) {
                break;
            }
            int endIndex = richTextRunAt2.getEndIndex();
            int i22 = endIndex > i17 ? i17 : endIndex;
            if (hyperlinkArr != null) {
                int i23 = 0;
                while (true) {
                    if (i23 < hyperlinkArr.length) {
                        int startIndex = hyperlinkArr[i23].getStartIndex();
                        int endIndex2 = hyperlinkArr[i23].getEndIndex();
                        if (startIndex < i16 || startIndex > i22) {
                            i13 = i22;
                            bVar2 = bVar3;
                            richTextRun = richTextRunAt;
                            i14 = endIndex2;
                            if (i16 <= startIndex || i14 <= i16) {
                                i23++;
                                i21 = 1;
                                i22 = i13;
                                richTextRunAt = richTextRun;
                                bVar3 = bVar2;
                            } else {
                                iB = this.control.c().d().b(1, hyperlinkArr[i23].getAddress());
                                if (i13 <= i14) {
                                    strSubstring2 = str.substring(i16, i13);
                                    processRun(textShape, richTextRunAt2, iVar, strSubstring2, iB, i16, i13, z13);
                                    i16 = i13;
                                } else {
                                    strSubstring = str.substring(i16, i14);
                                    i15 = i14;
                                    processRun(textShape, richTextRunAt2, iVar, strSubstring, iB, i16, i15, z13);
                                    i16 = i14;
                                }
                            }
                        } else {
                            int iB2 = this.control.c().d().b(i21, hyperlinkArr[i23].getAddress());
                            i13 = i22;
                            bVar2 = bVar3;
                            processRun(textShape, richTextRunAt2, iVar, str.substring(i16, startIndex), -1, i16, startIndex, z13);
                            if (endIndex2 <= i13) {
                                strSubstring = str.substring(startIndex, endIndex2);
                                iB = iB2;
                                i16 = startIndex;
                                i15 = endIndex2;
                                richTextRun = richTextRunAt;
                                i14 = endIndex2;
                                processRun(textShape, richTextRunAt2, iVar, strSubstring, iB, i16, i15, z13);
                                i16 = i14;
                            } else {
                                richTextRun = richTextRunAt;
                                strSubstring2 = str.substring(startIndex, i13);
                                iB = iB2;
                                i16 = startIndex;
                                processRun(textShape, richTextRunAt2, iVar, strSubstring2, iB, i16, i13, z13);
                                i16 = i13;
                            }
                        }
                        z10 = true;
                    } else {
                        i13 = i22;
                        bVar2 = bVar3;
                        richTextRun = richTextRunAt;
                        z10 = false;
                    }
                    if (z10) {
                    }
                    i21 = 1;
                    i17 = i11;
                    richTextRunAt = richTextRun;
                    bVar3 = bVar2;
                }
            } else {
                i13 = i22;
                bVar2 = bVar3;
                richTextRun = richTextRunAt;
            }
            if (i12 == 7 || i12 == 9) {
                processRun(textShape, richTextRunAt2, iVar, str, -1, i16, i13, z13);
                i16 = i11;
            } else {
                processRun(textShape, richTextRunAt2, iVar, str.substring(i16, i13), -1, i16, i13, z13);
                i16 = i13;
            }
            i21 = 1;
            i17 = i11;
            richTextRunAt = richTextRun;
            bVar3 = bVar2;
        }
        i2.b bVar4 = bVar3;
        RichTextRun richTextRun2 = richTextRunAt;
        int spaceBefore = richTextRun2.getSpaceBefore();
        if (spaceBefore <= 0) {
            if (spaceBefore < 0) {
                f11 = (-spaceBefore) / 8;
            } else {
                bVar = bVar4;
            }
            spaceAfter = richTextRun2.getSpaceAfter();
            if (spaceAfter >= 0) {
                if (spaceAfter < 0) {
                    f12 = (-spaceAfter) / 8;
                }
                iVar.f12265b = this.offset;
                kVar.a(iVar);
            }
            f12 = (spaceAfter / 100.0f) * this.maxFontSize * 1.2f;
            bVar.e((short) 4101, (int) (f12 * 20.0f));
            iVar.f12265b = this.offset;
            kVar.a(iVar);
        }
        f11 = (spaceBefore / 100.0f) * this.maxFontSize * 1.2f;
        bVar = bVar4;
        bVar.e((short) 4100, (int) (f11 * 20.0f));
        spaceAfter = richTextRun2.getSpaceAfter();
        if (spaceAfter >= 0) {
            if (spaceAfter < 0) {
                f12 = (-spaceAfter) / 8;
            }
            iVar.f12265b = this.offset;
            kVar.a(iVar);
        }
        f12 = (spaceAfter / 100.0f) * this.maxFontSize * 1.2f;
        bVar.e((short) 4101, (int) (f12 * 20.0f));
        iVar.f12265b = this.offset;
        kVar.a(iVar);
    }

    private void processRun(TextShape textShape, RichTextRun richTextRun, i iVar, String str, int i10, int i11, int i12, boolean z10) {
        int i13;
        int length;
        int iA;
        int i14;
        Sheet sheet = textShape.getSheet();
        byte metaCharactersType = textShape.getMetaCharactersType();
        String strReplace = str.replace((char) 160, ' ');
        char c4 = '\n';
        if (z10) {
            int i15 = 0;
            int i16 = 0;
            while (i16 < strReplace.length()) {
                if (strReplace.charAt(i16) == c4) {
                    int i17 = i11 + i16;
                    i14 = i16;
                    processRun(textShape, richTextRun, iVar, strReplace.substring(i15, i16), i10, i11 + i15, i17, false);
                    processRun(textShape, richTextRun, iVar, String.valueOf((char) 11), i10, i17, i17 + 1, false);
                    i15 = i14 + 1;
                } else {
                    i14 = i16;
                }
                i16 = i14 + 1;
                c4 = '\n';
            }
            i13 = 0;
            if (i15 < strReplace.length()) {
                processRun(textShape, richTextRun, iVar, strReplace.substring(i15, strReplace.length()), i10, i11 + i15, strReplace.length() + i11, false);
                length = strReplace.length();
            } else {
                length = i15;
            }
        } else {
            i13 = 0;
            length = 0;
        }
        int i18 = i11 + length;
        this.maxFontSize = i13;
        if (i12 <= i18) {
            return;
        }
        if (strReplace.length() > i12) {
            strReplace = strReplace.substring(i18, i12);
        }
        if (strReplace.contains("*")) {
            if (metaCharactersType == 2 || metaCharactersType == 3 || metaCharactersType == 5) {
                NumericFormatter numericFormatter = NumericFormatter.f2756b;
                Date date = new Date(System.currentTimeMillis());
                numericFormatter.getClass();
                strReplace = strReplace.replace("*", NumericFormatter.d("yyyy/m/d", date));
            } else if (metaCharactersType == 4 && this.poiHeadersFooters.getFooterText() != null) {
                strReplace = this.poiHeadersFooters.getFooterText();
            }
        }
        h hVar = new h(strReplace);
        e eVar = hVar.f12266c;
        int fontSize = richTextRun.getFontSize();
        if (fontSize <= 0) {
            fontSize = 18;
        }
        i2.b bVar = (i2.b) eVar;
        bVar.e((short) 1, fontSize);
        setMaxFontSize(richTextRun.getFontSize());
        if (!"\n".equals(strReplace)) {
            if (richTextRun.getFontName() != null && (iA = h2.c.f().a(richTextRun.getFontName())) >= 0) {
                bVar.e((short) 2, iA);
            }
            m.r0(eVar, converterColor(richTextRun.getFontColor()));
            bVar.e((short) 4, richTextRun.isBold() ? 1 : 0);
            bVar.e((short) 5, richTextRun.isItalic() ? 1 : 0);
            if (richTextRun.isUnderlined()) {
                i13 = 1;
            }
            m.s0(eVar, i13);
            bVar.e((short) 6, richTextRun.isStrikethrough() ? 1 : 0);
            int superscript = richTextRun.getSuperscript();
            if (superscript != 0) {
                bVar.e((short) 10, superscript > 0 ? 1 : 2);
            }
            if (i10 >= 0) {
                int iH = sheet != null ? m.h(sheet.getColorScheme().getAccentAndHyperlinkColourRGB()) : -16776961;
                m.r0(eVar, iH);
                m.s0(eVar, 1);
                m.t0(eVar, iH);
                m.v0(eVar, i10);
            }
        }
        int i19 = this.offset;
        hVar.f12264a = i19;
        int length2 = strReplace.length() + i19;
        this.offset = length2;
        hVar.f12265b = length2;
        iVar.a(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0084 A[EDGE_INSN: B:24:0x0084->B:25:0x0085 BREAK  A[LOOP:0: B:19:0x0074->B:23:0x0081]] */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02c7, code lost:
    
        if (r18 == null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02c9, code lost:
    
        r17.c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02ce, code lost:
    
        r18.n(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018c, code lost:
    
        if (r18 == null) goto L145;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void processShape(c2.f r17, w1.f r18, androidx.appcompat.widget.wps.fc.hslf.model.Shape r19, int r20) {
        /*
            Method dump skipped, instruction units count: 1050
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.ppt.PPTReader.processShape(c2.f, w1.f, androidx.appcompat.widget.wps.fc.hslf.model.Shape, int):void");
    }

    private a2.c processSingleAnimation(f fVar, TimeNodeContainer timeNodeContainer) {
        byte b10;
        int i10;
        try {
            Record[] childRecords = ((TimeNodeAttributeContainer) timeNodeContainer.findFirstOfType(TimeNodeAttributeContainer.RECORD_ID)).getChildRecords();
            int length = childRecords.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    b10 = -1;
                    break;
                }
                Record record = childRecords[i11];
                if ((record instanceof TimeVariant) && ((TimeVariant) record).getAttributeType() == 11) {
                    int iIntValue = ((Integer) ((TimeVariant) record).getValue()).intValue();
                    b10 = 1;
                    if (iIntValue == 1) {
                        b10 = 0;
                        break;
                    }
                    if (iIntValue == 2) {
                        b10 = 2;
                        break;
                    }
                    if (iIntValue == 3) {
                        break;
                    }
                    return null;
                }
                i11++;
            }
            Record[] childRecords2 = ((TimeNodeContainer) timeNodeContainer.findFirstOfType(TimeNodeContainer.RECORD_ID)).getChildRecords();
            int length2 = childRecords2.length;
            while (i10 < length2) {
                Record record2 = childRecords2[i10];
                i10 = (record2.getRecordType() == TimeAnimateBehaviorContainer.RECORD_ID || record2.getRecordType() == TimeColorBehaviorContainer.RECORD_ID || record2.getRecordType() == TimeEffectBehaviorContainer.RECORD_ID || record2.getRecordType() == TimeMotionBehaviorContainer.RECORD_ID || record2.getRecordType() == TimeRotationBehaviorContainer.RECORD_ID || record2.getRecordType() == TimeScaleBehaviorContainer.RECORD_ID || record2.getRecordType() == TimeSetBehaviorContainer.RECORD_ID || record2.getRecordType() == TimeCommandBehaviorContainer.RECORD_ID) ? 0 : i10 + 1;
                VisualShapeAtom visualShapeAtom = (VisualShapeAtom) ((ClientVisualElementContainer) ((TimeBehaviorContainer) ((PositionDependentRecordContainer) record2).findFirstOfType(TimeBehaviorContainer.RECORD_ID)).findFirstOfType(ClientVisualElementContainer.RECORD_ID)).findFirstOfType(VisualShapeAtom.RECORD_ID);
                int targetElementType = visualShapeAtom.getTargetElementType();
                if (targetElementType == 0) {
                    visualShapeAtom.getTargetElementID();
                    return new a2.c(b10, -2, -2);
                }
                if (targetElementType == 2) {
                    int paraIndex = getParaIndex(fVar, visualShapeAtom);
                    visualShapeAtom.getTargetElementID();
                    return new a2.c(b10, paraIndex, paraIndex);
                }
                if (targetElementType != 6) {
                    break;
                }
                visualShapeAtom.getTargetElementID();
                return new a2.c(b10, -1, -1);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0102, code lost:
    
        if (r1.f17438l != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void processSlide(androidx.appcompat.widget.wps.fc.hslf.model.Slide r10) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.ppt.PPTReader.processSlide(androidx.appcompat.widget.wps.fc.hslf.model.Slide):void");
    }

    private void processSlideshow(f fVar, SlideProgTagsContainer slideProgTagsContainer) {
        Record recordFindFirstOfType;
        Record recordFindFirstOfType2;
        Record recordFindFirstOfType3;
        Record[] childRecords;
        List<a2.c> listProcessAnimation;
        if (slideProgTagsContainer == null) {
            return;
        }
        try {
            Record[] childRecords2 = slideProgTagsContainer.getChildRecords();
            if (childRecords2 == null || childRecords2.length < 1) {
                return;
            }
            Record record = childRecords2[0];
            if (!(record instanceof SlideProgBinaryTagContainer) || (recordFindFirstOfType = ((SlideProgBinaryTagContainer) record).findFirstOfType(BinaryTagDataBlob.RECORD_ID)) == null || (recordFindFirstOfType2 = ((BinaryTagDataBlob) recordFindFirstOfType).findFirstOfType(TimeNodeContainer.RECORD_ID)) == null || (recordFindFirstOfType3 = ((TimeNodeContainer) recordFindFirstOfType2).findFirstOfType(TimeNodeContainer.RECORD_ID)) == null || (childRecords = ((TimeNodeContainer) recordFindFirstOfType3).getChildRecords()) == null) {
                return;
            }
            for (Record record2 : childRecords) {
                if ((record2 instanceof TimeNodeContainer) && (listProcessAnimation = processAnimation(fVar, (TimeNodeContainer) record2)) != null) {
                    Iterator<a2.c> it = listProcessAnimation.iterator();
                    while (it.hasNext()) {
                        fVar.b(it.next());
                    }
                }
            }
        } catch (Exception e4) {
            this.control.c().c().a(false, e4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v0, types: [androidx.appcompat.widget.wps.fc.ppt.PPTReader, androidx.appcompat.widget.wps.system.c] */
    /* JADX WARN: Type inference failed for: r29v0, types: [c2.f] */
    /* JADX WARN: Type inference failed for: r31v0, types: [w1.f] */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.appcompat.widget.wps.fc.hslf.model.Shape, androidx.appcompat.widget.wps.fc.hslf.model.ShapeGroup] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.appcompat.widget.wps.fc.hslf.model.Table] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private void processTable(f fVar, Table table, w1.f fVar2, int i10) {
        int i11;
        int i12;
        int i13;
        Rectangle2D logicalAnchor2D;
        ?? r10 = table;
        Rectangle2D clientAnchor2D = r10.getClientAnchor2D(r10);
        Rectangle2D coordinates = table.getCoordinates();
        this.tableShape = true;
        int numberOfRows = table.getNumberOfRows();
        int numberOfColumns = table.getNumberOfColumns();
        w1.m mVar = new w1.m(numberOfRows, numberOfColumns);
        int i14 = 0;
        ?? r11 = r10;
        while (i14 < numberOfRows) {
            int i15 = 0;
            ?? r12 = r11;
            while (i15 < numberOfColumns) {
                if (this.abortReader) {
                    return;
                }
                TableCell cell = r12.getCell(i14, i15);
                if (cell == null || (logicalAnchor2D = cell.getLogicalAnchor2D()) == null) {
                    i11 = i15;
                    i12 = i14;
                    i13 = numberOfRows;
                } else {
                    double width = coordinates.getWidth() / clientAnchor2D.getWidth();
                    double height = coordinates.getHeight() / clientAnchor2D.getHeight();
                    double x = ((logicalAnchor2D.getX() - coordinates.getX()) / width) + clientAnchor2D.getX();
                    double y7 = ((logicalAnchor2D.getY() - coordinates.getY()) / height) + clientAnchor2D.getY();
                    double width2 = logicalAnchor2D.getWidth() / width;
                    double height2 = logicalAnchor2D.getHeight() / height;
                    androidx.appcompat.widget.wps.java.awt.a aVar = new androidx.appcompat.widget.wps.java.awt.a();
                    i11 = i15;
                    i12 = i14;
                    double d = a.f18670f;
                    aVar.f2536a = (float) (d * x);
                    aVar.f2537b = (float) (d * y7);
                    aVar.f2538c = (float) (d * width2);
                    aVar.d = (float) (height2 * d);
                    l lVar = new l();
                    lVar.f17426f = aVar;
                    lVar.f17422a = getShapeLine(cell.getBorderLeft(), true);
                    lVar.f17423b = getShapeLine(cell.getBorderRight(), true);
                    lVar.f17424c = getShapeLine(cell.getBorderTop(), true);
                    lVar.d = getShapeLine(cell.getBorderBottom(), true);
                    lVar.f17427g = converFill(fVar, cell.getFill());
                    String text = cell.getText();
                    if (text == null || text.trim().length() <= 0) {
                        i13 = numberOfRows;
                    } else {
                        n nVar = new n();
                        i13 = numberOfRows;
                        processTextShape(nVar, cell, new Rectangle((int) aVar.f2536a, (int) aVar.f2537b, (int) aVar.f2538c, (int) aVar.d), i10, -1);
                        if (nVar.f17438l != null) {
                            processGrpRotation(cell, nVar);
                            lVar.f17425e = nVar;
                        }
                    }
                    mVar.f17428k[(i12 * numberOfColumns) + i11] = lVar;
                }
                i15 = i11 + 1;
                r12 = table;
                i14 = i12;
                numberOfRows = i13;
                coordinates = coordinates;
            }
            i14++;
            r11 = table;
            numberOfRows = numberOfRows;
        }
        for (Line line : table.getTableBorders()) {
            r1.c shapeLine = getShapeLine(line, true);
            if (shapeLine != null) {
                Rectangle2D logicalAnchor2D2 = line.getLogicalAnchor2D();
                if (logicalAnchor2D2 == null) {
                    return;
                }
                Rectangle rectangle = new Rectangle();
                double x6 = logicalAnchor2D2.getX();
                double d10 = a.f18670f;
                rectangle.x = (int) (x6 * d10);
                rectangle.f2535y = (int) (logicalAnchor2D2.getY() * d10);
                rectangle.width = (int) (logicalAnchor2D2.getWidth() * d10);
                rectangle.height = (int) (logicalAnchor2D2.getHeight() * d10);
                w1.h hVar = new w1.h();
                hVar.f17411k = line.getShapeType();
                hVar.d = rectangle;
                hVar.f17405i = shapeLine;
                Float[] adjustmentValue = line.getAdjustmentValue();
                if (hVar.f17411k == 33 && adjustmentValue == null) {
                    hVar.f17412l = new Float[]{Float.valueOf(1.0f)};
                } else {
                    hVar.f17412l = null;
                }
                processGrpRotation(line, hVar);
                hVar.f17399b = line.getShapeId();
                fVar.c(hVar);
            }
        }
        Rectangle rectangle2 = new Rectangle();
        double x10 = clientAnchor2D.getX();
        double d11 = a.f18670f;
        rectangle2.x = (int) (x10 * d11);
        rectangle2.f2535y = (int) (clientAnchor2D.getY() * d11);
        rectangle2.width = (int) (clientAnchor2D.getWidth() * d11);
        rectangle2.height = (int) (clientAnchor2D.getHeight() * d11);
        mVar.d = rectangle2;
        mVar.f17399b = table.getShapeId();
        if (fVar2 == 0) {
            fVar.c(mVar);
        } else {
            fVar2.n(mVar);
        }
        this.tableShape = false;
    }

    private void processTextShape(n nVar, TextShape textShape, Rectangle rectangle, int i10, int i11) {
        Rectangle rectangle2;
        if (rectangle == null) {
            Rectangle2D logicalAnchor2D = textShape.getLogicalAnchor2D();
            if (logicalAnchor2D == null) {
                return;
            }
            Rectangle rectangle3 = new Rectangle();
            double x = logicalAnchor2D.getX();
            float f10 = a.f18670f;
            rectangle3.x = (int) (x * ((double) f10));
            rectangle3.f2535y = (int) (logicalAnchor2D.getY() * ((double) f10));
            rectangle3.width = (int) (logicalAnchor2D.getWidth() * ((double) f10));
            rectangle3.height = (int) (logicalAnchor2D.getHeight() * ((double) f10));
            rectangle2 = rectangle3;
        } else {
            rectangle2 = rectangle;
        }
        nVar.d = rectangle2;
        nVar.f17437k = textShape.getWordWrap() == 0;
        if (textShape.getText() != null) {
            processNormalTextShape(nVar, textShape, rectangle2, i10, i11);
            return;
        }
        String unicodeGeoText = textShape.getUnicodeGeoText();
        if (unicodeGeoText == null || unicodeGeoText.length() <= 0) {
            return;
        }
        nVar.f17441o = true;
        processWordArtTextShape(nVar, textShape, unicodeGeoText, rectangle2, i10, i11);
    }

    private void processWordArtParagraph(k kVar, String str, int i10, int i11, int i12) {
        i iVar = new i();
        iVar.f12264a = this.offset;
        ((i2.b) iVar.f12266c).e(DataFormatRecord.sid, 1);
        h hVar = new h(str);
        e eVar = hVar.f12266c;
        Paint paintA = b1.c.f4683c.a();
        int i13 = 12;
        while (true) {
            paintA.setTextSize(i13);
            Paint.FontMetrics fontMetrics = paintA.getFontMetrics();
            if (((int) paintA.measureText(str)) >= i10 || ((int) Math.ceil(fontMetrics.descent - fontMetrics.ascent)) >= i11) {
                break;
            } else {
                i13++;
            }
        }
        ((i2.b) hVar.f12266c).e((short) 1, (int) ((i13 - 1) * a.f18671g));
        ((i2.b) eVar).e((short) 3, i12);
        setMaxFontSize(18);
        int i14 = this.offset;
        hVar.f12264a = i14;
        int length = str.length() + i14;
        this.offset = length;
        hVar.f12265b = length;
        iVar.a(hVar);
        iVar.f12265b = this.offset;
        kVar.a(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:45:0x0133  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    private void processWordArtTextShape(n nVar, TextShape textShape, String str, Rectangle rectangle, int i10, int i11) {
        int rgb;
        String dateTimeText = str;
        if (i11 == 9 && str.contains("*")) {
            if (i10 == 0) {
                if (this.poiHeadersFooters.getFooterText() != null) {
                    dateTimeText = this.poiHeadersFooters.getFooterText();
                }
            } else if (i10 == 2) {
                if (this.poiHeadersFooters.getFooterText() != null) {
                    dateTimeText = this.poiHeadersFooters.getFooterText();
                } else {
                    dateTimeText = null;
                }
            }
        } else if (i11 == 7 && str.contains("*")) {
            if (i10 == 0) {
                if (this.poiHeadersFooters.getDateTimeText() != null) {
                    dateTimeText = this.poiHeadersFooters.getDateTimeText();
                }
            } else if (i10 == 2) {
                if (this.poiHeadersFooters.getDateTimeText() != null) {
                    dateTimeText = this.poiHeadersFooters.getDateTimeText();
                } else {
                    dateTimeText = null;
                }
            }
        }
        k kVar = new k();
        nVar.f17438l = kVar;
        e eVar = kVar.f12266c;
        float f10 = rectangle.width;
        float f11 = a.f18673i;
        ((i2.b) eVar).e((short) 8192, (int) (f10 * f11));
        ((i2.b) eVar).e((short) 8193, (int) (rectangle.height * f11));
        ((i2.b) eVar).e((short) 8194, (int) (textShape.getMarginLeft() * 20.0f));
        ((i2.b) eVar).e((short) 8195, (int) (textShape.getMarginRight() * 20.0f));
        ((i2.b) eVar).e((short) 8196, (int) (textShape.getMarginTop() * 20.0f));
        ((i2.b) eVar).e((short) 8197, (int) (textShape.getMarginBottom() * 20.0f));
        ((i2.b) eVar).e((short) 8201, 1);
        ((i2.b) eVar).e((short) 8198, 1);
        float f12 = rectangle.width;
        float marginRight = textShape.getMarginRight() + textShape.getMarginLeft();
        float f13 = a.f18670f;
        int i12 = (int) (f12 - (marginRight * f13));
        int marginBottom = (int) (rectangle.height - ((textShape.getMarginBottom() + textShape.getMarginTop()) * f13));
        this.offset = 0;
        kVar.f12264a = 0;
        Fill fill = textShape.getFill();
        int fillType = fill.getFillType();
        if (fillType == 0) {
            if (fill.getForegroundColor() != null) {
                rgb = converterColor(fill.getForegroundColor());
            } else {
                rgb = -16777216;
            }
        } else if (fillType == 7 || fillType == 4 || fillType == 5 || fillType == 6) {
            Color foregroundColor = fill.getForegroundColor();
            if (fill.isShaderPreset()) {
                int[] shaderColors = fill.getShaderColors();
                if (shaderColors != null) {
                    rgb = shaderColors[0];
                } else if (foregroundColor != null) {
                    rgb = foregroundColor.getRGB();
                } else {
                    rgb = -16777216;
                }
            } else {
                rgb = -16777216;
            }
        } else {
            rgb = -16777216;
        }
        processWordArtParagraph(kVar, dateTimeText, i12, marginBottom, rgb);
        kVar.f12265b = this.offset;
        BulletNumberManage.instance().clearData();
    }

    private void resetFlag() {
        this.hasProcessedMasterDateTime = false;
        this.hasProcessedMasterFooter = false;
        this.hasProcessedMasterSlideNumber = false;
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void backReader() {
        SlideShow slideShow = this.poiSlideShow;
        int i10 = this.currentReaderIndex;
        this.currentReaderIndex = i10 + 1;
        processSlide(slideShow.getSlide(i10));
        if (this.isGetThumbnail) {
            return;
        }
        this.control.h(536870927, null);
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void dispose() {
        d dVar;
        if (isReaderFinish()) {
            super.dispose();
            if (this.abortReader && (dVar = this.model) != null && dVar.f4842e < 2 && this.poiSlideShow.getSlideCount() > 0) {
                this.model.a();
            }
            this.model = null;
            this.filePath = null;
            SlideShow slideShow = this.poiSlideShow;
            if (slideShow != null) {
                try {
                    slideShow.dispose();
                } catch (Exception unused) {
                }
                this.poiSlideShow = null;
            }
            Map<Integer, Integer> map = this.slideMasterIndexs;
            if (map != null) {
                map.clear();
                this.slideMasterIndexs = null;
            }
            Map<Integer, Integer> map2 = this.titleMasterIndexs;
            if (map2 != null) {
                map2.clear();
                this.titleMasterIndexs = null;
            }
            BulletNumberManage.instance().dispose();
            System.gc();
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public Object getModel() throws Exception {
        d dVar = this.model;
        if (dVar != null) {
            return dVar;
        }
        this.poiSlideShow = new SlideShow(new HSLFSlideShow(this.control, this.filePath), this.isGetThumbnail);
        this.model = new d();
        Dimension pageSize = this.poiSlideShow.getPageSize();
        float f10 = pageSize.width;
        float f11 = a.f18670f;
        pageSize.width = (int) (f10 * f11);
        pageSize.height = (int) (pageSize.height * f11);
        this.model.f4841c = pageSize;
        DocumentAtom documentAtom = this.poiSlideShow.getDocumentRecord().getDocumentAtom();
        if (documentAtom != null) {
            this.model.f4844g = documentAtom.getFirstSlideNum() - 1;
            this.model.f4845h = documentAtom.getOmitTitlePlace();
        }
        int slideCount = this.poiSlideShow.getSlideCount();
        this.model.f4842e = slideCount;
        if (slideCount == 0) {
            throw new Exception("Format error");
        }
        this.poiHeadersFooters = this.poiSlideShow.getSlideHeadersFooters();
        int iMin = Math.min(slideCount, 2);
        for (int i10 = 0; i10 < iMin && !this.abortReader; i10++) {
            SlideShow slideShow = this.poiSlideShow;
            int i11 = this.currentReaderIndex;
            this.currentReaderIndex = i11 + 1;
            processSlide(slideShow.getSlide(i11));
        }
        if (!isReaderFinish() && !this.isGetThumbnail) {
            new androidx.appcompat.widget.wps.system.d(this, this.control).start();
        }
        return this.model;
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public boolean isReaderFinish() {
        SlideShow slideShow;
        d dVar = this.model;
        return dVar == null || (slideShow = this.poiSlideShow) == null || this.abortReader || dVar.f4842e == 0 || this.currentReaderIndex >= slideShow.getSlideCount();
    }

    public boolean isRectangle(TextShape textShape) {
        int shapeType = textShape.getShapeType();
        return shapeType == 1 || shapeType == 2 || shapeType == 202;
    }

    public void processGrpRotation(Shape shape, w1.g gVar) {
        float rotation = shape.getRotation();
        if (shape.getFlipHorizontal()) {
            gVar.f();
            rotation = -rotation;
        }
        if (shape.getFlipVertical()) {
            gVar.j();
            rotation = -rotation;
        }
        if ((gVar instanceof w1.h) && ((rotation == 45.0f || rotation == 135.0f || rotation == 225.0f) && !gVar.a() && !gVar.b())) {
            rotation -= 90.0f;
        }
        gVar.h(rotation);
    }

    public void processMaster(f fVar, Slide slide) {
        if (this.slideMasterIndexs == null) {
            this.slideMasterIndexs = new HashMap();
        }
        if (this.titleMasterIndexs == null) {
            this.titleMasterIndexs = new HashMap();
        }
        SlideAtom slideAtom = slide.getSlideRecord().getSlideAtom();
        if (slideAtom.getFollowMasterObjects()) {
            int masterID = slideAtom.getMasterID();
            SlideMaster[] slidesMasters = this.poiSlideShow.getSlidesMasters();
            for (int i10 = 0; i10 < slidesMasters.length; i10++) {
                if (masterID == slidesMasters[i10]._getSheetNumber()) {
                    Integer num = this.slideMasterIndexs.get(Integer.valueOf(masterID));
                    if (num == null) {
                        f fVar2 = new f();
                        fVar2.f4850c = 0;
                        fVar2.f4854h = fVar.f4854h;
                        Shape[] shapes = slidesMasters[i10].getShapes();
                        for (Shape shape : shapes) {
                            processShape(fVar2, null, shape, 0);
                        }
                        if (fVar2.f() <= 0) {
                            break;
                        }
                        d dVar = this.model;
                        int size = dVar.d.size();
                        dVar.d.add(fVar2);
                        Integer numValueOf = Integer.valueOf(size);
                        fVar.f4855i[0] = numValueOf.intValue();
                        this.slideMasterIndexs.put(Integer.valueOf(masterID), numValueOf);
                        break;
                    }
                    fVar.f4855i[0] = num.intValue();
                    return;
                }
            }
            TitleMaster[] titleMasters = this.poiSlideShow.getTitleMasters();
            if (titleMasters != null) {
                for (int i11 = 0; i11 < titleMasters.length; i11++) {
                    if (masterID == titleMasters[i11]._getSheetNumber()) {
                        Integer num2 = this.titleMasterIndexs.get(Integer.valueOf(masterID));
                        if (num2 != null) {
                            fVar.f4855i[1] = num2.intValue();
                            return;
                        }
                        f fVar3 = new f();
                        fVar3.f4850c = 0;
                        fVar3.f4854h = fVar.f4854h;
                        Shape[] shapes2 = titleMasters[i11].getShapes();
                        for (Shape shape2 : shapes2) {
                            processShape(fVar3, null, shape2, 0);
                        }
                        if (fVar3.f() > 0) {
                            d dVar2 = this.model;
                            int size2 = dVar2.d.size();
                            dVar2.d.add(fVar3);
                            Integer numValueOf2 = Integer.valueOf(size2);
                            fVar.f4855i[1] = numValueOf2.intValue();
                            this.titleMasterIndexs.put(Integer.valueOf(masterID), numValueOf2);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c
    public boolean searchContent(File file, String str) {
        OEPlaceholderAtom placeholderAtom;
        for (Slide slide : new SlideShow(new HSLFSlideShow(this.control, this.filePath)).getSlides()) {
            for (Shape shape : slide.getShapes()) {
                if (searchShape(shape, str)) {
                    return true;
                }
            }
            Notes notesSheet = slide.getNotesSheet();
            if (notesSheet != null) {
                for (Shape shape2 : notesSheet.getShapes()) {
                    if (((shape2 instanceof AutoShape) || (shape2 instanceof TextBox)) && (placeholderAtom = ((TextShape) shape2).getPlaceholderAtom()) != null && placeholderAtom.getPlaceholderId() == 12 && searchShape(shape2, str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean searchShape(Shape shape, String str) {
        StringBuilder sb2 = new StringBuilder();
        if ((shape instanceof AutoShape) || (shape instanceof TextBox)) {
            sb2.append(((TextShape) shape).getText());
            if (sb2.indexOf(str) >= 0) {
                return true;
            }
            sb2.delete(0, sb2.length());
        } else if (shape instanceof ShapeGroup) {
            for (Shape shape2 : ((ShapeGroup) shape).getShapes()) {
                if (searchShape(shape2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setMaxFontSize(int i10) {
        if (i10 > this.maxFontSize) {
            this.maxFontSize = i10;
        }
    }
}
