package d71;

import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d98.bb8;
import d98.bg6;
import d98.c54;
import d98.c55;
import d98.d07;
import d98.d08;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kg extends p70.n implements p69.j {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg(Object obj, byte b) {
        super(2, obj, null, "", "d1ecd32be198", 0);
        this.CF = b;
        switch (b) {
            case 13:
                super(2, obj, null, "", "003c3e83fa33", 0);
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                super(2, obj, null, "", "c40240c3487e", 0);
                break;
            case 21:
                super(2, obj, null, "", "878e8284a3a9", 0);
                break;
            case 25:
                super(2, obj, null, "", "cf496ab9ca94", 0);
                break;
            case 26:
                super(2, obj, null, "", "deb0277ac6c1", 0);
                break;
            case 27:
                super(2, obj, null, "", "ef15d57c0d73", 0);
                break;
            case 29:
                super(2, obj, null, "", "53c234091558", 1);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:266:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:336:0x058c  */
    /* JADX WARN: Code duplicated, block: B:339:0x059b  */
    /* JADX WARN: Code duplicated, block: B:341:0x05ab A[LOOP:2: B:337:0x0595->B:341:0x05ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:344:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:346:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:348:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:351:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:358:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:360:0x0608  */
    /* JADX WARN: Code duplicated, block: B:363:0x061e  */
    /* JADX WARN: Code duplicated, block: B:366:0x062f  */
    /* JADX WARN: Code duplicated, block: B:370:0x063e  */
    /* JADX WARN: Code duplicated, block: B:374:0x0650  */
    /* JADX WARN: Code duplicated, block: B:411:0x05ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x05ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x063a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Iterator it;
        int i;
        int iQ5;
        Iterator it2;
        Object next;
        e7.w wVar;
        int i24;
        List<e7.w> list;
        c79.c2 c2Var;
        c79.c2 c2Var2;
        Integer numValueOf;
        int i39;
        c89.w wVar2;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        byte b44 = 0;
        byte b56 = 5;
        byte b78 = 24;
        byte b88 = 1;
        byte b100 = 2;
        switch (b) {
            case 0:
                ((d69.g1) this.receiver).BD(((Boolean) obj).booleanValue(), (d69.gl) obj2);
                return b2Var;
            case 1:
                d69.b0 b0Var = (d69.b0) obj;
                d68.f5 f5Var = (d68.f5) obj2;
                d69.g1 g1Var = (d69.g1) this.receiver;
                Object value = g1Var.K3.getValue();
                if (value != null) {
                    p69.j jVar = g1Var.CM;
                    long j = b0Var.JZ;
                    String str2 = b0Var.JX;
                    Set set = d69.g2.B;
                    int iOrdinal = f5Var.ordinal();
                    if (iOrdinal == 0) {
                        str = "status: \"ended\"";
                    } else if (iOrdinal != 1) {
                        str = iOrdinal != 2 ? "status: \"failed\", why: \"usage_limit\"" : "status: \"failed\", why: \"reply_failed\"";
                    } else {
                        str = "status: \"failed\"";
                    }
                    StringBuilder sb = new StringBuilder("window.postMessage({ __frame_chrome: true, cmd: \"comment_summon_status\", id: ");
                    sb.append(j);
                    sb.append(", uuid: \"");
                    sb.append(str2);
                    jVar.invoke(value, j7.b.W(sb, "\", ", str, " }, location.origin)"));
                }
                return b2Var;
            case 2:
                long jLongValue = ((Number) obj).longValue();
                int iIntValue = ((Number) obj2).intValue();
                d68.hb hbVar = (d68.hb) this.receiver;
                hbVar.getClass();
                hbVar.QH(jLongValue, iIntValue, new d68.gq(hbVar, iIntValue, b44));
                return b2Var;
            case 3:
                ((d68.hb) this.receiver).Q9(((Number) obj2).intValue(), ((Number) obj).longValue());
                return b2Var;
            case 4:
                ((d68.hb) this.receiver).Q3((c70.hj) obj, (d69.gl) obj2);
                return b2Var;
            case 5:
                g33.l lVar = (g33.l) this.receiver;
                lVar.getClass();
                return lVar.B((p69.g) obj, new f41.d2(lVar, (p58.f) obj2, b78));
            case 6:
                ((d72.dn) this.receiver).K.F((String) obj2, (k51.bz) obj);
                return b2Var;
            case 7:
                String str3 = ((k32.c2) obj).B;
                d72.mc mcVar = (d72.mc) this.receiver;
                j4.b1 b1Var = mcVar.B1;
                k32.c2 c2VarB = k32.c2.B(str3);
                long j30 = mcVar.B6 + 1;
                mcVar.B6 = j30;
                b1Var.put(c2VarB, new d72.m5(j30, (d72.nd) obj2));
                return b2Var;
            case 8:
                return ((g12.z) this.receiver).F((p69.g) obj, (p58.f) obj2);
            case 9:
                c79.w wVar3 = (c79.w) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                d72.jg jgVar = (d72.jg) this.receiver;
                e7.b9 b9Var = jgVar.LZ;
                jgVar.M0.B(wVar3);
                if (zBooleanValue) {
                    d72.hc hcVarPJ = jgVar.PJ();
                    boolean zPD = jgVar.PD(hcVarPJ);
                    c79.c2 c2Var3 = c79.c2.MINE;
                    c79.c2 c2Var4 = c79.c2.ALL;
                    if (zPD && ((c2Var2 = hcVarPJ.B) == c2Var4 || c2Var2 == c2Var3)) {
                        it = jgVar.PC().iterator();
                        i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i = -1;
                            } else if (!p70.q.H(((d72.d5) it.next()).JX, wVar3.B)) {
                                i++;
                            }
                        }
                        if (i >= 0) {
                            iQ5 = jgVar.Q5(i);
                            if (d72.gh.D(jgVar.PG()) > 1) {
                                list = b9Var.W().T;
                                if (list.isEmpty()) {
                                    if (i < d72.gh.D(jgVar.PG())) {
                                        iQ5 = 0;
                                    }
                                    b9Var.B(iQ5, 0);
                                } else {
                                    for (e7.w wVar4 : list) {
                                        if (wVar4.B == iQ5 || (!wVar4.C.equals(d72.gh.F(jgVar.PG(), jgVar.PC(), i)) && ((int) (wVar4.B2 & 4294967295L)) <= 0)) {
                                        }
                                    }
                                    if (i < d72.gh.D(jgVar.PG())) {
                                        iQ5 = 0;
                                    }
                                    b9Var.B(iQ5, 0);
                                }
                                jgVar.MD.setValue(((d72.d5) jgVar.PC().get(i)).K9);
                            } else {
                                e7.v vVarW = b9Var.W();
                                it2 = vVarW.T.iterator();
                                do {
                                    next = null;
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                    }
                                    wVar = (e7.w) next;
                                    if (wVar != null || (i24 = (int) (wVar.B2 & 4294967295L)) <= 0 || i24 + ((int) (wVar.B1 & 4294967295L)) > vVarW.W - vVarW.B0) {
                                        b9Var.B(iQ5, 0);
                                    }
                                } while (((e7.w) next).B != iQ5);
                                wVar = (e7.w) next;
                                if (wVar != null) {
                                    b9Var.B(iQ5, 0);
                                } else {
                                    b9Var.B(iQ5, 0);
                                }
                            }
                        }
                    } else {
                        g3.l.D(jgVar.LX);
                        d72.hc hcVarB = d72.hc.B(jgVar.PJ(), null, d72.lx.CH, null, 1);
                        if (!jgVar.PD(hcVarB) || ((c2Var = hcVarB.B) != c2Var4 && c2Var != c2Var3)) {
                            hcVarB = null;
                        }
                        if (hcVarB == null) {
                            hcVarB = new d72.hc();
                        }
                        d72.jg.QC(jgVar, hcVarB, wVar3.B, null, false, 12);
                    }
                } else {
                    it = jgVar.PC().iterator();
                    i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i = -1;
                        } else if (!p70.q.H(((d72.d5) it.next()).JX, wVar3.B)) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        iQ5 = jgVar.Q5(i);
                        if (d72.gh.D(jgVar.PG()) > 1) {
                            list = b9Var.W().T;
                            if (list.isEmpty()) {
                                while (r6.hasNext()) {
                                    if (wVar4.B == iQ5) {
                                    }
                                }
                                if (i < d72.gh.D(jgVar.PG())) {
                                    iQ5 = 0;
                                }
                                b9Var.B(iQ5, 0);
                            } else {
                                if (i < d72.gh.D(jgVar.PG())) {
                                    iQ5 = 0;
                                }
                                b9Var.B(iQ5, 0);
                            }
                            jgVar.MD.setValue(((d72.d5) jgVar.PC().get(i)).K9);
                        } else {
                            e7.v vVarW2 = b9Var.W();
                            it2 = vVarW2.T.iterator();
                            do {
                                next = null;
                                if (it2.hasNext()) {
                                    next = it2.next();
                                }
                                wVar = (e7.w) next;
                                if (wVar != null) {
                                    b9Var.B(iQ5, 0);
                                } else {
                                    b9Var.B(iQ5, 0);
                                }
                            } while (((e7.w) next).B != iQ5);
                            wVar = (e7.w) next;
                            if (wVar != null) {
                                b9Var.B(iQ5, 0);
                            } else {
                                b9Var.B(iQ5, 0);
                            }
                        }
                    }
                }
                return b2Var;
            case 10:
                String str4 = ((k32.w) obj).B;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                d72.ds dsVar = (d72.ds) this.receiver;
                List list2 = (List) dsVar.Z.getValue();
                dsVar.Z.setValue(list2 != null ? zBooleanValue2 ? p52.b2.CZ(p52.v.S(new k32.w(str4)), p52.b2.CW(list2, new k32.w(str4))) : p52.b2.CW(list2, new k32.w(str4)) : null);
                return b2Var;
            case 11:
                String str5 = ((k32.w) obj).B;
                k32.w wVar5 = (k32.w) obj2;
                String str6 = wVar5 != null ? wVar5.B : null;
                d72.ds dsVar2 = (d72.ds) this.receiver;
                List<d72.d5> listM = dsVar2.M();
                ArrayList arrayList = new ArrayList(p52.b3.B5(listM, 10));
                for (d72.d5 d5VarB38 : listM) {
                    if (p70.q.H(d5VarB38.JX, str5)) {
                        d5VarB38 = d72.d5.B38(d5VarB38, str6, 0, null, 2043);
                    }
                    arrayList.add(d5VarB38);
                }
                dsVar2.Z(arrayList);
                return b2Var;
            case 12:
                String str7 = ((k32.c2) obj).B;
                d72.nq nqVar = (d72.nq) this.receiver;
                nqVar.getClass();
                return nqVar.B(str7, new d64.fd(nqVar, (p58.f) obj2, (byte) 9));
            case 13:
                String str8 = ((k32.b5) obj).B;
                p69.b bVar = (p69.b) obj2;
                d72.jg jgVar2 = (d72.jg) this.receiver;
                h9.cj cjVar = jgVar2.M7;
                h9.cj cjVar2 = jgVar2.M7;
                if (!((Set) cjVar.getValue()).contains(new k32.b5(str8))) {
                    cjVar2.setValue(p52.bs.B9((Set) cjVar2.getValue(), new k32.b5(str8)));
                    p90.b9.BF(jgVar2.CF, null, 0, new d38.g4(jgVar2, str8, bVar, b56), 3);
                }
                return b2Var;
            case 14:
                ((d72.jg) this.receiver).KX.F((String) obj2, (k51.bz) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((p69.g) this.receiver).invoke((t5.b) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                String str9 = ((g25.v) obj).B;
                long jLongValue2 = ((Number) obj2).longValue();
                e64.r rVar = (e64.r) ((d77.f7) this.receiver);
                rVar.B.B8(rVar.C, str9, jLongValue2, null);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g35.h hVar = (g35.h) obj;
                int i100 = hVar.B;
                ((p92.p) this.receiver).G(new k42.g(hVar, ((Boolean) obj2).booleanValue() ? k42.p.CF : k42.p.CH, null, null, 0, 28));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d92.c cVar = (d92.c) this.receiver;
                cVar.getClass();
                return cVar.B((d89.d) obj, new d89.md(cVar, (p58.f) obj2, b56));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return ((d94.c4) this.receiver).B((String) obj, (p58.f) obj2);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return ((e89.dl) this.receiver).DN(((k32.d5) obj).B, (String) obj2);
            case 21:
                int iIntValue2 = ((Number) obj).intValue();
                d07 d07Var = (d07) obj2;
                d98.mm mmVar = (d98.mm) this.receiver;
                j4.x xVar = mmVar.S9;
                mmVar.S8.set(iIntValue2, d07Var);
                if (((d98.k6) mmVar.X6.getValue()) != null) {
                    j4.x xVarSC = mmVar.SC();
                    int size = xVarSC.size() - 1;
                    i5.c cVar2 = j4.z.G(xVarSC).D;
                    int iJ = j4.z.J(xVarSC);
                    while (true) {
                        i39 = -1;
                        if (size >= 0) {
                            if (j4.z.J(xVarSC) != iJ) {
                                f62.bs.M();
                                return null;
                            }
                            j4.z.M(size, cVar2.B());
                            Object obj3 = cVar2.get(size);
                            size--;
                            if (p70.q.H(((d07) obj3).CK(), d07Var.CK())) {
                                i39 = size + 1;
                            }
                        }
                    }
                    numValueOf = Integer.valueOf(i39);
                    if (i39 < 0) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    mmVar.SC().set(numValueOf.intValue(), d07Var);
                }
                Object objR = d08.R(d07Var);
                if (objR.equals(xVar.get(iIntValue2))) {
                    objR = null;
                }
                if (objR == null) {
                    return b2Var;
                }
                xVar.set(iIntValue2, objR);
                if (numValueOf == null) {
                    return b2Var;
                }
                mmVar.SD().set(numValueOf.intValue(), objR);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                d98.ms.M((d98.mm) this.receiver, (f88.k2) obj, (Set) obj2);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d98.ms.M((d98.mm) this.receiver, (f88.k2) obj, (Set) obj2);
                return b2Var;
            case 24:
                d98.ms.M((d98.mm) this.receiver, (f88.k2) obj, (Set) obj2);
                return b2Var;
            case 25:
                c89.w wVar6 = (c89.w) obj;
                c89.x xVar2 = (c89.x) obj2;
                e60.g gVar = ((d98.mm) this.receiver).WV;
                boolean zF = gVar.F();
                c86.t tVar = gVar.S;
                if (zF) {
                    c86.b3 b3VarG = gVar.G();
                    String str10 = null;
                    if (b3VarG != null && (wVar2 = b3VarG.B) != null) {
                        str10 = wVar2.B;
                    }
                    if (p70.q.H(str10, wVar6.B)) {
                        if (xVar2.H) {
                            k32.dg dgVar = (k32.dg) gVar.C.invoke();
                            String str11 = dgVar != null ? dgVar.B : null;
                            if (str11 != null) {
                                k32.c7 c7Var = (k32.c7) gVar.D.invoke();
                                String str12 = c7Var != null ? c7Var.B : null;
                                if (str12 != null) {
                                    gVar.R.B3(new c86.h(null), wVar6);
                                    gVar.K();
                                    p90.b9.BF(gVar.N, null, 0, new e60.d((Object) gVar, (Object) str11, (Object) str12, (Object) wVar6, (Object) xVar2, (byte) 0), 3);
                                }
                            }
                        } else if (tVar.D(wVar6.B) == null) {
                            int iOrdinal2 = xVar2.D.ordinal();
                            if (iOrdinal2 == 0) {
                                tVar.C(xVar2, wVar6, new e56.bj(gVar, xVar2, wVar6, b100));
                            } else if (iOrdinal2 == 1) {
                                gVar.G.invoke(xVar2.B39());
                            } else if (iOrdinal2 == 2) {
                                tVar.C(xVar2, wVar6, new e32.j3(gVar, new e60.f(gVar, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0), xVar2, wVar6));
                            } else if (iOrdinal2 == 3) {
                                tVar.C(xVar2, wVar6, new e32.j3(gVar, new e60.f(gVar, objArr3 == true ? 1 : 0, b88), xVar2, wVar6));
                            } else if (iOrdinal2 == 4) {
                                tVar.C(xVar2, wVar6, new e32.j3(gVar, new bb8(gVar, b78), xVar2, wVar6));
                            } else if (iOrdinal2 == 5) {
                                gVar.H.invoke();
                                tVar.C(xVar2, wVar6, new e56.bj(gVar, xVar2, wVar6, b100));
                            }
                        }
                    }
                }
                return b2Var;
            case 26:
                ((bg6) this.receiver).H((h0.jh) obj, ((Boolean) obj2).booleanValue());
                return b2Var;
            case 27:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                c55 c55Var = (c55) this.receiver;
                ((j11.cs) c55Var.B).BP((String) obj2, zBooleanValue3);
                c54 c54Var = c55Var.C;
                c54Var.D.setValue(Boolean.FALSE);
                if (!zBooleanValue3) {
                    c54Var.B(false);
                }
                return b2Var;
            case 28:
                ((p69.g) this.receiver).invoke((t5.b) obj);
                return b2Var;
            default:
                ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = (ChatScreenModalBottomSheetDestination) obj;
                ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination2 = (ChatScreenModalBottomSheetDestination) obj2;
                h14.j5 j5Var = (h14.j5) this.receiver;
                l08.b bVar2 = l08.b.CF;
                if (j5Var == null || !com.anthropic.claude.chat.bottomsheet.bs.J(chatScreenModalBottomSheetDestination2) || (!j5Var.K() && (!j5Var.J() || !com.anthropic.claude.chat.bottomsheet.bs.H(chatScreenModalBottomSheetDestination)))) {
                    int iF = com.anthropic.claude.chat.bottomsheet.bp.F(chatScreenModalBottomSheetDestination);
                    l08.b bVar3 = l08.b.CH;
                    if (iF == 2) {
                        int iX = d2.fn.X(com.anthropic.claude.chat.bottomsheet.bp.F(chatScreenModalBottomSheetDestination2));
                        if (iX != 0) {
                            return iX == 1 ? l08.b.CG : bVar3;
                        }
                    } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewImage) {
                        if (!((ChatScreenModalBottomSheetDestination.PreviewImage) chatScreenModalBottomSheetDestination).F) {
                            return bVar3;
                        }
                        if (!(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) && !chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.BackgroundTasks.INSTANCE) && !chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE)) {
                            return bVar3;
                        }
                    } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SessionPictures) {
                        if (!((ChatScreenModalBottomSheetDestination.SessionPictures) chatScreenModalBottomSheetDestination).D) {
                            return bVar3;
                        }
                        if (!(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) && !chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.BackgroundTasks.INSTANCE) && !chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE)) {
                            return bVar3;
                        }
                    } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.MarkupImage) {
                        if (com.anthropic.claude.chat.bottomsheet.bp.F(chatScreenModalBottomSheetDestination2) != 1) {
                            return bVar3;
                        }
                    } else if (chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.BackgroundTasks.INSTANCE)) {
                        if (!(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) && !(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionDetails)) {
                            return bVar3;
                        }
                    } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) {
                        if (!((ChatScreenModalBottomSheetDestination.ViewCollapsedTools) chatScreenModalBottomSheetDestination).D) {
                            return bVar3;
                        }
                        if (!(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.BackgroundTasks) && !(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionDetails)) {
                            return bVar3;
                        }
                    } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SessionEdits) {
                        if (!((ChatScreenModalBottomSheetDestination.SessionEdits) chatScreenModalBottomSheetDestination).B38() || !(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionDetails)) {
                            return bVar3;
                        }
                    } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.BackgroundTask) {
                        if (!(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.BackgroundTasks) && !(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools)) {
                            return bVar3;
                        }
                    } else if (!(chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewLocalImage)) {
                        if (!(chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ChannelEvent)) {
                            if (chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.PrivacySettings.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.LinkedFile.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewImages) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewReplyFiles) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewDocument) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewBlob) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewUnknownFile) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewAttachment) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewSentAttachment) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewProjectDocument) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewPdf) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewMedia) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCode) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.LocalToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.CalendarsForCard) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ServerToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ApprovalDiffDetail) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.Closed.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SelectText) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.NotDelivered) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.WaitingMessages.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ChannelEvents) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ReceivedMessage) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.StartupChecklist) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionGitPills.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.TitleSheet.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionStatus.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.DebugDetails.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Usage) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionShare.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.PendingUploadNotDelivered.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewLink) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Feedback) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.VoiceFeedback) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ReplyFeedback) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.VoiceSettings.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.ConversationOutline.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewSources) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ReplyLabelHelp) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewSkillInstructions) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCombinedSources) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewResearchDetails) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewAllOutputs) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.PublishedPages.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.LinkedComputer.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Jobs) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.KoreanMerchantNotice.INSTANCE) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.Share) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.VoiceWidgetMessage) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SshHelplines) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SideChat.INSTANCE)) {
                                return bVar3;
                            }
                            o80.k.X();
                            return null;
                        }
                        if (!((ChatScreenModalBottomSheetDestination.ChannelEvent) chatScreenModalBottomSheetDestination).C || !(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ChannelEvents)) {
                            return bVar3;
                        }
                    } else if (!((ChatScreenModalBottomSheetDestination.PreviewLocalImage) chatScreenModalBottomSheetDestination).D || !(chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.VoiceWidgetMessage)) {
                        return bVar3;
                    }
                }
                return bVar2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }
}
