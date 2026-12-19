package d37;

import d54.bd0;
import d54.bn1;
import d54.bp7;
import d54.wc;
import d54.xw;
import d98.b55;
import d98.bt7;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jh implements p69.j {
    public final /* synthetic */ byte CF = 4;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;

    public /* synthetic */ jh(int i, p69.b bVar, p69.j jVar, p69.j jVar2, j77.dl dlVar, j77.f9 f9Var, j77.b7 b7Var, p69.b bVar2, p69.b bVar3, p69.b bVar4) {
        this.CK = i;
        this.CG = bVar;
        this.CH = jVar;
        this.CM = jVar2;
        this.CN = dlVar;
        this.CP = f9Var;
        this.JX = b7Var;
        this.CJ = bVar2;
        this.CL = bVar3;
        this.JZ = bVar4;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.JZ;
        Object obj4 = this.CL;
        Object obj5 = this.JX;
        Object obj6 = this.CP;
        Object obj7 = this.CN;
        Object obj8 = this.CM;
        Object obj9 = this.CH;
        int i = this.CK;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                com.anthropic.claude.app.b4.B(this.CG, this.CJ, (p69.b) obj4, (p69.g) obj8, (p93.p) obj7, (p93.p) obj6, (p92.p) obj5, (j29.c) obj3, (p69.j) obj9, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                com.anthropic.claude.app.main.r.F((l08.j) obj4, (d47.ct) obj8, (d45.g) obj7, (d48.x) obj6, (cf) obj5, this.CG, (p69.j) obj9, this.CJ, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                xw.N((l04.b6) obj4, (l04.ds) obj7, (wc) obj6, (p69.g) obj8, (bn1) obj5, (bt7) obj3, this.CG, this.CJ, (bp7) obj9, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                bd0.Q((l04.b6) obj4, this.CG, this.CJ, (b55) obj7, (h70.b5) obj6, (d44.fp) obj5, (f86.r) obj3, (List) obj9, (p69.g) obj8, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                p69.j jVar = (p69.j) obj9;
                p69.j jVar2 = (p69.j) obj8;
                j77.dl dlVar = (j77.dl) obj7;
                j77.f9 f9Var = (j77.f9) obj6;
                j77.b7 b7Var = (j77.b7) obj5;
                p69.b bVar = (p69.b) obj4;
                p69.b bVar2 = (p69.b) obj3;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (!bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    bfVar.C8(-76567282, Integer.valueOf(i));
                    boolean zBooleanValue = ((Boolean) this.CG.invoke()).booleanValue();
                    j6.w wVarH = e4.dn.H(j6.s.CF, 1.0f);
                    boolean zL = bfVar.L(jVar);
                    Object objBV = bfVar.BV();
                    h9.bs bsVar = h9.l.B;
                    if (zL || objBV == bsVar) {
                        objBV = new hl(jVar, (byte) 7);
                        bfVar.CQ(objBV);
                    }
                    p69.g gVar = (p69.g) objBV;
                    boolean zL2 = bfVar.L(bVar);
                    Object objBV2 = bfVar.BV();
                    if (zL2 || objBV2 == bsVar) {
                        objBV2 = new e00.hr(bVar, (byte) 9);
                        bfVar.CQ(objBV2);
                    }
                    j77.d4.P(gVar, jVar2, dlVar, zBooleanValue, wVarH, null, f9Var, b7Var, this.CJ, (p69.b) objBV2, null, bVar2, null, null, null, false, bfVar, 25088, 0, 62496);
                    bfVar.Z(false);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ jh(l04.b6 b6Var, l04.ds dsVar, wc wcVar, p69.g gVar, bn1 bn1Var, bt7 bt7Var, p69.b bVar, p69.b bVar2, bp7 bp7Var, int i) {
        this.CL = b6Var;
        this.CN = dsVar;
        this.CP = wcVar;
        this.CM = gVar;
        this.JX = bn1Var;
        this.JZ = bt7Var;
        this.CG = bVar;
        this.CJ = bVar2;
        this.CH = bp7Var;
        this.CK = i;
    }

    public /* synthetic */ jh(l04.b6 b6Var, p69.b bVar, p69.b bVar2, b55 b55Var, h70.b5 b5Var, d44.fp fpVar, f86.r rVar, List list, p69.g gVar, int i) {
        this.CL = b6Var;
        this.CG = bVar;
        this.CJ = bVar2;
        this.CN = b55Var;
        this.CP = b5Var;
        this.JX = fpVar;
        this.JZ = rVar;
        this.CH = list;
        this.CM = gVar;
        this.CK = i;
    }

    public /* synthetic */ jh(l08.j jVar, d47.ct ctVar, d45.g gVar, d48.x xVar, cf cfVar, p69.b bVar, p69.j jVar2, p69.b bVar2, j6.w wVar, int i) {
        this.CL = jVar;
        this.CM = ctVar;
        this.CN = gVar;
        this.CP = xVar;
        this.JX = cfVar;
        this.CG = bVar;
        this.CH = jVar2;
        this.CJ = bVar2;
        this.JZ = wVar;
        this.CK = i;
    }

    public /* synthetic */ jh(p69.b bVar, p69.b bVar2, p69.b bVar3, p69.g gVar, p93.p pVar, p93.p pVar2, p92.p pVar3, j29.c cVar, p69.j jVar, int i) {
        this.CG = bVar;
        this.CJ = bVar2;
        this.CL = bVar3;
        this.CM = gVar;
        this.CN = pVar;
        this.CP = pVar2;
        this.JX = pVar3;
        this.JZ = cVar;
        this.CH = jVar;
        this.CK = i;
    }
}
