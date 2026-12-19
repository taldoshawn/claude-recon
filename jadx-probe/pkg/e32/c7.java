package e32;

import f16.cb1;
import i97.wb;
import j84.b72;
import j84.bn0;
import j84.c99;
import j84.tv;
import j84.vs;

/* JADX INFO: loaded from: classes6.dex */
public final class c7 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(String str, k61.h hVar, j88.t tVar, k61.cp cpVar, k61.cp cpVar2, h9.c6 c6Var) {
        super(2, null);
        this.CH = (byte) 6;
        this.CL = str;
        this.CK = hVar;
        this.CM = tVar;
        this.CN = cpVar;
        this.CJ = cpVar2;
        this.CP = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:71:0x0198  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Exception {
        String str;
        boolean z;
        boolean z8;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CJ;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        Object obj5 = this.CP;
        Object obj6 = this.CL;
        Object obj7 = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                q41.bf bfVarBT = ((c9) obj7).BT((String) obj6, (String) obj4, (String) obj3, (p69.g) obj2);
                ((p70.b7) obj5).CF = bfVarBT;
                return bfVarBT;
            case 1:
                p51.j.F(obj);
                f34.d0.CR((f34.d0) obj7, ((f29.b0) ((f29.v) obj6)).B, ((f29.bd) obj4).JZ, (p69.g) obj2, null, 24);
                ((p69.b) obj3).invoke();
                ((p69.b) obj5).invoke();
                return b2Var;
            case 2:
                p90.b8 b8Var = (p90.b8) obj4;
                i97.q7 q7Var = (i97.q7) obj3;
                p51.j.F(obj);
                i97.pz pzVar = (i97.pz) obj7;
                if (pzVar != null && (str = (String) obj6) != null) {
                    p90.b9.BF(b8Var, null, 0, new cb1((h0.jh) obj5, str, (byte) 3), 3);
                    i97.q7 q7Var2 = q7Var instanceof i97.q1 ? q7Var : null;
                    if (q7Var2 != null) {
                        q7Var2.L4(pzVar);
                    }
                    p90.b9.BF(b8Var, null, 0, new i97.q4(q7Var, (byte) 8), 3);
                    ((wb) obj2).D();
                }
                return b2Var;
            case 3:
                p51.j.F(obj);
                p69.b bVar = (p69.b) obj6;
                j83.dd ddVar = (j83.dd) obj4;
                c48.d dVar = ((e6.b8) obj3).G;
                b72 b72Var = (b72) obj2;
                h9.c6 c6Var = (h9.c6) obj5;
                int i = tv.D;
                m1.bh bhVar = (m1.bh) ((p69.b) obj7).invoke();
                if (bhVar != null) {
                    if (!bhVar.H()) {
                        bhVar = null;
                    }
                    if (bhVar != null) {
                        long jP = bhVar.P();
                        m1.bh bhVar2 = (m1.bh) bVar.invoke();
                        if (bhVar2 != null) {
                            if (!bhVar2.H()) {
                                bhVar2 = null;
                            }
                            if (bhVar2 != null && ddVar.X() && ddVar.M() == null && !ddVar.K() && ddVar.G0.B7(((h9.cf) dVar.C).N(), ((h9.cf) dVar.D).N(), (int) (jP >> 32), (int) (jP & 4294967295L)) && !((Boolean) b72Var.G.invoke(bhVar2)).booleanValue()) {
                                z = ((Boolean) ((p69.b) c6Var.getValue()).invoke()).booleanValue() ? false : true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                p51.j.F(obj);
                p69.b bVar2 = (p69.b) obj6;
                j83.dd ddVar2 = (j83.dd) obj4;
                c48.d dVar2 = ((e6.b8) obj3).G;
                h9.c6 c6Var2 = (h9.c6) obj2;
                h9.c6 c6Var3 = (h9.c6) obj5;
                int i24 = vs.C;
                m1.bh bhVar3 = (m1.bh) ((p69.b) obj7).invoke();
                if (bhVar3 != null) {
                    if (!bhVar3.H()) {
                        bhVar3 = null;
                    }
                    if (bhVar3 != null) {
                        long jP2 = bhVar3.P();
                        m1.bh bhVar4 = (m1.bh) bVar2.invoke();
                        if (bhVar4 != null) {
                            if (!bhVar4.H()) {
                                bhVar4 = null;
                            }
                            if (bhVar4 != null && ddVar2.M() != null && ddVar2.G0.B7(((h9.cf) dVar2.C).N(), ((h9.cf) dVar2.D).N(), (int) (jP2 >> 32), (int) (jP2 & 4294967295L)) && !((Boolean) ((p69.g) c6Var2.getValue()).invoke(bhVar4)).booleanValue()) {
                                z8 = ((Boolean) ((p69.b) c6Var3.getValue()).invoke()).booleanValue() ? false : true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z8);
            case 5:
                p51.j.F(obj);
                int[] iArr = (int[]) obj7;
                j83.p0 p0Var = (j83.p0) obj6;
                if (iArr[0] != p0Var.CG.N()) {
                    bn0 bn0Var = (bn0) obj4;
                    bn0Var.BG(new c99((Object) bn0Var, obj2, obj3, obj5, (byte) 10));
                }
                iArr[0] = p0Var.CG.N();
                return b2Var;
            default:
                k61.cc ccVar = (k61.cc) obj7;
                p51.j.F(obj);
                String str2 = (String) obj6;
                h9.c6 c6Var4 = (h9.c6) obj5;
                if (!p70.q.H(str2, (String) c6Var4.getValue())) {
                    c6Var4.setValue(str2);
                    if (str2 != null) {
                        ccVar.B6(str2);
                    } else if (((j88.t) obj4).H() == null) {
                        k61.cp cpVar = (k61.cp) obj2;
                        k61.cm cmVarK = ccVar.K((k61.cp) obj3);
                        if ((cmVarK != null && ccVar.N(cmVarK)) || ccVar.D(cpVar)) {
                            ccVar.J();
                        }
                    }
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
        this.CJ = obj5;
        this.CP = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c7(Object obj, Object obj2, Object obj3, Object obj4, p69.g gVar, Object obj5, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CJ = gVar;
        this.CN = obj4;
        this.CP = obj5;
    }
}
