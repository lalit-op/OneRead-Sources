package androidx.appcompat.widget.wps.fc.ppt.reader;

import a0.b;
import android.graphics.Color;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import c2.c;
import com.google.ads.ADRequestList;
import java.util.Iterator;
import w1.g;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class ReaderKit {
    private static ReaderKit kit = new ReaderKit();

    public static ReaderKit instance() {
        return kit;
    }

    private int processColorAttribute(Element element, int i10, boolean z10) {
        double d;
        Element element2;
        String strAttributeValue;
        if (element.element("tint") != null) {
            if (z10) {
                double d10 = 1.0d - (((double) Integer.parseInt(element.element("tint").attributeValue("val"))) / 100000.0d);
                i10 = Color.rgb(b.f(d10, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            } else {
                element2 = element.element("tint");
                d = ((double) Integer.parseInt(element2.attributeValue("val"))) / 100000.0d;
                i10 = Color.rgb(b.f(d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
        } else if (element.element("lumOff") != null) {
            element2 = element.element("lumOff");
            d = ((double) Integer.parseInt(element2.attributeValue("val"))) / 100000.0d;
            i10 = Color.rgb(b.f(d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        } else {
            if (element.element("lumMod") != null) {
                d = (((double) Integer.parseInt(element.element("lumMod").attributeValue("val"))) / 100000.0d) - 1.0d;
            } else if (element.element("shade") != null) {
                d = ((double) (-Integer.parseInt(element.element("shade").attributeValue("val")))) / 200000.0d;
            }
            i10 = Color.rgb(b.f(d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        return (element.element("alpha") == null || (strAttributeValue = element.element("alpha").attributeValue("val")) == null) ? i10 : (i10 & 16777215) | (((int) ((Integer.parseInt(strAttributeValue) / 100000.0f) * 255.0f)) << 24);
    }

    public float[] getAnchorFitZoom(Element element) {
        float f10;
        float f11;
        float f12;
        float f13;
        String strAttributeValue;
        String strAttributeValue2;
        String strAttributeValue3;
        String strAttributeValue4;
        float[] fArr = {1.0f, 1.0f};
        if (element != null) {
            Element element2 = element.element("ext");
            if (element2 != null) {
                if (element2.attribute("cx") == null || (strAttributeValue4 = element2.attributeValue("cx")) == null || strAttributeValue4.length() <= 0) {
                    f11 = 0.0f;
                } else {
                    f11 = isDecimal(strAttributeValue4) ? Integer.parseInt(strAttributeValue4) : Integer.parseInt(strAttributeValue4, 16);
                }
                if (element2.attributeValue("cy") == null || (strAttributeValue3 = element2.attributeValue("cy")) == null || strAttributeValue3.length() <= 0) {
                    f10 = 0.0f;
                } else {
                    f10 = isDecimal(strAttributeValue3) ? Integer.parseInt(strAttributeValue3) : Integer.parseInt(strAttributeValue3, 16);
                }
            } else {
                f10 = 0.0f;
                f11 = 0.0f;
            }
            Element element3 = element.element("chExt");
            if (element3 != null) {
                if (element3.attribute("cx") == null || (strAttributeValue2 = element3.attributeValue("cx")) == null || strAttributeValue2.length() <= 0) {
                    f13 = 0.0f;
                } else {
                    f13 = isDecimal(strAttributeValue2) ? Integer.parseInt(strAttributeValue2) : Integer.parseInt(strAttributeValue2, 16);
                }
                if (element3.attributeValue("cy") == null || (strAttributeValue = element3.attributeValue("cy")) == null || strAttributeValue.length() <= 0) {
                    f12 = 0.0f;
                } else {
                    f12 = isDecimal(strAttributeValue) ? Integer.parseInt(strAttributeValue) : Integer.parseInt(strAttributeValue, 16);
                }
            } else {
                f12 = 0.0f;
                f13 = 0.0f;
            }
            if (f13 != 0.0f && f12 != 0.0f) {
                fArr[0] = f11 / f13;
                fArr[1] = f10 / f12;
            }
        }
        return fArr;
    }

    public Rectangle getChildShapeAnchor(Element element, float f10, float f11) {
        String strAttributeValue;
        String strAttributeValue2;
        String strAttributeValue3;
        String strAttributeValue4;
        if (element == null) {
            return null;
        }
        Rectangle rectangle = new Rectangle();
        Element element2 = element.element("chOff");
        if (element2 != null) {
            if (element2.attribute("x") != null && (strAttributeValue4 = element2.attributeValue("x")) != null && strAttributeValue4.length() > 0) {
                int i10 = isDecimal(strAttributeValue4) ? Integer.parseInt(strAttributeValue4) : Integer.parseInt(strAttributeValue4, 16);
                boolean z10 = a.f18666a;
                rectangle.x = (int) (((i10 * f10) * 96.0f) / 914400.0f);
            }
            if (element2.attribute("y") != null && (strAttributeValue3 = element2.attributeValue("y")) != null && strAttributeValue3.length() > 0) {
                int i11 = isDecimal(strAttributeValue3) ? Integer.parseInt(strAttributeValue3) : Integer.parseInt(strAttributeValue3, 16);
                boolean z11 = a.f18666a;
                rectangle.f2535y = (int) (((i11 * f11) * 96.0f) / 914400.0f);
            }
        }
        Element element3 = element.element("chExt");
        if (element3 != null) {
            if (element3.attribute("cx") != null && (strAttributeValue2 = element3.attributeValue("cx")) != null && strAttributeValue2.length() > 0) {
                float f12 = (isDecimal(strAttributeValue2) ? Integer.parseInt(strAttributeValue2) : Integer.parseInt(strAttributeValue2, 16)) * f10;
                boolean z12 = a.f18666a;
                rectangle.width = (int) ((f12 * 96.0f) / 914400.0f);
            }
            if (element3.attributeValue("cy") != null && (strAttributeValue = element3.attributeValue("cy")) != null && strAttributeValue.length() > 0) {
                int i12 = isDecimal(strAttributeValue) ? Integer.parseInt(strAttributeValue) : Integer.parseInt(strAttributeValue, 16);
                boolean z13 = a.f18666a;
                rectangle.height = (int) (((i12 * f11) * 96.0f) / 914400.0f);
            }
        }
        return rectangle;
    }

    public int getColor(c cVar, Element element) {
        return getColor(cVar, element, false);
    }

    public int getColor(c cVar, Element element, boolean z10) {
        if (element != null) {
            Element element2 = element.element("srgbClr");
            if (element2 == null || element2.attribute("val") == null) {
                Element element3 = element.element("scrgbClr");
                if (element3 != null) {
                    return processColorAttribute(element3, b.r((Integer.parseInt(element3.attributeValue(ADRequestList.ORDER_R)) * FunctionEval.FunctionID.EXTERNAL_FUNC) / 100, (Integer.parseInt(element3.attributeValue("g")) * FunctionEval.FunctionID.EXTERNAL_FUNC) / 100, (Integer.parseInt(element3.attributeValue("b")) * FunctionEval.FunctionID.EXTERNAL_FUNC) / 100), z10);
                }
                Element element4 = element.element("schemeClr");
                if (element4 == null || element4.attribute("val") == null) {
                    Element element5 = element.element("sysClr");
                    if (element5 != null) {
                        String strAttributeValue = element5.attributeValue("lastClr");
                        if (strAttributeValue != null && strAttributeValue.length() > 0) {
                            return Color.parseColor("#".concat(strAttributeValue));
                        }
                    } else {
                        Element element6 = element.element("prstClr");
                        if (element6 != null) {
                            String strAttributeValue2 = element6.attributeValue("val");
                            if (strAttributeValue2.contains("gray")) {
                                return -7829368;
                            }
                            if (strAttributeValue2.contains("white")) {
                                return -1;
                            }
                            if (strAttributeValue2.contains("red")) {
                                return -65536;
                            }
                            if (strAttributeValue2.contains("green")) {
                                return -16711936;
                            }
                            if (strAttributeValue2.contains("blue")) {
                                return -16776961;
                            }
                            if (strAttributeValue2.contains("yellow")) {
                                return -256;
                            }
                            return strAttributeValue2.contains("cyan") ? -16711681 : -16777216;
                        }
                    }
                } else {
                    String strAttributeValue3 = element4.attributeValue("val");
                    if (strAttributeValue3 != null && strAttributeValue3.length() > 0) {
                        return processColorAttribute(element4, cVar != null ? ((Integer) cVar.f4832b.get(strAttributeValue3)).intValue() : -1, z10);
                    }
                }
            } else {
                String strAttributeValue4 = element2.attributeValue("val");
                if (strAttributeValue4 != null && strAttributeValue4.length() > 0) {
                    return processColorAttribute(element2, Color.parseColor("#".concat(strAttributeValue4)), z10);
                }
            }
        }
        return -1;
    }

    public String getNotes(Element element) {
        Element element2;
        Element element3 = element.element("cSld");
        if (element3 == null || (element2 = element3.element("spTree")) == null) {
            return null;
        }
        for (Element element4 : element2.elements("sp")) {
            if ("body".equals(getPlaceholderType(element4))) {
                Element element5 = element4.element("txBody");
                String strH = "";
                if (element5 != null) {
                    Iterator it = element5.elements("p").iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((Element) it.next()).elements(ADRequestList.ORDER_R).iterator();
                        while (it2.hasNext()) {
                            Element element6 = ((Element) it2.next()).element("t");
                            if (element6 != null) {
                                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, element6.getText());
                            }
                        }
                        strH = strH + '\n';
                    }
                }
                String strTrim = strH.trim();
                if (strTrim.length() > 0) {
                    return strTrim;
                }
            }
        }
        return null;
    }

    public int getPlaceholderIdx(Element element) {
        Element element2;
        String str;
        Element element3;
        Element element4;
        if (element == null) {
            return -1;
        }
        String name = element.getName();
        if (name.equals("sp")) {
            str = "nvSpPr";
        } else if (name.equals("pic")) {
            str = "nvPicPr";
        } else {
            if (!name.equals("graphicFrame")) {
                if (name.equals("grpSp")) {
                    str = "nvGrpSpPr";
                } else {
                    element2 = null;
                }
                if (element2 != null || (element3 = element2.element("nvPr")) == null || (element4 = element3.element("ph")) == null || element4.attributeValue("idx") == null) {
                    return -1;
                }
                return (int) Double.parseDouble(element4.attributeValue("idx"));
            }
            str = "nvGraphicFramePr";
        }
        element2 = element.element(str);
        return element2 != null ? -1 : -1;
    }

    public String getPlaceholderName(Element element) {
        Element element2;
        String str;
        Element element3;
        if (element != null) {
            String name = element.getName();
            if (name.equals("sp")) {
                str = "nvSpPr";
            } else if (name.equals("pic")) {
                str = "nvPicPr";
            } else if (name.equals("graphicFrame")) {
                str = "nvGraphicFramePr";
            } else {
                if (name.equals("grpSp")) {
                    str = "nvGrpSpPr";
                } else {
                    element2 = null;
                }
                if (element2 != null && (element3 = element2.element("cNvPr")) != null && element3.attribute("name") != null) {
                    return element3.attributeValue("name");
                }
            }
            element2 = element.element(str);
            if (element2 != null) {
                return element3.attributeValue("name");
            }
        }
        return null;
    }

    public String getPlaceholderType(Element element) {
        Element element2;
        String str;
        Element element3;
        Element element4;
        if (element != null) {
            String name = element.getName();
            if (name.equals("sp")) {
                str = "nvSpPr";
            } else if (name.equals("pic")) {
                str = "nvPicPr";
            } else if (name.equals("graphicFrame")) {
                str = "nvGraphicFramePr";
            } else {
                if (name.equals("grpSp")) {
                    str = "nvGrpSpPr";
                } else {
                    element2 = null;
                }
                if (element2 != null && (element3 = element2.element("nvPr")) != null && (element4 = element3.element("ph")) != null && element4.attribute("type") != null) {
                    return element4.attributeValue("type");
                }
            }
            element2 = element.element(str);
            if (element2 != null) {
                return element4.attributeValue("type");
            }
        }
        return null;
    }

    public Rectangle getShapeAnchor(Element element, float f10, float f11) {
        String strAttributeValue;
        String strAttributeValue2;
        String strAttributeValue3;
        String strAttributeValue4;
        if (element == null) {
            return null;
        }
        Rectangle rectangle = new Rectangle();
        Element element2 = element.element("off");
        if (element2 != null) {
            if (element2.attribute("x") != null && (strAttributeValue4 = element2.attributeValue("x")) != null && strAttributeValue4.length() > 0) {
                int i10 = isDecimal(strAttributeValue4) ? Integer.parseInt(strAttributeValue4) : Integer.parseInt(strAttributeValue4, 16);
                boolean z10 = a.f18666a;
                rectangle.x = (int) (((i10 * f10) * 96.0f) / 914400.0f);
            }
            if (element2.attribute("y") != null && (strAttributeValue3 = element2.attributeValue("y")) != null && strAttributeValue3.length() > 0) {
                int i11 = isDecimal(strAttributeValue3) ? Integer.parseInt(strAttributeValue3) : Integer.parseInt(strAttributeValue3, 16);
                boolean z11 = a.f18666a;
                rectangle.f2535y = (int) (((i11 * f11) * 96.0f) / 914400.0f);
            }
        }
        Element element3 = element.element("ext");
        if (element3 != null) {
            if (element3.attribute("cx") != null && (strAttributeValue2 = element3.attributeValue("cx")) != null && strAttributeValue2.length() > 0) {
                float f12 = (isDecimal(strAttributeValue2) ? Integer.parseInt(strAttributeValue2) : Integer.parseInt(strAttributeValue2, 16)) * f10;
                boolean z12 = a.f18666a;
                rectangle.width = (int) ((f12 * 96.0f) / 914400.0f);
            }
            if (element3.attributeValue("cy") != null && (strAttributeValue = element3.attributeValue("cy")) != null && strAttributeValue.length() > 0) {
                int i12 = isDecimal(strAttributeValue) ? Integer.parseInt(strAttributeValue) : Integer.parseInt(strAttributeValue, 16);
                boolean z13 = a.f18666a;
                rectangle.height = (int) (((i12 * f11) * 96.0f) / 914400.0f);
            }
        }
        return rectangle;
    }

    public boolean isDecimal(String str) {
        for (int i10 = 0; i10 < 12; i10++) {
            if (str.indexOf("abcdefABCDEF".charAt(i10)) > -1) {
                return false;
            }
        }
        return true;
    }

    public boolean isHidden(Element element) {
        Element element2;
        String str;
        String name = element.getName();
        if (name.equals("sp")) {
            str = "nvSpPr";
        } else if (name.equals("pic")) {
            str = "nvPicPr";
        } else {
            if (!name.equals("graphicFrame")) {
                if (name.equals("grpSp")) {
                    str = "nvGrpSpPr";
                } else {
                    element2 = null;
                }
                return element2 == null ? false : false;
            }
            str = "nvGraphicFramePr";
        }
        element2 = element.element(str);
        return element2 == null ? false : false;
    }

    public boolean isUserDrawn(Element element) {
        Element element2;
        String str;
        Element element3;
        String strAttributeValue;
        String name = element.getName();
        if (name.equals("sp")) {
            str = "nvSpPr";
        } else if (name.equals("pic")) {
            str = "nvPicPr";
        } else {
            if (!name.equals("graphicFrame")) {
                if (name.equals("grpSp")) {
                    str = "nvGrpSpPr";
                } else {
                    element2 = null;
                }
                if (element2 == null && (element3 = element2.element("nvPr")) != null) {
                    if (element3.element("ph") == null) {
                        return true;
                    }
                    return element3.attribute("userDrawn") != null && (strAttributeValue = element3.attributeValue("userDrawn")) != null && strAttributeValue.length() > 0 && Integer.parseInt(strAttributeValue) > 0;
                }
            }
            str = "nvGraphicFramePr";
        }
        element2 = element.element(str);
        return element2 == null ? false : false;
    }

    public void processRotation(Element element, g gVar) {
        if (element != null) {
            processRotation(gVar, element.element("xfrm"));
        }
    }

    public void processRotation(g gVar, Element element) {
        String strAttributeValue;
        String strAttributeValue2;
        String strAttributeValue3;
        if (element != null) {
            if (element.attribute("flipH") != null && (strAttributeValue3 = element.attributeValue("flipH")) != null && strAttributeValue3.length() > 0 && Integer.parseInt(strAttributeValue3) == 1) {
                gVar.f();
            }
            if (element.attribute("flipV") != null && (strAttributeValue2 = element.attributeValue("flipV")) != null && strAttributeValue2.length() > 0 && Integer.parseInt(strAttributeValue2) == 1) {
                gVar.j();
            }
            if (element.attribute("rot") == null || (strAttributeValue = element.attributeValue("rot")) == null || strAttributeValue.length() <= 0) {
                return;
            }
            gVar.h(Float.parseFloat(strAttributeValue) / 60000.0f);
        }
    }
}
