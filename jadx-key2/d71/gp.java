package d71;

import com.anthropic.claude.artifact.navigation.ChatArtifactPage;
import com.anthropic.claude.chat.navigation.Chat;
import d98.b55;
import d98.zt;
import f15.s6;
import f15.s7;
import f16.bg3;
import f16.dr8;
import f33.c08;
import f33.c10;
import f33.c13;
import f33.c14;
import f33.c15;
import j84.b97;
import j84.bs4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import l19.b28;
import l19.b36;
import l19.tv;
import l19.w2;

/* JADX INFO: loaded from: classes3.dex */
public final class gp extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public boolean CK;
    public Object CL;
    public Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(h92.m mVar, boolean z, String str, h88.c0 c0Var, String str2, p70.b7 b7Var) {
        super(2, null);
        this.CH = (byte) 8;
        this.CL = mVar;
        this.CK = z;
        this.CN = str;
        this.CM = c0Var;
        this.CP = str2;
        this.JX = b7Var;
    }

    public static final boolean K(List list, k61.cc ccVar) {
        k61.cm cmVarK;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k61.cp cpVar = (k61.cp) it.next();
            if (ccVar.D(cpVar) || ((cmVarK = ccVar.K(cpVar)) != null && ccVar.N(cmVarK))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x042d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        c14 c13Var;
        boolean zK;
        h9.c6 c6Var;
        c72.bf bfVarG;
        c72.c2 bvVar;
        j46.x vVar;
        String strT;
        p70.b2 b2Var;
        p70.b2 b2Var2;
        boolean z;
        Object objB7 = obj;
        byte b = 1;
        p70.b2 b2VarS = null;
        Object[] objArr = 0;
        byte b44 = 8;
        byte b56 = 0;
        switch (this.CH) {
            case 0:
                p51.j.F(obj);
                k3.bd bdVar = (k3.bd) this.CL;
                if (bdVar != null || !this.CJ) {
                    d68.l7 l7Var = (d68.l7) this.CM;
                    String str = (String) this.CN;
                    d68.j0 j0Var = null;
                    if (bdVar != null) {
                        j0Var = new d68.j0(bdVar, this.CK, (k65.bz) ((h9.c6) this.JX).getValue(), (String) this.CP);
                    }
                    l7Var.R(str, j0Var);
                }
                return p51.b2.B;
            case 1:
                k58.bb bbVar = (k58.bb) this.CL;
                l04.b6 b6Var = bbVar.B;
                p51.b2 b2Var3 = p51.b2.B;
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!this.CK) {
                        return b2Var3;
                    }
                    p93.cz czVar = b6Var.D;
                    c67.bm bmVar = new c67.bm(bbVar, (byte) 14);
                    this.CJ = true;
                    objB7 = p93.v.B7(czVar, bmVar, this);
                    if (objB7 == bVar) {
                        return bVar;
                    }
                }
                c68.m.H((c68.b1) this.CM, new c70.w((byte) 3, ((d74.bj) this.CN).CN));
                d74.b bVar2 = (d74.b) this.CP;
                ChatArtifactPage chatArtifactPage = (ChatArtifactPage) this.JX;
                b6Var.J(l04.d6.B(d55.bh.H((l04.cp) objB7, new Chat(b55.K(((d55.c) bVar2).B, chatArtifactPage.B, null, new d98.l(chatArtifactPage.D, c70.cp.CHAT_ROUTE), false, null, null, false, 120)), true), null, null, null, false, null, true, 895));
                return b2Var3;
            case 2:
                p59.b bVar3 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    k50.l lVar = (k50.l) this.CL;
                    p90.b4 b4Var = ((g12.j) this.CM).getDefault();
                    e09.d dVar = new e09.d(0, (d98.mm) this.CN, objArr == true ? 1 : 0, "", "1baf52b17a40", 1, (byte) 19);
                    e00.h5 h5Var = new e00.h5(1, new e27.p((zt) this.CP, this.CK, new e00.h5(1, new h95.b9(new e00.h5(1, (h95.c) this.JX, null, "", "1ff2dcf40f87", 0, (byte) 24), null, 6), null, "", "97ef988f6982", 0, (byte) 25)), null, "", "4aaa99d4ccbf", 0, (byte) 26);
                    this.CJ = true;
                    if (lVar.P(b4Var, dVar, h5Var, this) == bVar3) {
                        return bVar3;
                    }
                }
                return p51.b2.B;
            case 3:
                f15.j7 j7Var = (f15.j7) this.CP;
                f15.n7 n7Var = (f15.n7) this.CM;
                String str2 = (String) this.CN;
                boolean z8 = this.CK;
                s7 s7Var = (s7) this.CL;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    f34.mb mbVar = s7Var.CG;
                    String str3 = n7Var.C;
                    this.CJ = true;
                    objB7 = mbVar.W(str2, str3, z8, this);
                    if (objB7 == bVar4) {
                        return bVar4;
                    }
                }
                j10.gt gtVar = (j10.gt) objB7;
                if (p70.q.H(gtVar, j10.gq.CH)) {
                    c68.m.H(s7Var.CH.B, new c70.jn(j7Var.F(), z8, Boolean.valueOf(((c70.jr) this.JX) == c70.jr.RETRY), (byte) 1));
                }
                k42.t tVarBS = bg3.BS(gtVar, z8, new s6(s7Var, str2, b56), new f10.n(b, s7Var, n7Var, str2, z8), new f10.n((Object) s7Var, (Object) j7Var, (Object) n7Var, z8, (byte) 2));
                if (tVarBS != null) {
                    s7Var.CK.G(tVarBS);
                }
                return p51.b2.B;
            case 4:
                p59.b bVar5 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ && !this.CK) {
                    p93.cg cgVarBX = h9.j.BX(new d72.mh((h14.g6) this.CP, (byte) 8));
                    f16.nc ncVar = new f16.nc((byte) 9, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX, ncVar, this) == bVar5) {
                        return bVar5;
                    }
                }
                if (!((k61.cc) this.CL).BD() && ((com.anthropic.claude.code.remote.state.c) this.CM).B3.B() == null && !((Boolean) ((h9.c6) this.JX).getValue()).booleanValue()) {
                    ((p69.b) this.CN).invoke();
                }
                return p51.b2.B;
            case 5:
                c15 c15Var = (c15) this.CL;
                j18.kw kwVar = (j18.kw) this.CM;
                p59.b bVar6 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    c13Var = (c14) objB7;
                } else {
                    int size = c15Var.C().size();
                    int size2 = kwVar.D.size();
                    Integer num = (Integer) ((Map) this.CN).get(kwVar.B);
                    if (size <= Math.max(size2, num != null ? num.intValue() : 0)) {
                        c13Var = new c13((c10) this.CP);
                    } else {
                        c13Var = null;
                        if (this.CK) {
                            f33.db dbVar = new f33.db((f33.dd) this.JX, kwVar, (p58.f) null);
                            this.CJ = true;
                            objB7 = f04.f0.CH(size, 25, dbVar, new c08(this));
                            if (objB7 == bVar6) {
                                return bVar6;
                            }
                            c13Var = (c14) objB7;
                        }
                    }
                }
                return new f33.d6(kwVar.B, c15Var, c13Var);
            case 6:
                p51.b2 b2Var4 = p51.b2.B;
                h9.c6 c6Var2 = (h9.c6) this.JX;
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    Integer num2 = (Integer) c6Var2.getValue();
                    if (num2 == null) {
                        return b2Var4;
                    }
                    int iIntValue = num2.intValue();
                    d3.p pVarB5 = (this.CK || ((k61.cc) this.CL).BD()) ? d3.h.B5() : d3.h.B7(300, 0, null, 6);
                    f36.hw hwVar = new f36.hw(iIntValue, (int[]) this.CM, (dr8) this.CN, this.CP, (h9.c6) this.JX);
                    this.CJ = true;
                    if (d3.h.J(0.0f, 1.0f, pVarB5, hwVar, this, 4) == bVar7) {
                        return bVar7;
                    }
                }
                c6Var2.setValue(null);
                return b2Var4;
            case 7:
                List list = (List) this.JX;
                p51.b2 b2Var5 = p51.b2.B;
                k61.cc ccVar = (k61.cc) this.CM;
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    zK = this.CJ;
                } else {
                    if (((f44.nk) this.CL) != f44.nk.CG) {
                        return b2Var5;
                    }
                    zK = K(list, ccVar);
                    f44.kp kpVar = new f44.kp((byte) 12);
                    this.CJ = zK;
                    this.CK = true;
                    p58.k kVar = this.CG;
                    kVar.getClass();
                    if (h9.j.B7(kVar).BT(kpVar, this) == bVar8) {
                        return bVar8;
                    }
                }
                k61.cm cmVarK = ccVar.K((k61.cp) this.CP);
                if (cmVarK == null || !ccVar.B7(cmVarK)) {
                    cmVarK = null;
                }
                if (zK && cmVarK != null && K(list, ccVar)) {
                    ccVar.L(cmVarK);
                    return b2Var5;
                }
                ccVar.B6((String) this.CN);
                return b2Var5;
            case 8:
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    h92.m mVar = (h92.m) this.CL;
                    h92.k kVar2 = new h92.k(mVar, new h92.j(this.CK, (String) this.CN), (h88.c0) this.CM);
                    String str4 = (String) this.CP;
                    this.CJ = true;
                    objB7 = mVar.J(kVar2, str4, new h91.cl(mVar, this, (byte) 1));
                    if (objB7 == bVar9) {
                        return bVar9;
                    }
                }
                ((p70.b7) this.JX).CF = (h92.g) objB7;
                return objB7;
            case 9:
                h9.c6 c6Var3 = (h9.c6) this.CN;
                p59.b bVar10 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    c6Var = (h9.c6) this.JX;
                } else {
                    i50.fk fkVarN = ((i50.fl) this.CL).N();
                    boolean z10 = !this.CK;
                    this.JX = c6Var3;
                    this.CJ = true;
                    fkVarN.getClass();
                    objB7 = fkVarN.K(z10, new i50.fj(fkVarN, this, (byte) 1));
                    c6Var = c6Var3;
                    if (objB7 == bVar10) {
                        return bVar10;
                    }
                }
                c6Var.setValue((i50.ch) objB7);
                if (((i50.ch) c6Var3.getValue()) == null) {
                    ((p69.b) this.CM).invoke();
                } else {
                    ((h9.c6) this.CP).setValue(Boolean.FALSE);
                }
                return p51.b2.B;
            case 10:
                p59.b bVar11 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.p pVarB0 = p93.v.B0((p93.p) this.CL);
                    j10.kw kwVar2 = new j10.kw((p70.b6) this.CM, this.CK, (p70.b2) this.CN, (j10.l6) this.CP, (p90.b0) this.JX, null);
                    this.CJ = true;
                    if (p93.v.P(pVarB0, kwVar2, this) == bVar11) {
                        return bVar11;
                    }
                }
                return p51.b2.B;
            case 11:
                j46.x xVar = j46.w.CH;
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    bfVarG = (c72.bf) this.CL;
                } else {
                    bfVarG = c72.bb.G(((j46.b0) this.CM).F, c72.h.TRAINING_CHOICE_SAVE, c72.bn.SETTINGS, null, null, null, 28);
                    i33.bx bxVar = ((j46.b0) this.CM).B;
                    boolean z11 = this.CK;
                    i33.bs bsVar = i33.bs.SETTINGS;
                    i60.b6 b6Var2 = new i60.b6(i60.b5.SETTINGS_CONTROL, 4);
                    i60.b7 b7Var = (i60.b7) this.JX;
                    String str5 = (String) this.CN;
                    this.CL = bfVarG;
                    this.CJ = true;
                    objB7 = bxVar.X(z11, bsVar, b6Var2, b7Var, str5, new l(bxVar, this, (byte) 13));
                    if (objB7 == bVar12) {
                        return bVar12;
                    }
                }
                d27.g gVar = (d27.g) objB7;
                if (gVar == null) {
                    o80.k.X();
                    return null;
                }
                boolean z12 = gVar instanceof d27.f;
                if (z12) {
                    bvVar = c72.c1.CH;
                } else {
                    String strK = c72.b.K((d27.d) gVar);
                    if (!p70.q.H(strK, "network")) {
                        strK = null;
                    }
                    if (strK == null) {
                        strK = "api_error";
                    }
                    bvVar = new c72.bv(12, strK, false, (String) null);
                }
                bfVarG.C(bvVar);
                j46.b0 b0Var = (j46.b0) this.CM;
                boolean z13 = this.CK;
                String str6 = (String) this.CP;
                if (!z12) {
                    d27.d dVar2 = (d27.d) gVar;
                    g31.c cVar = g31.c.CG;
                    c48.m mVar2 = g31.l.B;
                    if (mVar2 != null && mVar2.H(cVar)) {
                        if (dVar2 instanceof d27.b) {
                            d27.b bVar13 = (d27.b) dVar2;
                            strT = h0.ct.Q(bVar13.CF, "HTTP ", " ", p70.b8.B(bVar13.CG.getClass()).D());
                        } else {
                            strT = z7.d.T(((d27.c) dVar2).B);
                        }
                        mVar2.J(cVar, "GroveConsentWriter", "Saving model-training consent failed: " + strT);
                    }
                    if (!(dVar2 instanceof d27.b) || !j69.h.W(dVar2)) {
                        vVar = xVar;
                    } else if (i33.v.C(dVar2) != null) {
                        vVar = new j46.v(null, false, i33.v.C(dVar2), 2);
                    } else {
                        com.anthropic.claude.api.errors.b bVar14 = ((d27.b) dVar2).CG;
                        vVar = bVar14.BB() ? new j46.v(null, false, null, 6) : new j46.v(bVar14.B7(), p70.q.H(bVar14.S(), "update_app"), null, 4);
                    }
                    ArrayList arrayList = b0Var.K;
                    i33.bx bxVar2 = b0Var.B;
                    if (p90.b9.BC(b0Var.C) && !bxVar2.S(z13)) {
                        if (vVar instanceof j46.v) {
                            j46.v vVar2 = (j46.v) vVar;
                            if (vVar2.CF != null || vVar2.CH != null || !p70.q.H(bxVar2.Q(), Boolean.valueOf(z13))) {
                                xVar = vVar;
                            }
                        } else {
                            xVar = vVar;
                        }
                        if (z13) {
                            List listDT = p52.b2.DT(arrayList);
                            ArrayList arrayList2 = new ArrayList(p52.b3.B5(listDT, 10));
                            Iterator it = listDT.iterator();
                            while (it.hasNext()) {
                                Boolean bool = (Boolean) ((p69.j) it.next()).invoke(str6, xVar);
                                bool.getClass();
                                arrayList2.add(bool);
                            }
                            if (arrayList2.isEmpty()) {
                                b0Var.C(z13, xVar, str6);
                            } else {
                                int size3 = arrayList2.size();
                                int i = 0;
                                while (i < size3) {
                                    Object obj2 = arrayList2.get(i);
                                    i++;
                                    if (((Boolean) obj2).booleanValue()) {
                                    }
                                }
                                b0Var.C(z13, xVar, str6);
                            }
                        } else {
                            j46.t tVar = new j46.t(str6, xVar);
                            b0Var.H.setValue(tVar);
                            b0Var.J = p90.b9.BF(b0Var.C, null, 0, new j29.v(b0Var, tVar, xVar, b44), 3);
                            if (arrayList.isEmpty() || !bxVar2.T() || !bxVar2.B()) {
                                b0Var.C(z13, xVar, str6);
                            }
                        }
                    }
                }
                return p51.b2.B;
            case 12:
                p59.b bVar15 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ && this.CK) {
                    p93.cg cgVarBX2 = h9.j.BX(new bs4((l4.c) this.CL, (k61.cc) this.CM, (byte) 1));
                    gr grVar = new gr((p69.g) this.CN, (h9.c6) this.JX, (m1.bh[]) this.CP, (p58.f) null);
                    this.CJ = true;
                    if (p93.v.P(cgVarBX2, grVar, this) == bVar15) {
                        return bVar15;
                    }
                }
                return p51.b2.B;
            case 13:
                j78.d9 d9Var = (j78.d9) this.CM;
                j78.m3 m3Var = (j78.m3) this.CL;
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d77.bp bpVar = new d77.bp((h0.jh) this.CN, (k42.m) this.CP, this.CK, m3Var, d9Var, (p69.b) this.JX);
                    this.CJ = true;
                    if (p90.b9.T(bpVar, this) == bVar16) {
                        return bVar16;
                    }
                }
                if (m3Var.RK() == d9Var) {
                    m3Var.WQ(null);
                }
                return p51.b2.B;
            case 14:
                p51.b2 b2Var6 = p51.b2.B;
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!this.CK) {
                        return b2Var6;
                    }
                    b97 b97Var = (b97) this.CL;
                    String str7 = b97Var.B;
                    b97Var.B = null;
                    if (str7 == null || !p70.q.H(p52.b2.D9((List) this.CM), str7)) {
                        return b2Var6;
                    }
                    this.CJ = true;
                    if (p90.b9.V(2500L, this) == bVar17) {
                        return bVar17;
                    }
                }
                if (!((z9.x) this.CP).C().B(z9.w.CK)) {
                    return b2Var6;
                }
                ((k61.cc) this.JX).B6((String) this.CN);
                return b2Var6;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p59.b bVar18 = p59.b.CF;
                try {
                    if (this.CJ) {
                        b2Var2 = (p70.b2) this.CM;
                        b2VarS = (p70.b2) this.CL;
                        b2Var = b2VarS;
                        p51.j.F(obj);
                    } else {
                        b2VarS = d98.fq.S(obj);
                        b2Var = b2VarS;
                        d51.t tVar2 = (d51.t) ((b67.b) this.JX).CH;
                        b36 b36Var = new b36((String) this.CN);
                        String str8 = (String) this.CP;
                        Boolean boolValueOf = Boolean.valueOf(this.CK);
                        this.CL = b2VarS;
                        this.CM = b2VarS;
                        this.CJ = true;
                        objB7 = tVar2.invoke(b36Var, str8, boolValueOf, this);
                        b2Var2 = b2VarS;
                        if (objB7 == bVar18) {
                            return bVar18;
                        }
                    }
                    b2Var2.CF = ((Boolean) objB7).booleanValue();
                    b67.b bVar19 = (b67.b) this.JX;
                    l28.m mVar3 = (l28.m) bVar19.CK;
                    String str9 = (String) this.CN;
                    synchronized (mVar3) {
                        try {
                            ((HashSet) bVar19.CN).remove(new b36(str9));
                            z = false;
                            if (b2VarS.CF) {
                                ((HashSet) bVar19.CP).add(new b36(str9));
                                ((LinkedHashSet) bVar19.CM).remove(new b36(str9));
                            } else if (bVar19.CF && ((LinkedHashSet) bVar19.CM).remove(new b36(str9))) {
                                z = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z) {
                        ((b67.b) this.JX).B((String) this.CN);
                    }
                } catch (CancellationException unused) {
                    b67.b bVar20 = (b67.b) this.JX;
                    l28.m mVar4 = (l28.m) bVar20.CK;
                    String str10 = (String) this.CN;
                    synchronized (mVar4) {
                        try {
                            ((HashSet) bVar20.CN).remove(new b36(str10));
                            boolean z14 = false;
                            if (b2VarS.CF) {
                                ((HashSet) bVar20.CP).add(new b36(str10));
                                ((LinkedHashSet) bVar20.CM).remove(new b36(str10));
                            } else if (bVar20.CF && ((LinkedHashSet) bVar20.CM).remove(new b36(str10))) {
                                z14 = true;
                            }
                            if (z14) {
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    b67.b bVar21 = (b67.b) this.JX;
                    l28.m mVar5 = (l28.m) bVar21.CK;
                    String str11 = (String) this.CN;
                    synchronized (mVar5) {
                        try {
                            ((HashSet) bVar21.CN).remove(new b36(str11));
                            boolean z15 = false;
                            if (b2Var.CF) {
                                ((HashSet) bVar21.CP).add(new b36(str11));
                                ((LinkedHashSet) bVar21.CM).remove(new b36(str11));
                            } else if (bVar21.CF && ((LinkedHashSet) bVar21.CM).remove(new b36(str11))) {
                                z15 = true;
                            }
                            if (z15) {
                                ((b67.b) this.JX).B((String) this.CN);
                            }
                            throw th3;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return Boolean.valueOf(b2VarS.CF);
            default:
                l19.mt mtVar = (l19.mt) this.CL;
                p59.b bVar22 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objB7;
                }
                l11.k kVar3 = mtVar.B;
                l09.cx cxVar = mtVar.C;
                String strD = cxVar.B;
                if (strD == null) {
                    strD = kVar3.X.B().D();
                }
                String str12 = (String) this.CN;
                p96.f fVar = (p96.f) this.CM;
                f80.m mVar6 = mtVar.BX;
                w2 w2Var = mtVar.BM;
                b28 b28Var = mtVar.BQ;
                tv tvVar = mtVar.DG;
                l19.ct ctVar = mtVar.BW;
                l19.lh lhVar = new l19.lh(mtVar, (byte) 7);
                l19.m3 m3Var2 = new l19.m3(1, mtVar.DP, null, "", "6b3a914f486f", 0, (byte) 0);
                com.anthropic.voice.internal.conversation.f fVar2 = mtVar.DS;
                l19.qk qkVar = mtVar.B7;
                l19.b3 b3Var = mtVar.DV;
                c42.w wVar = mtVar.D7;
                l13.l lVar2 = mtVar.DL;
                l19.k8 k8Var = mtVar.DM;
                boolean z16 = this.CK;
                l19.lg lgVar = new l19.lg(mtVar, (byte) 8);
                Set set = mtVar.J;
                List list2 = (List) this.CP;
                List list3 = (List) this.JX;
                d37.hg hgVar = mtVar.K;
                p69.j jVar = mtVar.D;
                l19.n5 n5Var = mtVar.BR;
                l19.lb lbVar = mtVar.F;
                Set set2 = mtVar.L;
                this.CJ = true;
                Object objM = l19.dr.M(kVar3, cxVar, strD, str12, fVar, mVar6, w2Var, b28Var, tvVar, ctVar, lhVar, m3Var2, fVar2, qkVar, b3Var, wVar, lVar2, k8Var, z16, lgVar, set, list2, list3, hgVar, jVar, n5Var, lbVar, set2, new i88.cf(this));
                return objM == bVar22 ? bVar22 : objM;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(k3.bd bdVar, boolean z, d68.l7 l7Var, String str, boolean z8, String str2, h9.c6 c6Var) {
        super(2, null);
        this.CH = (byte) 0;
        this.CL = bdVar;
        this.CJ = z;
        this.CM = l7Var;
        this.CN = str;
        this.CK = z8;
        this.CP = str2;
        this.JX = c6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(p93.p pVar, p70.b6 b6Var, boolean z, p70.b2 b2Var, j10.l6 l6Var, p90.b0 b0Var) {
        super(2, null);
        this.CH = (byte) 10;
        this.CL = pVar;
        this.CM = b6Var;
        this.CK = z;
        this.CN = b2Var;
        this.CP = l6Var;
        this.JX = b0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(boolean z, b97 b97Var, List list, z9.x xVar, k61.h hVar, String str) {
        super(2, null);
        this.CH = (byte) 14;
        this.CK = z;
        this.CL = b97Var;
        this.CM = list;
        this.CP = xVar;
        this.JX = hVar;
        this.CN = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(boolean z, l4.c cVar, k61.h hVar, p69.g gVar, h9.c6 c6Var, m1.bh[] bhVarArr) {
        super(2, null);
        this.CH = (byte) 12;
        this.CK = z;
        this.CL = cVar;
        this.CM = hVar;
        this.CN = gVar;
        this.JX = c6Var;
        this.CP = bhVarArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(h9.c6 c6Var, boolean z, k61.cc ccVar, int[] iArr, dr8 dr8Var, Object obj) {
        super(2, null);
        this.CH = (byte) 6;
        this.JX = c6Var;
        this.CK = z;
        this.CL = ccVar;
        this.CM = iArr;
        this.CN = dr8Var;
        this.CP = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(i50.fl flVar, boolean z, p69.b bVar, h9.c6 c6Var, h9.c6 c6Var2) {
        super(2, null);
        this.CH = (byte) 9;
        this.CL = flVar;
        this.CK = z;
        this.CM = bVar;
        this.CN = c6Var;
        this.CP = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(j46.b0 b0Var, boolean z, i60.b7 b7Var, String str, String str2) {
        super(2, null);
        this.CH = (byte) 11;
        this.CM = b0Var;
        this.CK = z;
        this.JX = b7Var;
        this.CN = str;
        this.CP = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
        this.CN = obj3;
        this.CP = obj4;
        this.CK = z;
        this.JX = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp(Object obj, String str, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CN = str;
        this.CM = obj2;
        this.CK = z;
        this.CP = obj3;
        this.JX = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp(boolean z, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = z;
        this.CL = obj;
        this.CM = obj2;
        this.CN = obj3;
        this.CP = obj4;
        this.JX = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(f44.nk nkVar, k61.h hVar, k61.cp cpVar, String str, List list) {
        super(2, null);
        this.CH = (byte) 7;
        this.CL = nkVar;
        this.CM = hVar;
        this.CP = cpVar;
        this.CN = str;
        this.JX = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(b67.b bVar, String str, String str2, boolean z) {
        super(2, null);
        this.CH = (byte) 15;
        this.JX = bVar;
        this.CN = str;
        this.CP = str2;
        this.CK = z;
    }
}
