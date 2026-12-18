package androidx.appcompat.widget.wps.fc.doc;

import a.m;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherTextboxRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AreaFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.LineFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesLabelsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesTextRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import androidx.appcompat.widget.wps.fc.hwpf.HWPFDocument;
import androidx.appcompat.widget.wps.fc.hwpf.model.FieldsDocumentPart;
import androidx.appcompat.widget.wps.fc.hwpf.model.ListFormatOverride;
import androidx.appcompat.widget.wps.fc.hwpf.model.ListTables;
import androidx.appcompat.widget.wps.fc.hwpf.model.POIListData;
import androidx.appcompat.widget.wps.fc.hwpf.model.POIListLevel;
import androidx.appcompat.widget.wps.fc.hwpf.model.PicturesTable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Bookmarks;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.BorderCode;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.CharacterRun;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.HWPFAutoShape;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.HWPFShape;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.HWPFShapeGroup;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.HeaderStories;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.InlineWordArt;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.LineSpacingDescriptor;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.POIBookmark;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Paragraph;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Picture;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.PictureType;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Section;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Table;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.TableCell;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.TableRow;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.c;
import androidx.appcompat.widget.wps.system.g;
import i2.h;
import i2.k;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l3.e;
import p1.b;
import p1.d;
import p1.f;
import q1.a;
import w1.i;
import w1.p;
import w1.r;
import w1.s;

/* JADX INFO: loaded from: classes.dex */
public class DOCReader extends c {
    private long docRealOffset;
    private String filePath;
    private String hyperlinkAddress;
    private boolean isBreakChar;
    private long offset;
    private HWPFDocument poiDoc;
    private long textboxIndex;
    private e wpdoc;
    private Pattern hyperlinkPattern = Pattern.compile("[ \\t\\r\\n]*HYPERLINK \"(.*)\"[ \\t\\r\\n]*");
    private List<a> bms = new ArrayList();

    public DOCReader(g gVar, String str) {
        this.control = gVar;
        this.filePath = str;
    }

