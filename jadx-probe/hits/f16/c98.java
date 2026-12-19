package f16;

import com.anthropic.claude.code.remote.bottomsheet.CodeRemoteBottomSheetDestination;
import com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination;
import com.anthropic.claude.code.remote.navigation.CodeSessionOverview;
import com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat;
import com.anthropic.router.model.Destination;
import j18.f01;
import j18.f26;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c98 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ c98(f36.rt rtVar, List list, p69.j jVar, ArrayList arrayList) {
        this.CF = (byte) 28;
        this.CH = rtVar;
        this.CG = list;
        this.CJ = jVar;
        this.CK = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:195:0x0792  */
    /* JADX WARN: Code duplicated, block: B:71:0x023b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        int i;
        com.anthropic.claude.api.errors.b bVar;
        boolean z;
        j18.bj9 bj9Var;
        byte b = this.CF;
        h14.gl glVar = h14.gl.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CK;
        Object obj3 = this.CJ;
        Object obj4 = this.CH;
        Object obj5 = this.CG;
        k42.b2 b2Var2 = null;
        int i24 = 0;
        p69.b bVar2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Class cls = null;
        int i39 = 0;
        switch (b) {
            case 0:
                f34.d0 d0Var = (f34.d0) obj4;
                f34.cd cdVar = (f34.cd) obj3;
                Throwable th = (Throwable) obj;
                p52.b7.BG((List) obj5, new c99((k42.t) obj2, (byte) 0), true);
                if (th != null) {
                    d0Var.CG(cdVar);
                }
                return b2Var;
            case 1:
                g16.b2 b2Var3 = (g16.b2) obj4;
                f34.qv qvVar = (f34.qv) b2Var3.G(f34.qv.class, null);
                c68.b1 b1Var = (c68.b1) b2Var3.G(c68.b1.class, null);
                d23.bb bbVar = (d23.bb) b2Var3.G(d23.bb.class, null);
                bk2 bk2Var = new bk2((g66.bg) obj3, (byte) 1);
                j10.f2 f2Var = (j10.f2) b2Var3.G(j10.f2.class, null);
                f86.k kVar = (f86.k) b2Var3.G(f86.k.class, null);
                j10.ms msVar = (j10.ms) b2Var3.G(j10.ms.class, null);
                j16.bt btVar = (j16.bt) b2Var3.G(j16.bt.class, null);
                i73.g gVar = (i73.g) b2Var3.G(i73.g.class, null);
                i73.h hVar = (i73.h) b2Var3.G(i73.h.class, null);
                j11.c7 c7Var = (j11.c7) b2Var3.G(j11.c7.class, null);
                j11.c8 c8Var = (j11.c8) b2Var3.G(j11.c8.class, null);
                i11.g gVar2 = (i11.g) b2Var3.G(i11.g.class, null);
                Set set = d12.b2.C;
                f33.ft ftVar = new f33.ft(gVar2, "cowork");
                g21.k kVar2 = (g21.k) b2Var3.G(g21.k.class, null);
                f34.f2 f2Var2 = (f34.f2) b2Var3.G(f34.f2.class, null);
                g66.bg bgVar = (g66.bg) b2Var3.G(g66.bg.class, null);
                d44.w wVar = new d44.w();
                wVar.B = f2Var2;
                wVar.D = bgVar;
                h9.bs bsVar = h9.bs.CL;
                f33.hw hwVar = new f33.hw(kVar2, wVar, (byte) 26);
                f75.q qVar = h9.dl.B;
                wVar.F = new h9.b3(bsVar, hwVar);
                wVar.G = new q00.d();
                cr6 cr6Var = new cr6((String) obj5, qvVar, b1Var, bbVar, bk2Var, f2Var, kVar, msVar, btVar, gVar, hVar, c7Var, c8Var, ftVar, wVar, (g12.z) b2Var3.G(g12.z.class, null), (g62.c) b2Var3.G(g62.c.class, null), (g36.r) b2Var3.G(g36.r.class, null), (g73.b) b2Var3.G(g73.b.class, null), (g12.j) b2Var3.G(g12.j.class, null), (cr2) obj);
                l01.bt.F((l01.bd) obj2, "instructions", new cq5(cr6Var, (byte) 4));
                return cr6Var;
            case 2:
                j18.ds8 ds8Var = (j18.ds8) obj5;
                df1 df1Var = (df1) obj4;
                f33.wp wpVar = (f33.wp) obj3;
                String str = wpVar.JX;
                p69.g gVar3 = (p69.g) obj2;
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue()) {
                    if ((ds8Var instanceof j18.ds7) && ((j18.ds7) ds8Var).B && !df1Var.K8.N(df1Var.CG.C, str)) {
                        p92.k kVar3 = df1Var.M7;
                        String strB8 = wpVar.K0;
                        if (strB8 == null) {
                            strB8 = ((f33.wr) df1Var.LX.getValue()).B;
                        }
                        c50 c50Var = new c50(df1Var, wpVar, (byte) 19);
                        int i100 = f27.bv.C;
                        g35.h hVar2 = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14091f);
                        if (strB8.length() > 48) {
                            if (47 < strB8.length()) {
                                i = Character.isHighSurrogate(strB8.charAt(46)) ? 46 : 47;
                            }
                            strB8 = e8.l.B8(p79.x.FJ(p79.x.F8(strB8, i)).toString(), "…");
                        }
                        kVar3.G(new f27.bx(new k42.b(new k42.h(hVar2, p52.v.S(strB8), k42.p.CG, b2Var2, i24, objArr == true ? 1 : 0, 56), R.string._0_resource_name_obfuscated_res_0x7f140920, c50Var, (g35.h) null, (List) null, (Object) null, 120)));
                    }
                } else if (!(ds8Var instanceof j18.ds6) && !df1Var.PS().BX(str)) {
                    df1Var.MJ.G(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140927), null, null, null, 0, 30));
                }
                if (df1Var.PL().F() != null) {
                    p90.b9.BF(df1Var.CF, null, 0, new dc2(df1Var, (byte) 24), 3);
                }
                gVar3.invoke(bool);
                return b2Var;
            case 3:
                g16.b2 b2Var4 = (g16.b2) obj5;
                dg0 dg0Var = (dg0) obj3;
                f34.d0 d0Var2 = (f34.d0) b2Var4.G(f34.d0.class, null);
                f33.w6 w6Var = (f33.w6) b2Var4.G(f33.w6.class, null);
                return new df1(dg0Var, (j10.nl) b2Var4.G(j10.nl.class, null), (j10.ct) b2Var4.G(j10.ct.class, null), (j10.b6) b2Var4.G(j10.b6.class, null), (j10.h9) b2Var4.G(j10.h9.class, null), (j10.qp) b2Var4.G(j10.qp.class, null), (f31.k8) b2Var4.G(f31.k8.class, null), (g12.z) b2Var4.G(g12.z.class, null), (g30.h) b2Var4.G(g30.h.class, null), d0Var2, new e98.bk(new df2(d0Var2, dg0Var, objArr3 == true ? 1 : 0), w6Var), new f33.w5(new df2(d0Var2, dg0Var, (byte) 1), w6Var), (f33.bk1) b2Var4.G(f33.bk1.class, null), (f33.b70) b2Var4.G(f33.b70.class, null), (f33.fx) b2Var4.G(f33.fx.class, null), (f0) b2Var4.G(f0.class, null), (fz) b2Var4.G(fz.class, null), (g66.bg) b2Var4.G(g66.bg.class, null), (f33.bx9) b2Var4.G(f33.bx9.class, null), (c68.b1) b2Var4.G(c68.b1.class, null), (g62.c) b2Var4.G(g62.c.class, null), (f34.mb) b2Var4.G(f34.mb.class, null), (f34.dd) b2Var4.G(f34.dd.class, null), (g12.j) b2Var4.G(g12.j.class, null), (c72.bb) b2Var4.G(c72.bb.class, null), (f33.dg7) b2Var4.G(f33.dg7.class, null), (c1) b2Var4.G(c1.class, null), f93.h.B5((h42.h) b2Var4.G(h42.h.class, null)), (h34.fx) b2Var4.G(h34.fx.class, null), new c6.k((h34.dx) b2Var4.G(h34.dx.class, null), (byte) 22), (g33.n) b2Var4.G(g33.n.class, null), (g36.r) b2Var4.G(g36.r.class, null), new fs(b2Var4, (byte) 11), new fs(b2Var4, (byte) 12), (f33.wr) obj2, new cb3(1, (k55.n) obj4, cls, "", "93630320691a", i39, (byte) 29), new dc6(0, (g29.d) b2Var4.G(g29.d.class, null), null, "", "23c3b6d4d5a3", objArr2 == true ? 1 : 0, (byte) 3));
            case 4:
                f44.lk lkVar = (f44.lk) obj5;
                p69.g gVar4 = (p69.g) obj4;
                p90.b8 b8Var = (p90.b8) obj3;
                g12.j jVar = (g12.j) obj2;
                String str2 = (String) obj;
                if (lkVar == null || !lkVar.D()) {
                    gVar4.invoke(str2);
                } else {
                    p90.b9.BF(b8Var, null, 0, new f14.r((Object) jVar, (Object) lkVar, (Object) gVar4, str2, (byte) 25), 3);
                }
                return b2Var;
            case 5:
                i62.cs csVar = (i62.cs) obj5;
                p6 p6Var = (p6) obj4;
                h14.h3 h3Var = (h14.h3) obj3;
                p69.g gVar5 = (p69.g) obj2;
                c70.vh vhVar = (c70.vh) obj;
                if (csVar == null || !csVar.D()) {
                    gVar5.invoke(vhVar);
                } else {
                    p6Var.B07.B1();
                    h3Var.X(new CodeRemoteBottomSheetDestination.BuyCredits(vhVar));
                }
                return b2Var;
            case 6:
                p69.j jVar2 = (p69.j) obj5;
                f33.z1 z1Var = (f33.z1) obj4;
                h14.h3 h3Var2 = (h14.h3) obj3;
                h9.c6 c6Var = (h9.c6) obj2;
                j18.w5 w5Var = (j18.w5) obj;
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    c6Var.setValue(Boolean.TRUE);
                    jVar2.invoke(w5Var, z1Var);
                    h3Var2.D();
                }
                return b2Var;
            case 7:
                f19.h2 h2Var = (f19.h2) obj4;
                p69.j jVar3 = (p69.j) obj3;
                j18.w5 w5Var2 = (j18.w5) obj;
                ((h9.c6) obj2).setValue(null);
                g3.l.D((g3.w) obj5);
                if (h2Var instanceof f19.gz) {
                    ((f19.gz) h2Var).CF.invoke(w5Var2);
                } else {
                    jVar3.invoke(w5Var2, Boolean.FALSE);
                }
                return b2Var;
            case 8:
                p6 p6Var2 = (p6) obj5;
                p6Var2.B80.add(obj4);
                return new d54.bh7((k51.bk) obj3, p6Var2, obj4, (h9.c6) obj2);
            case 9:
                f34.sv svVar = (f34.sv) obj;
                ((h9.c6) obj2).setValue(svVar);
                ((p69.g) obj5).invoke(svVar);
                ((h14.h3) obj4).W((CloudSessionsSheetDestination) obj3);
                return b2Var;
            case 10:
                f20.bf bfVar = (f20.bf) obj5;
                List list = bfVar.C;
                ((e6.b1) obj).F(list.size(), new c51(new f19.h7((byte) 20), list, (byte) 22), new f19.c(list, (byte) 19), new i9.d(2039820996, new d55.j0(list, (Map) obj4, bfVar, (String) obj3, (p69.g) obj2, (byte) 3), true));
                return b2Var;
            case 11:
                CodeSessionOverview codeSessionOverview = (CodeSessionOverview) obj3;
                f34.d0 d0Var3 = (f34.d0) obj4;
                fz fzVar = (fz) obj2;
                Destination destinationBV = (Destination) obj;
                e58.bp bpVar = ((k58.bb) obj5).L;
                OpensBesideProjectChat opensBesideProjectChat = destinationBV instanceof OpensBesideProjectChat ? (OpensBesideProjectChat) destinationBV : null;
                if (opensBesideProjectChat != null) {
                    destinationBV = f04.fs.BV(opensBesideProjectChat, codeSessionOverview, d0Var3, new f17.f(fzVar, fz.class, "isProjectPagesBesideChatEnabled", "isProjectPagesBesideChatEnabled()Z", i24, (byte) 4));
                }
                bpVar.invoke(new l04.d6(destinationBV, (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                return b2Var;
            case 12:
                return new d54.bh7(obj5, obj4, obj3, this.CK, (byte) 5);
            case 13:
                p69.g gVar6 = (p69.g) obj5;
                f26.b6 b6Var = (f26.b6) obj4;
                h14.h3 h3Var3 = (h14.h3) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k42.p pVar = k42.p.CG;
                gVar6.invoke(zBooleanValue ? new k42.h(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1405ab), p52.v.S(b6Var.D()), pVar, b2Var2, i24, bVar2, 56) : new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14059b), pVar, null, null, 0, 28));
                h3Var3.T(glVar, obj2);
                return b2Var;
            case 14:
                f26.b7 b7Var = (f26.b7) obj5;
                h9.c6 c6Var2 = (h9.c6) obj2;
                f34.g6 g6Var = (f34.g6) obj;
                ((h9.c6) obj4).setValue(g6Var);
                ((h9.c6) obj3).setValue(Boolean.FALSE);
                int iIndexOf = b7Var.B().indexOf(g6Var);
                List listT = p52.v.T(Integer.valueOf(iIndexOf), Integer.valueOf(iIndexOf + 1), Integer.valueOf(iIndexOf - 1));
                ArrayList arrayList = new ArrayList();
                Iterator it = listT.iterator();
                while (it.hasNext()) {
                    f34.g6 g6Var2 = (f34.g6) p52.b2.C4(b7Var.B(), ((Number) it.next()).intValue());
                    String str3 = g6Var2 != null ? g6Var2.B : null;
                    if (str3 != null) {
                        arrayList.add(str3);
                    }
                }
                c6Var2.setValue(arrayList);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b2 b2Var5 = (g16.b2) obj2;
                return new f28.j((String) obj5, (c43) obj4, (c70.jt) obj3, (f34.d0) b2Var5.G(f34.d0.class, null), (f33.bk1) b2Var5.G(f33.bk1.class, null), (f33.fx) b2Var5.G(f33.fx.class, null), (g64.k) b2Var5.G(g64.k.class, null), (g12.j) b2Var5.G(g12.j.class, null), (f0) b2Var5.G(f0.class, null), (j10.d8) b2Var5.J(j10.d8.class, null), (f33.fw) b2Var5.J(f33.fw.class, null));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                f31.g3 g3Var = (f31.g3) obj4;
                q02.b3 b3VarCD = f04.fh.CD((g62.c) obj5);
                q02.q qVar2 = q02.s.Companion;
                long jLongValue = ((Number) ((h9.c6) obj2).getValue()).longValue();
                qVar2.getClass();
                g3Var.W.setValue(m90.kb.BB(new q02.z(q02.q.B(jLongValue), (q02.b1) obj), b3VarCD));
                g3Var.B5();
                ((p69.b) obj3).invoke();
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h14.h3 h3Var4 = (h14.h3) obj4;
                ((f31.dm) obj5).BD((j18.tl) obj);
                h3Var4.T(glVar, (f31.hj) obj3);
                h3Var4.W(f31.hj.CP);
                k51.jh.D(((f31.hk) obj2).B, false, false, null, 15);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                f26 f26Var = (f26) obj5;
                f31.dm dmVar = (f31.dm) obj4;
                f01 f01Var = (f01) obj3;
                c70.ld ldVar = (c70.ld) obj2;
                d27.d dVar = (d27.d) obj;
                if (f26Var != null) {
                    dmVar.BN(f01Var, f26Var, ldVar, dVar);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p69.g gVar7 = (p69.g) obj5;
                c68.b1 b1Var2 = (c68.b1) obj4;
                c70.ld ldVar2 = (c70.ld) obj3;
                f31.fz fzVar2 = (f31.fz) obj;
                if (fzVar2 != ((f31.fz) ((h9.c6) obj2).getValue())) {
                    gVar7.invoke(fzVar2);
                    c68.m.H(b1Var2, new c70.l8(ldVar2, fzVar2.CH, (byte) 7));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                f33.bs bsVar2 = (f33.bs) obj5;
                p51.k kVar4 = (p51.k) obj4;
                String str4 = (String) obj3;
                p69.b bVar3 = (p69.b) obj2;
                d27.g gVar8 = (d27.g) obj;
                if (gVar8 instanceof d27.f) {
                    bsVar2.B(kVar4, new f33.b10(str4));
                } else {
                    d27.b bVar4 = gVar8 instanceof d27.b ? (d27.b) gVar8 : null;
                    String strR = null;
                    if (bVar4 != null && (bVar = bVar4.CG) != null) {
                        strR = bVar.R();
                    }
                    if (p70.q.H(strR, "card_changed")) {
                        bsVar2.B(kVar4, f33.b07.CH);
                    } else {
                        i93.m.BK((d27.d) gVar8, "Card press failed", null, 14);
                        bsVar2.B(kVar4, f33.b08.CH);
                        bVar3.invoke();
                    }
                }
                return b2Var;
            case 21:
                f33.kn knVar = (f33.kn) obj5;
                f33.kl klVar = (f33.kl) obj2;
                c72.bb.D(knVar.B, (c72.h) obj4, (c72.c2) obj, (String) obj3, klVar.F, d26.g.F(klVar.H), null, knVar.G, null, null, null, null, null, null, null, 16288);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                f33.b20 b20Var = (f33.b20) obj5;
                f33.bj5 bj5Var = (f33.bj5) obj4;
                f15.s6 s6Var = (f15.s6) obj3;
                f33.db5 db5Var = (f33.db5) obj2;
                d27.g gVar9 = (d27.g) obj;
                if (!(gVar9 instanceof d27.f)) {
                    d27.d dVar2 = (d27.d) gVar9;
                    i93.m.BK(dVar2, "Decision answer failed", null, 14);
                    b20Var.G.invoke(new g35.h(f33.l5.B(dVar2, db5Var.B.B1)));
                } else if (((d27.f) gVar9).CG == null && b20Var.J() && b20Var.G() == bj5Var) {
                    s6Var.invoke();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                HashSet hashSet = (HashSet) obj4;
                f33.bj5 bj5Var2 = (f33.bj5) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                j18.bj9 bj9Var2 = (j18.bj9) obj;
                String str5 = bj9Var2.JX;
                if ((e81.c9.H(str5, (Set) obj5) || hashSet.contains(new j18.h9(str5))) && bj5Var2.BM(bj9Var2) && !bj9Var2.KG && !linkedHashSet.contains(new j18.h9(str5))) {
                    z = bj5Var2.C2.contains(new j18.h9(str5));
                }
                return Boolean.valueOf(z);
            case 24:
                f33.c64 c64Var = (f33.c64) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                d54.qb qbVar = (d54.qb) obj2;
                j18.d59 d59Var = (j18.d59) obj;
                j18.d59 d59VarZM = ((l1) c64Var.K).CG.ZM();
                ((kz) c64Var.L).invoke((d59VarZM == null || !j18.df4.V(d59VarZM, d59Var)) ? i94.bw.BG(d59Var, d59VarZM) : j18.d59.B38(d59VarZM, null, d59Var.D, null, null, 0, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 0, null, null, -5, 32767));
                ((zq) c64Var.Q).C(str6, str7, d59Var.JX);
                qbVar.invoke();
                return b2Var;
            case 25:
                HashMap map = (HashMap) obj4;
                f33.bx7 bx7Var = (f33.bx7) obj2;
                int iIntValue = ((Integer) obj).intValue();
                j18.h9 h9Var = new j18.h9(((f33.d57) ((ArrayList) obj5).get(iIntValue)).JX);
                String str8 = h9Var.B;
                if (((ArrayList) obj3).get(iIntValue) == null || e81.c9.H(str8, bx7Var.D)) {
                    h9Var = null;
                }
                String str9 = h9Var != null ? h9Var.B : null;
                if (str9 != null) {
                    return (p80.n) map.get(new j18.h9(new j18.h9(str9).B));
                }
                return null;
            case 26:
                ArrayList arrayList2 = (ArrayList) obj4;
                j18.bj9 bj9Var3 = (j18.bj9) obj3;
                Set set2 = (Set) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                j18.bj9 bj9Var4 = (j18.bj9) ((e77.f) obj5).invoke(new j18.h9(((f33.d57) arrayList2.get(iIntValue2)).JX));
                boolean z8 = false;
                if (bj9Var4 != null && f07.b5.B0(bj9Var4, bj9Var3, set2.contains(new j18.h9(((f33.d57) arrayList2.get(iIntValue2)).JX)))) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 27:
                ArrayList arrayList3 = (ArrayList) obj5;
                e77.f fVar = (e77.f) obj4;
                j18.bj9 bj9Var5 = (j18.bj9) obj3;
                LinkedHashSet linkedHashSet2 = (LinkedHashSet) obj2;
                int iIntValue3 = ((Integer) obj).intValue();
                boolean z10 = false;
                if (((f33.d57) arrayList3.get(iIntValue3)).K6 == 0 && (bj9Var = (j18.bj9) fVar.invoke(new j18.h9(((f33.d57) arrayList3.get(iIntValue3)).JX))) != null && f07.b5.B0(bj9Var, bj9Var5, linkedHashSet2.contains(new j18.h9(((f33.d57) arrayList3.get(iIntValue3)).JX)))) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 28:
                f36.rt rtVar = (f36.rt) obj4;
                List list2 = (List) obj5;
                p69.j jVar4 = (p69.j) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                if (k67.fq.F == null && rtVar != null) {
                    rtVar.B = list2;
                }
                jVar4.invoke(arrayList4, num);
                return b2Var;
            default:
                p83.j<b31> jVar5 = (p83.j) obj5;
                p69.b bVar5 = (p69.b) obj4;
                e6.b1 b1Var3 = (e6.b1) obj;
                b1Var3.F(((p52.b) jVar5).B(), new f36.jq(new f36.h7((byte) 14), jVar5), new f36.jq(jVar5), new i9.d(802480018, new d72.fz(jVar5, jVar5, (String) obj3, (p80.n) obj2, (byte) 10), true));
                if (bVar5 != null && !jVar5.isEmpty()) {
                    for (b31 b31Var : jVar5) {
                        if (!b31Var.K1 && b31Var.K2) {
                            e6.b1.D(b1Var3, null, null, new i9.d(2045832472, new d51.br(bVar5, (byte) 27), true), 3);
                        }
                    }
                }
                return b2Var;
        }
    }

    public /* synthetic */ c98(k58.bb bbVar, CodeSessionOverview codeSessionOverview, f34.d0 d0Var, fz fzVar) {
        this.CF = (byte) 11;
        this.CG = bbVar;
        this.CJ = codeSessionOverview;
        this.CH = d0Var;
        this.CK = fzVar;
    }

    public /* synthetic */ c98(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }
}
