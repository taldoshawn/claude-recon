package d71;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j3 implements p69.g {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ d69.g1 CH;

    public /* synthetic */ j3(d69.g1 g1Var, p69.b bVar) {
        this.CH = g1Var;
        this.CG = bVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        d55.kb kbVar;
        c78.cv cvVar;
        c78.ct ctVarB;
        byte b = this.CF;
        d69.g1 g1Var = this.CH;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                h9.cj cjVar = g1Var.KF;
                if (((Boolean) cjVar.getValue()).booleanValue()) {
                    cjVar.setValue(Boolean.FALSE);
                    g1Var.BM();
                    g1Var.L1 = true;
                    g1Var.MT = 1;
                    bVar.invoke();
                }
                return new dx((byte) 3);
            default:
                d69.d4 d4Var = (d69.d4) obj;
                d68.h9 h9Var = (d68.h9) bVar.invoke();
                d69.d2 d2Var = d69.d2.JX;
                if (h9Var != null) {
                    d68.hb hbVar = h9Var.C;
                    j83.h0 h0Var = null;
                    if (hbVar.MH != 4) {
                        d70.x xVar = hbVar.CG;
                        d68.c8 c8Var = hbVar.K1.C;
                        p80.f fVar = xVar.CD;
                        g21.k kVar = xVar.B;
                        d68.bb.C.getClass();
                        g21.m mVarP = g21.p.P(kVar, d68.bb.T());
                        if (mVarP == null || !d70.x.B4(mVarP)) {
                            mVarP = null;
                        }
                        if (mVarP != null) {
                            if (xVar.BB(c8Var)) {
                                h0Var = new j83.h0(new d69.d2(true, false), mVarP, fVar.B(), (byte) 24);
                            }
                        } else if (xVar.B8(c8Var)) {
                            g21.m mVarP2 = g21.p.P(kVar, d68.bb.T());
                            boolean zH = mVarP2 != null ? p70.q.H(mVarP2.F(), Boolean.TRUE) : false;
                            boolean zH2 = false;
                            if (mVarP2 != null && (cvVar = mVarP2.C) != null && (ctVarB = cvVar.B()) != null) {
                                zH2 = p70.q.H(ctVarB.B, Boolean.TRUE);
                            }
                            d69.d2 d2Var2 = new d69.d2(zH, zH2);
                            if (!d2Var2.B38() || ((kbVar = xVar.CB) != null && kbVar.B())) {
                                h0Var = new j83.h0(d2Var2, mVarP2, fVar.B(), (byte) 24);
                            }
                        }
                    }
                    h9Var.B = h0Var;
                    if (h0Var != null) {
                        d2Var = (d69.d2) h0Var.CG;
                    }
                }
                Object value = g1Var.K3.getValue();
                if (value != null) {
                    p69.j jVar = g1Var.CM;
                    Set set = d69.g2.B;
                    String str = d4Var.JX;
                    String str2 = d4Var.JZ;
                    boolean z = d2Var.B;
                    boolean z8 = d2Var.C;
                    StringBuilder sbP = d2.fn.P("window.postMessage({ __frame_chrome: true, cmd: \"plan_offer_answer\", uuid: \"", str, "\", id: \"", str2, "\", draw: ");
                    sbP.append(z);
                    sbP.append(", counted: ");
                    sbP.append(z8);
                    sbP.append(" }, location.origin)");
                    jVar.invoke(value, sbP.toString());
                }
                return Boolean.valueOf(d2Var.B);
        }
    }

    public /* synthetic */ j3(p69.b bVar, d69.g1 g1Var) {
        this.CG = bVar;
        this.CH = g1Var;
    }
}
