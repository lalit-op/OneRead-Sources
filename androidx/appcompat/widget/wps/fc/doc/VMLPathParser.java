package androidx.appcompat.widget.wps.fc.doc;

import android.graphics.Path;
import android.graphics.PointF;
import com.google.ads.ADRequestList;
import d1.a;
import d1.b;
import java.util.ArrayList;
import java.util.List;
import w1.d;
import w1.p;

/* JADX INFO: loaded from: classes.dex */
public class VMLPathParser {
    public static final byte Command_AngleEllipse = 11;
    public static final byte Command_AngleEllipseTo = 10;
    public static final byte Command_Arc = 13;
    public static final byte Command_ArcTo = 12;
    public static final byte Command_ClockwiseArc = 15;
    public static final byte Command_ClockwiseArcTo = 14;
    public static final byte Command_Close = 3;
    public static final byte Command_CurveTo = 2;
    private static final byte Command_EllipticalQaudrantX = 16;
    private static final byte Command_EllipticalQaudrantY = 17;
    public static final byte Command_End = 4;
    public static final byte Command_Invalid = -1;
    public static final byte Command_LineTo = 1;
    public static final byte Command_MoveTo = 0;
    public static final byte Command_NoFill = 8;
    public static final byte Command_NoStroke = 9;
    private static final byte Command_QuadraticBezier = 18;
    public static final byte Command_RCurveTo = 7;
    public static final byte Command_RLineTo = 6;
    public static final byte Command_RMoveTo = 5;
    private StringBuilder builder;
    private PointF ctrNode1;
    private PointF ctrNode2;
    private byte currentNodeType;
    Path endArrowPath;
    private int index;
    private PointF nextNode;
    private List<Integer> paraList;
    private PointF preNode;
    private byte preNodeType;
    Path startArrowPath;
    private static VMLPathParser instance = new VMLPathParser();
    private static byte NodeType_Invalidate = -1;
    private static byte NodeType_Start = 0;
    private static byte NodeType_Middle = 1;
    private static byte NodeType_End = 2;

    private VMLPathParser() {
        byte b10 = NodeType_Invalidate;
        this.currentNodeType = b10;
        this.preNodeType = b10;
        this.preNode = new PointF();
        this.ctrNode1 = new PointF();
        this.ctrNode2 = new PointF();
        this.nextNode = new PointF();
        this.startArrowPath = null;
        this.endArrowPath = null;
        this.builder = new StringBuilder();
        this.paraList = new ArrayList();
    }

    private boolean hasNextPoint(String str) {
        return this.index < str.length() && !Character.isLetter(str.charAt(this.index));
    }

    public static VMLPathParser instance() {
        return instance;
    }

    private byte nextCommand(String str) {
        StringBuilder sb2 = this.builder;
        sb2.delete(0, sb2.length());
        while (this.index < str.length() && Character.isLetter(str.charAt(this.index))) {
            StringBuilder sb3 = this.builder;
            int i10 = this.index;
            this.index = i10 + 1;
            sb3.append(str.charAt(i10));
        }
        String string = this.builder.toString();
        if (string.contains(ADRequestList.ORDER_H)) {
            string = string.substring(2);
        }
        if (ADRequestList.ORDER_M.equalsIgnoreCase(string)) {
            return (byte) 0;
        }
        if ("l".equalsIgnoreCase(string)) {
            return (byte) 1;
        }
        if ("c".equalsIgnoreCase(string)) {
            return (byte) 2;
        }
        if ("x".equalsIgnoreCase(string)) {
            return (byte) 3;
        }
        if ("e".equalsIgnoreCase(string)) {
            return (byte) 4;
        }
        if ("t".equalsIgnoreCase(string)) {
            return (byte) 5;
        }
        if (ADRequestList.ORDER_R.equalsIgnoreCase(string)) {
            return (byte) 6;
        }
        if ("v".equalsIgnoreCase(string)) {
            return (byte) 7;
        }
        if ("nf".equalsIgnoreCase(string)) {
            return (byte) 8;
        }
        if ("ns".equalsIgnoreCase(string)) {
            return (byte) 9;
        }
        if ("ae".equalsIgnoreCase(string)) {
            return (byte) 10;
        }
        if ("al".equalsIgnoreCase(string)) {
            return (byte) 11;
        }
        if ("at".equalsIgnoreCase(string)) {
            return (byte) 12;
        }
        if ("ar".equalsIgnoreCase(string)) {
            return (byte) 13;
        }
        if ("wa".equalsIgnoreCase(string)) {
            return (byte) 14;
        }
        if ("wr".equalsIgnoreCase(string)) {
            return (byte) 15;
        }
        if ("qx".equalsIgnoreCase(string)) {
            return (byte) 16;
        }
        if ("qy".equalsIgnoreCase(string)) {
            return (byte) 17;
        }
        if ("qb".equalsIgnoreCase(string)) {
            return (byte) 18;
        }
        if (!string.contains("x") && !string.contains("X")) {
            return (byte) -1;
        }
        this.index -= string.length() - 1;
        return (byte) 3;
    }

