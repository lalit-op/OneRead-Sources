package v3;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, Constructor<? extends c>> f16877b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<Integer, ArrayList<c>> f16878a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends c>> map = new HashMap<>();
        f16877b = map;
        try {
            map.put("KeyAttribute", d.class.getConstructor(new Class[0]));
            map.put("KeyPosition", i.class.getConstructor(new Class[0]));
            map.put("KeyCycle", e.class.getConstructor(new Class[0]));
            map.put("KeyTimeCycle", k.class.getConstructor(new Class[0]));
            map.put("KeyTrigger", l.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e4) {
            Log.e("KeyFrames", "unable to load", e4);
        }
    }

    public h(Context context, XmlResourceParser xmlResourceParser) {
        Exception e4;
        c cVarNewInstance;
        HashMap<String, ConstraintAttribute> map;
        try {
            int eventType = xmlResourceParser.getEventType();
            c cVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    HashMap<String, Constructor<? extends c>> map2 = f16877b;
                    if (map2.containsKey(name)) {
                        try {
                            cVarNewInstance = map2.get(name).newInstance(new Object[0]);
                            try {
                                cVarNewInstance.c(context, Xml.asAttributeSet(xmlResourceParser));
                                b(cVarNewInstance);
                            } catch (Exception e10) {
                                e4 = e10;
                                Log.e("KeyFrames", "unable to create ", e4);
                            }
                        } catch (Exception e11) {
                            c cVar2 = cVar;
                            e4 = e11;
                            cVarNewInstance = cVar2;
                        }
                        cVar = cVarNewInstance;
                    } else if (name.equalsIgnoreCase("CustomAttribute") && cVar != null && (map = cVar.d) != null) {
                        ConstraintAttribute.e(context, xmlResourceParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (XmlPullParserException e13) {
            e13.printStackTrace();
        }
    }

    public final void a(n nVar) {
        HashMap<Integer, ArrayList<c>> map = this.f16878a;
        ArrayList<c> arrayList = map.get(Integer.valueOf(nVar.f16943b));
        ArrayList<c> arrayList2 = nVar.f16960u;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList<c> arrayList3 = map.get(-1);
        if (arrayList3 != null) {
            for (c cVar : arrayList3) {
                String str = ((ConstraintLayout.b) nVar.f16942a.getLayoutParams()).U;
                String str2 = cVar.f16826c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    arrayList2.add(cVar);
                }
            }
        }
    }

    public final void b(c cVar) {
        Integer numValueOf = Integer.valueOf(cVar.f16825b);
        HashMap<Integer, ArrayList<c>> map = this.f16878a;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(cVar.f16825b), new ArrayList<>());
        }
        map.get(Integer.valueOf(cVar.f16825b)).add(cVar);
    }
}
