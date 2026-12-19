package e52;

import d98.d03;
import d98.d07;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ft {
    public final e65.cd B;
    public final p69.g C;
    public final HashMap D = new HashMap();
    public final h9.cj F = h9.j.BH(null);

    public ft(e65.cd cdVar, p69.g gVar) {
        this.B = cdVar;
        this.C = gVar;
    }

    public final void B(final d03 d03Var, final j6.w wVar, h9.m mVar, final int i) {
        e65.cd cdVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(35596025);
        int iBB = g51.d.BB(bfVar, this, i, g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, d03Var, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            boolean zL = bfVar.L(d03Var.J);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                e65.c0 c0VarG = fx.G(d03Var);
                objBV = null;
                if (c0VarG != null && (cdVar = c0VarG.K0) != null) {
                    objBV = cdVar.B38(c0VarG.CF);
                }
                bfVar.CQ(objBV);
            }
            String str = (String) objBV;
            if (str == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j(this) { // from class: e52.fq
                        public final /* synthetic */ ft CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            j6.w wVar2 = wVar;
                            d03 d03Var2 = d03Var;
                            ft ftVar = this.CG;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    ftVar.B(d03Var2, wVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    ftVar.B(d03Var2, wVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iBB, 260), new e50.b8(this, d03Var, (byte) 13)), bfVar);
            e65.cd cdVar2 = this.B;
            fx.C((iBB << 6) & 7168, bfVar, wVar, cdVar2.H, cdVar2.C, (p69.b) g51.r.C(bfVar, g51.r.D(iBB, 256) | bfVar.L(str), new fr(this, str, (byte) 0)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j(this) { // from class: e52.fq
                public final /* synthetic */ ft CG;

                {
                    this.CG = this;
                }

                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    j6.w wVar2 = wVar;
                    d03 d03Var2 = d03Var;
                    ft ftVar = this.CG;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            ftVar.B(d03Var2, wVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            ftVar.B(d03Var2, wVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public final fs C(p25.bd bdVar) {
        return new fs(bdVar, this);
    }

    public final String D(List list, p69.g gVar) {
        Object objPrevious;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            d07 d07Var = (d07) objPrevious;
            if (d07Var instanceof d03) {
                d03 d03Var = (d03) d07Var;
                if (fx.G(d03Var) != null) {
                    String str = d03Var.B;
                    k32.d5 d5Var = (k32.d5) this.F.getValue();
                    String str2 = d5Var != null ? d5Var.B : null;
                    if ((str2 != null ? p70.q.H(str, str2) : false) || ((Boolean) gVar.invoke(d07Var)).booleanValue()) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        d07 d07Var2 = (d07) objPrevious;
        if (d07Var2 != null) {
            return d07Var2.CK();
        }
        return null;
    }
}
