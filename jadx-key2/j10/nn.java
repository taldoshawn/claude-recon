package j10;

import i97.vk;
import j18.b51;
import j18.b52;
import j18.bp9;
import j18.d28;
import j18.d30;
import j18.d63;
import j18.dd9;
import j18.dg1;
import j18.dg2;
import j18.f25;
import j18.r8;
import j18.r9;
import j18.rb;
import j18.rc;
import j18.rd;
import j18.rp;
import j18.vg;
import j18.vj;
import j18.zk;
import j18.zw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nn implements nl {
    public final i22.k B;
    public final mt C;
    public final String D;
    public final j11.c7 F;
    public final q14.c G;
    public final i71.f H;
    public final d38.c0 J;

    public nn(i22.k kVar, mt mtVar, String str, j11.c7 c7Var, q14.c cVar, i71.f fVar, d38.c0 c0Var) {
        this.B = kVar;
        this.C = mtVar;
        this.D = str;
        this.F = c7Var;
        this.G = cVar;
        this.H = fVar;
        this.J = c0Var;
    }

    public final Object B(String str, nm nmVar) {
        Object objC = nmVar.CG;
        p51.j.F(objC);
        if (!nmVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/archive");
            mVar.P = true;
            mVar.N("sessionId", j77.z.C1(str));
            i22.n nVarC = mVar.C();
            g51.n nVarBN = i94.bt.BN();
            nmVar.CJ = true;
            objC = this.B.C(nVarC, nVarBN, nmVar);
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
        return new d27.f(fVar.CF, i94.bw.C2(((dg1) fVar.CG).B38().B38()));
    }

    @Override // j10.nl
    public final Object B1(vj vjVar, p58.f fVar) {
        return i93.b5.CH(this.H, this.F, new i79.bm(this, vjVar, (byte) 22), fVar);
    }

    @Override // j10.nl
    public final Object B2(String str, g51.f fVar) {
        return H(str, new vk(this, fVar, (byte) 14));
    }

    @Override // j10.nl
    public final Object BF(rb rbVar, String str, p58.f fVar) {
        return G(rbVar, str, new nm(this, fVar, (byte) 3));
    }

    @Override // j10.nl
    public final Object BL(String str, ArrayList arrayList, p58.f fVar) {
        return P(str, arrayList, new nm(this, fVar, (byte) 7));
    }

    @Override // j10.nl
    public final Object BR(String str, boolean z, d55.f2 f2Var) {
        return N(str, z, new nm(this, f2Var, (byte) 6));
    }

    @Override // j10.nl
    public final void BV(String str) {
        this.J.invoke(new k32.f5(str));
    }

    @Override // j10.nl
    public final Object BW(String str, String str2, j16.v vVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}/file/download");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.S("path", str2);
        mVar.P = true;
        return b1.B(this.B, mVar.C(), i93.x.C8(), vVar);
    }

    public final Object C(rb rbVar, nm nmVar) {
        Object objCH = nmVar.CG;
        p51.j.F(objCH);
        if (!nmVar.CJ) {
            i79.bm bmVar = new i79.bm(this, rbVar, (byte) 21);
            nmVar.CJ = true;
            objCH = i93.b5.CH(this.H, this.F, bmVar, nmVar);
            p59.b bVar = p59.b.CF;
            if (objCH == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objCH;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((rd) fVar.CG).B39().B38());
    }

    @Override // j10.nl
    public final Object C2(String str, d30 d30Var, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/ping");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.K(new b51(d30Var), i90.h.BM());
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    @Override // j10.nl
    public final Object CF(String str, boolean z, p58.f fVar) {
        String strC1 = j77.z.C1(str);
        mk mkVar = (mk) this.C;
        return mkVar.J(strC1, z, new mj(mkVar, fVar, (byte) 0));
    }

    @Override // j10.nl
    public final Object CM(String str, boolean z, p58.f fVar) {
        return CF(str, z, fVar);
    }

    @Override // j10.nl
    public final Object CN(String str, p58.f fVar) {
        return Q(str, new nm(this, fVar, (byte) 8));
    }

    @Override // j10.nl
    public final Object CX(String str, j11.cq cqVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/files/uploads");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.K(new q14.b4(p52.bb.CF), q14.b4.Companion.serializer());
        mVar.P = true;
        return b1.B(this.B, mVar.C(), i93.b3.BP(), cqVar);
    }

    public final Object D(String str, String str2, ArrayList arrayList, nm nmVar) {
        Object objC = nmVar.CG;
        p51.j.F(objC);
        if (!nmVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/feedback");
            mVar.P = true;
            mVar.N("sessionId", j77.z.C1(str));
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            mVar.K(new r8(str2, arrayList), i93.cc.BM());
            mVar.B1 = true;
            i22.n nVarC = mVar.C();
            g51.n nVarB6 = i94.b.B6();
            nmVar.CJ = true;
            objC = this.B.C(nVarC, nVarB6, nmVar);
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
        return new d27.f(fVar.CF, k32.f0.B(((r9) fVar.CG).B38()));
    }

    @Override // j10.nl
    public final Object D1(String str, String str2, boolean z, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/client/presence");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.K(new bp9(str2, z), i94.b.B9());
        mVar.B0 = true;
        mVar.T = true;
        return this.B.C(mVar.C(), i94.bt.BM(), fVar);
    }

    @Override // j10.nl
    public final Object DN(String str, String str2, g51.f fVar) {
        return M(str, new f25(str2, null, null, null, 28), new nm(this, fVar, (byte) 5));
    }

    @Override // j10.nl
    public final Object DP(String str, String str2, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/mark_read");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.K(new zw(str2), i93.cc.BP());
        if (str2 != null) {
            mVar.B0 = true;
        }
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    @Override // j10.nl
    public final Object F(String str, g51.f fVar) {
        return B(str, new nm(this, fVar, (byte) 0));
    }

    @Override // j10.nl
    public final Object FD(String str, String str2, ArrayList arrayList, f14.r rVar) {
        return D(str, str2, arrayList, new nm(this, rVar, (byte) 2));
    }

    @Override // j10.nl
    public final Object FG(String str, Integer num, List list, boolean z, String str2, List list2, boolean z8, boolean z10, p58.f fVar) {
        return J(str, num, list, z, str2, list2, z8, z10, new nm(this, fVar, (byte) 4));
    }

    public final Object G(rb rbVar, String str, nm nmVar) {
        Object objCH = nmVar.CG;
        p51.j.F(objCH);
        if (!nmVar.CJ) {
            i79.c6 c6Var = new i79.c6(this, rbVar, str, (byte) 25);
            nmVar.CJ = true;
            objCH = i93.b5.CH(this.H, this.F, c6Var, nmVar);
            p59.b bVar = p59.b.CF;
            if (objCH == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objCH;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        rd rdVar = (rd) fVar.CG;
        return new d27.f(i, new rp(rdVar.B39().B38(), rdVar.B38(), rdVar.B40()));
    }

    public final Object H(String str, vk vkVar) {
        Object objC = vkVar.CG;
        p51.j.F(objC);
        if (vkVar.CH) {
            str = (String) vkVar.CJ;
        } else {
            i22.m mVar = new i22.m(i22.bh.CK, "v1/code/sessions/{sessionId}");
            mVar.N("sessionId", j77.z.C1(str));
            i22.n nVarC = mVar.C();
            q13.cm cmVar = q13.cm.C;
            vkVar.CJ = str;
            vkVar.CH = true;
            objC = this.B.C(nVarC, cmVar, vkVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        this.J.invoke(new k32.f5(str));
        return objC;
    }

    public final Object J(String str, Integer num, List list, boolean z, String str2, List list2, boolean z8, boolean z10, nm nmVar) {
        Object objM = nmVar.CG;
        p51.j.F(objM);
        if (!nmVar.CJ) {
            Boolean boolValueOf = Boolean.valueOf(z);
            if (!z) {
                boolValueOf = null;
            }
            ArrayList arrayList = null;
            if (list2 != null) {
                arrayList = new ArrayList(p52.b3.B5(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((d28) it.next()).B());
                }
            }
            Boolean boolValueOf2 = Boolean.valueOf(z8);
            if (!z8) {
                boolValueOf2 = null;
            }
            Boolean boolValueOf3 = Boolean.valueOf(z10);
            if (!z10) {
                boolValueOf3 = null;
            }
            nmVar.CJ = true;
            objM = ((mk) this.C).M(str, num, list, boolValueOf, str2, arrayList, boolValueOf2, boolValueOf3, nmVar);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objM;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        zk zkVar = (zk) fVar.CG;
        List listB38 = zkVar.B38();
        b52 b52VarB40 = zkVar.B40();
        List listB39 = b52VarB40 != null ? b52VarB40.B38() : null;
        if (listB39 == null) {
            listB39 = p52.b9.CF;
        }
        ArrayList arrayListCZ = p52.b2.CZ(listB38, listB39);
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayListCZ, 10));
        int size = arrayListCZ.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayListCZ.get(i24);
            i24++;
            arrayList2.add(((dd9) obj).B38());
        }
        return new d27.f(i, new dg2(j7.B(zkVar.B39()), zkVar.B41(), arrayList2));
    }

    public final Object K(rc rcVar, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions");
        mVar.P = true;
        mVar.K(rcVar, i94.bt.BH());
        return this.B.C(mVar.C(), i94.bw.BN(), fVar);
    }

    public final Object L(String str, f25 f25Var, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CH, "v1/code/sessions/{sessionId}");
        mVar.P = true;
        mVar.N("sessionId", str);
        mVar.K(f25Var, i93.b5.C9());
        return this.B.C(mVar.C(), i94.bt.BN(), fVar);
    }

    public final Object M(String str, f25 f25Var, nm nmVar) {
        Object objCH = nmVar.CG;
        p51.j.F(objCH);
        if (!nmVar.CJ) {
            i79.c6 c6Var = new i79.c6(this, str, f25Var, (byte) 26);
            nmVar.CJ = true;
            objCH = i93.b5.CH(this.H, this.F, c6Var, nmVar);
            p59.b bVar = p59.b.CF;
            if (objCH == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objCH;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((dg1) fVar.CG).B38().B38());
    }

    public final Object N(String str, boolean z, nm nmVar) {
        Object objL = nmVar.CG;
        p51.j.F(objL);
        if (!nmVar.CJ) {
            f25 f25Var = z ? new f25(null, p52.v.S("ui:pinned"), null, null, 27) : new f25(null, null, p52.v.S("ui:pinned"), null, 23);
            String strC1 = j77.z.C1(str);
            nmVar.CJ = true;
            objL = L(strC1, f25Var, nmVar);
            p59.b bVar = p59.b.CF;
            if (objL == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objL;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        return new d27.f(i, p51.b2.B);
    }

    public final Object P(String str, ArrayList arrayList, nm nmVar) {
        Object objL = nmVar.CG;
        p51.j.F(objL);
        if (!nmVar.CJ) {
            String strC1 = j77.z.C1(str);
            f25 f25Var = new f25(null, null, null, new d63(arrayList), 15);
            nmVar.CJ = true;
            objL = L(strC1, f25Var, nmVar);
            p59.b bVar = p59.b.CF;
            if (objL == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objL;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((dg1) fVar.CG).B38().B38());
    }

    public final Object Q(String str, nm nmVar) {
        Object objC = nmVar.CG;
        p51.j.F(objC);
        if (!nmVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/unarchive");
            mVar.P = true;
            mVar.N("sessionId", j77.z.C1(str));
            i22.n nVarC = mVar.C();
            g51.n nVarBN = i94.bt.BN();
            nmVar.CJ = true;
            objC = this.B.C(nVarC, nVarBN, nmVar);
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
        return new d27.f(fVar.CF, i94.bw.C2(((dg1) fVar.CG).B38().B38()));
    }

    @Override // j10.nl
    public final Object R(vg vgVar, d72.ck ckVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "api/organizations/{organizationId}/dust/generate_session_title");
        mVar.P = true;
        mVar.N("organizationId", this.D);
        mVar.K(vgVar, i93.bm.BR());
        return this.B.C(mVar.C(), i93.c4.C2(), ckVar);
    }

    @Override // j10.nl
    public final Object T(rb rbVar, g51.f fVar) {
        return C(rbVar, new nm(this, fVar, (byte) 1));
    }

    @Override // j10.nl
    public final Object X(String str, String str2, p58.f fVar) {
        return M(str, new f25(str2, null, null, null, 30), new nm(this, fVar, (byte) 5));
    }
}