    private Integer[] nextParameters(String str) {
        this.paraList.clear();
        while (hasNextPoint(str)) {
            int[] iArrNextPoint = nextPoint(str);
            this.paraList.add(Integer.valueOf(iArrNextPoint[0]));
            this.paraList.add(Integer.valueOf(iArrNextPoint[1]));
        }
        List<Integer> list = this.paraList;
        return (Integer[]) list.toArray(new Integer[list.size()]);
    }

    private int[] nextPoint(String str) {
        int[] iArr = new int[2];
        StringBuilder sb2 = this.builder;
        sb2.delete(0, sb2.length());
        while (this.index < str.length() && (Character.isDigit(str.charAt(this.index)) || str.charAt(this.index) == '-')) {
            StringBuilder sb3 = this.builder;
            int i10 = this.index;
            this.index = i10 + 1;
            sb3.append(str.charAt(i10));
        }
        if (this.builder.length() > 0) {
            iArr[0] = Integer.parseInt(this.builder.toString());
        }
        if (this.index < str.length() && str.charAt(this.index) == ',') {
            this.index++;
            StringBuilder sb4 = this.builder;
            sb4.delete(0, sb4.length());
            while (this.index < str.length() && (Character.isDigit(str.charAt(this.index)) || str.charAt(this.index) == '-')) {
                StringBuilder sb5 = this.builder;
                int i11 = this.index;
                this.index = i11 + 1;
                sb5.append(str.charAt(i11));
            }
            if (this.builder.length() > 0) {
                iArr[1] = Integer.parseInt(this.builder.toString());
            }
            if (this.index < str.length() && str.charAt(this.index) == ',') {
                this.index++;
            }
        }
        return iArr;
    }

    private void processCommand_CurveTo(Path path, Integer[] numArr) {
        for (int i10 = 0; i10 < numArr.length - 5; i10 += 6) {
            int i11 = i10 + 1;
            int i12 = i10 + 2;
            int i13 = i10 + 3;
            int i14 = i10 + 4;
            int i15 = i10 + 5;
            path.cubicTo(numArr[i10].intValue(), numArr[i11].intValue(), numArr[i12].intValue(), numArr[i13].intValue(), numArr[i14].intValue(), numArr[i15].intValue());
            this.preNode.set(this.nextNode);
            this.ctrNode1.set(numArr[i10].intValue(), numArr[i11].intValue());
            this.ctrNode2.set(numArr[i12].intValue(), numArr[i13].intValue());
            this.nextNode.set(numArr[i14].intValue(), numArr[i15].intValue());
        }
    }

    private void processCommand_LineTo(Path path, Integer[] numArr) {
        for (int i10 = 0; i10 < numArr.length - 1; i10 += 2) {
            int i11 = i10 + 1;
            path.lineTo(numArr[i10].intValue(), numArr[i11].intValue());
            this.preNode.set(this.nextNode);
            this.nextNode.set(numArr[i10].intValue(), numArr[i11].intValue());
        }
    }