    private void adjustBookmarkOffset(long j10, long j11) {
        for (a aVar : this.bms) {
            long j12 = aVar.f15379a;
            if (j12 >= j10 && j12 <= j11) {
                aVar.f15379a = this.offset;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0147  */
    private b converFill(HWPFAutoShape hWPFAutoShape, OfficeDrawing officeDrawing, int i10) {
        b bVar;
        Color foregroundColor;
        int[] shaderColors;
        float[] shaderPositions;
        p1.c fVar = null;
        if (i10 == 20 || i10 == 32 || i10 == 33 || i10 == 34 || i10 == 38 || hWPFAutoShape == null) {
            return null;
        }
        int fillType = hWPFAutoShape.getFillType();
        if (fillType == 0 || fillType == 9) {
            if (hWPFAutoShape.getForegroundColor() == null) {
                return null;
            }
            bVar = new b();
            bVar.f15138c = (byte) 0;
            foregroundColor = hWPFAutoShape.getForegroundColor();
        } else {
            if (fillType == 7 || fillType == 4 || fillType == 5 || fillType == 6) {
                b bVar2 = new b();
                int fillAngle = hWPFAutoShape.getFillAngle();
                if (fillAngle == -135) {
                    fillAngle = 45;
                } else if (fillAngle == -90) {
                    fillAngle += 90;
                } else if (fillAngle == -45) {
                    fillAngle = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
                } else if (fillAngle == 0) {
                    fillAngle += 90;
                }
                int fillFocus = hWPFAutoShape.getFillFocus();
                Color foregroundColor2 = hWPFAutoShape.getForegroundColor();
                Color fillbackColor = hWPFAutoShape.getFillbackColor();
                if (hWPFAutoShape.isShaderPreset()) {
                    shaderColors = hWPFAutoShape.getShaderColors();
                    shaderPositions = hWPFAutoShape.getShaderPositions();
                } else {
                    shaderColors = null;
                    shaderPositions = null;
                }
                if (shaderColors == null) {
                    shaderColors = new int[2];
                    shaderColors[0] = foregroundColor2 == null ? -1 : foregroundColor2.getRGB();
                    shaderColors[1] = fillbackColor != null ? fillbackColor.getRGB() : -1;
                }
                float[] fArr = shaderPositions == null ? new float[]{0.0f, 1.0f} : shaderPositions;
                if (fillType == 7) {
                    fVar = new d(fillAngle, shaderColors, fArr);
                } else if (fillType == 4 || fillType == 5 || fillType == 6) {
                    fVar = new f(hWPFAutoShape.getRadialGradientPositionType(), shaderColors, fArr);
                }
                if (fVar != null) {
                    fVar.f15142e = fillFocus;
                }
                bVar2.f15138c = (byte) fillType;
                bVar2.f15140f = fVar;
                return bVar2;
            }
            if (fillType == 2) {
                byte[] pictureData = officeDrawing.getPictureData(this.control, hWPFAutoShape.getBackgroundPictureIdx());
                if (pictureData == null || !isSupportPicture(PictureType.findMatchingType(pictureData))) {
                    return null;
                }
                b bVar3 = new b();
                bVar3.f15138c = (byte) 2;
                if (this.control.c().g().j(officeDrawing.getTempFilePath(this.control)) >= 0) {
                    return bVar3;
                }
                u1.a aVar = new u1.a();
                aVar.f16388c = officeDrawing.getTempFilePath(this.control);
                aVar.a(PictureType.findMatchingType(pictureData).getExtension());
                bVar3.f15140f = new p1.g(this.control.c().g().i(this.control.c().g().d(aVar)), 0, 1.0f, 1.0f);
                return bVar3;
            }
            if (fillType == 3) {
                byte[] pictureData2 = officeDrawing.getPictureData(this.control, hWPFAutoShape.getBackgroundPictureIdx());
                if (pictureData2 == null || !isSupportPicture(PictureType.findMatchingType(pictureData2))) {
                    return null;
                }
                b bVar4 = new b();
                bVar4.f15138c = (byte) 3;
                int iJ = this.control.c().g().j(officeDrawing.getTempFilePath(this.control));
                if (iJ < 0) {
                    u1.a aVar2 = new u1.a();
                    aVar2.f16388c = officeDrawing.getTempFilePath(this.control);
                    aVar2.a(PictureType.findMatchingType(pictureData2).getExtension());
                    iJ = this.control.c().g().d(aVar2);
                }
                bVar4.f15139e = iJ;
                return bVar4;
            }
            if (fillType != 1 || hWPFAutoShape.getFillbackColor() == null) {
                return null;
            }
            bVar = new b();
            bVar.f15138c = (byte) 0;
            foregroundColor = hWPFAutoShape.getFillbackColor();
        }
        bVar.d = foregroundColor.getRGB();
        return bVar;
    }

    private boolean convertShape(i2.g gVar, OfficeDrawing officeDrawing, w1.f fVar, HWPFShape hWPFShape, Rectangle rectangle, float f10, float f11) {
        w1.b bVar;
        PointF pointF;
        PointF pointF2;
        d1.a endArrowPath;
        d1.a startArrowPath;
        short s10;
        if (rectangle == null) {
            return false;
        }
        char c4 = 1;
        if (!(hWPFShape instanceof HWPFAutoShape)) {
            if (!(hWPFShape instanceof HWPFShapeGroup)) {
                return false;
            }
            HWPFShapeGroup hWPFShapeGroup = (HWPFShapeGroup) hWPFShape;
            r rVar = new r();
            if (fVar == null) {
                p pVar = new p();
                pVar.B = rVar;
                bVar = pVar;
            } else {
                bVar = rVar;
            }
            float[] shapeAnchorFit = hWPFShapeGroup.getShapeAnchorFit(rectangle, f10, f11);
            Rectangle rectangleProcessGrpSpRect = processGrpSpRect(fVar, rectangle);
            Rectangle coordinates = hWPFShapeGroup.getCoordinates(shapeAnchorFit[0] * f10, shapeAnchorFit[1] * f11);
            int i10 = rectangleProcessGrpSpRect.x - coordinates.x;
            int i11 = rectangleProcessGrpSpRect.f2535y - coordinates.f2535y;
            rVar.f17414k = i10;
            rVar.f17415l = i11;
            rVar.d = rectangleProcessGrpSpRect;
            rVar.f17398a = fVar;
            rVar.f17403g = hWPFShapeGroup.getGroupRotation();
            rVar.f17401e = hWPFShapeGroup.getFlipHorizontal();
            rVar.f17402f = hWPFShapeGroup.getFlipVertical();
            HWPFShape[] shapes = hWPFShapeGroup.getShapes();
            if (shapes != null) {
                int i12 = 0;
                while (i12 < shapes.length) {
                    HWPFShape hWPFShape2 = shapes[i12];
                    convertShape(gVar, officeDrawing, rVar, hWPFShape2, hWPFShape2.getAnchor(rectangleProcessGrpSpRect, shapeAnchorFit[0] * f10, shapeAnchorFit[c4] * f11), shapeAnchorFit[0] * f10, shapeAnchorFit[c4] * f11);
                    i12++;
                    rectangleProcessGrpSpRect = rectangleProcessGrpSpRect;
                    shapes = shapes;
                    c4 = 1;
                }
            }
            if (fVar == null) {
                if (officeDrawing.getWrap() != 3 || officeDrawing.isAnchorLock()) {
                    ((p) bVar).f17448y = (short) 2;
                } else {
                    ((p) bVar).f17448y = (short) 3;
                }
                ((i2.b) ((i2.a) gVar).f12266c).e((short) 13, this.control.c().h().a(bVar));
            } else {
                bVar.f17398a = fVar;
                fVar.n(bVar);
            }
            return true;
        }
        HWPFAutoShape hWPFAutoShape = (HWPFAutoShape) hWPFShape;
        int shapeType = hWPFAutoShape.getShapeType();
        b bVarConverFill = converFill(hWPFAutoShape, officeDrawing, shapeType);
        r1.c line = hWPFShape.getLine(shapeType == 20);
        if (line == null && bVarConverFill == null && shapeType != 202 && shapeType != 75) {
            return false;
        }
        Rectangle rectangleProcessGrpSpRect2 = processGrpSpRect(fVar, rectangle);
        p sVar = shapeType == 75 ? new s() : new p();
        sVar.f17411k = shapeType;
        sVar.f17413m = false;
        u2.a.k(rectangleProcessGrpSpRect2, Math.abs(hWPFAutoShape.getRotation()));
        sVar.d = rectangleProcessGrpSpRect2;
        sVar.f17400c = bVarConverFill;
        if (line != null) {
            sVar.f17405i = line;
        }
        Float[] adjustmentValue = hWPFAutoShape.getAdjustmentValue();
        sVar.f17412l = adjustmentValue;
        processRotation(hWPFAutoShape, sVar);
        processAutoshapePosition(hWPFAutoShape, sVar);
        if (shapeType == 75) {
            byte[] pictureframeData = getPictureframeData(officeDrawing, hWPFAutoShape);
            if (pictureframeData != null && isSupportPicture(PictureType.findMatchingType(pictureframeData))) {
                i iVar = new i();
                int iJ = this.control.c().g().j(officeDrawing.getTempFilePath(this.control));
                if (iJ < 0) {
                    u1.a aVar = new u1.a();
                    aVar.f16388c = officeDrawing.getTempFilePath(this.control);
                    aVar.a(PictureType.findMatchingType(pictureframeData).getExtension());
                    iJ = this.control.c().g().d(aVar);
                }
                iVar.f17419k = iJ;
                iVar.d = rectangleProcessGrpSpRect2;
                iVar.f17420l = officeDrawing.getPictureEffectInfor();
                ((s) sVar).s(iVar);
            }
        } else if (shapeType == 20 || shapeType == 32 || shapeType == 33 || shapeType == 34 || shapeType == 38) {
            if (sVar.f17411k == 33 && adjustmentValue == null) {
                sVar.f17412l = new Float[]{Float.valueOf(1.0f)};
            }
            int startArrowType = hWPFAutoShape.getStartArrowType();
            if (startArrowType > 0) {
                sVar.o((byte) startArrowType, hWPFAutoShape.getStartArrowWidth(), hWPFAutoShape.getStartArrowLength());
            }
            int endArrowType = hWPFAutoShape.getEndArrowType();
            if (endArrowType > 0) {
                sVar.n((byte) endArrowType, hWPFAutoShape.getEndArrowWidth(), hWPFAutoShape.getEndArrowLength());
            }
        } else if (shapeType == 0 || shapeType == 100) {
            sVar.f17411k = UnknownRecord.BITMAP_00E9;
            int startArrowType2 = hWPFAutoShape.getStartArrowType();
            if (startArrowType2 <= 0 || (startArrowPath = hWPFAutoShape.getStartArrowPath(rectangleProcessGrpSpRect2)) == null || startArrowPath.f10149a == null) {
                pointF = null;
            } else {
                PointF pointF3 = startArrowPath.f10150b;
                c1.b bVar2 = new c1.b();
                bVar2.f4820a = startArrowPath.f10149a;
                bVar2.f4823e = true;
                if (startArrowType2 == 5) {
                    bVar2.a(line);
                } else if ((line == null || line.f15682b == null) && hWPFShape.getLineColor() != null) {
                    b bVar3 = new b();
                    bVar3.f15138c = (byte) 0;
                    bVar3.d = hWPFShape.getLineColor().getRGB();
                    bVar2.f4821b = bVar3;
                } else {
                    bVar2.f4821b = line.f15682b;
                }
                sVar.r(bVar2);
                pointF = pointF3;
            }
            int endArrowType2 = hWPFAutoShape.getEndArrowType();
            if (endArrowType2 <= 0 || (endArrowPath = hWPFAutoShape.getEndArrowPath(rectangleProcessGrpSpRect2)) == null || endArrowPath.f10149a == null) {
                pointF2 = null;
            } else {
                PointF pointF4 = endArrowPath.f10150b;
                c1.b bVar4 = new c1.b();
                bVar4.f4820a = endArrowPath.f10149a;
                bVar4.f4823e = true;
                if (endArrowType2 == 5) {
                    bVar4.a(line);
                } else if ((line == null || line.f15682b == null) && hWPFShape.getLineColor() != null) {
                    b bVar5 = new b();
                    bVar5.f15138c = (byte) 0;
                    bVar5.d = hWPFShape.getLineColor().getRGB();
                    bVar4.f4821b = bVar5;
                } else {
                    bVar4.f4821b = line.f15682b;
                }
                sVar.r(bVar4);
                pointF2 = pointF4;
            }
            Path[] freeformPath = hWPFAutoShape.getFreeformPath(rectangleProcessGrpSpRect2, pointF, (byte) startArrowType2, pointF2, (byte) endArrowType2);
            for (Path path : freeformPath) {
                c1.b bVar6 = new c1.b();
                bVar6.f4820a = path;
                if (line != null) {
                    bVar6.a(line);
                }
                if (bVarConverFill != null) {
                    bVar6.f4821b = bVarConverFill;
                }
                sVar.r(bVar6);
            }
        } else {
            processTextbox(hWPFAutoShape.getSpContainer(), sVar, this.poiDoc.getMainTextboxRange().getSection(0));
        }
        if (fVar != null) {
            fVar.n(sVar);
            return false;
        }
        if (officeDrawing.getWrap() == 3 && !officeDrawing.isAnchorLock()) {
            if (officeDrawing.isBelowText()) {
                s10 = 6;
            } else {
                sVar.f17448y = (short) 3;
            }
            ((i2.b) ((i2.a) gVar).f12266c).e((short) 13, this.control.c().h().a(sVar));
            return true;
        }
        s10 = 2;
        sVar.f17448y = s10;
        ((i2.b) ((i2.a) gVar).f12266c).e((short) 13, this.control.c().h().a(sVar));
        return true;
    }

    private int converterColorForIndex(short s10) {
        switch (s10) {
            case 1:
                return -16777216;
            case 2:
                return -16776961;
            case 3:
                return -16711681;
            case 4:
                return -16711936;
            case 5:
                return -65281;
            case 6:
                return -65536;
            case 7:
                return -256;
            case 8:
            default:
                return -1;
            case 9:
                return -16776961;
            case 10:
                return -12303292;
            case 11:
                return -16711936;
            case 12:
                return -65281;
            case 13:
                return -65536;
            case 14:
                return -256;
            case 15:
                return -7829368;
            case 16:
                return -3355444;
        }
    }

    private void converterLineSpace(LineSpacingDescriptor lineSpacingDescriptor, i2.e eVar) {
        short multiLinespace = lineSpacingDescriptor.getMultiLinespace();
        int i10 = 1;
        float dyaLine = lineSpacingDescriptor.getDyaLine();
        if (multiLinespace == 1) {
            dyaLine /= 240.0f;
            if (dyaLine == 1.0f) {
                i10 = 0;
                dyaLine = 1.0f;
            } else if (dyaLine == 1.5d) {
                dyaLine = 1.5f;
            } else {
                i10 = 2;
                if (dyaLine == 2.0f) {
                    dyaLine = 2.0f;
                }
            }
        } else if (dyaLine >= 0.0f) {
            i10 = 3;
        } else {
            dyaLine = -dyaLine;
            i10 = 4;
        }
        ((i2.b) eVar).e((short) 4105, (int) (dyaLine * 100.0f));
        ((i2.b) eVar).e(AreaFormatRecord.sid, i10);
    }

    private char[] converterNumberChar(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c4 = cArr[i10];
            if (c4 == 61548) {
                cArr[i10] = 9679;
            } else if (c4 == 61550) {
                cArr[i10] = 9632;
            } else if (c4 == 61557) {
                cArr[i10] = 9670;
            } else if (c4 == 61692) {
                cArr[i10] = 8730;
            } else if (c4 == 61656) {
                cArr[i10] = 9733;
            } else if (c4 == 61618) {
                cArr[i10] = 9734;
            } else if (c4 >= 61536) {
                cArr[i10] = 9679;
            }
        }
        return cArr;
    }

    private byte converterParaHorAlign(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 5) {
                    if (i10 != 8) {
                        return (byte) 0;
                    }
                }
            }
            return (byte) 2;
        }
        return (byte) 1;
    }

    private void converterSpecialIndent(i2.e eVar, int i10) {
        ((i2.b) eVar).e((short) 4104, i10);
        if (i10 < 0) {
            int iB = ((i2.b) eVar).b(UnitsRecord.sid, true);
            if (iB == Integer.MIN_VALUE) {
                iB = 0;
            }
            ((i2.b) eVar).e(UnitsRecord.sid, iB + i10);
        }
    }

    private byte[] getPictureframeData(OfficeDrawing officeDrawing, HWPFShape hWPFShape) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) hWPFShape.getSpContainer().getChildById(EscherOptRecord.RECORD_ID);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) escherOptRecord.lookup(260)) == null) {
            return null;
        }
        return officeDrawing.getPictureData(this.control, escherSimpleProperty.getPropertyValue());
    }

    private short getTextboxId(EscherContainerRecord escherContainerRecord) {
        byte[] data;
        EscherTextboxRecord escherTextboxRecord = (EscherTextboxRecord) escherContainerRecord.getChildById(EscherTextboxRecord.RECORD_ID);
        if (escherTextboxRecord == null || (data = escherTextboxRecord.getData()) == null || data.length != 4) {
            return (short) -1;
        }
        return LittleEndian.getShort(data, 2);
    }

    private boolean isPageNumber(Field field, String str) {
        if (field != null && (field.getType() == 33 || field.getType() == 26)) {
            return true;
        }
        if (str != null) {
            return str.contains("NUMPAGES") || str.contains("PAGE");
        }
        return false;
    }

    private boolean isSupportPicture(PictureType pictureType) {
        String extension = pictureType.getExtension();
        return extension.equalsIgnoreCase(ContentTypes.EXTENSION_GIF) || extension.equalsIgnoreCase(ContentTypes.EXTENSION_JPG_2) || extension.equalsIgnoreCase(ContentTypes.EXTENSION_JPG_1) || extension.equalsIgnoreCase("bmp") || extension.equalsIgnoreCase(ContentTypes.EXTENSION_PNG) || extension.equalsIgnoreCase("wmf") || extension.equalsIgnoreCase("emf");
    }

    private void processAutoshapePosition(HWPFAutoShape hWPFAutoShape, p pVar) {
        byte b10;
        int position_H = hWPFAutoShape.getPosition_H();
        if (position_H == 0) {
            pVar.f17442q = (byte) 0;
        } else if (position_H == 1) {
            pVar.t = (byte) 1;
        } else if (position_H == 2) {
            pVar.t = (byte) 2;
        } else if (position_H == 3) {
            pVar.t = (byte) 3;
        } else if (position_H == 4) {
            pVar.t = (byte) 6;
        } else if (position_H == 5) {
            pVar.t = (byte) 7;
        }
        int positionRelTo_H = hWPFAutoShape.getPositionRelTo_H();
        if (positionRelTo_H == 0) {
            pVar.f17443r = (byte) 1;
        } else if (positionRelTo_H == 1) {
            pVar.f17443r = (byte) 2;
        } else if (positionRelTo_H == 2) {
            pVar.f17443r = (byte) 0;
        } else if (positionRelTo_H == 3) {
            pVar.f17443r = (byte) 3;
        }
        int position_V = hWPFAutoShape.getPosition_V();
        if (position_V == 0) {
            pVar.f17445u = (byte) 0;
        } else if (position_V == 1) {
            pVar.x = (byte) 4;
        } else if (position_V == 2) {
            pVar.x = (byte) 2;
        } else if (position_V == 3) {
            pVar.x = (byte) 5;
        } else if (position_V == 4) {
            pVar.x = (byte) 6;
        } else if (position_V == 5) {
            pVar.x = (byte) 7;
        }
        int positionRelTo_V = hWPFAutoShape.getPositionRelTo_V();
        if (positionRelTo_V == 0) {
            pVar.f17446v = (byte) 1;
            return;
        }
        if (positionRelTo_V == 1) {
            pVar.f17446v = (byte) 2;
            return;
        }
        if (positionRelTo_V == 2) {
            b10 = 10;
        } else if (positionRelTo_V != 3) {
            return;
        } else {
            b10 = 11;
        }
        pVar.f17446v = b10;
    }

    private void processBookmark() {
        Bookmarks bookmarks = this.poiDoc.getBookmarks();
        if (bookmarks != null) {
            for (int i10 = 0; i10 < bookmarks.getBookmarksCount(); i10++) {
                POIBookmark bookmark = bookmarks.getBookmark(i10);
                String name = bookmark.getName();
                long start = bookmark.getStart();
                bookmark.getEnd();
                a aVar = new a(name, start);
                androidx.appcompat.widget.wps.system.r rVarC = this.control.c();
                if (rVarC.f2868h == null) {
                    rVarC.f2868h = new q1.b(0);
                }
                rVarC.f2868h.f15381b.put(name, aVar);
                this.bms.add(aVar);
            }
        }
    }

    private void processBulletNumber() {
        ListTables listTables = this.poiDoc.getListTables();
        if (listTables == null) {
            return;
        }
        int overrideCount = listTables.getOverrideCount();
        int i10 = 0;
        while (i10 < overrideCount) {
            s1.a aVar = new s1.a();
            i10++;
            POIListData listData = listTables.getListData(listTables.getOverride(i10).getLsid());
            if (listData != null) {
                aVar.f15949a = listData.getLsid();
                POIListLevel[] levels = listData.getLevels();
                int length = levels.length;
                s1.b[] bVarArr = new s1.b[length];
                for (int i11 = 0; i11 < length; i11++) {
                    s1.b bVar = new s1.b();
                    bVarArr[i11] = bVar;
                    processListLevel(levels[i11], bVar);
                }
                aVar.f15951c = bVarArr;
                l8.c cVarE = this.control.c().e();
                Integer numValueOf = Integer.valueOf(aVar.f15949a);
                LinkedHashMap linkedHashMap = (LinkedHashMap) cVarE.f13798a;
                linkedHashMap.put(numValueOf, aVar);
                linkedHashMap.size();
            }
        }
    }

    private void processCellAttribute(TableCell tableCell, i2.e eVar) {
        if (tableCell.isFirstMerged()) {
            ((i2.b) eVar).e((short) 12300, 1);
        }
        if (tableCell.isMerged()) {
            ((i2.b) eVar).e((short) 12301, 1);
        }
        if (tableCell.isFirstVerticallyMerged()) {
            ((i2.b) eVar).e((short) 12302, 1);
        }
        if (tableCell.isVerticallyMerged()) {
            ((i2.b) eVar).e((short) 12303, 1);
        }
        ((i2.b) eVar).e((short) 12304, tableCell.getVertAlign());
        ((i2.b) eVar).e((short) 12297, tableCell.getWidth());
    }

    private void processDoc() {
        i2.g gVarG;
        String text;
        this.poiDoc = new HWPFDocument(new FileInputStream(new File(this.filePath)));
        processBulletNumber();
        processBookmark();
        this.offset = 0L;
        this.docRealOffset = 0L;
        Range range = this.poiDoc.getRange();
        int iNumSections = range.numSections();
        for (int i10 = 0; i10 < iNumSections && !this.abortReader; i10++) {
            processSection(range.getSection(i10));
            if (this.isBreakChar && (gVarG = this.wpdoc.g(this.offset - 1)) != null && (gVarG instanceof h) && (text = gVarG.getText()) != null && text.length() == 1 && text.charAt(0) == '\f') {
                ((h) gVarG).a(String.valueOf('\n'));
            }
        }
        processHeaderFooter();
    }

    private Rectangle processGrpSpRect(w1.f fVar, Rectangle rectangle) {
        if (fVar != null) {
            rectangle.x += fVar.f17414k;
            rectangle.f2535y += fVar.f17415l;
        }
        return rectangle;
    }

    private void processHeaderFooter() {
        HeaderStories headerStories = new HeaderStories(this.poiDoc);
        this.offset = 1152921504606846976L;
        this.docRealOffset = 1152921504606846976L;
        Range oddHeaderSubrange = headerStories.getOddHeaderSubrange();
        if (oddHeaderSubrange != null) {
            processHeaderFooterPara(oddHeaderSubrange, (short) 5, (byte) 1);
        }
        this.offset = 2305843009213693952L;
        this.docRealOffset = 2305843009213693952L;
        Range oddFooterSubrange = headerStories.getOddFooterSubrange();
        if (oddFooterSubrange != null) {
            processHeaderFooterPara(oddFooterSubrange, (short) 6, (byte) 1);
        }
    }

    private void processHeaderFooterPara(Range range, short s10, byte b10) {
        l3.b bVar = new l3.b(s10);
        bVar.f12264a = this.offset;
        int iNumParagraphs = range.numParagraphs();
        int iNumParagraphs2 = 0;
        while (iNumParagraphs2 < iNumParagraphs && !this.abortReader) {
            Paragraph paragraph = range.getParagraph(iNumParagraphs2);
            if (paragraph.isInTable()) {
                Table table = range.getTable(paragraph);
                processTable(table);
                iNumParagraphs2 += table.numParagraphs() - 1;
            } else {
                processParagraph(paragraph);
            }
            iNumParagraphs2++;
        }
        long j10 = this.offset;
        bVar.f12265b = j10;
        this.wpdoc.l(bVar, j10);
    }

    private void processListLevel(POIListLevel pOIListLevel, s1.b bVar) {
        bVar.f15953a = pOIListLevel.getStartAt();
        pOIListLevel.getAlignment();
        bVar.d = pOIListLevel.getTypeOfCharFollowingTheNumber();
        bVar.f15954b = pOIListLevel.getNumberFormat();
        bVar.f15955c = converterNumberChar(pOIListLevel.getNumberChar());
        bVar.f15957f = pOIListLevel.getSpecialIndnet();
        bVar.f15956e = pOIListLevel.getTextIndent();
    }

    private void processParagraph(Paragraph paragraph) {
        int i10;
        long j10;
        String str;
        String str2;
        String str3;
        String string;
        ListTables listTables;
        i2.i iVar = new i2.i();
        i2.e eVar = iVar.f12266c;
        ((i2.b) eVar).e((short) 4100, paragraph.getSpacingBefore());
        ((i2.b) eVar).e((short) 4101, paragraph.getSpacingAfter());
        ((i2.b) eVar).e(UnitsRecord.sid, paragraph.getIndentFromLeft());
        ((i2.b) eVar).e(SeriesRecord.sid, paragraph.getIndentFromRight());
        ((i2.b) eVar).e(DataFormatRecord.sid, converterParaHorAlign(paragraph.getJustification()));
        ((i2.b) eVar).e(LineFormatRecord.sid, paragraph.getFontAlignment());
        converterSpecialIndent(eVar, paragraph.getFirstLineIndent());
        converterLineSpace(paragraph.getLineSpacing(), eVar);
        if (paragraph.getIlfo() > 0 && (listTables = this.poiDoc.getListTables()) != null) {
            ListFormatOverride override = listTables.getOverride(paragraph.getIlfo());
            if (override != null) {
                ((i2.b) eVar).e(SeriesTextRecord.sid, override.getLsid());
            }
            ((i2.b) eVar).e(SeriesLabelsRecord.sid, paragraph.getIlvl());
        }
        if (paragraph.isInTable()) {
            ((i2.b) eVar).e((short) 4107, paragraph.getTableLevel());
        }
        iVar.f12264a = this.offset;
        int iNumCharacterRuns = paragraph.numCharacterRuns();
        long j11 = this.docRealOffset;
        CharacterRun characterRun = null;
        Field fieldByStartOffset = null;
        String string2 = "";
        String string3 = string2;
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (i11 < iNumCharacterRuns && !this.abortReader) {
            CharacterRun characterRun2 = paragraph.getCharacterRun(i11);
            String strText = characterRun2.text();
            if (strText.length() == 0 || characterRun2.isMarkedDeleted()) {
                i10 = iNumCharacterRuns;
                j10 = j11;
            } else {
                i10 = iNumCharacterRuns;
                j10 = j11;
                this.docRealOffset += (long) strText.length();
                char cCharAt = strText.charAt(0);
                char cCharAt2 = strText.charAt(strText.length() - 1);
                if ((cCharAt != '\t' || strText.length() != 1) && cCharAt != 5) {
                    if (cCharAt == 19 || cCharAt2 == 19) {
                        str = string2;
                        str2 = string3;
                        if (cCharAt != 21 || cCharAt2 != 19) {
                            long j12 = this.offset & (-1152921504606846976L);
                            fieldByStartOffset = this.poiDoc.getFields().getFieldByStartOffset((j12 == 1152921504606846976L || j12 == 2305843009213693952L) ? FieldsDocumentPart.HEADER : FieldsDocumentPart.MAIN, characterRun2.getStartOffset());
                            string3 = str2;
                            string2 = str;
                            z10 = true;
                        }
                    } else if (cCharAt == 20 || cCharAt2 == 20) {
                        str = string2;
                        str2 = string3;
                        z10 = false;
                        z11 = true;
                    } else if (cCharAt == 21 || cCharAt2 == 21) {
                        String str4 = string2;
                        String str5 = string3;
                        if (characterRun == null || str4 == null || fieldByStartOffset == null || fieldByStartOffset.getType() != 58) {
                            if (isPageNumber(fieldByStartOffset, str5)) {
                                str3 = str4;
                            }
                            this.hyperlinkAddress = null;
                            z10 = false;
                            z11 = false;
                            fieldByStartOffset = null;
                            string2 = "";
                            string3 = string2;
                        } else {
                            if (str4.indexOf("EQ") < 0 || str4.indexOf("jc") < 0) {
                                if (cCharAt2 == 21) {
                                    StringBuilder sbH = a.a.h(str4);
                                    sbH.append(strText.substring(0, strText.length() - 1));
                                    string = sbH.toString();
                                } else {
                                    string = str4;
                                }
                                str3 = string;
                            } else {
                                str3 = str4;
                            }
                            processRun(characterRun, paragraph, fieldByStartOffset, iVar, str5, str3);
                            this.hyperlinkAddress = null;
                            z10 = false;
                            z11 = false;
                            fieldByStartOffset = null;
                            string2 = "";
                            string3 = string2;
                        }
                        characterRun = characterRun2;
                        processRun(characterRun, paragraph, fieldByStartOffset, iVar, str5, str3);
                        this.hyperlinkAddress = null;
                        z10 = false;
                        z11 = false;
                        fieldByStartOffset = null;
                        string2 = "";
                        string3 = string2;
                    } else if (z10) {
                        StringBuilder sbH2 = a.a.h(string3);
                        sbH2.append(characterRun2.text());
                        string3 = sbH2.toString();
                    } else if (z11 && isPageNumber(fieldByStartOffset, string3)) {
                        StringBuilder sbH3 = a.a.h(string2);
                        sbH3.append(characterRun2.text());
                        string2 = sbH3.toString();
                    } else {
                        str = string2;
                        processRun(characterRun2, paragraph, fieldByStartOffset, iVar, null, null);
                        str2 = string3;
                    }
                    i11++;
                    characterRun = characterRun2;
                    iNumCharacterRuns = i10;
                    j11 = j10;
                }
                string3 = str2;
                string2 = str;
                i11++;
                characterRun = characterRun2;
                iNumCharacterRuns = i10;
                j11 = j10;
            }
            str = string2;
            str2 = string3;
            string3 = str2;
            string2 = str;
            i11++;
            characterRun = characterRun2;
            iNumCharacterRuns = i10;
            j11 = j10;
        }
        long j13 = j11;
        if (paragraph.getTabClearPosition() > 0) {
            ((i2.b) eVar).e((short) 4111, paragraph.getTabClearPosition());
        }
        long j14 = this.offset;
        if (j14 == iVar.f12264a) {
            iVar.dispose();
            return;
        }
        iVar.f12265b = j14;
        this.wpdoc.c(iVar, j14);
        adjustBookmarkOffset(j13, this.docRealOffset);
    }

    private void processPicturePosition(OfficeDrawing officeDrawing, p pVar) {
        byte b10;
        byte horizontalPositioning = officeDrawing.getHorizontalPositioning();
        if (horizontalPositioning == 0) {
            pVar.f17442q = (byte) 0;
        } else if (horizontalPositioning == 1) {
            pVar.t = (byte) 1;
        } else if (horizontalPositioning == 2) {
            pVar.t = (byte) 2;
        } else if (horizontalPositioning == 3) {
            pVar.t = (byte) 3;
        } else if (horizontalPositioning == 4) {
            pVar.t = (byte) 6;
        } else if (horizontalPositioning == 5) {
            pVar.t = (byte) 7;
        }
        byte horizontalRelative = officeDrawing.getHorizontalRelative();
        if (horizontalRelative == 0) {
            pVar.f17443r = (byte) 1;
        } else if (horizontalRelative == 1) {
            pVar.f17443r = (byte) 2;
        } else if (horizontalRelative == 2) {
            pVar.f17443r = (byte) 0;
        } else if (horizontalRelative == 3) {
            pVar.f17443r = (byte) 3;
        }
        byte verticalPositioning = officeDrawing.getVerticalPositioning();
        if (verticalPositioning == 0) {
            pVar.f17445u = (byte) 0;
        } else if (verticalPositioning == 1) {
            pVar.x = (byte) 4;
        } else if (verticalPositioning == 2) {
            pVar.x = (byte) 2;
        } else if (verticalPositioning == 3) {
            pVar.x = (byte) 5;
        } else if (verticalPositioning == 4) {
            pVar.x = (byte) 6;
        } else if (verticalPositioning == 5) {
            pVar.x = (byte) 7;
        }
        byte verticalRelativeElement = officeDrawing.getVerticalRelativeElement();
        if (verticalRelativeElement == 0) {
            pVar.f17446v = (byte) 1;
            return;
        }
        if (verticalRelativeElement == 1) {
            pVar.f17446v = (byte) 2;
            return;
        }
        if (verticalRelativeElement == 2) {
            b10 = 10;
        } else if (verticalRelativeElement != 3) {
            return;
        } else {
            b10 = 11;
        }
        pVar.f17446v = b10;
    }

    private void processRotation(HWPFAutoShape hWPFAutoShape, w1.g gVar) {
        float rotation = hWPFAutoShape.getRotation();
        if (hWPFAutoShape.getFlipHorizontal()) {
            gVar.f();
            rotation = -rotation;
        }
        if (hWPFAutoShape.getFlipVertical()) {
            gVar.j();
            rotation = -rotation;
        }
        if ((gVar instanceof w1.h) && ((rotation == 45.0f || rotation == 135.0f || rotation == 225.0f) && !gVar.a() && !gVar.b())) {
            rotation -= 90.0f;
        }
        gVar.h(rotation);
    }

    private void processRowAttribute(TableRow tableRow, i2.e eVar) {
        if (tableRow.getRowHeight() != 0) {
            ((i2.b) eVar).e((short) 12296, tableRow.getRowHeight());
        }
        if (tableRow.isTableHeader()) {
            ((i2.b) eVar).e((short) 12298, 1);
        }
        if (tableRow.cantSplit()) {
            ((i2.b) eVar).e((short) 12299, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0152 A[PHI: r9
  0x0152: PHI (r9v20 int) = (r9v17 int), (r9v27 int) binds: [B:63:0x0150, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    private void processRun(CharacterRun characterRun, Range range, Field field, i2.i iVar, String str, String str2) {
        int iLastIndexOf;
        int iB;
        Range rangeFirstSubrange;
        String strText = characterRun.text();
        if (str2 == null) {
            str2 = strText;
        }
        int i10 = 1;
        if (str2 != null && str2.length() > 0) {
            char cCharAt = str2.charAt(0);
            this.isBreakChar = cCharAt == '\f';
            if (cCharAt == '\b' || cCharAt == 1) {
                for (int i11 = 0; i11 < str2.length() && !characterRun.isVanished(); i11++) {
                    char cCharAt2 = str2.charAt(i11);
                    if (cCharAt2 == '\b' || cCharAt2 == 1) {
                        h hVar = new h(String.valueOf(cCharAt2));
                        if (!processShape(characterRun, hVar, cCharAt2 == '\b', i11)) {
                            return;
                        }
                        long j10 = this.offset;
                        hVar.f12264a = j10;
                        long j11 = j10 + 1;
                        this.offset = j11;
                        hVar.f12265b = j11;
                        iVar.a(hVar);
                    }
                }
                return;
            }
        }
        h hVar2 = new h(str2);
        i2.e eVar = hVar2.f12266c;
        i2.b bVar = (i2.b) eVar;
        bVar.e((short) 1, (int) (((double) (characterRun.getFontSize() / 2.0f)) + 0.5d));
        int iA = h2.c.f().a(characterRun.getFontName());
        if (iA >= 0) {
            bVar.e((short) 2, iA);
        }
        m.r0(eVar, m.h(characterRun.getIco24()));
        bVar.e((short) 4, characterRun.isBold() ? 1 : 0);
        bVar.e((short) 5, characterRun.isItalic() ? 1 : 0);
        bVar.e((short) 6, characterRun.isStrikeThrough() ? 1 : 0);
        bVar.e((short) 7, characterRun.isDoubleStrikeThrough() ? 1 : 0);
        m.s0(eVar, characterRun.getUnderlineCode());
        m.t0(eVar, m.h(characterRun.getUnderlineColor()));
        bVar.e((short) 10, characterRun.getSubSuperScriptIndex());
        bVar.e((short) 11, converterColorForIndex(characterRun.getHighlightedColor()));
        if (field != null && field.getType() == 88) {
            if (this.hyperlinkAddress == null && (rangeFirstSubrange = field.firstSubrange(range)) != null) {
                Matcher matcher = this.hyperlinkPattern.matcher(rangeFirstSubrange.text());
                if (matcher.find()) {
                    this.hyperlinkAddress = matcher.group(1);
                }
            }
            if (this.hyperlinkAddress != null && (iB = this.control.c().d().b(1, this.hyperlinkAddress)) >= 0) {
                m.r0(eVar, -16776961);
                m.s0(eVar, 1);
                m.t0(eVar, -16776961);
                m.v0(eVar, iB);
            }
        } else if (str != null) {
            if (str.indexOf("HYPERLINK") > 0) {
                int iIndexOf = str.indexOf("_Toc");
                if (iIndexOf > 0 && (iLastIndexOf = str.lastIndexOf(34)) > 0 && iLastIndexOf > iIndexOf) {
                    iB = this.control.c().d().b(5, str.substring(iIndexOf, iLastIndexOf));
                    if (iB >= 0) {
                        m.r0(eVar, -16776961);
                        m.s0(eVar, 1);
                        m.t0(eVar, -16776961);
                        m.v0(eVar, iB);
                    }
                }
            } else {
                long j12 = this.offset & (-1152921504606846976L);
                if (j12 == 1152921504606846976L || j12 == 2305843009213693952L) {
                    if (str.contains("NUMPAGES")) {
                        i10 = 2;
                    } else if (!str.contains("PAGE")) {
                        i10 = -1;
                    }
                    if (i10 > 0) {
                        ((i2.b) hVar2.f12266c).e((short) 15, i10);
                    }
                }
            }
        }
        long j13 = this.offset;
        hVar2.f12264a = j13;
        long length = j13 + ((long) str2.length());
        this.offset = length;
        hVar2.f12265b = length;
        iVar.a(hVar2);
    }

    private void processSection(Section section) {
        k kVar = new k();
        i2.b bVar = (i2.b) kVar.f12266c;
        bVar.e((short) 8192, section.getPageWidth());
        bVar.e((short) 8193, section.getPageHeight());
        bVar.e((short) 8194, section.getMarginLeft());
        bVar.e((short) 8195, section.getMarginRight());
        bVar.e((short) 8196, section.getMarginTop());
        bVar.e((short) 8197, section.getMarginBottom());
        bVar.e((short) 8199, section.getMarginHeader());
        bVar.e((short) 8200, section.getMarginFooter());
        if (section.getGridType() != 0) {
            bVar.e((short) 8204, section.getLinePitch());
        }
        processSectionBorder(kVar, section);
        kVar.f12264a = this.offset;
        int iNumParagraphs = section.numParagraphs();
        int iNumParagraphs2 = 0;
        while (iNumParagraphs2 < iNumParagraphs && !this.abortReader) {
            Paragraph paragraph = section.getParagraph(iNumParagraphs2);
            if (paragraph.isInTable()) {
                Table table = section.getTable(paragraph);
                processTable(table);
                iNumParagraphs2 += table.numParagraphs() - 1;
            } else {
                processParagraph(section.getParagraph(iNumParagraphs2));
            }
            iNumParagraphs2++;
        }
        kVar.f12265b = this.offset;
        this.wpdoc.h(kVar);
    }

    private void processSectionBorder(k kVar, Section section) {
        BorderCode topBorder = section.getTopBorder();
        BorderCode bottomBorder = section.getBottomBorder();
        BorderCode leftBorder = section.getLeftBorder();
        BorderCode rightBorder = section.getRightBorder();
        if (topBorder == null && bottomBorder == null && leftBorder == null && rightBorder == null) {
            return;
        }
        section.getPageBorderInfo();
        fd.b bVar = new fd.b();
        if (topBorder != null) {
            if (topBorder.getColor() != 0) {
                converterColorForIndex(topBorder.getColor());
            }
            topBorder.getSpace();
            boolean z10 = x1.a.f18666a;
        }
        if (bottomBorder != null) {
            if (bottomBorder.getColor() != 0) {
                converterColorForIndex(bottomBorder.getColor());
            }
            bottomBorder.getSpace();
            boolean z11 = x1.a.f18666a;
        }
        if (leftBorder != null) {
            if (leftBorder.getColor() != 0) {
                converterColorForIndex(leftBorder.getColor());
            }
            leftBorder.getSpace();
            boolean z12 = x1.a.f18666a;
        }
        if (rightBorder != null) {
            if (rightBorder.getColor() != 0) {
                converterColorForIndex(rightBorder.getColor());
            }
            rightBorder.getSpace();
            boolean z13 = x1.a.f18666a;
        }
        i2.e eVar = kVar.f12266c;
        androidx.appcompat.widget.wps.system.r rVarC = this.control.c();
        if (rVarC.f2866f == null) {
            rVarC.f2866f = new r1.b(0);
        }
        r1.b bVar2 = rVarC.f2866f;
        int size = ((List) bVar2.f15681a).size();
        ((List) bVar2.f15681a).add(bVar);
        ((i2.b) eVar).e((short) 8203, size);
    }

    private boolean processShape(CharacterRun characterRun, i2.g gVar, boolean z10, int i10) {
        HWPFDocument hWPFDocument = this.poiDoc;
        boolean z11 = false;
        if (z10) {
            OfficeDrawing officeDrawingAt = hWPFDocument.getOfficeDrawingsMain().getOfficeDrawingAt(characterRun.getStartOffset() + i10);
            if (officeDrawingAt == null) {
                return false;
            }
            Rectangle rectangle = new Rectangle();
            float rectangleLeft = officeDrawingAt.getRectangleLeft();
            float f10 = x1.a.f18672h;
            rectangle.x = (int) (rectangleLeft * f10);
            rectangle.f2535y = (int) (officeDrawingAt.getRectangleTop() * f10);
            rectangle.width = (int) ((officeDrawingAt.getRectangleRight() - officeDrawingAt.getRectangleLeft()) * f10);
            rectangle.height = (int) ((officeDrawingAt.getRectangleBottom() - officeDrawingAt.getRectangleTop()) * f10);
            byte[] pictureData = officeDrawingAt.getPictureData(this.control);
            if (pictureData == null) {
                HWPFShape autoShape = officeDrawingAt.getAutoShape();
                if (autoShape != null) {
                    return convertShape(gVar, officeDrawingAt, null, autoShape, rectangle, 1.0f, 1.0f);
                }
            } else if (isSupportPicture(PictureType.findMatchingType(pictureData))) {
                i iVar = new i();
                int iJ = this.control.c().g().j(officeDrawingAt.getTempFilePath(this.control));
                if (iJ < 0) {
                    u1.a aVar = new u1.a();
                    aVar.f16388c = officeDrawingAt.getTempFilePath(this.control);
                    aVar.a(PictureType.findMatchingType(pictureData).getExtension());
                    iJ = this.control.c().g().d(aVar);
                }
                iVar.f17419k = iJ;
                iVar.d = rectangle;
                iVar.f17420l = officeDrawingAt.getPictureEffectInfor();
                s sVar = new s();
                sVar.s(iVar);
                if (officeDrawingAt.getWrap() != 3 || officeDrawingAt.isAnchorLock()) {
                    sVar.f17448y = (short) 2;
                } else {
                    if (officeDrawingAt.isBelowText()) {
                        sVar.f17448y = (short) 6;
                    } else {
                        sVar.f17448y = (short) 3;
                    }
                    processPicturePosition(officeDrawingAt, sVar);
                }
                ((i2.b) ((i2.a) gVar).f12266c).e((short) 13, this.control.c().h().a(sVar));
                return true;
            }
        } else {
            PicturesTable picturesTable = hWPFDocument.getPicturesTable();
            Picture pictureExtractPicture = picturesTable.extractPicture(this.control.c().g().f16401a, characterRun, false);
            if (pictureExtractPicture != null && isSupportPicture(pictureExtractPicture.suggestPictureType())) {
                i iVar2 = new i();
                int iJ2 = this.control.c().g().j(pictureExtractPicture.getTempFilePath());
                if (iJ2 < 0) {
                    u1.a aVar2 = new u1.a();
                    aVar2.f16388c = pictureExtractPicture.getTempFilePath();
                    aVar2.a(pictureExtractPicture.suggestPictureType().getExtension());
                    iJ2 = this.control.c().g().d(aVar2);
                }
                iVar2.f17419k = iJ2;
                Rectangle rectangle2 = new Rectangle();
                float dxaGoal = pictureExtractPicture.getDxaGoal();
                float f11 = x1.a.f18672h;
                rectangle2.width = (int) (((dxaGoal * f11) * pictureExtractPicture.getHorizontalScalingFactor()) / 1000.0f);
                rectangle2.height = (int) (((pictureExtractPicture.getDyaGoal() * f11) * pictureExtractPicture.getVerticalScalingFactor()) / 1000.0f);
                iVar2.d = rectangle2;
                pictureExtractPicture.getZoomX();
                pictureExtractPicture.getZoomY();
                v1.b bVar = new v1.b();
                float dxaCropLeft = pictureExtractPicture.getDxaCropLeft();
                float dyaCropTop = pictureExtractPicture.getDyaCropTop();
                float dxaCropRight = pictureExtractPicture.getDxaCropRight();
                float dyaCropBottom = pictureExtractPicture.getDyaCropBottom();
                if (dxaCropLeft != 0.0f || dyaCropTop != 0.0f || dxaCropRight != 0.0f || dyaCropBottom != 0.0f) {
                    bVar.f16806a = new v1.a(dxaCropLeft, dyaCropTop, dxaCropRight, dyaCropBottom);
                    z11 = true;
                }
                if (pictureExtractPicture.isSetBright()) {
                    bVar.d = Float.valueOf(pictureExtractPicture.getBright());
                    z11 = true;
                }
                if (pictureExtractPicture.isSetContrast()) {
                    bVar.a(pictureExtractPicture.getContrast());
                    z11 = true;
                }
                if (pictureExtractPicture.isSetGrayScl()) {
                    bVar.f16807b = Boolean.TRUE;
                    z11 = true;
                }
                if (pictureExtractPicture.isSetThreshold()) {
                    bVar.f16808c = Float.valueOf(pictureExtractPicture.getThreshold());
                    z11 = true;
                }
                if (!z11) {
                    bVar = null;
                }
                iVar2.f17420l = bVar;
                s sVar2 = new s();
                sVar2.s(iVar2);
                sVar2.f17448y = (short) 2;
                ((i2.b) ((i2.a) gVar).f12266c).e((short) 13, this.control.c().h().a(sVar2));
                return true;
            }
            InlineWordArt inlineWordArtExtracInlineWordArt = picturesTable.extracInlineWordArt(characterRun);
            if (inlineWordArtExtracInlineWordArt != null && inlineWordArtExtracInlineWordArt.getInlineWordArt() != null) {
                p pVar = new p();
                Rectangle rectangle3 = new Rectangle();
                float dxaGoal2 = inlineWordArtExtracInlineWordArt.getDxaGoal();
                float f12 = x1.a.f18672h;
                rectangle3.width = (int) (((dxaGoal2 * f12) * inlineWordArtExtracInlineWordArt.getHorizontalScalingFactor()) / 1000.0f);
                rectangle3.height = (int) (((inlineWordArtExtracInlineWordArt.getDyaGoal() * f12) * inlineWordArtExtracInlineWordArt.getVerticalScalingFactor()) / 1000.0f);
                pVar.d = rectangle3;
                pVar.f17448y = (short) 2;
                processWordArtTextbox(inlineWordArtExtracInlineWordArt.getInlineWordArt().getSpContainer(), pVar);
                ((i2.b) ((i2.a) gVar).f12266c).e((short) 13, this.control.c().h().a(pVar));
                return true;
            }
        }
        return false;
    }

    private void processSimpleTextBox(EscherContainerRecord escherContainerRecord, p pVar, Section section) {
        int textboxId = getTextboxId(escherContainerRecord) - 1;
        int textboxStart = this.poiDoc.getTextboxStart(textboxId);
        int textboxEnd = this.poiDoc.getTextboxEnd(textboxId);
        long j10 = this.offset;
        long j11 = this.textboxIndex;
        this.offset = (j11 << 32) + 5764607523034234880L;
        pVar.f17449z = (int) j11;
        k kVar = new k();
        long j12 = this.offset;
        kVar.f12264a = j12;
        this.wpdoc.l(kVar, j12);
        i2.e eVar = kVar.f12266c;
        float f10 = pVar.getBounds().width;
        float f11 = x1.a.f18673i;
        i2.b bVar = (i2.b) eVar;
        bVar.e((short) 8192, (int) (f10 * f11));
        bVar.e((short) 8193, (int) (pVar.getBounds().height * f11));
        if (section.getGridType() != 0) {
            bVar.e((short) 8204, section.getLinePitch());
        }
        bVar.e((short) 8196, (int) (androidx.appcompat.widget.wps.fc.c.F(escherContainerRecord) * f11));
        bVar.e((short) 8197, (int) (androidx.appcompat.widget.wps.fc.c.C(escherContainerRecord) * f11));
        bVar.e((short) 8194, (int) (androidx.appcompat.widget.wps.fc.c.D(escherContainerRecord) * f11));
        bVar.e((short) 8195, (int) (androidx.appcompat.widget.wps.fc.c.E(escherContainerRecord) * f11));
        int iNumParagraphs = 0;
        bVar.e((short) 8198, 0);
        pVar.A = androidx.appcompat.widget.wps.fc.c.K(escherContainerRecord);
        kVar.f12264a = this.offset;
        int iNumParagraphs2 = section.numParagraphs();
        int length = 0;
        while (iNumParagraphs < iNumParagraphs2 && !this.abortReader) {
            Paragraph paragraph = section.getParagraph(iNumParagraphs);
            length += paragraph.text().length();
            if (length > textboxStart && length <= textboxEnd) {
                if (paragraph.isInTable()) {
                    Table table = section.getTable(paragraph);
                    processTable(table);
                    iNumParagraphs += table.numParagraphs() - 1;
                } else {
                    processParagraph(section.getParagraph(iNumParagraphs));
                }
            }
            iNumParagraphs++;
        }
        long j13 = this.textboxIndex;
        pVar.f17449z = (int) j13;
        kVar.f12265b = this.offset;
        this.textboxIndex = j13 + 1;
        this.offset = j10;
    }

    private void processTable(Table table) {
        l3.d dVar = new l3.d();
        dVar.f12264a = this.offset;
        Vector vector = new Vector();
        int iNumRows = table.numRows();
        int i10 = 0;
        while (i10 < iNumRows) {
            TableRow row = table.getRow(i10);
            if (i10 == 0) {
                processTableAttribute(row, dVar.f12266c);
            }
            l3.c cVar = new l3.c();
            cVar.f12264a = this.offset;
            processRowAttribute(row, cVar.f12266c);
            int iNumCells = row.numCells();
            int i11 = 0;
            int width = 0;
            while (i11 < iNumCells) {
                TableCell cell = row.getCell(i11);
                cell.isBackward();
                l3.a aVar = new l3.a();
                aVar.f12264a = this.offset;
                processCellAttribute(cell, aVar.f12266c);
                int iNumParagraphs = cell.numParagraphs();
                for (int i12 = 0; i12 < iNumParagraphs; i12++) {
                    processParagraph(cell.getParagraph(i12));
                }
                long j10 = this.offset;
                aVar.f12265b = j10;
                int i13 = iNumRows;
                if (j10 > aVar.f12264a) {
                    cVar.d.a(aVar);
                }
                width += cell.getWidth();
                if (!vector.contains(Integer.valueOf(width))) {
                    vector.add(Integer.valueOf(width));
                }
                i11++;
                iNumRows = i13;
            }
            int i14 = iNumRows;
            long j11 = this.offset;
            cVar.f12265b = j11;
            if (j11 > cVar.f12264a) {
                dVar.f13712e.a(cVar);
            }
            i10++;
            iNumRows = i14;
        }
        long j12 = this.offset;
        dVar.f12265b = j12;
        if (j12 > dVar.f12264a) {
            this.wpdoc.c(dVar, j12);
            int size = vector.size();
            int[] iArr = new int[size];
            for (int i15 = 0; i15 < size; i15++) {
                iArr[i15] = ((Integer) vector.get(i15)).intValue();
            }
            int i16 = 0;
            m.A0(0, size, iArr);
            l3.c cVar2 = (l3.c) dVar.b(0);
            int i17 = 1;
            while (cVar2 != null) {
                i2.d dVar2 = cVar2.d;
                i2.g gVarD = dVar2.d(i16);
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                while (gVarD != null) {
                    int iB = ((i2.b) ((i2.a) gVarD).f12266c).b((short) 12297, true);
                    if (iB == Integer.MIN_VALUE) {
                        iB = 0;
                    }
                    i18 += iB;
                    while (i20 < size) {
                        if (i18 <= iArr[i20]) {
                            i20++;
                            break;
                        }
                        l3.a aVar2 = new l3.a();
                        i19++;
                        int i21 = dVar2.f12275a;
                        int i22 = i21 + 1;
                        i2.g[] gVarArr = dVar2.f12276b;
                        if (i22 >= gVarArr.length) {
                            i2.g[] gVarArr2 = new i2.g[i21 + 5];
                            System.arraycopy(gVarArr, 0, gVarArr2, 0, i21);
                            dVar2.f12276b = gVarArr2;
                        }
                        int i23 = dVar2.f12275a;
                        while (i23 >= i19) {
                            i2.g[] gVarArr3 = dVar2.f12276b;
                            int i24 = i23 - 1;
                            gVarArr3[i23] = gVarArr3[i24];
                            i23 = i24;
                        }
                        dVar2.f12276b[i19] = aVar2;
                        dVar2.f12275a++;
                        i20++;
                    }
                    i19++;
                    gVarD = dVar2.d(i19);
                }
                l3.c cVar3 = (l3.c) dVar.b(i17);
                i17++;
                cVar2 = cVar3;
                i16 = 0;
            }
        }
    }

    private void processTableAttribute(TableRow tableRow, i2.e eVar) {
        if (tableRow.getRowJustification() != 0) {
            ((i2.b) eVar).e(DataFormatRecord.sid, tableRow.getRowJustification());
        }
        if (tableRow.getTableIndent() != 0) {
            ((i2.b) eVar).e(UnitsRecord.sid, tableRow.getTableIndent());
        }
    }

    private void processTextbox(EscherContainerRecord escherContainerRecord, p pVar, Section section) {
        if (section == null) {
            return;
        }
        if (getTextboxId(escherContainerRecord) - 1 >= 0) {
            processSimpleTextBox(escherContainerRecord, pVar, section);
        } else {
            processWordArtTextbox(escherContainerRecord, pVar);
        }
    }

    private void processWordArtTextbox(EscherContainerRecord escherContainerRecord, p pVar) {
        String strG = androidx.appcompat.widget.wps.fc.c.G(escherContainerRecord);
        if (strG == null || strG.length() <= 0) {
            return;
        }
        long j10 = this.offset;
        long j11 = this.textboxIndex;
        this.offset = (j11 << 32) + 5764607523034234880L;
        pVar.f17449z = (int) j11;
        k kVar = new k();
        long j12 = this.offset;
        kVar.f12264a = j12;
        this.wpdoc.l(kVar, j12);
        i2.e eVar = kVar.f12266c;
        float f10 = pVar.getBounds().width;
        float f11 = x1.a.f18673i;
        i2.b bVar = (i2.b) eVar;
        bVar.e((short) 8192, (int) (f10 * f11));
        bVar.e((short) 8193, (int) (pVar.getBounds().height * f11));
        bVar.e((short) 8196, (int) (androidx.appcompat.widget.wps.fc.c.F(escherContainerRecord) * f11));
        bVar.e((short) 8197, (int) (androidx.appcompat.widget.wps.fc.c.C(escherContainerRecord) * f11));
        bVar.e((short) 8194, (int) (androidx.appcompat.widget.wps.fc.c.D(escherContainerRecord) * f11));
        bVar.e((short) 8195, (int) (androidx.appcompat.widget.wps.fc.c.E(escherContainerRecord) * f11));
        bVar.e((short) 8198, 0);
        pVar.A = androidx.appcompat.widget.wps.fc.c.K(escherContainerRecord);
        int iD = (int) ((pVar.getBounds().width - androidx.appcompat.widget.wps.fc.c.D(escherContainerRecord)) - androidx.appcompat.widget.wps.fc.c.E(escherContainerRecord));
        int iF = (int) ((pVar.getBounds().height - androidx.appcompat.widget.wps.fc.c.F(escherContainerRecord)) - androidx.appcompat.widget.wps.fc.c.C(escherContainerRecord));
        Paint paintA = b1.c.f4683c.a();
        int i10 = 12;
        while (true) {
            paintA.setTextSize(i10);
            Paint.FontMetrics fontMetrics = paintA.getFontMetrics();
            if (((int) paintA.measureText(strG)) >= iD || ((int) Math.ceil(fontMetrics.descent - fontMetrics.ascent)) >= iF) {
                break;
            } else {
                i10++;
            }
        }
        kVar.f12264a = this.offset;
        i2.i iVar = new i2.i();
        iVar.f12264a = this.offset;
        long j13 = this.docRealOffset;
        h hVar = new h(strG);
        i2.b bVar2 = (i2.b) hVar.f12266c;
        bVar2.e((short) 1, (int) ((i10 - 1) * x1.a.f18671g));
        Color colorP = androidx.appcompat.widget.wps.fc.c.p(escherContainerRecord, null, 2);
        if (colorP != null) {
            bVar2.e((short) 3, colorP.getRGB());
        }
        long j14 = this.offset;
        hVar.f12264a = j14;
        long length = j14 + ((long) strG.length());
        this.offset = length;
        hVar.f12265b = length;
        iVar.a(hVar);
        long j15 = this.offset;
        iVar.f12265b = j15;
        this.wpdoc.c(iVar, j15);
        adjustBookmarkOffset(j13, this.docRealOffset);
        long j16 = this.textboxIndex;
        pVar.f17449z = (int) j16;
        kVar.f12265b = this.offset;
        this.textboxIndex = j16 + 1;
        this.offset = j10;
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void dispose() {
        if (isReaderFinish()) {
            this.wpdoc = null;
            this.filePath = null;
            this.poiDoc = null;
            this.control = null;
            this.hyperlinkAddress = null;
            List<a> list = this.bms;
            if (list != null) {
                list.clear();
                this.bms = null;
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public Object getModel() {
        e eVar = this.wpdoc;
        if (eVar != null) {
            return eVar;
        }
        this.wpdoc = new e();
        processDoc();
        return this.wpdoc;
    }

    @Override // androidx.appcompat.widget.wps.system.c
    public boolean searchContent(File file, String str) {
        Range range = new HWPFDocument(new FileInputStream(file)).getRange();
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        for (int i10 = 0; i10 < range.numSections(); i10++) {
            Section section = range.getSection(i10);
            for (int i11 = 0; i11 < section.numParagraphs(); i11++) {
                Paragraph paragraph = section.getParagraph(i11);
                for (int i12 = 0; i12 < paragraph.numCharacterRuns(); i12++) {
                    sb2.append(paragraph.getCharacterRun(i12).text());
                }
                if (sb2.indexOf(str) >= 0) {
                    z10 = true;
                    break;
                }
                sb2.delete(0, sb2.length());
            }
        }
        return z10;
    }
}
