package d37;

import android.content.Context;
import android.content.Intent;
import android.webkit.ValueCallback;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.app.shell.GoToOverlay;
import com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.code.remote.navigation.CodeRemoteSession;
import com.anthropic.router.model.Destination;
import d54.b09;
import d54.b60;
import d54.bf8;
import d54.mv;
import d54.vb;
import d54.vk;
import d54.vl;
import d54.wc;
import d71.px;
import d89.ln;
import d98.b50;
import d98.b55;
import d98.bb2;
import d98.mm;
import d98.pd;
import e32.l7;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import k56.pt;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ l0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
        this.CM = obj6;
        this.CN = obj7;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x046a  */
    /* JADX WARN: Code duplicated, block: B:80:0x026b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v6, types: [p69.j] */
    /* JADX WARN: Type inference failed for: r3v0, types: [byte, java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Destination chat;
        String strB1;
        boolean z;
        com.anthropic.claude.api.errors.b bVarB;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        Object obj5 = this.CK;
        Object obj6 = this.CJ;
        Object obj7 = this.CH;
        Object obj8 = this.CG;
        int i = 1;
        ?? lVar = 0;
        int i24 = 0;
        int i39 = 0;
        j93.bt btVar = null;
        int i100 = 0;
        switch (b) {
            case 0:
                i69.g gVar = (i69.g) obj5;
                g74.n nVar = (g74.n) obj2;
                d3.br brVar = new d3.br((g74.b1) obj4, nVar, new b64.q((e59.h) obj8, (ln) obj7, g59.bd.K, (p93.p) fm.B.getValue(), new b7.b5(i, (g39.b7) obj6, lVar, "", "7b5d55cc0e8a", i100, (byte) 6), new kk(nVar, (byte) 2)), (bk) obj3, (byte) 1);
                gVar.B1.add(brVar);
                return new b00.r(gVar, brVar, (byte) 9);
            case 1:
                vl vlVar = (vl) obj8;
                l04.b6 b6Var = (l04.b6) obj7;
                h9.c6 c6Var = (h9.c6) obj3;
                d68.p pVar = (d68.p) obj;
                d47.bs bsVar = new d47.bs((Object) b6Var, (Object) pVar, obj6, obj5, obj2, obj4, (byte) 1);
                p93.cz czVar = b6Var.D;
                l04.cp cpVar = (l04.cp) czVar.getValue();
                bsVar.invoke();
                l04.bb bbVarM = cpVar.M();
                if (bbVarM != null) {
                    int i101 = bbVarM.B;
                    l04.bb bbVarM2 = ((l04.cp) czVar.getValue()).M();
                    if (bbVarM2 != null) {
                        int i102 = bbVarM2.B;
                        l04.bf bfVar = new l04.bf(i102);
                        if (i102 == i101) {
                            bfVar = null;
                        }
                        if (bfVar != null) {
                            List list = cpVar.D;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj9 : list) {
                                if (obj9 instanceof ClaudeAppOverlay.CodeArtifactViewer) {
                                    arrayList.add(obj9);
                                }
                            }
                            int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
                            if (iB7 < 16) {
                                iB7 = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                            int size = arrayList.size();
                            int i103 = 0;
                            while (i103 < size) {
                                Object obj10 = arrayList.get(i103);
                                i103++;
                                ClaudeAppOverlay.CodeArtifactViewer codeArtifactViewer = (ClaudeAppOverlay.CodeArtifactViewer) obj10;
                                linkedHashMap.put(new ClaudeAppOverlay.CodeArtifactViewer(codeArtifactViewer.B.B39()), cpVar.R(codeArtifactViewer));
                            }
                            if (!linkedHashMap.isEmpty()) {
                                vlVar.B.put(bfVar, new vk(linkedHashMap, i101));
                            }
                        }
                    }
                }
                d68.g gVar2 = pVar instanceof d68.g ? (d68.g) pVar : null;
                c6Var.setValue(gVar2 != null ? gVar2.B39() : null);
                return b2Var;
            case 2:
                wc wcVar = (wc) obj5;
                g16.b2 b2Var2 = (g16.b2) obj2;
                j63.c2 c2Var = (j63.c2) obj;
                h45.b7.M((j63.bb) obj8, (g74.b0) obj7, c2Var, (c68.b1) obj6, new vb(wcVar, b2Var2, c2Var, lVar), new bb((Object) b2Var2, (Object) wcVar, obj4, obj3, (byte) 2));
                return b2Var;
            case 3:
                k64.j jVar = (k64.j) obj8;
                d48.bs bsVar2 = new d48.bs((b60) obj7, (d44.fp) obj6, (m4.dt) obj5, (b09) obj2, (g62.c) obj4, (h9.c6) obj3, (byte) 3);
                jVar.B.add(bsVar2);
                return new bf8((b00.w) obj, jVar, bsVar2);
            case 4:
                l04.b6 b6Var2 = (l04.b6) obj7;
                p93.cz czVar2 = b6Var2.D;
                p69.b bVar = (p69.b) obj6;
                f86.r rVar = (f86.r) obj5;
                b55 b55Var = (b55) obj2;
                List list2 = (List) obj4;
                p69.b bVar2 = (p69.b) obj3;
                h70.b3 b3Var = (h70.b3) obj;
                k26.g gVar3 = b3Var.JX;
                if (!((Boolean) ((p69.g) obj8).invoke(gVar3)).booleanValue()) {
                    String strBK = d98.cz.BK(gVar3);
                    l04.cp cpVar2 = (l04.cp) czVar2.getValue();
                    if (!e58.c8.B1(cpVar2, strBK, bVar, mv.CJ)) {
                        l04.bb bbVarBD = d54.jw.BD(cpVar2, strBK, list2);
                        if (!((bbVarBD != null ? bbVarBD.C : null) instanceof CodeRemoteSession)) {
                            if (bbVarBD != null || (strB1 = k26.h.B1(gVar3)) == null) {
                                chat = null;
                            } else {
                                chat = b06.l.N(rVar, strB1, b55Var, false, false, false, 60);
                                if (chat instanceof Chat) {
                                    chat = null;
                                }
                            }
                            if (chat == null) {
                                chat = new Chat(b55Var.F(gVar3, b3Var.JZ, false));
                            }
                            b6Var2.J(new l04.d6(chat, (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                        } else if (!k58.dm.S(cpVar2, new l04.bf(bbVarBD.B), bVar)) {
                            d54.jw.B0(b6Var2, strBK, list2);
                        }
                    }
                }
                List list3 = ((l04.cp) czVar2.getValue()).D;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj11 : list3) {
                    if (obj11 instanceof GoToOverlay) {
                        arrayList2.add(obj11);
                    }
                }
                int size2 = arrayList2.size();
                while (i39 < size2) {
                    Object obj12 = arrayList2.get(i39);
                    i39++;
                    b6Var2.J(new l04.d4((GoToOverlay) obj12));
                }
                bVar2.invoke();
                return b2Var;
            case 5:
                p69.g gVar4 = (p69.g) obj7;
                p69.b bVar3 = (p69.b) obj6;
                mm mmVar = (mm) obj5;
                bb2 bb2Var = (bb2) obj2;
                b50 b50Var = (b50) obj4;
                ?? r23 = (p69.j) obj3;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (!((e92.jt) obj8).J() || gVar4 == null) {
                    String strQ = bb2Var.Q();
                    if (strQ != null) {
                        ChatScreenArtifactSheetDestination.ViewArtifact viewArtifactJ = bb2Var.J();
                        lVar = new d98.l(strQ, viewArtifactJ != null ? viewArtifactJ.G : null);
                    } else {
                        d98.m mVarB5 = mmVar.Q8.B5(b50Var.G, b50Var.CM);
                        if (mVarB5 != null) {
                            lVar = new d98.l(mVarB5.B38(), mVarB5.B39());
                        }
                    }
                    ?? r6 = lVar;
                    if (pd.BG(mmVar)) {
                        r6 = 0;
                    }
                    r23.invoke(bool, r6);
                } else {
                    bVar3.invoke();
                    e92.v vVar = mmVar.BJ1;
                    d68.q qVar = vVar.W;
                    vVar.W = null;
                    gVar4.invoke(qVar != null ? qVar.B : null);
                }
                return b2Var;
            case 6:
                e32.k0 k0Var = (e32.k0) obj8;
                cw cwVar = new cw(k0Var, (h9.c6) obj7, (e32.ks) obj6, (h9.c6) obj5, (h9.c6) obj2, (h9.c6) obj4, (h9.c6) obj3, (byte) 3);
                k0Var.P9 = cwVar;
                return new b00.r(k0Var, cwVar, (byte) 26);
            case 7:
                j77.bl blVar = (j77.bl) obj7;
                o6.r rVar2 = (o6.r) obj6;
                e32.k0 k0Var2 = (e32.k0) obj5;
                k1.p pVar2 = (k1.p) obj2;
                l7 l7Var = (l7) obj4;
                h9.c6 c6Var2 = (h9.c6) obj3;
                k2.d dVar = (k2.d) obj;
                e42.g gVarB = ((e42.h) obj8).B();
                if (!gVarB.equals(e42.f.CH)) {
                    if (gVarB.equals(e42.d.CH)) {
                        e32.ft.Z(k0Var2, pVar2, l7Var, c6Var2);
                    } else if (gVarB.equals(e42.c.CH)) {
                        j77.c0 c0VarB = blVar.B(j77.bc_.TOOLBAR, rVar2, new e32.dj(dVar, (byte) 0));
                        if (c0VarB != null) {
                            return new j77.b(c0VarB, new e32.dk(blVar, (byte) 0));
                        }
                        g59.b1 b1Var = g59.b1.B;
                        g59.b1.K(g59.z.CH, "A long press on the toolbar started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                    } else {
                        o80.k.X();
                    }
                }
                return null;
            case 8:
                com.anthropic.claude.mcpapps.b bVar4 = (com.anthropic.claude.mcpapps.b) obj8;
                z9.x xVar = (z9.x) obj7;
                com.anthropic.claude.connector.auth.c cVar = (com.anthropic.claude.connector.auth.c) obj2;
                e48.b8 b8Var = new e48.b8((z9.x) obj6, xVar, (p69.b) obj5, cVar, (Context) obj4, (e48.c1) obj3);
                bVar4.L = p52.b2.D0(p52.b2.CW(bVar4.L, b8Var), b8Var);
                b00.l lVar2 = new b00.l(bVar4, b8Var, cVar, (byte) 2);
                xVar.B(lVar2);
                return new e48.b9(xVar, lVar2, bVar4, b8Var, (byte) 0);
            case 9:
                g53.m mVar = (g53.m) obj8;
                g53.r rVar3 = (g53.r) obj7;
                g16.b2 b2Var3 = (g16.b2) obj6;
                Object obj13 = new Object();
                mVar.M(rVar3, b2Var3, obj13, (p69.g) obj5, this.CL);
                return new g53.s(mVar, rVar3, b2Var3, (p58.k) obj4, obj13, (h9.c6) obj3);
            case 10:
                p69.g gVar5 = (p69.g) obj7;
                p69.g gVar6 = (p69.g) obj6;
                p69.g gVar7 = (p69.g) obj5;
                i22.n nVar2 = (i22.n) obj2;
                i22.k kVar = (i22.k) obj4;
                p69.g gVar8 = (p69.g) obj3;
                i22.bl blVar2 = (i22.bl) obj;
                d27.b bVarL = i22.b9.L(((i22.bk) obj8).F("X-Expected-Account") != null, blVar2.T(), new h25.q(i, blVar2, lVar, "", "1b9df61dee87", i100, (byte) 28));
                if (bVarL != null) {
                    return bVarL;
                }
                i22.bl blVar3 = (i22.bl) gVar5.invoke(blVar2);
                if (((Boolean) gVar6.invoke(blVar3)).booleanValue()) {
                    try {
                        return new d27.f(blVar3.T(), gVar7.invoke(blVar3));
                    } catch (StackOverflowError e) {
                        g59.b1 b1Var2 = g59.b1.B;
                        g59.b2[] b2VarArr = new g59.b2[0];
                        List listS = p52.v.S("api_client_read_stack_overflow");
                        StackOverflowError stackOverflowError = e;
                        if (nVar2.N) {
                            stackOverflowError = null;
                        }
                        g59.b1.P(g59.z.CH, "Reading a response overflowed the stack; the call failed in place of a crash", b2VarArr, listS, stackOverflowError, 32);
                        throw new SerializationException("Reading the response to " + nVar2 + " overflowed the stack", e);
                    }
                }
                p80.j jVarCJ = h47.d.CJ(blVar3.D("Retry-After"));
                c98.k kVar2 = kVar.D;
                int iT = blVar3.T();
                q41.n nVarF2 = blVar3.F2();
                h25.q qVar2 = new h25.q(i, blVar3, lVar, "", "1b9df61dee87", i100, (byte) 29);
                c98.p pVar3 = new c98.p((String) qVar2.invoke("cf-mitigated"), (String) qVar2.invoke("x-claude-error-code"), qVar2.invoke("x-mcp-upstream-content-type") != null);
                if (!i22.b9.H(nVar2.C)) {
                    z = nVar2.C() ? false : true;
                }
                kVar2.getClass();
                if (!pVar3.B38() || iT == 429) {
                    Set set = c98.l.B;
                    nVarF2.CR(65536L);
                    String strDJ = nVarF2.DJ(Math.min(nVarF2.B0().CG, 65536L));
                    bVarB = c98.l.B(kVar2.B, iT, strDJ, pVar3, !nVarF2.DZ(), z);
                    gVar8.invoke(strDJ);
                } else {
                    bVarB = c98.l.C(iT, false);
                }
                return new d27.b(blVar3.T(), bVarB, jVarCJ, 8);
            case 11:
                h9.c6 c6Var3 = (h9.c6) obj7;
                p69.j jVar2 = (p69.j) obj6;
                h9.c6 c6Var4 = (h9.c6) obj5;
                k61.b8 b8Var2 = (k61.b8) obj2;
                p69.b bVar5 = (p69.b) obj4;
                p69.b bVar6 = (p69.b) obj3;
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue = bool2.booleanValue();
                if (((Boolean) ((h9.c6) obj8).getValue()).booleanValue() && !((Boolean) c6Var3.getValue()).booleanValue()) {
                    c6Var3.setValue(Boolean.TRUE);
                    if (jVar2 != null) {
                        jVar2.invoke(bool2, c6Var4.getValue());
                    }
                }
                if (zBooleanValue) {
                    b8Var2.D(k61.b7.CN);
                    bVar5.invoke();
                } else {
                    bVar6.invoke();
                }
                return b2Var;
            case 12:
                Context context = (Context) obj8;
                p90.b8 b8Var3 = (p90.b8) obj7;
                h9.c6 c6Var5 = (h9.c6) obj6;
                g59.m mVar2 = (g59.m) obj5;
                h9.c6 c6Var6 = (h9.c6) obj2;
                h9.c6 c6Var7 = (h9.c6) obj4;
                h9.c6 c6Var8 = (h9.c6) obj3;
                c0.b bVar7 = (c0.b) obj;
                Intent intent = bVar7.CG;
                if (bVar7.CF != -1) {
                    intent = null;
                }
                ArrayList arrayListB1 = f07.bs.B1(context, intent);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayListB1.size();
                while (i24 < size3) {
                    Object obj14 = arrayListB1.get(i24);
                    i24 -= -1;
                    if (((g72.n) obj14).B38() == null) {
                        arrayList3.add(obj14);
                    } else {
                        arrayList4.add(obj14);
                    }
                }
                ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList3, 10));
                int size4 = arrayList3.size();
                int i104 = 0;
                while (i104 < size4) {
                    Object obj15 = arrayList3.get(i104);
                    i104 -= -1;
                    arrayList5.add(((g72.n) obj15).B39());
                }
                List listDJ = arrayList5;
                if (!((Boolean) c6Var5.getValue()).booleanValue()) {
                    listDJ = p52.b2.DJ(arrayList5, 1);
                }
                ArrayList arrayList6 = new ArrayList();
                int size5 = arrayList4.size();
                int i105 = 0;
                while (i105 < size5) {
                    Object obj16 = arrayList4.get(i105);
                    i105 -= -1;
                    g72.m mVarB38 = ((g72.n) obj16).B38();
                    if (mVarB38 != null) {
                        arrayList6.add(mVarB38);
                    }
                }
                int size6 = arrayList6.size();
                int i106 = 0;
                while (i106 < size6) {
                    Object obj17 = arrayList6.get(i106);
                    i106++;
                    g59.b1 b1Var3 = g59.b1.B;
                    g59.b1.C("file input: withheld a picked URI from the page", new g59.b2[]{g04.b.BC("caller", mVar2), g04.b.BC("reason", g04.b.B1((g72.m) obj17))}, "Log");
                }
                ValueCallback valueCallback = (ValueCallback) c6Var6.getValue();
                if (valueCallback == null || listDJ.isEmpty()) {
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                    c6Var6.setValue(null);
                } else {
                    c6Var8.setValue(p90.b9.BF(b8Var3, null, 0, new px(listDJ, valueCallback, c6Var7, c6Var6), 3));
                }
                return b2Var;
            default:
                pt ptVar = (pt) obj8;
                k56.dh dhVar = (k56.dh) obj7;
                k51.l4 l4Var = (k51.l4) obj6;
                h9.c6 c6Var9 = (h9.c6) obj3;
                byte b44 = 15;
                k07.dn dnVar = new k07.dn((l04.b6) obj5, (k59.fq) obj2, (h9.c6) obj4, b44);
                byte b56 = 21;
                if (ptVar != null) {
                    k59.bk bkVar = new k59.bk(dnVar, c6Var9, b44);
                    c37.c cVar2 = ptVar.C;
                    cVar2.B = bkVar;
                    btVar = new j93.bt(cVar2, bkVar, b56);
                }
                j93.bt btVar2 = null;
                if (dhVar != null) {
                    c37.c cVar3 = dhVar.K;
                    cVar3.B = dnVar;
                    btVar2 = new j93.bt(cVar3, dnVar, b56);
                }
                j93.bt btVar3 = null;
                if (l4Var != null) {
                    l4Var.H = dnVar;
                    btVar3 = new j93.bt(l4Var, dnVar, (byte) 16);
                }
                return new b00.s((Object) btVar, (Object) btVar2, (Object) btVar3, (byte) 14);
        }
    }
}
