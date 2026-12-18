package f4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Shader f11014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f11015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11016c;

    public c(Shader shader, ColorStateList colorStateList, int i10) {
        this.f11014a = shader;
        this.f11015b = colorStateList;
        this.f11016c = i10;
    }

    public static c a(Resources resources, int i10, Resources.Theme theme) {
        int next;
        float f10;
        float f11;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = b.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new c(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayF = j.f(resources, theme, attributeSetAsAttributeSet, rb.a.x);
        float fB = j.b(typedArrayF, xml, "startX", 8, 0.0f);
        float fB2 = j.b(typedArrayF, xml, "startY", 9, 0.0f);
        float fB3 = j.b(typedArrayF, xml, "endX", 10, 0.0f);
        float fB4 = j.b(typedArrayF, xml, "endY", 11, 0.0f);
        float fB5 = j.b(typedArrayF, xml, "centerX", 3, 0.0f);
        float fB6 = j.b(typedArrayF, xml, "centerY", 4, 0.0f);
        int iC = j.c(typedArrayF, xml, "type", 2, 0);
        int color = !j.e(xml, "startColor") ? 0 : typedArrayF.getColor(0, 0);
        boolean zE = j.e(xml, "centerColor");
        int color2 = !j.e(xml, "centerColor") ? 0 : typedArrayF.getColor(7, 0);
        int color3 = !j.e(xml, "endColor") ? 0 : typedArrayF.getColor(1, 0);
        int iC2 = j.c(typedArrayF, xml, "tileMode", 6, 0);
        float fB7 = j.b(typedArrayF, xml, "gradientRadius", 5, 0.0f);
        typedArrayF.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f10 = fB3;
            if (next2 == 1) {
                f11 = fB2;
                break;
            }
            int depth2 = xml.getDepth();
            f11 = fB2;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayF2 = j.f(resources, theme, attributeSetAsAttributeSet, rb.a.f15848y);
                boolean zHasValue = typedArrayF2.hasValue(0);
                boolean zHasValue2 = typedArrayF2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayF2.getColor(0, 0);
                float f12 = typedArrayF2.getFloat(1, 0.0f);
                typedArrayF2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f12));
            }
            fB3 = f10;
            fB2 = f11;
        }
        e eVar = arrayList2.size() > 0 ? new e(arrayList2, arrayList) : null;
        if (eVar == null) {
            eVar = zE ? new e(color, color2, color3) : new e(color, color3);
        }
        if (iC != 1) {
            if (iC != 2) {
                int[] iArr = eVar.f11026a;
                float[] fArr = eVar.f11027b;
                if (iC2 != 1) {
                    tileMode2 = iC2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(fB, f11, f10, fB4, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(fB5, fB6, eVar.f11026a, eVar.f11027b);
            }
        } else {
            if (fB7 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = eVar.f11026a;
            float[] fArr2 = eVar.f11027b;
            if (iC2 != 1) {
                tileMode = iC2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(fB5, fB6, fB7, iArr2, fArr2, tileMode);
        }
        return new c(radialGradient, null, 0);
    }

    public final boolean b() {
        ColorStateList colorStateList;
        return this.f11014a == null && (colorStateList = this.f11015b) != null && colorStateList.isStateful();
    }
}
