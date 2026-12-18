package androidx.appcompat.widget.wps.fc.ppt.attribute;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AreaFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.ChartRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import androidx.appcompat.widget.wps.fc.ppt.bulletnumber.BulletNumberManage;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.system.g;
import c2.c;
import com.google.ads.ADRequestList;
import i2.a;
import i2.b;
import i2.e;
import i2.i;
import i2.k;
import i2.l;
import i2.m;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ParaAttr {
    public static final float POINT_PER_LINE_PER_FONTSIZE = 1.2f;
    private static ParaAttr kit = new ParaAttr();

    public static ParaAttr instance() {
        return kit;
    }

    public void processParaWithPct(Element element, e eVar) {
        Element element2;
        String strAttributeValue;
        Element element3;
        String strAttributeValue2;
        int maxFontSize = RunAttr.instance().getMaxFontSize();
        if (element != null) {
            Element element4 = element.element("spcBef");
            if (element4 != null && (element3 = element4.element("spcPct")) != null && element3.attribute("val") != null && (strAttributeValue2 = element3.attributeValue("val")) != null && strAttributeValue2.length() > 0) {
                ((b) eVar).e((short) 4100, (int) ((Integer.parseInt(strAttributeValue2) / 100000.0f) * maxFontSize * 1.2f * 20.0f));
            }
            Element element5 = element.element("spcAft");
            if (element5 == null || (element2 = element5.element("spcPct")) == null || element2.attribute("val") == null || (strAttributeValue = element2.attributeValue("val")) == null || strAttributeValue.length() <= 0) {
                return;
            }
            ((b) eVar).e((short) 4101, (int) ((Integer.parseInt(strAttributeValue) / 100000.0f) * maxFontSize * 1.2f * 20.0f));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:136:0x0249  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[PHI: r22
  0x010d: PHI (r22v10 androidx.appcompat.widget.wps.fc.dom4j.Element) = (r22v8 androidx.appcompat.widget.wps.fc.dom4j.Element), (r22v12 androidx.appcompat.widget.wps.fc.dom4j.Element) binds: [B:55:0x00f6, B:52:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    public int processParagraph(g gVar, c cVar, c2.b bVar, c2.g gVar2, k kVar, Element element, Element element2, String str, int i10) {
        int i11;
        int i12;
        Element element3;
        Element element4;
        int i13;
        int iB;
        int iB2;
        b bVar2;
        e eVar;
        Element element5;
        a aVar;
        e eVar2;
        Element element6;
        int iB3;
        String strAttributeValue;
        Element element7;
        String strAttributeValue2;
        String strAttributeValue3;
        Boolean bool = Boolean.FALSE;
        Element element8 = element2.element("bodyPr");
        int i14 = 100;
        if (element8 == null || (element7 = element8.element("normAutofit")) == null) {
            i11 = 0;
            i12 = 100;
        } else {
            if (element7.attribute("fontScale") != null && (strAttributeValue3 = element7.attributeValue("fontScale")) != null && strAttributeValue3.length() > 0) {
                i14 = Integer.parseInt(strAttributeValue3) / 1000;
            }
            if (element7.attribute("lnSpcReduction") == null || (strAttributeValue2 = element7.attributeValue("lnSpcReduction")) == null || strAttributeValue2.length() <= 0) {
                i12 = i14;
                i11 = 0;
            } else {
                i11 = Integer.parseInt(strAttributeValue2);
                i12 = i14;
            }
        }
        boolean zEquals = "subTitle".equals(str);
        Element element9 = element2.element("lstStyle");
        int i15 = 0;
        for (Element element10 : element2.elements("p")) {
            Element element11 = element10.element("pPr");
            boolean z10 = true;
            int i16 = (element11 == null || element11.attribute("lvl") == null || (strAttributeValue = element11.attributeValue("lvl")) == null || strAttributeValue.length() <= 0) ? 1 : Integer.parseInt(strAttributeValue) + 1;
            Boolean bool2 = bool;
            if (bVar != 0) {
                if (("title".equals(str) || "ctrTitle".equals(str) || "dt".equals(str) || "ftr".equals(str) || "sldNum".equals(str)) ? false : true) {
                    element3 = element11;
                    if (i10 > 0) {
                        element4 = element10;
                        c2.g gVar3 = (c2.g) bVar.f4827c.get(Integer.valueOf(i10));
                        if (gVar3 != null) {
                            iB3 = gVar3.b(i16);
                        }
                    } else {
                        element4 = element10;
                    }
                    iB3 = -1;
                } else {
                    element3 = element11;
                    c2.g gVar4 = (c2.g) bVar.f4826b.get(str);
                    if (gVar4 != null) {
                        iB3 = gVar4.b(i16);
                        element4 = element10;
                    } else {
                        element4 = element10;
                        iB3 = -1;
                    }
                }
                i13 = iB3;
            } else {
                element3 = element11;
                element4 = element10;
                i13 = -1;
            }
            if (cVar == 0) {
                iB = -1;
            } else {
                String str2 = "ctrTitle".equals(str) ? "title" : str;
                if (!(("title".equals(str2) || "ctrTitle".equals(str2) || "dt".equals(str2) || "ftr".equals(str2) || "sldNum".equals(str2)) ? false : true)) {
                    c2.g gVar5 = (c2.g) cVar.f4833c.get(str2);
                    if (gVar5 == null || (iB = gVar5.b(i16)) < 0) {
                        if ("title".equals(str2)) {
                            iB = -1;
                        } else {
                            iB = -1;
                        }
                    }
                } else if (i10 > 0) {
                    HashMap map = cVar.d;
                    c2.g gVar6 = (c2.g) map.get(Integer.valueOf(i10));
                    if (gVar6 == null) {
                        Iterator it = map.keySet().iterator();
                        if (it.hasNext()) {
                            gVar6 = (c2.g) map.get(it.next());
                        }
                    }
                    if (gVar6 == null || (iB = gVar6.b(i16)) < 0) {
                        c2.g gVar7 = cVar.f4836g;
                        if (gVar7 != null) {
                            iB = gVar7.b(i16);
                        } else {
                            iB = -1;
                        }
                    }
                } else {
                    iB = -1;
                }
            }
            if (iB >= 0 || gVar2 == null) {
                iB2 = iB;
            } else {
                bool2 = Boolean.TRUE;
                iB2 = gVar2.b(i16);
            }
            i iVar = new i();
            iVar.f12264a = i15;
            if (element9 != null) {
                String str3 = "defPPr";
                switch ((i16 > 0 || element9.element("defPPr") == null) ? i16 + 1 : i16) {
                    case 1:
                        element6 = element9.element(str3);
                        break;
                    case 2:
                        str3 = "lvl1pPr";
                        element6 = element9.element(str3);
                        break;
                    case 3:
                        str3 = "lvl2pPr";
                        element6 = element9.element(str3);
                        break;
                    case 4:
                        str3 = "lvl3pPr";
                        element6 = element9.element(str3);
                        break;
                    case 5:
                        str3 = "lvl4pPr";
                        element6 = element9.element(str3);
                        break;
                    case 6:
                        str3 = "lvl5pPr";
                        element6 = element9.element(str3);
                        break;
                    case 7:
                        str3 = "lvl6pPr";
                        element6 = element9.element(str3);
                        break;
                    case 8:
                        str3 = "lvl7pPr";
                        element6 = element9.element(str3);
                        break;
                    case 9:
                        str3 = "lvl8pPr";
                        element6 = element9.element(str3);
                        break;
                    case 10:
                        str3 = "lvl9pPr";
                        element6 = element9.element(str3);
                        break;
                    default:
                        element6 = null;
                        break;
                }
                if (element6 != null) {
                    b bVar3 = new b();
                    Element element12 = element6;
                    setParaAttribute(gVar, element6, bVar3, null, -1, -1, 0, true, zEquals);
                    RunAttr.instance().setRunAttribute(cVar, element12.element("defRPr"), bVar3, null, 100, -1, false);
                    processParaWithPct(element12, bVar3);
                    bVar2 = bVar3;
                } else {
                    bVar2 = null;
                }
            } else {
                bVar2 = null;
            }
            int i17 = i13;
            if (bVar2 == null && i17 > 0) {
                l lVarA = m.f12281b.a(i17);
                if (lVarA != null) {
                    bVar2 = lVarA.f12280c;
                }
            } else if (bVar2 != null || element == null) {
                if (bool2.booleanValue() && bVar2 == null && gVar2 != null) {
                    Hashtable hashtable = gVar2.d;
                    String str4 = hashtable != null ? (String) hashtable.get(Integer.valueOf(i16)) : null;
                    if (str4 != null) {
                        b bVar4 = new b();
                        bVar4.e((short) 3, ((Integer) cVar.f4832b.get(str4)).intValue());
                        eVar = bVar4;
                    }
                }
                int iProcessRun = RunAttr.instance().processRun(cVar, iVar, element4, eVar, i15, i12, iB2);
                element5 = element4;
                if (element5.elements(ADRequestList.ORDER_R).size() == 0 || element5.elements("fld").size() != 0) {
                    aVar = iVar;
                    eVar2 = aVar.f12266c;
                } else {
                    aVar = iVar;
                    eVar2 = aVar.f12266c;
                    z10 = false;
                }
                e eVar3 = eVar;
                a aVar2 = aVar;
                setParaAttribute(gVar, element3, eVar2, eVar3, i17, iB2, i11, z10, zEquals);
                processParaWithPct(element3, aVar2.f12266c);
                aVar2.f12265b = iProcessRun;
                kVar.a(aVar2);
                i15 = iProcessRun;
                bool = bool2;
                element9 = element9;
            } else {
                Element element13 = element.element("fontRef");
                if (element13.elements().size() > 0) {
                    int color = ReaderKit.instance().getColor(cVar, element13);
                    bVar2 = new b();
                    bVar2.e((short) 3, color);
                }
            }
            eVar = bVar2;
            int iProcessRun2 = RunAttr.instance().processRun(cVar, iVar, element4, eVar, i15, i12, iB2);
            element5 = element4;
            if (element5.elements(ADRequestList.ORDER_R).size() == 0) {
                aVar = iVar;
                eVar2 = aVar.f12266c;
            } else {
                aVar = iVar;
                eVar2 = aVar.f12266c;
            }
            e eVar4 = eVar;
            a aVar3 = aVar;
            setParaAttribute(gVar, element3, eVar2, eVar4, i17, iB2, i11, z10, zEquals);
            processParaWithPct(element3, aVar3.f12266c);
            aVar3.f12265b = iProcessRun2;
            kVar.a(aVar3);
            i15 = iProcessRun2;
            bool = bool2;
            element9 = element9;
        }
        int i18 = i15;
        BulletNumberManage.instance().clearData();
        RunAttr.instance().setMaxFontSize(0);
        return i18;
    }

    public void setParaAfter(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 4101, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 4101, true);
                ((b) eVar2).e((short) 4101, iB != Integer.MIN_VALUE ? iB : 0);
            }
        }
    }

    public void setParaAlign(e eVar, String str) {
        b bVar;
        int i10;
        if (str.equals("l")) {
            bVar = (b) eVar;
            i10 = 0;
        } else if (str.equals("ctr")) {
            bVar = (b) eVar;
            i10 = 1;
        } else {
            if (!str.equals(ADRequestList.ORDER_R)) {
                return;
            }
            bVar = (b) eVar;
            i10 = 2;
        }
        bVar.e(DataFormatRecord.sid, i10);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:109:0x020f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0213  */
    /* JADX WARN: Code duplicated, block: B:113:0x021c  */
    /* JADX WARN: Code duplicated, block: B:114:0x021e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0221  */
    /* JADX WARN: Code duplicated, block: B:119:0x0228 A[PHI: r6
  0x0228: PHI (r6v11 int) = (r6v10 int), (r6v14 int) binds: [B:129:0x023f, B:117:0x0225] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x022a  */
    /* JADX WARN: Code duplicated, block: B:121:0x022c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0236  */
    /* JADX WARN: Code duplicated, block: B:126:0x0238  */
    /* JADX WARN: Code duplicated, block: B:128:0x023b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0246 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x026d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x0279 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0287  */
    /* JADX WARN: Code duplicated, block: B:151:0x028f  */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2 A[PHI: r9
  0x01c2: PHI (r9v4 int) = (r9v3 int), (r9v5 int) binds: [B:97:0x01d9, B:85:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01db  */
    public void setParaAttribute(g gVar, Element element, e eVar, e eVar2, int i10, int i11, int i12, boolean z10, boolean z11) {
        l lVarA;
        int i13;
        b bVar;
        boolean z12;
        int iB;
        int iA;
        b bVar2;
        boolean z13;
        b bVar3;
        boolean z14;
        int iB2;
        b bVar4;
        boolean z15;
        int iAddBulletNumber;
        int i14;
        String strAttributeValue;
        String strAttributeValue2;
        String strAttributeValue3;
        String strAttributeValue4;
        if (element != null) {
            if (element.attribute("algn") != null) {
                setParaAlign(eVar, element.attributeValue("algn"));
            } else {
                setParaHorizontalAlign(eVar2, eVar);
            }
            Element element2 = element.element("spcBef");
            if (element2 != null) {
                Element element3 = element2.element("spcPts");
                if (element3 != null && element3.attribute("val") != null && (strAttributeValue4 = element3.attributeValue("val")) != null && strAttributeValue4.length() > 0) {
                    ((b) eVar).e((short) 4100, (int) ((Integer.parseInt(strAttributeValue4) / 100) * 20.0f));
                }
            } else {
                setParaBefore(eVar2, eVar);
            }
            Element element4 = element.element("spcAft");
            if (element4 != null) {
                Element element5 = element4.element("spcPts");
                if (element5 != null && element5.attribute("val") != null && (strAttributeValue3 = element5.attributeValue("val")) != null && strAttributeValue3.length() > 0) {
                    ((b) eVar).e((short) 4101, (int) ((Integer.parseInt(strAttributeValue3) / 100) * 20.0f));
                }
            } else {
                setParaAfter(eVar2, eVar);
            }
            Element element6 = element.element("lnSpc");
            if (element6 != null) {
                Element element7 = element6.element("spcPts");
                if (element7 != null && element7.attribute("val") != null && (strAttributeValue2 = element7.attributeValue("val")) != null && strAttributeValue2.length() > 0) {
                    b bVar5 = (b) eVar;
                    bVar5.e(AreaFormatRecord.sid, 4);
                    bVar5.e((short) 4105, (int) (((int) ((Integer.parseInt(strAttributeValue2) / 100) * 20.0f)) * 100.0f));
                }
                Element element8 = element6.element("spcPct");
                if (element8 != null && element8.attribute("val") != null && (strAttributeValue = element8.attributeValue("val")) != null && strAttributeValue.length() > 0) {
                    ((b) eVar).e(AreaFormatRecord.sid, 5);
                    i14 = Integer.parseInt(strAttributeValue);
                    ((b) eVar).e((short) 4105, (int) (((i14 - i12) / 100000.0f) * 100.0f));
                }
                lVarA = m.f12281b.a(i11);
                i13 = 0;
                if (element == null && element.attribute("marL") != null) {
                    String strAttributeValue5 = element.attributeValue("marL");
                    if (strAttributeValue5 == null || strAttributeValue5.length() <= 0) {
                        iA = 0;
                    } else {
                        float f10 = Integer.parseInt(strAttributeValue5);
                        boolean z16 = x1.a.f18666a;
                        iA = (int) a.a.a(f10, 72.0f, 914400.0f, 20.0f);
                        ((b) eVar).e(ChartRecord.sid, iA);
                        ((b) eVar).e(UnitsRecord.sid, iA);
                    }
                } else if (eVar2 != null) {
                    bVar2 = (b) eVar2;
                    if (bVar2.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        iB = bVar2.b(ChartRecord.sid, true);
                        if (iB == Integer.MIN_VALUE) {
                            iA = 0;
                        } else {
                            iA = iB;
                        }
                        ((b) eVar).e(UnitsRecord.sid, iA);
                    } else {
                        iA = 0;
                    }
                } else {
                    if (lVarA != null && (bVar = lVarA.f12280c) != null) {
                        if (bVar.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            iB = bVar.b(ChartRecord.sid, true);
                            if (iB == Integer.MIN_VALUE) {
                                iA = 0;
                            } else {
                                iA = iB;
                            }
                            ((b) eVar).e(UnitsRecord.sid, iA);
                        }
                    }
                    iA = 0;
                }
                if (element == null && element.attribute("indent") != null) {
                    String strAttributeValue6 = element.attributeValue("indent");
                    if (strAttributeValue6 != null && strAttributeValue6.length() > 0) {
                        float f11 = Integer.parseInt(strAttributeValue6);
                        boolean z17 = x1.a.f18666a;
                        setSpecialIndent(eVar, iA, (int) a.a.a(f11, 72.0f, 914400.0f, 20.0f), true);
                    }
                } else if (eVar2 != null) {
                    bVar4 = (b) eVar2;
                    if (bVar4.b((short) 4104, true) != Integer.MIN_VALUE) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        iB2 = bVar4.b((short) 4104, true);
                        if (iB2 != Integer.MIN_VALUE) {
                            i13 = iB2;
                        }
                        setSpecialIndent(eVar, iA, i13, true);
                    }
                } else if (lVarA != null && (bVar3 = lVarA.f12280c) != null) {
                    if (bVar3.b((short) 4104, true) != Integer.MIN_VALUE) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        iB2 = bVar3.b((short) 4104, true);
                        if (iB2 != Integer.MIN_VALUE) {
                            i13 = iB2;
                        }
                        setSpecialIndent(eVar, iA, i13, true);
                    }
                }
                if (z10 && (element == null || element.element("buNone") == null)) {
                    iAddBulletNumber = BulletNumberManage.instance().addBulletNumber(gVar, -1, element);
                    if (iAddBulletNumber == -1 && eVar2 != null && (iAddBulletNumber = ((b) eVar2).b((short) 4110, true)) == Integer.MIN_VALUE) {
                        iAddBulletNumber = -1;
                    }
                    if (iAddBulletNumber == -1 && i10 >= 0) {
                        iAddBulletNumber = BulletNumberManage.instance().getBulletID(i10);
                    }
                    if (iAddBulletNumber == -1 && i11 > 0 && !z11) {
                        iAddBulletNumber = BulletNumberManage.instance().getBulletID(i11);
                    }
                    if (iAddBulletNumber >= 0) {
                        ((b) eVar).e((short) 4110, iAddBulletNumber);
                    }
                }
                if (i11 > 0) {
                    ((b) eVar).e((short) 4096, i11);
                }
            }
            if (i12 > 0) {
                ((b) eVar).e(AreaFormatRecord.sid, 5);
                i14 = 100000;
                ((b) eVar).e((short) 4105, (int) (((i14 - i12) / 100000.0f) * 100.0f));
            } else {
                setParaLineSpace(eVar2, eVar);
            }
            if (element.attribute("marR") != null) {
                String strAttributeValue7 = element.attributeValue("marR");
                if (strAttributeValue7 != null && strAttributeValue7.length() > 0) {
                    float f12 = Integer.parseInt(strAttributeValue7);
                    boolean z18 = x1.a.f18666a;
                    ((b) eVar).e(SeriesRecord.sid, (int) a.a.a(f12, 72.0f, 914400.0f, 20.0f));
                }
            }
            lVarA = m.f12281b.a(i11);
            i13 = 0;
            if (element == null) {
                if (eVar2 != null) {
                    bVar2 = (b) eVar2;
                    if (bVar2.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        iB = bVar2.b(ChartRecord.sid, true);
                        if (iB == Integer.MIN_VALUE) {
                            iA = 0;
                        } else {
                            iA = iB;
                        }
                        ((b) eVar).e(UnitsRecord.sid, iA);
                    } else {
                        iA = 0;
                    }
                } else {
                    if (lVarA != null) {
                        if (bVar.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            iB = bVar.b(ChartRecord.sid, true);
                            if (iB == Integer.MIN_VALUE) {
                                iA = 0;
                            } else {
                                iA = iB;
                            }
                            ((b) eVar).e(UnitsRecord.sid, iA);
                        }
                    }
                    iA = 0;
                }
            } else if (eVar2 != null) {
                bVar2 = (b) eVar2;
                if (bVar2.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    iB = bVar2.b(ChartRecord.sid, true);
                    if (iB == Integer.MIN_VALUE) {
                        iA = 0;
                    } else {
                        iA = iB;
                    }
                    ((b) eVar).e(UnitsRecord.sid, iA);
                } else {
                    iA = 0;
                }
            } else {
                if (lVarA != null) {
                    if (bVar.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        iB = bVar.b(ChartRecord.sid, true);
                        if (iB == Integer.MIN_VALUE) {
                            iA = 0;
                        } else {
                            iA = iB;
                        }
                        ((b) eVar).e(UnitsRecord.sid, iA);
                    }
                }
                iA = 0;
            }
            if (element == null) {
                if (eVar2 != null) {
                    bVar4 = (b) eVar2;
                    if (bVar4.b((short) 4104, true) != Integer.MIN_VALUE) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        iB2 = bVar4.b((short) 4104, true);
                        if (iB2 != Integer.MIN_VALUE) {
                            i13 = iB2;
                        }
                        setSpecialIndent(eVar, iA, i13, true);
                    }
                } else if (lVarA != null) {
                    if (bVar3.b((short) 4104, true) != Integer.MIN_VALUE) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        iB2 = bVar3.b((short) 4104, true);
                        if (iB2 != Integer.MIN_VALUE) {
                            i13 = iB2;
                        }
                        setSpecialIndent(eVar, iA, i13, true);
                    }
                }
            } else if (eVar2 != null) {
                bVar4 = (b) eVar2;
                if (bVar4.b((short) 4104, true) != Integer.MIN_VALUE) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (z15) {
                    iB2 = bVar4.b((short) 4104, true);
                    if (iB2 != Integer.MIN_VALUE) {
                        i13 = iB2;
                    }
                    setSpecialIndent(eVar, iA, i13, true);
                }
            } else if (lVarA != null) {
                if (bVar3.b((short) 4104, true) != Integer.MIN_VALUE) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    iB2 = bVar3.b((short) 4104, true);
                    if (iB2 != Integer.MIN_VALUE) {
                        i13 = iB2;
                    }
                    setSpecialIndent(eVar, iA, i13, true);
                }
            }
            if (z10) {
                iAddBulletNumber = BulletNumberManage.instance().addBulletNumber(gVar, -1, element);
                if (iAddBulletNumber == -1) {
                    iAddBulletNumber = -1;
                }
                if (iAddBulletNumber == -1) {
                    iAddBulletNumber = BulletNumberManage.instance().getBulletID(i10);
                }
                if (iAddBulletNumber == -1) {
                    iAddBulletNumber = BulletNumberManage.instance().getBulletID(i11);
                }
                if (iAddBulletNumber >= 0) {
                    ((b) eVar).e((short) 4110, iAddBulletNumber);
                }
            }
            if (i11 > 0) {
                ((b) eVar).e((short) 4096, i11);
            }
        }
        setParaHorizontalAlign(eVar2, eVar);
        setParaBefore(eVar2, eVar);
        setParaAfter(eVar2, eVar);
        if (i12 > 0) {
            b bVar6 = (b) eVar;
            bVar6.e(AreaFormatRecord.sid, 5);
            bVar6.e((short) 4105, (int) (((100000 - i12) / 100000.0f) * 100.0f));
        } else {
            setParaLineSpace(eVar2, eVar);
        }
        setParaIndentLeft(eVar2, eVar);
        setParaIndentRight(eVar2, eVar);
        lVarA = m.f12281b.a(i11);
        i13 = 0;
        if (element == null) {
            if (eVar2 != null) {
                bVar2 = (b) eVar2;
                if (bVar2.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    iB = bVar2.b(ChartRecord.sid, true);
                    if (iB == Integer.MIN_VALUE) {
                        iA = 0;
                    } else {
                        iA = iB;
                    }
                    ((b) eVar).e(UnitsRecord.sid, iA);
                } else {
                    iA = 0;
                }
            } else {
                if (lVarA != null) {
                    if (bVar.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        iB = bVar.b(ChartRecord.sid, true);
                        if (iB == Integer.MIN_VALUE) {
                            iA = 0;
                        } else {
                            iA = iB;
                        }
                        ((b) eVar).e(UnitsRecord.sid, iA);
                    }
                }
                iA = 0;
            }
        } else if (eVar2 != null) {
            bVar2 = (b) eVar2;
            if (bVar2.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                iB = bVar2.b(ChartRecord.sid, true);
                if (iB == Integer.MIN_VALUE) {
                    iA = 0;
                } else {
                    iA = iB;
                }
                ((b) eVar).e(UnitsRecord.sid, iA);
            } else {
                iA = 0;
            }
        } else {
            if (lVarA != null) {
                if (bVar.b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    iB = bVar.b(ChartRecord.sid, true);
                    if (iB == Integer.MIN_VALUE) {
                        iA = 0;
                    } else {
                        iA = iB;
                    }
                    ((b) eVar).e(UnitsRecord.sid, iA);
                }
            }
            iA = 0;
        }
        if (element == null) {
            if (eVar2 != null) {
                bVar4 = (b) eVar2;
                if (bVar4.b((short) 4104, true) != Integer.MIN_VALUE) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (z15) {
                    iB2 = bVar4.b((short) 4104, true);
                    if (iB2 != Integer.MIN_VALUE) {
                        i13 = iB2;
                    }
                    setSpecialIndent(eVar, iA, i13, true);
                }
            } else if (lVarA != null) {
                if (bVar3.b((short) 4104, true) != Integer.MIN_VALUE) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    iB2 = bVar3.b((short) 4104, true);
                    if (iB2 != Integer.MIN_VALUE) {
                        i13 = iB2;
                    }
                    setSpecialIndent(eVar, iA, i13, true);
                }
            }
        } else if (eVar2 != null) {
            bVar4 = (b) eVar2;
            if (bVar4.b((short) 4104, true) != Integer.MIN_VALUE) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                iB2 = bVar4.b((short) 4104, true);
                if (iB2 != Integer.MIN_VALUE) {
                    i13 = iB2;
                }
                setSpecialIndent(eVar, iA, i13, true);
            }
        } else if (lVarA != null) {
            if (bVar3.b((short) 4104, true) != Integer.MIN_VALUE) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                iB2 = bVar3.b((short) 4104, true);
                if (iB2 != Integer.MIN_VALUE) {
                    i13 = iB2;
                }
                setSpecialIndent(eVar, iA, i13, true);
            }
        }
        if (z10) {
            iAddBulletNumber = BulletNumberManage.instance().addBulletNumber(gVar, -1, element);
            if (iAddBulletNumber == -1) {
                iAddBulletNumber = -1;
            }
            if (iAddBulletNumber == -1) {
                iAddBulletNumber = BulletNumberManage.instance().getBulletID(i10);
            }
            if (iAddBulletNumber == -1) {
                iAddBulletNumber = BulletNumberManage.instance().getBulletID(i11);
            }
            if (iAddBulletNumber >= 0) {
                ((b) eVar).e((short) 4110, iAddBulletNumber);
            }
        }
        if (i11 > 0) {
            ((b) eVar).e((short) 4096, i11);
        }
    }

    public void setParaBefore(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 4100, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 4100, true);
                ((b) eVar2).e((short) 4100, iB != Integer.MIN_VALUE ? iB : 0);
            }
        }
    }

    public void setParaHorizontalAlign(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b(DataFormatRecord.sid, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b(DataFormatRecord.sid, true);
                ((b) eVar2).e(DataFormatRecord.sid, iB != Integer.MIN_VALUE ? iB : 0);
            }
        }
    }

    public void setParaIndentLeft(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b(UnitsRecord.sid, true);
                ((b) eVar2).e(UnitsRecord.sid, iB != Integer.MIN_VALUE ? iB : 0);
            }
        }
    }

    public void setParaIndentRight(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b(SeriesRecord.sid, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b(SeriesRecord.sid, true);
                ((b) eVar2).e(SeriesRecord.sid, iB != Integer.MIN_VALUE ? iB : 0);
            }
        }
    }

    public void setParaLineSpace(e eVar, e eVar2) {
        if (eVar != null) {
            if (a.m.Z(eVar, AreaFormatRecord.sid)) {
                int iB = ((b) eVar).b(AreaFormatRecord.sid, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = 1;
                }
                ((b) eVar2).e(AreaFormatRecord.sid, iB);
            }
            if (a.m.Z(eVar, (short) 4105)) {
                int iB2 = ((b) eVar).b((short) 4105, true);
                a.m.w0(eVar2, iB2 == Integer.MIN_VALUE ? 1.0f : iB2 / 100.0f);
            }
        }
    }

    public void setParaSpecialIndent(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 4104, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 4104, true);
                ((b) eVar2).e((short) 4104, iB != Integer.MIN_VALUE ? iB : 0);
            }
        }
    }

    public void setSpecialIndent(e eVar, int i10, int i11, boolean z10) {
        if (i11 < 0 && Math.abs(i11) > i10) {
            i11 = -i10;
        }
        ((b) eVar).e((short) 4104, i11);
        if (!z10 || i11 >= 0) {
            return;
        }
        ((b) eVar).e(UnitsRecord.sid, i10 + i11);
    }

    public void setParaAttribute(r2.e eVar, e eVar2, e eVar3) {
        b bVar;
        int i10;
        if (eVar == null || eVar3 == null) {
            if (eVar3 != null) {
                setParaHorizontalAlign(eVar3, eVar2);
                setParaBefore(eVar3, eVar2);
                setParaAfter(eVar3, eVar2);
                setParaLineSpace(eVar3, eVar2);
                return;
            }
            return;
        }
        int iJ = eVar.j() * 34;
        switch (eVar.i()) {
            case 0:
            case 1:
                int iRound = Math.round(iJ * x1.a.f18673i);
                b bVar2 = (b) eVar3;
                bVar2.e(UnitsRecord.sid, iRound);
                bVar2.e(SeriesRecord.sid, 0);
                ((b) eVar2).e(DataFormatRecord.sid, 0);
                break;
            case 2:
            case 4:
            case 5:
            case 6:
                bVar = (b) eVar2;
                i10 = 1;
                bVar.e(DataFormatRecord.sid, i10);
                break;
            case 3:
                b bVar3 = (b) eVar3;
                bVar3.e(UnitsRecord.sid, 0);
                bVar3.e(SeriesRecord.sid, Math.round(iJ * x1.a.f18673i));
                bVar = (b) eVar2;
                i10 = 2;
                bVar.e(DataFormatRecord.sid, i10);
                break;
        }
        setParaBefore(eVar3, eVar2);
        setParaAfter(eVar3, eVar2);
        setParaLineSpace(eVar3, eVar2);
        setParaIndentLeft(eVar3, eVar2);
        setParaIndentRight(eVar3, eVar2);
        setParaSpecialIndent(eVar3, eVar2);
    }
}
