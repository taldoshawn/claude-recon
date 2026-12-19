package f4;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class c7 implements c4 {
    public final c3 B(KeyEvent keyEvent) {
        int iZ = c6.Z(keyEvent);
        c3 c3Var = null;
        if (c6.P(iZ, 9)) {
            long jQ = l6.g.Q(keyEvent);
            if (l6.c.B(jQ, 90194313216L)) {
                c3Var = c3.SELECT_LINE_LEFT;
            } else if (l6.c.B(jQ, 94489280512L)) {
                c3Var = c3.SELECT_LINE_RIGHT;
            } else if (l6.c.B(jQ, 81604378624L)) {
                c3Var = c3.SELECT_HOME;
            } else if (l6.c.B(jQ, 85899345920L)) {
                c3Var = c3.SELECT_END;
            }
        } else if (c6.P(iZ, 1)) {
            long jQ2 = l6.g.Q(keyEvent);
            if (l6.c.B(jQ2, 90194313216L)) {
                c3Var = c3.LINE_LEFT;
            } else if (l6.c.B(jQ2, 94489280512L)) {
                c3Var = c3.LINE_RIGHT;
            } else if (l6.c.B(jQ2, 81604378624L)) {
                c3Var = c3.HOME;
            } else if (l6.c.B(jQ2, 85899345920L)) {
                c3Var = c3.END;
            } else if (l6.c.B(jQ2, 287762808832L)) {
                c3Var = c3.DELETE_FROM_LINE_START;
            }
        }
        return c3Var == null ? c6.B.B7(keyEvent) : c3Var;
    }
}
