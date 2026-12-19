package b96;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import b00.b1;
import b06.n;
import b08.bx;
import b69.t;
import c62.s;
import c70.fh;
import c70.k8;
import c70.wq;
import c72.bb;
import c72.bt;
import c72.c2;
import c79.fb;
import c84.ck;
import c84.cl;
import c84.cs;
import c84.g6;
import com.anthropic.claude.code.remote.navigation.CodeRemote;
import com.anthropic.router.model.Destination;
import d00.cx;
import d00.d2;
import d00.d4;
import d00.d5;
import d00.db;
import d00.dh;
import d00.dj;
import d06.b9;
import d09.lw;
import d2.c5;
import d2.cc;
import d2.cd;
import d37.b5;
import d37.cr;
import d37.d6;
import d37.fn;
import d44.dl;
import d44.h3;
import d44.h9;
import d51.bp;
import d51.cb;
import d52.bd;
import d52.bg;
import d52.bm;
import d52.bn;
import d52.br;
import d52.bv;
import d52.bw;
import d55.kn;
import d56.c1;
import d56.k;
import d62.bq;
import d64.cv;
import d64.dx;
import d65.h;
import d65.p;
import d69.bl;
import d69.c8;
import d71.qp;
import d78.b7;
import d78.v;
import d89.cn;
import e4.d3;
import e4.dn;
import e4.z;
import f33.gs;
import g86.ff;
import h0.ct;
import h70.b0;
import h9.bf;
import h9.c6;
import h9.cf;
import h9.j;
import h9.l;
import h9.m;
import i22.bh;
import j6.w;
import j78.bz;
import j84.ch5;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k32.cw;
import k51.jh;
import k51.jj;
import k56.d1;
import k67.fq;
import k67.gg;
import k84.bk;
import k84.cq;
import k86.bc_;
import k86.r;
import m4.cz;
import m90.jm;
import n4.bs;
import org.chromium.net.R;
import p51.b2;
import p52.b3;
import p69.g;
import p70.q;
import p90.b8;
import z9.b4;
import z9.x;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:14:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(d73.b bVar, String str, r rVar, v vVar, q00.b bVar2, g gVar, p69.b bVar3, g gVar2, p69.b bVar4, w wVar, m mVar, int i) {
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(1034432368);
        byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int iG3 = g51.d.G3(bfVar, wVar, i, 0, g51.d.GX(bfVar, bVar4, i, g51.d.GT(bfVar, gVar2, i, g51.d.GQ(bfVar, bVar3, i, g51.d.HM(bfVar, gVar, i, g51.d.HJ(bfVar, bVar2, i, g51.d.HF(bfVar, vVar, i, g51.d.HB(bfVar, rVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bVar, i, i))))))))));
        if (g51.d.J4(bfVar, iG3)) {
            g73.b bVar5 = (g73.b) g17.b.C(g73.b.class, bfVar);
            c6 c6VarBS = j.BS(gVar, bfVar);
            c6 c6VarBS2 = j.BS(gVar2, bfVar);
            c6 c6VarBS3 = j.BS(bVar4, bfVar);
            c6 c6VarBS4 = j.BS(bVar, bfVar);
            Object objBV = bfVar.BV();
            Object obj = l.B;
            if (objBV == obj) {
                bfVar.CQ(vVar);
                objBV = vVar;
            }
            v vVar2 = (v) objBV;
            b7 b7Var = new b7(bVar, str);
            c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, bfVar.N(vVar2) | bfVar.N(b7Var), new kn(vVar2, b7Var, (byte) 20)), bfVar, 0);
            Integer num = (Integer) bfVar.Q(d65.w.B);
            int iIntValue = num != null ? num.intValue() : 0;
            cf cfVar = (cf) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, bfVar.J(iIntValue), new h(iIntValue, b)), bfVar, 0);
            j.L(bfVar, Integer.valueOf(iIntValue), (p69.j) g51.r.C(bfVar, bfVar.L(cfVar) | bfVar.J(iIntValue) | bfVar.L(c6Var) | bfVar.N(vVar2) | bfVar.N(b7Var), new h9(iIntValue, vVar2, b7Var, cfVar, c6Var)));
            c6 c6Var2 = (c6) j3.b.H(new Object[]{Integer.valueOf(iIntValue)}, (p69.b) g51.r.C(bfVar, false, new d51.c6((byte) 27)), bfVar, 48);
            Integer num2 = (Integer) c6Var2.getValue();
            if (num2 != null) {
                z = num2.intValue() == iIntValue;
            }
            boolean zJ = bfVar.J(iIntValue);
            Object objBV2 = bfVar.BV();
            if (zJ || objBV2 == obj) {
                objBV2 = new LinkedHashSet();
                bfVar.CQ(objBV2);
            }
            Set set = (Set) objBV2;
            c6 c6VarBS5 = j.BS(Integer.valueOf(iIntValue), bfVar);
            c6 c6VarBS6 = j.BS(c6Var2, bfVar);
            c6 c6VarBS7 = j.BS(set, bfVar);
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = ct.B0(bfVar);
            }
            m3.cf cfVar2 = (m3.cf) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == obj) {
                objBV4 = ct.B0(bfVar);
            }
            m3.cf cfVar3 = (m3.cf) objBV4;
            x lifecycle = ((b4) bfVar.Q(b1.B)).getLifecycle();
            p69.b bVar6 = (p69.b) bfVar.Q(gg.C);
            c6 c6VarBS8 = j.BS(bVar6, bfVar);
            Object objBV5 = bfVar.BV();
            if (objBV5 == obj) {
                objBV5 = new bq();
                bfVar.CQ(objBV5);
            }
            bq bqVar = (bq) objBV5;
            fq.D(bVar6, (p69.b) g51.r.C(bfVar, false, new dx(bqVar, (byte) 1)), bfVar, 48);
            if (((Boolean) bVar6.invoke()).booleanValue()) {
                bfVar.CD(387807218);
            } else {
                bfVar.CD(1952172374);
                bqVar.B(bfVar, 6);
            }
            bfVar.Z(false);
            int i24 = iG3 & 896;
            j.J(b2.B, (g) g51.r.C(bfVar, bfVar.N(vVar2) | bfVar.L(c6VarBS7) | bfVar.L(c6Var) | bfVar.N(cfVar3) | bfVar.L(c6VarBS4) | bfVar.L(c6VarBS2) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS6) | bfVar.L(c6VarBS5) | g51.r.D(iG3, 1048576) | bfVar.L(c6VarBS8) | (i24 == 256 || ((iG3 & 512) != 0 && bfVar.N(rVar))) | bfVar.N(cfVar2), new d65.j(rVar, cfVar2, vVar2, cfVar3, c6VarBS7, c6Var, c6VarBS4, c6VarBS2, c6VarBS3, bVar3, c6VarBS6, c6VarBS5, bqVar, c6VarBS8)), bfVar);
            d73.g gVar3 = bVar.B;
            boolean zD = g51.r.D(iG3, 36) | bfVar.N(vVar2) | bfVar.N(b7Var) | bfVar.L(c6Var) | bfVar.L(c6VarBS6) | bfVar.L(c6VarBS5) | g51.r.D(iG3, 1048576) | bfVar.L(c6VarBS) | bfVar.N(bVar5) | bfVar.M(z) | bfVar.N(set) | bfVar.N(cfVar3) | ((57344 & iG3) == 16384 || ((32768 & iG3) != 0 && bfVar.N(bVar2)));
            if (i24 == 256) {
                z8 = true;
            } else {
                z8 = (iG3 & 512) != 0 && bfVar.N(rVar);
            }
            j.P(b7Var, gVar3, (p69.j) g51.r.C(bfVar, zD | z8 | bfVar.L(c6VarBS2) | bfVar.L(c6VarBS3) | bfVar.N(lifecycle) | bfVar.N(cfVar2) | g51.r.D(iG3, 67108864), new d65.m(vVar2, b7Var, bVar5, z, set, cfVar3, bVar2, bVar, rVar, cfVar2, bVar4, bVar3, c6Var, c6VarBS6, c6VarBS5, c6VarBS, str, c6VarBS2, c6VarBS3, lifecycle)), bfVar);
            if (C(c6Var)) {
                bfVar.CD(1952375846);
                qp.B(bfVar, 0);
            } else {
                bfVar.CD(394130226);
            }
            bfVar.Z(false);
            bc_ bc_Var = (bc_) rVar;
            b98.m mVar2 = bc_Var.MG;
            Object ch5Var = null;
            if (mVar2 != null) {
                if (bc_Var.B2()) {
                    mVar2 = null;
                }
                if (mVar2 != null) {
                    ch5Var = new ch5(bc_Var, (byte) 6);
                }
            }
            if (ch5Var == null) {
                bfVar.CD(394170184);
            } else {
                bfVar.CD(394170185);
                cq.B(0, bfVar, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new k(c6Var, (byte) 8)), (p69.k) g51.r.C(bfVar, bfVar.N(ch5Var), new p(ch5Var, (p58.f) (objArr2 == true ? 1 : 0), (byte) (objArr == true ? 1 : 0))));
            }
            bfVar.Z(false);
            F(rVar, ((Boolean) c6Var.getValue()).booleanValue(), ((Boolean) bVar6.invoke()).booleanValue(), wVar, bfVar, ((iG3 >> 18) & 7168) | ((iG3 >> 6) & 14));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d65.k(bVar, str, rVar, vVar, bVar2, gVar, bVar3, gVar2, bVar4, wVar, i);
        }
    }

    public static final String B0(c84.cq cqVar) {
        String strX0 = cqVar.X0();
        return strX0 == null ? cqVar.HJ() : strX0;
    }

    public static final cl B1(g6 g6Var) {
        String str = g6Var.B;
        if (str == null) {
            return null;
        }
        return new cl(str, g6Var.C, null, Long.valueOf(g6Var.D), null, ck.CH, null, null, null, null, null, null, null, null, null, 523740);
    }

    public static final boolean B2(d21.h hVar) {
        return hVar.L != null;
    }

    public static final boolean B3(d27.d dVar) {
        return (dVar instanceof d27.b) && q.H(((d27.b) dVar).CG.D(), "chat_conversation_not_found");
    }

    public static final boolean B4(c84.cq cqVar) {
        return q.H(cqVar.HJ(), "excerpt_from_previous_claude_message.txt");
    }

    public static final boolean B5(d27.d dVar) {
        if (!(dVar instanceof d27.b)) {
            return false;
        }
        d27.b bVar = (d27.b) dVar;
        return bVar.CF == 404 && q.H(bVar.CG.D(), "side_channel_waiting_key_absent");
    }

    public static final k8 B6(String str) {
        k8 k8VarC4;
        if (str == null || (k8VarC4 = C4(str)) != k8.HOME_SCREEN) {
            k8VarC4 = null;
        }
        return k8VarC4 == null ? k8.DEEP_LINK : k8VarC4;
    }

    public static void B7(ByteBuffer byteBuffer, n nVar, ByteBuffer byteBuffer2, n nVar2, b06.v vVar, int i, boolean z) {
        int i24;
        int i39 = vVar.C;
        boolean z8 = nVar.D == 2;
        boolean z10 = nVar2.D == 2;
        int i100 = vVar.B;
        float[] fArr = new float[i100];
        float[] fArr2 = new float[i39];
        for (int i101 = 0; i101 < i; i101++) {
            if (z) {
                int iPosition = byteBuffer2.position();
                for (int i102 = 0; i102 < i39; i102++) {
                    fArr2[i102] = Z(byteBuffer2, z10, z10);
                }
                byteBuffer2.position(iPosition);
            }
            int i103 = 0;
            while (true) {
                i24 = 0;
                if (i103 >= i100) {
                    break;
                }
                fArr[i103] = Z(byteBuffer, z8, z10);
                i103++;
            }
            while (true) {
                if (i24 < i39) {
                    for (int i104 = 0; i104 < i100; i104++) {
                        fArr2[i24] = (fArr[i104] * vVar.D[(i104 * i39) + i24]) + fArr2[i24];
                    }
                    if (z10) {
                        byteBuffer2.putShort((short) bx.H(fArr2[i24], -32768.0f, 32767.0f));
                    } else {
                        byteBuffer2.putFloat(bx.H(fArr2[i24], -1.0f, 1.0f));
                    }
                    fArr2[i24] = 0.0f;
                    i24++;
                }
            }
        }
    }

    public static Object B8(c86.n nVar, String str, String str2, c67.bq bqVar) {
        Object objC = bqVar.CG;
        p51.j.F(objC);
        if (!bqVar.CH) {
            bqVar.CH = true;
            objC = ((c86.p) nVar).B.C(wq.K(new i22.m(bh.CF, "organizations/{organization_uuid}/chat_conversations/{chat_conversation_uuid}/composer_notices"), "organization_uuid", str, "chat_conversation_uuid", str2), g51.p.B(c86.x.class), bqVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((c86.x) fVar.CG).B);
    }

    public static final Object B9(c86.n nVar, String str, String str2, p58.f fVar) {
        return B8(nVar, str, str2, new c67.bq(fVar, (byte) 1));
    }

    public static b9 BB(boolean z) {
        return z ? b9.CLASSIC : b9.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089 A[EDGE_INSN: B:53:0x0089->B:36:0x0089 BREAK  A[LOOP:1: B:32:0x0073->B:55:?], SYNTHETIC] */
    public static d69.bq BC(String str, String str2, String str3, String str4, int i) {
        p52.d dVar;
        Object next;
        d69.c6 c6Var;
        String strB;
        if (!cw.B.H(str)) {
            str = null;
        }
        byte b = 0;
        if (str != null) {
            if (str3 == null) {
                if (str4 != null) {
                }
                dVar = new p52.d(d69.c6.CM, b);
                do {
                    next = null;
                    if (dVar.hasNext()) {
                        break;
                        break;
                    }
                    next = dVar.next();
                } while (!((d69.c6) next).CF.equals(str2));
                c6Var = (d69.c6) next;
                if (c6Var == null) {
                    c6Var = d69.c6.Reader;
                }
                if (str3 == null) {
                    strB = null;
                } else {
                    strB = k33.h.B(str3);
                }
                return new d69.bq(new bl(str, c6Var, strB, str4, i));
            }
            p79.v vVar = c8.B;
            int length = str3.length();
            Iterable iterableX = p76.v.X(1, str3.length());
            int i24 = 0;
            if (!(iterableX instanceof Collection) || !((Collection) iterableX).isEmpty()) {
                Iterator it = iterableX.iterator();
                while (((p76.m) it).CH) {
                    int iNextInt = ((p52.bh) it).nextInt();
                    if (Character.isHighSurrogate(str3.charAt(iNextInt - 1)) && Character.isLowSurrogate(str3.charAt(iNextInt)) && (i24 = i24 + 1) < 0) {
                        p52.v.B2();
                        throw null;
                    }
                }
            }
            int i39 = length - i24;
            if (1 <= i39 && i39 < 201) {
                if (str4 != null || c8.B.H(str4)) {
                    dVar = new p52.d(d69.c6.CM, b);
                    do {
                        next = null;
                        if (dVar.hasNext()) {
                            break;
                        }
                        next = dVar.next();
                    } while (!((d69.c6) next).CF.equals(str2));
                    c6Var = (d69.c6) next;
                    if (c6Var == null) {
                        c6Var = d69.c6.Reader;
                    }
                    if (str3 == null) {
                        strB = null;
                    } else {
                        strB = k33.h.B(str3);
                    }
                    return new d69.bq(new bl(str, c6Var, strB, str4, i));
                }
            }
        }
        return null;
    }

    public static lw BD(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(p52.bl.B7(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), q14.p.F(((bz) entry.getValue()).J().L()));
        }
        return new lw(new q14.b4(linkedHashMap));
    }

    public static lw BF(List list) {
        ArrayList arrayList = new ArrayList(b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(q14.p.D((String) it.next()));
        }
        return new lw(new q14.f(arrayList));
    }

    public static final fh BG(h70.b2 b2Var, String str) {
        String str2;
        h70.p pVarB41 = b2Var.B41();
        if (pVarB41 == null) {
            b0 b0Var = b2Var.JX;
            int i = b2Var.JZ;
            StringBuilder sb = new StringBuilder("ownChatStartAppOpen got a start that opens no chat of its own (mode=");
            sb.append(b0Var);
            if (i != 1) {
                str2 = i != 2 ? "null" : "IN_APP";
            } else {
                str2 = "APP_OPEN";
            }
            sb.append(", origin=");
            sb.append(str2);
            sb.append(")");
            throw new IllegalStateException(sb.toString().toString());
        }
        int i24 = 13;
        Object obj = null;
        if (!(pVarB41 instanceof h70.n)) {
            i24 = 3;
            if (!pVarB41.equals(h70.j.CH)) {
                i24 = 7;
                if (!pVarB41.equals(h70.m.CH)) {
                    i24 = 12;
                    if (!pVarB41.equals(h70.l.CH)) {
                        i24 = 4;
                        if (!pVarB41.equals(h70.k.CH)) {
                            o80.k.X();
                            return null;
                        }
                    }
                }
            }
        }
        if (str == null) {
            str = null;
        }
        return new fh(i24, (Object) str, obj, (byte) 10);
    }

    public static Object BH(c86.n nVar, String str, String str2, String str3, String str4, c67.bq bqVar) {
        Object objC = bqVar.CG;
        p51.j.F(objC);
        if (!bqVar.CH) {
            c86.l lVar = new c86.l(str3, str4);
            bqVar.CH = true;
            i22.k kVar = ((c86.p) nVar).B;
            i22.m mVar = new i22.m(bh.CG, "organizations/{organization_uuid}/chat_conversations/{chat_conversation_uuid}/composer_notices/action");
            mVar.N("organization_uuid", str);
            mVar.N("chat_conversation_uuid", str2);
            mVar.K(lVar, g51.p.B(c86.l.class));
            objC = kVar.C(mVar.C(), g51.p.B(c86.m.class), bqVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        c86.m mVar2 = (c86.m) fVar.CG;
        boolean z = mVar2.B;
        String str5 = mVar2.C;
        return new d27.f(i, z ? new c86.h(str5) : new c86.j(str5));
    }

    public static final Object BJ(c86.n nVar, String str, String str2, String str3, String str4, p58.f fVar) {
        return BH(nVar, str, str2, str3, str4, new c67.bq(fVar, (byte) 2));
    }

    public static final List BK(b87.d dVar) {
        int iT = b0.c.T(dVar, "id");
        int iT2 = b0.c.T(dVar, "seq");
        int iT3 = b0.c.T(dVar, "from");
        int iT4 = b0.c.T(dVar, "to");
        p53.d dVarP = p52.v.P();
        while (dVar.GS()) {
            dVarP.add(new b75.h((int) dVar.getLong(iT), dVar.FX(iT3), dVar.FX(iT4), (int) dVar.getLong(iT2)));
        }
        return p52.b2.DC(p52.v.J(dVarP));
    }

    public static final b75.l BL(b87.b bVar, String str, boolean z) throws Exception {
        b87.d dVarGX = bVar.GX("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iT = b0.c.T(dVarGX, "seqno");
            int iT2 = b0.c.T(dVarGX, "cid");
            int iT3 = b0.c.T(dVarGX, "name");
            int iT4 = b0.c.T(dVarGX, "desc");
            if (iT == -1 || iT2 == -1 || iT3 == -1 || iT4 == -1) {
                jm.H(dVarGX, null);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (dVarGX.GS()) {
                if (((int) dVarGX.getLong(iT2)) >= 0) {
                    int i = (int) dVarGX.getLong(iT);
                    String strFX = dVarGX.FX(iT3);
                    String str2 = dVarGX.getLong(iT4) > 0 ? "DESC" : "ASC";
                    linkedHashMap.put(Integer.valueOf(i), strFX);
                    linkedHashMap2.put(Integer.valueOf(i), str2);
                }
            }
            List listDD = p52.b2.DD(linkedHashMap.entrySet(), new t((byte) 1));
            ArrayList arrayList = new ArrayList(b3.B5(listDD, 10));
            Iterator it = listDD.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getValue());
            }
            List listDT = p52.b2.DT(arrayList);
            List listDD2 = p52.b2.DD(linkedHashMap2.entrySet(), new t((byte) 2));
            ArrayList arrayList2 = new ArrayList(b3.B5(listDD2, 10));
            Iterator it2 = listDD2.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
            }
            b75.l lVar = new b75.l(str, listDT, p52.b2.DT(arrayList2), z);
            jm.H(dVarGX, null);
            return lVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                jm.H(dVarGX, th);
                throw th2;
            }
        }
    }

    public static final void BM(gs gsVar, CodeRemote codeRemote, k8 k8Var, d6 d6Var) {
        if (C2(codeRemote, d6Var)) {
            gsVar.B = k8Var;
        }
    }

    public static final void BN(bb bbVar, String str, d27.g gVar) {
        c2 c2VarN;
        if (q69.c.Z(gVar)) {
            Map map = c98.d.CG;
            c2VarN = new bt("already_verified");
        } else {
            c2VarN = c72.b.N(gVar);
        }
        bb.D(bbVar, c72.h.PHONE_CODE_SEND, c2VarN, str, null, null, null, null, null, null, null, null, null, null, null, 16376);
    }

    public static String BP(int i) {
        if (i != -1) {
            return i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    public static final Object BQ(g gVar, g51.f fVar) {
        return d27.n.B2(30, new d27.q(2, 1000L, 60000L), new b6.bq((byte) 28), null, p74.f.CF, null, gVar, fVar, 88);
    }

    public static g51.n BR() {
        return g51.p.B(s.class);
    }

    public static g51.n BS() {
        return g51.p.B(c79.b2.class);
    }

    public static g51.n BT() {
        return g51.p.B(fb.class);
    }

    public static g51.n BV() {
        return g51.p.B(c94.h.class);
    }

    public static g51.n BW() {
        return g51.p.B(d15.m.class);
    }

    public static g51.n BX() {
        return g51.p.B(d25.v.class);
    }

    public static g51.n BZ() {
        return g51.p.B(d29.d.class);
    }

    public static final boolean C(c6 c6Var) {
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static g51.n C0() {
        return g51.p.B(d34.n.class);
    }

    public static final k8 C1(h58.b bVar) {
        String str = bVar.K7;
        return str != null ? C4(str) : k8.NOTIFICATION;
    }

    public static final boolean C2(Destination destination, d6 d6Var) {
        return destination.equals(CodeRemote.INSTANCE) && d6Var.B.F();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b5 A[PHI: r3 r5 r6 r7 r8 r13 r14
      0x01b5: PHI (r3v6 g16.b2) = (r3v4 g16.b2), (r3v7 g16.b2) binds: [B:49:0x016b, B:65:0x01b3] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r5v7 int) = (r5v5 int), (r5v8 int) binds: [B:49:0x016b, B:65:0x01b3] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r6v5 p90.b4) = (r6v3 p90.b4), (r6v6 p90.b4) binds: [B:49:0x016b, B:65:0x01b3] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r7v1 ??) = (r7v0 ??), (r7v3 ??) binds: [B:49:0x016b, B:65:0x01b3] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r8v3 d38.h3) = (r8v2 d38.h3), (r8v4 d38.h3) binds: [B:49:0x016b, B:65:0x01b3] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r13v5 g53.m) = (r13v3 g53.m), (r13v6 g53.m) binds: [B:49:0x016b, B:65:0x01b3] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r14v5 java.lang.String) = (r14v3 java.lang.String), (r14v6 java.lang.String) binds: [B:49:0x016b, B:65:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x022d A[PHI: r3 r5 r7 r8 r13 r14
      0x022d: PHI (r3v13 g16.b2) = (r3v9 g16.b2), (r3v14 g16.b2) binds: [B:77:0x0202, B:81:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r5v14 int) = (r5v10 int), (r5v15 int) binds: [B:77:0x0202, B:81:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r7v12 ??) = (r7v28 ??), (r7v29 ??) binds: [B:77:0x0202, B:81:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r8v10 d38.h3) = (r8v6 d38.h3), (r8v11 d38.h3) binds: [B:77:0x0202, B:81:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r13v12 g53.m) = (r13v8 g53.m), (r13v13 g53.m) binds: [B:77:0x0202, B:81:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r14v12 java.lang.String) = (r14v8 java.lang.String), (r14v13 java.lang.String) binds: [B:77:0x0202, B:81:0x022b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0234 A[PHI: r3 r5 r7 r8 r13 r14
      0x0234: PHI (r3v11 g16.b2) = (r3v6 g16.b2), (r3v12 g16.b2) binds: [B:66:0x01b5, B:83:0x022e] A[DONT_GENERATE, DONT_INLINE]
      0x0234: PHI (r5v12 int) = (r5v7 int), (r5v13 int) binds: [B:66:0x01b5, B:83:0x022e] A[DONT_GENERATE, DONT_INLINE]
      0x0234: PHI (r7v10 ??) = (r7v1 ??), (r7v11 ??) binds: [B:66:0x01b5, B:83:0x022e] A[DONT_GENERATE, DONT_INLINE]
      0x0234: PHI (r8v8 d38.h3) = (r8v3 d38.h3), (r8v9 d38.h3) binds: [B:66:0x01b5, B:83:0x022e] A[DONT_GENERATE, DONT_INLINE]
      0x0234: PHI (r13v10 g53.m) = (r13v5 g53.m), (r13v11 g53.m) binds: [B:66:0x01b5, B:83:0x022e] A[DONT_GENERATE, DONT_INLINE]
      0x0234: PHI (r14v10 java.lang.String) = (r14v5 java.lang.String), (r14v11 java.lang.String) binds: [B:66:0x01b5, B:83:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x0265  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0138, code lost:
    
        if (r4 == r9) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01a1, code lost:
    
        if (r4 != r9) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e4, code lost:
    
        if (r4 == r9) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0222, code lost:
    
        if (r4 != r9) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x022e, code lost:
    
        if (r1 == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x025f, code lost:
    
        if (r4 == r9) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [d27.d] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18, types: [d27.d] */
    /* JADX WARN: Type inference failed for: r7v22, types: [d27.d] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object C3(g53.m r13, java.lang.String r14, d46.b r15) {
        /*
            Method dump skipped, instruction units count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b96.b.C3(g53.m, java.lang.String, d46.b):java.lang.Object");
    }

    public static final k8 C4(String str) {
        if (str.equals("Widget") || str.equals("WidgetTile") || str.equals("Shortcut")) {
            return k8.HOME_SCREEN;
        }
        if (str.equals("DeepLink")) {
            return k8.DEEP_LINK;
        }
        return (str.equals("Notification") || str.equals("ResearchPush")) ? k8.NOTIFICATION : k8.UNSPECIFIED;
    }

    public static final void D(p69.b bVar, c6 c6Var, c6 c6Var2, c6 c6Var3) {
        c6Var.setValue(Boolean.TRUE);
        Integer num = (Integer) ((c6) c6Var2.getValue()).getValue();
        int iIntValue = ((Number) c6Var3.getValue()).intValue();
        if (num == null || num.intValue() != iIntValue) {
            ((c6) c6Var2.getValue()).setValue(Integer.valueOf(((Number) c6Var3.getValue()).intValue()));
            bVar.invoke();
        }
    }

    public static final void F(r rVar, boolean z, boolean z8, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1193616077);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, rVar, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            d3.j jVarC = d3.k.C(z ? 1.0f : 0.0f, null, 0.0f, "Artifact Loading Fade Transition", bfVar, 3072, 22);
            g51.h.B(bfVar, bk.V(dn.F(wVar, 1.0f), bfVar), z.D(j6.c.CF, false));
            e4.b3 b3Var = e4.b3.B;
            float fFloatValue = ((Number) jVarC.getValue()).floatValue();
            j6.s sVar = j6.s.CF;
            ((bc_) rVar).T(fFloatValue, z8, dn.F(sVar, 1.0f), bfVar, ((iC5 >> 3) & 112) | 384 | ((iC5 << 9) & 7168));
            boolean z10 = !z;
            cc ccVarJ = c5.J(null, 0.01f, 1);
            cd cdVarK = c5.K(null, 0.0f, 3);
            w wVarB = b3Var.B(sVar, j6.c.CK);
            i9.d dVar = h45.b3.C;
            if (dVar == null) {
                dVar = new i9.d(1103593775, new cr((byte) 14), false);
                h45.b3.C = dVar;
            }
            d2.r.G(200064, 16, ccVarJ, cdVarK, bfVar, wVarB, null, dVar, z10);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d65.l((Object) rVar, z, z8, (Object) wVar, i, (byte) 0);
        }
    }

    public static final void G(int i, int i24, m mVar, w wVar, String str, p69.b bVar, boolean z) {
        bf bfVar = (bf) mVar;
        bfVar.CG(971499108);
        int iC6 = g51.d.C6(bfVar, z, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iC6)) {
            int i39 = i24 & 4;
            w wVar2 = j6.s.CF;
            if (i39 != 0) {
                wVar = wVar2;
            }
            if ((i24 & 8) != 0) {
                z = false;
            }
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140ab7, bfVar);
            d3 d3Var = h0.b3.B;
            j93.b3 b3Var = j93.b4.B;
            h0.b2 b2VarG = h0.b3.G(0L, j93.b4.B(bfVar).B.BQ(), 0L, bfVar, 13);
            boolean z8 = z;
            byte b = 0;
            d1 d1VarBV = k56.cr.BV(z8, null, bfVar, (iC6 >> 9) & 14, 2);
            bs bsVar = j93.b4.D(bfVar).W.B.R;
            w wVarM = dn.M(wVar, 40.0f, 0.0f, 2);
            if (z) {
                bfVar.CD(-1854095662);
                boolean zL = bfVar.L(strS);
                Object objBV = bfVar.BV();
                if (zL || objBV == l.B) {
                    objBV = k56.cr.G(wVar2, strS);
                    bfVar.CQ(objBV);
                }
                wVar2 = (w) objBV;
            } else {
                bfVar.CD(1602760012);
            }
            bfVar.Z(false);
            ff.C((p69.b) g51.r.C(bfVar, g51.r.D(iC6, 2080), new d52.b9(z8, bVar, (byte) 1)), wVarM.TS(wVar2), false, null, b2VarG, null, null, d1VarBV, bsVar, false, i9.k.G(-166549729, new bg(z8, str, b), bfVar), bfVar, 0, 6, 620);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.bh(str, bVar, wVar, z, i, i24, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    public static final void H(String str, p69.b bVar, g gVar, boolean z, boolean z8, p69.b bVar2, p69.b bVar3, p69.b bVar4, boolean z10, k1.b2 b2Var, w wVar, w wVar2, m mVar, int i, int i24) {
        boolean z11;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2121870682);
        int iFS = g51.d.FS(bfVar, b2Var, i, g51.d.FB(bfVar, z10, i, g51.d.GT(bfVar, bVar4, i, g51.d.GQ(bfVar, bVar3, i, g51.d.GM(bfVar, bVar2, i, g51.d.CC(bfVar, z8, i, g51.d.BV(bfVar, z, i, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))))))));
        int iF = g51.d.F(bfVar, wVar, i24, i24);
        if ((i24 & 48) == 0) {
            iF |= bfVar.L(wVar2) ? 32 : 16;
        }
        if ((306783379 & iFS) == 306783378) {
            z11 = (iF & 19) != 18;
        }
        if (bfVar.C1(z11, iFS & 1)) {
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = e8.l.K(bfVar);
            }
            f1.d dVar = (f1.d) objBV;
            int i39 = iFS << 9;
            cb.D(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141839, bfVar), g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141836, new Object[]{str}, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14183a, bfVar), bVar2, dn.F(wVar2, 1.0f), null, z, z8, null, 0, null, 0.0f, null, null, dVar, i9.k.G(1178105056, new d51.bz(bVar, gVar, z, z8, bVar2, dVar, b2Var, bVar4, wVar, z10, bVar3), bfVar), bfVar, ((iFS >> 6) & 7168) | (3670016 & i39) | (i39 & 29360128), 1572864, 48928);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd(str, bVar, gVar, z, z8, bVar2, bVar3, bVar4, z10, b2Var, wVar, wVar2, i, i24);
        }
    }

    public static final void J(bp bpVar, c1 c1Var, p69.b bVar, p69.b bVar2, p69.b bVar3, boolean z, w wVar, w wVar2, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-596921391);
        byte b = 0;
        int iF4 = g51.d.F4(bfVar, wVar2, i, 0, g51.d.DB(bfVar, wVar, i, g51.d.CV(bfVar, z, i, g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, c1Var, i, g51.d.F(bfVar, bpVar, i, i))))))));
        if (g51.d.JB(bfVar, iF4)) {
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            i3.b.K(c1Var.CN, (p69.j) g51.r.C(bfVar, g51.r.D(iF4, 256), new bm(bVar, b)), bfVar, 0);
            i3.b.K(c1Var.CP, (p69.j) g51.r.C(bfVar, g51.r.D(iF4, 4), new bn(bpVar, b)), bfVar, 0);
            int i24 = iF4 << 9;
            H(c1Var.CH, (p69.b) g51.r.C(bfVar, g51.r.D(iF4, 32), new d52.bl(c1Var, b)), (g) g51.r.C(bfVar, g51.r.D(iF4, 36), new d51.p((Object) bpVar, (Object) c1Var, (byte) 6)), ((Boolean) c1Var.K1.getValue()).booleanValue(), q.H((d56.r) c1Var.K0.getValue(), d56.p.CH), (p69.b) g51.r.C(bfVar, g51.r.D(iF4, 36), new d50.bq(bpVar, c1Var, (byte) 11)), bVar2, bVar3, z, b2Var, wVar, wVar2, bfVar, (3670016 & i24) | 805306368 | (29360128 & i24) | (i24 & 234881024), (iF4 >> 18) & 126);
            k61.h hVarBJ = k26.h.BJ(bfVar);
            j.L(bfVar, b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ), new d52.b1(hVarBJ, b2Var, (byte) 1)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dl(bpVar, c1Var, bVar, bVar2, bVar3, z, wVar, wVar2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v39 */
    public static final void K(d56.x xVar, p69.b bVar, w wVar, w wVar2, m mVar, int i) {
        bf bfVar;
        g gVar;
        int i24;
        bf bfVar2 = (bf) mVar;
        bfVar2.CG(2014912794);
        byte b = 0;
        int iC5 = g51.d.C5(bfVar2, wVar2, i, 0, g51.d.BB(bfVar2, wVar, i, g51.d.G7(bfVar2, bVar, i, g51.d.F(bfVar2, xVar, i, i))));
        if (g51.d.JC(bfVar2, iC5)) {
            c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar2);
            Object objBV = bfVar2.BV();
            h9.bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = e8.l.B0(bfVar2);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            l01.b.D((g) g51.r.C(bfVar2, bfVar2.N(b1Var) | g51.r.D(iC5, 4), new d52.bp(b1Var, xVar, b)), bfVar2, 0);
            Object objBV2 = bfVar2.BV();
            if (objBV2 == bsVar) {
                objBV2 = e8.l.K(bfVar2);
            }
            f1.d dVar = (f1.d) objBV2;
            cb.D(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141839, bfVar2), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141838, bfVar2), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142805, bfVar2), bVar, dn.F(wVar2, 1.0f), null, false, xVar.P2(), wVar, 0, null, 0.0f, null, null, dVar, i9.k.G(-1476077100, new d47.bd(bVar, dVar, xVar, b2Var, b1Var), bfVar2), bfVar2, ((iC5 << 6) & 7168) | ((iC5 << 18) & 234881024), 1572864, 48736);
            bfVar = bfVar2;
            i33.z zVar = (i33.z) g17.b.C(i33.z.class, bfVar);
            int i39 = 0;
            byte b44 = 3;
            Class cls = null;
            p69.b bVar2 = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iC5, 4), new d51.cr(0, xVar, cls, "", "9d404a0a53e1", i39, b44)));
            g gVar2 = (g) ((p70.m) g51.r.C(bfVar, g51.r.D(iC5, 4), new d52.q(1, xVar, cls, "", "4584ef717562", i39, b44)));
            p69.b bVar3 = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iC5, 4), new d51.cr(0, xVar, cls, "", "47c4bce162e6", i39, (byte) 4)));
            bfVar.CD(526390095);
            if (((Boolean) bfVar.Q(cz.B)).booleanValue()) {
                bfVar.Z(false);
                gVar = null;
                i24 = 0;
            } else {
                Context context = (Context) bfVar.Q(m4.bf.C);
                c6 c6VarBS = j.BS(bVar2, bfVar);
                c6 c6VarBS2 = j.BS(gVar2, bfVar);
                c6 c6VarBS3 = j.BS(bVar3, bfVar);
                p69.j jVar = (p69.j) g51.r.C(bfVar, bfVar.N(context) | bfVar.L(c6VarBS2) | bfVar.L(c6VarBS3), new fn(context, c6VarBS2, c6VarBS3, (byte) 7));
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = new c1.p();
                    bfVar.CQ(objBV3);
                }
                b7.x xVarBK = k26.b4.BK((c1.p) objBV3, (g) g51.r.C(bfVar, bfVar.L(jVar), new h50.c2(jVar, (byte) 10)), bfVar, 0);
                g gVar3 = (g) g51.r.C(bfVar, bfVar.L(xVarBK), new k05.d(xVarBK, (byte) 12));
                Object objBV4 = bfVar.BV();
                if (objBV4 == bsVar) {
                    objBV4 = j.B0(bfVar);
                    bfVar.CQ(objBV4);
                }
                b8 b8Var = (b8) objBV4;
                boolean zL = bfVar.L(context) | bfVar.L(gVar3) | bfVar.L(b8Var);
                Object objBV5 = bfVar.BV();
                if (zL || objBV5 == bsVar) {
                    objBV5 = new h3((Object) b8Var, (Object) context, (Object) gVar3, (Object) c6VarBS, (byte) 6);
                    bfVar.CQ(objBV5);
                }
                gVar = (g) objBV5;
                i24 = 0;
                bfVar.Z(false);
            }
            g gVar4 = gVar;
            c6 c6Var = (c6) j3.b.H(new Object[i24], (p69.b) g51.r.C(bfVar, i24, new d51.c6((byte) 3)), bfVar, 48);
            p69.j jVar2 = (p69.j) g51.r.C(bfVar, bfVar.L(c6Var) | g51.r.D(iC5, 4) | bfVar.N(zVar) | bfVar.L(gVar4), new d40.l((Object) xVar, (Object) gVar4, (Object) c6Var, (Object) zVar, (byte) 3));
            b2 b2Var2 = b2.B;
            j.L(bfVar, b2Var2, jVar2);
            k61.h hVarBJ = k26.h.BJ(bfVar);
            j.L(bfVar, b2Var2, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ), new d52.b1(hVarBJ, b2Var, (byte) 2)));
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) xVar, (Object) bVar, (Object) wVar, (Object) wVar2, i, (byte) 9);
        }
    }

    public static final void L(bp bpVar, w wVar, d56.x xVar, m mVar, int i) {
        int i24;
        d56.x xVarB6 = xVar;
        w wVar2 = wVar;
        com.anthropic.claude.app.onboarding.f fVar = bpVar.B;
        bf bfVar = (bf) mVar;
        bfVar.CG(1093124888);
        int iBH = g51.d.BH(bfVar, xVarB6, i, 6, g51.d.B5(bfVar, wVar, i, 6, g51.d.F(bfVar, bpVar, i, i)));
        if (g51.d.JF(bfVar, iBH)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                xVarB6 = q69.c.B6(bfVar);
                i24 = iBH & (-897);
                wVar2 = j6.s.CF;
            } else {
                bfVar.C4();
                i24 = iBH & (-897);
            }
            bfVar.B0();
            g gVar = (g) g51.r.C(bfVar, false, new d48.g((byte) 25));
            byte b = 0;
            final d52.bs bsVar = (d52.bs) l01.b.Q(p70.b8.B(d52.bs.class), l01.b.L(p70.b8.B(d52.bs.class)), null, gVar, bfVar, 4);
            bw bwVar = (bw) bsVar.CF.getValue();
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.N(bsVar) | bfVar.L(xVarB6) | g51.r.D(i24, 4), new c09.b3((Object) bsVar, (Object) xVarB6, (Object) bpVar, (byte) 17));
            j.J(bsVar, (g) g51.r.C(bfVar, bfVar.N(bsVar), new b63.b(bsVar, (byte) 27)), bfVar);
            boolean z = bwVar instanceof bv;
            if (!z || fVar.PJ()) {
                bfVar.CD(842483210);
            } else {
                bfVar.CD(-1773939928);
                b4.b.C(bVar, false, bfVar, 0, 2);
            }
            bfVar.Z(false);
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.N(bsVar) | g51.r.D(i24, 4), new d50.bq(bsVar, bpVar, (byte) 12));
            l01.b.B(bwVar instanceof d52.bt, bVar2, bfVar, 0);
            final byte b44 = 0;
            i3.b.K(xVarB6.K3, (p69.j) g51.r.C(bfVar, bfVar.N(bsVar) | bfVar.N(b2Var) | bfVar.L(xVarB6) | g51.r.D(i24, 4) | bfVar.L(bVar), new br(bsVar, b2Var, xVarB6, bpVar, bVar, b)), bfVar, 0);
            final byte b56 = 1;
            i3.b.K(xVarB6.K4, (p69.j) g51.r.C(bfVar, g51.r.D(i24, 4), new bn(bpVar, b56)), bfVar, 0);
            final p69.b bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(i24, 4) | bfVar.L(xVarB6), new d50.bq(bpVar, xVarB6, (byte) 13));
            j.P(xVarB6, bpVar, (p69.j) g51.r.C(bfVar, bfVar.L(xVarB6) | g51.r.D(i24, 4), new c67.bn(xVarB6, bpVar, (byte) 25)), bfVar);
            jj jjVarBJ = k51.b4.BJ(bfVar);
            jh jhVarB = jjVarBJ.B(bfVar, 0);
            jh jhVarB2 = jjVarBJ.B(bfVar, 0);
            if (fVar.P8() != null || fVar.PJ()) {
                bfVar.CD(845086218);
                bfVar.Z(false);
            } else {
                bfVar.CD(844781581);
                jh jhVar = jhVarB2;
                if (z) {
                    jhVar = jhVarB;
                }
                cn.D(xVarB6, jhVar, (p69.b) g51.r.C(bfVar, bfVar.N(bsVar) | bfVar.L(bVar3), new p69.b() { // from class: d52.bk
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b44;
                        p51.b2 b2Var2 = p51.b2.B;
                        p69.b bVar4 = bVar3;
                        bs bsVar2 = bsVar;
                        switch (b78) {
                            case 0:
                                if (((bw) bsVar2.CF.getValue()) instanceof bv) {
                                    bsVar2.B(new bv(true));
                                }
                                bVar4.invoke();
                                break;
                            default:
                                bsVar2.B(new bv(true));
                                bVar4.invoke();
                                break;
                        }
                        return b2Var2;
                    }
                }), bfVar, 0);
                bfVar.Z(false);
            }
            if (bwVar == null) {
                throw b5.W(-1773853585, false, bfVar);
            }
            if (bwVar instanceof bv) {
                bfVar.CD(-1773852597);
                K(xVarB6, (p69.b) g51.r.C(bfVar, bfVar.N(bsVar) | bfVar.L(bVar3), new p69.b() { // from class: d52.bk
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b56;
                        p51.b2 b2Var2 = p51.b2.B;
                        p69.b bVar4 = bVar3;
                        bs bsVar2 = bsVar;
                        switch (b78) {
                            case 0:
                                if (((bw) bsVar2.CF.getValue()) instanceof bv) {
                                    bsVar2.B(new bv(true));
                                }
                                bVar4.invoke();
                                break;
                            default:
                                bsVar2.B(new bv(true));
                                bVar4.invoke();
                                break;
                        }
                        return b2Var2;
                    }
                }), jhVarB.B(), wVar2, bfVar, (i24 << 6) & 7168);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1773842772);
                J(bpVar, ((d52.bt) bwVar).CG, bVar, bVar2, bVar3, xVarB6.P2(), jhVarB2.B(), wVar2, bfVar, (i24 & 14) | ((i24 << 18) & 29360128));
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) bpVar, (Object) wVar2, (Object) xVarB6, i, (byte) 6);
        }
    }

    public static final c70.bh M(int i) {
        switch (i) {
            case 0:
                return c70.bh.ALARM;
            case 1:
                return c70.bh.BACKUP;
            case 2:
                return c70.bh.BOOT_COMPLETE;
            case 3:
                return c70.bh.BROADCAST;
            case 4:
                return c70.bh.CONTENT_PROVIDER;
            case 5:
                return c70.bh.JOB;
            case 6:
                return c70.bh.LAUNCHER;
            case 7:
                return c70.bh.LAUNCHER_RECENTS;
            case 8:
                return c70.bh.OTHER;
            case 9:
                return c70.bh.PUSH;
            case 10:
                return c70.bh.SERVICE;
            case 11:
                return c70.bh.START_ACTIVITY;
            default:
                return c70.bh.UNRECOGNIZED;
        }
    }

    public static final d64.j N(cv cvVar, d64.b bVar, d64.c cVar) {
        if (bVar.K0 == 2) {
            return d64.d.CH;
        }
        String str = bVar.JZ;
        if (str != null) {
            if (cVar.B38(str)) {
                return d64.h.CH;
            }
            String str2 = (String) cvVar.K0.get(new k32.b7(str));
            if (str2 != null) {
                return new d64.f(str2);
            }
        }
        return d64.g.CH;
    }

    public static boolean P(n nVar) {
        if (nVar.B == -1 || nVar.C == -1) {
            return false;
        }
        int i = nVar.D;
        return i == 2 || i == 4;
    }

    public static Parcelable Q(Parcelable parcelable, Parcelable.Creator creator) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList R(List list, Parcelable.Creator creator) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(Q((Parcelable) list.get(i), creator));
        }
        return arrayList;
    }

    public static final String S(d00.bt btVar) {
        boolean z = btVar instanceof d5;
        if (z) {
            String str = ((d5) btVar).B;
            if (str == null) {
                str = "";
            }
            return "remote:".concat(str);
        }
        boolean z8 = btVar instanceof db;
        if (z8) {
            ((db) btVar).B.getClass();
            return "request_permission:default_assistant";
        }
        boolean z10 = btVar instanceof dj;
        if (z10) {
            ((dj) btVar).B.getClass();
            return "set_code_mode:auto";
        }
        if (btVar instanceof d00.b) {
            return "add_widget";
        }
        if (btVar instanceof cx) {
            return "new_chat";
        }
        if (btVar instanceof d00.d1) {
            return "open_authenticated_webview";
        }
        if (btVar instanceof d2) {
            return "open_link";
        }
        if (btVar instanceof d4) {
            return "refresh_cache";
        }
        if (z) {
            return "remote";
        }
        if (z8) {
            return "request_permission";
        }
        if (btVar instanceof dh) {
            return "send_message";
        }
        return z10 ? "set_code_mode" : "start_voice_call";
    }

    public static final String T(c84.cn cnVar) {
        String str = cnVar.F.B;
        if (p79.b5.C5(str, "/", false)) {
            if (!p79.b5.C5(str, "//", false)) {
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '\\' && !Character.isISOControl(cCharAt)) {
                    }
                }
                k26.b8.B(str);
                return str;
            }
        }
        return null;
    }

    public static final c84.cc V(cs csVar) {
        c84.cc ccVar = csVar.F;
        return ccVar == null ? csVar.D : ccVar;
    }

    public static final String W(c84.cq cqVar) {
        if (cqVar instanceof cs) {
            cs csVar = (cs) cqVar;
            String str = csVar.J;
            return str == null ? csVar.C : str;
        }
        if (cqVar instanceof c84.cn) {
            c84.cn cnVar = (c84.cn) cqVar;
            String str2 = cnVar.J;
            return str2 == null ? cnVar.C : str2;
        }
        if (!(cqVar instanceof cl)) {
            String str3 = ((c84.d2) cqVar).C;
            return str3 == null ? "" : str3;
        }
        cl clVar = (cl) cqVar;
        String str4 = clVar.G;
        return str4 == null ? clVar.C : str4;
    }

    public static Drawable X(Context context, int i) {
        return c6.z.D().F(context, i);
    }

    public static float Z(ByteBuffer byteBuffer, boolean z, boolean z8) {
        if (z8) {
            if (z) {
                return byteBuffer.getShort();
            }
            float f = byteBuffer.getFloat();
            return bx.H(f * (f < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
        }
        if (!z) {
            return byteBuffer.getFloat();
        }
        short s = byteBuffer.getShort();
        return s / (s < 0 ? 32768 : 32767);
    }
}
