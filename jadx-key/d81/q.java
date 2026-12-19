package d81;

import c91.c1;
import com.anthropic.voice.VoiceError;
import d89.lg;
import d92.bt;
import d98.d05;
import d98.d07;
import d98.d75;
import e00.k7;
import e00.l7;
import e4.dc;
import e65.bz;
import f04.dp;
import f04.ds;
import f44.ll;
import f44.p7;
import f88.jp;
import f88.qs;
import f88.rn;
import f88.sm;
import f88.t0;
import h0.kt;
import h14.g1;
import j18.bl9;
import java.util.ArrayList;
import java.util.List;
import k56.cr;
import l09.g4;
import l09.g8;
import l09.gf;
import l09.lq;
import l09.lr;
import l19.s1;
import l19.s2;
import l19.s4;
import l19.s7;
import okhttp3.OkHttpClient;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements p69.j {
    public final /* synthetic */ byte CF;

    public /* synthetic */ q(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v24 j18.bl9) = (r3v23 j18.bl9), (r3v26 j18.bl9) binds: [B:32:0x00bc, B:39:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) throws VoiceError.Unsupported {
        c1 c1VarD;
        String str;
        byte b = 1;
        switch (this.CF) {
            case 0:
                ((Integer) obj2).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj);
                bfVar.CD(-1214240701);
                c26.v vVar = (c26.v) g17.b.C(c26.v.class, bfVar);
                bfVar.Z(false);
                return vVar;
            case 1:
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    float f = h13.q.B;
                    kt.C("Conversation ID", null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, h13.q.J(mVar), mVar, 6, 0, 131070);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 2:
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar2, e4.q.B8(cr.B3(j6.s.CF, true), 12.0f, 0.0f, 2), dc.B(e4.q.B, j6.c.JZ, mVar2, 48));
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f0, mVar2);
                    j93.b3 b3Var = j93.b4.B;
                    kt.C(strS, null, j93.b4.B(mVar2).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar2).W.B.N, mVar2, 0, 0, 131066);
                    ((h9.bf) mVar2).Z(true);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 3:
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    g98.j.D(g98.d.F.LB, null, null, null, 0L, mVar3, 48, 28);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return p51.b2.B;
            case 4:
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1422b5, mVar4);
                    j93.b3 b3Var2 = j93.b4.B;
                    kt.C(strS2, e4.q.B7(j6.s.CF, 16.0f, 10.0f), j93.b4.B(mVar4).B.BL(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar4).W.B.N, mVar4, 48, 0, 131064);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 5:
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    dp.C(mVar5, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 6:
                return new RuntimeException(i3.b.BK((p77.c) obj).concat(" (message withheld)"), (Throwable) obj2);
            case 7:
                OkHttpClient okHttpClient = (OkHttpClient) obj;
                lq lqVar = new lq();
                ((p69.g) obj2).invoke(lqVar);
                p80.h hVar = p80.j.CG;
                p80.m mVar6 = p80.m.MILLISECONDS;
                long jW = p80.l.W(500, mVar6);
                if (p80.j.Z(lqVar.D)) {
                    throw l11.r.C("WebRtcTransportOptions.udpHeadStart cannot be negative.");
                }
                f4.cr crVar = lqVar.J;
                p80.j jVar = lqVar.C;
                s2 s2Var = jVar != null ? new s2(com.anthropic.voice.f.B(jVar.CF, "resendWait"), (Integer) crVar.G, (Integer) crVar.H) : null;
                p80.j jVar2 = lqVar.F;
                Integer numValueOf = jVar2 != null ? Integer.valueOf(com.anthropic.voice.f.B(jVar2.CF, "lateTcpAfter")) : null;
                l32.w wVarC8 = l32.b0.C8(lqVar.B);
                lr lrVar = new lr();
                lrVar.C = lqVar.H;
                l32.b2 b2Var = new l32.b2(wVarC8, new l31.s(lrVar, okHttpClient, 28), lqVar.B);
                l32.b2.J(b2Var, s7.B38((s7) b2Var.G.CG, s2Var, null, null, null, null, false, false, null, 510), null, null, null, 14);
                long j = lqVar.D;
                p80.j jVar3 = new p80.j(j);
                if (p80.j.M(j, jW)) {
                    jVar3 = null;
                }
                l32.b2.J(b2Var, null, jVar3 != null ? Integer.valueOf((int) p76.v.M(p80.j.B6(jVar3.CF, mVar6), -2147483648L, 2147483647L)) : null, null, null, 13);
                l32.b2.J(b2Var, null, null, numValueOf, null, 11);
                l32.b2.J(b2Var, s7.B38((s7) b2Var.G.CG, null, null, null, null, null, lqVar.G, false, null, 479), null, null, null, 14);
                Integer num = (Integer) crVar.J;
                l32.b2.J(b2Var, s7.B38((s7) b2Var.G.CG, null, null, null, null, num != null ? new s1(num.intValue()) : null, false, false, null, 495), null, null, null, 14);
                l32.b2.J(b2Var, s7.B38((s7) b2Var.G.CG, null, null, null, null, null, false, crVar.B, null, 447), null, null, null, 14);
                l32.b2.J(b2Var, s7.B38((s7) b2Var.G.CG, null, null, null, null, null, false, false, (Integer) crVar.K, 383), null, null, null, 14);
                l32.b2.J(b2Var, null, null, null, l32.z.B38((l32.z) b2Var.G.CK, null, null, null, crVar.C, false, false, 239), 7);
                l32.b2.J(b2Var, null, null, null, l32.z.B38((l32.z) b2Var.G.CK, null, null, null, 0, crVar.D, false, 223), 7);
                l32.b2.J(b2Var, null, null, null, l32.z.B38((l32.z) b2Var.G.CK, (g8) crVar.M, null, null, 0, false, false, 254), 7);
                l32.b2.J(b2Var, null, null, null, l32.z.B38((l32.z) b2Var.G.CK, null, (g4) crVar.N, null, 0, false, false, 253), 7);
                l32.b2.J(b2Var, null, null, null, l32.z.B38((l32.z) b2Var.G.CK, null, null, (Integer) crVar.L, 0, false, false, 251), 7);
                l32.b2.J(b2Var, null, null, null, l32.z.B38((l32.z) b2Var.G.CK, null, null, null, 0, false, false, 247), 7);
                l32.b2.J(b2Var, null, null, null, l32.z.B38((l32.z) b2Var.G.CK, null, null, null, 0, false, crVar.F, 191), 7);
                gf gfVar = (gf) crVar.P;
                b2Var.F = gfVar != null ? new s4(gfVar.B, gfVar.C, gfVar.D, gfVar.F, 888) : null;
                return b2Var;
            case 8:
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14113e, mVar7);
                    j93.b3 b3Var3 = j93.b4.B;
                    kt.C(strS3, n1.x.C(j6.s.CF, false, (p69.g) g51.r.C(mVar7, false, new bt(b))), j93.b4.B(mVar7).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar7).W.B.N, mVar7, 0, 0, 131064);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 9:
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    ds.D(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1422b8, mVar8), null, 0L, 0L, null, null, null, false, mVar8, 0, 1022);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return p51.b2.B;
            case 10:
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    h02.m.B(null, h02.s.CL, 0L, false, false, mVar9, 48, 29);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return p51.b2.B;
            case 11:
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    h02.m.B(null, h02.s.CL, 0L, false, false, mVar10, 48, 29);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return p51.b2.B;
            case 12:
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                return p51.b2.B;
            case 13:
                ((Integer) obj).getClass();
                return d75.BN((d05) obj2);
            case 14:
                ((Integer) obj).getClass();
                return d75.BN((d07) obj2);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Boolean) obj2).getClass();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(((lg) obj) == ((lg) obj2));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.m mVar11 = (h9.m) obj;
                if (!g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar11).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    g1.B.B(0, 3072, 6, mVar12, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140d22, mVar12));
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.TRUE;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((Integer) obj2).getClass();
                return p51.b2.B;
            case 21:
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    g99.f.F(g98.d.F.FN, null, null, mVar13, 0, 6);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return null;
            case 24:
                e65.c1 c1Var = (e65.c1) obj;
                return e65.c1.B38(c1Var, ll.BZ((p69.j) obj2, c1Var.C, p7.CG));
            case 25:
                p7 p7Var = p7.CG;
                List<k09.lq> list = (List) obj;
                p69.j jVar4 = (p69.j) obj2;
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                for (k09.lq lqVar2 : list) {
                    String str2 = lqVar2.C;
                    String strBZ = str2 != null ? ll.BZ(jVar4, str2, p7Var) : null;
                    String str3 = lqVar2.D;
                    String strBZ2 = str3 != null ? ll.BZ(jVar4, str3, p7Var) : null;
                    String str4 = lqVar2.G;
                    String strBZ3 = null;
                    if (str4 != null) {
                        strBZ3 = ll.BZ(jVar4, str4, p7Var);
                    }
                    arrayList.add(k09.lq.B(lqVar2, null, strBZ, strBZ2, strBZ3, 233));
                }
                return arrayList;
            case 26:
                return ll.BZ((p69.j) obj2, (String) obj, p7.CG);
            case 27:
                return ll.BZ((p69.j) obj2, (String) obj, p7.CG);
            case 28:
                p7 p7Var2 = p7.CG;
                e65.bm bmVar = (e65.bm) obj;
                p69.j jVar5 = (p69.j) obj2;
                f88.b3 b3Var4 = bmVar.KB;
                c1 c1Var2 = bmVar.K0;
                String str5 = bmVar.CJ;
                String strBZ4 = str5 != null ? ll.BZ(jVar5, str5, p7Var2) : null;
                c1 c1Var3 = bmVar.CP;
                c1 c1VarD2 = c1Var3 != null ? l7.D(c1Var3, jVar5) : null;
                c1 c1Var4 = bmVar.JX;
                c1 c1VarD3 = c1Var4 != null ? l7.D(c1Var4, jVar5) : null;
                if ((c1Var2 instanceof c91.h) && bmVar.NL() == f88.b8.CH) {
                    c91.h hVar2 = (c91.h) c1Var2;
                    Integer num2 = b3Var4 != null ? b3Var4.T : null;
                    String str6 = hVar2.C;
                    if (num2 != null) {
                        c1VarD = c91.h.B38(hVar2, ll.BZ(jVar5, str6, ll.BJ(num2)));
                    } else {
                        bl9 bl9VarB0 = i90.l.B0(str6);
                        if (bl9VarB0 == null) {
                            String str7 = hVar2.C;
                            String strF5 = p79.x.F5(str7, '\n', str7);
                            if (!hVar2.F) {
                                strF5 = null;
                            }
                            bl9VarB0 = strF5 != null ? i90.l.B0(strF5) : null;
                            if (bl9VarB0 == null) {
                                c1VarD = c91.h.B38(hVar2, (String) jVar5.invoke(hVar2.C, p7.CJ));
                            } else {
                                str = (String) jVar5.invoke(bl9VarB0.C, ll.BJ(Integer.valueOf(bl9VarB0.B)));
                                c1VarD = hVar2;
                                if (!p70.q.H(str, bl9VarB0.C)) {
                                    c1VarD = c91.h.B38(hVar2, new bl9(bl9VarB0.B, str).B38());
                                }
                            }
                        } else {
                            str = (String) jVar5.invoke(bl9VarB0.C, ll.BJ(Integer.valueOf(bl9VarB0.B)));
                            c1VarD = hVar2;
                            if (!p70.q.H(str, bl9VarB0.C)) {
                                c1VarD = c91.h.B38(hVar2, new bl9(bl9VarB0.B, str).B38());
                            }
                        }
                    }
                } else {
                    c1VarD = c1Var2 != null ? l7.D(c1Var2, jVar5) : null;
                }
                qs qsVar = bmVar.K1;
                qs qsVarF = qsVar != null ? l7.F(qsVar, jVar5) : null;
                sm smVar = bmVar.K2;
                sm smVarG = smVar != null ? l7.G(smVar, jVar5) : null;
                bz bzVar = bmVar.KF;
                bz bzVarB38 = null;
                if (bzVar != null) {
                    List<f88.b3.b> list2 = bzVar.C;
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
                    for (f88.b3.b bVar : list2) {
                        arrayList2.add(new f88.b3.b(bVar.B, ll.BZ(jVar5, bVar.C, p7Var2), bVar.D, bVar.F, bVar.G, bVar.H, bVar.J, bVar.K));
                    }
                    bzVarB38 = bz.B38(bzVar, arrayList2, 5);
                }
                f88.b3 b3VarB = null;
                if (b3Var4 != null) {
                    jp jpVar = b3Var4.D;
                    jp jpVar2 = jpVar != null ? new jp(ll.BZ(jVar5, jpVar.B, p7Var2), jpVar.C) : null;
                    String str8 = b3Var4.B6;
                    String strBZ5 = str8 != null ? ll.BZ(jVar5, str8, p7Var2) : null;
                    t0 rnVar = b3Var4.H;
                    rn rnVar2 = rnVar instanceof rn ? (rn) rnVar : null;
                    if (rnVar2 != null) {
                        List<rn.c> list3 = rnVar2.D;
                        ArrayList arrayList3 = new ArrayList(p52.b3.B5(list3, 10));
                        for (rn.c cVar : list3) {
                            arrayList3.add(new rn.c(ll.BZ(jVar5, cVar.B, p7Var2), cVar.C, cVar.D));
                        }
                        rnVar = new rn(rnVar2.B, rnVar2.C, arrayList3, rnVar2.F);
                    }
                    b3VarB = f88.b3.B(b3Var4, jpVar2, rnVar, null, null, null, strBZ5, null, -268435493, 127);
                }
                return e65.bm.B(bmVar, null, strBZ4, null, null, null, null, c1VarD2, c1VarD3, c1VarD, qsVarF, smVarG, null, null, false, false, false, false, b3VarB, null, bzVarB38, null, false, 1054852327);
            default:
                List<k7> list4 = (List) obj;
                p69.j jVar6 = (p69.j) obj2;
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(list4, 10));
                for (k7 k7Var : list4) {
                    e89.q qVar = k7Var.B;
                    e89.q qVar2 = null;
                    if (qVar != null) {
                        qVar2 = new e89.q(qVar.JZ, qVar.JX, qVar.K1, ll.BZ(jVar6, qVar.K0, p7.CG));
                    }
                    arrayList4.add(new k7(qVar2, k7Var.C));
                }
                return arrayList4;
        }
    }
}
