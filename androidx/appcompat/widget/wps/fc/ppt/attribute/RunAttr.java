package androidx.appcompat.widget.wps.fc.ppt.attribute;

import a.m;
import a0.b;
import android.graphics.Color;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ppt.reader.HyperlinkReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.fc.xls.Reader.SchemeColorUtil;
import androidx.appcompat.widget.wps.ss.util.format.NumericFormatter;
import c2.c;
import com.google.ads.ADRequestList;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import h2.a;
import i2.h;
import i2.i;
import i2.l;
import java.util.Date;
import java.util.Iterator;
import n2.d;
import n2.e;

/* JADX INFO: loaded from: classes.dex */
public class RunAttr {
    private static RunAttr kit = new RunAttr();
    private int maxFontSize = 0;
    private boolean slide;
    private boolean table;

    private int getRunPropColor(e eVar, Element element) {
        int themeColor;
        if (element.attributeValue("indexed") != null) {
            themeColor = eVar.g(Integer.parseInt(element.attributeValue("indexed")), false);
        } else if (element.attributeValue("theme") != null) {
            themeColor = SchemeColorUtil.getThemeColor(eVar, Integer.parseInt(element.attributeValue("theme")));
        } else {
            themeColor = element.attributeValue("rgb") != null ? (int) Long.parseLong(element.attributeValue("rgb"), 16) : -1;
        }
        if (element.attributeValue("tint") == null) {
            return themeColor;
        }
        double d = Double.parseDouble(element.attributeValue("tint"));
        return Color.rgb(b.f(d, Color.red(themeColor) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.green(themeColor) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d, Color.blue(themeColor) & FunctionEval.FunctionID.EXTERNAL_FUNC));
    }

