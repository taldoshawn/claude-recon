package d72;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class fv implements p69.l {
    public final /* synthetic */ List CF;
    public final /* synthetic */ k65.bb CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ j6.w CJ;
    public final /* synthetic */ p51.k CK;
    public final /* synthetic */ p69.g CL;
    public final /* synthetic */ h9.cs CM;
    public final /* synthetic */ p69.g CN;
    public final /* synthetic */ boolean CP;
    public final /* synthetic */ p80.n JX;
    public final /* synthetic */ rd JZ;
    public final /* synthetic */ p69.j K0;
    public final /* synthetic */ k56.m4 K1;
    public final /* synthetic */ p69.g K2;

    public fv(List list, k65.bb bbVar, String str, j6.w wVar, p51.k kVar, p69.g gVar, h9.cs csVar, p69.g gVar2, boolean z, p80.n nVar, rd rdVar, p69.j jVar, k56.m4 m4Var, p69.g gVar3) {
        this.CF = list;
        this.CG = bbVar;
        this.CH = str;
        this.CJ = wVar;
        this.CK = kVar;
        this.CL = gVar;
        this.CM = csVar;
        this.CN = gVar2;
        this.CP = z;
        this.JX = nVar;
        this.JZ = rdVar;
        this.K0 = jVar;
        this.K1 = m4Var;
        this.K2 = gVar3;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        k65.bd bdVarC1;
        j6.w wVar;
        e7.q qVar = (e7.q) obj;
        int iIntValue = ((Number) obj2).intValue();
        h9.m mVar = (h9.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if (g51.d.JF(mVar, g51.d.S(mVar, iIntValue, iIntValue2, g51.d.F(mVar, qVar, iIntValue2, iIntValue2)))) {
            d23.h hVar = (d23.h) this.CF.get(iIntValue);
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(239487853);
            d23.g gVar = hVar.B;
            d23.d dVar = gVar instanceof d23.d ? (d23.d) gVar : null;
            if (this.CG == null || dVar == null) {
                bfVar.CD(239631164);
                bfVar.Z(false);
                bdVarC1 = null;
            } else {
                bfVar.CD(-546461409);
                bdVarC1 = rz.C1(this.CG, dVar.B, gd.CJ, null, bfVar, 384, 8);
                bfVar.Z(false);
            }
            boolean zEquals = nh.BJ(hVar).equals(this.CH);
            j6.w wVar2 = j6.s.CF;
            j6.w wVar3 = wVar2;
            if (zEquals) {
                wVar3 = this.CJ;
            }
            p51.k kVar = this.CK;
            if (kVar != null && (wVar = (j6.w) kVar.CG) != null) {
                if (!p70.q.H(kVar.CF, nh.BJ(hVar))) {
                    wVar = null;
                }
                if (wVar != null) {
                    wVar2 = wVar;
                }
            }
            h9.j.C(this.CM, i9.k.G(-1121954687, new fs((p69.b) this.CL.invoke(hVar), this.CN, qVar, bdVarC1, this.CP, hVar, this.JX, this.JZ, wVar3.TS(wVar2), this.K0, this.K1, dVar, this.K2), bfVar), bfVar, 56);
            bfVar.Z(false);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }
}
