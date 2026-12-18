package d4;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Notification.Builder f10213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f10214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f10215c;

    /* JADX WARN: Code duplicated, block: B:75:0x024d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0256  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.net.Uri, java.lang.CharSequence, java.lang.String, long[]] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public m(k kVar) {
        ?? r10;
        Bundle[] bundleArr;
        int i10;
        ArrayList<String> arrayList;
        Notification.Action.Builder builder;
        Icon iconCreateWithBitmap;
        String resPackage;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        int i11;
        m mVar = this;
        k kVar2 = kVar;
        new ArrayList();
        mVar.f10215c = new Bundle();
        mVar.f10214b = kVar2;
        Context context = kVar2.f10197a;
        int i12 = 26;
        Notification.Builder builder2 = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(context, kVar2.f10208m) : new Notification.Builder(context);
        mVar.f10213a = builder2;
        Notification notification = kVar2.f10210o;
        builder2.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(kVar2.f10200e).setContentText(kVar2.f10201f).setContentInfo(null).setContentIntent(kVar2.f10202g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        builder2.setSubText(null).setUsesChronometer(false).setPriority(kVar2.f10203h);
        Iterator<i> it = kVar2.f10198b.iterator();
        while (it.hasNext()) {
            i next = it.next();
            int i13 = Build.VERSION.SDK_INT;
            if (next.f10188b == null && (i11 = next.f10193h) != 0) {
                next.f10188b = IconCompat.a(i11);
            }
            IconCompat iconCompat = next.f10188b;
            PendingIntent pendingIntent = next.f10195j;
            CharSequence charSequence = next.f10194i;
            if (i13 >= 23) {
                if (iconCompat != null) {
                    int i14 = iconCompat.f3559a;
                    switch (i14) {
                        case -1:
                            it = it;
                            notification = notification;
                            iconCreateWithBitmap = (Icon) iconCompat.f3560b;
                            break;
                        case 0:
                        default:
                            throw new IllegalArgumentException("Unknown type");
                        case 1:
                            iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f3560b);
                            colorStateList = iconCompat.f3564g;
                            if (colorStateList != null) {
                                iconCreateWithBitmap.setTintList(colorStateList);
                            }
                            mode = iconCompat.f3565h;
                            if (mode != IconCompat.f3558k) {
                                iconCreateWithBitmap.setTintMode(mode);
                            }
                            break;
                        case 2:
                            if (i14 == -1 && i13 >= 23) {
                                Icon icon = (Icon) iconCompat.f3560b;
                                if (i13 >= 28) {
                                    resPackage = icon.getResPackage();
                                } else {
                                    try {
                                        resPackage = (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
                                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e4) {
                                        Log.e("IconCompat", "Unable to get icon package", e4);
                                        resPackage = null;
                                    }
                                }
                            } else {
                                if (i14 != 2) {
                                    throw new IllegalStateException("called getResPackage() on " + iconCompat);
                                }
                                resPackage = TextUtils.isEmpty(iconCompat.f3567j) ? ((String) iconCompat.f3560b).split(":", -1)[0] : iconCompat.f3567j;
                            }
                            iconCreateWithBitmap = Icon.createWithResource(resPackage, iconCompat.f3562e);
                            colorStateList = iconCompat.f3564g;
                            if (colorStateList != null) {
                                iconCreateWithBitmap.setTintList(colorStateList);
                            }
                            mode = iconCompat.f3565h;
                            if (mode != IconCompat.f3558k) {
                                iconCreateWithBitmap.setTintMode(mode);
                            }
                            break;
                        case 3:
                            iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f3560b, iconCompat.f3562e, iconCompat.f3563f);
                            colorStateList = iconCompat.f3564g;
                            if (colorStateList != null) {
                                iconCreateWithBitmap.setTintList(colorStateList);
                            }
                            mode = iconCompat.f3565h;
                            if (mode != IconCompat.f3558k) {
                                iconCreateWithBitmap.setTintMode(mode);
                            }
                            break;
                        case 4:
                            iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f3560b);
                            colorStateList = iconCompat.f3564g;
                            if (colorStateList != null) {
                                iconCreateWithBitmap.setTintList(colorStateList);
                            }
                            mode = iconCompat.f3565h;
                            if (mode != IconCompat.f3558k) {
                                iconCreateWithBitmap.setTintMode(mode);
                            }
                            break;
                        case 5:
                            if (i13 >= i12) {
                                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.f3560b);
                            } else {
                                Bitmap bitmap = (Bitmap) iconCompat.f3560b;
                                int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                Paint paint = new Paint(3);
                                float f10 = iMin * 0.5f;
                                paint.setColor(-16777216);
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                                Matrix matrix = new Matrix();
                                matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2, (-(bitmap.getHeight() - iMin)) / 2);
                                bitmapShader.setLocalMatrix(matrix);
                                paint.setShader(bitmapShader);
                                canvas.drawCircle(f10, f10, f10 * 0.9166667f, paint);
                                canvas.setBitmap(null);
                                iconCreateWithBitmap = Icon.createWithBitmap(bitmapCreateBitmap);
                            }
                            colorStateList = iconCompat.f3564g;
                            if (colorStateList != null) {
                                iconCreateWithBitmap.setTintList(colorStateList);
                            }
                            mode = iconCompat.f3565h;
                            if (mode != IconCompat.f3558k) {
                                iconCreateWithBitmap.setTintMode(mode);
                            }
                            break;
                        case 6:
                            if (i13 < 30) {
                                throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.c());
                            }
                            iconCreateWithBitmap = Icon.createWithAdaptiveBitmapContentUri(iconCompat.c());
                            colorStateList = iconCompat.f3564g;
                            if (colorStateList != null) {
                                iconCreateWithBitmap.setTintList(colorStateList);
                            }
                            mode = iconCompat.f3565h;
                            if (mode != IconCompat.f3558k) {
                                iconCreateWithBitmap.setTintMode(mode);
                            }
                            break;
                            break;
                    }
                } else {
                    it = it;
                    notification = notification;
                    iconCreateWithBitmap = null;
                }
                builder = new Notification.Action.Builder(iconCreateWithBitmap, charSequence, pendingIntent);
            } else {
                it = it;
                notification = notification;
                builder = new Notification.Action.Builder(iconCompat != null ? iconCompat.b() : 0, charSequence, pendingIntent);
            }
            q[] qVarArr = next.f10189c;
            if (qVarArr != null) {
                int length = qVarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (qVarArr.length > 0) {
                    q qVar = qVarArr[0];
                    throw null;
                }
                for (int i15 = 0; i15 < length; i15++) {
                    builder.addRemoteInput(remoteInputArr[i15]);
                }
            }
            Bundle bundle = next.f10187a;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            boolean z10 = next.d;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z10);
            int i16 = Build.VERSION.SDK_INT;
            if (i16 >= 24) {
                builder.setAllowGeneratedReplies(z10);
            }
            int i17 = next.f10191f;
            bundle2.putInt("android.support.action.semanticAction", i17);
            if (i16 >= 28) {
                builder.setSemanticAction(i17);
            }
            if (i16 >= 29) {
                builder.setContextual(next.f10192g);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", next.f10190e);
            builder.addExtras(bundle2);
            mVar = this;
            mVar.f10213a.addAction(builder.build());
            i12 = 26;
            kVar2 = kVar;
            notification = notification;
            it = it;
        }
        Notification notification2 = notification;
        Bundle bundle3 = kVar2.f10207l;
        if (bundle3 != null) {
            mVar.f10215c.putAll(bundle3);
        }
        int i18 = Build.VERSION.SDK_INT;
        mVar.f10213a.setShowWhen(kVar2.f10204i);
        mVar.f10213a.setLocalOnly(kVar2.f10206k).setGroup(null).setGroupSummary(false).setSortKey(null);
        mVar.f10213a.setCategory(null).setColor(0).setVisibility(0).setPublicVersion(null).setSound(notification2.sound, notification2.audioAttributes);
        ArrayList<p> arrayList2 = kVar2.f10199c;
        ArrayList<String> arrayList3 = kVar2.f10211p;
        if (i18 < 28) {
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(arrayList2.size());
                Iterator<p> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().getClass();
                    arrayList.add("");
                }
            }
            if (arrayList != null) {
                if (arrayList3 != null) {
                    t3.d dVar = new t3.d(arrayList3.size() + arrayList.size());
                    dVar.addAll(arrayList);
                    dVar.addAll(arrayList3);
                    arrayList = new ArrayList<>(dVar);
                }
                arrayList3 = arrayList;
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator<String> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                mVar.f10213a.addPerson(it3.next());
            }
        }
        ArrayList<i> arrayList4 = kVar2.d;
        if (arrayList4.size() > 0) {
            if (kVar2.f10207l == null) {
                kVar2.f10207l = new Bundle();
            }
            Bundle bundle4 = kVar2.f10207l.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            for (int i19 = 0; i19 < arrayList4.size(); i19++) {
                String string = Integer.toString(i19);
                i iVar = arrayList4.get(i19);
                Object obj = n.f10216a;
                Bundle bundle7 = new Bundle();
                if (iVar.f10188b == null && (i10 = iVar.f10193h) != 0) {
                    iVar.f10188b = IconCompat.a(i10);
                }
                IconCompat iconCompat2 = iVar.f10188b;
                bundle7.putInt("icon", iconCompat2 != null ? iconCompat2.b() : 0);
                bundle7.putCharSequence("title", iVar.f10194i);
                bundle7.putParcelable("actionIntent", iVar.f10195j);
                Bundle bundle8 = iVar.f10187a;
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean("android.support.allowGeneratedReplies", iVar.d);
                bundle7.putBundle("extras", bundle9);
                q[] qVarArr2 = iVar.f10189c;
                if (qVarArr2 == null) {
                    bundleArr = null;
                } else {
                    Bundle[] bundleArr2 = new Bundle[qVarArr2.length];
                    if (qVarArr2.length > 0) {
                        q qVar2 = qVarArr2[0];
                        new Bundle();
                        throw null;
                    }
                    bundleArr = bundleArr2;
                }
                bundle7.putParcelableArray("remoteInputs", bundleArr);
                bundle7.putBoolean("showsUserInterface", iVar.f10190e);
                bundle7.putInt("semanticAction", iVar.f10191f);
                bundle6.putBundle(string, bundle7);
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (kVar2.f10207l == null) {
                kVar2.f10207l = new Bundle();
            }
            kVar2.f10207l.putBundle("android.car.EXTENSIONS", bundle4);
            mVar.f10215c.putBundle("android.car.EXTENSIONS", bundle5);
        }
        int i20 = Build.VERSION.SDK_INT;
        if (i20 >= 24) {
            r10 = 0;
            mVar.f10213a.setExtras(kVar2.f10207l).setRemoteInputHistory(null);
        } else {
            r10 = 0;
        }
        if (i20 >= 26) {
            mVar.f10213a.setBadgeIconType(0).setSettingsText(r10).setShortcutId(r10).setTimeoutAfter(0L).setGroupAlertBehavior(0);
            if (!TextUtils.isEmpty(kVar2.f10208m)) {
                mVar.f10213a.setSound(r10).setDefaults(0).setLights(0, 0, 0).setVibrate(r10);
            }
        }
        if (i20 >= 28) {
            for (p pVar : arrayList2) {
                Notification.Builder builder3 = mVar.f10213a;
                pVar.getClass();
                builder3.addPerson(p.a());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            mVar.f10213a.setAllowSystemGeneratedContextualActions(kVar2.f10209n);
            mVar.f10213a.setBubbleMetadata(null);
        }
        j4.a.a();
    }
}
