package d72;

import c70.vh;
import com.anthropic.claude.artifactapp.ArtifactAppActivity;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.settings.SettingsAppScreen;
import com.anthropic.router.model.Destination;
import d54.v7;
import d89.gn;
import d89.kc;
import d98.b50;
import d98.b55;
import d98.d03;
import d98.d05;
import d98.d07;
import d98.d08;
import d98.d75;
import d98.t9;
import d98.zw;
import f88.tw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l09.ft;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r5 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ r5(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:133:0x032e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        l04.d6 d6VarBS;
        boolean z;
        boolean z8;
        boolean z10;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CH;
        Object obj3 = this.CG;
        final byte b44 = 0;
        final byte b56 = 1;
        final byte b78 = 2;
        switch (b) {
            case 0:
                r8 r8Var = (r8) obj3;
                return new c70.c6(r8Var.K3 != null ? c70.c7.WIDGET : r8Var.JX.CF, (String) obj, (c70.c8) obj2, b44);
            case 1:
                j83.h0 h0Var = (j83.h0) obj3;
                return Boolean.valueOf(((p80.n) ((p69.g) h0Var.CG).invoke((g8) obj)).compareTo((p80.n) ((p69.g) h0Var.CG).invoke((gb) obj2)) > 0);
            case 2:
                rs rsVar = (rs) obj3;
                p69.g gVar = (p69.g) obj2;
                t5.b bVar = (t5.b) obj;
                c79.c3 c3VarL = rsVar.L(bVar);
                if (c3VarL != null) {
                    List list = c3VarL.B;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Object objInvoke = gVar.invoke(it.next());
                        if (objInvoke != null) {
                            arrayList.add(objInvoke);
                        }
                    }
                    if (!arrayList.equals(c3VarL.B)) {
                        c79.c3 c3VarB38 = c79.c3.B38(c3VarL, arrayList, null, 30);
                        if (arrayList.isEmpty()) {
                            c3VarB38 = null;
                        }
                        if (c3VarB38 == null) {
                            bVar.D();
                        } else {
                            bVar.J(rs.J, rsVar.B.C(c00.h.B3(), c3VarB38));
                        }
                    }
                }
                return b2Var;
            case 3:
                s0 s0Var = (s0) obj3;
                s0Var.B = (String) obj2;
                s0Var.C = (m1.bh) obj;
                return b2Var;
            case 4:
                k58.bb bbVar = (k58.bb) obj3;
                d74.b bVar2 = (d74.b) obj2;
                c79.c9 c9Var = (c79.c9) obj;
                if (((Boolean) bbVar.J.invoke()).booleanValue()) {
                    e58.bp bpVar = bbVar.L;
                    d55.c cVar = (d55.c) bVar2;
                    cVar.getClass();
                    c79.c9.b bVar3 = c9Var.K.C;
                    if (bVar3 != null) {
                        b55 b55Var = cVar.B;
                        d6VarBS = new l04.d6((Destination) new Chat(b50.B(b55.T(b55Var, null, bVar3.D, false, null, false, false, b55Var.N(), false, null, true, null, null, null, e32.rs.CG, null, false, null, false, false, 2061212), null, null, null, false, null, false, false, false, false, false, false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, new d98.c(bVar3.B, bVar3.C, c9Var.B, c9Var.G), null, null, false, null, false, null, true, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, -1, -131329, 4095)), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022);
                    } else {
                        p93.d1 d1Var = ((f53.bx) cVar.H.invoke()).J;
                        c79.c9.c cVar2 = c9Var.K.D;
                        d1Var.R(null, new f53.d3(null, null, null, null, (cVar2 == null || !cVar2.B) ? f53.d2.All : f53.d2.InChatUi, 15));
                        d6VarBS = i93.h.BS(new j20.br(30, p52.v.T(SettingsAppScreen.ConnectorsScreen.INSTANCE, SettingsAppScreen.ConnectorDirectory.INSTANCE), false));
                    }
                    bpVar.invoke(d6VarBS);
                }
                return b2Var;
            case 5:
                c68.b1 b1Var = (c68.b1) obj2;
                h34.d9 d9Var = (h34.d9) obj;
                if (!((g33.n) obj3).D()) {
                    new f73.j((Object) b1Var, (Object) c70.ph.ARTIFACT_LIST_TILE, (byte) 25).invoke(d9Var);
                }
                return b2Var;
            case 6:
                d77.h hVar = (d77.h) obj3;
                l58.n nVarD = ((l01.bd) obj2).B.D();
                hVar.getClass();
                l01.b.M(nVarD, "ArtifactBottomSheetData.shownFile", g51.p.C(d73.h.class), new d77.f(hVar, (byte) 8));
                l01.b.M(nVarD, "ArtifactBottomSheetData.filesShown", q13.bc_.B, new d77.f(hVar, (byte) 9));
                return new b7.b9((byte) 3);
            case 7:
                d77.h hVar2 = (d77.h) obj3;
                d71.gq gqVar = new d71.gq((h9.c6) obj2, (byte) 28);
                hVar2.KL.setValue(gqVar);
                return new d71.n4((Object) hVar2, (Object) gqVar, (byte) 5);
            case 8:
                d77.d dVar = (d77.d) obj3;
                d77.fh fhVar = (d77.fh) obj2;
                dVar.B.K8.put(dVar.C, fhVar);
                return new d71.n4((Object) dVar, (Object) fhVar, (byte) 6);
            case 9:
                ArtifactAppActivity artifactAppActivity = (ArtifactAppActivity) obj2;
                int i = ArtifactAppActivity.KV;
                if (((d79.r) obj3).F) {
                    artifactAppActivity.moveTaskToBack(true);
                } else {
                    artifactAppActivity.KN = true;
                    artifactAppActivity.finishAndRemoveTask();
                }
                return b2Var;
            case 10:
                return new d62.c0((b00.x) obj, (d79.b2) obj3, (String) obj2, b56);
            case 11:
                d79.z zVar = (d79.z) obj2;
                n1.b9 b9Var = (n1.b9) obj;
                n1.b6.B4((String) obj3, b9Var);
                if (zVar != null) {
                    n1.b6.BD(b9Var, 0);
                }
                return b2Var;
            case 12:
                g16.b2 b2Var2 = (g16.b2) obj2;
                return new d89.bj((p93.cz) obj3, (d89.l1) b2Var2.G(d89.l1.class, null), (d89.cw) b2Var2.G(d89.cw.class, null), (j73.bg) b2Var2.G(j73.bg.class, null), (j73.b9) b2Var2.G(j73.b9.class, null), (g67.v) b2Var2.G(g67.v.class, null), ((k32.c) b2Var2.G(k32.c.class, null)).B, (d89.l3) b2Var2.G(d89.l3.class, null), (g12.z) b2Var2.G(g12.z.class, null), (g12.j) b2Var2.G(g12.j.class, null));
            case 13:
                d89.bf bfVar = (d89.bf) obj3;
                h9.c6 c6Var = (h9.c6) obj2;
                ((Boolean) obj).getClass();
                bfVar.B = false;
                if (bfVar.C) {
                    bfVar.C = false;
                    ((p69.b) c6Var.getValue()).invoke();
                }
                return b2Var;
            case 14:
                k3.x xVar = (k3.x) obj2;
                k6.f fVar = (k6.f) obj;
                fVar.F1();
                float fFloatValue = ((Number) ((p69.b) obj3).invoke()).floatValue();
                if (xVar != null && fFloatValue > 0.01f) {
                    k6.h.DB(fVar, xVar, 0L, 0L, fFloatValue, null, 9, 54);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                Integer num = (Integer) obj;
                num.getClass();
                ((d89.mn) obj3).C.put(((d89.mm.c) obj2).B, num);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                Throwable th = (Throwable) obj;
                if (!((d89.mz) obj3).S((String) obj2)) {
                    z = g59.q.Q(th);
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p69.g gVar2 = (p69.g) obj3;
                d89.hx hxVar = (d89.hx) obj2;
                n4.bn bnVar = (n4.bn) obj;
                if (gVar2 != null) {
                    gVar2.invoke(new d89.n2(bnVar, hxVar));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return (l09.ln) ((d92.n) obj3).D.invoke((OkHttpClient) obj2, (p69.g) obj);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                d92.br brVar = (d92.br) obj3;
                j19.j jVar = (j19.j) obj2;
                l10.c cVar3 = (l10.c) obj;
                if (p70.q.H(cVar3.B, "dropped")) {
                    brVar.CF(jVar);
                } else {
                    j19.c cVar4 = jVar.B.R;
                    if (cVar4 != null) {
                        cVar4.D.X5(cVar3.B, cVar3.C, cVar3.D, cVar3.F, cVar3.G);
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                d89.m5 m5Var = (d89.m5) obj3;
                l09.jn jnVar = (l09.jn) obj;
                d92.b0 b0Var = ((d92.br) obj2).CL;
                Integer num2 = b0Var.CC;
                j77.fg.C3(jnVar, m5Var);
                p80.h hVar3 = p80.j.CG;
                int i24 = m5Var.M;
                p80.m mVar = p80.m.MILLISECONDS;
                jnVar.B5 = p80.l.W(i24, mVar);
                jnVar.B6 = m5Var.N;
                Boolean bool = m5Var.P;
                jnVar.B4 = bool != null ? bool.booleanValue() : true;
                Integer num3 = m5Var.Q;
                jnVar.B3 = num3 != null ? num3.intValue() : 0;
                j77.fg.C4(jnVar, num2);
                jnVar.R = b0Var.CD;
                Integer num4 = b0Var.CF;
                jnVar.S = num4 != null ? new p80.j(p80.l.W(num4.intValue(), mVar)) : null;
                jnVar.B2 = b0Var.CH;
                jnVar.T = b0Var.CJ;
                d89.hb hbVar = b0Var.CK;
                jnVar.V = hbVar.B;
                Integer num5 = hbVar.C;
                if (num5 != null) {
                    jnVar.W = p80.l.W(num5.intValue(), mVar);
                }
                jnVar.Z = b0Var.CL;
                jnVar.B0 = b0Var.CM;
                Integer num6 = b0Var.CG;
                if (num6 != null) {
                    jnVar.B1 = p80.l.W(num6.intValue(), mVar);
                }
                jnVar.Q = b0Var.CN;
                d83.b bVar4 = b0Var.CP;
                if (bVar4 != null) {
                    d71.ml mlVar = new d71.ml(bVar4, (byte) 24);
                    l09.c cVar5 = new l09.c();
                    mlVar.invoke(cVar5);
                    jnVar.M = cVar5;
                }
                ArrayList arrayList2 = d92.c9.B;
                v7 v7Var = jnVar.B7;
                v7Var.CG = nr.B4(b0Var.B7);
                v7Var.CH = nr.B4(b0Var.BN);
                v7Var.CM = nr.B4(b0Var.BP);
                v7Var.CJ = nr.B4(b0Var.BQ);
                final d92.b1 b1VarB4 = nr.B4(b0Var.BR);
                v7Var.CK = new l09.f() { // from class: d92.c8
                    @Override // l09.f
                    public final Object get() {
                        byte b88 = b44;
                        b1 b1Var2 = b1VarB4;
                        switch (b88) {
                            case 0:
                                return ((kc) ((p51.p) b1Var2.CG).getValue()).B;
                            case 1:
                                return ((kc) ((p51.p) b1Var2.CG).getValue()).C;
                            default:
                                int iOrdinal = ((gn) ((p51.p) b1Var2.CG).getValue()).B.ordinal();
                                if (iOrdinal != 0) {
                                    return iOrdinal != 1 ? ft.CH : ft.CG;
                                }
                                return ft.CF;
                        }
                    }
                };
                v7Var.CL = new l09.f() { // from class: d92.c8
                    @Override // l09.f
                    public final Object get() {
                        byte b88 = b56;
                        b1 b1Var2 = b1VarB4;
                        switch (b88) {
                            case 0:
                                return ((kc) ((p51.p) b1Var2.CG).getValue()).B;
                            case 1:
                                return ((kc) ((p51.p) b1Var2.CG).getValue()).C;
                            default:
                                int iOrdinal = ((gn) ((p51.p) b1Var2.CG).getValue()).B.ordinal();
                                if (iOrdinal != 0) {
                                    return iOrdinal != 1 ? ft.CH : ft.CG;
                                }
                                return ft.CF;
                        }
                    }
                };
                final d92.b1 b1VarB5 = nr.B4(b0Var.BS);
                v7Var.CN = new l09.f() { // from class: d92.c8
                    @Override // l09.f
                    public final Object get() {
                        byte b88 = b78;
                        b1 b1Var2 = b1VarB5;
                        switch (b88) {
                            case 0:
                                return ((kc) ((p51.p) b1Var2.CG).getValue()).B;
                            case 1:
                                return ((kc) ((p51.p) b1Var2.CG).getValue()).C;
                            default:
                                int iOrdinal = ((gn) ((p51.p) b1Var2.CG).getValue()).B.ordinal();
                                if (iOrdinal != 0) {
                                    return iOrdinal != 1 ? ft.CH : ft.CG;
                                }
                                return ft.CF;
                        }
                    }
                };
                return b2Var;
            case 21:
                long jLongValue = ((Long) obj).longValue();
                g29.b bVarC = ((g29.d) obj3).C();
                long jB = ((g62.c) obj2).B() - jLongValue;
                Long lD = bVarC.D(jB);
                if (lD == null) {
                    return null;
                }
                long jLongValue2 = lD.longValue();
                Long lD2 = bVarC.D(jB - 1);
                if (lD2 != null) {
                    return Boolean.valueOf(jLongValue2 > lD2.longValue());
                }
                return null;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g93.j.C((g93.j) obj3, (k6.h) obj, ((Number) ((h9.dq) obj2).getValue()).floatValue(), 0L, 12);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d95.q qVar = (d95.q) obj3;
                d95.k.D(qVar, ((Integer) obj2).intValue());
                qVar.C(true);
                return new d3.d7(qVar, (byte) 21);
            case 24:
                f88.gl glVar = (f88.gl) obj2;
                Map mapSingletonMap = Collections.singletonMap(((f88.g9) p52.b2.C1(glVar.F)).B, (f88.l7) obj);
                mapSingletonMap.getClass();
                f88.j3 j3Var = new f88.j3(mapSingletonMap);
                e73.r rVar = ((d98.cv) obj3).S;
                h9.cj cjVar = (h9.cj) rVar.H;
                if (p70.q.H((e73.q) cjVar.getValue(), new e73.q(glVar.B, glVar.C))) {
                    cjVar.setValue(null);
                }
                ((h9.cj) rVar.J).setValue(new e73.q(glVar.B, glVar.C));
                rVar.P(glVar, j3Var, c70.d1.CARD);
                return b2Var;
            case 25:
                d98.mm mmVar = (d98.mm) obj2;
                Object obj4 = ((List) obj3).get(((Integer) obj).intValue());
                d05 d05Var = !(obj4 instanceof d05) ? null : (d05) obj4;
                if (d05Var != null) {
                    f60.db dbVarF = mmVar.PX.Q().CF.F();
                    if (!d05Var.BF && !d05Var.B6 && d05Var.BB == null && d05Var.F.B != tw.CL && d98.cx.B0(d05Var) == null) {
                        z8 = dbVarF.B9(d05Var.B) ? false : true;
                    }
                }
                return Boolean.valueOf(z8);
            case 26:
                vh vhVar = (vh) obj;
                p69.g gVar3 = ((d98.d9) obj3).D;
                d12.x xVarH = ((d98.mm) obj2).QD.H();
                gVar3.invoke(new d98.bv(vhVar, xVarH != null ? xVarH.B : null));
                return b2Var;
            case 27:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj2;
                p24.b1 b1Var2 = (p24.b1) obj;
                ((t9) obj3).getClass();
                int i39 = 2;
                if (!(b1Var2 instanceof p24.k)) {
                    i39 = 3;
                    if (!(b1Var2 instanceof p24.r)) {
                        i39 = 4;
                        if (!(b1Var2 instanceof p24.d)) {
                            i39 = 5;
                            if (!(b1Var2 instanceof p24.bd)) {
                                i39 = 6;
                                if (!(b1Var2 instanceof p24.m)) {
                                    i39 = 7;
                                    if (!(b1Var2 instanceof p24.c)) {
                                        i39 = 8;
                                        if (!(b1Var2 instanceof p24.b3)) {
                                            i39 = 9;
                                            if (!(b1Var2 instanceof p24.bj)) {
                                                i39 = 10;
                                                if (!(b1Var2 instanceof p24.b4)) {
                                                    i39 = 11;
                                                    if (!(b1Var2 instanceof p24.bh)) {
                                                        i39 = 12;
                                                        if (!(b1Var2 instanceof p24.n)) {
                                                            i39 = 13;
                                                            if (!(b1Var2 instanceof p24.s)) {
                                                                i39 = 14;
                                                                if (!(b1Var2 instanceof p24.g)) {
                                                                    i39 = 15;
                                                                    if (!(b1Var2 instanceof p24.q)) {
                                                                        i39 = 16;
                                                                        if (!(b1Var2 instanceof p24.w)) {
                                                                            i39 = 0;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (i39 != 0) {
                    String strC = c70.dl.C(i39);
                    Integer num7 = (Integer) linkedHashMap.get(c70.dl.C(i39));
                    linkedHashMap.put(strC, Integer.valueOf((num7 != null ? num7.intValue() : 0) + 1));
                }
                return b2Var;
            case 28:
                return (p69.g) ((d98.cs) obj3).B1.invoke(new k32.d5(((d03) obj2).B), (String) obj);
            default:
                List list2 = (List) obj2;
                if (((zw) obj3).D.isEmpty()) {
                    d07 d07VarM = d08.M(d98.cx.BJ(list2));
                    z10 = p70.q.H(d07VarM != null ? d75.BN(d07VarM) : null, obj);
                }
                return Boolean.valueOf(z10);
        }
    }
}
