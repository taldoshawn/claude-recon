package f04;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import c61.bm3;
import c61.bm6;
import c61.bs6;
import c61.cc0;
import c61.cg2;
import c61.cg4;
import c61.cg6;
import c61.ch6;
import c61.d08;
import c61.d46;
import c61.dt4;
import c61.dt8;
import c61.f30;
import c61.lv;
import c70.jt;
import c70.n8;
import com.anthropic.claude.api.result.NotSentAfterCheckException;
import com.anthropic.claude.conversation.bardhub.GivenBack;
import com.anthropic.claude.networking.rpc.contract.ConnectException;
import com.anthropic.claude.networking.sse.SseStreamException;
import d37.hw;
import d54.n2;
import d55.lm;
import d71.pj;
import d72.p1;
import d98.cw6;
import d98.n9;
import e52.gh;
import f15.gb;
import f16.bl1;
import f16.c41;
import f16.c43;
import f16.c50;
import f16.cn4;
import f16.cn8;
import f16.cr8;
import f16.ht;
import f16.hv;
import f16.jk;
import f19.jg;
import f19.jh;
import f19.jj;
import f33.b27;
import f33.b28;
import f33.b29;
import f33.b30;
import f33.bt7;
import f33.c96;
import f33.cv0;
import f33.cv2;
import f33.cv3;
import f33.dc6;
import f33.dc7;
import f33.dc8;
import f33.dc9;
import f33.dd1;
import f33.pd;
import f36.b83;
import f36.hc;
import f36.wh;
import f41.kn;
import f60.g5;
import f60.jb;
import f60.jl;
import f60.jn;
import f62.jc;
import f88.k1;
import f88.k3;
import f88.ld;
import f88.mh;
import f88.mn;
import f88.mp;
import f88.mr;
import f88.ms;
import f88.mt;
import f88.mv;
import f88.tl;
import h0.kt;
import j18.b94;
import j18.b95;
import j18.b97;
import j18.bc4;
import j18.bc8;
import j18.bf9;
import j18.bj9;
import j18.cv1;
import j18.cz4;
import j18.dr1;
import j18.dr2;
import j18.dr3;
import j18.dr4;
import j18.h9;
import j18.vw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fx {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;
    public static volatile i9.d H;
    public static volatile i9.d J;
    public static volatile i9.d K;

    public static final void B(vw vwVar, boolean z, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1643212252);
        if (g51.d.JC(bfVar, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.G5(bfVar, vwVar, i, i)))))) {
            j6.w wVarB8 = e4.q.B8(k56.cr.C1(e4.dn.H(wVar, 1.0f), z, false, new n1.r(3), null, bVar, 10), 0.0f, 12.0f, 1);
            j6.l lVar = j6.c.JZ;
            byte b = 9;
            g51.h.B(bfVar, wVarB8, e4.dc.B(new e4.m(12.0f, true, new f62.bs(b)), lVar, bfVar, 54));
            e4.m mVar2 = new e4.m(8.0f, true, new f62.bs(b));
            if (1.0f <= 0.0d) {
                e5.b.B("invalid weight; must be greater than zero");
            }
            float f = Float.MAX_VALUE;
            if (1.0f <= Float.MAX_VALUE) {
                f = 1.0f;
            }
            g51.h.B(bfVar, new e4.cj(f, true), e4.dc.B(mVar2, lVar, bfVar, 54));
            String str = vwVar.B;
            n4.bs bsVarK = h13.j.K(z, bfVar);
            j93.b3 b3Var = j93.b4.B;
            long J2 = h13.j.J(z, j93.b4.B(bfVar).B.DR(), bfVar);
            if (1.0f <= 0.0d) {
                e5.b.B("invalid weight; must be greater than zero");
            }
            float f22 = Float.MAX_VALUE;
            if (1.0f <= Float.MAX_VALUE) {
                f22 = 1.0f;
            }
            kt.C(str, new e4.cj(f22, false), J2, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVarK, bfVar, 0, 24960, 110584);
            if (vwVar.D) {
                bfVar.CD(-741348827);
                kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140474, bfVar), null, h13.j.J(z, j93.b4.B(bfVar).B.BQ(), bfVar), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
                bfVar.Z(false);
            } else {
                bfVar.CD(-741087962);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (z) {
                bfVar.CD(-1467900704);
                g98.d dVar = g98.d.F.C9;
                float f59 = h13.q.B;
                g98.j.D(dVar, null, null, g98.l.CJ, h13.q.M(j93.b4.B(bfVar).X, bfVar), bfVar, 3120, 4);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1467652766);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.d3((Object) vwVar, z, (Object) bVar, (Object) wVar, i, (byte) 8);
        }
    }

    public static final j6.w B0(j6.w wVar, g5.b7 b7Var, p90.b8 b8Var) {
        return g0.m.B(wVar, new b83(b7Var, b8Var, (byte) 27));
    }

    public static final void B1(p4.q qVar, Context context, g41.h hVar, g41.k kVar, int i, Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putInt("com.anthropic.claude.notification.HUB_CARD_KEY", (kVar.B + "\n" + kVar.C).hashCode());
        qVar.D(bundle);
        if (kVar.D) {
            b05.bv bvVar = new b05.bv(g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f1417ce), B2(context, kVar, hVar, i, "com.anthropic.claude.action.HUB_PERMISSION_APPROVE", 96));
            bvVar.D = true;
            qVar.C(bvVar.B());
        } else {
            qVar.B(0, g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f1417d3), PendingIntent.getActivity(context, (kVar.B + "\n" + kVar.C).hashCode(), intent, 201326592));
        }
        qVar.B(0, g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f1417d0), B2(context, kVar, hVar, i, "com.anthropic.claude.action.HUB_PERMISSION_DENY", 32));
        p4.bv bvVar2 = new p4.bv("hub_deny_comment", g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f14066e), null, true, 0, new Bundle(), new HashSet());
        b05.bv bvVar3 = new b05.bv(g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f14066f), B2(context, kVar, hVar, i, "com.anthropic.claude.action.HUB_PERMISSION_DENY_WITH_COMMENT", 64));
        f1.V(bvVar3, bvVar2);
        qVar.C(bvVar3.B());
    }

    public static PendingIntent B2(Context context, g41.k kVar, g41.h hVar, int i, String str, int i24) {
        int i39;
        boolean z = (i24 & 32) == 0;
        boolean z8 = (i24 & 64) != 0;
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        Uri uriBuild = new Uri.Builder().scheme("claude-hub-permission").appendPath(kVar.B).appendPath(kVar.C).build();
        uriBuild.getClass();
        intent.setData(uriBuild);
        intent.putExtra("com.anthropic.claude.intent.extra.CHAT_ID", hVar.JX);
        String str2 = hVar.JZ;
        intent.putExtra("com.anthropic.claude.intent.extra.ACCOUNT_ID", str2);
        String str3 = hVar.K0;
        intent.putExtra("com.anthropic.claude.intent.extra.ORGANIZATION_ID", str3);
        intent.putExtra("com.anthropic.claude.intent.extra.HUB_ELICITATION_ID", kVar.B);
        intent.putExtra("com.anthropic.claude.intent.extra.HUB_ASK_NONCE", kVar.C);
        intent.putExtra("com.anthropic.claude.intent.extra.NOTIFICATION_ID", i);
        g39.s sVar = hVar.K5;
        if (sVar != null) {
            intent.putExtra("com.anthropic.claude.intent.extra.FEATURE_CATEGORY", sVar.CF);
        }
        intent.putExtra("android.intent.extra.TITLE", hVar.K1);
        intent.putExtra("android.intent.extra.TEXT", hVar.K2);
        intent.putExtra("com.anthropic.claude.intent.extra.HUB_CAN_APPROVE_FROM_NOTIFICATION", kVar.D);
        intent.putExtra("com.anthropic.claude.intent.extra.HUB_RUNS_IN_ANDROID_APP", kVar.F);
        intent.putExtra("com.anthropic.claude.intent.extra.INCOGNITO_SENT_FROM_MOBILE", hVar.K9);
        intent.putExtra("com.anthropic.claude.intent.extra.MAY_BE_INCOGNITO", hVar.K8);
        if (z) {
            i39 = 33554432;
            if (Build.VERSION.SDK_INT < 31) {
                i39 = 0;
            }
        } else {
            i39 = 67108864;
        }
        int i100 = i39 | 134217728;
        if (!z8) {
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, i100);
            broadcast.getClass();
            return broadcast;
        }
        if (!str.equals("com.anthropic.claude.action.HUB_PERMISSION_APPROVE") || !kVar.F) {
            return g39.b5.D(context, intent, 0, i100, str2, str3);
        }
        g16.m mVar = g16.q.C;
        if ((mVar != null ? (g39.h) mVar.J().J(g39.h.class, null) : null) != null) {
            return g39.b5.F(context, intent, 0, i100);
        }
        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent, i100);
        broadcast2.getClass();
        return broadcast2;
    }

    public static final void B3(g04.bf bfVar) {
        bfVar.D(new f62.dq(new f60.dk(new d27.c(new NotSentAfterCheckException()))));
    }

    public static final g8.g B4(g8.br brVar, g8.g gVar, g8.g gVar2, long j, boolean z) {
        g8.b3 b3Var = brVar.G;
        if (b3Var == null) {
            return f07.b3.BZ(gVar, gVar2);
        }
        int iCompare = brVar.J.compare(Long.valueOf((z ? b3Var.B : b3Var.C).D), Long.valueOf(j));
        g8.g gVar3 = g8.g.CG;
        g8.g gVar4 = g8.g.CH;
        g8.g gVar5 = g8.g.CF;
        g8.g gVar6 = gVar5;
        if (iCompare >= 0) {
            gVar6 = gVar4;
            if (iCompare <= 0) {
                gVar6 = gVar3;
            }
        }
        if (gVar6 != gVar3 || !brVar.K) {
            return gVar6;
        }
        g8.bq bqVar = brVar.H;
        if (bqVar != null) {
            int iQ = z ? bqVar.Q() : bqVar.H();
            int i = (z ? bqVar.P() : bqVar.M()).C;
            if (iQ < i) {
                return gVar5;
            }
            if (iQ > i) {
                return gVar4;
            }
        }
        return gVar3;
    }

    public static final String B5(String str) {
        String strF = k33.t.F(str);
        return k33.b1.M(strF, 0, strF.length()) <= 100 ? strF : strF.substring(0, k33.b1.B6(strF, 0, 99)).concat("…");
    }

    public static final j6.w B6(j6.w wVar, e4.cz czVar, float f) {
        return e4.q.BB(e4.q.B5(wVar, czVar), 0.0f, k67.f0.K(32.0f, czVar.X6() + f + 0.0f), 0.0f, 32.0f, 5);
    }

    public static final void B7(e6.b1 b1Var, boolean z, Object obj, p69.j jVar) {
        e6.b1.D(b1Var, null, obj, new i9.d(-1389454861, new d77.cq(z, (i9.d) jVar, (byte) 9), true), 1);
    }

    public static Object B8(d85.z zVar, n9 n9Var) {
        Object obj = n9Var.CG;
        try {
            if (n9Var.CH) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                n9Var.CH = true;
                p51.b2 b2VarD = zVar.D(n9Var);
                p59.b bVar = p59.b.CF;
                if (b2VarD == bVar) {
                    return bVar;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return p51.b2.B;
    }

    public static j6.w B9(j6.w wVar, float f, h9.bm bmVar, float f22, int i) {
        boolean z = (i & 2) == 0;
        if ((i & 4) != 0) {
            bmVar = null;
        }
        if ((i & 8) != 0) {
            f22 = 0.85f;
        }
        return m1.x.P(wVar, new g87.j(f, f22, bmVar, z));
    }

    public static final gb BB(p83.l lVar, String str, p69.g gVar) {
        f88.v vVar = (f88.v) lVar.get(new f88.dl(str));
        return vVar == null ? new gb(lVar, p52.b9.CF) : new gb(lVar.BB(new f88.dl(str), gVar.invoke(vVar)), p52.v.S(new f88.dl(str)));
    }

    public static final String BC(String str, d27.z zVar, h9.m mVar) {
        h9.bf bfVar;
        if (zVar == null || !zVar.B()) {
            bfVar = (h9.bf) mVar;
            bfVar.CD(-2118501745);
        } else {
            bfVar = (h9.bf) mVar;
            bfVar.CD(-2118502688);
            str = f07.b3.X(bfVar);
        }
        bfVar.Z(false);
        return str;
    }

    public static final g5 BD(jn jnVar) {
        if (jnVar instanceof jl) {
            return ((jl) jnVar).F;
        }
        return null;
    }

    public static final boolean BF(f91.d6 d6Var) {
        if (!d6Var.equals(f91.d4.CH) && !(d6Var instanceof f91.d1)) {
            if (d6Var instanceof f91.d3) {
                return ((f91.d3) d6Var).CH > 0;
            }
            if (d6Var instanceof f91.d2) {
                return ((f91.d2) d6Var).CH > 0;
            }
            if (d6Var instanceof f91.d5) {
                return ((f91.d5) d6Var).CH > 0;
            }
            o80.k.X();
        }
        return false;
    }

    public static final int BG(long j, n4.bn bnVar) {
        int i = (int) (4294967295L & j);
        if (Float.intBitsToFloat(i) <= 0.0f) {
            return 0;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        n4.w wVar = bnVar.C;
        return fIntBitsToFloat >= wVar.G ? bnVar.B.B.CG.length() : wVar.K(j);
    }

    public static final p51.k BH(d68.bm bmVar) {
        return new p51.k(bmVar.K0, new k32.c2(bmVar.JX));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    public static final List BJ(k3 k3Var) {
        k1 k1Var;
        if (k3Var.D == c84.d0.CF) {
            return p52.b9.CF;
        }
        p83.f fVar = k3Var.B8;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            mp mpVarB40 = ((mv) it.next()).B40();
            if (mpVarB40 == null || mpVarB40.N != 1) {
                mpVarB40 = null;
            } else {
                mr mrVar = mpVarB40.Q;
                String text = null;
                if (mrVar != null && (k1Var = mrVar.C) != null) {
                    text = k1Var.getText();
                }
                if (text == null || text.length() == 0) {
                    mpVarB40 = null;
                }
            }
            if (mpVarB40 != null) {
                arrayList.add(mpVarB40);
            }
        }
        return arrayList;
    }

    public static final ArrayList BK(k3 k3Var) {
        p83.f fVar = k3Var.B8;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            fs fsVar = ((mv) it.next()).JZ;
            ld ldVar = fsVar instanceof ld ? (ld) fsVar : null;
            if (ldVar != null) {
                arrayList.add(ldVar);
            }
        }
        return arrayList;
    }

    public static final jt BL(f23.bm bmVar) {
        return ((bmVar instanceof f23.bj) || (bmVar instanceof f23.bl)) ? jt.LINK : jt.PUSH;
    }

    public static final List BM(f91.d6 d6Var) {
        if (d6Var.equals(f91.d4.CH)) {
            return p52.b9.CF;
        }
        if (d6Var instanceof f91.d1) {
            List list = ((f91.d1) d6Var).CF;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!(((p24.b0) obj).CL instanceof p24.x)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        if (d6Var instanceof f91.d3) {
            return p52.v.S(((f91.d3) d6Var).CF);
        }
        if (d6Var instanceof f91.d2) {
            return p52.v.S(((f91.d2) d6Var).CF);
        }
        if (d6Var instanceof f91.d5) {
            return p52.v.S(((f91.d5) d6Var).CF);
        }
        o80.k.X();
        return null;
    }

    public static final tl BN(k3 k3Var) {
        mh mhVar;
        ms msVar;
        String str;
        p83.f fVar = k3Var.B8;
        Iterator<E> it = fVar.iterator();
        do {
            if (!it.hasNext()) {
                mhVar = null;
                break;
            }
            fs fsVar = ((mv) it.next()).JZ;
            mhVar = fsVar instanceof mh ? (mh) fsVar : null;
        } while (mhVar == null);
        if (mhVar != null) {
            mn mnVar = mhVar.N;
            String str2 = mnVar.C;
            String str3 = mnVar.B;
            if (p79.x.D1(str3)) {
                str3 = null;
            }
            return new tl(str2, str3);
        }
        Iterator<E> it2 = fVar.iterator();
        do {
            if (!it2.hasNext()) {
                msVar = null;
                break;
            }
            fs fsVar2 = ((mv) it2.next()).JZ;
            msVar = fsVar2 instanceof ms ? (ms) fsVar2 : null;
        } while (msVar == null);
        if (msVar != null && (str = msVar.N) != null) {
            if (p79.x.D1(str)) {
                str = null;
            }
            if (str != null) {
                return new tl(str, null);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    public static final GivenBack BP(f62.dm dmVar, g04.bf bfVar, ch6 ch6Var) {
        f62.b2 b2Var;
        long j;
        boolean z;
        ch6 ch6Var2;
        bm6 bm6Var;
        cc0 cc0Var;
        c61.h hVar = ch6Var.CK;
        if (hVar == null || (cc0Var = hVar.CK) == null) {
            dmVar.ML.D = false;
        } else {
            d87.t tVarQ = dmVar.L2.Q(cc0Var.CK);
            if (tVarQ == null || !tVarQ.D) {
                dmVar.ML.D = false;
            }
        }
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        d08 d08Var = ch6Var.CN;
        bm3 bm3Var = null;
        if (d08Var != null && (bm6Var = d08Var.CK) != null) {
            bm3Var = bm6Var.CM;
        }
        boolean z8 = false;
        if (bm3Var != null && bm3Var != bm3.CH) {
            z8 = true;
        }
        d87.t tVarDR = com.anthropic.claude.conversation.bardhub.sends.b.DR(dmVar.L2, ch6Var);
        if (tVarDR == null) {
            b2Var = null;
        } else {
            int iOrdinal = tVarDR.F.ordinal();
            if ((iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 3 && iOrdinal != 5 && iOrdinal != 7 && iOrdinal != 13 && iOrdinal != 21 && iOrdinal != 15 && iOrdinal != 16) || z8 || ch6Var.CM != null) {
                tVarDR = null;
            }
            if (tVarDR != null) {
                d87.r rVar = tVarDR.P;
                d46 d46Var = null;
                if (rVar != null && (ch6Var2 = rVar.JZ) != null) {
                    d46Var = ch6Var2.CL;
                }
                boolean z10 = false;
                if (d46Var != null) {
                    f30 f30Var = d46Var.JZ;
                    d46 d46Var2 = ch6Var.CL;
                    if (!p70.q.H(f30Var, d46Var2 != null ? d46Var2.JZ : null)) {
                        z10 = true;
                    }
                }
                if (com.anthropic.claude.conversation.bardhub.sends.b.D5(dmVar, jcVar, tVarDR) && !z10) {
                    b2Var = null;
                } else if (tVarDR.B <= dmVar.ML.B) {
                    b2Var = f62.b2.CF;
                } else {
                    Long l = dmVar.CJ.T.C;
                    long j30 = tVarDR.J.G;
                    d46 d46Var3 = ch6Var.CL;
                    if (d46Var3 != null) {
                        boolean z11 = false;
                        if (dmVar.KD == null && dmVar.CG.equals(f62.x.CH)) {
                            z11 = true;
                        }
                        if (d46Var3.JZ == null && d46Var3.KG == null && d46Var3.JX == null) {
                            z = d46Var3.K6 != null;
                        }
                        boolean z12 = false;
                        if (tVarDR.F == d87.s.CK && d46Var3.CN != null) {
                            z12 = true;
                        }
                        boolean zC5 = p79.b5.C5(p79.x.FM(d46Var3.CM).toString(), "/", false);
                        if (z11 && !z && !z12 && !zC5 && d46Var3.L5.isEmpty() && tVarDR.J.J == null && !jcVar.BB()) {
                            j = ((Boolean) f62.dm.F5(Boolean.FALSE, "hub_longer_message_proof_flag_threw", "hub: the longer-message-proof flag read threw, so a proof covers this message for one minute", dmVar.CJ.X)).booleanValue() ? 300000L : 60000L;
                        }
                    }
                    if (l != null && l.longValue() - j30 > j) {
                        b2Var = f62.b2.CG;
                    } else if (tVarDR.B <= dmVar.ML.C) {
                        b2Var = f62.b2.CH;
                    } else {
                        b2Var = null;
                    }
                }
            } else {
                b2Var = null;
            }
        }
        if (b2Var == null) {
            return null;
        }
        d87.t tVarDR2 = com.anthropic.claude.conversation.bardhub.sends.b.DR(dmVar.L2, ch6Var);
        if (tVarDR2 == null) {
            p99.d.Q("Required value was null.");
            return null;
        }
        if (tVarDR2.P == null) {
            dmVar.ML.C = dmVar.L2.F.N();
        }
        g59.b2 b2VarBC = g04.b.BC("action", g04.b.B1(tVarDR2.F));
        g59.b2 b2VarBC2 = g04.b.BC("reason", g04.b.B1(b2Var));
        k26.bk bkVar = dmVar.KD;
        dmVar.F9("hub request given back unsent", b2VarBC, b2VarBC2, g04.b.BC("session_kind", bkVar != null ? g04.b.B1(bkVar) : new g59.m("unknown")));
        if (tVarDR2.F == d87.s.K8) {
            B3(bfVar);
        }
        return new GivenBack(b2Var);
    }

    public static final boolean BQ(f85.c cVar, k26.s sVar, String str, String str2) {
        if (sVar.equals(k26.r.INSTANCE)) {
            if (!cVar.B(str)) {
                return true;
            }
        } else {
            if (!(sVar instanceof k26.q)) {
                o80.k.X();
                return false;
            }
            k26.q qVar = (k26.q) sVar;
            if (str.equals(qVar.B)) {
                return true;
            }
            if (str2 != null ? str2.equals(qVar.B) : false) {
                return true;
            }
        }
        return false;
    }

    public static final boolean BR(k3 k3Var) {
        mp mpVarB40;
        mt mtVar;
        if (k3Var.D != c84.d0.CF) {
            return false;
        }
        p83.f<mv> fVar = k3Var.B8;
        if (fVar != null && fVar.isEmpty()) {
            return false;
        }
        for (mv mvVar : fVar) {
            if (mvVar.K0 != 2 && (mpVarB40 = mvVar.B40()) != null && (mtVar = mpVarB40.S) != null && mtVar.F) {
                return true;
            }
        }
        return false;
    }

    public static final String BS(f91.d6 d6Var, int i) {
        if (d6Var.equals(f91.d4.CH)) {
            return "";
        }
        if (d6Var instanceof f91.d1) {
            return e65.f.C(((f91.d1) d6Var).CF, i);
        }
        if (d6Var instanceof f91.d3) {
            return e65.f.C(((f91.d3) d6Var).CG, i);
        }
        if (!(d6Var instanceof f91.d2)) {
            if (!(d6Var instanceof f91.d5)) {
                o80.k.X();
                return null;
            }
            f91.d5 d5Var = (f91.d5) d6Var;
            p24.b0 b0Var = (p24.b0) d5Var.CF.CG;
            if (d5Var.CH != 0) {
                b0Var = null;
            }
            return e65.f.C(p52.b2.CZ(p52.v.V(b0Var), d5Var.CG), i);
        }
        StringBuilder sb = new StringBuilder();
        String str = ((f91.d2) d6Var).CG;
        int length = str.length();
        for (int i24 = 0; i24 < length; i24++) {
            char cCharAt = str.charAt(i24);
            if (sb.length() == i) {
                break;
            }
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static final boolean BT(String str) {
        return p79.b5.C5(str, "hearth-", false) || p79.b5.C5(str, "config:hearth", false) || str.equals("rc-child") || str.equals("workflow-remote-agent");
    }

    public static final boolean BV(String str) {
        Uri uri = Uri.parse(str);
        uri.getClass();
        String string = uri.toString();
        string.getClass();
        Set set = g28.n.B;
        return g28.n.F(g65.m.S(string)) || g28.n.F(Uri.parse(string).getHost());
    }

    public static final int BW(f23.bm bmVar, String str) {
        if (bmVar instanceof f23.bj) {
            return 7;
        }
        if (bmVar instanceof f23.bl) {
            return ((f23.bl) bmVar).CF;
        }
        c43 c43Var = ((f23.bk) bmVar).B;
        c41 c41Var = c43Var instanceof c41 ? (c41) c43Var : null;
        String str2 = c41Var != null ? c41Var.B : null;
        return (str2 == null || j77.z.C0(str2).equals(j77.z.C0(str))) ? 4 : 6;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0190  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b9  */
    public static final b27 BX(List list, boolean z, String str) {
        b29 b29Var;
        gb gbVarK;
        Object obj;
        b29 b29Var2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj2 : list) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            bj9 bj9Var = (bj9) obj2;
            bc8 bc8Var = bj9Var.K2;
            bc4 bc4Var = bc8Var instanceof bc4 ? (bc4) bc8Var : null;
            bf9 bf9Var = bc4Var != null ? bc4Var.F : null;
            p51.q qVar = null;
            if (bf9Var != null && bj9Var.L2 && (bj9Var.K1 instanceof b94)) {
                qVar = new p51.q(Integer.valueOf(i), bj9Var, bf9Var);
            }
            if (qVar != null) {
                arrayList.add(qVar);
            }
            i = i24;
        }
        if (arrayList.isEmpty()) {
            return b27.D;
        }
        String str2 = ((bj9) ((p51.q) p52.b2.CC(arrayList)).CG).JX;
        HashMap map = new HashMap();
        int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size = arrayList.size();
        int i39 = 0;
        while (i39 < size) {
            Object obj3 = arrayList.get(i39);
            i39++;
            p51.q qVar2 = (p51.q) obj3;
            int iIntValue = ((Number) qVar2.CF).intValue();
            bj9 bj9Var2 = (bj9) qVar2.CG;
            bf9 bf9Var2 = (bf9) qVar2.CH;
            boolean z8 = false;
            b29 b29Var3 = null;
            for (bj9 bj9Var3 : list.subList(iIntValue + 1, list.size())) {
                b97 b97Var = bj9Var3.K1;
                String str3 = bj9Var3.KJ;
                b95 b95Var = b97Var instanceof b95 ? (b95) b97Var : null;
                if (b95Var != null && !bj9Var3.L2 && bj9Var3.L6 == null) {
                    bc8 bc8Var2 = bj9Var3.K2;
                    bc4 bc4Var2 = bc8Var2 instanceof bc4 ? (bc4) bc8Var2 : null;
                    String str4 = bc4Var2 != null ? bc4Var2.B : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    cv1 cv1VarB7 = i94.c2.B7(bj9Var3);
                    boolean z10 = true;
                    if (cv1VarB7 == null) {
                        b42.f fVarG = b30.G(str4);
                        if (fVarG == null) {
                            z10 = false;
                        } else if (!(!p70.q.H((String) fVarG.D, bj9Var2.JX))) {
                            z10 = false;
                        }
                    } else if (!cv1VarB7.F || !b30.H(str3)) {
                        z10 = false;
                    }
                    if (bj9Var3.K6 != null || !f89.t.M(b95Var.B).equals(str)) {
                        b29Var = null;
                    } else if (cv1VarB7 != null) {
                        p79.v vVar = b30.B;
                        String str5 = bj9Var2.JX;
                        int size2 = bf9Var2.JZ.size();
                        if (size2 > 3) {
                            size2 = 3;
                        }
                        p76.n nVarX = p76.v.X(0, size2);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = nVarX.iterator();
                        while (((p76.m) it).CH) {
                            int iNextInt = ((p52.bh) it).nextInt();
                            p52.b7.BB(arrayList2, p52.v.T(new b29(iNextInt, false), new b29(iNextInt, true)));
                        }
                        int size3 = arrayList2.size();
                        int i100 = 0;
                        do {
                            obj = null;
                            if (i100 >= size3) {
                                break;
                            }
                            obj = arrayList2.get(i100);
                            i100++;
                            b29Var2 = (b29) obj;
                            p79.v vVar2 = b30.B;
                        } while (!p70.q.H(str3, b30.B(str5, b29Var2.B, b29Var2.C)));
                        b29Var = (b29) obj;
                        if (!cv1VarB7.F) {
                            b29Var = null;
                        }
                    } else {
                        p79.v vVar3 = b30.B;
                        String str6 = bj9Var2.JX;
                        gb gbVarK2 = b30.K(str4);
                        if (gbVarK2 != null) {
                            b42.f fVar = (b42.f) gbVarK2.CF;
                            if (p70.q.H((String) fVar.D, str6)) {
                                int size4 = bf9Var2.JZ.size();
                                if (size4 > 3) {
                                    size4 = 3;
                                }
                                int i101 = fVar.B;
                                if (i101 < 0 || i101 >= size4) {
                                    gbVarK2 = null;
                                }
                            } else {
                                gbVarK2 = null;
                            }
                            if (gbVarK2 != null) {
                                b42.f fVar2 = (b42.f) gbVarK2.CF;
                                boolean z11 = fVar2.C;
                                int i102 = fVar2.B;
                                if ((z11 || ((b28) gbVarK2.CG).equals(b30.C(bf9Var2, i102))) && p70.q.H(str3, b30.B(str6, i102, z11))) {
                                    b29Var = new b29(i102, z11);
                                } else {
                                    b29Var = null;
                                }
                            } else {
                                b29Var = null;
                            }
                        } else {
                            b29Var = null;
                        }
                    }
                    if (b29Var != null) {
                        if (b29Var3 == null) {
                            b29Var3 = b29Var;
                        }
                        h9 h9Var = new h9(bj9Var3.JX);
                        String strC9 = null;
                        if (b29Var.C && cv1VarB7 == null && (gbVarK = b30.K(str4)) != null) {
                            if (!((b42.f) gbVarK.CF).C) {
                                gbVarK = null;
                            }
                            if (gbVarK != null) {
                                b28 b28Var = (b28) gbVarK.CG;
                                strC9 = p52.b2.C9(p52.t.C0(new String[]{b28Var.B, b28Var.C}), "\n\n", null, null, null, 62);
                            }
                        }
                        map.put(h9Var, new dd1(b29Var, strC9, cv1VarB7 != null ? cv1VarB7.B : null));
                    } else if (!z10) {
                        z8 = true;
                    }
                }
            }
            boolean zIsEmpty = bf9Var2.K3.isEmpty();
            dc9 dc6Var = dc7.CH;
            if (zIsEmpty && bf9Var2.K4.isEmpty()) {
                if (b29Var3 != null) {
                    dc6Var = new dc6(b29Var3);
                } else if (z && p70.q.H(bj9Var2.JX, str2) && !z8) {
                    dc6Var = dc8.CH;
                }
            }
            linkedHashMap.put(new h9(bj9Var2.JX), dc6Var);
        }
        return new b27(linkedHashMap, map);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad A[EDGE_INSN: B:55:0x00ad->B:25:0x00ad BREAK  A[LOOP:0: B:21:0x0093->B:57:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0048 A[EDGE_INSN: B:58:0x0048->B:11:0x0048 BREAK  A[LOOP:1: B:7:0x002e->B:60:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008c -> B:20:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:6:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object BZ(e6.b8 r8, f33.bt7 r9, p69.b r10, p69.b r11, f14.b9 r12) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f04.fx.BZ(e6.b8, f33.bt7, p69.b, p69.b, f14.b9):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:123:0x0314  */
    /* JADX WARN: Code duplicated, block: B:131:0x035c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0271  */
    public static final void C(final f34.p pVar, h14.fw fwVar, vw vwVar, final p69.g gVar, e6.b8 b8Var, boolean z, final g3.w wVar, h9.c6 c6Var, p90.b8 b8Var2, k51.bz bzVar, h9.m mVar, int i, int i24) {
        String strQ;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        j6.w wVarL;
        p90.b8 b8Var3 = b8Var2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1667500006);
        int iFZ = g51.d.FZ(bfVar, bzVar, i, i24, g51.d.HZ(bfVar, b8Var3, i, i24, g51.d.F4(bfVar, c6Var, i, i24, g51.d.DM(bfVar, wVar, i, i24, g51.d.CV(bfVar, z, i, g51.d.CB(bfVar, b8Var, i, g51.d.GF(bfVar, gVar, i, g51.d.GB(bfVar, vwVar, i, g51.d.V(bfVar, fwVar, i, g51.d.F(bfVar, pVar, i, i))))))))));
        if (g51.d.J4(bfVar, iFZ)) {
            bfVar.C6();
            int i39 = i & 1;
            h9.bs bsVar = h9.l.B;
            if (i39 == 0 || bfVar.BC()) {
                if ((i24 & 128) != 0) {
                    c6Var = null;
                }
                if ((i24 & 256) != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = h9.j.B0(bfVar);
                        bfVar.CQ(objBV);
                    }
                    b8Var3 = (p90.b8) objBV;
                    iFZ &= -234881025;
                }
                if ((i24 & 512) != 0) {
                    bzVar = k51.c0.K(bfVar);
                    iFZ &= -1879048193;
                }
            } else {
                bfVar.C4();
                if ((i24 & 256) != 0) {
                    iFZ &= -234881025;
                }
                if ((i24 & 512) != 0) {
                    iFZ &= -1879048193;
                }
            }
            bfVar.B0();
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var2 = (h9.c6) objBV3;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zD = g51.r.D(iFZ, 4);
            int i100 = (234881024 & iFZ) ^ 100663296;
            boolean z13 = true;
            if ((i100 <= 67108864 || !bfVar.N(b8Var3)) && (iFZ & 100663296) != 67108864) {
                z13 = false;
            }
            final p90.b8 b8Var4 = b8Var3;
            int i101 = iFZ >> 15;
            h9.j.L(bfVar, boolValueOf, (p69.j) g51.r.C(bfVar, g51.r.D(iFZ, 1179648) | z13 | zD, new hw(z, (Object) wVar, (Object) pVar, (Object) b8Var4, (byte) 23)));
            boolean zD2 = g51.r.D(iFZ, 16388);
            Object objBV4 = bfVar.BV();
            if (zD2 || objBV4 == bsVar) {
                objBV4 = h9.dl.C(new c50(b8Var, pVar, (byte) 25));
                bfVar.CQ(objBV4);
            }
            h9.dq dqVar = (h9.dq) objBV4;
            int i102 = iFZ >> 12;
            h9.j.P(b8Var, pVar, (p69.j) g51.r.C(bfVar, bfVar.L(dqVar) | g51.r.D(iFZ, 4), new cn4((Object) pVar, (Object) dqVar, (byte) 11)), bfVar);
            h9.c6 c6Var3 = c6Var;
            if (z) {
                bfVar.CD(904404716);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iFZ, 8388608), new f19.j(c6Var3, b2Var)));
                bfVar.Z(false);
            } else {
                bfVar.CD(904581726);
                h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iFZ, 8388608), new cr8(c6Var3, (byte) 20)), bfVar);
                bfVar.Z(false);
            }
            boolean zL = bfVar.L(pVar.C()) | bfVar.L(vwVar) | g51.r.D(iFZ, 131072);
            Object objBV5 = bfVar.BV();
            if (zL || objBV5 == bsVar) {
                if (vwVar == null || z) {
                    objBV5 = pVar.C();
                } else {
                    List listC = pVar.C();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listC) {
                        if (p70.q.H(((vw) obj).B, vwVar.B)) {
                            arrayList.add(obj);
                        } else {
                            arrayList2.add(obj);
                        }
                    }
                    boolean zIsEmpty = arrayList.isEmpty();
                    List listS = arrayList;
                    if (zIsEmpty) {
                        listS = p52.v.S(vwVar);
                    }
                    objBV5 = p52.b2.CZ(listS, arrayList2);
                }
                bfVar.CQ(objBV5);
            }
            List list = (List) objBV5;
            if (!z || pVar.H() || !pVar.C().isEmpty() || (pVar.F() == null && !pVar.G())) {
                bfVar.CD(905738583);
                bfVar.Z(false);
                strQ = null;
            } else if (pVar.F() != null) {
                bfVar.CD(444860806);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405d5, bfVar);
                Throwable thF = pVar.F();
                strQ = BC(strS, thF != null ? j82.g.B5(thF) : null, bfVar);
                bfVar.Z(false);
            } else {
                strQ = d37.b5.Q(bfVar, 444864374, R.string._0_resource_name_obfuscated_res_0x7f140666, bfVar, false);
            }
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h9.j.B0(bfVar);
                bfVar.CQ(objBV6);
            }
            final p90.b8 b8Var5 = (p90.b8) objBV6;
            boolean zD3 = g51.r.D(iFZ, 4) | g51.r.D(iFZ, 1048576) | bfVar.N(b8Var5);
            if (i100 <= 67108864 || !bfVar.N(b8Var3)) {
                z8 = (iFZ & 100663296) == 67108864;
            }
            g3.f fVar = (g3.f) g51.r.C(bfVar, z8 | zD3 | g51.r.D(iFZ, 2048), new g3.f() { // from class: f19.f
                @Override // g3.f
                public final void B(p69.b bVar) {
                    g3.w wVar2 = wVar;
                    String string = wVar2.G().CH.toString();
                    if (p79.x.D1(string)) {
                        return;
                    }
                    p90.b9.BF(b8Var5, null, 0, new e60.d(string, (Object) pVar, b8Var4, (Object) wVar2, (Object) gVar, (byte) 26), 3);
                }
            });
            k61.h hVarBJ = k26.h.BJ(bfVar);
            h9.j.L(bfVar, strQ, (p69.j) g51.r.C(bfVar, bfVar.L(strQ) | bfVar.L(hVarBJ), new lm(strQ, hVarBJ, (byte) 3)));
            boolean zD4 = g51.r.D(iFZ, 4) | bfVar.L(pVar.D());
            boolean z14 = true;
            if ((i100 <= 67108864 || !bfVar.L(b8Var3)) && (iFZ & 100663296) != 67108864) {
                z14 = false;
            }
            boolean z15 = z14 | zD4;
            Object objBV7 = bfVar.BV();
            if (z15 || objBV7 == bsVar) {
                objBV7 = new g36.h(b8Var3);
                bfVar.CQ(objBV7);
            }
            g36.h hVar = (g36.h) objBV7;
            if (pVar.C().isEmpty()) {
                z10 = true;
                if (pVar.F() == null && !hVar.C()) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z && wVar.G().CH.length() == 0 && pVar.C().isEmpty()) {
                z11 = true;
                if (!z10 && (pVar.H() || !pVar.G())) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B5(h01.bm.B9(e4.dn.H(sVar, 1.0f), z11, bfVar, 0), h14.fw.B(fwVar, 0.0f, 0.0f, 27).C()), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            d3.j jVarB = d3.k.B(z ? 0.0f : fwVar.D, null, "list top", bfVar, 384, 10);
            if (!z) {
                z12 = wVar.G().CH.length() == 0;
            }
            if (z12 && z10) {
                bfVar.CD(1591981308);
                String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405d5, bfVar);
                Throwable thF2 = pVar.F();
                d27.z zVarB5 = thF2 != null ? j82.g.B5(thF2) : null;
                boolean zC = hVar.C();
                p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.L(hVar) | g51.r.D(iFZ, 4), new c50(hVar, pVar, (byte) 26));
                e4.cz.DD.getClass();
                K(strS2, zVarB5, zC, bVar, bzVar, e4.cx.D, bfVar, (i101 & 57344) | 196608);
                bfVar.Z(false);
            } else if (z12 && pVar.H() && !pVar.G()) {
                bfVar.CD(1592469124);
                e4.cz.DD.getClass();
                P(e4.cx.D, 0.0f, bfVar, 6, 2);
                bfVar.Z(false);
            } else {
                k51.bz bzVar2 = bzVar;
                if (z12 && !pVar.H() && pVar.G() && pVar.C().isEmpty()) {
                    bfVar.CD(1592651404);
                    String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140666, bfVar);
                    e4.cz.DD.getClass();
                    G(strS3, e4.cx.D, k51.c0.P(sVar, bzVar2, bfVar, ((iFZ >> 24) & 112) | 6), bfVar, 48, 0);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1593059364);
                    if (list.isEmpty()) {
                        bfVar.CD(-1749727996);
                        bfVar.Z(false);
                        wVarL = sVar;
                    } else {
                        bfVar.CD(-1749727240);
                        wVarL = k51.c0.L(sVar, bzVar2, bfVar, ((iFZ >> 24) & 112) | 6);
                        bfVar.Z(false);
                    }
                    d2.r.L(e4.b7.B, z, null, null, null, null, i9.k.G(-1029435147, new cn8(fVar, b2Var, fwVar, wVar, c6Var2, (byte) 2), bfVar), bfVar, 1572870 | (i102 & 112), 30);
                    h14.dv.F(k51.b4.R(e4.dn.H(sVar, 1.0f), true, (p69.b) g51.r.C(bfVar, g51.r.D(iFZ, 131072), new cw6(z, c6Var2, (byte) 6)), bfVar, 54, 0), b8Var, e4.q.D(0.0f, ((o6.h) jVarB.getValue()).CF, 0.0f, 0.0f, 13), null, null, 0, 0, (p69.g) g51.r.C(bfVar, g51.r.D(iFZ, 131076) | bfVar.N(list) | bfVar.N(vwVar) | g51.r.D(iFZ, 2048) | bfVar.L(wVarL) | bfVar.L(strQ), new d77.bm(pVar, z, list, strQ, vwVar, gVar, wVarL)), bfVar, (iFZ >> 9) & 112, 120);
                    bfVar.Z(false);
                }
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new gh(pVar, fwVar, vwVar, gVar, b8Var, z, wVar, c6Var, b8Var3, bzVar, i, i24);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0047, code lost:
    
        if (p93.v.B7(r0, r1, r7) == r3) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object C0(f16.dr8 r6, f16.p2 r7) {
        /*
            java.lang.Object r0 = r7.CG
            p51.j.F(r0)
            byte r0 = r7.CH
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L13
            java.lang.Object r6 = r7.CJ
            f16.dr8 r6 = (f16.dr8) r6
            if (r0 == r1) goto L2c
            goto L4a
        L13:
            f33.c1 r0 = new f33.c1
            r2 = 11
            r0.<init>(r2)
            r7.CJ = r6
            r7.CH = r1
            p58.k r1 = r7.getContext()
            h9.bt r1 = h9.j.B7(r1)
            java.lang.Object r0 = r1.BT(r0, r7)
            if (r0 == r3) goto L49
        L2c:
            f16.pb r0 = new f16.pb
            r1 = 3
            r0.<init>(r6, r1)
            p93.cg r0 = h9.j.BX(r0)
            f19.j9 r1 = new f19.j9
            r2 = 2
            r4 = 12
            r5 = 0
            r1.<init>(r4, r2, r5)
            r7.CJ = r6
            r7.CH = r2
            java.lang.Object r7 = p93.v.B7(r0, r1, r7)
            if (r7 != r3) goto L4a
        L49:
            return r3
        L4a:
            boolean r0 = r6.F()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f04.fx.C0(f16.dr8, f16.p2):java.lang.Object");
    }

    public static final Long C1(Throwable th) {
        Integer numC7;
        p16.c cVarBD = f70.v.BD(th);
        String str = cVarBD != null ? (String) cVarBD.CL.get("retry_after_seconds") : null;
        if (str != null && (numC7 = p79.b5.C7(str, 10)) != null) {
            return Long.valueOf(((long) numC7.intValue()) * 1000);
        }
        ConnectException connectException = th instanceof ConnectException ? (ConnectException) th : null;
        if (connectException == null) {
            return null;
        }
        Long lBT = p1.BT(connectException);
        return lBT == null ? p1.BR(connectException) : lBT;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    public static final ArrayList C2(List list, List list2, List list3) {
        cv3 cv3VarC4;
        p51.k kVar;
        d68.bm bmVarH;
        String strB;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            j18.bx bxVarS4 = ((dr4) obj).S4();
            bxVarS4.getClass();
            if (bxVarS4 != j18.bx.CH && bxVarS4 != j18.bx.CJ) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String lowerCase = ((c96) it.next()).K3.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            hashSet.add(lowerCase);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (obj2 instanceof dr3) {
                arrayList2.add(obj2);
            }
        }
        HashSet hashSet2 = new HashSet();
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList2.get(i24);
            i24++;
            dr3 dr3Var = (dr3) obj3;
            d68.bm bmVarH2 = d68.bz.H(dr3Var.F);
            if (bmVarH2 == null || !p70.q.H(bmVarH2.JX, dr3Var.G)) {
                bmVarH2 = null;
            }
            p51.k kVarBH = bmVarH2 != null ? BH(bmVarH2) : null;
            if (kVarBH != null) {
                hashSet2.add(kVarBH);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            cz4 cz4Var = (cz4) it2.next();
            String str = cz4Var.B;
            if (str == null || (bmVarH = d68.bz.H(str)) == null) {
                kVar = null;
            } else {
                p51.k kVarBH2 = BH(bmVarH);
                String str2 = cz4Var.C;
                if (str2 == null || (strB = k33.h.B(str2)) == null) {
                    kVar = null;
                } else {
                    kVar = new p51.k(kVarBH2, strB);
                }
            }
            if (kVar != null) {
                arrayList3.add(kVar);
            }
        }
        Map mapBQ = p52.bk.BQ(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj4 = arrayList.get(i39);
            i39++;
            dr4 dr4Var = (dr4) obj4;
            if (dr4Var instanceof dr2) {
                dr2 dr2Var = (dr2) dr4Var;
                String lowerCase2 = dr2Var.F.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (!hashSet.contains(lowerCase2)) {
                    d68.bm bmVarH3 = d68.bz.H(dr2Var.F);
                    cv3VarC4 = p52.b2.BQ(hashSet2, bmVarH3 != null ? BH(bmVarH3) : null) ? null : C4(dr4Var, new e36.br(mapBQ, (byte) 5));
                }
            }
            if (cv3VarC4 != null) {
                arrayList4.add(cv3VarC4);
            }
        }
        return arrayList4;
    }

    public static /* synthetic */ ArrayList C3(List list, List list2, List list3, int i) {
        int i24 = i & 2;
        p52.b9 b9Var = p52.b9.CF;
        if (i24 != 0) {
            list2 = b9Var;
        }
        if ((i & 4) != 0) {
            list3 = b9Var;
        }
        return C2(list, list2, list3);
    }

    public static final cv3 C4(dr4 dr4Var, p69.g gVar) {
        String upperCase = null;
        if (dr4Var == null) {
            o80.k.X();
            return null;
        }
        if (dr4Var instanceof dr1) {
            dr1 dr1Var = (dr1) dr4Var;
            String str = dr1Var.B;
            String str2 = dr1Var.C;
            String strD = g25.b5.D(str2, null);
            if (strD != null) {
                if (strD.length() > 5) {
                    strD = null;
                }
                if (strD != null) {
                    upperCase = strD.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                }
            }
            return new cv0(str, str2, upperCase, dr1Var.F, dr1Var.B, dr1Var.H, dr1Var.K);
        }
        if (dr4Var instanceof dr2) {
            dr2 dr2Var = (dr2) dr4Var;
            return new f33.cv1(dr2Var.B, dr2Var.C, dr2Var.F, dr2Var.G);
        }
        dr3 dr3Var = (dr3) dr4Var;
        d68.bm bmVarH = d68.bz.H(dr3Var.F);
        if (bmVarH == null || !p70.q.H(bmVarH.JX, dr3Var.G)) {
            bmVarH = null;
        }
        cv2 cv2Var = null;
        if (bmVarH != null) {
            String str3 = dr3Var.B;
            String str4 = (String) gVar.invoke(bmVarH);
            if (str4 == null) {
                str4 = dr3Var.C;
            }
            cv2Var = new cv2(str3, str4, bmVarH);
        }
        return cv2Var;
    }

    public static final fn C5(String str, ArrayList arrayList, boolean z, int i) {
        if (p79.x.D1(str) && arrayList.isEmpty()) {
            return new fl(true);
        }
        if (!z && arrayList.size() <= i) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayList.get(i24);
                    i24++;
                    if (!e38.z.C((String) obj)) {
                        return new fl(false);
                    }
                }
            }
            return fm.CH;
        }
        return new fl(false);
    }

    public static final boolean C6(p90.c7 c7Var, long j) {
        if (c7Var.S()) {
            return !c7Var.isCancelled();
        }
        p90.bp bpVarBM = null;
        try {
            long jP = p80.j.P(j);
            if (jP < 0) {
                jP = 0;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            bpVarBM = c7Var.BM(new wh(new f93.d(0, countDownLatch, null, "", "9d1381f003fe", 0, (byte) 13), (byte) 10));
            boolean z = countDownLatch.await(jP, TimeUnit.MILLISECONDS) && !c7Var.isCancelled();
            bpVarBM.B();
            return z;
        } catch (Throwable th) {
            if (bpVarBM == null) {
                throw th;
            }
            bpVarBM.B();
            throw th;
        }
    }

    public static Object C7(p90.bd bdVar) {
        C6(bdVar, p80.j.CH);
        return bdVar.W();
    }

    public static final String C8(String str) {
        String str2 = "https";
        if (!g65.m.X(str, "https", true)) {
            str2 = "http";
            if (!g65.m.X(str, "http", true)) {
                return null;
            }
        }
        return g65.m.X(str, str2, false) ? str : str2.concat(str.substring(str2.length()));
    }

    public static final void D(e6.d dVar, boolean z, float f, i9.d dVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1711026112);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(dVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.H(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(dVar2) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            byte b = 1;
            List listT = p52.v.T(i9.k.G(1587745231, new ht(dVar, b), bfVar), i9.k.G(-683722514, new hc(dVar2, (byte) 28), bfVar));
            boolean z8 = ((i24 & 112) == 32) | ((i24 & 896) == 256);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z8 || objBV == bsVar) {
                objBV = new jk(z, f, b);
                bfVar.CQ(objBV);
            }
            m1.ch chVar = (m1.ch) objBV;
            i9.d dVarK = m1.x.K(listT);
            boolean zL = bfVar.L(chVar);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = h0.ct.Z(chVar, bfVar);
            }
            g51.h.B(bfVar, j6.s.CF, (m1.c7) objBV2);
            d98.fq.W(0, dVarK, bfVar, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hv(dVar, z, f, dVar2, i, (byte) 1);
        }
    }

    public static final void F(e6.d dVar, i9.d dVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1748318220);
        int iGB = g51.d.GB(bfVar, dVar2, i, g51.d.R(bfVar, 0.5f, i, g51.d.F(bfVar, dVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            int i24 = (iGB & 14) | 48;
            int i39 = iGB << 3;
            D(dVar, false, 0.5f, dVar2, bfVar, (i39 & 7168) | i24 | (i39 & 896));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d98.f1(dVar, dVar2, i);
        }
    }

    public static final void G(String str, e4.cz czVar, j6.w wVar, h9.m mVar, int i, int i24) {
        j6.w wVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1699882756);
        int iBN = g51.d.BN(bfVar, wVar, i, i24, g51.d.V(bfVar, czVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            int i39 = i24 & 4;
            j6.s sVar = j6.s.CF;
            j6.w wVar3 = i39 != 0 ? sVar : wVar;
            g51.h.B(bfVar, B6(e4.dn.H(sVar, 1.0f), czVar, 0.0f), e4.b5.B(e4.q.D, j6.c.K2, bfVar, 48));
            j93.b3 b3Var = j93.b4.B;
            kt.C(str, wVar3, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, (iBN & 14) | ((iBN >> 3) & 112), 0, 130040);
            bfVar.Z(true);
            wVar2 = wVar3;
        } else {
            bfVar.C4();
            wVar2 = wVar;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new pj((Object) str, (Object) czVar, (Object) wVar2, i, i24, (byte) 19);
        }
    }

    public static final void H(String str, e4.cz czVar, p69.b bVar, float f, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2015984942);
        int iCP = g51.d.CP(bfVar, false, i, i24, g51.d.C2(bfVar, f, i, i24, g51.d.GD(bfVar, bVar, i, i24, g51.d.V(bfVar, czVar, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iCP)) {
            if ((i24 & 4) != 0) {
                bVar = null;
            }
            if ((i24 & 8) != 0) {
                f = 0.0f;
            }
            J(new n4.l(str), czVar, bVar, f, false, bfVar, iCP & 65520, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jg((Object) str, (Object) czVar, (Object) bVar, f, i, i24, (byte) 0);
        }
    }

    public static final void J(n4.l lVar, e4.cz czVar, p69.b bVar, float f, boolean z, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1918901528);
        int iCP = g51.d.CP(bfVar, z, i, i24, g51.d.C2(bfVar, f, i, i24, g51.d.GD(bfVar, bVar, i, i24, g51.d.V(bfVar, czVar, i, g51.d.F(bfVar, lVar, i, i)))));
        if (g51.d.J8(bfVar, iCP)) {
            if ((i24 & 8) != 0) {
                f = 0.0f;
            }
            if ((i24 & 16) != 0) {
                z = false;
            }
            int i39 = iCP >> 3;
            int i100 = (i39 & 14) | 3072 | (i39 & 896);
            M(f, i100, 2, czVar, bfVar, i9.k.G(2049205069, new d71.d7((Object) lVar, (Object) bVar, z, (byte) 18), bfVar), null);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e71.cf(lVar, czVar, bVar, f, z, i, i24);
        }
    }

    public static final void K(String str, d27.z zVar, boolean z, p69.b bVar, k51.bz bzVar, e4.cz czVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1446881570);
        int iF = g51.d.F(bfVar, str, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.J(zVar != null ? zVar.ordinal() : -1) ? 32 : 16;
        }
        int iCT = g51.d.CT(bfVar, czVar, i, g51.d.CB(bfVar, bzVar, i, g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z, i, iF))));
        if (!g51.d.J5(bfVar, iCT)) {
            bfVar.C4();
        } else if (zVar == null || !zVar.D()) {
            bfVar.CD(243254273);
            String strBC = BC(str, zVar, bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(strBC);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            if (z) {
                bfVar.CD(243404964);
            } else {
                bfVar.CD(1116229562);
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(strBC), new e00.b2(strBC, c6Var, (byte) 2)), bfVar);
            }
            bfVar.Z(false);
            if (z) {
                strBC = (String) c6Var.getValue();
            }
            L(new n4.l(strBC), z, bVar, bzVar, czVar, bfVar, (iCT >> 3) & 65520);
            bfVar.Z(false);
        } else {
            bfVar.CD(243140317);
            Q(k51.c0.N(j6.s.CF, bzVar, bfVar, ((iCT >> 9) & 112) | 6), czVar, bfVar, (iCT >> 15) & 14);
            bfVar.Z(false);
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.bf((Object) str, (Object) zVar, z, bVar, (Object) bzVar, (Object) czVar, i, (byte) 1);
        }
    }

    public static final void L(n4.l lVar, boolean z, p69.b bVar, k51.bz bzVar, e4.cz czVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1179155);
        int iCB = g51.d.CB(bfVar, czVar, i, g51.d.BT(bfVar, bzVar, i, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, lVar, i, i)))));
        if (g51.d.J8(bfVar, iCB)) {
            g51.h.B(bfVar, k51.c0.G(j6.s.CF, bzVar, bfVar, ((iCB >> 6) & 112) | 6), e4.z.D(j6.c.CF, false));
            J(lVar, czVar, k61.w.B2(z, lVar.CG, bVar, bfVar, ((iCB >> 3) & 14) | (iCB & 896)), 0.0f, z, bfVar, (iCB & 14) | ((iCB >> 9) & 112) | ((iCB << 9) & 57344), 8);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bl1((Object) lVar, z, (Object) bVar, (Object) bzVar, (Object) czVar, i, (byte) 11);
        }
    }

    public static final void M(float f, int i, int i24, e4.cz czVar, h9.m mVar, i9.d dVar, j6.w wVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(783826264);
        j6.w wVar2 = wVar;
        float f22 = f;
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.BK(bfVar, f22, i, i24, g51.d.B5(bfVar, wVar2, i, i24, g51.d.F(bfVar, czVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            if ((i24 & 2) != 0) {
                wVar2 = j6.s.CF;
            }
            if ((i24 & 4) != 0) {
                f22 = 0.0f;
            }
            g51.h.B(bfVar, B6(n1.x.C(e4.dn.H(wVar2, 1.0f), false, (p69.g) g51.r.C(bfVar, false, new f19.ct((byte) 28))), czVar, f22), e4.b5.B(new e4.m(16.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar, 48));
            j93.b3 b3Var = j93.b4.B;
            dVar.invoke(n4.bs.B(j93.b4.D(bfVar).W.B.N, j93.b4.B(bfVar).B.BQ(), 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214), bfVar, Integer.valueOf((iGF >> 6) & 112));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        j6.w wVar3 = wVar2;
        float f59 = f22;
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jj(czVar, wVar3, f59, dVar, i, i24);
        }
    }

    public static final void N(bt7 bt7Var, e6.b8 b8Var, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(83139390);
        int iGM = g51.d.GM(bfVar, jVar, i, g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, b8Var, i, g51.d.G5(bfVar, bt7Var, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            h9.j.L(bfVar, bt7Var, (p69.j) g51.r.C(bfVar, g51.r.D(iGM, 131072) | bfVar.N(bt7Var) | g51.r.D(iGM, 2080) | g51.r.D(iGM, 16640), new pd((Object) bt7Var, (Object) b8Var, (Object) bVar2, (Object) bVar3, (Object) bVar, (Object) jVar, (byte) 0)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fr((byte) 26, i, (Object) bt7Var, (Object) b8Var, (Object) bVar, (Object) bVar2, (Object) bVar3, (Object) jVar);
        }
    }

    public static final void P(e4.cz czVar, float f, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(149240745);
        if (g51.d.J6(bfVar, g51.d.B2(bfVar, f, i, i24, g51.d.F(bfVar, czVar, i, i)))) {
            if ((i24 & 2) != 0) {
                f = 0.0f;
            }
            g51.h.B(bfVar, B6(e4.dn.H(j6.s.CF, 1.0f), czVar, f), e4.b5.B(e4.q.D, j6.c.K2, bfVar, 48));
            h02.m.B(null, h02.s.JX, 0L, false, false, bfVar, 48, 29);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jh(czVar, f, i, i24, (byte) 0);
        }
    }

    public static final void Q(j6.w wVar, e4.cz czVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2003862988);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, czVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            g32.s.C(g32.t.CG, bfVar, 6, 0);
            M(0.0f, (iB5 & 14) | 3072 | (iB5 & 112), 4, czVar, bfVar, i9.k.G(1587175193, new d51.br((p69.b) g51.r.C(bfVar, false, new f19.c2((byte) 11)), (byte) 18), bfVar), wVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n2(czVar, wVar, i, (byte) 4);
        }
    }

    public static final void R(i10.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1148769693);
        if (g51.d.J9(bfVar, g51.d.H5(bfVar, dVar, i, 1, i))) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                dVar = (i10.d) g17.b.C(i10.d.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            h9.j.L(bfVar, dVar, (p69.j) g51.r.C(bfVar, bfVar.N(dVar), new d52.p(dVar, (byte) 2)));
            S(dVar.C(i10.c.USAGE_POLICY), bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.ck(dVar, i, (byte) 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void S(String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-524145061);
        n4.bh bhVar = null;
        Object[] objArr = 0;
        if (g51.d.J9(bfVar, g51.d.F(bfVar, str, i, i))) {
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.V;
            long jBQ = j93.b4.B(bfVar).B.BQ();
            g51.h.B(bfVar, e4.q.BB(j6.s.CF, 0.0f, 12.0f, 0.0f, 0.0f, 13), e4.b5.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140878, bfVar), null, jBQ, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131066);
            k51.l.K(k67.f0.C(R.string._0_resource_name_obfuscated_res_0x7f14087e, p52.v.S(str), new n4.bp(new n4.bh(jBQ, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, o5.n.D, (k3.c0) null, 61438), bhVar, 14), new CharSequence[0], bfVar, 0, 0), null, jBQ, bsVar, null, null, bfVar, 0, 50);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f25.bp(str, objArr == true ? 1 : 0, i, (byte) 4);
        }
    }

    public static final SseStreamException T(Throwable th) {
        q14.w wVar = f70.v.B;
        return new SseStreamException(f70.v.BR(th));
    }

    public static final boolean V(dt4 dt4Var) {
        bs6 bs6Var = dt4Var.CP;
        if ((bs6Var != null ? bs6Var.CJ : null) != null) {
            return true;
        }
        lv lvVar = dt4Var.CJ;
        return (lvVar == null || !lvVar.CJ || lvVar.CL) ? false : true;
    }

    public static final jb W(dt8 dt8Var) {
        cg2 cg2Var = dt8Var.CL;
        if (cg2Var == null) {
            return null;
        }
        k32.fm fmVar = new k32.fm(cg2Var.CK);
        if (cg2Var.CJ != cg4.CJ) {
            fmVar = null;
        }
        String str = fmVar != null ? fmVar.B : null;
        k32.fm fmVar2 = str != null ? new k32.fm(str) : null;
        cg6 cg6Var = cg2Var.CL;
        if (cg6Var != cg6.CK) {
            fmVar2 = null;
        }
        String str2 = fmVar2 != null ? fmVar2.B : null;
        k32.fm fmVar3 = str != null ? new k32.fm(str) : null;
        if (cg6Var != cg6.CJ) {
            fmVar3 = null;
        }
        return new jb(str2, fmVar3 != null ? fmVar3.B : null);
    }

    public static final String X(Throwable th) {
        p16.c cVarBD = f70.v.BD(th);
        if (cVarBD != null) {
            return (String) cVarBD.CL.get("channel_status");
        }
        return null;
    }

    public static final void Z(g16.b2 b2Var, n8 n8Var) {
        g16.b2 b2VarB2;
        g66.bg bgVar;
        g12.z zVar;
        g53.m mVar = (g53.m) b2Var.L(g53.m.class, null);
        if (mVar == null || (b2VarB2 = mVar.B2()) == null || (bgVar = (g66.bg) b2VarB2.L(g66.bg.class, null)) == null) {
            return;
        }
        if (bgVar.M()) {
            bgVar = null;
        }
        if (bgVar != null) {
            c68.b1 b1Var = (c68.b1) b2Var.G(c68.b1.class, null);
            if (!c68.m.B(b1Var, bgVar.D, bgVar.F)) {
                b1Var = null;
            }
            if (b1Var == null || (zVar = (g12.z) b2VarB2.L(g12.z.class, null)) == null) {
                return;
            }
            p90.b9.BF(zVar, null, 0, new kn((Object) b2VarB2, (Object) b1Var, (Object) n8Var, (Object) bgVar, (byte) 19), 3);
        }
    }
}
