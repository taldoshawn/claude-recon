package j10;

import j18.bp2;
import j18.bp3;
import j18.r4;
import j18.w4;
import j18.w9;
import j18.wg;
import j18.wj;
import j18.wl;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements fz {
    public final i22.k B;
    public final String C;

    public g0(i22.k kVar, String str) {
        this.B = kVar;
        this.C = str;
    }

    public final Object B(bp2 bp2Var, String str, String str2, i87.j jVar) {
        int i;
        Object objC = jVar.CG;
        p51.j.F(objC);
        if (!jVar.CH) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/compare-refs");
            mVar.P = true;
            mVar.K(new wj(bp2Var.B38(), bp2Var.B40(), str, str2), i93.b3.BL());
            i22.n nVarC = mVar.C();
            g51.n nVarBN = i94.c2.BN();
            jVar.CH = true;
            objC = this.B.C(nVarC, nVarBN, jVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        return ((gVar instanceof d27.b) && (i = ((d27.b) gVar).CF) == 404) ? new d27.f(i, null) : gVar;
    }

    @Override // j10.fz
    public final Object BD(String str, f34.ng ngVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "api/organizations/{organizationId}/code/repos/all");
        mVar.N("organizationId", this.C);
        mVar.S("q", str);
        return this.B.C(mVar.C(), i93.b7.BP(), ngVar);
    }

    @Override // j10.fz
    public final Object BT(String str, w4 w4Var, f34.cr crVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/org-connection/repo-readiness");
        mVar.K(new w9(str, w4Var), i93.h.BL());
        return this.B.C(mVar.C(), i93.m.BP(), crVar);
    }

    @Override // j10.fz
    public final Object C3(bp2 bp2Var, String str, f34.cr crVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/get-commit");
        mVar.P = true;
        mVar.K(new wg(bp2Var.B38(), bp2Var.B40(), str), i93.p.C3());
        return this.B.C(mVar.C(), i93.x.C4(), crVar);
    }

    @Override // j10.fz
    public final Object CQ(r4 r4Var, f34.fw fwVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/create-repository");
        mVar.K(r4Var, i93.b5.C3());
        mVar.B1 = true;
        return this.B.C(mVar.C(), i93.b7.BK(), fwVar);
    }

    @Override // j10.fz
    public final Object CW(bp2 bp2Var, String str, String str2, g51.f fVar) {
        return B(bp2Var, str, str2, new i87.j(this, fVar, (byte) 25));
    }

    @Override // j10.fz
    public final Object D4(bp2 bp2Var, String str, String str2, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/github/get-file-content");
        mVar.P = true;
        mVar.K(new wl(bp2Var.B38(), bp2Var.B40(), str, str2), i93.b7.BM());
        return this.B.C(mVar.C(), i93.b5.C5(), fVar);
    }

    @Override // j10.fz
    public final Object DL(bp2 bp2Var, String str, String str2, String str3, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "api/github/organizations/{organizationId}/github/{owner}/{repo}/branches");
        mVar.N("organizationId", this.C);
        mVar.N("owner", bp2Var.B39());
        mVar.N("repo", bp2Var.getName());
        mVar.S("query", str);
        mVar.S("after", str2);
        mVar.Q(bp2Var.B38(), "ghe_configuration_id");
        mVar.S("branch", str3);
        return this.B.C(mVar.C(), i94.cs.BR(), fVar);
    }

    @Override // j10.fz
    public final Object FC(String str, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "api/organizations/{organizationId}/code/repos/all");
        mVar.N("organizationId", this.C);
        if (str != null) {
            mVar.S("cursor", str);
        } else {
            mVar.P(new Integer(1), "page");
            mVar.P(new Integer(100), "per_page");
            mVar.S("sort", "full_name");
            mVar.R("skip_status", Boolean.TRUE);
            mVar.S("paging", "auto");
        }
        return this.B.C(mVar.C(), i93.b7.BP(), fVar);
    }

    @Override // j10.fz
    public final Object G3(bp2 bp2Var, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "api/organizations/{organizationId}/code/repos/{owner}/{repo}");
        mVar.N("organizationId", this.C);
        mVar.N("owner", bp2Var.B39());
        mVar.N("repo", bp2Var.getName());
        mVar.Q(bp2Var.B38(), "ghe_configuration_id");
        return this.B.C(mVar.C(), i90.l.BC(), fVar);
    }

    @Override // j10.fz
    public final Object P(bp3 bp3Var, f34.fw fwVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "api/organizations/{organizationId}/code/repos/resync");
        mVar.N("organizationId", this.C);
        mVar.K(bp3Var, i93.bm.BT());
        return this.B.C(mVar.C(), i93.c4.C4(), fwVar);
    }
}
