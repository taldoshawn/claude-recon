package d71;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qp {
    public static final h9.b7 B = new h9.b7(new h6((byte) 12), (byte) 1);

    public static final void B(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1039494303);
        if (bfVar.C1(i != 0, i & 1)) {
            qk qkVar = (qk) bfVar.Q(B);
            k51.bz bzVarB = qkVar != null ? qkVar.B() : null;
            if (bzVarB != null) {
                bfVar.CD(1773358042);
                k51.c0.B(bzVarB, bfVar, 0);
            } else {
                bfVar.CD(-860451519);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.dr(i, (byte) 5);
        }
    }

    public static final void C(boolean z, h9.m mVar, int i) {
        h9.ct ctVarB5;
        d50.d9 d9Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(259195155);
        if (g51.d.J9(bfVar, g51.d.G(bfVar, z, i, i))) {
            qk qkVar = (qk) bfVar.Q(B);
            if (qkVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    d9Var = new d50.d9(z, i, (byte) 4);
                }
            } else if (z || qkVar.B() != null) {
                k51.bz bzVarK = k51.c0.K(bfVar);
                k51.bz bzVarK2 = k51.c0.K(bfVar);
                h9.j.G(qkVar, bzVarK, bzVarK2, (p69.g) g51.r.C(bfVar, bfVar.L(qkVar) | bfVar.L(bzVarK) | bfVar.L(bzVarK2), new d55.kv((Object) qkVar, (Object) bzVarK, (Object) bzVarK2, (byte) 26)), bfVar);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    d9Var = new d50.d9(z, i, (byte) 5);
                }
            }
            ctVarB5.F = d9Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            d9Var = new d50.d9(z, i, (byte) 6);
            ctVarB5.F = d9Var;
        }
    }

    public static final j6.w D(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        qk qkVar = (qk) bfVar.Q(B);
        k51.bz bzVarB = qkVar != null ? qkVar.B() : null;
        if (bzVarB != null) {
            bfVar.CD(975867397);
            wVar = k51.c0.N(wVar, bzVarB, bfVar, i & 14);
        } else {
            bfVar.CD(975868678);
        }
        bfVar.Z(false);
        return wVar;
    }

    public static final j6.w F(j6.w wVar, String str, h9.bf bfVar) {
        boolean zL = bfVar.L((qk) bfVar.Q(B));
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = d37.b5.G(false, bfVar);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        p69.b bVar = (p69.b) bfVar.Q(d68.cv.B);
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.CD(440757805);
            h9.j.L(bfVar, bVar, (p69.j) g51.r.C(bfVar, bfVar.L(bVar) | bfVar.L(c6Var), new d68.kf(bVar, c6Var, (byte) 2)));
            bfVar.Z(false);
        } else {
            bfVar.CD(440887540);
            bfVar.Z(false);
        }
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.CD(-678513592);
            wVar = n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, bfVar.L(bVar) | bfVar.L(str), new qm(bVar, str, (byte) 0)));
        } else {
            bfVar.CD(-678511598);
        }
        bfVar.Z(false);
        return wVar;
    }

    public static final p69.b G(p69.b bVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-984236421);
        qk qkVar = (qk) bfVar.Q(B);
        byte b = 0;
        if (qkVar == null) {
            bfVar.Z(false);
            return bVar;
        }
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e2, bfVar);
        boolean zL = bfVar.L(qkVar) | bfVar.L(strS) | bfVar.L(bVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new ql(qkVar, strS, bVar, b);
            bfVar.CQ(objBV);
        }
        p69.b bVar2 = (p69.b) objBV;
        bfVar.Z(false);
        return bVar2;
    }

    public static final j6.w H(j6.w wVar, h9.m mVar, int i, int i24) {
        k51.bz bzVarB;
        k51.bz bzVar;
        j6.w wVarD;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1579161519);
        boolean z = (i24 & 1) == 0;
        h9.b7 b7Var = B;
        qk qkVar = (qk) bfVar.Q(b7Var);
        if (qkVar == null || (bzVarB = qkVar.B()) == null) {
            bfVar.Z(false);
            return wVar;
        }
        qk qkVar2 = (qk) bfVar.Q(b7Var);
        if (qkVar2 == null || (bzVar = (k51.bz) qkVar2.D.getValue()) == null || !z) {
            bzVar = null;
        }
        if (bzVar != null) {
            bfVar.CD(1450792377);
            wVarD = k51.c0.D(k51.c0.G(j6.s.CF, bzVar, bfVar, 6), bzVarB, new k51.bz[0], bfVar, 0).TS(wVar);
        } else {
            bfVar.CD(1450792904);
            wVarD = k51.c0.D(wVar, bzVarB, new k51.bz[0], bfVar, i & 14);
        }
        bfVar.Z(false);
        bfVar.Z(false);
        return wVarD;
    }

    public static final j6.w J(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        qk qkVar = (qk) bfVar.Q(B);
        k51.bz bzVar = qkVar != null ? (k51.bz) qkVar.D.getValue() : null;
        if (bzVar != null) {
            bfVar.CD(1335472499);
            wVar = k51.c0.L(wVar, bzVar, bfVar, i & 14);
        } else {
            bfVar.CD(1335473501);
        }
        bfVar.Z(false);
        return wVar;
    }
}
