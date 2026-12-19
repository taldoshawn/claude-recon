package f92;

import d98.mk;
import f88.jt;
import f88.ld;
import f88.qs;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class d3 implements f60.b7, f60.b8, f60.bz, f60.d1 {
    public final /* synthetic */ d6 CF;

    public /* synthetic */ d3(d6 d6Var) {
        this.CF = d6Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    public Object B(ld ldVar, f72.x xVar) {
        d2 d2Var;
        String str;
        dl dlVar;
        Long lK;
        dl dlVar2;
        p51.k kVar;
        Object objB3 = xVar.CG;
        p51.j.F(objB3);
        if (xVar.CH) {
            d2Var = (d2) objB3;
            if (d2Var != null || d2Var.H != null) {
                str = null;
                if (d2Var != null && (dlVar2 = d2Var.H) != null && (kVar = dlVar2.G) != null) {
                    str = (String) kVar.CF;
                }
                if (p70.q.H(str, "received_message_read_rate_limited")) {
                    return f60.bv.CH;
                }
                return (d2Var != null || (dlVar = d2Var.H) == null || (lK = m.K(dlVar)) == null || lK.longValue() != 5) ? f60.br.CH : f60.bs.CH;
            }
            f60.bx bxVar = (f60.bx) d2Var.G;
            if (bxVar != null) {
                return bxVar;
            }
        } else if (ldVar.N.length() != 0) {
            String str2 = ldVar.N;
            bm bmVar = new bm();
            bmVar.M(8);
            bmVar.H(str2);
            f15.gb gbVar = new f15.gb(new h7(70, bmVar.L()), new f91.db((byte) 21));
            xVar.CH = true;
            d6 d6Var = this.CF;
            objB3 = d6Var.B3(gbVar, new f41.d2(d6Var, xVar, (byte) 23));
            p59.b bVar = p59.b.CF;
            if (objB3 == bVar) {
                return bVar;
            }
            d2Var = (d2) objB3;
            if (d2Var != null) {
            }
            str = null;
            if (d2Var != null) {
                str = (String) kVar.CF;
            }
            if (p70.q.H(str, "received_message_read_rate_limited")) {
                return f60.bv.CH;
            }
            if (d2Var != null) {
            }
        }
        return f60.bt.CH;
    }

    @Override // f60.d1
    public Object C(String str, mk mkVar) {
        return F(str, new f72.x(this, mkVar, (byte) 16));
    }

    @Override // f60.b7
    public Object D(String str, String str2, String str3, p58.f fVar) {
        d6 d6Var = this.CF;
        return d6Var.T(str, str2, str3, new f72.x(d6Var, fVar, (byte) 13));
    }

    public Object F(String str, f72.x xVar) {
        qs qsVar;
        dl dlVar;
        Long lK;
        Long lK2;
        Object objB3 = xVar.CG;
        p51.j.F(objB3);
        if (!xVar.CH) {
            bm bmVar = new bm();
            bmVar.M(6);
            bmVar.H(str);
            f15.gb gbVar = new f15.gb(new h7(70, bmVar.L()), new f91.db((byte) 20));
            xVar.CH = true;
            d6 d6Var = this.CF;
            objB3 = d6Var.B3(gbVar, new f41.d2(d6Var, xVar, (byte) 23));
            p59.b bVar = p59.b.CF;
            if (objB3 == bVar) {
                return bVar;
            }
        }
        d2 d2Var = (d2) objB3;
        boolean z = true;
        if (d2Var != null && ((dlVar = d2Var.H) == null || (((lK = m.K(dlVar)) != null && lK.longValue() == 3) || ((lK2 = m.K(dlVar)) != null && lK2.longValue() == 5)))) {
            z = false;
        }
        if (d2Var == null || (qsVar = (qs) d2Var.G) == null) {
            return z ? f60.cw.CH : f60.cz.CH;
        }
        return new f60.cx(qsVar);
    }

    public Object G(String str, f44.dp dpVar) {
        boolean z;
        d6 d6Var = this.CF;
        gf gfVar = (gf) d6Var.CG;
        Object objT = dpVar.CG;
        p51.j.F(objT);
        if (dpVar.CH) {
            str = (String) dpVar.CJ;
        } else {
            dpVar.CJ = str;
            dpVar.CH = true;
            objT = d6Var.T(str, null, null, new f72.x(d6Var, dpVar, (byte) 13));
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        }
        f60.dj djVar = (f60.dj) objT;
        if (gfVar.Z() == null) {
            z = false;
            break;
        }
        p83.f fVar = gfVar.B7().C;
        z = true;
        if (fVar == null || !fVar.isEmpty()) {
            Iterator<E> it = fVar.iterator();
            while (it.hasNext()) {
                if (p70.q.H(((jt) it.next()).JX, str)) {
                    z = false;
                    break;
                }
            }
        }
        return ((djVar instanceof f60.dg) && z) ? new f60.dg(null, null) : djVar;
    }

    @Override // f60.bz
    public Object H(ld ldVar, g51.f fVar) {
        return B(ldVar, new f72.x(this, fVar, (byte) 14));
    }

    @Override // f60.b8
    public Object T(String str, p58.f fVar) {
        return G(str, new f44.dp(this, fVar, (byte) 23));
    }
}
