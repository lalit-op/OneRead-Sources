package zd;

import android.util.Base64;
import android.util.JsonReader;
import com.google.android.exoplayer2.a0;
import h8.b;
import ie.d;
import ie.e;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import yd.b0;
import yd.c;
import yd.c0;
import yd.f;
import yd.h;
import yd.i;
import yd.k;
import yd.l;
import yd.m;
import yd.n;
import yd.p;
import yd.q;
import yd.s;
import yd.t;
import yd.u;
import yd.v;
import yd.w;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f19951a;

    /* JADX INFO: renamed from: zd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0246a<T> {
        T c(JsonReader jsonReader);
    }

    static {
        e eVar = new e();
        yd.a.f19298a.a(eVar);
        eVar.d = true;
        f19951a = new d(eVar);
    }

    public static s a(JsonReader jsonReader) throws IOException {
        s.a aVar = new s.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    aVar.d = Long.valueOf(jsonReader.nextLong());
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null symbol");
                    }
                    aVar.f19536b = strNextString;
                    break;
                    break;
                case "pc":
                    aVar.f19535a = Long.valueOf(jsonReader.nextLong());
                    break;
                case "file":
                    aVar.f19537c = jsonReader.nextString();
                    break;
                case "importance":
                    aVar.f19538e = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static yd.e b(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    throw new NullPointerException("Null key");
                }
            } else if (strNextName.equals("value")) {
                strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    throw new NullPointerException("Null value");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        String strConcat = strNextString == null ? " key" : "";
        if (strNextString2 == null) {
            strConcat = strConcat.concat(" value");
        }
        if (strConcat.isEmpty()) {
            return new yd.e(strNextString, strNextString2);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    public static c c(JsonReader jsonReader) throws IOException {
        c.a aVar = new c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    aVar.f19442i = d(jsonReader, new a5.c(9));
                    break;
                case "pid":
                    aVar.f19435a = Integer.valueOf(jsonReader.nextInt());
                    break;
                case "pss":
                    aVar.f19438e = Long.valueOf(jsonReader.nextLong());
                    break;
                case "rss":
                    aVar.f19439f = Long.valueOf(jsonReader.nextLong());
                    break;
                case "timestamp":
                    aVar.f19440g = Long.valueOf(jsonReader.nextLong());
                    break;
                case "processName":
                    aVar.b(jsonReader.nextString());
                    break;
                case "reasonCode":
                    aVar.f19437c = Integer.valueOf(jsonReader.nextInt());
                    break;
                case "traceFile":
                    aVar.f19441h = jsonReader.nextString();
                    break;
                case "importance":
                    aVar.d = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static <T> c0<T> d(JsonReader jsonReader, InterfaceC0246a<T> interfaceC0246a) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(interfaceC0246a.c(jsonReader));
        }
        jsonReader.endArray();
        return new c0<>(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:131:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:160:0x0248  */
    /* JADX WARN: Code duplicated, block: B:248:0x0390  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:87:0x012d  */
    public static l e(JsonReader jsonReader) throws IOException {
        byte b10;
        String strConcat;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        l.a aVar = new l.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            char c4 = 3;
            char c10 = 4;
            char c11 = 2;
            switch (strNextName) {
                case "device":
                    b10 = 0;
                    break;
                case "app":
                    b10 = 1;
                    break;
                case "log":
                    b10 = 2;
                    break;
                case "type":
                    b10 = 3;
                    break;
                case "timestamp":
                    b10 = 4;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 != 0) {
                if (b10 == 1) {
                    jsonReader.beginObject();
                    Integer numValueOf = null;
                    Boolean boolValueOf = null;
                    c0 c0Var = null;
                    c0 c0Var2 = null;
                    n nVar = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "background":
                                b11 = 0;
                                break;
                            case "execution":
                                b11 = 1;
                                break;
                            case "internalKeys":
                                b11 = 2;
                                break;
                            case "customAttributes":
                                b11 = 3;
                                break;
                            case "uiOrientation":
                                b11 = 4;
                                break;
                            default:
                                b11 = -1;
                                break;
                        }
                        if (b11 == 0) {
                            boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                        } else if (b11 == 1) {
                            jsonReader.beginObject();
                            c cVarC = null;
                            q qVar = null;
                            c0 c0VarD = null;
                            c0 c0VarD2 = null;
                            p pVarF = null;
                            while (jsonReader.hasNext()) {
                                String strNextName3 = jsonReader.nextName();
                                strNextName3.getClass();
                                switch (strNextName3) {
                                    case "appExitInfo":
                                        b12 = 0;
                                        break;
                                    case "threads":
                                        b12 = 1;
                                        break;
                                    case "signal":
                                        b12 = 2;
                                        break;
                                    case "binaries":
                                        b12 = 3;
                                        break;
                                    case "exception":
                                        b12 = 4;
                                        break;
                                    default:
                                        b12 = -1;
                                        break;
                                }
                                if (b12 == 0) {
                                    cVarC = c(jsonReader);
                                } else if (b12 == 1) {
                                    c0VarD2 = d(jsonReader, new b(14));
                                } else if (b12 == c11) {
                                    jsonReader.beginObject();
                                    String strNextString = null;
                                    String strNextString2 = null;
                                    Long lValueOf = null;
                                    while (jsonReader.hasNext()) {
                                        String strNextName4 = jsonReader.nextName();
                                        strNextName4.getClass();
                                        int iHashCode = strNextName4.hashCode();
                                        if (iHashCode != -1147692044) {
                                            if (iHashCode != 3059181) {
                                                if (iHashCode == 3373707 && strNextName4.equals("name")) {
                                                    b13 = 2;
                                                } else {
                                                    b13 = -1;
                                                }
                                            } else if (strNextName4.equals("code")) {
                                                b13 = 1;
                                            } else {
                                                b13 = -1;
                                            }
                                        } else if (strNextName4.equals("address")) {
                                            b13 = 0;
                                        } else {
                                            b13 = -1;
                                        }
                                        if (b13 == 0) {
                                            lValueOf = Long.valueOf(jsonReader.nextLong());
                                        } else if (b13 == 1) {
                                            strNextString2 = jsonReader.nextString();
                                            if (strNextString2 == null) {
                                                throw new NullPointerException("Null code");
                                            }
                                        } else if (b13 != 2) {
                                            jsonReader.skipValue();
                                        } else {
                                            strNextString = jsonReader.nextString();
                                            if (strNextString == null) {
                                                throw new NullPointerException("Null name");
                                            }
                                        }
                                    }
                                    jsonReader.endObject();
                                    String strH = strNextString == null ? " name" : "";
                                    if (strNextString2 == null) {
                                        strH = strH.concat(" code");
                                    }
                                    if (lValueOf == null) {
                                        strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " address");
                                    }
                                    if (!strH.isEmpty()) {
                                        throw new IllegalStateException("Missing required properties:".concat(strH));
                                    }
                                    qVar = new q(strNextString, strNextString2, lValueOf.longValue());
                                } else if (b12 == c4) {
                                    c0VarD = d(jsonReader, new a0(13));
                                } else if (b12 != c10) {
                                    jsonReader.skipValue();
                                } else {
                                    pVarF = f(jsonReader);
                                }
                                c4 = 3;
                                c10 = 4;
                                c11 = 2;
                            }
                            jsonReader.endObject();
                            String strConcat2 = qVar == null ? " signal" : "";
                            if (c0VarD == null) {
                                strConcat2 = strConcat2.concat(" binaries");
                            }
                            if (!strConcat2.isEmpty()) {
                                throw new IllegalStateException("Missing required properties:".concat(strConcat2));
                            }
                            nVar = new n(c0VarD2, pVarF, cVarC, qVar, c0VarD);
                        } else if (b11 == c11) {
                            ArrayList arrayList = new ArrayList();
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                arrayList.add(b(jsonReader));
                            }
                            jsonReader.endArray();
                            c0Var = new c0(arrayList);
                        } else if (b11 == c4) {
                            ArrayList arrayList2 = new ArrayList();
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                arrayList2.add(b(jsonReader));
                            }
                            jsonReader.endArray();
                            c0Var2 = new c0(arrayList2);
                        } else if (b11 != c10) {
                            jsonReader.skipValue();
                        } else {
                            numValueOf = Integer.valueOf(jsonReader.nextInt());
                        }
                        c4 = 3;
                        c10 = 4;
                        c11 = 2;
                    }
                    jsonReader.endObject();
                    strConcat = nVar == null ? " execution" : "";
                    if (numValueOf == null) {
                        strConcat = strConcat.concat(" uiOrientation");
                    }
                    if (!strConcat.isEmpty()) {
                        throw new IllegalStateException("Missing required properties:".concat(strConcat));
                    }
                    aVar.f19501c = new m(nVar, c0Var2, c0Var, boolValueOf, numValueOf.intValue());
                } else if (b10 == 2) {
                    jsonReader.beginObject();
                    String strNextString3 = null;
                    while (jsonReader.hasNext()) {
                        String strNextName5 = jsonReader.nextName();
                        strNextName5.getClass();
                        if (strNextName5.equals("content")) {
                            strNextString3 = jsonReader.nextString();
                            if (strNextString3 == null) {
                                throw new NullPointerException("Null content");
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    strConcat = strNextString3 == null ? " content" : "";
                    if (!strConcat.isEmpty()) {
                        throw new IllegalStateException("Missing required properties:".concat(strConcat));
                    }
                    aVar.f19502e = new u(strNextString3);
                } else if (b10 == 3) {
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null type");
                    }
                    aVar.f19500b = strNextString4;
                } else if (b10 != 4) {
                    jsonReader.skipValue();
                } else {
                    aVar.f19499a = Long.valueOf(jsonReader.nextLong());
                }
            } else {
                t.a aVar2 = new t.a();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName6 = jsonReader.nextName();
                    strNextName6.getClass();
                    switch (strNextName6) {
                        case "batteryLevel":
                            b14 = 0;
                            break;
                        case "batteryVelocity":
                            b14 = 1;
                            break;
                        case "orientation":
                            b14 = 2;
                            break;
                        case "diskUsed":
                            b14 = 3;
                            break;
                        case "ramUsed":
                            b14 = 4;
                            break;
                        case "proximityOn":
                            b14 = 5;
                            break;
                        default:
                            b14 = -1;
                            break;
                    }
                    if (b14 == 0) {
                        aVar2.f19544a = Double.valueOf(jsonReader.nextDouble());
                    } else if (b14 == 1) {
                        aVar2.f19545b = Integer.valueOf(jsonReader.nextInt());
                    } else if (b14 == 2) {
                        aVar2.d = Integer.valueOf(jsonReader.nextInt());
                    } else if (b14 == 3) {
                        aVar2.f19548f = Long.valueOf(jsonReader.nextLong());
                    } else if (b14 == 4) {
                        aVar2.f19547e = Long.valueOf(jsonReader.nextLong());
                    } else if (b14 != 5) {
                        jsonReader.skipValue();
                    } else {
                        aVar2.f19546c = Boolean.valueOf(jsonReader.nextBoolean());
                    }
                }
                jsonReader.endObject();
                aVar.d = aVar2.a();
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static p f(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        Integer numValueOf = null;
        String strNextString = null;
        String strNextString2 = null;
        c0 c0VarD = null;
        p pVarF = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    c0VarD = d(jsonReader, new a5.b(19));
                    break;
                case "reason":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "type":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null type");
                    }
                    break;
                    break;
                case "causedBy":
                    pVarF = f(jsonReader);
                    break;
                case "overflowCount":
                    numValueOf = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        String strH = strNextString == null ? " type" : "";
        if (c0VarD == null) {
            strH = strH.concat(" frames");
        }
        if (numValueOf == null) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " overflowCount");
        }
        if (strH.isEmpty()) {
            return new p(strNextString, strNextString2, c0VarD, pVarF, numValueOf.intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strH));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:160:0x0225  */
    /* JADX WARN: Code duplicated, block: B:219:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:283:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:98:0x013d  */
    public static yd.b g(JsonReader jsonReader) throws IOException {
        byte b10;
        byte b11;
        byte b12;
        Charset charset = b0.f19426a;
        yd.b.a aVar = new yd.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    b10 = 0;
                    break;
                case "sdkVersion":
                    b10 = 1;
                    break;
                case "appExitInfo":
                    b10 = 2;
                    break;
                case "buildVersion":
                    b10 = 3;
                    break;
                case "gmpAppId":
                    b10 = 4;
                    break;
                case "installationUuid":
                    b10 = 5;
                    break;
                case "platform":
                    b10 = 6;
                    break;
                case "displayVersion":
                    b10 = 7;
                    break;
                case "session":
                    b10 = 8;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    jsonReader.beginObject();
                    c0 c0VarD = null;
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            c0VarD = d(jsonReader, new a5.a(13));
                        } else if (strNextName2.equals("orgId")) {
                            strNextString = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    String str = c0VarD == null ? " files" : "";
                    if (!str.isEmpty()) {
                        throw new IllegalStateException("Missing required properties:".concat(str));
                    }
                    aVar.f19424h = new f(c0VarD, strNextString);
                    break;
                    break;
                case 1:
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null sdkVersion");
                    }
                    aVar.f19418a = strNextString2;
                    break;
                    break;
                case 2:
                    aVar.f19425i = c(jsonReader);
                    break;
                case 3:
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildVersion");
                    }
                    aVar.f19421e = strNextString3;
                    break;
                    break;
                case 4:
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null gmpAppId");
                    }
                    aVar.f19419b = strNextString4;
                    break;
                    break;
                case 5:
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        throw new NullPointerException("Null installationUuid");
                    }
                    aVar.d = strNextString5;
                    break;
                    break;
                case 6:
                    aVar.f19420c = Integer.valueOf(jsonReader.nextInt());
                    break;
                case 7:
                    String strNextString6 = jsonReader.nextString();
                    if (strNextString6 == null) {
                        throw new NullPointerException("Null displayVersion");
                    }
                    aVar.f19422f = strNextString6;
                    break;
                    break;
                case 8:
                    h.a aVar2 = new h.a();
                    aVar2.f19466e = Boolean.FALSE;
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                aVar2.f19465c = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "identifier":
                                aVar2.f19464b = new String(Base64.decode(jsonReader.nextString(), 2), b0.f19426a);
                                break;
                            case "endedAt":
                                aVar2.d = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                k.a aVar3 = new k.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            aVar3.f19491f = Boolean.valueOf(jsonReader.nextBoolean());
                                            break;
                                        case "manufacturer":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                throw new NullPointerException("Null manufacturer");
                                            }
                                            aVar3.f19493h = strNextString7;
                                            break;
                                            break;
                                        case "ram":
                                            aVar3.d = Long.valueOf(jsonReader.nextLong());
                                            break;
                                        case "arch":
                                            aVar3.f19487a = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case "diskSpace":
                                            aVar3.f19490e = Long.valueOf(jsonReader.nextLong());
                                            break;
                                        case "cores":
                                            aVar3.f19489c = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case "model":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                throw new NullPointerException("Null model");
                                            }
                                            aVar3.f19488b = strNextString8;
                                            break;
                                            break;
                                        case "state":
                                            aVar3.f19492g = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case "modelClass":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                throw new NullPointerException("Null modelClass");
                                            }
                                            aVar3.f19494i = strNextString9;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f19470i = aVar3.a();
                                break;
                            case "events":
                                aVar2.f19471j = d(jsonReader, new a0(12));
                                break;
                            case "os":
                                v.a aVar4 = new v.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            b11 = 0;
                                            break;
                                        case "jailbroken":
                                            b11 = 1;
                                            break;
                                        case "version":
                                            b11 = 2;
                                            break;
                                        case "platform":
                                            b11 = 3;
                                            break;
                                        default:
                                            b11 = -1;
                                            break;
                                    }
                                    if (b11 == 0) {
                                        String strNextString10 = jsonReader.nextString();
                                        if (strNextString10 == null) {
                                            throw new NullPointerException("Null buildVersion");
                                        }
                                        aVar4.f19555c = strNextString10;
                                    } else if (b11 == 1) {
                                        aVar4.d = Boolean.valueOf(jsonReader.nextBoolean());
                                    } else if (b11 == 2) {
                                        String strNextString11 = jsonReader.nextString();
                                        if (strNextString11 == null) {
                                            throw new NullPointerException("Null version");
                                        }
                                        aVar4.f19554b = strNextString11;
                                    } else if (b11 != 3) {
                                        jsonReader.skipValue();
                                    } else {
                                        aVar4.f19553a = Integer.valueOf(jsonReader.nextInt());
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f19469h = aVar4.a();
                                break;
                            case "app":
                                jsonReader.beginObject();
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                String strNextString17 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6) {
                                        case "identifier":
                                            b12 = 0;
                                            break;
                                        case "developmentPlatform":
                                            b12 = 1;
                                            break;
                                        case "developmentPlatformVersion":
                                            b12 = 2;
                                            break;
                                        case "version":
                                            b12 = 3;
                                            break;
                                        case "installationUuid":
                                            b12 = 4;
                                            break;
                                        case "displayVersion":
                                            b12 = 5;
                                            break;
                                        default:
                                            b12 = -1;
                                            break;
                                    }
                                    if (b12 == 0) {
                                        strNextString12 = jsonReader.nextString();
                                        if (strNextString12 == null) {
                                            throw new NullPointerException("Null identifier");
                                        }
                                    } else if (b12 == 1) {
                                        strNextString16 = jsonReader.nextString();
                                    } else if (b12 == 2) {
                                        strNextString17 = jsonReader.nextString();
                                    } else if (b12 == 3) {
                                        strNextString13 = jsonReader.nextString();
                                        if (strNextString13 == null) {
                                            throw new NullPointerException("Null version");
                                        }
                                    } else if (b12 == 4) {
                                        strNextString15 = jsonReader.nextString();
                                    } else if (b12 != 5) {
                                        jsonReader.skipValue();
                                    } else {
                                        strNextString14 = jsonReader.nextString();
                                    }
                                }
                                jsonReader.endObject();
                                String strConcat = strNextString12 == null ? " identifier" : "";
                                if (strNextString13 == null) {
                                    strConcat = strConcat.concat(" version");
                                }
                                if (!strConcat.isEmpty()) {
                                    throw new IllegalStateException("Missing required properties:".concat(strConcat));
                                }
                                aVar2.f19467f = new i(strNextString12, strNextString13, strNextString14, strNextString15, strNextString16, strNextString17);
                                break;
                                break;
                            case "user":
                                jsonReader.beginObject();
                                String strNextString18 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName7 = jsonReader.nextName();
                                    strNextName7.getClass();
                                    if (strNextName7.equals("identifier")) {
                                        strNextString18 = jsonReader.nextString();
                                        if (strNextString18 == null) {
                                            throw new NullPointerException("Null identifier");
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                String str2 = strNextString18 == null ? " identifier" : "";
                                if (!str2.isEmpty()) {
                                    throw new IllegalStateException("Missing required properties:".concat(str2));
                                }
                                aVar2.f19468g = new w(strNextString18);
                                break;
                                break;
                            case "generator":
                                String strNextString19 = jsonReader.nextString();
                                if (strNextString19 == null) {
                                    throw new NullPointerException("Null generator");
                                }
                                aVar2.f19463a = strNextString19;
                                break;
                                break;
                            case "crashed":
                                aVar2.f19466e = Boolean.valueOf(jsonReader.nextBoolean());
                                break;
                            case "generatorType":
                                aVar2.f19472k = Integer.valueOf(jsonReader.nextInt());
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    aVar.f19423g = aVar2.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static yd.b h(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                yd.b bVarG = g(jsonReader);
                jsonReader.close();
                return bVarG;
            } catch (Throwable th2) {
                try {
                    jsonReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IllegalStateException e4) {
            throw new IOException(e4);
        }
    }
}
