package d71;

import f16.dh4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class rl extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ p93.q CH;
    public /* synthetic */ Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rl(byte b) {
        super(3, null);
        this.CF = b;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p93.q qVar = (p93.q) obj;
        p58.f fVar = (p58.f) obj3;
        byte b44 = 3;
        switch (b) {
            case 0:
                rl rlVar = new rl((byte) 0, b44, fVar);
                rlVar.CH = qVar;
                rlVar.CJ = obj2;
                return rlVar.invokeSuspend(b2Var);
            case 1:
                rl rlVar2 = new rl((byte) 1, b44, fVar);
                rlVar2.CH = qVar;
                rlVar2.CJ = obj2;
                return rlVar2.invokeSuspend(b2Var);
            case 2:
                rl rlVar3 = new rl((byte) 2, b44, fVar);
                rlVar3.CH = qVar;
                rlVar3.CJ = obj2;
                return rlVar3.invokeSuspend(b2Var);
            case 3:
                rl rlVar4 = new rl(b44, b44, fVar);
                rlVar4.CH = qVar;
                rlVar4.CJ = obj2;
                return rlVar4.invokeSuspend(b2Var);
            case 4:
                rl rlVar5 = new rl((byte) 4, b44, fVar);
                rlVar5.CH = qVar;
                rlVar5.CJ = obj2;
                return rlVar5.invokeSuspend(b2Var);
            case 5:
                rl rlVar6 = new rl((byte) 5, b44, fVar);
                rlVar6.CH = qVar;
                rlVar6.CJ = obj2;
                return rlVar6.invokeSuspend(b2Var);
            case 6:
                rl rlVar7 = new rl((byte) 6, b44, fVar);
                rlVar7.CH = qVar;
                rlVar7.CJ = obj2;
                return rlVar7.invokeSuspend(b2Var);
            default:
                rl rlVar8 = new rl((byte) 7, b44, fVar);
                rlVar8.CH = qVar;
                rlVar8.CJ = obj2;
                return rlVar8.invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p93.p b4Var;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        Object obj2 = null;
        byte b44 = 17;
        switch (b) {
            case 0:
                p93.q qVar = this.CH;
                Object obj3 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p93.p pVar = (p93.p) obj3;
                if (pVar == null) {
                    pVar = new c13.p(d69.gh.CG, b44);
                }
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar, pVar, this) == bVar ? bVar : b2Var;
            case 1:
                p93.q qVar2 = this.CH;
                Object obj4 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                h34.fw fwVar = (h34.fw) obj4;
                p93.p bfVar = fwVar instanceof e64.z ? new c67.bf(((e64.z) fwVar).C, fwVar, (byte) 11) : new c13.p(fwVar, b44);
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar2, bfVar, this) == bVar ? bVar : b2Var;
            case 2:
                p93.q qVar3 = this.CH;
                Object obj5 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                f04.ct ctVar = (f04.ct) obj5;
                p93.p pVar2 = ctVar != null ? ctVar.G : new c13.p(p52.b9.CF, b44);
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar3, pVar2, this) == bVar ? bVar : b2Var;
            case 3:
                p93.q qVar4 = this.CH;
                Object obj6 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p93.cf cfVar = ((l30.c) obj6).F;
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar4, cfVar, this) == bVar ? bVar : b2Var;
            case 4:
                p93.q qVar5 = this.CH;
                Object obj7 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p93.j jVarBH = p93.v.BH(((dh4) obj7).JX);
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar5, jVarBH, this) == bVar ? bVar : b2Var;
            case 5:
                p93.q qVar6 = this.CH;
                Object obj8 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                List<h34.hg> list = (List) obj8;
                if (list.isEmpty()) {
                    b4Var = new c13.p(obj2, b44);
                } else {
                    ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                    for (h34.hg hgVar : list) {
                        arrayList.add(new c67.bf(hgVar.D, hgVar, (byte) 25));
                    }
                    b4Var = new c17.b4((p93.p[]) p52.b2.DT(arrayList).toArray(new p93.p[0]), b44);
                }
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar6, b4Var, this) == bVar ? bVar : b2Var;
            case 6:
                p93.q qVar7 = this.CH;
                Object obj9 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar7, (p93.p) obj9, this) == bVar ? bVar : b2Var;
            default:
                p93.q qVar8 = this.CH;
                Object obj10 = this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                com.anthropic.voice.internal.readaloud.h hVar = (com.anthropic.voice.internal.readaloud.h) obj10;
                p93.k kVarC = p93.br.C(new j10.l8(hVar.C0, (byte) 14), new j10.l8(hVar.C1, (byte) 15));
                this.CH = null;
                this.CJ = null;
                this.CG = true;
                return p93.v.B4(qVar8, kVarC, this) == bVar ? bVar : b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rl(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }
}
