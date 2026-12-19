package f71;

import c70.gk;
import d22.b6;
import f07.x;
import f62.dm;
import g59.b1;
import i63.cq;
import i63.cs;
import i63.ct;
import i63.cv;
import i63.cw;
import i63.cz;
import i63.dc;
import i63.dd;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CancellationException;
import p70.b2;
import p70.b7;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 0;
    public long CJ;
    public boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Serializable CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j, dm dmVar, b2 b2Var, b7 b7Var, boolean z) {
        super(2, null);
        this.CM = dmVar;
        this.CN = b2Var;
        this.CL = z;
        this.CJ = j;
        this.CP = b7Var;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        long jG;
        h52.q qVar;
        Object cvVar;
        h52.m mVar;
        switch (this.CH) {
            case 0:
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                dm dmVar = (dm) this.CM;
                p96.f fVar = dmVar.LF;
                h hVar = new h(this.CJ, dmVar, (b2) this.CN, (b7) this.CP, this.CL);
                this.CK = true;
                Object objH5 = x.H5(fVar, "hub archive write", hVar, this);
                return objH5 == bVar ? bVar : objH5;
            default:
                p59.b bVar2 = p59.b.CF;
                try {
                    if (this.CK) {
                        jG = this.CJ;
                        try {
                            p51.j.F(obj);
                        } catch (Throwable th) {
                            th = th;
                            b1.M(b1.B, th, "PlayIntegrityCreditClaimAttester: the mint threw; this purchase's claims get no new token.", null, null, null, 60);
                            qVar = null;
                        }
                    } else {
                        p51.j.F(obj);
                        jG = ((dc) this.CM).F.G();
                        try {
                            h52.x xVar = ((dc) this.CM).C;
                            String str = "gplay-credit/v1:" + ((String) this.CN);
                            h52.s sVar = h52.s.CL;
                            this.CJ = jG;
                            this.CK = true;
                            obj = h52.x.B(xVar, str, sVar, this);
                            if (obj == bVar2) {
                                return bVar2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            b1.M(b1.B, th, "PlayIntegrityCreditClaimAttester: the mint threw; this purchase's claims get no new token.", null, null, null, 60);
                            qVar = null;
                        }
                    }
                    qVar = (h52.q) obj;
                    long jG2 = ((dc) this.CM).F.G() - jG;
                    cq cqVar = (cq) this.CP;
                    ct ctVar = cqVar.CJ;
                    boolean z = qVar instanceof h52.p;
                    boolean z8 = false;
                    if (z) {
                        cvVar = new cw(new b6(((h52.p) qVar).B, null, 2), cqVar.CF, cqVar.CG, ctVar != null);
                    } else if (ctVar != null) {
                        cw cwVarB38 = cw.B38(ctVar.CF, cqVar.CF, 13);
                        List list = dd.B;
                        if (qVar instanceof h52.n) {
                            h52.m mVar2 = ((h52.n) qVar).JX;
                            if (mVar2.B() && mVar2 != h52.m.TOO_MANY_REQUESTS) {
                                z8 = true;
                            }
                        }
                        cvVar = new ct(cwVarB38, z8);
                    } else {
                        List list2 = dd.B;
                        if (qVar instanceof h52.n) {
                            h52.m mVar3 = ((h52.n) qVar).JX;
                            if (!mVar3.B() || mVar3 == h52.m.TOO_MANY_REQUESTS) {
                                cvVar = new cv(new b6(null, dd.D(qVar), 1));
                            } else {
                                cvVar = new cs(new b6(null, dd.D(qVar), 1), cqVar.CF);
                            }
                        } else {
                            cvVar = new cv(new b6(null, dd.D(qVar), 1));
                        }
                    }
                    boolean zReplace = ((dc) this.CM).J.replace((String) this.CN, (cq) this.CP, cvVar);
                    if ((qVar instanceof h52.n) && ((h52.n) qVar).JX == h52.m.TOO_MANY_REQUESTS) {
                        cz czVar = ((dc) this.CM).K;
                        synchronized (czVar) {
                            czVar.F = true;
                        }
                    }
                    ((cq) this.CP).CL.C5(cvVar);
                    try {
                        c68.b1 b1Var = ((dc) this.CM).D;
                        String strD = dd.D(qVar);
                        Long l = new Long(jG2);
                        if ((qVar instanceof h52.n) && ((mVar = ((h52.n) qVar).JX) == h52.m.TIMEOUT || mVar == h52.m.UNSUPPORTED_BUILD)) {
                            l = null;
                        }
                        boolean z10 = this.CL;
                        cq cqVar2 = (cq) this.CP;
                        int i = cqVar2.CF;
                        int i24 = cqVar2.CH;
                        ct ctVar2 = cqVar2.CJ;
                        c68.m.H(b1Var, new gk(strD, l, z10, i, i24, ctVar2 != null ? new Long(cqVar2.CG - ctVar2.CF.D) : null));
                        break;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Throwable th3) {
                        b1.M(b1.B, th3, "PlayIntegrityCreditClaimAttester: could not record the mint's outcome.", null, null, null, 60);
                    }
                    if (z && zReplace && ((cq) this.CP).CM.get() == 0) {
                        ((dc) this.CM).H.B.C(p51.b2.B);
                    }
                    return p51.b2.B;
                } catch (CancellationException e14) {
                    throw e14;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(dc dcVar, String str, cq cqVar, boolean z) {
        super(2, null);
        this.CM = dcVar;
        this.CN = str;
        this.CP = cqVar;
        this.CL = z;
    }
}
