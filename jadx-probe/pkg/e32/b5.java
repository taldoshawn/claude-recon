package e32;

import android.view.KeyEvent;
import j84.ck8;

/* JADX INFO: loaded from: classes6.dex */
public final class b5 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;

    public /* synthetic */ b5(p69.b bVar, byte b) {
        this.CF = b;
        this.CG = bVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean zHasNoModifiers = false;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                KeyEvent keyEvent = ((l6.d) obj).B;
                bVar.invoke();
                return Boolean.TRUE;
            case 1:
                KeyEvent keyEvent2 = ((l6.d) obj).B;
                if (l6.g.R(keyEvent2) == 2 && l6.c.B(((long) keyEvent2.getKeyCode()) << 32, 481036337152L) && keyEvent2.hasNoModifiers() && !k56.q.BB(keyEvent2)) {
                    zHasNoModifiers = true;
                }
                Boolean boolValueOf = Boolean.valueOf(zHasNoModifiers);
                if (zHasNoModifiers) {
                    bVar.invoke();
                }
                return boolValueOf;
            case 2:
                String str = ((k32.d7) obj).B;
                bVar.invoke();
                return b2Var;
            case 3:
                KeyEvent keyEvent3 = ((l6.d) obj).B;
                bVar.invoke();
                return Boolean.FALSE;
            case 4:
                long j = ((k2.d) obj).B;
                bVar.invoke();
                return b2Var;
            case 5:
                KeyEvent keyEvent4 = ((l6.d) obj).B;
                if (l6.c.B(((long) keyEvent4.getKeyCode()) << 32, 283467841536L) && l6.g.R(keyEvent4) == 2) {
                    zHasNoModifiers = true;
                }
                Boolean boolValueOf2 = Boolean.valueOf(zHasNoModifiers);
                if (zHasNoModifiers && bVar != null) {
                    bVar.invoke();
                }
                return boolValueOf2;
            case 6:
                KeyEvent keyEvent5 = ((l6.d) obj).B;
                long keyCode = ((long) keyEvent5.getKeyCode()) << 32;
                if (l6.c.B(keyCode, 575525617664L)) {
                    zHasNoModifiers = keyEvent5.hasNoModifiers();
                } else if ((l6.c.B(keyCode, 85899345920L) || l6.c.B(keyCode, 81604378624L)) && keyEvent5.isAltPressed() && !keyEvent5.isCtrlPressed() && !keyEvent5.isShiftPressed() && !keyEvent5.isMetaPressed()) {
                    zHasNoModifiers = true;
                }
                if (zHasNoModifiers && l6.g.R(keyEvent5) == 2 && !k56.q.BB(keyEvent5)) {
                    bVar.invoke();
                }
                return Boolean.valueOf(zHasNoModifiers);
            case 7:
                KeyEvent keyEvent6 = ((l6.d) obj).B;
                if (l6.c.B(((long) keyEvent6.getKeyCode()) << 32, 481036337152L) && keyEvent6.hasNoModifiers()) {
                    zHasNoModifiers = true;
                }
                Boolean boolValueOf3 = Boolean.valueOf(zHasNoModifiers);
                if (zHasNoModifiers) {
                    bVar.invoke();
                }
                return boolValueOf3;
            case 8:
                KeyEvent keyEvent7 = ((l6.d) obj).B;
                if (l6.g.R(keyEvent7) == 2 && ck8.B.contains(new l6.c(((long) keyEvent7.getKeyCode()) << 32))) {
                    bVar.invoke();
                }
                return Boolean.FALSE;
            case 9:
                long j30 = ((k2.d) obj).B;
                bVar.invoke();
                return b2Var;
            case 10:
                KeyEvent keyEvent8 = ((l6.d) obj).B;
                bVar.invoke();
                return Boolean.TRUE;
            default:
                KeyEvent keyEvent9 = ((l6.d) obj).B;
                if (!k56.h8.Q(keyEvent9)) {
                    return Boolean.FALSE;
                }
                if (l6.g.R(keyEvent9) == 2 && !k56.q.BB(keyEvent9)) {
                    bVar.invoke();
                }
                return Boolean.TRUE;
        }
    }
}
