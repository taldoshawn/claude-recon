package d71;

import android.view.KeyEvent;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class r3 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public r3(k1.p pVar, e6.b8 b8Var, boolean z, p90.b8 b8Var2) {
        this.CF = (byte) 3;
        this.CK = pVar;
        this.CH = b8Var;
        this.CG = z;
        this.CJ = b8Var2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CJ;
        Object obj3 = this.CK;
        Object obj4 = this.CH;
        boolean z = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                KeyEvent keyEvent = ((l6.d) obj).B;
                Set set = (Set) obj4;
                r5 r5Var = (r5) obj2;
                if (!z || !k56.cr.B8(((long) keyEvent.getKeyCode()) << 32)) {
                    return Boolean.FALSE;
                }
                int iR = l6.g.R(keyEvent);
                if (iR == 2) {
                    if (!k56.q.BB(keyEvent)) {
                        set.add(new l6.c(((long) keyEvent.getKeyCode()) << 32));
                    }
                } else if (iR == 1) {
                    if (!set.remove(new l6.c(((long) keyEvent.getKeyCode()) << 32))) {
                        m1.bh bhVar = r5Var.G;
                        if (bhVar == null || !bhVar.H()) {
                            ((k1.p) obj3).C(true);
                        } else {
                            k1.b2 b2Var = r5Var.P;
                            k1.b2 b2Var2 = k1.b2.C;
                            if (!b2Var.B(7)) {
                                ((k1.p) obj3).C(true);
                            }
                        }
                    } else if (!keyEvent.isCanceled()) {
                        r5Var.D.invoke();
                    }
                }
                return Boolean.TRUE;
            case 1:
                KeyEvent keyEvent2 = ((l6.d) obj).B;
                f0.b8 b8Var = (f0.b8) obj4;
                long keyCode = ((long) keyEvent2.getKeyCode()) << 32;
                int i = 1;
                if (l6.c.B(keyCode, 94489280512L)) {
                    if (!z) {
                        i = -1;
                    }
                } else if (l6.c.B(keyCode, 90194313216L)) {
                    if (z) {
                        i = -1;
                    }
                } else if (!l6.c.B(keyCode, 399431958528L)) {
                    if (!l6.c.B(keyCode, 395136991232L)) {
                        return Boolean.FALSE;
                    }
                    i = -1;
                }
                int iL = p76.v.L(b8Var.B9() + i, p52.v.Q((List) obj2));
                if (iL == b8Var.B9()) {
                    return Boolean.FALSE;
                }
                if (l6.g.R(keyEvent2) == 2) {
                    p90.b9.BF((p90.b8) obj3, null, 0, new d93.bn(b8Var, iL, b44), 3);
                }
                return Boolean.TRUE;
            case 2:
                if (z) {
                    ((h9.c6) obj2).setValue(null);
                }
                return new n4((Set) obj4, (e55.d4) obj3, (byte) 26);
            default:
                KeyEvent keyEvent3 = ((l6.d) obj).B;
                e6.b8 b8Var2 = (e6.b8) obj4;
                k1.p pVar = (k1.p) obj3;
                if (h02.bn.BK(keyEvent3)) {
                    pVar.B(6);
                    return Boolean.TRUE;
                }
                if (b8Var2.M.G()) {
                    return Boolean.TRUE;
                }
                if (z ? h0.cz.T(keyEvent3) : h0.cz.V(keyEvent3)) {
                    p90.b9.BF((p90.b8) obj2, null, 0, new h0.cx(b8Var2, 1, pVar, 1, null), 3);
                    return Boolean.TRUE;
                }
                if (!(z ? h0.cz.V(keyEvent3) : h0.cz.T(keyEvent3))) {
                    return Boolean.FALSE;
                }
                pVar.B(2);
                return Boolean.TRUE;
        }
    }

    public r3(boolean z, h9.c6 c6Var, Set set, e55.d4 d4Var) {
        this.CF = (byte) 2;
        this.CG = z;
        this.CJ = c6Var;
        this.CH = set;
        this.CK = d4Var;
    }

    public /* synthetic */ r3(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
    }
}