    private void processCommand_MoveTo(Path path, Integer[] numArr) {
        float fIntValue;
        float fIntValue2;
        if (numArr.length == 2) {
            fIntValue2 = numArr[0].intValue();
            fIntValue = numArr[1].intValue();
        } else if (numArr.length == 1) {
            fIntValue2 = numArr[0].intValue();
            fIntValue = 0.0f;
        } else {
            fIntValue = 0.0f;
            fIntValue2 = 0.0f;
        }
        path.moveTo(fIntValue2, fIntValue);
        this.nextNode.set(fIntValue2, fIntValue);
    }

    private void processCommand_rCurveTo(Path path, Integer[] numArr) {
        for (int i10 = 0; i10 < numArr.length - 5; i10 += 6) {
            int i11 = i10 + 1;
            int i12 = i10 + 2;
            int i13 = i10 + 3;
            int i14 = i10 + 4;
            int i15 = i10 + 5;
            path.rCubicTo(numArr[i10].intValue(), numArr[i11].intValue(), numArr[i12].intValue(), numArr[i13].intValue(), numArr[i14].intValue(), numArr[i15].intValue());
            this.preNode.set(this.nextNode);
            this.ctrNode1.offset(numArr[i10].intValue(), numArr[i11].intValue());
            this.ctrNode2.offset(numArr[i12].intValue(), numArr[i13].intValue());
            this.nextNode.offset(numArr[i14].intValue(), numArr[i15].intValue());
        }
    }

    private void processCommand_rLineTo(Path path, Integer[] numArr) {
        for (int i10 = 0; i10 < numArr.length - 1; i10 += 2) {
            int i11 = i10 + 1;
            path.rLineTo(numArr[i10].intValue(), numArr[i11].intValue());
            this.preNode.set(this.nextNode);
            this.nextNode.offset(numArr[i10].intValue(), numArr[i11].intValue());
        }
    }