    public static RunAttr instance() {
        return kit;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 A[DONT_INVERT, PHI: r6
  0x0025: PHI (r6v3 int) = (r6v2 int), (r6v5 int) binds: [B:9:0x001b, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    private void setFontBold(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            int i10 = 0;
            if (((i2.b) eVar).b((short) 4, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 4, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 4, true);
                    if (iB != Integer.MIN_VALUE) {
                        i10 = iB != 1 ? 0 : 1;
                    }
                } else {
                    i10 = iB != 1 ? 0 : 1;
                }
                ((i2.b) eVar2).e((short) 4, i10);
            }
        }
    }

    private void setFontColor(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            if (((i2.b) eVar).b((short) 3, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 3, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 3, true);
                    if (iB == Integer.MIN_VALUE) {
                        iB = -16777216;
                    }
                }
                ((i2.b) eVar2).e((short) 3, iB);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 A[DONT_INVERT, PHI: r6
  0x0025: PHI (r6v3 int) = (r6v2 int), (r6v5 int) binds: [B:9:0x001b, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    private void setFontDoubleStrike(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            int i10 = 0;
            if (((i2.b) eVar).b((short) 7, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 7, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 7, true);
                    if (iB != Integer.MIN_VALUE) {
                        i10 = iB != 1 ? 0 : 1;
                    }
                } else {
                    i10 = iB != 1 ? 0 : 1;
                }
                ((i2.b) eVar2).e((short) 7, i10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 A[DONT_INVERT, PHI: r6
  0x0025: PHI (r6v3 int) = (r6v2 int), (r6v5 int) binds: [B:9:0x001b, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    private void setFontItalic(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            int i10 = 0;
            if (((i2.b) eVar).b((short) 5, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 5, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 5, true);
                    if (iB != Integer.MIN_VALUE) {
                        i10 = iB != 1 ? 0 : 1;
                    }
                } else {
                    i10 = iB != 1 ? 0 : 1;
                }
                ((i2.b) eVar2).e((short) 5, i10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026 A[PHI: r6
  0x0026: PHI (r6v3 int) = (r6v2 int), (r6v5 int) binds: [B:9:0x001c, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    private void setFontScript(i2.e eVar, i2.e eVar2) {
        int i10;
        if (eVar != null) {
            if (((i2.b) eVar).b((short) 10, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 10, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 10, true);
                    i10 = iB != Integer.MIN_VALUE ? iB : 0;
                }
                ((i2.b) eVar2).e((short) 10, i10);
            }
        }
    }

    private void setFontSize(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            if (((i2.b) eVar).b((short) 1, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 1, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 1, true);
                    if (iB == Integer.MIN_VALUE) {
                        iB = 12;
                    }
                }
                ((i2.b) eVar2).e((short) 1, iB);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 A[DONT_INVERT, PHI: r6
  0x0025: PHI (r6v3 int) = (r6v2 int), (r6v5 int) binds: [B:9:0x001b, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    private void setFontStrike(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            int i10 = 0;
            if (((i2.b) eVar).b((short) 6, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 6, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 6, true);
                    if (iB != Integer.MIN_VALUE) {
                        i10 = iB != 1 ? 0 : 1;
                    }
                } else {
                    i10 = iB != 1 ? 0 : 1;
                }
                ((i2.b) eVar2).e((short) 6, i10);
            }
        }
    }

    private void setFontTypeface(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            if (((i2.b) eVar).b((short) 2, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 2, true);
                if (iB == Integer.MIN_VALUE) {
                    i2.b bVar = null;
                    iB = bVar.b((short) 2, true);
                    if (iB == Integer.MIN_VALUE) {
                        iB = -1;
                    }
                }
                ((i2.b) eVar2).e((short) 2, iB);
            }
        }
    }

    private void setFontUnderline(i2.e eVar, i2.e eVar2) {
        int iV;
        if (eVar == null || !m.Z(eVar, (short) 8)) {
            return;
        }
        int iB = ((i2.b) eVar).b((short) 8, true);
        if (iB == Integer.MIN_VALUE) {
            throw null;
        }
        m.s0(eVar2, iB);
        if (m.Z(eVar, (short) 9)) {
            iV = m.W(null, eVar);
        } else if (!m.Z(eVar, (short) 3)) {
            return;
        } else {
            iV = m.V(null, eVar);
        }
        m.t0(eVar2, iV);
    }

    private void setHyperlinkID(i2.e eVar, i2.e eVar2) {
        if (eVar != null) {
            if (((i2.b) eVar).b((short) 12, true) != Integer.MIN_VALUE) {
                int iB = ((i2.b) eVar).b((short) 12, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = -1;
                }
                ((i2.b) eVar2).e((short) 12, iB);
            }
        }
    }

    public void dispose() {
        this.maxFontSize = 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x004a A[PHI: r0
  0x004a: PHI (r0v26 java.lang.String) = (r0v4 java.lang.String), (r0v5 java.lang.String) binds: [B:8:0x0048, B:13:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    public int getColor(e eVar, Element element) {
        double d;
        double d10;
        String strAttributeValue;
        if (element.element("srgbClr") != null) {
            return ((int) Long.parseLong(element.element("srgbClr").attributeValue("val"), 16)) | (-16777216);
        }
        if (element.element("schemeClr") == null) {
            if (element.element("sysClr") != null) {
                return Integer.parseInt(element.element("sysClr").attributeValue("lastClr"), 16) | (-16777216);
            }
            return -1;
        }
        Element element2 = element.element("schemeClr");
        int iIntValue = SchemeColorUtil.getSchemeColor(eVar).get(element2.attributeValue("val")).intValue();
        String str = "tint";
        double d11 = 100000.0d;
        if (element2.element("tint") != null) {
            d = Integer.parseInt(element2.element(str).attributeValue("val"));
            d10 = d / d11;
            iIntValue = Color.rgb(b.f(d10, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        } else {
            str = "lumOff";
            if (element2.element("lumOff") != null) {
                d = Integer.parseInt(element2.element(str).attributeValue("val"));
            } else if (element2.element("lumMod") != null) {
                d10 = (((double) Integer.parseInt(element2.element("lumMod").attributeValue("val"))) / 100000.0d) - 1.0d;
                iIntValue = Color.rgb(b.f(d10, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            } else if (element2.element("shade") != null) {
                d = -Integer.parseInt(element2.element("shade").attributeValue("val"));
                d11 = 200000.0d;
            }
            d10 = d / d11;
            iIntValue = Color.rgb(b.f(d10, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), b.f(d10, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        return (element2.element("alpha") == null || (strAttributeValue = element2.element("alpha").attributeValue("val")) == null) ? iIntValue : (iIntValue & 16777215) | (((int) ((Integer.parseInt(strAttributeValue) / 100000.0f) * 255.0f)) << 24);
    }

    public int getMaxFontSize() {
        return this.maxFontSize;
    }

    public boolean isSlide() {
        return this.slide;
    }

    public boolean isTable() {
        return this.table;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    public int processRun(c cVar, i iVar, Element element, i2.e eVar, int i10, int i11, int i12) {
        String text;
        String strReplace;
        int length;
        int i13;
        int i14 = i10;
        this.maxFontSize = 0;
        Element element2 = element.element("pPr");
        String str = "\n";
        String str2 = "br";
        String str3 = "fld";
        if (element.elements(ADRequestList.ORDER_R).size() == 0 && element.elements("fld").size() == 0 && element.elements("br").size() == 0) {
            h hVar = new h("\n");
            if (element2 != null) {
                element2 = element2.element("rPr");
            }
            setRunAttribute(cVar, element2 == null ? element.element("endParaRPr") : element2, hVar.f12266c, eVar, i11, i12, true);
            i2.e eVar2 = iVar.f12266c;
            int iB = ((i2.b) hVar.f12266c).b((short) 1, true);
            if (iB == Integer.MIN_VALUE) {
                int iB2 = ((i2.b) eVar2).b((short) 1, true);
                i13 = iB2 == Integer.MIN_VALUE ? 12 : iB2;
            } else {
                i13 = iB;
            }
            setMaxFontSize(i13);
            hVar.f12264a = i14;
            int i15 = i14 + 1;
            hVar.f12265b = i15;
            iVar.a(hVar);
            return i15;
        }
        Iterator itElementIterator = element.elementIterator();
        h hVar2 = null;
        while (itElementIterator.hasNext()) {
            Element element3 = (Element) itElementIterator.next();
            String name = element3.getName();
            if (name.equals(ADRequestList.ORDER_R) || name.equals(str3) || name.equals(str2)) {
                if (name.equals(str3) && element3.attributeValue("type") != null && element3.attributeValue("type").contains("datetime")) {
                    NumericFormatter numericFormatter = NumericFormatter.f2756b;
                    Date date = new Date(System.currentTimeMillis());
                    numericFormatter.getClass();
                    text = NumericFormatter.d("yyyy/m/d", date);
                } else {
                    Element element4 = element3.element("t");
                    if (name.equals(str2)) {
                        text = String.valueOf((char) 11);
                    } else {
                        text = element4 != null ? element4.getText() : null;
                    }
                }
                if (text != null && (length = (strReplace = text.replace((char) 160, ' ')).length()) > 0) {
                    h hVar3 = new h(strReplace);
                    setRunAttribute(cVar, element3.element("rPr"), hVar3.f12266c, eVar, i11, i12, str.equals(strReplace));
                    i2.e eVar3 = iVar.f12266c;
                    int iB3 = ((i2.b) hVar3.f12266c).b((short) 1, true);
                    if (iB3 == Integer.MIN_VALUE && (iB3 = ((i2.b) eVar3).b((short) 1, true)) == Integer.MIN_VALUE) {
                        iB3 = 12;
                    }
                    setMaxFontSize(iB3);
                    hVar3.f12264a = i14;
                    i14 += length;
                    hVar3.f12265b = i14;
                    iVar.a(hVar3);
                    hVar2 = hVar3;
                }
            }
            str3 = str3;
            str2 = str2;
            str = str;
        }
        String str4 = str;
        if (hVar2 == null) {
            return i14;
        }
        hVar2.a(hVar2.getText() + str4);
        return i14 + 1;
    }

    public void resetMaxFontSize() {
        this.maxFontSize = 0;
    }

    public void setMaxFontSize(int i10) {
        if (i10 > this.maxFontSize) {
            this.maxFontSize = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0134  */
    /* JADX WARN: Code duplicated, block: B:75:0x013c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x0153  */
    /* JADX WARN: Code duplicated, block: B:81:0x015b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x016b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:89:0x017f  */
    /* JADX WARN: Code duplicated, block: B:94:0x018d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0197  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a2 A[DONT_INVERT] */
    public void setRunAttribute(c cVar, Element element, i2.e eVar, i2.e eVar2, int i10, int i11, boolean z10) {
        i2.b bVar;
        int iA;
        Integer numValueOf;
        ReaderKit readerKitInstance;
        Element element2;
        int iIntValue;
        i2.b bVar2;
        String strAttributeValue;
        String strAttributeValue2;
        int i12;
        String strAttributeValue3;
        String strAttributeValue4;
        Element element3;
        int iIntValue2;
        Element element4;
        String strAttributeValue5;
        int i13;
        String strAttributeValue6;
        if (element != null) {
            if (element.attribute("sz") != null) {
                String strAttributeValue7 = element.attributeValue("sz");
                if (strAttributeValue7 != null && strAttributeValue7.length() > 0) {
                    ((i2.b) eVar).e((short) 1, (int) (Float.parseFloat(strAttributeValue7) / 100.0f));
                }
            } else {
                setFontSize(eVar2, eVar);
            }
            if (!z10) {
                Element element5 = element.element("latin");
                if (element5 == null && element.element("ea") == null) {
                    setFontTypeface(eVar2, eVar);
                } else {
                    if (element5 == null) {
                        element5 = element.element("ea");
                    }
                    String strAttributeValue8 = element5.attributeValue("typeface");
                    if (strAttributeValue8 != null && (iA = h2.c.f().a(strAttributeValue8)) >= 0) {
                        ((i2.b) eVar).e((short) 2, iA);
                    }
                }
                Element element6 = element.element("solidFill");
                if (element6 != null) {
                    readerKitInstance = ReaderKit.instance();
                } else {
                    Element element7 = element.element("gradFill");
                    if (element7 != null) {
                        Element element8 = element7.element("gsLst");
                        if (element8 != null) {
                            readerKitInstance = ReaderKit.instance();
                            element6 = element8.element("gs");
                        }
                        if (element.attribute("b") != null) {
                            strAttributeValue6 = element.attributeValue("b");
                            if (strAttributeValue6 != null && strAttributeValue6.length() > 0 && Integer.parseInt(strAttributeValue6) > 0) {
                                ((i2.b) eVar).e((short) 4, 1);
                            }
                        } else {
                            setFontBold(eVar2, eVar);
                        }
                        if (element.attribute("i") != null) {
                            strAttributeValue5 = element.attributeValue("i");
                            if (strAttributeValue5 != null && strAttributeValue5.length() > 0) {
                                if (Integer.parseInt(strAttributeValue5) > 0) {
                                    i13 = 1;
                                } else {
                                    i13 = 0;
                                }
                                ((i2.b) eVar).e((short) 5, i13);
                            }
                        } else {
                            setFontItalic(eVar2, eVar);
                        }
                        if (element.attribute("u") != null) {
                            strAttributeValue4 = element.attributeValue("u");
                            if (strAttributeValue4 != null && strAttributeValue4.length() > 0 && !strAttributeValue4.equalsIgnoreCase("none")) {
                                i2.b bVar3 = (i2.b) eVar;
                                bVar3.e((short) 8, 1);
                                element3 = element.element("uFill");
                                if (element3 == null && (element4 = element3.element("solidFill")) != null) {
                                    iIntValue2 = ReaderKit.instance().getColor(cVar, element4);
                                } else if (numValueOf != null) {
                                    iIntValue2 = numValueOf.intValue();
                                }
                                bVar3.e((short) 9, iIntValue2);
                            }
                        } else {
                            setFontUnderline(eVar2, eVar);
                        }
                        if (element.attribute("strike") != null) {
                            strAttributeValue3 = element.attributeValue("strike");
                            if (strAttributeValue3.equals("dblStrike")) {
                                ((i2.b) eVar).e((short) 7, 1);
                            } else if (strAttributeValue3.equals("sngStrike")) {
                                ((i2.b) eVar).e((short) 6, 1);
                            }
                        } else {
                            setFontStrike(eVar2, eVar);
                            setFontDoubleStrike(eVar2, eVar);
                        }
                        if (element.attribute("baseline") != null) {
                            strAttributeValue2 = element.attributeValue("baseline");
                            if (strAttributeValue2 != null && strAttributeValue2.length() > 0 && (i12 = Integer.parseInt(strAttributeValue2)) != 0) {
                                ((i2.b) eVar).e((short) 10, i12 > 0 ? 1 : 2);
                            }
                        } else {
                            setFontScript(eVar2, eVar);
                        }
                        element2 = element.element("hlinkClick");
                        if (element2 != null) {
                            if (cVar != null) {
                                iIntValue = ((Integer) cVar.f4832b.get("hlink")).intValue();
                            } else {
                                iIntValue = -16776961;
                            }
                            bVar2 = (i2.b) eVar;
                            bVar2.e((short) 3, iIntValue);
                            bVar2.e((short) 8, 1);
                            bVar2.e((short) 9, iIntValue);
                            strAttributeValue = element2.attributeValue(FacebookMediationAdapter.KEY_ID);
                            if (strAttributeValue != null && strAttributeValue.length() > 0) {
                                bVar2.e((short) 12, HyperlinkReader.instance().getLinkIndex(strAttributeValue));
                            }
                        } else {
                            setHyperlinkID(eVar2, eVar);
                        }
                    } else {
                        setFontColor(eVar2, eVar);
                    }
                    numValueOf = null;
                    if (element.attribute("b") != null) {
                        strAttributeValue6 = element.attributeValue("b");
                        if (strAttributeValue6 != null) {
                            ((i2.b) eVar).e((short) 4, 1);
                        }
                    } else {
                        setFontBold(eVar2, eVar);
                    }
                    if (element.attribute("i") != null) {
                        strAttributeValue5 = element.attributeValue("i");
                        if (strAttributeValue5 != null) {
                            if (Integer.parseInt(strAttributeValue5) > 0) {
                                i13 = 1;
                            } else {
                                i13 = 0;
                            }
                            ((i2.b) eVar).e((short) 5, i13);
                        }
                    } else {
                        setFontItalic(eVar2, eVar);
                    }
                    if (element.attribute("u") != null) {
                        strAttributeValue4 = element.attributeValue("u");
                        if (strAttributeValue4 != null) {
                            i2.b bVar4 = (i2.b) eVar;
                            bVar4.e((short) 8, 1);
                            element3 = element.element("uFill");
                            if (element3 == null) {
                                if (numValueOf != null) {
                                    iIntValue2 = numValueOf.intValue();
                                    bVar4.e((short) 9, iIntValue2);
                                }
                            } else if (numValueOf != null) {
                                iIntValue2 = numValueOf.intValue();
                                bVar4.e((short) 9, iIntValue2);
                            }
                        }
                    } else {
                        setFontUnderline(eVar2, eVar);
                    }
                    if (element.attribute("strike") != null) {
                        strAttributeValue3 = element.attributeValue("strike");
                        if (strAttributeValue3.equals("dblStrike")) {
                            ((i2.b) eVar).e((short) 7, 1);
                        } else if (strAttributeValue3.equals("sngStrike")) {
                            ((i2.b) eVar).e((short) 6, 1);
                        }
                    } else {
                        setFontStrike(eVar2, eVar);
                        setFontDoubleStrike(eVar2, eVar);
                    }
                    if (element.attribute("baseline") != null) {
                        strAttributeValue2 = element.attributeValue("baseline");
                        if (strAttributeValue2 != null) {
                            ((i2.b) eVar).e((short) 10, i12 > 0 ? 1 : 2);
                        }
                    } else {
                        setFontScript(eVar2, eVar);
                    }
                    element2 = element.element("hlinkClick");
                    if (element2 != null) {
                        if (cVar != null) {
                            iIntValue = ((Integer) cVar.f4832b.get("hlink")).intValue();
                        } else {
                            iIntValue = -16776961;
                        }
                        bVar2 = (i2.b) eVar;
                        bVar2.e((short) 3, iIntValue);
                        bVar2.e((short) 8, 1);
                        bVar2.e((short) 9, iIntValue);
                        strAttributeValue = element2.attributeValue(FacebookMediationAdapter.KEY_ID);
                        if (strAttributeValue != null) {
                            bVar2.e((short) 12, HyperlinkReader.instance().getLinkIndex(strAttributeValue));
                        }
                    } else {
                        setHyperlinkID(eVar2, eVar);
                    }
                }
                numValueOf = Integer.valueOf(readerKitInstance.getColor(cVar, element6));
                ((i2.b) eVar).e((short) 3, numValueOf.intValue());
                if (element.attribute("b") != null) {
                    strAttributeValue6 = element.attributeValue("b");
                    if (strAttributeValue6 != null) {
                        ((i2.b) eVar).e((short) 4, 1);
                    }
                } else {
                    setFontBold(eVar2, eVar);
                }
                if (element.attribute("i") != null) {
                    strAttributeValue5 = element.attributeValue("i");
                    if (strAttributeValue5 != null) {
                        if (Integer.parseInt(strAttributeValue5) > 0) {
                            i13 = 1;
                        } else {
                            i13 = 0;
                        }
                        ((i2.b) eVar).e((short) 5, i13);
                    }
                } else {
                    setFontItalic(eVar2, eVar);
                }
                if (element.attribute("u") != null) {
                    strAttributeValue4 = element.attributeValue("u");
                    if (strAttributeValue4 != null) {
                        i2.b bVar5 = (i2.b) eVar;
                        bVar5.e((short) 8, 1);
                        element3 = element.element("uFill");
                        if (element3 == null) {
                            if (numValueOf != null) {
                                iIntValue2 = numValueOf.intValue();
                                bVar5.e((short) 9, iIntValue2);
                            }
                        } else if (numValueOf != null) {
                            iIntValue2 = numValueOf.intValue();
                            bVar5.e((short) 9, iIntValue2);
                        }
                    }
                } else {
                    setFontUnderline(eVar2, eVar);
                }
                if (element.attribute("strike") != null) {
                    strAttributeValue3 = element.attributeValue("strike");
                    if (strAttributeValue3.equals("dblStrike")) {
                        ((i2.b) eVar).e((short) 7, 1);
                    } else if (strAttributeValue3.equals("sngStrike")) {
                        ((i2.b) eVar).e((short) 6, 1);
                    }
                } else {
                    setFontStrike(eVar2, eVar);
                    setFontDoubleStrike(eVar2, eVar);
                }
                if (element.attribute("baseline") != null) {
                    strAttributeValue2 = element.attributeValue("baseline");
                    if (strAttributeValue2 != null) {
                        ((i2.b) eVar).e((short) 10, i12 > 0 ? 1 : 2);
                    }
                } else {
                    setFontScript(eVar2, eVar);
                }
                element2 = element.element("hlinkClick");
                if (element2 != null) {
                    if (cVar != null) {
                        iIntValue = ((Integer) cVar.f4832b.get("hlink")).intValue();
                    } else {
                        iIntValue = -16776961;
                    }
                    bVar2 = (i2.b) eVar;
                    bVar2.e((short) 3, iIntValue);
                    bVar2.e((short) 8, 1);
                    bVar2.e((short) 9, iIntValue);
                    strAttributeValue = element2.attributeValue(FacebookMediationAdapter.KEY_ID);
                    if (strAttributeValue != null) {
                        bVar2.e((short) 12, HyperlinkReader.instance().getLinkIndex(strAttributeValue));
                    }
                } else {
                    setHyperlinkID(eVar2, eVar);
                }
            }
        } else if (eVar2 != null) {
            setFontSize(eVar2, eVar);
            if (!z10) {
                setFontTypeface(eVar2, eVar);
                setFontColor(eVar2, eVar);
                setFontBold(eVar2, eVar);
                setFontItalic(eVar2, eVar);
                setFontUnderline(eVar2, eVar);
                setFontStrike(eVar2, eVar);
                setFontDoubleStrike(eVar2, eVar);
                setFontScript(eVar2, eVar);
                setHyperlinkID(eVar2, eVar);
            }
        }
        i2.b bVar6 = (i2.b) eVar;
        bVar6.e((short) 14, i10);
        if (bVar6.b((short) 1, true) != Integer.MIN_VALUE) {
            return;
        }
        l lVarA = i2.m.f12281b.a(i11);
        if (lVarA != null && (bVar = lVarA.f12280c) != null) {
            if (bVar.b((short) 1, true) != Integer.MIN_VALUE) {
                return;
            }
        }
        if (this.table || !this.slide) {
            return;
        }
        bVar6.e((short) 1, 18);
    }

    public void setSlide(boolean z10) {
        this.slide = z10;
    }

    public void setTable(boolean z10) {
        this.table = z10;
    }

    public void setRunAttribute(d dVar, Element element, i2.e eVar, i2.e eVar2) {
        Element element2;
        if (element != null) {
            if (element.attribute("sz") != null) {
                String strAttributeValue = element.attributeValue("sz");
                if (strAttributeValue != null && strAttributeValue.length() > 0) {
                    ((i2.b) eVar).e((short) 1, (int) (Float.parseFloat(strAttributeValue) / 100.0f));
                }
            } else {
                setFontSize(eVar2, eVar);
            }
            Element element3 = element.element("solidFill");
            if (element3 != null) {
                ((i2.b) eVar).e((short) 3, getColor(dVar.f14675a, element3));
            } else {
                setFontColor(eVar2, eVar);
            }
            if (element.attribute("b") != null) {
                ((i2.b) eVar).e((short) 4, Integer.parseInt(element.attributeValue("b")) == 1 ? 1 : 0);
            } else {
                setFontBold(eVar2, eVar);
            }
            if (element.attribute("i") != null) {
                ((i2.b) eVar).e((short) 5, Integer.parseInt(element.attributeValue("i")) == 1 ? 1 : 0);
            } else {
                setFontItalic(eVar2, eVar);
            }
            if (element.attributeValue("u") != null && !element.attributeValue("u").equalsIgnoreCase("none")) {
                ((i2.b) eVar).e((short) 8, 1);
                Element element4 = element.element("uFill");
                if (element4 != null && (element2 = element4.element("solidFill")) != null) {
                    ((i2.b) eVar).e((short) 9, getColor(dVar.f14675a, element2));
                }
            } else {
                setFontUnderline(eVar2, eVar);
            }
            if (element.attribute("strike") != null) {
                String strAttributeValue2 = element.attributeValue("strike");
                if (strAttributeValue2.equals("dblStrike")) {
                    ((i2.b) eVar).e((short) 7, 1);
                } else if (strAttributeValue2.equals("sngStrike")) {
                    ((i2.b) eVar).e((short) 6, 1);
                }
            } else {
                setFontStrike(eVar2, eVar);
                setFontDoubleStrike(eVar2, eVar);
            }
            if (element.attribute("baseline") != null) {
                String strAttributeValue3 = element.attributeValue("baseline");
                if (strAttributeValue3 != null && !strAttributeValue3.equalsIgnoreCase("0")) {
                    ((i2.b) eVar).e((short) 10, Integer.parseInt(strAttributeValue3) > 0 ? 1 : 2);
                }
            } else {
                setFontScript(eVar2, eVar);
            }
            Element element5 = element.element("hlinkClick");
            if (element5 != null && element5.attribute(FacebookMediationAdapter.KEY_ID) != null) {
                String strAttributeValue4 = element5.attributeValue(FacebookMediationAdapter.KEY_ID);
                if (strAttributeValue4 == null || strAttributeValue4.length() <= 0) {
                    return;
                }
                ((i2.b) eVar).e((short) 3, -16776961);
                ((i2.b) eVar).e((short) 8, 1);
                ((i2.b) eVar).e((short) 9, -16776961);
                ((i2.b) eVar).e((short) 12, HyperlinkReader.instance().getLinkIndex(strAttributeValue4));
                return;
            }
        } else {
            if (eVar2 == null) {
                return;
            }
            setFontSize(eVar2, eVar);
            setFontColor(eVar2, eVar);
            setFontBold(eVar2, eVar);
            setFontItalic(eVar2, eVar);
            setFontUnderline(eVar2, eVar);
            setFontStrike(eVar2, eVar);
            setFontDoubleStrike(eVar2, eVar);
            setFontScript(eVar2, eVar);
        }
        setHyperlinkID(eVar2, eVar);
    }

    public void setRunAttribute(d dVar, a aVar, i2.e eVar, i2.e eVar2) {
        if (aVar != null) {
            e eVar3 = dVar.f14675a;
            ((i2.b) eVar).e((short) 1, (int) (aVar.f11737b + 0.5d));
            ((i2.b) eVar).e((short) 3, eVar3.g(aVar.f11739e, false));
            ((i2.b) eVar).e((short) 4, aVar.d ? 1 : 0);
            ((i2.b) eVar).e((short) 5, aVar.f11738c ? 1 : 0);
            ((i2.b) eVar).e((short) 8, aVar.f11741g);
            ((i2.b) eVar).e((short) 6, aVar.f11742h ? 1 : 0);
            return;
        }
        if (eVar2 != null) {
            setFontSize(eVar2, eVar);
            setFontColor(eVar2, eVar);
            setFontBold(eVar2, eVar);
            setFontItalic(eVar2, eVar);
            setFontUnderline(eVar2, eVar);
            setFontStrike(eVar2, eVar);
            setFontDoubleStrike(eVar2, eVar);
            setFontScript(eVar2, eVar);
            setHyperlinkID(eVar2, eVar);
        }
    }

    public void setRunAttribute(d dVar, n2.a aVar, i2.e eVar, i2.e eVar2) {
        if (aVar == null) {
            if (eVar2 != null) {
                setFontSize(eVar2, eVar);
                setFontColor(eVar2, eVar);
                setFontBold(eVar2, eVar);
                setFontItalic(eVar2, eVar);
                setFontUnderline(eVar2, eVar);
                setFontStrike(eVar2, eVar);
                setFontDoubleStrike(eVar2, eVar);
                setFontScript(eVar2, eVar);
                setHyperlinkID(eVar2, eVar);
                return;
            }
            return;
        }
        r2.e eVarC = aVar.c();
        e eVar3 = dVar.f14675a;
        a aVarH = eVar3.h(eVarC.f15694b);
        ((i2.b) eVar).e((short) 1, (int) (aVarH.f11737b + 0.5d));
        ((i2.b) eVar).e((short) 3, eVar3.g(aVarH.f11739e, false));
        ((i2.b) eVar).e((short) 4, aVarH.d ? 1 : 0);
        ((i2.b) eVar).e((short) 5, aVarH.f11738c ? 1 : 0);
        ((i2.b) eVar).e((short) 8, aVarH.f11741g);
        ((i2.b) eVar).e((short) 6, aVarH.f11742h ? 1 : 0);
    }

    public void setRunAttribute(e eVar, int i10, Element element, i2.e eVar2, i2.e eVar3) {
        if (element != null) {
            Element element2 = element.element("sz");
            if (element2 != null) {
                String strAttributeValue = element2.attributeValue("val");
                if (strAttributeValue != null && strAttributeValue.length() > 0) {
                    ((i2.b) eVar2).e((short) 1, (int) Float.parseFloat(strAttributeValue));
                }
            } else {
                setFontSize(eVar3, eVar2);
            }
            Element element3 = element.element("color");
            if (element3 != null) {
                ((i2.b) eVar2).e((short) 3, getRunPropColor(eVar, element3));
            } else {
                setFontColor(eVar3, eVar2);
            }
            if (element.element("b") != null) {
                ((i2.b) eVar2).e((short) 4, 1);
            } else {
                setFontBold(eVar3, eVar2);
            }
            if (element.element("i") != null) {
                ((i2.b) eVar2).e((short) 5, 1);
            } else {
                setFontItalic(eVar3, eVar2);
            }
            if (element.element("u") != null) {
                ((i2.b) eVar2).e((short) 8, 1);
            } else {
                setFontUnderline(eVar3, eVar2);
            }
            if (element.element("strike") != null) {
                ((i2.b) eVar2).e((short) 6, 1);
            } else {
                setFontStrike(eVar3, eVar2);
            }
            setFontDoubleStrike(eVar3, eVar2);
            Element element4 = element.element("vertAlign");
            if (element4 != null) {
                String strAttributeValue2 = element4.attributeValue("val");
                if (strAttributeValue2.equalsIgnoreCase("superscript")) {
                    ((i2.b) eVar2).e((short) 10, 1);
                } else if (strAttributeValue2.equalsIgnoreCase("subscript")) {
                    ((i2.b) eVar2).e((short) 10, 2);
                } else {
                    ((i2.b) eVar2).e((short) 10, 0);
                }
            } else {
                setFontScript(eVar3, eVar2);
            }
        } else {
            if (eVar3 == null) {
                return;
            }
            a aVarH = eVar.h(i10);
            if (aVarH != null) {
                ((i2.b) eVar2).e((short) 1, (int) aVarH.f11737b);
                ((i2.b) eVar2).e((short) 3, eVar.g(aVarH.f11739e, false));
                ((i2.b) eVar2).e((short) 4, aVarH.d ? 1 : 0);
                ((i2.b) eVar2).e((short) 5, aVarH.f11738c ? 1 : 0);
                ((i2.b) eVar2).e((short) 8, aVarH.f11741g);
                ((i2.b) eVar2).e((short) 6, aVarH.f11742h ? 1 : 0);
                setFontDoubleStrike(eVar3, eVar2);
                ((i2.b) eVar2).e((short) 10, aVarH.f11740f);
            } else {
                setFontSize(eVar3, eVar2);
                setFontColor(eVar3, eVar2);
                setFontBold(eVar3, eVar2);
                setFontItalic(eVar3, eVar2);
                setFontUnderline(eVar3, eVar2);
                setFontStrike(eVar3, eVar2);
                setFontDoubleStrike(eVar3, eVar2);
                setFontScript(eVar3, eVar2);
            }
        }
        setHyperlinkID(eVar3, eVar2);
    }
}
