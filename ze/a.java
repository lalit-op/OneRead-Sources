package ze;

import com.rtfparserkit.rtf.Command;
import com.rtfparserkit.rtf.CommandType;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends fd.b {
    public Command t = Command.rtf;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayDeque f19952u = new ArrayDeque();

    /* JADX INFO: renamed from: ze.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0247a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19953a;

        static {
            int[] iArr = new int[Command.values().length];
            f19953a = iArr;
            try {
                iArr[Command.rtf.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19953a[Command.pntext.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19953a[Command.fldrslt.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19953a[Command.par.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19953a[Command.line.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19953a[Command.row.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19953a[Command.tab.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19953a[Command.cell.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public abstract void Y(String str);

    @Override // af.a
    public final void h() {
        this.f19952u.push(this.t);
    }

    @Override // af.a
    public final void k(String str) {
        int i10 = C0247a.f19953a[this.t.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            Y(str);
        }
    }

    @Override // af.a
    public final void l(Command command, int i10, boolean z10) {
        String str;
        if (command.getCommandType() == CommandType.Destination) {
            this.t = command;
        }
        switch (C0247a.f19953a[command.ordinal()]) {
            case 4:
            case 5:
            case 6:
                str = "\n";
                break;
            case 7:
            case 8:
                str = "\t";
                break;
            default:
                return;
        }
        Y(str);
    }

    @Override // af.a
    public final void m() {
        this.t = (Command) this.f19952u.pop();
    }
}
