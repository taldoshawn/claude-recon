package f60;

import d98.l5;
import f88.l7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k09.p1;
import k09.p2;
import k09.p3;
import k09.p4;
import k09.p5;

/* JADX INFO: loaded from: classes.dex */
public final class fj implements d2 {
    public final d2 CF;
    public final fd CG;
    public final e98.bn CH;
    public final e92.hm CJ;
    public final ff CK;
    public final f15.gb CL;
    public final e92.hm CM;
    public final e98.bk CN;
    public final fh CP;
    public final e98.bn JX;
    public final c63.d JZ;
    public final f15.gb K0;
    public final e92.hm K1;
    public final e98.bk K2;
    public final e98.bn K3;
    public final f15.gb K4;

    public fj(d2 d2Var) {
        this.CF = d2Var;
        b6 b6VarC5 = d2Var.C5();
        this.CG = b6VarC5 != null ? new fd(this, b6VarC5) : null;
        b8 b8VarCG = d2Var.CG();
        this.CH = b8VarCG != null ? new e98.bn((Object) this, (Object) b8VarCG, (byte) 16) : null;
        b7 b7VarCC = d2Var.CC();
        this.CJ = b7VarCC != null ? new e92.hm((Object) this, (Object) b7VarCC, (byte) 4) : null;
        b9 b9VarK = d2Var.K();
        this.CK = b9VarK != null ? new ff(this, b9VarK) : null;
        bb bbVarBR = d2Var.BR();
        this.CL = bbVarBR != null ? new f15.gb(bbVarBR, this) : null;
        bc_ bc_VarB5 = d2Var.B5();
        this.CM = bc_VarB5 != null ? new e92.hm((Object) this, (Object) bc_VarB5, (byte) 5) : null;
        bd bdVarN = d2Var.N();
        this.CN = bdVarN != null ? new e98.bk(this, bdVarN) : null;
        cs csVarCJ = d2Var.CJ();
        this.CP = csVarCJ != null ? new fh(this, csVarCJ) : null;
        bq bqVarB = d2Var.B();
        this.JX = bqVarB != null ? new e98.bn((Object) this, (Object) bqVarB, (byte) 17) : null;
        bg bgVarG = d2Var.G();
        c63.d dVar = null;
        if (bgVarG != null) {
            dVar = new c63.d();
            dVar.CG = bgVarG;
            dVar.CH = this;
            bf bfVarQ = bgVarG.Q();
            dVar.CF = bfVarQ != null ? new e92.hm((Object) this, (Object) bfVarQ, (byte) 6) : null;
        }
        this.JZ = dVar;
        bz bzVarBC = d2Var.BC();
        this.K0 = bzVarBC != null ? new f15.gb(this, bzVarBC) : null;
        c0 c0VarBK = d2Var.BK();
        this.K1 = c0VarBK != null ? new e92.hm((Object) this, (Object) c0VarBK, (byte) 7) : null;
        cc ccVarC4 = d2Var.C4();
        this.K2 = ccVarC4 != null ? new e98.bk(ccVarC4, this) : null;
        cr crVarR = d2Var.R();
        this.K3 = crVarR != null ? new e98.bn((Object) crVarR, (Object) this, (byte) 18) : null;
        ct ctVarC0 = d2Var.C0();
        this.K4 = ctVarC0 != null ? new f15.gb(ctVarC0, this) : null;
    }

    public static g59.b2[] S(dj djVar) {
        if (p70.q.H(djVar, df.CH)) {
            return new g59.b2[]{new g59.b2("outcome", "applied")};
        }
        if (djVar instanceof dg) {
            return new g59.b2[]{new g59.b2("outcome", "not applied"), new g59.b2("said", Boolean.valueOf(((dg) djVar).B38() != null))};
        }
        if (p70.q.H(djVar, dh.CH)) {
            return new g59.b2[]{new g59.b2("outcome", "unsettled")};
        }
        o80.k.X();
        return null;
    }

    @Override // f60.d2
    public final bq B() {
        return this.JX;
    }

    public final void B2(String str, g59.b2... b2VarArr) {
        b1.C(this.CF.F(), str, (g59.b2[]) Arrays.copyOf(b2VarArr, b2VarArr.length));
    }

    @Override // f60.d2
    public final cv B4() {
        return this.CF.B4();
    }

    @Override // f60.d2
    public final bc_ B5() {
        return this.CM;
    }

    @Override // f60.d2
    public final void B6(String str, c89.cd cdVar) {
        this.CF.B6(str, cdVar);
    }

    @Override // f60.d2
    public final bn B9() {
        return this.CF.B9();
    }

