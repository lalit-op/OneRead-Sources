package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.ddf.EscherBSERecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherBlipRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherChildAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.system.g;
import m2.e;
import p1.b;
import p1.c;
import p1.f;
import u1.a;
import w1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class HSSFShape {
    private int _fillType;
    HSSFPatriarch _patriarch;
    private HSSFAnchor anchor;
    private int angle;
    private byte[] bgPictureData;
    private d endArrow;
    protected EscherContainerRecord escherContainer;
    private boolean flipH;
    private boolean flipV;
    final HSSFShape parent;
    private d startArrow;
    private int shapeType = 0;
    private boolean _noBorder = false;
    private int _lineStyleColor = 134217792;
    private int _lineWidth = 9525;
    private int _lineStyle = 0;
    private boolean _noFill = false;
    private int _fillColor = 134217737;

    public HSSFShape(EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape, HSSFAnchor hSSFAnchor) {
        this.escherContainer = escherContainerRecord;
        this.parent = hSSFShape;
        this.anchor = hSSFAnchor;
    }

    public static HSSFChildAnchor toChildAnchor(EscherChildAnchorRecord escherChildAnchorRecord) {
        return new HSSFChildAnchor(escherChildAnchorRecord.getDx1(), escherChildAnchorRecord.getDy1(), escherChildAnchorRecord.getDx2(), escherChildAnchorRecord.getDy2());
    }

    public static HSSFClientAnchor toClientAnchor(EscherClientAnchorRecord escherClientAnchorRecord) {
        HSSFClientAnchor hSSFClientAnchor = new HSSFClientAnchor();
        hSSFClientAnchor.setAnchorType(escherClientAnchorRecord.getFlag());
        hSSFClientAnchor.setCol1(escherClientAnchorRecord.getCol1());
        hSSFClientAnchor.setCol2(escherClientAnchorRecord.getCol2());
        hSSFClientAnchor.setDx1(escherClientAnchorRecord.getDx1());
        hSSFClientAnchor.setDx2(escherClientAnchorRecord.getDx2());
        hSSFClientAnchor.setDy1(escherClientAnchorRecord.getDy1());
        hSSFClientAnchor.setDy2(escherClientAnchorRecord.getDy2());
        hSSFClientAnchor.setRow1(escherClientAnchorRecord.getRow1());
        hSSFClientAnchor.setRow2(escherClientAnchorRecord.getRow2());
        return hSSFClientAnchor;
    }

    public boolean checkPatriarch() {
        HSSFPatriarch hSSFPatriarch;
        HSSFShape parent = this.parent;
        while (true) {
            hSSFPatriarch = this._patriarch;
            if (hSSFPatriarch != null || parent == null) {
                break;
            }
            this._patriarch = parent._patriarch;
            parent = parent.getParent();
        }
        return hSSFPatriarch != null;
    }

    public int countOfAllChildren() {
        return 1;
    }

    public HSSFAnchor getAnchor() {
        return this.anchor;
    }

    public byte[] getBGPictureData() {
        return this.bgPictureData;
    }

    public int getEndArrowLength() {
        return this.endArrow.f17409b;
    }

    public int getEndArrowType() {
        return this.endArrow.f17410c;
    }

    public int getEndArrowWidth() {
        return this.endArrow.f17408a;
    }

    public int getFillColor() {
        return this._fillColor;
    }

    public int getFillType() {
        return this._fillType;
    }

    public boolean getFlipH() {
        return this.flipH;
    }

    public boolean getFlipV() {
        return this.flipV;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
    public b getGradientTileBackground(e eVar, g gVar) {
        float[] fArrX;
        int[] iArrW;
        c fVar;
        c cVar;
        EscherBSERecord bSERecord;
        EscherBlipRecord blipRecord;
        int fillType = getFillType();
        if (fillType != 7 && fillType != 4 && fillType != 5 && fillType != 6) {
            if (fillType != 2) {
                return null;
            }
            b bVar = new b();
            EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) androidx.appcompat.widget.wps.fc.c.i((EscherOptRecord) androidx.appcompat.widget.wps.fc.c.g(this.escherContainer, -4085), 390);
            if (escherSimpleProperty == null || (bSERecord = eVar.f14277n.getBSERecord(escherSimpleProperty.getPropertyValue())) == null || (blipRecord = bSERecord.getBlipRecord()) == null) {
                return bVar;
            }
            bVar.f15138c = (byte) 2;
            a aVar = new a();
            aVar.f16387b = blipRecord.getPicturedata();
            gVar.c().g().d(aVar);
            bVar.f15140f = new p1.g(aVar, 0, 1.0f, 1.0f);
            return bVar;
        }
        b bVar2 = new b();
        int iJ = androidx.appcompat.widget.wps.fc.c.j(this.escherContainer);
        if (iJ == -135) {
            iJ = 45;
        } else if (iJ == -90) {
            iJ += 90;
        } else if (iJ == -45) {
            iJ = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
        } else if (iJ == 0) {
            iJ += 90;
        }
        int iK = androidx.appcompat.widget.wps.fc.c.k(this.escherContainer);
        Color colorP = androidx.appcompat.widget.wps.fc.c.p(this.escherContainer, eVar, 1);
        Color colorM = androidx.appcompat.widget.wps.fc.c.m(this.escherContainer, eVar, 1);
        if (androidx.appcompat.widget.wps.fc.c.J(this.escherContainer)) {
            iArrW = androidx.appcompat.widget.wps.fc.c.w(this.escherContainer);
            fArrX = androidx.appcompat.widget.wps.fc.c.x(this.escherContainer);
        } else {
            fArrX = null;
            iArrW = null;
        }
        if (iArrW == null) {
            iArrW = new int[2];
            iArrW[0] = colorP == null ? -1 : colorP.getRGB();
            iArrW[1] = colorM != null ? colorM.getRGB() : -1;
        }
        if (fArrX == null) {
            fArrX = new float[]{0.0f, 1.0f};
        }
        if (fillType != 7) {
            if (fillType == 4 || fillType == 5 || fillType == 6) {
                fVar = new f(androidx.appcompat.widget.wps.fc.c.v(this.escherContainer), iArrW, fArrX);
            } else {
                cVar = null;
            }
            if (cVar != null) {
                cVar.f15142e = iK;
            }
            bVar2.f15138c = (byte) fillType;
            bVar2.f15140f = cVar;
            return bVar2;
        }
        fVar = new p1.d(iJ, iArrW, fArrX);
        cVar = fVar;
        if (cVar != null) {
            cVar.f15142e = iK;
        }
        bVar2.f15138c = (byte) fillType;
        bVar2.f15140f = cVar;
        return bVar2;
    }

    public r1.c getLine() {
        b bVar = new b();
        bVar.d = this._lineStyleColor;
        r1.c cVar = new r1.c();
        cVar.f15682b = bVar;
        cVar.f15680a = this._lineWidth;
        cVar.f15683c = this._lineStyle > 0;
        return cVar;
    }

    public int getLineStyle() {
        return this._lineStyle;
    }

    public int getLineStyleColor() {
        return this._lineStyleColor;
    }

    public int getLineWidth() {
        return this._lineWidth;
    }

    public HSSFShape getParent() {
        return this.parent;
    }

    public int getRotation() {
        return this.angle;
    }

    public int getShapeType() {
        return this.shapeType;
    }

    public int getStartArrowLength() {
        return this.startArrow.f17409b;
    }

    public int getStartArrowType() {
        return this.startArrow.f17410c;
    }

    public int getStartArrowWidth() {
        return this.startArrow.f17408a;
    }

    public boolean isGradientTile() {
        int iL = androidx.appcompat.widget.wps.fc.c.l(this.escherContainer);
        return iL == 7 || iL == 4 || iL == 5 || iL == 6 || iL == 2;
    }

    public boolean isNoBorder() {
        return this._noBorder;
    }

    public boolean isNoFill() {
        return this._noFill;
    }

    public void processLineWidth() {
        this._lineWidth = androidx.appcompat.widget.wps.fc.c.u(this.escherContainer);
    }

    public void processSimpleBackground(EscherContainerRecord escherContainerRecord, e eVar) {
        EscherBSERecord bSERecord;
        EscherBlipRecord blipRecord;
        EscherOptRecord escherOptRecord = (EscherOptRecord) androidx.appcompat.widget.wps.fc.c.g(escherContainerRecord, -4085);
        int iL = androidx.appcompat.widget.wps.fc.c.l(escherContainerRecord);
        if (iL == 3) {
            EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) androidx.appcompat.widget.wps.fc.c.i(escherOptRecord, 390);
            if (escherSimpleProperty != null && (bSERecord = eVar.f14277n.getBSERecord(escherSimpleProperty.getPropertyValue())) != null && (blipRecord = bSERecord.getBlipRecord()) != null) {
                setFillType(3);
                setBGPictureData(blipRecord.getPicturedata());
                return;
            }
        } else if (iL == 1) {
            Color colorM = androidx.appcompat.widget.wps.fc.c.m(escherContainerRecord, eVar, 1);
            if (colorM != null) {
                setFillType(0);
                setFillColor(colorM.getRGB(), FunctionEval.FunctionID.EXTERNAL_FUNC);
                return;
            }
        } else {
            if (isGradientTile()) {
                setFillType(iL);
                return;
            }
            Color colorP = androidx.appcompat.widget.wps.fc.c.p(escherContainerRecord, eVar, 1);
            if (colorP != null) {
                setFillType(0);
                setFillColor(colorP.getRGB(), FunctionEval.FunctionID.EXTERNAL_FUNC);
                return;
            }
        }
        setNoFill(true);
    }

    public void setAnchor(HSSFAnchor hSSFAnchor) {
        if (this.parent == null) {
            if (hSSFAnchor instanceof HSSFChildAnchor) {
                throw new IllegalArgumentException("Must use client anchors for shapes directly attached to sheet.");
            }
        } else if (hSSFAnchor instanceof HSSFClientAnchor) {
            throw new IllegalArgumentException("Must use child anchors for shapes attached to groups.");
        }
        this.anchor = hSSFAnchor;
    }

    public void setBGPictureData(byte[] bArr) {
        this.bgPictureData = bArr;
    }

    public void setEndArrow(byte b10, int i10, int i11) {
        this.endArrow = new d(b10, i10, i11);
    }

    public void setFillColor(int i10, int i11) {
        this._fillColor = (i10 & 16777215) | (i11 << 24);
    }

    public void setFillColor(int i10, int i11, int i12, int i13) {
        this._fillColor = ((i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 16) | ((i13 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 24) | ((i11 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 8) | ((i12 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 0);
    }

    public void setFillType(int i10) {
        this._fillType = i10;
    }

    public void setFilpH(boolean z10) {
        this.flipH = z10;
    }

    public void setFlipV(boolean z10) {
        this.flipV = z10;
    }

    public void setLineStyle(int i10) {
        this._lineStyle = i10;
    }

    public void setLineStyleColor(int i10) {
        this._lineStyleColor = (i10 & 16777215) | (-16777216);
    }

    public void setLineStyleColor(int i10, int i11, int i12) {
        this._lineStyleColor = ((i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 16) | (-16777216) | ((i11 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 8) | ((i12 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 0);
    }

    public void setLineWidth(int i10) {
        this._lineWidth = i10;
    }

    public void setNoBorder(boolean z10) {
        this._noBorder = z10;
    }

    public void setNoFill(boolean z10) {
        this._noFill = z10;
    }

    public void setRotation(int i10) {
        this.angle = i10;
    }

    public void setShapeType(int i10) {
        this.shapeType = i10;
    }

    public void setStartArrow(byte b10, int i10, int i11) {
        this.startArrow = new d(b10, i10, i11);
    }
}
