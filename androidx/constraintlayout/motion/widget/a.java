package androidx.constraintlayout.motion.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import u3.c;
import v3.h;
import v3.n;
import z3.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionLayout f3057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f3058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f3059c;
    public final ArrayList<b> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f3060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<b> f3061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray<androidx.constraintlayout.widget.a> f3062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, Integer> f3063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f3064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MotionEvent f3067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public MotionLayout.f f3069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3072q;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.a$a, reason: collision with other inner class name */
    public class InterpolatorC0019a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f3073a;

        public InterpolatorC0019a(c cVar) {
            this.f3073a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            return (float) this.f3073a.a(f10);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3076c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f3078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3079g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3080h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f3081i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final a f3082j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final ArrayList<h> f3083k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public androidx.constraintlayout.motion.widget.b f3084l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final ArrayList<ViewOnClickListenerC0020a> f3085m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3086n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f3087o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f3088p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3089q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3090r;

        /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.a$b$a, reason: collision with other inner class name */
        public static class ViewOnClickListenerC0020a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f3091a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f3092b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f3093c;

            public ViewOnClickListenerC0020a(Context context, b bVar, XmlResourceParser xmlResourceParser) {
                this.f3092b = -1;
                this.f3093c = 17;
                this.f3091a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.t);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == 1) {
                        this.f3092b = typedArrayObtainStyledAttributes.getResourceId(index, this.f3092b);
                    } else if (index == 0) {
                        this.f3093c = typedArrayObtainStyledAttributes.getInt(index, this.f3093c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public final void a(MotionLayout motionLayout, int i10, b bVar) {
                int i11 = this.f3092b;
                View viewFindViewById = motionLayout;
                if (i11 != -1) {
                    viewFindViewById = motionLayout.findViewById(i11);
                }
                if (viewFindViewById == null) {
                    Log.e("MotionScene", "OnClick could not find id " + i11);
                    return;
                }
                int i12 = bVar.d;
                int i13 = bVar.f3076c;
                if (i12 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i14 = this.f3093c;
                int i15 = i14 & 1;
                boolean z10 = false;
                boolean z11 = (i15 != 0 && i10 == i12) | (i15 != 0 && i10 == i12) | ((i14 & 256) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13);
                if ((i14 & 4096) != 0 && i10 == i13) {
                    z10 = true;
                }
                if (z11 || z10) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            public final void b(MotionLayout motionLayout) {
                int i10 = this.f3092b;
                if (i10 == -1) {
                    return;
                }
                View viewFindViewById = motionLayout.findViewById(i10);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + i10);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b bVar = this.f3091a;
                a aVar = bVar.f3082j;
                MotionLayout motionLayout = aVar.f3057a;
                if (motionLayout.f3022y) {
                    if (bVar.d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.B(bVar.f3076c);
                            return;
                        }
                        b bVar2 = new b(bVar.f3082j, bVar);
                        bVar2.d = currentState;
                        bVar2.f3076c = bVar.f3076c;
                        motionLayout.setTransition(bVar2);
                        motionLayout.p(1.0f);
                        return;
                    }
                    b bVar3 = aVar.f3059c;
                    int i10 = this.f3093c;
                    int i11 = i10 & 1;
                    boolean z10 = true;
                    boolean z11 = (i11 == 0 && (i10 & 256) == 0) ? false : true;
                    int i12 = i10 & 16;
                    boolean z12 = (i12 == 0 && (i10 & 4096) == 0) ? false : true;
                    if (z11 && z12) {
                        if (bVar3 != bVar) {
                            motionLayout.setTransition(bVar);
                        }
                        if (motionLayout.getCurrentState() == motionLayout.getEndState() || motionLayout.getProgress() > 0.5f) {
                            z11 = false;
                        } else {
                            z12 = false;
                        }
                    }
                    if (bVar != bVar3) {
                        int i13 = bVar.f3076c;
                        int i14 = bVar.d;
                        int i15 = motionLayout.f3016u;
                        if (i14 != -1 ? !(i15 == i14 || i15 == i13) : i15 == i13) {
                            z10 = false;
                        }
                    }
                    if (z10) {
                        if (z11 && i11 != 0) {
                            motionLayout.setTransition(bVar);
                            motionLayout.p(1.0f);
                            return;
                        }
                        if (z12 && i12 != 0) {
                            motionLayout.setTransition(bVar);
                            motionLayout.p(0.0f);
                        } else if (z11 && (i10 & 256) != 0) {
                            motionLayout.setTransition(bVar);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z12 || (i10 & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(bVar);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        public b(a aVar, Context context, XmlResourceParser xmlResourceParser) {
            int integer;
            androidx.constraintlayout.widget.a aVar2;
            int i10;
            this.f3074a = -1;
            this.f3075b = false;
            this.f3076c = -1;
            this.d = -1;
            this.f3077e = 0;
            this.f3078f = null;
            this.f3079g = -1;
            this.f3080h = 400;
            this.f3081i = 0.0f;
            this.f3083k = new ArrayList<>();
            this.f3084l = null;
            this.f3085m = new ArrayList<>();
            this.f3086n = 0;
            this.f3087o = false;
            this.f3088p = -1;
            this.f3089q = 0;
            this.f3090r = 0;
            this.f3080h = aVar.f3065j;
            this.f3089q = aVar.f3066k;
            this.f3082j = aVar;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.f18526z);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == 2) {
                    this.f3076c = typedArrayObtainStyledAttributes.getResourceId(index, this.f3076c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f3076c))) {
                        aVar2 = new androidx.constraintlayout.widget.a();
                        aVar2.h(context, this.f3076c);
                        i10 = this.f3076c;
                        aVar.f3062g.append(i10, aVar2);
                    }
                } else if (index == 3) {
                    this.d = typedArrayObtainStyledAttributes.getResourceId(index, this.d);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.d))) {
                        aVar2 = new androidx.constraintlayout.widget.a();
                        aVar2.h(context, this.d);
                        i10 = this.d;
                        aVar.f3062g.append(i10, aVar2);
                    }
                } else if (index == 6) {
                    int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i12 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f3079g = resourceId;
                        if (resourceId != -1) {
                            integer = -2;
                            this.f3077e = integer;
                        }
                    } else if (i12 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f3078f = string;
                        if (string.indexOf(PackagingURIHelper.FORWARD_SLASH_STRING) > 0) {
                            this.f3079g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            integer = -2;
                            this.f3077e = integer;
                        } else {
                            this.f3077e = -1;
                        }
                    } else {
                        integer = typedArrayObtainStyledAttributes.getInteger(index, this.f3077e);
                        this.f3077e = integer;
                    }
                } else if (index == 4) {
                    this.f3080h = typedArrayObtainStyledAttributes.getInt(index, this.f3080h);
                } else if (index == 8) {
                    this.f3081i = typedArrayObtainStyledAttributes.getFloat(index, this.f3081i);
                } else if (index == 1) {
                    this.f3086n = typedArrayObtainStyledAttributes.getInteger(index, this.f3086n);
                } else if (index == 0) {
                    this.f3074a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3074a);
                } else if (index == 9) {
                    this.f3087o = typedArrayObtainStyledAttributes.getBoolean(index, this.f3087o);
                } else if (index == 7) {
                    this.f3088p = typedArrayObtainStyledAttributes.getInteger(index, -1);
                } else if (index == 5) {
                    this.f3089q = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == 10) {
                    this.f3090r = typedArrayObtainStyledAttributes.getInteger(index, 0);
                }
            }
            if (this.d == -1) {
                this.f3075b = true;
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public b(a aVar, b bVar) {
            this.f3074a = -1;
            this.f3075b = false;
            this.f3076c = -1;
            this.d = -1;
            this.f3077e = 0;
            this.f3078f = null;
            this.f3079g = -1;
            this.f3080h = 400;
            this.f3081i = 0.0f;
            this.f3083k = new ArrayList<>();
            this.f3084l = null;
            this.f3085m = new ArrayList<>();
            this.f3086n = 0;
            this.f3087o = false;
            this.f3088p = -1;
            this.f3089q = 0;
            this.f3090r = 0;
            this.f3082j = aVar;
            if (bVar != null) {
                this.f3088p = bVar.f3088p;
                this.f3077e = bVar.f3077e;
                this.f3078f = bVar.f3078f;
                this.f3079g = bVar.f3079g;
                this.f3080h = bVar.f3080h;
                this.f3083k = bVar.f3083k;
                this.f3081i = bVar.f3081i;
                this.f3089q = bVar.f3089q;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    public a(Context context, MotionLayout motionLayout, int i10) {
        b bVar = null;
        this.f3058b = null;
        this.f3059c = null;
        ArrayList<b> arrayList = new ArrayList<>();
        this.d = arrayList;
        this.f3060e = null;
        this.f3061f = new ArrayList<>();
        this.f3062g = new SparseArray<>();
        this.f3063h = new HashMap<>();
        this.f3064i = new SparseIntArray();
        this.f3065j = 400;
        this.f3066k = 0;
        this.f3068m = false;
        this.f3057a = motionLayout;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            while (true) {
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        String name = xml.getName();
                        switch (name) {
                            case "MotionScene":
                                i(context, xml);
                                break;
                            case "Transition":
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f3059c == null && !bVar.f3075b) {
                                    this.f3059c = bVar;
                                    androidx.constraintlayout.motion.widget.b bVar2 = bVar.f3084l;
                                    if (bVar2 != null) {
                                        bVar2.b(this.f3070o);
                                    }
                                }
                                if (!bVar.f3075b) {
                                    break;
                                } else {
                                    if (bVar.f3076c == -1) {
                                        this.f3060e = bVar;
                                    } else {
                                        this.f3061f.add(bVar);
                                    }
                                    arrayList.remove(bVar);
                                    break;
                                }
                                break;
                            case "OnSwipe":
                                if (bVar == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i10) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                bVar.f3084l = new androidx.constraintlayout.motion.widget.b(context, this.f3057a, xml);
                                break;
                            case "OnClick":
                                bVar.getClass();
                                bVar.f3085m.add(new b.ViewOnClickListenerC0020a(context, bVar, xml));
                                break;
                            case "StateSet":
                                this.f3058b = new d(context, xml);
                                break;
                            case "ConstraintSet":
                                h(context, xml);
                                break;
                            case "KeyFrameSet":
                                bVar.f3083k.add(new h(context, xml));
                                break;
                            default:
                                Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                                break;
                        }
                    }
                    eventType = xml.next();
                }
                this.f3062g.put(R.id.motion_base, new androidx.constraintlayout.widget.a());
                this.f3063h.put("motion_base", Integer.valueOf(R.id.motion_base));
                return;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    public final boolean a(MotionLayout motionLayout, int i10) {
        if (this.f3069n != null) {
            return false;
        }
        for (b bVar : this.d) {
            int i11 = bVar.f3086n;
            if (i11 != 0) {
                if (i10 == bVar.d && (i11 == 4 || i11 == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(bVar);
                    if (bVar.f3086n == 4) {
                        motionLayout.p(1.0f);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        transitionState = MotionLayout.TransitionState.MOVING;
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.q(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    }
                    motionLayout.setState(transitionState);
                    return true;
                }
                if (i10 == bVar.f3076c && (i11 == 3 || i11 == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(bVar);
                    if (bVar.f3086n == 3) {
                        motionLayout.p(0.0f);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        transitionState2 = MotionLayout.TransitionState.MOVING;
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.q(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    }
                    motionLayout.setState(transitionState2);
                    return true;
                }
            }
        }
        return false;
    }

    public final androidx.constraintlayout.widget.a b(int i10) {
        int iA;
        SparseArray<androidx.constraintlayout.widget.a> sparseArray = this.f3062g;
        d dVar = this.f3058b;
        if (dVar != null && (iA = dVar.a(i10)) != -1) {
            i10 = iA;
        }
        if (sparseArray.get(i10) == null) {
            Log.e("MotionScene", "Warning could not find ConstraintSet id/" + v3.a.b(this.f3057a.getContext(), i10) + " In MotionScene");
            i10 = sparseArray.keyAt(0);
        }
        return sparseArray.get(i10);
    }

    public final int c(Context context, String str) {
        int identifier;
        if (str.contains(PackagingURIHelper.FORWARD_SLASH_STRING)) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), FacebookMediationAdapter.KEY_ID, context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier != -1) {
            return identifier;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return identifier;
    }

    public final Interpolator d() {
        b bVar = this.f3059c;
        int i10 = bVar.f3077e;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.f3057a.getContext(), this.f3059c.f3079g);
        }
        if (i10 == -1) {
            return new InterpolatorC0019a(c.c(bVar.f3078f));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new AnticipateInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    public final void e(n nVar) {
        b bVar = this.f3059c;
        if (bVar != null) {
            Iterator<h> it = bVar.f3083k.iterator();
            while (it.hasNext()) {
                it.next().a(nVar);
            }
        } else {
            b bVar2 = this.f3060e;
            if (bVar2 != null) {
                Iterator<h> it2 = bVar2.f3083k.iterator();
                while (it2.hasNext()) {
                    it2.next().a(nVar);
                }
            }
        }
    }

    public final float f() {
        androidx.constraintlayout.motion.widget.b bVar;
        b bVar2 = this.f3059c;
        if (bVar2 == null || (bVar = bVar2.f3084l) == null) {
            return 0.0f;
        }
        return bVar.f3111q;
    }

    public final int g() {
        b bVar = this.f3059c;
        if (bVar == null) {
            return -1;
        }
        return bVar.d;
    }

    public final void h(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a();
        aVar.f3445b = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iC = -1;
        int iC2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlResourceParser.getAttributeName(i10);
            String attributeValue = xmlResourceParser.getAttributeValue(i10);
            attributeName.getClass();
            if (attributeName.equals("deriveConstraintsFrom")) {
                iC2 = c(context, attributeValue);
            } else if (attributeName.equals(FacebookMediationAdapter.KEY_ID)) {
                iC = c(context, attributeValue);
                int iIndexOf = attributeValue.indexOf(47);
                if (iIndexOf >= 0) {
                    attributeValue = attributeValue.substring(iIndexOf + 1);
                }
                this.f3063h.put(attributeValue, Integer.valueOf(iC));
            }
        }
        if (iC != -1) {
            int i11 = this.f3057a.J;
            aVar.i(context, xmlResourceParser);
            if (iC2 != -1) {
                this.f3064i.put(iC, iC2);
            }
            this.f3062g.put(iC, aVar);
        }
    }

    public final void i(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), wc.a.f18520r);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f3065j = typedArrayObtainStyledAttributes.getInt(index, this.f3065j);
            } else if (index == 1) {
                this.f3066k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void j(int i10) {
        SparseIntArray sparseIntArray = this.f3064i;
        int i11 = sparseIntArray.get(i10);
        if (i11 > 0) {
            j(sparseIntArray.get(i10));
            SparseArray<androidx.constraintlayout.widget.a> sparseArray = this.f3062g;
            androidx.constraintlayout.widget.a aVar = sparseArray.get(i10);
            androidx.constraintlayout.widget.a aVar2 = sparseArray.get(i11);
            if (aVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + v3.a.b(this.f3057a.getContext(), i11));
                return;
            }
            aVar.getClass();
            HashMap<Integer, androidx.constraintlayout.widget.a.C0021a> map = aVar2.f3446c;
            for (Integer num : map.keySet()) {
                int iIntValue = num.intValue();
                androidx.constraintlayout.widget.a.C0021a c0021a = map.get(num);
                HashMap<Integer, androidx.constraintlayout.widget.a.C0021a> map2 = aVar.f3446c;
                if (!map2.containsKey(Integer.valueOf(iIntValue))) {
                    map2.put(Integer.valueOf(iIntValue), new androidx.constraintlayout.widget.a.C0021a());
                }
                androidx.constraintlayout.widget.a.C0021a c0021a2 = map2.get(Integer.valueOf(iIntValue));
                androidx.constraintlayout.widget.a.b bVar = c0021a2.d;
                if (!bVar.f3455b) {
                    bVar.a(c0021a.d);
                }
                androidx.constraintlayout.widget.a.d dVar = c0021a2.f3448b;
                if (!dVar.f3492a) {
                    androidx.constraintlayout.widget.a.d dVar2 = c0021a.f3448b;
                    dVar.f3492a = dVar2.f3492a;
                    dVar.f3493b = dVar2.f3493b;
                    dVar.d = dVar2.d;
                    dVar.f3495e = dVar2.f3495e;
                    dVar.f3494c = dVar2.f3494c;
                }
                androidx.constraintlayout.widget.a.e eVar = c0021a2.f3450e;
                if (!eVar.f3497a) {
                    eVar.a(c0021a.f3450e);
                }
                androidx.constraintlayout.widget.a.c cVar = c0021a2.f3449c;
                if (!cVar.f3486a) {
                    cVar.a(c0021a.f3449c);
                }
                for (String str : c0021a.f3451f.keySet()) {
                    if (!c0021a2.f3451f.containsKey(str)) {
                        c0021a2.f3451f.put(str, c0021a.f3451f.get(str));
                    }
                }
            }
            sparseIntArray.put(i10, -1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024  */
    /* JADX WARN: Code duplicated, block: B:25:0x003e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public final void k(int i10, int i11) {
        int iA;
        int iA2;
        ArrayList<b> arrayList;
        Iterator<b> it;
        b bVar;
        b bVar2;
        b next;
        int i12;
        androidx.constraintlayout.motion.widget.b bVar3;
        d dVar = this.f3058b;
        if (dVar != null) {
            iA = dVar.a(i10);
            if (iA == -1) {
                iA = i10;
            }
            iA2 = this.f3058b.a(i11);
            if (iA2 == -1) {
            }
            arrayList = this.d;
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar = this.f3060e;
                    for (b bVar4 : this.f3061f) {
                        if (bVar4.f3076c == i11) {
                            bVar = bVar4;
                        }
                    }
                    bVar2 = new b(this, bVar);
                    bVar2.d = iA;
                    bVar2.f3076c = iA2;
                    if (iA != -1) {
                        arrayList.add(bVar2);
                    }
                    this.f3059c = bVar2;
                    return;
                }
                next = it.next();
                i12 = next.f3076c;
                if ((i12 != iA2 && next.d == iA) || (i12 == i11 && next.d == i10)) {
                    break;
                }
            }
            this.f3059c = next;
            bVar3 = next.f3084l;
            if (bVar3 != null) {
                bVar3.b(this.f3070o);
            }
        }
        iA = i10;
        iA2 = i11;
        arrayList = this.d;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar = this.f3060e;
                while (r4.hasNext()) {
                    if (bVar4.f3076c == i11) {
                        bVar = bVar4;
                    }
                }
                bVar2 = new b(this, bVar);
                bVar2.d = iA;
                bVar2.f3076c = iA2;
                if (iA != -1) {
                    arrayList.add(bVar2);
                }
                this.f3059c = bVar2;
                return;
            }
            next = it.next();
            i12 = next.f3076c;
            if (i12 != iA2) {
            }
        }
        this.f3059c = next;
        bVar3 = next.f3084l;
        if (bVar3 != null) {
            bVar3.b(this.f3070o);
        }
    }

    public final boolean l() {
        Iterator<b> it = this.d.iterator();
        while (it.hasNext()) {
            if (it.next().f3084l != null) {
                return true;
            }
        }
        b bVar = this.f3059c;
        return (bVar == null || bVar.f3084l == null) ? false : true;
    }
}
