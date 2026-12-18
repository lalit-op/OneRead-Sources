package com.rtfparserkit.parser.standard;

import com.rtfparserkit.rtf.Command;
import com.rtfparserkit.rtf.CommandType;
import java.io.UnsupportedEncodingException;
import java.util.ArrayDeque;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements af.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f10084g = new e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f10085h = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f10086i = new g();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f10087j = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cf.b f10088a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10091e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f10089b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cf.c f10090c = new cf.c();
    public final ArrayDeque d = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f10092f = new HashMap();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10093a;

        static {
            int[] iArr = new int[Command.values().length];
            f10093a = iArr;
            try {
                iArr[Command.f10123u.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10093a[Command.f10124uc.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10093a[Command.upr.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10093a[Command.emdash.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10093a[Command.endash.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10093a[Command.emspace.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10093a[Command.enspace.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10093a[Command.qmspace.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10093a[Command.bullet.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10093a[Command.lquote.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10093a[Command.rquote.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10093a[Command.ldblquote.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10093a[Command.rdblquote.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10093a[Command.backslash.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10093a[Command.opencurly.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10093a[Command.closecurly.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10093a[Command.f10107f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f10093a[Command.fcharset.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f10093a[Command.cpg.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f10093a[Command.ansi.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f10093a[Command.f10115pc.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f10093a[Command.pca.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f10093a[Command.mac.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f10093a[Command.ansicpg.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
        }
    }

    public final void a(Command command, int i10, boolean z10, boolean z11) {
        b(new b(command, i10, z10, z11));
    }

    public final void b(h hVar) {
        this.f10088a.e(hVar);
        if (this.f10088a.b()) {
            this.f10088a = (cf.b) this.f10089b.pop();
        }
    }

    @Override // af.a
    public final void c(byte[] bArr) {
        try {
            if (bArr.length != 0) {
                int i10 = this.f10091e;
                if (i10 < bArr.length) {
                    int length = bArr.length - i10;
                    cf.c cVar = this.f10090c;
                    if (!cVar.f5126a) {
                        cVar.f5126a = true;
                        cVar.d = (String) this.f10092f.get(0);
                    }
                    cf.c cVar2 = this.f10090c;
                    String str = cVar2.d;
                    if (str == null) {
                        str = cVar2.f5128c;
                    }
                    b(new j(new String(bArr, i10, length, str)));
                }
                this.f10091e = 0;
            }
        } catch (UnsupportedEncodingException e4) {
            throw new RuntimeException(e4);
        }
    }

    public final void d(char c4) {
        b(new j(Character.toString(c4)));
    }

    @Override // af.a
    public final void e() {
        b(f10084g);
    }

    public final void f(String str) {
        String str2;
        if (str == null || (str2 = (String) cf.a.f5125a.get(str)) == null) {
            return;
        }
        this.f10092f.put(Integer.valueOf(this.f10090c.f5127b), str2);
    }

    @Override // af.a
    public final void h() {
        b(f10086i);
        this.d.push(this.f10090c);
        this.f10090c = new cf.c(this.f10090c);
    }

    @Override // af.a
    public final void k(String str) {
        b(new j(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    @Override // af.a
    public final void l(Command command, int i10, boolean z10) {
        boolean z11;
        char c4;
        String str = null;
        if (command.getCommandType() == CommandType.Encoding) {
            switch (a.f10093a[command.ordinal()]) {
                case 20:
                    str = "Cp1252";
                    break;
                case 21:
                    str = "Cp437";
                    break;
                case 22:
                    str = "Cp850";
                    break;
                case 23:
                    str = "MacRoman";
                    break;
                case 24:
                    if (z10) {
                        HashMap map = cf.a.f5125a;
                        if (i10 < 0) {
                            i10 += 65536;
                        }
                        str = (String) map.get(Integer.toString(i10));
                    }
                    break;
            }
            if (str != null) {
                this.f10090c.f5128c = str;
                return;
            }
            return;
        }
        h hVarC = this.f10088a.c();
        if (hVarC.getType() == ParserEventType.COMMAND_EVENT) {
            if (((b) hVarC).f10079a == Command.optionalcommand) {
                this.f10088a.d();
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        switch (a.f10093a[command.ordinal()]) {
            case 1:
                if (i10 < 0) {
                    i10 += 65536;
                }
                d((char) i10);
                this.f10091e = this.f10090c.f5129e;
                return;
            case 2:
                this.f10090c.f5129e = i10;
                return;
            case 3:
                b bVar = new b(command, i10, z10, z11);
                k kVar = new k(this.f10088a);
                kVar.e(bVar);
                this.f10089b.push(this.f10088a);
                this.f10088a = kVar;
                return;
            case 4:
                c4 = 8212;
                break;
            case 5:
                c4 = 8211;
                break;
            case 6:
                c4 = 8195;
                break;
            case 7:
                c4 = 8194;
                break;
            case 8:
                c4 = 8197;
                break;
            case 9:
                c4 = 8226;
                break;
            case 10:
                c4 = 8216;
                break;
            case 11:
                c4 = 8217;
                break;
            case 12:
                c4 = 8220;
                break;
            case 13:
                c4 = 8221;
                break;
            case 14:
                c4 = '\\';
                break;
            case 15:
                c4 = '{';
                break;
            case 16:
                c4 = '}';
                break;
            case 17:
                cf.c cVar = this.f10090c;
                cVar.f5126a = true;
                cVar.f5127b = i10;
                cVar.d = (String) this.f10092f.get(Integer.valueOf(i10));
                a(command, i10, z10, z11);
                return;
            case 18:
                if (i10 >= 0 && i10 < 256) {
                    str = a0.a.q0[i10];
                }
                f(str);
                a(command, i10, z10, z11);
                return;
            case 19:
                f(Integer.toString(i10));
                a(command, i10, z10, z11);
                return;
            default:
                a(command, i10, z10, z11);
                return;
        }
        d(c4);
    }

    @Override // af.a
    public final void m() {
        b(f10087j);
        this.f10090c = (cf.c) this.d.pop();
    }

    @Override // af.a
    public final void o() {
        b(f10085h);
    }

    @Override // af.a
    public final void p(byte[] bArr) {
        b(new com.rtfparserkit.parser.standard.a(bArr));
    }
}