    @Override // f60.d2
    public final void BB(k26.s sVar) {
        B2("intent stop generation", new g59.b2("onThread", Boolean.valueOf(sVar instanceof k26.q)));
        this.CF.BB(sVar);
    }

    @Override // f60.d2
    public final bz BC() {
        return this.K0;
    }

    @Override // f60.d2
    public final g04.h BF() {
        return this.CF.BF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f60.d2
    public final void BG(hf hfVar) {
        g59.b2[] b2VarArr;
        int iB0 = d79.c6.B0((g51.c) hfVar);
        if (iB0 == -1) {
            o80.k.X();
            return;
        }
        if (iB0 != 0) {
            g59.b2 b2Var = new g59.b2("placement", "retry");
            hd hdVar = (hd) hfVar;
            String strFJ = hdVar.FJ();
            g59.b2 b2VarBC = g04.b.BC("humanMessageId", strFJ != null ? new g59.m(strFJ) : null);
            String strPV = hdVar.PV();
            g59.b2 b2VarBC2 = g04.b.BC("assistantMessageId", strPV != null ? new g59.m(strPV) : null);
            String strB38 = hdVar.B38();
            if (strB38 == null) {
                strB38 = null;
            }
            b2VarArr = new g59.b2[]{b2Var, b2VarBC, b2VarBC2, g04.b.BC("retriedReplyId", strB38 != null ? new g59.m(strB38) : null), new g59.b2("is_temporary_chat", Boolean.valueOf(hdVar.B40().N().B47()))};
        } else {
            hc hcVar = (hc) hfVar;
            int iM = f52.f.M(hcVar.B51().B39());
            if (iM == -1) {
                o80.k.X();
                return;
            }
            g59.b2 b2VarBC3 = g04.b.BC("placement", iM != 0 ? new g59.m("edit") : new g59.m("append"));
            String strFJ2 = hcVar.FJ();
            g59.b2 b2VarBC4 = g04.b.BC("humanMessageId", strFJ2 != null ? new g59.m(strFJ2) : null);
            String strPV2 = hcVar.PV();
            g59.b2 b2VarBC5 = g04.b.BC("assistantMessageId", strPV2 != null ? new g59.m(strPV2) : null);
            String strJF = hcVar.B51().B39().JF();
            if (strJF == null) {
                strJF = null;
            }
            b2VarArr = new g59.b2[]{b2VarBC3, b2VarBC4, b2VarBC5, g04.b.BC("parentMessageId", strJF != null ? new g59.m(strJF) : null), g04.b.BF("inputMode", hcVar.B51().CF()), new g59.b2("files", Integer.valueOf(hcVar.B40().size())), new g59.b2("attachments", Integer.valueOf(hcVar.B39().size())), new g59.b2("is_temporary_chat", Boolean.valueOf(hcVar.B51().N().B47()))};
        }
        B2("intent send", (g59.b2[]) Arrays.copyOf(b2VarArr, b2VarArr.length));
        this.CF.BG(hfVar);
    }

    @Override // f60.d2
    public final c0 BK() {
        return this.K1;
    }

    @Override // f60.d2
    public final void BM(f88.hr hrVar, f88.j8 j8Var) {
        g59.b2[] b2VarArr;
        g59.b2[] b2VarArr2;
        String strB39;
        g59.m mVar;
        g59.m mVar2;
        c13.q qVar = new c13.q(2);
        int iQ = f52.f.Q(hrVar);
        if (iQ == -1) {
            o80.k.X();
            return;
        }
        if (iQ == 0) {
            g59.b2 b2Var = new g59.b2("kind", "toolApproval");
            String str = ((f88.hq) hrVar).C;
            b2VarArr = new g59.b2[]{b2Var, g04.b.BC("toolUseId", str != null ? new g59.m(str) : null)};
        } else if (iQ == 1) {
            g59.b2 b2Var2 = new g59.b2("kind", "connectorSignIn");
            String str2 = ((f88.dh) hrVar).B;
            b2VarArr = new g59.b2[]{b2Var2, g04.b.BC("elicitationId", str2 != null ? new g59.m(str2) : null)};
        } else if (iQ == 2) {
            g59.b2 b2Var3 = new g59.b2("kind", "deviceStepUp");
            String str3 = ((f88.fm) hrVar).JX;
            b2VarArr = new g59.b2[]{b2Var3, g04.b.BC("elicitationId", str3 != null ? new g59.m(str3) : null)};
        } else if (iQ == 3) {
            g59.b2 b2Var4 = new g59.b2("kind", "serverToolApproval");
            f88.hn hnVar = (f88.hn) hrVar;
            String str4 = hnVar.B;
            g59.b2 b2VarBC = g04.b.BC("elicitationId", str4 != null ? new g59.m(str4) : null);
            List list = hnVar.H;
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p5 p5VarMQ = ((f88.gq) it.next()).MQ();
                if (p5VarMQ instanceof p1) {
                    int iOrdinal = ((p1) p5VarMQ).B.ordinal();
                    mVar = iOrdinal != 0 ? iOrdinal != 1 ? new g59.m("perChat") : new g59.m("always") : new g59.m("once");
                } else if (p5VarMQ instanceof p2) {
                    mVar = new g59.m("labelled");
                } else {
                    if (!p70.q.H(p5VarMQ, p4.CH)) {
                        o80.k.X();
                        return;
                    }
                    mVar = new g59.m("decline");
                }
                arrayList.add(mVar);
            }
            b2VarArr = new g59.b2[]{b2Var4, b2VarBC, g04.b.BC("offered", g04.b.B8(p52.b2.DD(arrayList, new b0())))};
        } else if (iQ != 4) {
            g59.b2 b2Var5 = new g59.b2("kind", "connectorRequest");
            f88.g8 g8Var = (f88.g8) hrVar;
            String str5 = g8Var.B;
            g59.b2 b2VarBC2 = g04.b.BC("elicitationId", str5 != null ? new g59.m(str5) : null);
            f88.fs fsVar = g8Var.J;
            if (fsVar instanceof f88.fn) {
                mVar2 = new g59.m("form");
            } else if (fsVar instanceof f88.fp) {
                mVar2 = new g59.m("link");
            } else if (p70.q.H(fsVar, f88.fr.CH)) {
                mVar2 = new g59.m("withheldLink");
            } else {
                if (!p70.q.H(fsVar, f88.fq.CH)) {
                    o80.k.X();
                    return;
                }
                mVar2 = new g59.m("undrawable");
            }
            b2VarArr = new g59.b2[]{b2Var5, b2VarBC2, g04.b.BC("body", mVar2)};
        } else {
            g59.b2 b2Var6 = new g59.b2("kind", "question");
            f88.gl glVar = (f88.gl) hrVar;
            String str6 = glVar.B;
            b2VarArr = new g59.b2[]{b2Var6, g04.b.BC("elicitationId", str6 != null ? new g59.m(str6) : null), new g59.b2("questions", Integer.valueOf(glVar.F.size()))};
        }
        qVar.C(b2VarArr);
        if (j8Var instanceof f88.j7) {
            f88.j7 j7Var = (f88.j7) j8Var;
            b2VarArr2 = new g59.b2[]{new g59.b2("approve", Boolean.valueOf(j7Var.B39())), new g59.b2("alwaysApprove", Boolean.valueOf(j7Var.B38())), new g59.b2("systemPermissionDenied", Boolean.valueOf(j7Var.B40()))};
        } else if (j8Var.equals(f88.j2.CH)) {
            b2VarArr2 = new g59.b2[]{new g59.b2("connectorSignIn", "declined")};
        } else if (j8Var instanceof f88.ht) {
            b2VarArr2 = new g59.b2[]{g04.b.BF("answer", ((f88.ht) j8Var).B38())};
        } else if (j8Var instanceof f88.j4) {
            p3 p3VarB38 = ((f88.j4) j8Var).B38();
            int iV = f52.f.V(p3VarB38);
            if (iV == -1) {
                o80.k.X();
                return;
            }
            b2VarArr2 = iV != 0 ? new g59.b2[]{new g59.b2("labeledOption", Boolean.TRUE)} : new g59.b2[]{g04.b.BF("allow", ((p1) p3VarB38).B), new g59.b2("labeledOption", Boolean.FALSE)};
        } else if (j8Var instanceof f88.j5) {
            b2VarArr2 = new g59.b2[]{new g59.b2("labeledOption", Boolean.FALSE), new g59.b2("reasonGiven", Boolean.valueOf(((f88.j5) j8Var).BV() != null))};
        } else if (j8Var instanceof f88.j3) {
            Collection<l7> collectionValues = ((f88.j3) j8Var).B38().values();
            int i = 0;
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                for (l7 l7Var : collectionValues) {
                    if (!l7Var.B38().isEmpty() || ((strB39 = l7Var.B39()) != null && !p79.x.D1(strB39))) {
                        i++;
                        if (i < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
            }
            b2VarArr2 = new g59.b2[]{new g59.b2("answered", Integer.valueOf(i))};
        } else if (j8Var instanceof f88.hz) {
            b2VarArr2 = new g59.b2[]{new g59.b2("connectorRequest", "submitted"), new g59.b2("answered", Integer.valueOf(((f88.hz) j8Var).B38().size()))};
        } else if (j8Var.equals(f88.hx.CH)) {
            b2VarArr2 = new g59.b2[]{new g59.b2("connectorRequest", "linkAccepted")};
        } else if (j8Var.equals(f88.hv.CH)) {
            b2VarArr2 = new g59.b2[]{new g59.b2("connectorRequest", "declined")};
        } else {
            if (!j8Var.equals(f88.hw.CH)) {
                o80.k.X();
                return;
            }
            b2VarArr2 = new g59.b2[]{new g59.b2("connectorRequest", "later")};
        }
        qVar.C(b2VarArr2);
        ArrayList arrayList2 = qVar.B;
        B2("intent respondToElicitation", (g59.b2[]) arrayList2.toArray(new g59.b2[arrayList2.size()]));
        this.CF.BM(hrVar, j8Var);
    }

    @Override // f60.d2
    public final bl BN() {
        return this.CF.BN();
    }

    @Override // f60.d2
    public final Object BP(l5 l5Var) {
        return this.CF.BP(l5Var);
    }

    @Override // f60.d2
    public final bb BR() {
        return this.CL;
    }

    @Override // f60.d2
    public final void BT(boolean z) {
        this.CF.BT(z);
    }

    @Override // f60.d2
    public final void BV(Integer num, String str) {
        B2("intent load previous page", new g59.b2("pageSize", num));
        this.CF.BV(num, str);
    }

    @Override // f60.d2
    public final void BX(String str) {
        this.CF.BX(str);
    }

    @Override // f60.d2
    public final b4 C() {
        return this.CF.C();
    }

    @Override // f60.d2
    public final ct C0() {
        return this.K4;
    }

    @Override // f60.d2
    public final cc C4() {
        return this.K2;
    }

    @Override // f60.d2
    public final b6 C5() {
        return this.CG;
    }

    @Override // f60.d2
    public final d1 C7() {
        return this.CF.C7();
    }

    @Override // f60.d2
    public final f4.d7 C9() {
        return this.CF.C9();
    }

    @Override // f60.d2
    public final cd CB() {
        return this.CF.CB();
    }

    @Override // f60.d2
    public final b7 CC() {
        return this.CJ;
    }

    @Override // f60.d2
    public final b8 CG() {
        return this.CH;
    }

    @Override // f60.d2
    public final void CH(String str) {
        B2("intent discardSend", new g59.b2("messageId", str));
        this.CF.CH(str);
    }

    @Override // f60.d2
    public final cs CJ() {
        return this.CP;
    }

    @Override // f60.d2
    public final db F() {
        return this.CF.F();
    }

    @Override // f60.d2
    public final bg G() {
        return this.JZ;
    }

    @Override // f60.d2
    public final p93.p H() {
        return this.CF.H();
    }

    @Override // f60.d2
    public final b9 K() {
        return this.CK;
    }

    @Override // f60.d2
    public final bp L() {
        return this.CF.L();
    }

    @Override // f60.d2
    public final void M(p69.g gVar) {
        this.CF.M(gVar);
    }

    @Override // f60.d2
    public final bd N() {
        return this.CN;
    }

    @Override // f60.d2
    public final void Q(String str) {
        this.CF.Q(str);
    }

    @Override // f60.d2
    public final cr R() {
        return this.K3;
    }

    @Override // f60.d2
    public final bm T() {
        return this.CF.T();
    }

    @Override // f60.d2
    public final void V() {
        B2("intent load previous page, unscrolled", new g59.b2[0]);
        this.CF.V();
    }

    @Override // f60.d2
    public final Object W(p58.f fVar) {
        return this.CF.W(fVar);
    }

    @Override // f60.d2
    public final bh X() {
        return this.CF.X();
    }

    @Override // f60.d2
    public final void Z(fp fpVar) {
        g59.m mVar;
        if (fpVar.equals(fl.CH)) {
            mVar = new g59.m("Opening");
        } else if (fpVar.equals(fn.CH)) {
            mVar = new g59.m("Refresh");
        } else {
            if (!fpVar.equals(fm.CH)) {
                o80.k.X();
                return;
            }
            mVar = new g59.m("MayExistOnServer");
        }
        B2("intent load", g04.b.BC("reason", mVar));
        this.CF.Z(fpVar);
    }

    @Override // f60.d2
    public final void close() {
        B2("intent close", new g59.b2[0]);
        this.CF.close();
    }
}
