package f94;

import d98.dj8;
import e92.d2;
import f33.ck4;
import f88.lg;
import java.util.LinkedHashMap;
import k32.dx;
import k32.fm;
import p90.cx;
import p93.d1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ bc_ CG;

    public /* synthetic */ w(bc_ bc_Var, byte b) {
        this.CF = b;
        this.CG = bc_Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        bc_ bc_Var = this.CG;
        switch (b) {
            case 0:
                return new cl((g04.f) obj, new f62.bv(bc_Var, (byte) 4));
            case 1:
                p96.f fVar = bc_Var.K8;
                c7 c7Var = (c7) ((ck) obj);
                LinkedHashMap linkedHashMap = bc_Var.KS;
                f95.p pVar = bc_Var.KV;
                f98.l lVar = bc_Var.K9;
                p58.f fVar2 = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                if (c7Var instanceof bv) {
                    lVar.N = p93.v.D(Boolean.FALSE);
                    bc_Var.KR = p90.b9.BF(fVar, bc_Var.KQ, 0, new e77.t(bc_Var, c7Var, fVar2, (byte) 23), 2);
                } else if (c7Var.equals(bj.CH)) {
                    cx cxVar = bc_Var.KR;
                    if (cxVar != null) {
                        cxVar.J(null);
                    }
                    bc_Var.KR = null;
                } else if (c7Var instanceof bt) {
                    bt btVar = (bt) c7Var;
                    int iB39 = btVar.B39();
                    lg lgVarB40 = btVar.B40();
                    Long lB38 = btVar.B38();
                    cx cxVar2 = (cx) pVar.M;
                    if (cxVar2 != null) {
                        cxVar2.J(null);
                    }
                    pVar.M = p90.b9.BF((p96.f) pVar.L, null, 0, new d65.t((Object) pVar, iB39, (Object) lgVarB40, (Object) lB38, (byte) 6), 3);
                } else if (c7Var.equals(bk.CH)) {
                    cx cxVar3 = (cx) pVar.M;
                    if (cxVar3 != null) {
                        cxVar3.J(null);
                    }
                    pVar.M = null;
                } else if (c7Var.equals(c8.CH)) {
                    p90.b9.BF((p96.f) pVar.L, null, 0, new f43.q((Object) pVar, (byte) 16), 3);
                } else {
                    byte b44 = 1;
                    if (c7Var instanceof c2) {
                        cx cxVar4 = bc_Var.KX;
                        p90.bf bfVar = bc_Var.L1;
                        if (bfVar != null) {
                            bfVar.J(null);
                        }
                        cx cxVar5 = bc_Var.L2;
                        if (cxVar5 != null) {
                            cxVar5.J(null);
                        }
                        p90.bf bfVarM = p90.b9.M(fVar, null, 0, new b5(cxVar4, bc_Var, c7Var, b44), 3);
                        bc_Var.L1 = bfVarM;
                        bc_Var.L2 = p90.b9.BF(fVar, null, 0, new b5((Object) bfVarM, (Object) bc_Var, (Object) c7Var, (byte) (objArr3 == true ? 1 : 0)), 3);
                    } else if (c7Var.equals(c5.CH)) {
                        bc_Var.KX = p90.b9.BF(fVar, null, 0, new ck4(bc_Var, bc_Var.KX, bc_Var.L1, (byte) 15), 3);
                    } else if (c7Var.equals(bz.CH)) {
                        cx cxVar6 = bc_Var.KZ;
                        if (cxVar6 == null || !cxVar6.F()) {
                            bc_Var.KZ = p90.b9.BF(fVar, null, 0, new b6(bc_Var, (byte) (objArr2 == true ? 1 : 0)), 3);
                        }
                    } else if (c7Var.equals(c0.CH)) {
                        cx cxVar7 = bc_Var.L0;
                        if (cxVar7 == null || !cxVar7.F()) {
                            bc_Var.L0 = p90.b9.BF(fVar, null, 0, new b6(bc_Var, b44), 3);
                        }
                    } else if (c7Var.equals(c1.CH)) {
                        cx cxVar8 = bc_Var.L3;
                        if (cxVar8 != null) {
                            cxVar8.J(null);
                        }
                        bc_Var.L3 = p90.b9.BF(fVar, null, 0, new d2(bc_Var, (byte) 29), 3);
                    } else if (c7Var instanceof cd) {
                        p90.c7 c7Var2 = (p90.c7) linkedHashMap.put(dx.B(((cd) c7Var).B39()), p90.b9.BF(fVar, null, 0, new b7(bc_Var, c7Var, objArr == true ? 1 : 0), 3));
                        if (c7Var2 != null) {
                            c7Var2.J(null);
                        }
                    } else if (c7Var instanceof bl) {
                        p90.c7 c7Var3 = (p90.c7) linkedHashMap.remove(dx.B(((bl) c7Var).B38()));
                        if (c7Var3 != null) {
                            c7Var3.J(null);
                        }
                    } else if (c7Var instanceof bg) {
                        bg bgVar = (bg) c7Var;
                        lVar.J(bgVar.WC(), bgVar.B38());
                    } else if (c7Var instanceof bh) {
                        p90.c7 c7Var4 = (p90.c7) bc_Var.KT.put(fm.B(((bh) c7Var).B38().WC()), p90.b9.BF(fVar, null, 0, new b7(bc_Var, c7Var, b44), 3));
                        if (c7Var4 != null) {
                            c7Var4.J(null);
                        }
                    } else if (c7Var instanceof bn) {
                        bn bnVar = (bn) c7Var;
                        lVar.L(bnVar.WC(), bnVar.B38());
                    } else if (c7Var instanceof br) {
                        lVar.K(((br) c7Var).B());
                    } else if (c7Var instanceof bs) {
                        boolean zB38 = ((bs) c7Var).B38();
                        d1 d1Var = lVar.N;
                        Boolean boolValueOf = Boolean.valueOf(zB38);
                        d1Var.getClass();
                        d1Var.R(null, boolValueOf);
                    } else if (c7Var instanceof c6) {
                        dj8.CF.invoke(((c6) c7Var).B38());
                    } else {
                        if (!(c7Var instanceof bf)) {
                            o80.k.X();
                            return null;
                        }
                        bc_Var.KK.C(((bf) c7Var).B38());
                    }
                }
                return p51.b2.B;
            default:
                bc_Var.KH = obj;
                return p51.b2.B;
        }
    }
}
