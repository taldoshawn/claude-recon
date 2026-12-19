package j10;

import j18.bp2;
import j18.dg6;
import j18.dn7;
import j18.r6;
import j18.vl;
import j18.vp;
import j18.zt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hb implements h9 {
    public final i22.k B;
    public final String C;

    public hb(i22.k kVar, String str) {
        this.B = kVar;
        this.C = str;
    }

    public final Object B(vl vlVar, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/get-batch-branch-status");
        mVar.K(vlVar, i93.cc.BN());
        mVar.B0 = true;
        return this.B.C(mVar.C(), i94.b.B7(), fVar);
    }

    @Override // j10.h9
    public final Object B3(bp2 bp2Var, int i, String str, String str2, f33.qc qcVar) {
        dn7 dn7Var = new dn7(i, bp2Var.B38(), bp2Var.B40(), "PULL_REQUEST_REVIEW_EVENT_REQUEST_CHANGES", str, str2);
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/submit-pull-request-review");
        mVar.K(dn7Var, i93.h.BQ());
        return this.B.C(mVar.C(), q13.cm.C, qcVar);
    }

    @Override // j10.h9
    public final Object BP(List list, g51.f fVar) {
        Boolean bool = Boolean.TRUE;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k32.f5) it.next()).B);
        }
        return B(new vl(p52.b9.CF, null, bool, arrayList, null, null, Boolean.FALSE, 50), fVar);
    }

    public final Object C(bp2 bp2Var, int i, i87.j jVar) {
        Object objC = jVar.CG;
        p51.j.F(objC);
        if (!jVar.CH) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/github/pull-request");
            mVar.S("repo", bp2Var.B40());
            mVar.P(new Integer(i), "number");
            mVar.Q(bp2Var.B38(), "ghe_configuration_id");
            i22.n nVarC = mVar.C();
            g51.n nVarBP = i94.bw.BP();
            jVar.CH = true;
            objC = this.B.C(nVarC, nVarBP, jVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((vp) fVar.CG).B38());
    }

    @Override // j10.h9
    public final Object CB(bp2 bp2Var, String str, String str2, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "api/github/organizations/{organizationId}/github_create_pr");
        mVar.N("organizationId", this.C);
        String strB40 = bp2Var.B40();
        if (str2 == null) {
            str2 = null;
        }
        mVar.K(new r6(bp2Var.B38(), strB40, str, str2), i93.bm.BQ());
        return this.B.C(mVar.C(), i93.c4.C1(), fVar);
    }

    @Override // j10.h9
    public final Object CL(bp2 bp2Var, int i, boolean z, d71.gz gzVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/set-pull-request-auto-merge");
        mVar.K(new dg6(bp2Var.B40(), bp2Var.B38(), z, i), i94.cs.BV());
        return this.B.C(mVar.C(), q13.cm.C, gzVar);
    }

    @Override // j10.h9
    public final Object CV(bp2 bp2Var, int i, String str, f33.cx cxVar) {
        dn7 dn7Var = new dn7(i, bp2Var.B38(), bp2Var.B40(), str);
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/submit-pull-request-review");
        mVar.K(dn7Var, i93.h.BQ());
        return this.B.C(mVar.C(), q13.cm.C, cxVar);
    }

    @Override // j10.h9
    public final Object DB(ArrayList arrayList, String str, boolean z, e81.d7 d7Var) {
        if (str == null) {
            str = null;
        }
        Boolean bool = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!z) {
            boolValueOf = null;
        }
        return B(new vl(arrayList, str, bool, null, null, boolValueOf, null, 216), d7Var);
    }

    @Override // j10.h9
    public final Object DC(String str, List list, c67.br brVar) {
        Boolean bool = Boolean.TRUE;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k32.f5) it.next()).B);
        }
        return B(new vl(p52.b9.CF, null, bool, arrayList, str, null, Boolean.TRUE, 34), brVar);
    }

    @Override // j10.h9
    public final Object K(bp2 bp2Var, int i, e92.d2 d2Var) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/mark-pull-request-ready-for-review");
        mVar.K(new zt(bp2Var.B40(), i, bp2Var.B38()), i93.bm.BS());
        return this.B.C(mVar.C(), i93.c4.C3(), d2Var);
    }

    @Override // j10.h9
    public final Object W(bp2 bp2Var, int i, g51.f fVar) {
        return C(bp2Var, i, new i87.j(this, fVar, (byte) 27));
    }
}
