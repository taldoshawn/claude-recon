package f4;

import f36.bj2;
import java.util.List;
import m4.dt;

/* JADX INFO: loaded from: classes2.dex */
public final class bq implements m1.c7 {
    public final /* synthetic */ cf B;
    public final /* synthetic */ g8.cq C;
    public final /* synthetic */ dt D;
    public final /* synthetic */ p90.b8 F;
    public final /* synthetic */ p69.g G;
    public final /* synthetic */ n9.b4 H;
    public final /* synthetic */ n9.w J;
    public final /* synthetic */ o6.d K;
    public final /* synthetic */ f1.d L;
    public final /* synthetic */ int M;

    public bq(cf cfVar, g8.cq cqVar, dt dtVar, p90.b8 b8Var, p69.g gVar, n9.b4 b4Var, n9.w wVar, o6.d dVar, f1.d dVar2, int i) {
        this.B = cfVar;
        this.C = cqVar;
        this.D = dtVar;
        this.F = b8Var;
        this.G = gVar;
        this.H = b4Var;
        this.J = wVar;
        this.K = dVar;
        this.L = dVar2;
        this.M = i;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:44:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x012d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Code duplicated, block: B:58:0x0147  */
    /* JADX WARN: Code duplicated, block: B:88:0x029c  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // m1.c7
    public final m1.c8 C(m1.cc ccVar, List list, long j) {
        int iP;
        int iM;
        b64.q qVar;
        n4.bn bnVar;
        b64.q qVar2;
        cf cfVar = this.B;
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            d6 d6VarG = cfVar.G();
            j4.k.F(lVarB, lVarC, gVarG);
            n4.bn bnVar2 = d6VarG != null ? d6VarG.B : null;
            cr crVar = cfVar.B;
            o6.r layoutDirection = ccVar.getLayoutDirection();
            boolean z = crVar.F;
            boolean z8 = crVar.D;
            int i = crVar.C;
            if (bnVar2 != null) {
                n4.w wVar = bnVar2.C;
                n4.bm bmVar = bnVar2.B;
                n4.l lVar = (n4.l) crVar.G;
                n4.bs bsVar = (n4.bs) crVar.H;
                List list2 = (List) crVar.M;
                o6.d dVar = (o6.d) crVar.J;
                n8.n nVar = (n8.n) crVar.K;
                if (wVar.B.C()) {
                    crVar.B(layoutDirection);
                    iP = o6.b.P(j);
                    iM = Integer.MAX_VALUE;
                    iM = !z8 ? o6.b.M(j) : o6.b.M(j);
                    if (!z8) {
                        i = 1;
                    }
                    if (iP != iM) {
                        qVar2 = (b64.q) crVar.N;
                        if (qVar2 == null) {
                            p99.d.Q("layoutIntrinsics must be called first");
                            return null;
                        }
                        iM = p76.v.K(c8.S(qVar2.F()), iP, iM);
                    }
                    qVar = (b64.q) crVar.N;
                    if (qVar == null) {
                        p99.d.Q("layoutIntrinsics must be called first");
                        return null;
                    }
                    n4.w wVar2 = new n4.w(qVar, o6.p.L(0, iM, 0, o6.b.L(j)), i, crVar.F ? 1 : 0);
                    bnVar = new n4.bn(new n4.bm((n4.l) crVar.G, (n4.bs) crVar.H, (List) crVar.M, crVar.C, crVar.D, crVar.F ? 1 : 0, (o6.d) crVar.J, layoutDirection, (n8.n) crVar.K, (o1.c) crVar.L, j), wVar2, o6.c.F(j, (((long) c8.S(wVar2.G)) & 4294967295L) | (((long) c8.S(wVar2.F)) << 32)));
                } else {
                    n4.l lVar2 = bmVar.B;
                    long j30 = bmVar.N;
                    if (p70.q.H(lVar2, lVar) && bmVar.C.F(bsVar) && p70.q.H(bmVar.D, list2) && bmVar.F == i && bmVar.G == z8 && bmVar.H == z && p70.q.H(bmVar.J, dVar) && bmVar.K == layoutDirection && p70.q.H(bmVar.L, nVar) && o6.b.P(j) == o6.b.P(j30) && ((!z8 && z != 2) || (o6.b.M(j) == o6.b.M(j30) && o6.b.L(j) == o6.b.L(j30)))) {
                        bnVar = new n4.bn(new n4.bm(bmVar.B, (n4.bs) crVar.H, bmVar.D, bmVar.F, bmVar.G, bmVar.H, bmVar.J, bmVar.K, bmVar.L, bmVar.M, j), wVar, o6.c.F(j, (((long) c8.S(wVar.G)) & 4294967295L) | (((long) c8.S(wVar.F)) << 32)));
                    } else {
                        crVar.B(layoutDirection);
                        iP = o6.b.P(j);
                        iM = Integer.MAX_VALUE;
                        if ((!z8 || z == 2) && o6.b.H(j)) {
                        }
                        if (!z8 && z == 2) {
                            i = 1;
                        }
                        if (iP != iM) {
                            qVar2 = (b64.q) crVar.N;
                            if (qVar2 == null) {
                                p99.d.Q("layoutIntrinsics must be called first");
                                return null;
                            }
                            iM = p76.v.K(c8.S(qVar2.F()), iP, iM);
                        }
                        qVar = (b64.q) crVar.N;
                        if (qVar == null) {
                            p99.d.Q("layoutIntrinsics must be called first");
                            return null;
                        }
                        n4.w wVar3 = new n4.w(qVar, o6.p.L(0, iM, 0, o6.b.L(j)), i, crVar.F ? 1 : 0);
                        bnVar = new n4.bn(new n4.bm((n4.l) crVar.G, (n4.bs) crVar.H, (List) crVar.M, crVar.C, crVar.D, crVar.F ? 1 : 0, (o6.d) crVar.J, layoutDirection, (n8.n) crVar.K, (o1.c) crVar.L, j), wVar3, o6.c.F(j, (((long) c8.S(wVar3.G)) & 4294967295L) | (((long) c8.S(wVar3.F)) << 32)));
                    }
                }
            } else {
                crVar.B(layoutDirection);
                iP = o6.b.P(j);
                iM = Integer.MAX_VALUE;
                if (!z8) {
                }
                if (!z8) {
                    i = 1;
                }
                if (iP != iM) {
                    qVar2 = (b64.q) crVar.N;
                    if (qVar2 == null) {
                        p99.d.Q("layoutIntrinsics must be called first");
                        return null;
                    }
                    iM = p76.v.K(c8.S(qVar2.F()), iP, iM);
                }
                qVar = (b64.q) crVar.N;
                if (qVar == null) {
                    p99.d.Q("layoutIntrinsics must be called first");
                    return null;
                }
                n4.w wVar4 = new n4.w(qVar, o6.p.L(0, iM, 0, o6.b.L(j)), i, crVar.F ? 1 : 0);
                bnVar = new n4.bn(new n4.bm((n4.l) crVar.G, (n4.bs) crVar.H, (List) crVar.M, crVar.C, crVar.D, crVar.F ? 1 : 0, (o6.d) crVar.J, layoutDirection, (n8.n) crVar.K, (o1.c) crVar.L, j), wVar4, o6.c.F(j, (((long) c8.S(wVar4.G)) & 4294967295L) | (((long) c8.S(wVar4.F)) << 32)));
            }
            long j60 = bnVar.D;
            Integer numValueOf = Integer.valueOf((int) (j60 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j60 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            n4.w wVar5 = bnVar.C;
            wVar5.B.C();
            if (!p70.q.H(bnVar2, bnVar)) {
                cfVar.L.setValue(new d6(bnVar, d6VarG != null ? d6VarG.D : null));
                cfVar.T = false;
                g8.cq cqVar = this.C;
                if (cqVar.T() && cqVar.S() && this.D.C() && n4.br.F(((n4.br) cfVar.B6.getValue()).B) && n4.br.F(((n4.br) cfVar.B7.getValue()).B) && cfVar.D()) {
                    if (!p70.q.H(bnVar2 != null ? bnVar2.B.B : null, bnVar.B.B)) {
                        p90.b9.BF(this.F, null, 0, new b05.cr(cqVar, this.L, null, (byte) 19), 3);
                    }
                }
                this.G.invoke(bnVar);
                c6.B2(cfVar, this.H, this.J);
            }
            cfVar.J.setValue(new o6.h(this.K.D1(this.M == 1 ? c8.S(wVar5.C(0)) : 0)));
            return ccVar.C7(iIntValue, iIntValue2, p52.bk.BC(new p51.k(m1.f.B, Integer.valueOf(Math.round(bnVar.F))), new p51.k(m1.f.C, Integer.valueOf(Math.round(bnVar.G)))), new bj2((byte) 7));
        } catch (Throwable th) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th;
        }
    }

    @Override // m1.c7
    public final int G(m1.b9 b9Var, List list, int i) {
        cf cfVar = this.B;
        cfVar.B.B(b9Var.getLayoutDirection());
        b64.q qVar = (b64.q) cfVar.B.N;
        if (qVar != null) {
            return c8.S(qVar.F());
        }
        p99.d.Q("layoutIntrinsics must be called first");
        return 0;
    }
}
