package d71;

import j84.cp8;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k61.cc CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(k61.cc ccVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = ccVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        long jW;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        k61.cc ccVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                boolean z = this.CJ;
                while (!ccVar.F()) {
                    d68.dn dnVar = new d68.dn((byte) 15);
                    this.CJ = true;
                    p58.k kVar = this.CG;
                    kVar.getClass();
                    if (h9.j.B7(kVar).BT(dnVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                boolean z8 = this.CJ;
                while (!ccVar.F()) {
                    j77.d2 d2Var = new j77.d2((byte) 0);
                    this.CJ = true;
                    p58.k kVar2 = this.CG;
                    kVar2.getClass();
                    if (h9.j.B7(kVar2).BT(d2Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 2:
                p51.j.F(obj);
                boolean z10 = this.CJ;
                do {
                    k61.cm cmVarQ = ccVar.Q();
                    if (cmVarQ != null && ccVar.N(cmVarQ)) {
                        return b2Var;
                    }
                    p80.h hVar = p80.j.CG;
                    jW = p80.l.W(50, p80.m.MILLISECONDS);
                    this.CJ = true;
                } while (p90.b9.W(jW, this) != bVar);
                return bVar;
            case 3:
                p51.j.F(obj);
                boolean z11 = this.CJ;
                while (!ccVar.F()) {
                    cp8 cp8Var = new cp8((byte) 21);
                    this.CJ = true;
                    p58.k kVar3 = this.CG;
                    kVar3.getClass();
                    if (h9.j.B7(kVar3).BT(cp8Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 4:
                p51.j.F(obj);
                boolean z12 = this.CJ;
                while (!ccVar.F()) {
                    j85.g2 g2Var = new j85.g2((byte) 13);
                    this.CJ = true;
                    p58.k kVar4 = this.CG;
                    kVar4.getClass();
                    if (h9.j.B7(kVar4).BT(g2Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                p51.j.F(obj);
                boolean z13 = this.CJ;
                while (!ccVar.F()) {
                    j85.g2 g2Var2 = new j85.g2((byte) 18);
                    this.CJ = true;
                    p58.k kVar5 = this.CG;
                    kVar5.getClass();
                    if (h9.j.B7(kVar5).BT(g2Var2, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
        }
    }
}
