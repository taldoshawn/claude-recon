package k67;

import d54.ss;
import f16.rj;
import j84.r4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import l09.h8;
import l09.j3;
import l19.b45;
import l19.b49;
import l19.kk;
import l19.lb;
import l19.mw;
import l19.pq;
import l19.q5;
import l19.q6;
import l19.sc;
import l19.tk;
import l19.vs;
import l19.vx;
import l19.x4;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ck implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public /* synthetic */ ck(p0.b0 b0Var, p69.b bVar, p0.x xVar, o6.r rVar, o6.d dVar) {
        this.CF = (byte) 9;
        this.CG = b0Var;
        this.CJ = bVar;
        this.CH = xVar;
        this.CK = rVar;
        this.CL = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x033a  */
    @Override // p69.b
    public final Object invoke() {
        b13.c4 c4Var;
        String strV;
        boolean z;
        String str;
        String str2;
        String str3;
        switch (this.CF) {
            case 0:
                m3.cf cfVar = (m3.cf) this.CG;
                Object obj = this.CH;
                p69.b bVar = (p69.b) this.CJ;
                p69.b bVar2 = (p69.b) this.CK;
                p69.b bVar3 = (p69.b) this.CL;
                Object obj2 = cfVar.B;
                if (obj2 != null && !p70.q.H(obj, obj2) && !((Boolean) bVar.invoke()).booleanValue() && p70.q.H(bVar2.invoke(), obj2)) {
                    bVar3.invoke();
                }
                cfVar.B = obj;
                return p51.b2.B;
            case 1:
                q20.k kVar = (q20.k) this.CG;
                String str4 = (String) this.CH;
                String str5 = (String) this.CJ;
                Long l = (Long) this.CK;
                p69.g gVar = (p69.g) this.CL;
                g31.j jVar = g31.j.CG;
                try {
                    q20.bq bqVar = new q20.bq();
                    bqVar.J(str4);
                    f93.h.B7(bqVar, "fetched/file");
                    q20.bx bxVarJ = kVar.B(new q20.br(bqVar)).J();
                    if (!bxVarJ.K5) {
                        c48.m mVar = g31.l.B;
                        if (mVar != null && mVar.H(jVar)) {
                            mVar.J(jVar, "FileProxy", "Proxy fetch: HTTP " + bxVarJ.CJ);
                        }
                        bxVarJ.close();
                        gVar.invoke(new k84.db(bxVarJ.CJ));
                        int i = bxVarJ.CJ;
                        Integer numValueOf = Integer.valueOf(i);
                        if (400 > i || i >= 600) {
                            numValueOf = null;
                        }
                        return k84.bk.N(numValueOf != null ? numValueOf.intValue() : 502);
                    }
                    long jB = bxVarJ.CM.B();
                    if (jB <= l.longValue()) {
                        gVar.invoke(k84.d8.CH);
                        k84.dg dgVar = new k84.dg(bxVarJ.CM.GR(), l, new k21.bp(gVar, (byte) 7), new r4(gVar, (byte) 11));
                        Map mapSingletonMap = Collections.singletonMap("Access-Control-Allow-Origin", "*");
                        mapSingletonMap.getClass();
                        return new k85.q(str5, dgVar, 0, mapSingletonMap, null, 20);
                    }
                    c48.m mVar2 = g31.l.B;
                    if (mVar2 != null && mVar2.H(jVar)) {
                        mVar2.J(jVar, "FileProxy", "Proxy fetch: Content-Length " + jB + " > cap " + l);
                    }
                    bxVarJ.close();
                    gVar.invoke(k84.d9.CH);
                    return k84.bk.N(413);
                } catch (Exception e) {
                    g31.c cVar = g31.c.CG;
                    c48.m mVar3 = g31.l.B;
                    if (mVar3 != null && mVar3.H(cVar)) {
                        ss.X(e, "Proxy fetch threw: ", mVar3, cVar, "FileProxy");
                    }
                    gVar.invoke(new k84.d7(e));
                    return k84.bk.N(500);
                }
            case 2:
                p70.b7 b7Var = (p70.b7) this.CG;
                p90.b8 b8Var = (p90.b8) this.CH;
                k84.cp cpVar = (k84.cp) this.CJ;
                k85.m mVar4 = (k85.m) this.CK;
                h9.c6 c6Var = (h9.c6) this.CL;
                p90.c7 c7Var = (p90.c7) b7Var.CF;
                if (c7Var == null || !c7Var.F()) {
                    b7Var.CF = p90.b9.BF(b8Var, null, 0, new k51.f8((Object) cpVar, (Object) mVar4, (Object) c6Var, (byte) 16), 3);
                }
                return p51.b2.B;
            case 3:
                p69.k kVar2 = (p69.k) this.CG;
                j4.x xVar = (j4.x) this.CH;
                j4.x xVar2 = (j4.x) this.CJ;
                k88.d5 d5Var = (k88.d5) this.CK;
                h9.c6 c6Var2 = (h9.c6) this.CL;
                xVar.getClass();
                kVar2.invoke(j4.z.G(xVar).D, p52.b2.DZ(xVar2), d5Var != null ? new k88.d5(((Boolean) c6Var2.getValue()).booleanValue()) : k88.d4.CH);
                return p51.b2.B;
            case 4:
                l02.b6[] b6VarArr = (l02.b6[]) this.CG;
                l02.c3 c3Var = (l02.c3) this.CH;
                k1.b2 b2Var = (k1.b2) this.CJ;
                h9.cj cjVar = ((l02.b7) this.CK).B;
                l02.bk bkVar = (l02.bk) this.CL;
                p51.b2 b2Var2 = p51.b2.B;
                l02.b6 b6Var = b6VarArr[0];
                if (b6Var != null && b6Var.B != c3Var) {
                    l02.b6 b6Var2 = new l02.b6(c3Var, b2Var, new l02.bb(bkVar, (byte) 0));
                    if (((l02.b6) cjVar.getValue()) == b6Var) {
                        cjVar.setValue(b6Var2);
                    }
                    b6VarArr[0] = b6Var2;
                }
                return b2Var2;
            case 5:
                String[] strArr = (String[]) this.CG;
                String str6 = (String) this.CH;
                p70.b2 b2Var3 = (p70.b2) this.CJ;
                p70.b2 b2Var4 = (p70.b2) this.CK;
                l02.cz czVar = (l02.cz) this.CL;
                strArr[0] = str6;
                b2Var3.CF = false;
                b2Var4.CF = false;
                czVar.G = null;
                czVar.P.setValue(str6);
                return p51.b2.B;
            case 6:
                l19.ct ctVar = (l19.ct) this.CG;
                l11.f fVar = (l11.f) this.CH;
                l09.cx cxVar = (l09.cx) this.CJ;
                com.anthropic.voice.internal.conversation.f fVar2 = (com.anthropic.voice.internal.conversation.f) this.CK;
                l19.gj gjVar = (l19.gj) this.CL;
                synchronized (ctVar) {
                    c4Var = ctVar.JX;
                }
                return p90.b9.BF(((l11.k) fVar).B0, null, 0, new k51.f8((Object) c4Var, (Object) cxVar, (Object) fVar2, (byte) 29), 3).BM(new l17.bg(gjVar, (byte) 8));
            case 7:
                l19.c7 c7Var2 = (l19.c7) this.CG;
                l20.g5 g5Var = (l20.g5) this.CH;
                lb lbVar = (lb) this.CJ;
                j20.bs bsVar = (j20.bs) this.CK;
                l20.f2 f2Var = (l20.f2) this.CL;
                String str7 = c7Var2.JX;
                String str8 = c7Var2.JZ;
                String str9 = c7Var2.K0;
                l20.dh dhVar = c7Var2.K1;
                String str10 = c7Var2.K2;
                l14.g gVar2 = c7Var2.K3;
                boolean z8 = c7Var2.K4;
                String str11 = c7Var2.K5;
                b49 b49Var = c7Var2.K6;
                Boolean bool = c7Var2.K7;
                String str12 = c7Var2.K8;
                float f = c7Var2.K9;
                Boolean bool2 = c7Var2.KB;
                Set set = c7Var2.KC;
                int i24 = c7Var2.KD;
                if (p70.q.H(g5Var, l20.g1.CH)) {
                    lbVar.getClass();
                }
                List list = c7Var2.KF;
                q14.w wVar = (q14.w) bsVar.CH;
                l28.n nVar = (l28.n) bsVar.CK;
                p69.g gVar3 = (p69.g) ((k73.j) bsVar.K1).invoke();
                e58.b0 b0Var = (e58.b0) ((d44.h) bsVar.K2).invoke();
                l20.ff ffVar = (l20.ff) ((l19.b6) bsVar.K3).invoke();
                x4 x4VarD = ((b45) bsVar.K5).D();
                kk kkVar = new kk();
                kkVar.CJ = x4VarD;
                l20.db dbVar = new l20.db(wVar, nVar, b0Var, ffVar, kkVar, gVar3);
                l33.b1 f1Var = dbVar;
                if (f2Var != null) {
                    f1Var = new l20.f1(dbVar, f2Var);
                }
                Set set2 = p52.bc_.CF;
                String str13 = (String) bsVar.CJ;
                l19.d dVar = (l19.d) bsVar.JX;
                l20.g0 g0Var = l20.g0.WEBRTC_MEDIA;
                String str14 = set.contains(g0Var) ? "ws/voice/webrtc/organizations/" : "ws/voice/organizations/";
                String str15 = (String) bsVar.CG;
                if (dVar == null || !(dVar instanceof q5)) {
                    strV = j7.b.V(str14, l33.b0.B(str13), "/chat_conversations/", l33.b0.B(str7));
                } else {
                    p79.v vVar = q6.B;
                    strV = ss.N("ws/voice/webrtc/organizations/", l33.b0.B(str13), "/agent_chat");
                }
                f88.fb fbVar = new f88.fb(e8.l.B8(str15, strV));
                fbVar.B("input_encoding", "opus");
                fbVar.B("input_sample_rate", String.valueOf(gVar2.B));
                fbVar.B("input_channels", String.valueOf(gVar2.C));
                fbVar.B("timezone", (String) ((l19.d5) bsVar.CL).invoke());
                fbVar.B("tts_speed", String.valueOf(f));
                fbVar.B("output_format", "opus_48000_32");
                if (str8 != null) {
                    fbVar.B("model", str8);
                }
                if (str9 != null) {
                    fbVar.B("project_uuid", str9);
                }
                p53.d dVarP = p52.v.P();
                String strZX = dhVar.ZX();
                if (strZX != null) {
                    rj.G("effort", strZX, dVarP);
                }
                String strZF = dhVar.ZF();
                if (strZF != null) {
                    rj.G("thinking_mode", strZF, dVarP);
                }
                if (!(dhVar instanceof l20.dg)) {
                    rj.G("thinking_explicit", "true", dVarP);
                }
                ListIterator listIterator = p52.v.J(dVarP).listIterator(0);
                while (true) {
                    p53.c cVar2 = (p53.c) listIterator;
                    if (!cVar2.hasNext()) {
                        if (str10 != null) {
                            fbVar.B("voice", str10);
                        }
                        if (str12 != null) {
                            fbVar.B("language", str12);
                        }
                        String str16 = (String) bsVar.K0;
                        if (str16 != null) {
                            fbVar.B("display_language", str16);
                        }
                        if (f2Var != null) {
                            fbVar.B("profile", "closed");
                            if (!f2Var.B.isEmpty()) {
                                fbVar.B("languages", p52.b2.C9(f2Var.B, ",", null, null, null, 62));
                            }
                        }
                        if (((mw) bsVar.CM).B()) {
                            fbVar.B("server_interrupt_enabled", "True");
                        }
                        if (set.contains(g0Var)) {
                            z = list.size() >= 2;
                        }
                        if (z) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list) {
                                String str17 = ((l09.fq) obj3).B;
                                String str18 = str8;
                                if (str8 == null) {
                                    str18 = null;
                                }
                                if (p70.q.H(str17, str18)) {
                                    arrayList.add(obj3);
                                } else {
                                    arrayList2.add(obj3);
                                }
                            }
                            ArrayList arrayListCZ = p52.b2.CZ(arrayList, arrayList2);
                            ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayListCZ, 10));
                            int size = arrayListCZ.size();
                            int i39 = 0;
                            while (i39 < size) {
                                Object obj4 = arrayListCZ.get(i39);
                                i39++;
                                l09.fq fqVar = (l09.fq) obj4;
                                String str19 = fqVar.B;
                                String str20 = fqVar.C;
                                if (str20 == null) {
                                    str20 = "";
                                }
                                String str21 = fqVar.D;
                                if (str21 == null) {
                                    str21 = "";
                                }
                                arrayList3.add(d98.fq.L(str19, ":", str20, ":", str21));
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int size2 = arrayList3.size();
                            int i100 = 0;
                            int length = -1;
                            while (i100 < size2) {
                                Object obj5 = arrayList3.get(i100);
                                i100++;
                                length += p79.b5.BT((String) obj5).length + 1;
                                if (length <= 4096) {
                                    arrayList4.add(obj5);
                                } else {
                                    fbVar.B("model_choices", p52.b2.C9(arrayList4, ",", null, null, null, 62));
                                }
                            }
                            fbVar.B("model_choices", p52.b2.C9(arrayList4, ",", null, null, null, 62));
                        }
                        Set setB9 = set;
                        if (z) {
                            setB9 = p52.bs.B9(p52.bs.B9(set, l20.g0.MODEL_SWITCH), l20.g0.MODEL_SELECT);
                        }
                        Set set3 = setB9;
                        ArrayList arrayList5 = new ArrayList(p52.b3.B5(set3, 10));
                        Iterator it = set3.iterator();
                        while (it.hasNext()) {
                            arrayList5.add(((l20.g0) it.next()).CF);
                        }
                        Set set4 = set2;
                        if (dVar != null) {
                            set4 = dVar instanceof q5 ? ((q5) dVar).C : ((l19.c) dVar).C;
                        }
                        ArrayList arrayListCZ2 = p52.b2.CZ(arrayList5, set4);
                        LinkedHashSet linkedHashSet = (LinkedHashSet) bsVar.JZ;
                        if (!set.contains(g0Var)) {
                            linkedHashSet = null;
                        }
                        if (linkedHashSet != null) {
                            set2 = linkedHashSet;
                        }
                        ArrayList arrayListCZ3 = p52.b2.CZ(arrayListCZ2, set2);
                        if (!arrayListCZ3.isEmpty()) {
                            fbVar.B("capabilities", p52.b2.C9(p52.b2.DC(p52.b2.BS(arrayListCZ3)), ",", null, null, null, 62));
                        }
                        if (dVar != null) {
                            fbVar.B("agent_path", dVar.B());
                            q5 q5Var = dVar instanceof q5 ? (q5) dVar : null;
                            if (q5Var != null && (str3 = q5Var.F) != null) {
                                fbVar.B("agent_subject", str3);
                            }
                        }
                        p51.k kVar3 = (p51.k) bsVar.K4;
                        if (kVar3 != null) {
                            long jLongValue = ((Number) kVar3.CF).longValue();
                            String str22 = (String) kVar3.CG;
                            fbVar.B("call_ends_at_ms", String.valueOf(jLongValue));
                            if (str22 != null) {
                                if (!q6.B.H(str22)) {
                                    str22 = null;
                                }
                                if (str22 != null) {
                                    fbVar.B("call_ends_for", str22);
                                }
                            }
                        }
                        fbVar.B("output_mode", tk.C(i24));
                        if (z8) {
                            fbVar.B("is_temporary", "True");
                        }
                        if (str11 != null) {
                            fbVar.B("chat_memory_mode", str11);
                        }
                        if (b49Var != null) {
                            int i101 = b49Var.JX;
                            if (i101 == 1) {
                                str = "auto";
                            } else if (i101 == 2) {
                                str = "manual";
                            } else {
                                if (i101 != 3) {
                                    throw null;
                                }
                                str = "none";
                            }
                            fbVar.B("permission_mode_shown", str);
                            int i102 = b49Var.JZ;
                            if (i102 != 0) {
                                if (i102 == 1) {
                                    str2 = "auto";
                                } else {
                                    if (i102 != 2) {
                                        throw null;
                                    }
                                    str2 = "manual";
                                }
                                fbVar.B("permission_mode_picked", str2);
                            }
                        }
                        if (bool != null) {
                            fbVar.B("no_target_device", String.valueOf(bool.booleanValue()));
                        }
                        if (bool2 != null) {
                            fbVar.B("client_aec", String.valueOf(bool2.booleanValue()));
                        }
                        fbVar.B("connect_reason", g5Var.JR());
                        dbVar.K = ((pq) bsVar.CF).G(fbVar.toString(), (Map) ((d72.d1) bsVar.CN).invoke(), f1Var, (d44.w) ((k73.j) bsVar.CP).invoke());
                        return dbVar;
                    }
                    p51.k kVar4 = (p51.k) cVar2.next();
                    fbVar.B((String) kVar4.CF, (String) kVar4.CG);
                }
                break;
            case 8:
                vx vxVar = (vx) this.CG;
                HashSet hashSet = (HashSet) this.CH;
                String str23 = (String) this.CJ;
                List list2 = (List) this.CK;
                List list3 = (List) this.CL;
                LinkedHashSet linkedHashSet2 = vxVar.R;
                k63.cl clVar = vxVar.G;
                LinkedHashMap linkedHashMap = vxVar.T;
                if (linkedHashSet2.addAll(hashSet)) {
                    l09.b1 b1Var = new l09.b1(hashSet);
                    clVar.DD(b1Var);
                    vxVar.D.invoke(b1Var);
                }
                if (!linkedHashMap.containsKey(new sc(str23))) {
                    LinkedHashSet linkedHashSet3 = vxVar.R;
                    q14.b4 b4Var = (q14.b4) p52.b2.C3(list2);
                    if (b4Var != null) {
                        String strD = vx.D(b4Var, "id");
                        if (strD == null) {
                            strD = null;
                        }
                        if (p52.b2.BQ(linkedHashSet3, strD)) {
                            b4Var = null;
                        }
                        if (b4Var != null) {
                            Object obj6 = b4Var.get("input");
                            String strD2 = vx.D(obj6 instanceof q14.b4 ? (q14.b4) obj6 : null, "_deferred_result_for");
                            if (strD2 == null) {
                                strD2 = null;
                            }
                            if (p52.b2.BQ(linkedHashSet3, strD2)) {
                                ArrayList arrayList6 = new ArrayList(p52.b3.B5(list2, 10));
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    Object obj7 = ((q14.b4) it2.next()).get("type");
                                    q14.b9 b9Var = obj7 instanceof q14.b9 ? (q14.b9) obj7 : null;
                                    String strJ = null;
                                    if (b9Var != null) {
                                        strJ = q14.p.J(b9Var);
                                    }
                                    arrayList6.add(strJ);
                                }
                                if (arrayList6.equals(p52.v.T("tool_use", "tool_result"))) {
                                    List listDT = p52.b2.DT((ArrayList) clVar.CG);
                                    if (listDT.isEmpty()) {
                                        linkedHashMap.put(new sc(str23), new vs(z7.d.R("outside-", linkedHashMap.size() + 1), true));
                                    } else {
                                        Iterator it3 = listDT.iterator();
                                        do {
                                            if (!it3.hasNext()) {
                                                linkedHashMap.put(new sc(str23), new vs(z7.d.R("outside-", linkedHashMap.size() + 1), true));
                                            }
                                        } while (!p70.q.H(((h8) it3.next()).C, str23));
                                    }
                                }
                            }
                        }
                    }
                }
                vs vsVar = (vs) linkedHashMap.get(new sc(str23));
                if (vsVar != null) {
                    vsVar.F = true;
                    vsVar.D = false;
                    vx.H(vxVar, vsVar.B, str23, list3, j3.CG, true, null, vsVar.C, null, 160);
                }
                return p51.b2.B;
            case 9:
                ((p0.b0) this.CG).G((p69.b) this.CJ, (p0.x) this.CH, (o6.r) this.CK, (o6.d) this.CL);
                return p51.b2.B;
            default:
                ((p0.b3) this.CG).V((p69.b) this.CJ, (p0.b8) this.CH, (o6.r) this.CK, (o6.d) this.CL);
                return p51.b2.B;
        }
    }

    public /* synthetic */ ck(p0.b3 b3Var, p69.b bVar, p0.b8 b8Var, String str, o6.r rVar, o6.d dVar) {
        this.CF = (byte) 10;
        this.CG = b3Var;
        this.CJ = bVar;
        this.CH = b8Var;
        this.CK = rVar;
        this.CL = dVar;
    }

    public /* synthetic */ ck(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
    }
}
