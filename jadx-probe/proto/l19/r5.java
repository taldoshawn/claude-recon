package l19;

import com.anthropic.voice.internal.support.SilentException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public final class r5 implements wv {
    public final k57.b B;
    public Integer B0;
    public int B1;
    public boolean B2;
    public volatile r2 B3;
    public boolean B4;
    public r1 B5;
    public b10.l B6;
    public int B7;
    public volatile int B8;
    public final LinkedHashSet B9;
    public final HashMap BB;
    public final HashSet BC;
    public final q14.w C;
    public final l28.q D;
    public final dq F;
    public final k8 G;
    public final p90.b8 H;
    public final p69.g J;
    public final k73.gn K;
    public final vx L;
    public final c42.w M = l28.bb.C(null);
    public final c42.w N;
    public final c42.w P;
    public final c42.w Q;
    public volatile r1 R;
    public boolean S;
    public volatile boolean T;
    public volatile p51.k V;
    public volatile boolean W;
    public l20.f7 X;
    public int Z;
    public static final /* synthetic */ p77.h[] BF = {new p70.t(r5.class, "caption", "getCaption()Ljava/lang/String;", 0), new p70.t(r5.class, "hasResponse", "getHasResponse()Z", 0), new p70.t(r5.class, "chatCompletionFinished", "getChatCompletionFinished()Z", 0), new p70.t(r5.class, "lastMessageId", "getLastMessageId-NoMtF_8()Ljava/lang/String;", 0)};
    public static final f1 BD = new f1();
    public static final Set BG = p52.t.D9(new String[]{"web_search", "drive_search"});

    public r5(k57.b bVar, q14.w wVar, l28.q qVar, dq dqVar, k8 k8Var, p90.b8 b8Var, p69.g gVar, k73.gn gnVar) {
        this.B = bVar;
        this.C = wVar;
        this.D = qVar;
        this.F = dqVar;
        this.G = k8Var;
        this.H = b8Var;
        this.J = gVar;
        this.K = gnVar;
        this.L = new vx(wVar, bVar, new l17.bg(this, (byte) 27));
        Boolean bool = Boolean.FALSE;
        this.N = l28.bb.C(bool);
        this.P = l28.bb.C(bool);
        this.Q = l28.bb.C(null);
        this.B1 = -1;
        this.B3 = r2.CF;
        this.B9 = new LinkedHashSet();
        this.BB = new HashMap();
        this.BC = new HashSet();
    }

    public static Object W(p69.b bVar) {
        Object lVar;
        try {
            lVar = bVar.invoke();
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        Throwable thB = p51.m.B(lVar);
        if (thB == null) {
            return lVar;
        }
        SilentException.C(new SilentException("voice: a message could not be taken into the call's replies: ".concat(j77.z.B0(thB))), 0, 3);
        return null;
    }

    public final Object B0(p58.f fVar) {
        Object objBX = p90.b9.BX(this.D.B(), new r3(this, (byte) 1), fVar);
        return objBX == p59.b.CF ? objBX : p51.b2.B;
    }

    public final Object B1(String str, g51.l lVar) {
        Object objBX = p90.b9.BX(this.D.B(), new k87.bl(this, str, (byte) 14), lVar);
        return objBX == p59.b.CF ? objBX : p51.b2.B;
    }

    public final Object C(i79.z zVar, px pxVar) {
        k8 k8Var = this.G;
        Object obj = pxVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (pxVar.CH) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                synchronized (k8Var) {
                    k8Var.JX++;
                }
                pxVar.CH = true;
                if (zVar.invoke(pxVar) == bVar) {
                    return bVar;
                }
            }
            synchronized (k8Var) {
                k8Var.JX--;
            }
            return p51.b2.B;
        } catch (Throwable th) {
            synchronized (k8Var) {
                k8Var.JX--;
                throw th;
            }
        }
    }

    public final void D() {
        Z(null);
        this.J.invoke(new l09.b9(null));
    }

    public final bc4 F(l20.br brVar) {
        try {
            return brVar.B38(this.C);
        } catch (Exception e) {
            SilentException.C(new SilentException("Voice call: failed to parse a voice SSE event: ".concat(j77.z.B0(e))), 0, 3);
            return null;
        } catch (StackOverflowError unused) {
            SilentException.C(new SilentException("Voice call: failed to parse a voice SSE event: StackOverflowError"), 0, 3);
            return null;
        }
    }

    public final void G() {
        vx vxVar = this.L;
        vxVar.V = p52.bb.CF;
        p90.b9.BF(this.H, this.D.B(), 0, new df(true, this, (p69.b) new d5(vxVar, (byte) 25)), 2);
    }

    public final String H() {
        c42.w wVar = this.Q;
        p77.h hVar = BF[3];
        p93.d1 d1Var = l28.bb.B;
        sc scVar = (sc) wVar.CF;
        if (scVar != null) {
            return scVar.B;
        }
        return null;
    }

    public final void J() {
        this.V = null;
        k8 k8Var = this.G;
        synchronized (k8Var) {
            try {
                k7 k7Var = k8Var.CK;
                if (k7Var != null) {
                    k7Var.H = true;
                }
                if (k7Var != null && k7Var.F && k7Var != null) {
                    if (d2.fn.X(k7Var.G) == 0) {
                        k7Var.G = 3;
                    } else if (k7Var.G != 3) {
                        k8Var.CK = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.Z++;
        this.J.invoke(l09.bl.CH);
        this.B2 = false;
        this.B3 = r2.CF;
        this.R = this.L.G();
        this.S = false;
        this.X = null;
        p90.b9.BF(this.H, null, 0, new j7((Object) this, (byte) 4), 3);
        this.T = false;
        this.W = false;
    }

    public final void K(String str, bc4 bc4Var) {
        String str2;
        String str3;
        k7 k7Var;
        String str4;
        k7 k7Var2;
        if (p70.q.H(str, "message_start")) {
            bc2 bc2Var = bc4Var instanceof bc2 ? (bc2) bc4Var : null;
            if (bc2Var == null || (str4 = bc2Var.G) == null) {
                str4 = null;
            }
            if (str4 != null) {
                k8 k8Var = this.G;
                synchronized (k8Var) {
                    k7 k7Var3 = k8Var.CK;
                    if (k7Var3 != null && !k7Var3.D.contains(new sc(str4)) && (k7Var2 = k8Var.CK) != null) {
                        if (d2.fn.X(k7Var2.G) == 0) {
                            k7Var2.G = 2;
                        } else if (k7Var2.G != 2) {
                            k8Var.CK = null;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (p70.q.H(str, "content_block_start")) {
            bb6 bb6Var = !(bc4Var instanceof bb6) ? null : (bb6) bc4Var;
            if (bb6Var != null) {
                bb4 bb4Var = bb6Var.D;
                if (!p70.q.H(bb4Var.B, "tool_use") || (str2 = bb4Var.D) == null || !this.F.CF.J(str2) || (str3 = bb4Var.F) == null) {
                    return;
                }
                k8 k8Var2 = this.G;
                synchronized (k8Var2) {
                    if (k8Var2.CP.contains(new b36(str3))) {
                        return;
                    }
                    k8Var2.CL.add(new b36(str3));
                    if (!k8Var2.CM.containsKey(new b36(str3)) && (k7Var = k8Var2.CK) != null) {
                        HashMap map = k8Var2.CM;
                        b36 b36Var = new b36(str3);
                        long jLongValue = ((Number) k8Var2.CJ.invoke()).longValue();
                        l09.f3 f3Var = k7Var.B;
                        p80.h hVar = p80.j.CG;
                        map.put(b36Var, new b17(f3Var, p80.l.X(jLongValue - k7Var.C, p80.m.MILLISECONDS), k7Var.G, k7Var.H));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    public final void L(String str, bc4 bc4Var) {
        p51.k kVar;
        String str2;
        xq xqVar;
        p69.g gVar;
        boolean z;
        HashMap map = this.BB;
        if (p70.q.H(str, "message_start")) {
            for (String str3 : this.BC) {
                if (!p70.q.H(str3, null) && (gVar = (xqVar = this.F.CH).F) != null) {
                    synchronized (xqVar.G) {
                        if (!xqVar.P && xqVar.J.add(str3)) {
                            z = xqVar.K.contains(str3) ? false : true;
                        }
                    }
                    if (z) {
                        gVar.invoke(l20.ft.B(5, str3));
                    }
                }
            }
            this.BB.clear();
            this.BC.clear();
        }
        if (bc4Var instanceof bb6) {
            bb6 bb6Var = (bb6) bc4Var;
            kVar = new p51.k(bb6Var.C, Boolean.valueOf(bb6Var.D.G));
            String str4 = bb6Var.D.C;
            if (str4 != null) {
                map.put(bb6Var.C, str4);
            }
        } else {
            if (!(bc4Var instanceof bb5)) {
                return;
            }
            bb5 bb5Var = (bb5) bc4Var;
            kVar = new p51.k(bb5Var.C, Boolean.valueOf(bb5Var.F));
        }
        Integer num = (Integer) kVar.CF;
        if (!((Boolean) kVar.CG).booleanValue() || (str2 = (String) map.get(num)) == null) {
            return;
        }
        this.BC.add(str2);
    }

    public final void M(l20.b9 b9Var) {
        p69.b bVar = (p69.b) W(new dc((Object) this, (Object) b9Var, (Object) F(b9Var.C), (byte) 9));
        if (bVar != null) {
            p90.b9.BF(this.H, this.D.B(), 0, new df(false, this, bVar), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    public final Object N(l20.bp bpVar, p58.f fVar) {
        p69.b bVar;
        boolean z;
        k57.b bVar2;
        List list = bpVar.D;
        vx vxVar = this.L;
        byte b = 1;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (f1.D((q14.b4) it.next())) {
                    vxVar.L = true;
                    break;
                }
            }
        }
        String str = bpVar.C;
        boolean zH = p70.q.H(str, "human");
        l28.q qVar = this.D;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 10;
        byte b56 = 2;
        if (zH) {
            String str2 = bpVar.B;
            vr vrVar = vxVar.H;
            if (vrVar != null && vrVar.G && !vrVar.F.contains(new sc(str2))) {
                vxVar.F(false);
            }
            List list2 = bpVar.F;
            List list3 = p52.b9.CF;
            if (list2 == null) {
                list2 = list3;
            }
            List list4 = bpVar.G;
            if (list4 != null) {
                list3 = list4;
            }
            if (list2.isEmpty()) {
                z = list3.isEmpty() ? false : true;
            }
            k79.h hVar = null;
            if (z) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (bd6.B5((q14.b4) obj, 100)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(bd6.BS((q14.b4) obj2));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list3) {
                    if (bd6.B5((q14.b4) obj3, 100)) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                int size2 = arrayList3.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj4 = arrayList3.get(i24);
                    i24++;
                    arrayList4.add(bd6.BS((q14.b4) obj4));
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList2.size();
                int i39 = 0;
                while (true) {
                    bVar2 = this.B;
                    if (i39 >= size3) {
                        break;
                    }
                    Object obj5 = arrayList2.get(i39);
                    i39++;
                    c84.cq cqVar = (c84.cq) bVar2.B7("file", new k79.b(bVar2, (q14.b4) obj5, b));
                    if (cqVar != null) {
                        arrayList5.add(cqVar);
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                int size4 = arrayList4.size();
                int i100 = 0;
                while (i100 < size4) {
                    Object obj6 = arrayList4.get(i100);
                    i100++;
                    c84.g6 g6Var = (c84.g6) bVar2.B7("attachment", new k79.b(bVar2, (q14.b4) obj6, b56));
                    if (g6Var != null) {
                        arrayList6.add(g6Var);
                    }
                }
                hVar = new k79.h(arrayList5, arrayList6);
            }
            Object objBX = p90.b9.BX(qVar.B(), new dh(bpVar, this, z, hVar), fVar);
            p59.b bVar3 = p59.b.CF;
            if (objBX != bVar3) {
                objBX = b2Var;
            }
            if (objBX == bVar3) {
                return objBX;
            }
        } else if (p70.q.H(str, "assistant") && (bVar = (p69.b) W(new kn(this, bpVar, b44))) != null) {
            p90.b9.BF(this.H, qVar.B(), 0, new df(false, this, bVar), 2);
        }
        return b2Var;
    }

    public final void P(boolean z) {
        this.V = null;
        this.G.H3(l09.f3.CF, H(), z);
    }

    public final void Q() {
        k8 k8Var = this.G;
        synchronized (k8Var) {
            k7 k7Var = k8Var.CK;
            if (k7Var != null) {
                k7Var.F = true;
            }
        }
    }

    public final void R(boolean z) {
        int iOrdinal = this.B3.ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            X(z);
            return;
        }
        if (!z) {
            D();
        }
        this.T = false;
        this.W = false;
        this.B4 = true;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0250  */
    /* JADX WARN: Code duplicated, block: B:230:0x034a  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    public final Object S(l20.bq bqVar, k51.h1 h1Var) throws Exception {
        xq xqVar;
        p69.g gVar;
        boolean z;
        boolean z8;
        r2 r2Var;
        p70.b2 b2Var;
        p70.b7 b7Var;
        p70.b2 b2Var2;
        p70.b2 b2Var3;
        l20.fw fwVar;
        xq xqVar2;
        p69.g gVar2;
        boolean z10;
        r0 r0VarG;
        String str;
        String str2;
        String str3;
        xq xqVar3;
        p69.g gVar3;
        boolean z11;
        r2 r2Var2 = r2.CG;
        r2 r2Var3 = r2.CF;
        p51.b2 b2Var4 = p51.b2.B;
        Object obj = h1Var.CG;
        p59.b bVar = p59.b.CF;
        try {
            try {
                if (!h1Var.CH) {
                    p51.j.F(obj);
                    if (!p70.q.H(bqVar.B.B, "conversation_ready")) {
                        c42.w wVar = this.N;
                        p77.h hVar = BF[1];
                        Boolean bool = Boolean.TRUE;
                        p93.d1 d1Var = l28.bb.B;
                        wVar.K(bool);
                        l20.br brVar = bqVar.B;
                        bc4 bc4VarF = F(brVar);
                        if (bc4VarF == null) {
                            bc4VarF = null;
                            if (brVar.C != null) {
                                this.L.B();
                                for (String str4 : this.BC) {
                                    if (!p70.q.H(str4, null) && (gVar3 = (xqVar3 = this.F.CH).F) != null) {
                                        synchronized (xqVar3.G) {
                                            z11 = false;
                                            if (!xqVar3.P && xqVar3.J.add(str4) && !xqVar3.K.contains(str4)) {
                                                z11 = true;
                                            }
                                        }
                                        if (z11) {
                                            gVar3.invoke(l20.ft.B(5, str4));
                                        }
                                    }
                                }
                            }
                        }
                        if (bc4VarF != null) {
                            String str5 = bqVar.B.B;
                            K(str5, bc4VarF);
                            L(str5, bc4VarF);
                            if (p70.q.H(str5, "message_start")) {
                                this.L.C(bc4VarF);
                                bc2 bc2Var = bc4VarF instanceof bc2 ? (bc2) bc4VarF : null;
                                if (bc2Var == null || (str2 = bc2Var.G) == null) {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    sc scVar = new sc(str2);
                                    if (p79.x.D1(scVar.B)) {
                                        scVar = null;
                                    }
                                    String str6 = scVar != null ? scVar.B : null;
                                    if (str6 != null) {
                                        dq dqVar = this.F;
                                        bc2 bc2Var2 = bc4VarF instanceof bc2 ? (bc2) bc4VarF : null;
                                        if (bc2Var2 == null || (str3 = bc2Var2.F) == null) {
                                            str3 = null;
                                        } else {
                                            if (p79.x.D1(str3)) {
                                                str3 = null;
                                            }
                                            if (str3 == null) {
                                                str3 = null;
                                            }
                                        }
                                        dqVar.BX(str6, str3);
                                    }
                                }
                            }
                            if (p70.q.H(str5, "message_start")) {
                                String strH = H();
                                bc2 bc2Var3 = bc4VarF instanceof bc2 ? (bc2) bc4VarF : null;
                                if (bc2Var3 == null || (str = bc2Var3.G) == null) {
                                    str = null;
                                }
                                if (this.S && strH != null && str != null && !str.equals(strH)) {
                                    this.R = this.L.G();
                                    this.S = false;
                                    this.B3 = r2Var3;
                                    p90.b9.BF(this.H, null, 0, new j7((Object) this, (byte) 4), 3);
                                }
                            }
                            r1 r1VarG = this.R;
                            if (r1VarG == null) {
                                r1VarG = this.L.G();
                                this.R = r1VarG;
                            }
                            ?? r6 = 0;
                            r6 = 0;
                            r6 = 0;
                            r0 r0VarG2 = r1VarG.G(bc4VarF, new m3(1, this.F, null, "", "e2c24321038c", r6, (byte) 2), new k56.f7(this, (byte) 18));
                            vx vxVar = this.L;
                            byte b = 1;
                            if (r0VarG2 == null) {
                                if (vxVar.L || p70.q.H(str5, "content_block_stop")) {
                                    for (String str7 : this.BC) {
                                        if (!p70.q.H(str7, null) && (gVar2 = (xqVar2 = this.F.CH).F) != null) {
                                            synchronized (xqVar2.G) {
                                                z10 = false;
                                                if (!xqVar2.P && xqVar2.J.add(str7) && !xqVar2.K.contains(str7)) {
                                                    z10 = true;
                                                }
                                            }
                                            if (z10) {
                                                gVar2.invoke(l20.ft.B(5, str7));
                                            }
                                        }
                                    }
                                }
                                if (r1VarG.G.isEmpty()) {
                                    vx vxVar2 = this.L;
                                    vr vrVar = vxVar2.H;
                                    vt vtVarJ = null;
                                    if (vrVar != null) {
                                        r1 r1Var = vrVar.C;
                                        if (r1Var == r1VarG) {
                                            r1Var = null;
                                        }
                                        if (r1Var != null && (r0VarG = r1Var.G(bc4VarF, new d50.v(b), new l04.b4((byte) 13))) != null) {
                                            vtVarJ = vxVar2.J(str5, r1Var, r0VarG);
                                        }
                                    }
                                    if (vtVarJ != null) {
                                        p90.b9.BF(this.H, this.D.B(), 0, new df(false, this, (p69.b) new kn(this, vtVarJ, (byte) 9)), 2);
                                    }
                                }
                            } else {
                                vt vtVarJ2 = vxVar.J(str5, r1VarG, r0VarG2);
                                Object objCF = p52.b2.CF(r0VarG2.B);
                                qx qxVar = objCF instanceof qx ? (qx) objCF : null;
                                if (qxVar == null || !(qxVar.C instanceof t) || qxVar.D == null) {
                                    qxVar = null;
                                }
                                if (qxVar != null) {
                                    if (vtVarJ2.B(p52.v.R(r0VarG2.B)) != null) {
                                        vx vxVar3 = this.L;
                                        if (vxVar3.L && !vxVar3.M) {
                                            vxVar3.M = true;
                                            SilentException.C(new SilentException("voice: a tool call's request for a yes is withheld, because a message of the server's went missing ahead of it and its input may lack a piece. Nobody is asked."), 2, 2);
                                        }
                                        if (vxVar3.L) {
                                            qxVar = null;
                                        }
                                    } else {
                                        qxVar = null;
                                    }
                                    if (qxVar != null && ((Boolean) this.K.invoke(qxVar)).booleanValue()) {
                                        this.F.BG(qxVar.B);
                                    }
                                }
                                Object objCF2 = p52.b2.CF(r0VarG2.B);
                                qx qxVar2 = objCF2 instanceof qx ? (qx) objCF2 : null;
                                if (qxVar2 != null) {
                                    if (qxVar2.G || r0VarG2.F) {
                                        qxVar2 = null;
                                    }
                                    if (qxVar2 != null && (fwVar = qxVar2.B) != null) {
                                        r6 = fwVar.C;
                                    }
                                }
                                ?? r7 = r6;
                                if (this.L.L) {
                                    r7 = 0;
                                }
                                for (String str8 : this.BC) {
                                    try {
                                        if (!p70.q.H(str8, r7) && (gVar = (xqVar = this.F.CH).F) != null) {
                                            synchronized (xqVar.G) {
                                                z = false;
                                                if (!xqVar.P && xqVar.J.add(str8) && !xqVar.K.contains(str8)) {
                                                    z = true;
                                                }
                                                try {
                                                } catch (Exception e) {
                                                    e = e;
                                                }
                                            }
                                            if (z) {
                                                gVar.invoke(l20.ft.B(5, str8));
                                            }
                                        }
                                    } catch (Exception e14) {
                                        e = e14;
                                    }
                                }
                                try {
                                    dq dqVar2 = this.F;
                                    List<qz> list = r0VarG2.B;
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    for (qz qzVar : list) {
                                        qw qwVar = qzVar instanceof qw ? (qw) qzVar : null;
                                        String str9 = qwVar != null ? qwVar.B : null;
                                        if (str9 != null) {
                                            linkedHashSet.add(str9);
                                        }
                                    }
                                    xq xqVar4 = dqVar2.CH;
                                    synchronized (xqVar4.G) {
                                        p52.b7.BB(xqVar4.N, linkedHashSet);
                                        if (xqVar4.M.removeAll(linkedHashSet)) {
                                            xqVar4.F();
                                        }
                                    }
                                    boolean z12 = r0VarG2.F;
                                    c42.w wVar2 = this.P;
                                    p77.h[] hVarArr = BF;
                                    p77.h hVar2 = hVarArr[2];
                                    Boolean boolValueOf = Boolean.valueOf(z12);
                                    p93.d1 d1Var2 = l28.bb.B;
                                    wVar2.K(boolValueOf);
                                    if (r0VarG2.F) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                        if (this.S && !str5.equals("message_start")) {
                                            z8 = true;
                                        }
                                    }
                                    this.S = z8;
                                    if (r0VarG2.F) {
                                        r2Var = r2.CH;
                                    } else {
                                        r2Var = r2Var2;
                                        if (!str5.equals("content_block_start")) {
                                            r2Var = this.B3;
                                        }
                                    }
                                    if (this.R == r1VarG) {
                                        this.B3 = r2Var;
                                    }
                                    String str10 = r0VarG2.D;
                                    c42.w wVar3 = this.Q;
                                    p77.h hVar3 = hVarArr[3];
                                    wVar3.K(str10 != null ? new sc(str10) : null);
                                    l20.f7 f7Var = r0VarG2.C;
                                    if (f7Var != null) {
                                        if (f7Var.equals(this.X)) {
                                            f7Var = null;
                                        }
                                        if (f7Var != null) {
                                            this.X = f7Var;
                                            this.F.C4(f7Var);
                                        }
                                    }
                                    b2Var = new p70.b2();
                                    b7Var = new p70.b7();
                                    b7Var.CF = b34.CF;
                                    b2Var2 = new p70.b2();
                                    b2Var3 = new p70.b2();
                                    String str11 = r0VarG2.D;
                                    if (str11 == null && (str11 = vtVarJ2.K) == null) {
                                        str11 = "";
                                    }
                                    List list2 = r0VarG2.B;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : list2) {
                                        if (obj2 instanceof qw) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    int size = arrayList.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj3 = arrayList.get(i);
                                        i++;
                                        String str12 = ((qw) obj3).B;
                                        if (str12 != null) {
                                            arrayList2.add(str12);
                                        }
                                    }
                                    Set setDZ = p52.b2.DZ(arrayList2);
                                    ArrayList arrayList3 = new ArrayList();
                                    int size2 = arrayList.size();
                                    int i24 = 0;
                                    while (i24 < size2) {
                                        try {
                                            Object obj4 = arrayList.get(i24);
                                            i24++;
                                            try {
                                                if (((qw) obj4).C) {
                                                    arrayList3.add(obj4);
                                                }
                                            } catch (Exception e97) {
                                                e = e97;
                                            }
                                        } catch (Exception e100) {
                                            e = e100;
                                        }
                                    }
                                    ArrayList arrayList4 = new ArrayList();
                                    int size3 = arrayList3.size();
                                    int i39 = 0;
                                    while (i39 < size3) {
                                        Object obj5 = arrayList3.get(i39);
                                        i39++;
                                        String str13 = ((qw) obj5).B;
                                        if (str13 != null) {
                                            arrayList4.add(str13);
                                        }
                                    }
                                    Set setDZ2 = p52.b2.DZ(arrayList4);
                                    List list3 = r0VarG2.B;
                                    String str14 = this.L.Q;
                                    String str15 = str14;
                                    if (str14 == null) {
                                        str15 = null;
                                    }
                                    int i100 = this.B8;
                                    p90.b4 b4VarB = this.D.B();
                                    r4 r4Var = new r4(this, r1VarG, list3, r0VarG2, vtVarJ2, str11, str15, i100, b2Var3, setDZ2, b2Var2, b2Var, b7Var, setDZ);
                                    h1Var.CJ = b2Var;
                                    h1Var.CK = b7Var;
                                    h1Var.CL = b2Var2;
                                    h1Var.CM = b2Var3;
                                    h1Var.CH = true;
                                    if (p90.b9.BX(b4VarB, r4Var, h1Var) == bVar) {
                                        return bVar;
                                    }
                                } catch (Exception e101) {
                                    e = e101;
                                }
                            }
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            if (this.B3 == r2Var2) {
                                this.B3 = r2Var3;
                            }
                            this.L.B();
                            SilentException.C(new SilentException("Voice call: a voice SSE event failed: ".concat(j77.z.B0(e))), 0, 3);
                            this.F.BT();
                            return b2Var4;
                        }
                    }
                    return b2Var4;
                }
                b2Var3 = (p70.b2) h1Var.CM;
                b2Var2 = (p70.b2) h1Var.CL;
                b7Var = (p70.b7) h1Var.CK;
                b2Var = (p70.b2) h1Var.CJ;
                p51.j.F(obj);
                this.F.BC(b2Var.CF, (b34) b7Var.CF, b2Var3.CF, b2Var2.CF);
                return b2Var4;
            } catch (Exception e102) {
                e = e102;
            }
        } catch (Exception e103) {
            e = e103;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    public final p51.b2 T(l20.bq bqVar) {
        xq xqVar;
        p69.g gVar;
        boolean z;
        xq xqVar2;
        p69.g gVar2;
        boolean z8;
        p51.b2 b2Var = p51.b2.B;
        l20.br brVar = bqVar.B;
        bc4 bc4VarF = F(brVar);
        if (bc4VarF == null) {
            bc4VarF = null;
            if (brVar.C != null) {
                this.L.B();
                for (String str : this.BC) {
                    if (!p70.q.H(str, null) && (gVar2 = (xqVar2 = this.F.CH).F) != null) {
                        synchronized (xqVar2.G) {
                            if (!xqVar2.P && xqVar2.J.add(str)) {
                                z8 = xqVar2.K.contains(str) ? false : true;
                            }
                        }
                        if (z8) {
                            gVar2.invoke(l20.ft.B(5, str));
                        }
                    }
                }
            }
        }
        if (bc4VarF != null) {
            L(bqVar.B.B, bc4VarF);
            for (String str2 : this.BC) {
                if (!p70.q.H(str2, null) && (gVar = (xqVar = this.F.CH).F) != null) {
                    synchronized (xqVar.G) {
                        if (!xqVar.P && xqVar.J.add(str2)) {
                            z = xqVar.K.contains(str2) ? false : true;
                        }
                    }
                    if (z) {
                        gVar.invoke(l20.ft.B(5, str2));
                    }
                }
            }
            vt vtVar = (vt) W(new dc((Object) this, (Object) bqVar, (Object) bc4VarF, (byte) 8));
            if (vtVar != null) {
                p90.b9.BF(this.H, this.D.B(), 0, new df(false, this, (p69.b) new kn(this, vtVar, (byte) 9)), 2);
            }
        }
        return b2Var;
    }

    public final void V(String str) {
        Z(str);
        this.J.invoke(new l09.b9(str));
    }

    public final void X(boolean z) {
        this.R = null;
        this.S = false;
        this.B3 = r2.CF;
        if (!z) {
            D();
        }
        p90.b9.BF(this.H, null, 0, new j7((Object) this, (byte) 4), 3);
        this.T = false;
        this.W = false;
        this.B4 = true;
    }

    public final void Z(String str) {
        p77.h hVar = BF[0];
        p93.d1 d1Var = l28.bb.B;
        this.M.K(str);
    }
}
