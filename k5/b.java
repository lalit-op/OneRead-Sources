package k5;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import f4.j;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0145b f13266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f13267c;
    public final a d;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            b.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            b.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: k5.b$b, reason: collision with other inner class name */
    public static class C0145b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f13269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AnimatorSet f13270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<Animator> f13271c;
        public t3.b<Animator, String> d;

        public C0145b(a aVar) {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f13272a;

        public c(Drawable.ConstantState constantState) {
            this.f13272a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f13272a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f13272a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            b bVar = new b();
            Drawable drawableNewDrawable = this.f13272a.newDrawable();
            bVar.f13275a = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.d);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            b bVar = new b();
            Drawable drawableNewDrawable = this.f13272a.newDrawable(resources);
            bVar.f13275a = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.d);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            b bVar = new b();
            Drawable drawableNewDrawable = this.f13272a.newDrawable(resources, theme);
            bVar.f13275a = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.d);
            return bVar;
        }
    }

    public b() {
        this(null);
    }

    public b(Context context) {
        a aVar = new a();
        this.d = aVar;
        this.f13267c = context;
        this.f13266b = new C0145b(aVar);
    }

    @Override // k5.e, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C0145b c0145b = this.f13266b;
        c0145b.f13269a.draw(canvas);
        if (c0145b.f13270b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getAlpha() : this.f13266b.f13269a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f13266b.getClass();
        return changingConfigurations | 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getColorFilter() : this.f13266b.f13269a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f13275a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new c(this.f13275a.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f13266b.f13269a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f13266b.f13269a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getOpacity() : this.f13266b.f13269a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C0145b c0145b;
        Animator animatorA;
        f fVar;
        int next;
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            c0145b = this.f13266b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                XmlResourceParser xmlResourceParser = null;
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayF = j.f(resources, theme, attributeSet, k5.a.f13259e);
                    int resourceId = typedArrayF.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = f.f13276j;
                        if (Build.VERSION.SDK_INT >= 24) {
                            fVar = new f();
                            ThreadLocal<TypedValue> threadLocal = f4.f.f11028a;
                            fVar.f13275a = resources.getDrawable(resourceId, theme);
                            new f.h(fVar.f13275a.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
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
                                fVar = new f();
                                fVar.inflate(resources, xml, attributeSetAsAttributeSet, theme);
                            } catch (IOException e4) {
                                e = e4;
                                Log.e("VectorDrawableCompat", "parser error", e);
                                fVar = null;
                            } catch (XmlPullParserException e10) {
                                e = e10;
                                Log.e("VectorDrawableCompat", "parser error", e);
                                fVar = null;
                            }
                        }
                        fVar.f13280f = false;
                        fVar.setCallback(this.d);
                        f fVar2 = c0145b.f13269a;
                        if (fVar2 != null) {
                            fVar2.setCallback(null);
                        }
                        c0145b.f13269a = fVar;
                    }
                    typedArrayF.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, k5.a.f13260f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f13267c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            animatorA = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    XmlResourceParser animation = resources2.getAnimation(resourceId2);
                                    try {
                                        animatorA = k5.c.a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0);
                                        animation.close();
                                    } catch (IOException e11) {
                                        e = e11;
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e);
                                        throw notFoundException;
                                    } catch (XmlPullParserException e12) {
                                        e = e12;
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e);
                                        throw notFoundException2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        xmlResourceParser = animation;
                                        if (xmlResourceParser != null) {
                                            xmlResourceParser.close();
                                        }
                                        throw th;
                                    }
                                } catch (IOException e13) {
                                    e = e13;
                                } catch (XmlPullParserException e14) {
                                    e = e14;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        animatorA.setTarget(c0145b.f13269a.f13277b.f13325b.f13323o.getOrDefault(string, null));
                        if (c0145b.f13271c == null) {
                            c0145b.f13271c = new ArrayList<>();
                            c0145b.d = new t3.b<>();
                        }
                        c0145b.f13271c.add(animatorA);
                        c0145b.d.put(animatorA, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (c0145b.f13270b == null) {
            c0145b.f13270b = new AnimatorSet();
        }
        c0145b.f13270b.playTogether(c0145b.f13271c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.isAutoMirrored() : this.f13266b.f13269a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f13275a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f13266b.f13270b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.isStateful() : this.f13266b.f13269a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f13266b.f13269a.setBounds(rect);
        }
    }

    @Override // k5.e, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.setLevel(i10) : this.f13266b.f13269a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.setState(iArr) : this.f13266b.f13269a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f13266b.f13269a.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f13266b.f13269a.setAutoMirrored(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f13266b.f13269a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            h4.a.d(drawable, i10);
        } else {
            this.f13266b.f13269a.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            h4.a.e(drawable, colorStateList);
        } else {
            this.f13266b.f13269a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            h4.a.f(drawable, mode);
        } else {
            this.f13266b.f13269a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f13266b.f13269a.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C0145b c0145b = this.f13266b;
        if (c0145b.f13270b.isStarted()) {
            return;
        }
        c0145b.f13270b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f13266b.f13270b.end();
        }
    }
}
