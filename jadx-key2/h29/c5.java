package h29;

import d00.dl;
import e4.dn;
import h14.gs;
import h9.ct;
import java.util.LinkedHashMap;
import p90.cx;

/* JADX INFO: loaded from: classes.dex */
public final class c5 {
    public final b7 B;
    public final d00.b8 C;
    public final g66.bg D;
    public final g62.c F;
    public final g12.z G;
    public final j4.b1 H = new j4.b1();
    public final LinkedHashMap J = new LinkedHashMap();
    public cx K;
    public boolean L;
    public String M;

    public c5(b7 b7Var, d00.b8 b8Var, g66.bg bgVar, g62.c cVar, g12.z zVar) {
        this.B = b7Var;
        this.C = b8Var;
        this.D = bgVar;
        this.F = cVar;
        this.G = zVar;
    }

    public final void B(c26.v vVar, h9.m mVar, final int i) {
        String strCP;
        dl dlVarD;
        final c26.v vVar2 = vVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-504399183);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, this, i, g51.d.H5(bfVar, vVar, i, 1, i)))) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                vVar2 = (c26.v) g17.b.C(c26.v.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            d00.b5 b5VarC = C();
            d00.bg bgVar = null;
            if (b5VarC != null && (dlVarD = c6.D(b5VarC)) != null) {
                bgVar = dlVarD.D;
            }
            final byte b = 0;
            if (bgVar == null) {
                bfVar.CD(1534604765);
                bfVar.Z(false);
                strCP = null;
            } else {
                bfVar.CD(1534604766);
                strCP = h01.bv.CP(bgVar, d5.t.Z(bfVar), bfVar, 0);
                bfVar.Z(false);
            }
            if (strCP == null) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new p69.j(this) { // from class: h29.c3
                        public final /* synthetic */ c5 CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            c26.v vVar3 = vVar2;
                            c5 c5Var = this.CG;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    c5Var.B(vVar3, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    c5Var.B(vVar3, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            k40.b5.F(0.0f, 0, 432, 0, 4080, vVar2, bfVar, null, dn.F(j6.s.CF, 1.0f), k40.b5.S(strCP, new Object[0], null, bfVar, 12), null, null, null, null, null, false);
        } else {
            bfVar.C4();
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j(this) { // from class: h29.c3
                public final /* synthetic */ c5 CG;

                {
                    this.CG = this;
                }

                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    c26.v vVar3 = vVar2;
                    c5 c5Var = this.CG;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            c5Var.B(vVar3, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            c5Var.B(vVar3, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public final d00.b5 C() {
        d00.b5 b5Var = (d00.b5) p52.b2.CF(this.B.B0());
        if (b5Var == null || c00.h.Q(b5Var)) {
            return null;
        }
        return b5Var;
    }

    public final d00.c6 D(dl dlVar) {
        String str = dlVar.K;
        if (str == null) {
            return null;
        }
        d00.c6 c6Var = (d00.c6) this.H.get(str);
        return c6Var == null ? d00.c6.CH : c6Var;
    }

    public final boolean F() {
        dl dlVarD;
        d00.b5 b5Var = (d00.b5) p52.b2.CF(this.B.B0());
        return (b5Var == null || (dlVarD = c6.D(b5Var)) == null || !dlVarD.P) ? false : true;
    }

    public final Object G(String str, f98.j jVar) {
        d00.c6 c6VarB38;
        d00.c5 c5Var;
        Object objC2 = jVar.CG;
        p51.j.F(objC2);
        boolean z = jVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            str = (String) jVar.CJ;
        } else {
            long jD = this.F.D();
            k26.b8 b8Var = new k26.b8(str);
            LinkedHashMap linkedHashMap = this.J;
            Long l = (Long) linkedHashMap.get(b8Var);
            if (l != null && jD - l.longValue() < p80.j.P(c6.B)) {
                return b2Var;
            }
            linkedHashMap.put(new k26.b8(str), new Long(jD));
            long j = c6.C;
            gs gsVar = new gs((Object) this, (Object) str, (byte) 5);
            jVar.CJ = str;
            jVar.CH = true;
            objC2 = p90.b9.C2(j, gsVar, jVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC2;
        d27.f fVar = gVar instanceof d27.f ? (d27.f) gVar : null;
        if (fVar == null || (c5Var = (d00.c5) fVar.CG) == null || (c6VarB38 = c5Var.B38()) == null) {
            c6VarB38 = d00.c6.CH;
        }
        this.H.put(str, c6VarB38);
        return b2Var;
    }
}
