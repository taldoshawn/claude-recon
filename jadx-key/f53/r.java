package f53;

import c61.br2;
import c61.cd0;
import c61.cq2;
import c61.cq7;
import c61.cq8;
import c61.ct0;
import c61.cx2;
import c61.h5;
import c61.h7;
import c61.h9;
import c61.hc;
import c61.hf;
import com.anthropic.claude.networking.rpc.contract.ConnectException;
import com.anthropic.claude.networking.sse.SseStreamException;
import d72.p1;
import d72.pf;
import f60.g1;
import f62.dm;
import f62.f9;
import f62.jc;
import f88.dz;
import f88.k3;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ r(dm dmVar) {
        this.CF = (byte) 14;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x010c  */
    /* JADX WARN: Code duplicated, block: B:65:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x011a  */
    /* JADX WARN: Code duplicated, block: B:71:0x012a  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144  */
    /* JADX WARN: Code duplicated, block: B:78:0x0159  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ab  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        d27.d dVar;
        i28.b bVar;
        boolean z8;
        long jX;
        h5 h5Var;
        h7 h7Var;
        c86.d dVar2;
        hf hfVar;
        c86.c cVar;
        Duration duration;
        p80.j jVar;
        p83.g gVar;
        switch (this.CF) {
            case 0:
                return j6.s.CF;
            case 1:
                d08.x.c cVar2 = (d08.x.c) obj;
                String str = cVar2.C;
                if (str != null) {
                    if (p79.x.D1(str)) {
                        str = null;
                    }
                    if (str != null) {
                        return str;
                    }
                }
                String str2 = cVar2.B;
                return str2 == null ? "" : str2;
            case 2:
                n1.b6.L((n1.b9) obj);
                return p51.b2.B;
            case 3:
                ((Long) obj).getClass();
                return p51.b2.B;
            case 4:
                return Long.valueOf(((p52.bf) obj).B == 0 ? 0L : 300L);
            case 5:
                return p51.b2.B;
            case 6:
                n1.b6.BD((n1.b9) obj, 0);
                return p51.b2.B;
            case 7:
                n1.b6.BD((n1.b9) obj, 0);
                return p51.b2.B;
            case 8:
                Set set = cw.B;
                return p51.b2.B;
            case 9:
                List list = f56.b8.JX;
                return p51.b2.B;
            case 10:
                return (String) ((p51.k) obj).CF;
            case 11:
                return ((f60.z) obj).F();
            case 12:
                return ((f60.z) obj).G();
            case 13:
                cq8 cq8Var = (cq8) obj;
                f60.bt btVar = f60.bt.CH;
                ct0 ct0Var = cq8Var.CN;
                if (ct0Var == null) {
                    return btVar;
                }
                if (cq8Var.CL != cq7.JX) {
                    ct0Var = null;
                }
                if (ct0Var == null) {
                    return btVar;
                }
                int iOrdinal = ct0Var.CJ.ordinal();
                if (iOrdinal == 1) {
                    String str3 = ct0Var.CK;
                    String str4 = ct0Var.CL;
                    if (str4.length() == 0) {
                        str4 = null;
                    }
                    String str5 = ct0Var.CM;
                    if (str5.length() == 0) {
                        str5 = null;
                    }
                    return new f60.bw(str3, str4, str5, ct0Var.CN);
                }
                if (iOrdinal == 2) {
                    return btVar;
                }
                if (iOrdinal == 3) {
                    return f60.bs.CH;
                }
                if (iOrdinal == 4 || !h47.d.C0(ct0Var.C(), 1)) {
                    return btVar;
                }
                c92.h hVar = c92.k.B;
                c92.k.B(c92.j.CF, "ReceivedMessage.status", null);
                return btVar;
            case 14:
                g04.bf bfVar = (g04.bf) obj;
                p51.b2 b2Var = p51.b2.B;
                bfVar.B();
                jc jcVar = (jc) bfVar.C;
                if (jcVar.FH().isEmpty()) {
                    jcVar.D0.setValue(Boolean.TRUE);
                    if (jcVar.G()) {
                        dm.FX(bfVar);
                        jcVar.D2.setValue(f62.f.CH);
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g04.bf bfVar2 = (g04.bf) obj;
                bfVar2.B();
                jc jcVar2 = (jc) bfVar2.C;
                if (!jcVar2.G()) {
                    bfVar2.B();
                    jcVar2.D2.setValue(f62.f.CH);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(((k3) obj).D != c84.d0.CF);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g04.bf bfVar3 = (g04.bf) obj;
                bfVar3.B();
                ((jc) bfVar3.C).DM.setValue(Boolean.FALSE);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g04.bf bfVar4 = (g04.bf) obj;
                bfVar4.B();
                jc jcVar3 = (jc) bfVar4.C;
                jcVar3.DR.setValue(Boolean.FALSE);
                bfVar4.B();
                jcVar3.D4.setValue(Boolean.TRUE);
                bfVar4.D(new f9(true));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g04.bf bfVar5 = (g04.bf) obj;
                bfVar5.B();
                ((jc) bfVar5.C).CH.setValue(Boolean.TRUE);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g04.bf bfVar6 = (g04.bf) obj;
                bfVar6.B();
                ((jc) bfVar6.C).CH.setValue(Boolean.FALSE);
                return p51.b2.B;
            case 21:
                g04.bf bfVar7 = (g04.bf) obj;
                bfVar7.B();
                jc jcVar4 = (jc) bfVar7.C;
                if (!jcVar4.FL().N) {
                    bfVar7.B();
                    jcVar4.BG.setValue(Boolean.TRUE);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Boolean.valueOf(((k3) obj).D == c84.d0.CG);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Throwable th = (Throwable) obj;
                SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
                Integer numD = null;
                if (sseStreamException != null && (dVar = sseStreamException.CF) != null) {
                    numD = d27.n.D(dVar);
                }
                g59.b1 b1Var = g59.b1.B;
                g59.b1.C("Session chat list watch failed", new g59.b2[]{new g59.b2("status", numD)}, "Log");
                p76.n nVar = new p76.n(400, 499, 1);
                if (numD != null && nVar.J(numD.intValue()) && numD.intValue() != 408) {
                    z = numD.intValue() != 429;
                }
                return Boolean.valueOf(z);
            case 24:
                ConnectException connectExceptionBF = pf.BF((Throwable) obj);
                if (connectExceptionBF == null || (bVar = connectExceptionBF.CF) == null) {
                    bVar = i28.b.UNKNOWN;
                }
                g59.b1 b1Var2 = g59.b1.B;
                g59.b1.C("Chat list watch failed", new g59.b2[]{g04.b.BF("code", bVar)}, "Log");
                if (!p1.BV(bVar)) {
                    z8 = bVar != i28.b.RESOURCE_EXHAUSTED;
                }
                return Boolean.valueOf(z8);
            case 25:
                cq2 cq2Var = (cq2) obj;
                p80.m mVar = p80.m.MILLISECONDS;
                List<c61.f> list2 = cq2Var.CK;
                ArrayList arrayList = new ArrayList();
                for (c61.f fVar : list2) {
                    int iOrdinal2 = fVar.CK.ordinal();
                    c86.g gVar2 = null;
                    c86.b4 b4Var = null;
                    if (iOrdinal2 == 1) {
                        h5Var = fVar.CJ;
                        if (h5Var != null) {
                            h7Var = (h7) p52.b2.D9(h5Var.CP);
                            if (h7Var == null) {
                                dVar2 = null;
                            } else {
                                if (h7Var.CL == hc.CJ || h7Var.CM != h9.CL || p79.x.D1(h7Var.CK)) {
                                    h7Var = null;
                                }
                                if (h7Var != null) {
                                    String str6 = h5Var.CJ;
                                    String str7 = h5Var.CK;
                                    String str8 = h5Var.CL;
                                    hfVar = h5Var.CM;
                                    cVar = null;
                                    if (hfVar != null) {
                                        if (g65.b.B(hfVar.CK) || p79.x.D1(hfVar.CJ)) {
                                            hfVar = null;
                                        }
                                        if (hfVar != null) {
                                            cVar = new c86.c(hfVar.CJ, hfVar.CK);
                                        }
                                    }
                                    c86.b bVar2 = new c86.b(h7Var.CJ, h7Var.CK);
                                    duration = h5Var.CN;
                                    jVar = null;
                                    if (duration != null) {
                                        long jBG = f81.b9.BG(duration);
                                        p80.h hVar2 = p80.j.CG;
                                        jVar = new p80.j(p80.l.X(jBG, mVar));
                                    }
                                    dVar2 = new c86.d(str6, str7, str8, cVar, bVar2, jVar);
                                } else {
                                    dVar2 = null;
                                }
                            }
                            if (dVar2 != null) {
                                b4Var = new c86.b4(dVar2, gVar2);
                            }
                        }
                    } else {
                        if (iOrdinal2 == 2) {
                            gVar2 = c86.g.CF;
                        } else if (iOrdinal2 == 3) {
                            gVar2 = c86.g.CG;
                        } else if (iOrdinal2 == 4) {
                            gVar2 = c86.g.CH;
                        } else if (iOrdinal2 == 5) {
                            gVar2 = c86.g.CJ;
                        }
                        h5Var = fVar.CJ;
                        if (h5Var != null) {
                            h7Var = (h7) p52.b2.D9(h5Var.CP);
                            if (h7Var == null) {
                                dVar2 = null;
                            } else {
                                if (h7Var.CL == hc.CJ) {
                                    h7Var = null;
                                } else {
                                    h7Var = null;
                                }
                                if (h7Var != null) {
                                    String str9 = h5Var.CJ;
                                    String str10 = h5Var.CK;
                                    String str11 = h5Var.CL;
                                    hfVar = h5Var.CM;
                                    cVar = null;
                                    if (hfVar != null) {
                                        if (g65.b.B(hfVar.CK)) {
                                            hfVar = null;
                                        } else {
                                            hfVar = null;
                                        }
                                        if (hfVar != null) {
                                            cVar = new c86.c(hfVar.CJ, hfVar.CK);
                                        }
                                    }
                                    c86.b bVar3 = new c86.b(h7Var.CJ, h7Var.CK);
                                    duration = h5Var.CN;
                                    jVar = null;
                                    if (duration != null) {
                                        long jBG2 = f81.b9.BG(duration);
                                        p80.h hVar3 = p80.j.CG;
                                        jVar = new p80.j(p80.l.X(jBG2, mVar));
                                    }
                                    dVar2 = new c86.d(str9, str10, str11, cVar, bVar3, jVar);
                                } else {
                                    dVar2 = null;
                                }
                            }
                            if (dVar2 != null) {
                                b4Var = new c86.b4(dVar2, gVar2);
                            }
                        }
                    }
                    if (b4Var != null) {
                        arrayList.add(b4Var);
                    }
                }
                Duration duration2 = cq2Var.CJ;
                if (duration2 != null) {
                    long jBG3 = f81.b9.BG(duration2);
                    p80.h hVar4 = p80.j.CG;
                    jX = p80.l.X(jBG3, mVar);
                } else {
                    p80.h hVar5 = p80.j.CG;
                    jX = 0;
                }
                return new c86.f(arrayList, jX);
            case 26:
                return Boolean.valueOf(((cx2) obj).CJ);
            case 27:
                br2 br2Var = (br2) obj;
                f70.b4 b4Var2 = f70.b4.B;
                boolean z10 = br2Var.CN;
                cd0 cd0Var = br2Var.CJ;
                g1 g1VarB0 = cd0Var != null ? f70.b4.B0(cd0Var, z10) : null;
                cd0 cd0Var2 = br2Var.CK;
                if (cd0Var2 != null) {
                    f70.b4.B0(cd0Var2, z10);
                }
                c84.b bVar4 = g1VarB0 != null ? new c84.b(!g1VarB0.CL.B.contains(dz.CM), p70.q.H(g1VarB0.CG, Boolean.TRUE)) : null;
                g59.m mVarB8 = null;
                if (g1VarB0 != null && (gVar = g1VarB0.CL.B) != null) {
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(gVar, 10));
                    Iterator<E> it = gVar.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(g04.b.B1((dz) it.next()));
                    }
                    mVarB8 = g04.b.B8(arrayList2);
                }
                f60.b1.D("account new-chat defaults read", g04.b.BC("regular_unsupported", mVarB8), new g59.b2("regular_auto_mode", g1VarB0 != null ? g1VarB0.CG : null), new g59.b2("offersWebSearchSetting", bVar4 != null ? Boolean.valueOf(bVar4.B) : null));
                return bVar4;
            case 28:
                return Integer.valueOf(((k97.f) obj).CJ);
            default:
                return p51.b2.B;
        }
    }

    public /* synthetic */ r(byte b) {
        this.CF = b;
    }
}
