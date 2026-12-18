package androidx.appcompat.widget.wps.fc.ppt.bulletnumber;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
public class BulletNumberManage {
    private static BulletNumberManage kit;
    private Map<Integer, Integer> lvlFmt = new HashMap();
    private Map<Integer, Integer> lvlStartAt = new HashMap();
    private Map<Integer, Integer> lvlNum = new HashMap();
    private Map<Integer, Integer> styleBulletIDs = new HashMap();
    private Map<String, Integer> bulletIDs = new HashMap();

    private int convertedNumberFormat(int i10) {
        if (i10 != 18) {
            if (i10 == 38) {
                return 39;
            }
            switch (i10) {
                case 0:
                    return 4;
                case 1:
                    return 3;
                case 2:
                    return 6;
                case 3:
                default:
                    return 0;
                case 4:
                    return 13;
                case 5:
                    return 8;
                case 6:
                    return 2;
                case 7:
                    return 1;
                case 8:
                    return 15;
                case 9:
                    return 10;
                case 10:
                    return 14;
                case 11:
                    return 9;
                case 12:
                    return 11;
                case 13:
                    break;
                case 14:
                    return 12;
                case 15:
                    return 7;
            }
        }
        return 5;
    }

    private int convertedNumberFormat(String str) {
        if ("arabicPeriod".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("romanUcPeriod".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("romanLcPeriod".equalsIgnoreCase(str)) {
            return 2;
        }
        if ("alphaUcPeriod".equalsIgnoreCase(str)) {
            return 3;
        }
        if ("alphaLcPeriod".equalsIgnoreCase(str)) {
            return 4;
        }
        if ("arabicPlain".equalsIgnoreCase(str) || "circleNumDbPlain".equalsIgnoreCase(str)) {
            return 5;
        }
        if ("arabicParenR".equalsIgnoreCase(str)) {
            return 6;
        }
        if ("romanUcParenR".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("romanLcParenR".equalsIgnoreCase(str)) {
            return 8;
        }
        if ("alphaUcParenR".equalsIgnoreCase(str)) {
            return 9;
        }
        if ("alphaLcParenR".equalsIgnoreCase(str)) {
            return 10;
        }
        if ("arabicParenBoth".equalsIgnoreCase(str)) {
            return 11;
        }
        if ("romanUcParentBoth".equalsIgnoreCase(str)) {
            return 12;
        }
        if ("romanLcParenBoth".equalsIgnoreCase(str)) {
            return 13;
        }
        if ("alphaUcParenBoth".equalsIgnoreCase(str)) {
            return 14;
        }
        if ("alphaLcParenBoth".equalsIgnoreCase(str)) {
            return 15;
        }
        return "ea1JpnChsDbPeriod".equalsIgnoreCase(str) ? 39 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0035  */
    private char converterNumberChar(int i10) {
        if (i10 == 8226 || i10 == 108 || i10 == 112) {
            i10 = 9679;
        } else if (i10 == 110 || i10 == 167) {
            i10 = 9632;
        } else if (i10 == 117) {
            i10 = 9670;
        } else if (i10 == 252) {
            i10 = 8730;
        } else if (i10 == 216) {
            i10 = 9733;
        } else if (i10 != 8211) {
            i10 = 9679;
        }
        return (char) i10;
    }

    private String getBulletText(Element element) {
        String strAttributeValue;
        String strAttributeValue2;
        String strAttributeValue3;
        if (element == null || element.element("buNone") != null) {
            return null;
        }
        int i10 = (element.attribute("lvl") == null || (strAttributeValue3 = element.attributeValue("lvl")) == null || strAttributeValue3.length() <= 0) ? 0 : Integer.parseInt(strAttributeValue3);
        Element element2 = element.element("buAutoNum");
        if (element2 != null) {
            return getText(i10, convertedNumberFormat(element2.attributeValue("type")), (element2.attribute("startAt") == null || (strAttributeValue2 = element2.attributeValue("startAt")) == null || strAttributeValue2.length() <= 0) ? 1 : Integer.parseInt(strAttributeValue2));
        }
        Element element3 = element.element("buBlip");
        if (element3 != null) {
            if (element3.element("blip") == null || element3.element("blip").attributeValue("embed") == null) {
                return null;
            }
            char cConverterNumberChar = converterNumberChar(108);
            Integer num = this.lvlFmt.get(Integer.valueOf(i10));
            if (num == null || num.intValue() != cConverterNumberChar) {
                if (num != null && i10 == 0) {
                    this.lvlFmt.clear();
                    this.lvlStartAt.clear();
                    this.lvlNum.clear();
                }
                this.lvlFmt.put(Integer.valueOf(i10), Integer.valueOf(cConverterNumberChar));
            }
            return String.valueOf(cConverterNumberChar);
        }
        Element element4 = element.element("buChar");
        if (element4 == null || element4.attribute("char") == null || (strAttributeValue = element4.attributeValue("char")) == null || strAttributeValue.length() <= 0) {
            return null;
        }
        char cConverterNumberChar2 = converterNumberChar(strAttributeValue.charAt(0));
        Integer num2 = this.lvlFmt.get(Integer.valueOf(i10));
        if (num2 == null || num2.intValue() != cConverterNumberChar2) {
            if (num2 != null && i10 == 0) {
                this.lvlFmt.clear();
                this.lvlStartAt.clear();
                this.lvlNum.clear();
            }
            this.lvlFmt.put(Integer.valueOf(i10), Integer.valueOf(cConverterNumberChar2));
        }
        return String.valueOf(cConverterNumberChar2);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    private String getText(int i10, int i11, int i12) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        Integer num = this.lvlFmt.get(Integer.valueOf(i10));
        int i13 = 1;
        if (num != null && num.intValue() == i11) {
            Integer num2 = this.lvlStartAt.get(Integer.valueOf(i10));
            if (num2 != null && num2.intValue() == i12) {
                i12 = this.lvlNum.get(Integer.valueOf(i10)).intValue() + 1;
            }
            this.lvlNum.put(Integer.valueOf(i10), Integer.valueOf(i12));
            if (i11 != 5 || i11 == 6 || i11 == 11) {
                i13 = 0;
            } else if (i11 != 7 && i11 != 12) {
                if (i11 != 8 || i11 == 13) {
                    i13 = 2;
                } else if (i11 == 9 || i11 == 14) {
                    i13 = 3;
                } else {
                    i13 = (i11 == 10 || i11 == 15) ? 4 : i11;
                }
            }
            if (i11 >= 11 && i11 <= 15) {
                stringBuffer.append("(");
            }
            stringBuffer.append(a.H(i12, i13));
            if (i11 >= 6 || i11 > 15) {
                str = i11 != 5 ? "." : ")";
                return stringBuffer.toString();
            }
            stringBuffer.append(str);
            return stringBuffer.toString();
        }
        if (num != null && i10 == 0) {
            this.lvlFmt.clear();
            this.lvlStartAt.clear();
            this.lvlNum.clear();
        }
        this.lvlFmt.put(Integer.valueOf(i10), Integer.valueOf(i11));
        this.lvlStartAt.put(Integer.valueOf(i10), Integer.valueOf(i12));
        this.lvlNum.put(Integer.valueOf(i10), Integer.valueOf(i12));
        if (i11 != 5) {
            i13 = 0;
        } else if (i11 != 7) {
            if (i11 != 8) {
                i13 = 2;
            } else {
                i13 = 2;
            }
        }
        if (i11 >= 11) {
            stringBuffer.append("(");
        }
        stringBuffer.append(a.H(i12, i13));
        if (i11 >= 6) {
            if (i11 != 5) {
                stringBuffer.append(str);
            }
        } else if (i11 != 5) {
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static BulletNumberManage instance() {
        if (kit == null) {
            kit = new BulletNumberManage();
        }
        return kit;
    }

    public int addBulletNumber(g gVar, int i10, int i11, int i12, char c4) {
        String strValueOf = String.valueOf(converterNumberChar(c4));
        Integer num = this.bulletIDs.get(strValueOf);
        if (num != null) {
            return num.intValue();
        }
        r rVarC = gVar.c();
        if (rVarC.f2865e == null) {
            rVarC.f2865e = new c2.a(0);
        }
        c2.a aVar = rVarC.f2865e;
        int size = ((List) aVar.f4824a).size();
        ((List) aVar.f4824a).add(strValueOf);
        Integer numValueOf = Integer.valueOf(size);
        this.bulletIDs.put(strValueOf, numValueOf);
        return numValueOf.intValue();
    }

    public void clearData() {
        Map<Integer, Integer> map = this.lvlFmt;
        if (map != null) {
            map.clear();
        }
        Map<Integer, Integer> map2 = this.lvlStartAt;
        if (map2 != null) {
            map2.clear();
        }
        Map<Integer, Integer> map3 = this.lvlNum;
        if (map3 != null) {
            map3.clear();
        }
    }

    public void dispose() {
        Map<Integer, Integer> map = this.lvlFmt;
        if (map != null) {
            map.clear();
            this.lvlFmt = null;
        }
        Map<Integer, Integer> map2 = this.lvlStartAt;
        if (map2 != null) {
            map2.clear();
            this.lvlStartAt = null;
        }
        Map<Integer, Integer> map3 = this.lvlNum;
        if (map3 != null) {
            map3.clear();
            this.lvlNum = null;
        }
        Map<Integer, Integer> map4 = this.styleBulletIDs;
        if (map4 != null) {
            map4.clear();
            this.styleBulletIDs = null;
        }
        Map<String, Integer> map5 = this.bulletIDs;
        if (map5 != null) {
            map5.clear();
            this.bulletIDs = null;
        }
        kit = null;
    }

    public int getBulletID(int i10) {
        Integer num = this.styleBulletIDs.get(Integer.valueOf(i10));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public int addBulletNumber(g gVar, int i10, Element element) {
        gVar.getClass();
        Integer num = this.styleBulletIDs.get(Integer.valueOf(i10));
        if (num != null) {
            return num.intValue();
        }
        String bulletText = getBulletText(element);
        if (bulletText == null) {
            if (element == null || element.element("buNone") == null) {
                return -1;
            }
            this.styleBulletIDs.put(Integer.valueOf(i10), -2);
            return -1;
        }
        Integer num2 = this.bulletIDs.get(bulletText);
        if (num2 != null) {
            if (i10 > 0) {
                this.styleBulletIDs.put(Integer.valueOf(i10), num2);
            }
            return num2.intValue();
        }
        r rVarC = gVar.c();
        if (rVarC.f2865e == null) {
            rVarC.f2865e = new c2.a(0);
        }
        c2.a aVar = rVarC.f2865e;
        int size = ((List) aVar.f4824a).size();
        ((List) aVar.f4824a).add(bulletText);
        Integer numValueOf = Integer.valueOf(size);
        this.bulletIDs.put(bulletText, numValueOf);
        if (i10 > 0) {
            this.styleBulletIDs.put(Integer.valueOf(i10), numValueOf);
        }
        return numValueOf.intValue();
    }
}
