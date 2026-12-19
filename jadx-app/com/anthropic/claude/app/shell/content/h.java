package com.anthropic.claude.app.shell.content;

import d37.d6;
import d38.bl;
import d54.jw;
import d54.v0;
import d54.wc;
import d54.xw;
import d55.d3;
import d55.dz;
import d55.gp;
import d55.gt;
import d55.gv;
import d55.gw;
import d55.ld;
import d89.ln;
import e58.bc_;
import java.util.List;
import k58.bj;
import l04.b6;
import l04.c5;
import l04.cp;
import l04.dd;
import l04.fd;
import l04.fq;
import org.chromium.net.R;
import p51.p;
import p52.b2;
import p52.v;

/* JADX INFO: loaded from: classes.dex */
public final class h implements bj {
    public final d6 B;
    public final g20.b C;
    public final e59.h D;
    public final p F;
    public final ln G;
    public final v0 H;
    public final List J;

    public h(d6 d6Var, g20.b bVar, e59.h hVar, p pVar, ln lnVar, v0 v0Var, List list) {
        this.B = d6Var;
        this.C = bVar;
        this.D = hVar;
        this.F = pVar;
        this.G = lnVar;
        this.H = v0Var;
        this.J = list;
    }

    public static final dd K(int i, int i24) {
        d3 d3Var = d3.B;
        return new dd(i24, i, 224, "chats", true, true, false);
    }

    @Override // k58.bj
    public final p69.g C(fd fdVar) {
        Object objCF = b2.CF(fdVar.D());
        CoworkDetail.CoworkScheduledTask coworkScheduledTask = objCF instanceof CoworkDetail.CoworkScheduledTask ? (CoworkDetail.CoworkScheduledTask) objCF : null;
        if (coworkScheduledTask == null || !this.C.F().B()) {
            return null;
        }
        return new g(this, coworkScheduledTask);
    }

    @Override // k58.bj
    public final g35.h D(fd fdVar) {
        g35.h hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142382);
        if (!(b2.CF(fdVar.D()) instanceof CoworkDetail.CoworkScheduledTask) || this.C.F().B()) {
            return null;
        }
        return hVar;
    }

    @Override // k58.bj
    public final boolean F(wc wcVar, l04.d dVar, fd fdVar, c5 c5Var) {
        ld ldVar = dVar instanceof ld ? (ld) dVar : null;
        if (ldVar == null) {
            return false;
        }
        h63.b bVar = ldVar.B;
        L(wcVar, bVar.B, bVar.C, fdVar, new dz(wcVar, c5Var, (byte) 5));
        return true;
    }

    @Override // k58.bj
    public final boolean H(wc wcVar, fd fdVar, String str, c5 c5Var) {
        gw gwVarB = f.B(fdVar);
        boolean z = false;
        if (gwVarB != null) {
            if (gwVarB instanceof gt) {
                gt gtVar = (gt) gwVarB;
                L(wcVar, gtVar.B38(), gtVar.B39(), fdVar, new dz(wcVar, c5Var, (byte) 6));
                return true;
            }
            if (!gwVarB.equals(gv.CH)) {
                o80.k.X();
                return false;
            }
            bc_ bc_Var = this.B.G;
            b6 b6Var = wcVar.B;
            cp cpVar = (cp) b6Var.D.getValue();
            d3 d3Var = d3.B;
            if (cpVar.V("chats") != null) {
                boolean z8 = c5Var != c5.CH;
                int i = z8 ? 2 : 0;
                List list = this.J;
                ln lnVar = this.G;
                boolean z10 = false;
                if (z8 && jw.BZ(cpVar, "chats", lnVar.H(null), list)) {
                    z10 = true;
                }
                boolean zH = wcVar.H();
                e59.h hVar = this.D;
                if (zH && z10) {
                    b6Var.J(K(i, 2));
                } else {
                    boolean zH2 = wcVar.H();
                    b6 b6Var2 = wcVar.B;
                    if (zH2) {
                        v0 v0Var = this.H;
                        xw.BW(b6Var2, K(i, v0Var.C("chats", true)), new gp((Object) hVar, z, (byte) 1), new gp(hVar, (byte) 2), bc_Var, new bl(wcVar, i, (byte) 4));
                        v0Var.F(b6Var, true, false, true);
                    } else if (xw.B0(b6Var2, false)) {
                        b6Var.J(K(i, 2));
                    } else {
                        b6Var.J(K(i, 5));
                    }
                }
                if (!z10) {
                    return true;
                }
                jw.B1(wcVar.B, new gp(lnVar, (byte) 3), wcVar.J(), new gp((Object) hVar, z, (byte) 4), bc_Var, list);
                return true;
            }
        }
        return false;
    }

    public final void L(wc wcVar, String str, String str2, fd fdVar, p69.g gVar) {
        fq fqVarV = ((cp) wcVar.B.D.getValue()).V("routines");
        if (fqVarV == null || !this.C.F().B()) {
            wcVar.K(str2, "OnOpenScheduledTaskEffect", false);
        } else {
            gVar.invoke(fd.C(fdVar, fqVarV.B, v.T(fqVarV.C.C, l.B(fqVarV.D(), str, "")), null, null, null, null, null, 124));
        }
    }
}