    private void processCommand_rMoveTo(Path path, Integer[] numArr) {
        if (numArr.length == 2) {
            path.rMoveTo(numArr[0].intValue(), numArr[1].intValue());
            this.preNode.set(this.nextNode);
            this.nextNode.offset(numArr[0].intValue(), numArr[1].intValue());
        } else if (numArr.length == 1) {
            path.rMoveTo(numArr[0].intValue(), 0.0f);
            this.preNode.set(this.nextNode);
            this.nextNode.offset(numArr[0].intValue(), 0.0f);
        } else {
            path.rMoveTo(0.0f, 0.0f);
            this.preNode.set(this.nextNode);
            this.nextNode.offset(0.0f, 0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x0367  */
    private void processPath(p pVar, int i10, Path path, byte b10, Integer[] numArr) {
        a aVarE;
        a aVarE2;
        float f10;
        float f11;
        float fIntValue;
        float fIntValue2;
        float fIntValue3;
        float fIntValue4;
        d dVar;
        float fIntValue5;
        float fIntValue6;
        float fIntValue7;
        float fIntValue8;
        float fIntValue9;
        float fIntValue10;
        float fIntValue11;
        d dVar2;
        float f12;
        float fIntValue12;
        float fIntValue13;
        d dVar3;
        float fIntValue14;
        float f13;
        float f14;
        float f15;
        d dVar4;
        float fIntValue15;
        float fIntValue16;
        float fIntValue17;
        float fIntValue18;
        float fIntValue19;
        float f16;
        float f17;
        float f18;
        d dVar5;
        if (this.preNodeType == NodeType_Start && pVar != null && pVar.q()) {
            if (b10 != 1) {
                if (b10 == 2) {
                    fIntValue15 = numArr[4].intValue();
                    float fIntValue20 = numArr[5].intValue();
                    float fIntValue21 = numArr[2].intValue();
                    float fIntValue22 = numArr[3].intValue();
                    float fIntValue23 = numArr[0].intValue();
                    float fIntValue24 = numArr[1].intValue();
                    PointF pointF = this.nextNode;
                    fIntValue16 = fIntValue20;
                    fIntValue17 = fIntValue21;
                    fIntValue18 = fIntValue22;
                    fIntValue19 = fIntValue23;
                    f16 = fIntValue24;
                    f17 = pointF.x;
                    f18 = pointF.y;
                    dVar5 = pVar.f17417n;
                } else if (b10 == 6) {
                    fIntValue14 = numArr[0].intValue() + this.nextNode.x;
                    float fIntValue25 = numArr[1].intValue();
                    PointF pointF2 = this.nextNode;
                    float f19 = pointF2.y;
                    f13 = fIntValue25 + f19;
                    f14 = pointF2.x;
                    f15 = f19;
                    dVar4 = pVar.f17417n;
                } else if (b10 != 7) {
                    aVarE = null;
                } else {
                    fIntValue15 = numArr[4].intValue() + this.nextNode.x;
                    fIntValue16 = numArr[5].intValue() + this.nextNode.y;
                    fIntValue17 = numArr[2].intValue() + this.nextNode.x;
                    fIntValue18 = numArr[3].intValue() + this.nextNode.y;
                    fIntValue19 = numArr[0].intValue() + this.nextNode.x;
                    float fIntValue26 = numArr[1].intValue();
                    PointF pointF3 = this.nextNode;
                    float f20 = pointF3.y;
                    f16 = fIntValue26 + f20;
                    f17 = pointF3.x;
                    f18 = f20;
                    dVar5 = pVar.f17417n;
                }
                aVarE = b.d(fIntValue15, fIntValue16, fIntValue17, fIntValue18, fIntValue19, f16, f17, f18, dVar5, i10);
            } else {
                fIntValue14 = numArr[0].intValue();
                float fIntValue27 = numArr[1].intValue();
                PointF pointF4 = this.nextNode;
                f13 = fIntValue27;
                f14 = pointF4.x;
                f15 = pointF4.y;
                dVar4 = pVar.f17417n;
            }
            aVarE = b.e(fIntValue14, f13, f14, f15, dVar4, i10);
        } else {
            aVarE = null;
        }
        if (this.currentNodeType == NodeType_End && pVar != null && pVar.p()) {
            int length = numArr.length;
            if (b10 != 1) {
                if (b10 == 2) {
                    if (length > 6) {
                        fIntValue12 = numArr[length - 8].intValue();
                        fIntValue5 = numArr[length - 7].intValue();
                        fIntValue6 = numArr[length - 6].intValue();
                        fIntValue7 = numArr[length - 5].intValue();
                        fIntValue8 = numArr[length - 4].intValue();
                        fIntValue9 = numArr[length - 3].intValue();
                        fIntValue10 = numArr[length - 2].intValue();
                        fIntValue13 = numArr[length - 1].intValue();
                    } else {
                        PointF pointF5 = this.nextNode;
                        float f21 = pointF5.x;
                        fIntValue5 = pointF5.y;
                        fIntValue6 = numArr[length - 6].intValue();
                        fIntValue7 = numArr[length - 5].intValue();
                        fIntValue8 = numArr[length - 4].intValue();
                        fIntValue9 = numArr[length - 3].intValue();
                        fIntValue10 = numArr[length - 2].intValue();
                        fIntValue11 = numArr[length - 1].intValue();
                        dVar2 = pVar.f17418o;
                        f12 = f21;
                    }
                    aVarE2 = b.d(f12, fIntValue5, fIntValue6, fIntValue7, fIntValue8, fIntValue9, fIntValue10, fIntValue11, dVar2, i10);
                } else if (b10 != 6) {
                    if (b10 != 7) {
                        aVarE2 = null;
                    } else {
                        if (length > 6) {
                            fIntValue12 = numArr[length - 8].intValue() + this.nextNode.x;
                            fIntValue5 = numArr[length - 7].intValue() + this.nextNode.y;
                            fIntValue6 = numArr[length - 6].intValue() + this.nextNode.x;
                            fIntValue7 = numArr[length - 5].intValue() + this.nextNode.y;
                            fIntValue8 = numArr[length - 4].intValue() + this.nextNode.x;
                            fIntValue9 = numArr[length - 3].intValue() + this.nextNode.y;
                            fIntValue10 = numArr[length - 2].intValue() + this.nextNode.x;
                            fIntValue13 = numArr[length - 1].intValue() + this.nextNode.y;
                        } else {
                            PointF pointF6 = this.nextNode;
                            float f22 = pointF6.x;
                            fIntValue5 = pointF6.y;
                            fIntValue6 = this.nextNode.x + numArr[length - 6].intValue();
                            fIntValue7 = this.nextNode.y + numArr[length - 5].intValue();
                            fIntValue8 = this.nextNode.x + numArr[length - 4].intValue();
                            fIntValue9 = this.nextNode.y + numArr[length - 3].intValue();
                            fIntValue10 = this.nextNode.x + numArr[length - 2].intValue();
                            fIntValue13 = numArr[length - 1].intValue() + this.nextNode.y;
                            dVar3 = pVar.f17418o;
                            fIntValue12 = f22;
                        }
                        fIntValue11 = fIntValue13;
                        f12 = fIntValue12;
                        dVar2 = dVar3;
                        aVarE2 = b.d(f12, fIntValue5, fIntValue6, fIntValue7, fIntValue8, fIntValue9, fIntValue10, fIntValue11, dVar2, i10);
                    }
                } else if (length > 2) {
                    fIntValue3 = numArr[length - 4].intValue() + this.nextNode.x;
                    fIntValue4 = numArr[length - 3].intValue() + this.nextNode.y;
                    fIntValue = numArr[length - 2].intValue() + this.nextNode.x;
                    fIntValue2 = numArr[length - 1].intValue() + this.nextNode.y;
                    dVar = pVar.f17418o;
                    aVarE2 = b.e(fIntValue3, fIntValue4, fIntValue, fIntValue2, dVar, i10);
                } else {
                    PointF pointF7 = this.nextNode;
                    f10 = pointF7.x;
                    f11 = pointF7.y;
                    fIntValue = numArr[length - 2].intValue() + this.nextNode.x;
                    fIntValue2 = numArr[length - 1].intValue() + this.nextNode.y;
                    dVar = pVar.f17418o;
                    float f23 = f10;
                    fIntValue4 = f11;
                    fIntValue3 = f23;
                    aVarE2 = b.e(fIntValue3, fIntValue4, fIntValue, fIntValue2, dVar, i10);
                }
                dVar3 = pVar.f17418o;
                fIntValue11 = fIntValue13;
                f12 = fIntValue12;
                dVar2 = dVar3;
                aVarE2 = b.d(f12, fIntValue5, fIntValue6, fIntValue7, fIntValue8, fIntValue9, fIntValue10, fIntValue11, dVar2, i10);
            } else if (length > 2) {
                fIntValue3 = numArr[length - 4].intValue();
                fIntValue4 = numArr[length - 3].intValue();
                fIntValue = numArr[length - 2].intValue();
                fIntValue2 = numArr[length - 1].intValue();
                dVar = pVar.f17418o;
                aVarE2 = b.e(fIntValue3, fIntValue4, fIntValue, fIntValue2, dVar, i10);
            } else {
                PointF pointF8 = this.nextNode;
                f10 = pointF8.x;
                f11 = pointF8.y;
                fIntValue = numArr[length - 2].intValue();
                fIntValue2 = numArr[length - 1].intValue();
                dVar = pVar.f17418o;
                float f24 = f10;
                fIntValue4 = f11;
                fIntValue3 = f24;
                aVarE2 = b.e(fIntValue3, fIntValue4, fIntValue, fIntValue2, dVar, i10);
            }
        } else {
            aVarE2 = null;
        }
        if (aVarE != null) {
            this.startArrowPath = aVarE.f10149a;
            path.reset();
            PointF pointF9 = this.nextNode;
            float f25 = pointF9.x;
            float f26 = pointF9.y;
            PointF pointF10 = aVarE.f10150b;
            float f27 = pointF10.x;
            float f28 = pointF10.y;
            d dVar6 = pVar.f17417n;
            PointF pointFH = b.h(f25, f26, f27, f28, dVar6 != null ? dVar6.f17410c : (byte) 0);
            path.moveTo(pointFH.x, pointFH.y);
        }
        if (aVarE2 != null) {
            this.endArrowPath = aVarE2.f10149a;
            int length2 = numArr.length;
            int i11 = length2 - 2;
            float fIntValue28 = numArr[i11].intValue();
            int i12 = length2 - 1;
            float fIntValue29 = numArr[i12].intValue();
            PointF pointF11 = aVarE2.f10150b;
            float f29 = pointF11.x;
            float f30 = pointF11.y;
            d dVar7 = pVar.f17418o;
            PointF pointFH2 = b.h(fIntValue28, fIntValue29, f29, f30, dVar7 != null ? dVar7.f17410c : (byte) 0);
            numArr[i11] = Integer.valueOf((int) pointFH2.x);
            numArr[i12] = Integer.valueOf((int) pointFH2.y);
        }
        if (b10 == 0) {
            processCommand_MoveTo(path, numArr);
            return;
        }
        if (b10 == 1) {
            processCommand_LineTo(path, numArr);
            return;
        }
        if (b10 == 2) {
            processCommand_CurveTo(path, numArr);
            return;
        }
        if (b10 == 3) {
            path.close();
            return;
        }
        if (b10 == 5) {
            processCommand_rMoveTo(path, numArr);
        } else if (b10 == 6) {
            processCommand_rLineTo(path, numArr);
        } else {
            if (b10 != 7) {
                return;
            }
            processCommand_rCurveTo(path, numArr);
        }
    }

    public PathWithArrow createPath(p pVar, String str, int i10) {
        boolean z10;
        Path path;
        try {
            this.index = 0;
            this.startArrowPath = null;
            this.endArrowPath = null;
            ArrayList arrayList = new ArrayList();
            byte bNextCommand = nextCommand(str);
            this.currentNodeType = NodeType_Start;
            this.preNodeType = NodeType_Invalidate;
            byte b10 = bNextCommand;
            Path path2 = null;
            while (true) {
                boolean z11 = true;
                while (true) {
                    if (b10 == -1) {
                        PathWithArrow pathWithArrow = new PathWithArrow((Path[]) arrayList.toArray(new Path[arrayList.size()]), this.startArrowPath, this.endArrowPath);
                        this.startArrowPath = null;
                        this.endArrowPath = null;
                        return pathWithArrow;
                    }
                    if (b10 == 4) {
                        break;
                    }
                    if (z11) {
                        Path path3 = new Path();
                        arrayList.add(path3);
                        path = path3;
                        z10 = false;
                    } else {
                        z10 = z11;
                        path = path2;
                    }
                    Integer[] numArrNextParameters = nextParameters(str);
                    byte bNextCommand2 = nextCommand(str);
                    if (bNextCommand2 == -1 || bNextCommand2 == 4) {
                        this.currentNodeType = NodeType_End;
                    }
                    processPath(pVar, i10, path, b10, numArrNextParameters);
                    this.preNodeType = this.currentNodeType;
                    this.currentNodeType = NodeType_Middle;
                    z11 = z10;
                    path2 = path;
                    b10 = bNextCommand2;
                }
                byte bNextCommand3 = nextCommand(str);
                if (bNextCommand3 == -1) {
                    this.currentNodeType = NodeType_End;
                }
                b10 = bNextCommand3;
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
