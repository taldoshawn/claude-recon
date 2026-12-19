package j10;

import com.anthropic.claude.networking.sse.SseStreamException;
import d54.bs9;
import d54.ss;
import j18.d59;
import j18.zk;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class q8 implements ms {
    public final mt B;
    public final i22.c5 C;
    public final q14.c D;
    public final g12.j F;
    public final j11.c7 G;

    public q8(mt mtVar, i22.c5 c5Var, q14.c cVar, g12.j jVar, j11.c7 c7Var) {
        this.B = mtVar;
        this.C = c5Var;
        this.D = cVar;
        this.F = jVar;
        this.G = c7Var;
    }

    public final Serializable C(ArrayList arrayList, l7 l7Var) {
        d59 d59Var;
        String strR;
        Object objT = l7Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objT);
        if (!l7Var.CH) {
            i55.m mVar = new i55.m(arrayList, this, (byte) 6);
            l7Var.CH = true;
            objT = p90.b9.T(mVar, l7Var);
            if (objT == bVar) {
                return bVar;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (d27.g gVar : (Iterable) objT) {
            int iB2 = c68.p.B2(gVar);
            if (iB2 == -1) {
                o80.k.X();
                return null;
            }
            if (iB2 != 0) {
                d27.d dVar = (d27.d) gVar;
                d59Var = null;
                if (!i94.b.B1(dVar)) {
                    int iB9 = d37.b5.B9(dVar);
                    if (iB9 == -1) {
                        o80.k.X();
                        return null;
                    }
                    if (iB9 != 0) {
                        strR = z7.d.T(((d27.c) dVar).B);
                        if (strR == null) {
                            strR = "Exception";
                        }
                    } else {
                        strR = z7.d.R("http ", ((d27.b) dVar).CF);
                    }
                    g31.j jVar = g31.j.CG;
                    c48.m mVar2 = g31.l.B;
                    if (mVar2 != null && mVar2.H(jVar)) {
                        mVar2.J(jVar, "SessionWatch", ss.N("v2 watch seed read failed (", strR, "); row unseeded until its next frame"));
                    }
                    i93.p.BV(dVar, p52.v.T("sessions_watch", "seed_read_failed"));
                }
            } else {
                d59Var = (d59) ((d27.f) gVar).CG;
            }
            if (d59Var != null) {
                arrayList2.add(d59Var);
            }
        }
        return arrayList2;
    }

    public final Object D(n2 n2Var, f67.x xVar) throws SseStreamException {
        q8 q8Var;
        Object objM = xVar.CG;
        p51.j.F(objM);
        if (xVar.CH) {
            this = (q8) xVar.CL;
            q8Var = (q8) xVar.CK;
            n2Var = (n2) xVar.CJ;
        } else {
            int iS = i97.bj.S(n2Var);
            if (iS == -1) {
                o80.k.X();
                return null;
            }
            if (iS != 0) {
                return null;
            }
            String strB38 = ((n0) n2Var).B38();
            if (strB38 != null) {
                return strB38;
            }
            Integer num = new Integer(1);
            xVar.CJ = n2Var;
            xVar.CK = this;
            xVar.CL = this;
            xVar.CH = true;
            objM = ((mk) this.B).M(null, num, null, null, null, null, null, null, xVar);
            p59.b bVar = p59.b.CF;
            q8Var = this;
            if (objM == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objM;
        this.getClass();
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            throw new SseStreamException((d27.d) gVar);
        }
        zk zkVar = (zk) ((d27.f) gVar).CG;
        q8Var.getClass();
        String strB41 = zkVar.B41();
        if (strB41 != null) {
            ((n0) n2Var).getClass();
            return strB41;
        }
        f04.dp.C8(p52.v.T("sessions_watch", "missing_resume_token"), g59.z.CG, "v2 ListSessions returned no resume_token", null, false, null, null, 248);
        throw new SseStreamException(new d27.c(new IllegalStateException("v2 ListSessions returned no resume_token")));
    }

    public final p93.p F(n2 n2Var, p69.b bVar) {
        return p93.v.BB(new p93.cg(new bs9(this, n2Var, bVar)), this.F.C());
    }
}
