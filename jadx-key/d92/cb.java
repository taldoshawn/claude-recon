package d92;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final class cb implements q20.bh {
    public final /* synthetic */ byte B;
    public final Object C;
    public final Object D;
    public final Object F;

    public cb(g37.j jVar, c98.m mVar, i14.f fVar) {
        this.B = (byte) 2;
        this.C = mVar;
        this.D = fVar;
        String strB = jVar.B();
        q20.bd bdVar = new q20.bd();
        bdVar.H(null, strB);
        this.F = bdVar.C();
    }

    @Override // q20.bh
    public final q20.bx intercept(q20.bg bgVar) {
        Object lVar;
        switch (this.B) {
            case 0:
                if (((Boolean) ((bv) this.C).invoke()).booleanValue()) {
                    return d75.j.BP((q27.j) bgVar, "X-Chat-Started-From", (OkHttpClient) this.D, new c72.q((String) this.F, (byte) 2));
                }
                q27.j jVar = (q27.j) bgVar;
                return jVar.C(jVar.G);
            case 1:
                q27.j jVar2 = (q27.j) bgVar;
                q20.br brVar = jVar2.G;
                if (((i13.bl) this.C).C && p70.q.H(brVar.C, "GET")) {
                    q20.bf bfVar = brVar.B;
                    ArrayList arrayList = bfVar.H;
                    if (arrayList.size() == 5 && p70.q.H(arrayList.get(0), "api") && p70.q.H(arrayList.get(2), "files") && ((p70.q.H(arrayList.get(4), "preview") || p70.q.H(arrayList.get(4), "thumbnail")) && !p79.x.CG(bfVar.C(), '%'))) {
                        List list = g37.l.B;
                        if (g37.l.C(bfVar.F)) {
                            i13.bk bkVar = new i13.bk((i13.bl) this.C, jVar2, (OkHttpClient) ((p51.p) this.D).getValue(), (OkHttpClient) ((p51.p) this.F).getValue());
                            if (bkVar.T.K6) {
                                bkVar.V.cancel();
                            }
                            bkVar.N();
                            try {
                                lVar = bkVar.V.J();
                                break;
                            } catch (Throwable th) {
                                lVar = new p51.l(th);
                            }
                            boolean zP = bkVar.P();
                            Object obj = lVar;
                            if (lVar instanceof p51.l) {
                                obj = null;
                            }
                            q20.bx bxVar = (q20.bx) obj;
                            if (bxVar != null && bkVar.X.compareAndSet(false, true)) {
                                if (zP) {
                                    bkVar.W.cancel();
                                }
                                if (bxVar.CP == null) {
                                    return bxVar;
                                }
                                i13.bl blVar = bkVar.B1;
                                blVar.D = blVar.B.B() + 30000;
                                bkVar.B1.F = false;
                                return bxVar;
                            }
                            if (bxVar != null) {
                                bxVar.close();
                            }
                            q20.bx bxVar2 = zP ? (q20.bx) bkVar.B0.join() : null;
                            if (bxVar2 != null || (bkVar.B1.F && !bkVar.Z)) {
                                try {
                                    bkVar.S.BB.B();
                                    break;
                                } catch (Throwable unused) {
                                }
                            }
                            if (bxVar2 != null) {
                                return bxVar2;
                            }
                            p51.j.F(lVar);
                            return (q20.bx) lVar;
                        }
                    }
                }
                return jVar2.C(brVar);
            default:
                Object lVar2 = p51.b2.B;
                i14.f fVar = (i14.f) this.D;
                int i = fVar.V;
                q27.j jVar3 = (q27.j) bgVar;
                q20.bx bxVarC = jVar3.C(jVar3.G);
                if (!bxVarC.K5 && i13.bs.D(bxVarC.CF.B, (q20.bf) this.F) && bxVarC.CF.C(g37.t.class) == null) {
                    try {
                        fVar.D(new d27.b(bxVarC.CJ, c98.k.C((c98.m) this.C, bxVarC.CJ, bxVarC.CM.GR().peek(), new c98.p(q20.bx.F(bxVarC, "cf-mitigated"), q20.bx.F(bxVarC, "x-claude-error-code"), q20.bx.F(bxVarC, "x-mcp-upstream-content-type") != null)), (p80.j) null, 12), Integer.valueOf(i));
                    } catch (Throwable th2) {
                        lVar2 = new p51.l(th2);
                    }
                    Throwable thB = p51.m.B(lVar2);
                    if (thB != null) {
                        g31.j jVar4 = g31.j.CG;
                        c48.m mVar = g31.l.B;
                        if (mVar != null && mVar.H(jVar4)) {
                            mVar.J(jVar4, "Claude", z7.d.M(bxVarC.CJ, "Could not read a refused stream's error response (HTTP ", ", ", z7.d.T(thB), "), so it was not checked for an ended session or a ban"));
                        }
                    }
                    break;
                }
                return bxVarC;
        }
    }

    public /* synthetic */ cb(Object obj, Object obj2, Serializable serializable, byte b) {
        this.B = b;
        this.C = obj;
        this.D = obj2;
        this.F = serializable;
    }
}
