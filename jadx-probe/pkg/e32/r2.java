package e32;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r2 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ long CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ r2(long j, h6.t tVar) {
        this.CF = (byte) 2;
        this.CG = j;
        this.CH = tVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CH;
        switch (b) {
            case 0:
                String str = (String) obj4;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar = (h9.m) obj2;
                if (b05.dg.V((Integer) obj3, mVar, b4Var, mVar)) {
                    float f = ((o6.h) d37.b5.J((b4Var.F() * 0.45f) + 0.0f, new o6.h(k67.bc_.J(140, mVar)))).CF;
                    j93.b3 b3Var = j93.b4.B;
                    d72.rz.B4(0, 0, this.CG, mVar, e4.dn.B4(sVar, 0.0f, f, 1), str, j93.b4.D(mVar).W.B.R);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ((m1.cc) obj).C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new d39.b7(d2VarBM, (e83.h) obj4, this.CG, (byte) 9));
            case 2:
                h6.t tVar = (h6.t) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar2, g51.d.G(mVar2, zBooleanValue, iIntValue, iIntValue))) {
                    long j = this.CG;
                    if (zBooleanValue) {
                        h9.bf bfVar = (h9.bf) mVar2;
                        bfVar.CD(-499763759);
                        h0.gv.B(e4.dn.W(sVar, 16.0f), j, 2.5f, 0, 0.0f, bfVar, 6, 56);
                        bfVar.Z(false);
                    } else {
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        bfVar2.CD(-499540745);
                        h05.b.H((h4.b4) g51.r.C(bfVar2, bfVar2.L(tVar), new h0.k(tVar, (byte) 1)), j, bfVar2, 0);
                        bfVar2.Z(false);
                    }
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 3:
                g98.d dVar = (g98.d) obj4;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    g51.h.B(bfVar3, e4.dn.F(sVar, 1.0f), e4.z.D(j6.c.CK, false));
                    if (dVar != null) {
                        bfVar3.CD(519120230);
                        g98.j.D(dVar, null, null, i54.cl.F(bfVar3) ? g98.l.CK : g98.l.CH, this.CG, bfVar3, 48, 4);
                    } else {
                        bfVar3.CD(-1087027693);
                    }
                    bfVar3.Z(false);
                    bfVar3.Z(true);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            default:
                k00.f0 f0Var = (k00.f0) obj4;
                e4.dg dgVar = (e4.dg) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar4, dgVar, iIntValue3, iIntValue3);
                if (g51.d.J6(mVar4, iF)) {
                    j77.ck.X(dgVar, g35.f.S(j77.fc.BK(f0Var, true), mVar4), j78.cf.C9(this.CG, mVar4), null, false, null, null, false, mVar4, iF & 14, 124);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ r2(Object obj, long j, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = j;
    }
}
