package j10;

import c70.wq;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.b08;
import d98.c68;
import f16.vc;
import f36.v6;
import g59.b1;
import g59.b2;
import g59.z;
import i97.vh;
import j18.b20;
import j18.b21;
import j18.b25;
import j18.bj9;
import j18.bk4;
import j18.bk8;
import j18.bm7;
import j18.bq1;
import j18.c66;
import j18.cj6;
import j18.ds2;
import j18.ds5;
import j18.ds6;
import j18.ds7;
import j18.ds8;
import j18.f17;
import j18.f20;
import j18.f21;
import j18.f95;
import j18.f97;
import j18.f98;
import j18.z3;
import j18.z4;
import j18.z5;
import j18.zq;
import j18.zr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonDecodingException;
import p52.v;

/* JADX INFO: loaded from: classes2.dex */
public final class bj implements b6 {
    public final i22.k B;
    public final j11.cd C;
    public final q14.c D;
    public final g12.j F;
    public final g62.c G;
    public final p69.k H;
    public final i71.f J;

    public bj(i22.k kVar, j11.cd cdVar, q14.c cVar, g12.j jVar, g62.c cVar2, p69.k kVar2, i71.f fVar) {
        this.B = kVar;
        this.C = cdVar;
        this.D = cVar;
        this.F = jVar;
        this.G = cVar2;
        this.H = kVar2;
        this.J = fVar;
    }

    public static d27.g B4(j18.hx hxVar, int i, String str, String str2) {
        bj9 bj9VarBK = bk4.BK(hxVar, false);
        if (bj9VarBK != null) {
            return new d27.f(i, bj9VarBK);
        }
        g59.b1.M(g59.b1.B, new SilentException(str), null, g59.z.CG, null, p52.v.S(str2), 26);
        return new d27.c(new SerializationException("update ack row failed projection"));
    }

    public static i22.n G(String str, String str2, String str3, Long l, Integer num) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/attached_outputs/{artifact_id}");
        mVar.P = true;
        mVar.N("channel_id", str);
        mVar.N("artifact_id", str2);
        mVar.S("rendition", str3);
        mVar.Q(l, "range_offset");
        mVar.P(num, "range_length");
        return mVar.C();
    }

    public static i22.n J(String str, b20 b20Var) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/files:open");
        mVar.P = true;
        mVar.N("channel_id", str);
        mVar.K(b20Var, i94.bt.BL());
        return mVar.C();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0082, code lost:
    
        if (r3 == r4) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(java.lang.String r10, java.lang.String r11, java.lang.String r12, j10.b8 r13) {
        /*
            r9 = this;
            java.lang.Object r3 = r13.CK
            p51.j.F(r3)
            byte r0 = r13.CM
            p59.b r4 = p59.b.CF
            r2 = 2
            r7 = 0
            r8 = 1
            if (r0 == 0) goto L1a
            java.lang.String r12 = r13.CJ
            if (r0 == r8) goto L15
            j18.h r12 = (j18.h) r12
            goto L85
        L15:
            java.lang.String r11 = r13.CH
            java.lang.String r10 = r13.CG
            goto L45
        L1a:
            j11.bs r5 = new j11.bs
            r5.<init>(r2, r10, r11, r7)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r0 = "emoji"
            q14.b9 r1 = q14.p.D(r12)
            java.lang.Object r0 = r3.put(r0, r1)
            q14.n r0 = (q14.n) r0
            q14.b4 r6 = new q14.b4
            r6.<init>(r3)
            r13.CG = r10
            r13.CH = r11
            r13.CJ = r12
            r13.CM = r8
            p69.k r0 = r9.H
            java.lang.Object r3 = r0.invoke(r5, r6, r13)
            if (r3 == r4) goto L84
        L45:
            j18.gc r3 = (j18.gc) r3
            j18.h r5 = new j18.h
            r5.<init>(r12, r3)
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CG
            java.lang.String r1 = "v1/code/channels/{channel_id}/messages/{message_id}/reactions"
            r3.<init>(r0, r1)
            java.lang.String r0 = "channel_id"
            r3.N(r0, r10)
            java.lang.String r0 = "message_id"
            r3.N(r0, r11)
            g51.n r0 = i90.l.B7()
            r3.K(r5, r0)
            i22.n r5 = r3.C()
            g51.n r0 = i93.h.BH()
            q09.d r3 = q10.b.C(r0)
            q09.c r3 = (q09.c) r3
            r13.CG = r7
            r13.CH = r7
            r13.CJ = r7
            r13.CM = r2
            i22.k r9 = r9.B
            java.lang.Object r3 = r9.C(r5, r3, r13)
            if (r3 != r4) goto L85
        L84:
            return r4
        L85:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto Lac
            if (r0 == 0) goto L91
            return r3
        L91:
            d27.f r3 = (d27.f) r3
            int r4 = r3.CF
            java.lang.Object r0 = r3.CG
            j18.hg r0 = (j18.hg) r0
            r1 = 0
            if (r0 == 0) goto La6
            java.util.List r0 = r0.B38()
            if (r0 == 0) goto La6
            java.util.ArrayList r1 = j18.bk4.BJ(r0)
        La6:
            d27.f r0 = new d27.f
            r0.<init>(r4, r1)
            return r0
        Lac:
            o80.k.X()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.B(java.lang.String, java.lang.String, java.lang.String, j10.b8):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r3 != r7) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(java.lang.String r10, j18.b20 r11, java.lang.Long r12, d98.c68 r13) {
        /*
            r9 = this;
            java.lang.Object r3 = r13.CH
            p51.j.F(r3)
            byte r0 = r13.CJ
            r2 = 1
            if (r0 == 0) goto L14
            if (r0 == r2) goto L13
            long r5 = r13.CG
            java.lang.Object r4 = r13.CK
            j18.b21 r4 = (j18.b21) r4
            goto L53
        L13:
            return r3
        L14:
            i22.k r3 = r9.B
            p59.b r7 = p59.b.CF
            if (r12 == 0) goto L85
            long r0 = r12.longValue()
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L85
            long r0 = r12.longValue()
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 >= 0) goto L30
            r0 = r4
        L30:
            long r5 = j10.bk.B(r0)
            r0 = 4096(0x1000, double:2.0237E-320)
            long r0 = r0 + r5
            j18.b21 r4 = new j18.b21
            r4.<init>()
            i22.n r10 = J(r10, r11)
            j10.b7 r2 = new j10.b7
            r8 = 3
            r2.<init>(r9, r0, r8)
            r13.CK = r4
            r13.CG = r5
            r0 = 2
            r13.CJ = r0
            java.lang.Object r3 = r3.G(r10, r2, r13)
            if (r3 == r7) goto L95
        L53:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto L80
            if (r0 == 0) goto L5f
            return r3
        L5f:
            d27.f r3 = (d27.f) r3
            int r7 = r3.CF
            java.lang.Object r3 = r3.CG
            j18.b21 r3 = (j18.b21) r3
            if (r3 == 0) goto L7a
            java.lang.String r0 = r3.B38()
            int r0 = r0.length()
            long r0 = (long) r0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L77
            r3 = 0
        L77:
            if (r3 == 0) goto L7a
            r4 = r3
        L7a:
            d27.f r0 = new d27.f
            r0.<init>(r7, r4)
            return r0
        L80:
            o80.k.X()
            r0 = 0
            return r0
        L85:
            i22.n r10 = J(r10, r11)
            g51.n r0 = i94.bw.BR()
            r13.CJ = r2
            java.lang.Object r0 = r3.C(r10, r0, r13)
            if (r0 != r7) goto L96
        L95:
            return r7
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.B0(java.lang.String, j18.b20, java.lang.Long, d98.c68):java.lang.Object");
    }

    public final Object B1(String str, String str2, j18.lh lhVar, b9 b9Var) {
        bj9 bj9VarBK;
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/decisions/{message_id}/choose");
            mVar.P = true;
            mVar.N("channel_id", str);
            mVar.N("message_id", str2);
            mVar.K(lhVar, i94.b.B5());
            i22.n nVarC = mVar.C();
            g51.n nVarBG = i94.bt.BG();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarBG, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        j18.lj ljVar = (j18.lj) fVar.CG;
        j18.hx hxVarB39 = ljVar.B39();
        if (hxVarB39 == null) {
            bj9VarBK = null;
        } else {
            bj9VarBK = bk4.BK(hxVarB39, false);
            if (bj9VarBK == null) {
                g59.b1 b1Var = g59.b1.B;
                List listS = p52.v.S("channel-decision-choose-ack-drop");
                g59.b1.K(g59.z.CG, "Channel decision choose ack row failed projection", new g59.b2[0], null, listS, 40);
                bj9VarBK = null;
            }
        }
        return new d27.f(i, new j18.lk(bj9VarBK, ljVar.B38()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00f8, code lost:
    
        if (r3 == r16) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B2(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, p80.n r16, q14.b4 r17, j10.bg r18) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.B2(java.lang.String, java.lang.String, java.lang.String, java.lang.String, p80.n, q14.b4, j10.bg):java.lang.Object");
    }

    public final Object B3(List list, String str, j18.gd gdVar, List list2, p58.f fVar) {
        return p90.b9.BX(this.F.getDefault(), new v6((Object) list, str, (Object) gdVar, (Object) list2, (byte) 14), fVar);
    }

    public final Object B5(String str, String str2, String str3, String str4, b9 b9Var) {
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CH, "v1/code/channels/{channel_id}/draft");
            mVar.P = true;
            mVar.N("channel_id", str);
            mVar.K(new bk8(str2, str3, str4), i93.x.C6());
            i22.n nVarC = mVar.C();
            g51.n nVarBN = i94.cs.BN();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarBN, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((j18.gg) fVar.CG).B38());
    }

    public final Object B6(i22.bl blVar, long j, g51.n nVar) throws IOException {
        Long lC9;
        String strD = blVar.D("Content-Length");
        if ((strD != null && (lC9 = p79.b5.C9(strD, 10)) != null && lC9.longValue() > j) || blVar.F2().CR(j + 1)) {
            return null;
        }
        try {
            return q15.b1.K(this.D, nVar, new q17.b(blVar.F2()));
        } catch (JsonDecodingException e) {
            Throwable cause = e.getCause();
            IOException iOException = !(cause instanceof IOException) ? null : (IOException) cause;
            if (iOException != null) {
                throw iOException;
            }
            throw e;
        }
    }

    public final Object B7(int i, String str, p69.g gVar, p69.j jVar, d67.z zVar) {
        long jB;
        Object objInvoke = zVar.CK;
        p51.j.F(objInvoke);
        byte b = zVar.CL;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            jB = bk.B(i) + 4096;
            b7 b7Var = new b7(this, jB, (byte) 0);
            zVar.CG = str;
            zVar.CM = gVar;
            zVar.CH = i;
            zVar.CJ = jB;
            zVar.CL = (byte) 1;
            objInvoke = jVar.invoke(b7Var, zVar);
            if (objInvoke != bVar) {
            }
        }
        jB = zVar.CJ;
        if (b != 1) {
            return objInvoke;
        }
        i = zVar.CH;
        gVar = (p69.g) zVar.CM;
        str = (String) zVar.CG;
        d27.g gVar2 = (d27.g) objInvoke;
        int iB2 = c68.p.B2(gVar2);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar2;
        }
        p90.b4 b4Var = this.F.getDefault();
        i98.dq dqVar = new i98.dq(gVar2, gVar, str, (byte) 3);
        zVar.CG = null;
        zVar.CM = null;
        zVar.CH = i;
        zVar.CJ = jB;
        zVar.CL = (byte) 2;
        Object objBX = p90.b9.BX(b4Var, dqVar, zVar);
        return objBX == bVar ? bVar : objBX;
    }

    @Override // j10.b6
    public final Object B8(String str, String str2, List list, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/connector-sign-ins:report");
        mVar.P = true;
        if (str2 == null) {
            str2 = null;
        }
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k32.cz) it.next()).B);
        }
        mVar.K(new bq1(str, str2, arrayList), i94.bw.BS());
        return this.B.C(mVar.C(), i94.c2.BS(), fVar);
    }

    @Override // j10.b6
    public final Object B9(String str, String str2, long j, int i, p58.f fVar) {
        return B7(i, "files:open", new p69.g(this) { // from class: com.anthropic.claude.sessions.api.b
            @Override // p69.g
            public final Object invoke(Object obj) {
                ((Integer) obj).getClass();
                b1 b1Var = b1.B;
                List listS = v.S("ranged-read-not-taken");
                b1.K(z.CG, "A ranged read was answered with something other than the slice asked for", new b2[0], null, listS, 40);
                return new d27.c(new RangeNotTakenException("files:open answered something other than the slice it was asked for"));
            }
        }, new bd(this, str, str2, j, i, (byte) 1), new d67.z(this, fVar, (byte) 4));
    }

    public final Object BC(String str, String str2, String str3, b9 b9Var) {
        List listB38;
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CK, "v1/code/channels/{channel_id}/messages/{message_id}/reactions/{emoji}");
            mVar.N("channel_id", str);
            mVar.N("message_id", str2);
            mVar.M("emoji", str3);
            i22.n nVarC = mVar.C();
            q09.d dVarC = q10.b.C(i93.h.BH());
            b9Var.CJ = true;
            objC = this.B.C(nVarC, dVarC, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        j18.hg hgVar = (j18.hg) fVar.CG;
        ArrayList arrayListBJ = null;
        if (hgVar != null && (listB38 = hgVar.B38()) != null) {
            arrayListBJ = bk4.BJ(listB38);
        }
        return new d27.f(i, arrayListBJ);
    }

    public final Object BD(String str, String str2, j18.kn knVar, b9 b9Var) {
        bj9 bj9VarBK;
        Object objB = b9Var.CG;
        p51.j.F(objB);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/skill-proposals/{message_id}/resolve");
            mVar.P = true;
            mVar.N("channel_id", str);
            mVar.N("message_id", str2);
            mVar.K(i94.ch.BM(knVar), i94.ch.C2());
            i22.n nVarC = mVar.C();
            g51.n nVarBT = i94.cs.BT();
            b9Var.CJ = true;
            objB = b1.B(this.B, nVarC, nVarBT, b9Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        c66 c66Var = (c66) fVar.CG;
        j18.hx hxVarB39 = c66Var.B39();
        if (hxVarB39 == null) {
            bj9VarBK = null;
        } else {
            bj9VarBK = bk4.BK(hxVarB39, false);
            if (bj9VarBK == null) {
                g59.b1 b1Var = g59.b1.B;
                List listS = p52.v.S("channel-skill-proposal-resolve-ack-drop");
                g59.b1.K(g59.z.CG, "Channel skill proposal resolve ack row failed projection", new g59.b2[0], null, listS, 40);
                bj9VarBK = null;
            }
        }
        return new d27.f(i, new j18.kp(bj9VarBK, c66Var.B38()));
    }

    public final Object BF(String str, String str2, boolean z, b9 b9Var) {
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/library:list");
            mVar.N("channel_id", str);
            mVar.K(new cj6(new cj6.b(str2, z)), i93.bm.BV());
            i22.n nVarC = mVar.C();
            g51.n nVarBR = i94.c2.BR();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarBR, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, j18.h0.B((z5) fVar.CG));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0180, code lost:
    
        if (r3 == r28) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BG(java.lang.String r30, java.lang.String r31, java.lang.String r32, j18.k2 r33, java.util.List r34, java.util.List r35, java.lang.String r36, j18.b25 r37, j18.gh r38, boolean r39, i88.cf r40) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.BG(java.lang.String, java.lang.String, java.lang.String, j18.k2, java.util.List, java.util.List, java.lang.String, j18.b25, j18.gh, boolean, i88.cf):java.lang.Object");
    }

    @Override // j10.b6
    public final Object BH(String str, String str2, String str3, p58.f fVar) {
        return B(str, str2, str3, new b8(this, fVar, (byte) 0));
    }

    public final Object BJ(String str, String str2, vh vhVar) {
        Object objInvoke = vhVar.CG;
        p51.j.F(objInvoke);
        byte b = vhVar.CH;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            j11.bs bsVar = new j11.bs(4, str, str2, 0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            q14.b4 b4Var = new q14.b4(linkedHashMap);
            vhVar.CJ = str;
            vhVar.CK = str2;
            vhVar.CH = (byte) 1;
            objInvoke = this.H.invoke(bsVar, b4Var, vhVar);
            if (objInvoke != bVar) {
            }
        }
        str2 = (String) vhVar.CK;
        if (b != 1) {
            return objInvoke;
        }
        str = (String) vhVar.CJ;
        j18.lh lhVar = new j18.lh(null, null, (j18.gc) objInvoke, 3);
        vhVar.CJ = null;
        vhVar.CK = null;
        vhVar.CH = (byte) 2;
        Object objB1 = B1(str, str2, lhVar, new b9(this, vhVar, (byte) 5));
        return objB1 == bVar ? bVar : objB1;
    }

    @Override // j10.b6
    public final Object BK(String str, String str2, p58.f fVar) {
        return W(str, str2, 8388608L, new bf(this, fVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0081, code lost:
    
        if (r3 == r6) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BL(java.lang.String r8, java.lang.String r9, java.lang.String r10, j10.bh r11) {
        /*
            r7 = this;
            java.lang.Object r3 = r11.CJ
            p51.j.F(r3)
            byte r0 = r11.CL
            p59.b r6 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 == r2) goto L13
            int r8 = r11.CH
            java.lang.String r10 = r11.CG
            goto L84
        L13:
            java.lang.String r10 = r11.CG
            goto L50
        L16:
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CF
            java.lang.String r1 = "v1/code/channels/{channel_id}/threads/{thread_id}"
            r3.<init>(r0, r1)
            r3.P = r2
            java.lang.String r0 = "channel_id"
            r3.N(r0, r8)
            java.lang.String r0 = "thread_id"
            r3.N(r0, r9)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r2)
            java.lang.String r1 = "limit"
            r3.P(r0, r1)
            java.lang.String r0 = "from_message_id"
            r3.S(r0, r10)
            r3.R = r2
            i22.n r0 = r3.C()
            g51.n r1 = i93.b5.C2()
            r11.CG = r10
            r11.CL = r2
            i22.k r2 = r7.B
            java.lang.Object r3 = r2.C(r0, r1, r11)
            if (r3 == r6) goto L83
        L50:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto Lae
            if (r0 == 0) goto L5c
            return r3
        L5c:
            d27.f r3 = (d27.f) r3
            int r8 = r3.CF
            java.lang.Object r0 = r3.CG
            j18.kv r0 = (j18.kv) r0
            java.util.List r1 = r0.B38()
            java.lang.String r2 = r0.B41()
            j18.gd r3 = r0.B39()
            java.util.List r4 = r0.B40()
            r11.CG = r10
            r11.CH = r8
            r0 = 2
            r11.CL = r0
            r0 = r7
            r5 = r11
            java.lang.Object r3 = r0.B3(r1, r2, r3, r4, r5)
            if (r3 != r6) goto L84
        L83:
            return r6
        L84:
            j18.bk0 r3 = (j18.bk0) r3
            java.util.List r0 = r3.B39()
            java.util.Iterator r0 = r0.iterator()
        L8e:
            boolean r1 = r0.hasNext()
            r3 = 0
            if (r1 == 0) goto La6
            java.lang.Object r3 = r0.next()
            r1 = r3
            j18.bj9 r1 = (j18.bj9) r1
            java.lang.String r1 = r1.PJ()
            boolean r1 = p70.q.H(r1, r10)
            if (r1 == 0) goto L8e
        La6:
            j18.bj9 r3 = (j18.bj9) r3
            d27.f r0 = new d27.f
            r0.<init>(r8, r3)
            return r0
        Lae:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.BL(java.lang.String, java.lang.String, java.lang.String, j10.bh):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007c, code lost:
    
        if (r3 == r6) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BM(java.lang.String r8, java.lang.String r9, j10.bh r10) {
        /*
            r7 = this;
            java.lang.Object r3 = r10.CJ
            p51.j.F(r3)
            byte r0 = r10.CL
            p59.b r6 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 == r2) goto L13
            int r8 = r10.CH
            java.lang.String r9 = r10.CG
            goto L7f
        L13:
            java.lang.String r9 = r10.CG
            goto L4b
        L16:
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CF
            java.lang.String r1 = "v1/code/channels/{channel_id}/timeline"
            r3.<init>(r0, r1)
            r3.P = r2
            java.lang.String r0 = "channel_id"
            r3.N(r0, r8)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r2)
            java.lang.String r1 = "limit"
            r3.P(r0, r1)
            java.lang.String r0 = "from_message_id"
            r3.S(r0, r9)
            r3.R = r2
            i22.n r0 = r3.C()
            g51.n r1 = i93.b7.BJ()
            r10.CG = r9
            r10.CL = r2
            i22.k r2 = r7.B
            java.lang.Object r3 = r2.C(r0, r1, r10)
            if (r3 == r6) goto L7e
        L4b:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto La9
            if (r0 == 0) goto L57
            return r3
        L57:
            d27.f r3 = (d27.f) r3
            int r8 = r3.CF
            java.lang.Object r0 = r3.CG
            j18.l5 r0 = (j18.l5) r0
            java.util.List r1 = r0.B38()
            java.lang.String r2 = r0.B41()
            j18.gd r3 = r0.B39()
            java.util.List r4 = r0.B40()
            r10.CG = r9
            r10.CH = r8
            r0 = 2
            r10.CL = r0
            r0 = r7
            r5 = r10
            java.lang.Object r3 = r0.B3(r1, r2, r3, r4, r5)
            if (r3 != r6) goto L7f
        L7e:
            return r6
        L7f:
            j18.bk0 r3 = (j18.bk0) r3
            java.util.List r0 = r3.B39()
            java.util.Iterator r0 = r0.iterator()
        L89:
            boolean r1 = r0.hasNext()
            r3 = 0
            if (r1 == 0) goto La1
            java.lang.Object r3 = r0.next()
            r1 = r3
            j18.bj9 r1 = (j18.bj9) r1
            java.lang.String r1 = r1.PJ()
            boolean r1 = p70.q.H(r1, r9)
            if (r1 == 0) goto L89
        La1:
            j18.bj9 r3 = (j18.bj9) r3
            d27.f r0 = new d27.f
            r0.<init>(r8, r3)
            return r0
        La9:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.BM(java.lang.String, java.lang.String, j10.bh):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x007f, code lost:
    
        if (r3 == r4) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BN(java.lang.String r9, java.lang.String r10, java.lang.String r11, j10.b8 r12) {
        /*
            r8 = this;
            java.lang.Object r3 = r12.CK
            p51.j.F(r3)
            byte r0 = r12.CM
            p59.b r4 = p59.b.CF
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L19
            java.lang.String r11 = r12.CJ
            if (r0 == r2) goto L14
            j18.f17 r11 = (j18.f17) r11
            goto L82
        L14:
            java.lang.String r10 = r12.CH
            java.lang.String r9 = r12.CG
            goto L44
        L19:
            j11.bs r5 = new j11.bs
            r5.<init>(r2, r9, r10, r7)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r0 = "body"
            q14.b9 r1 = q14.p.D(r11)
            java.lang.Object r0 = r3.put(r0, r1)
            q14.n r0 = (q14.n) r0
            q14.b4 r6 = new q14.b4
            r6.<init>(r3)
            r12.CG = r9
            r12.CH = r10
            r12.CJ = r11
            r12.CM = r2
            p69.k r0 = r8.H
            java.lang.Object r3 = r0.invoke(r5, r6, r12)
            if (r3 == r4) goto L81
        L44:
            j18.gc r3 = (j18.gc) r3
            j18.f17 r5 = new j18.f17
            r0 = 4
            r5.<init>(r11, r3, r0)
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CJ
            java.lang.String r1 = "v1/code/channels/{channel_id}/messages/{message_id}"
            r3.<init>(r0, r1)
            r3.P = r2
            java.lang.String r0 = "channel_id"
            r3.N(r0, r9)
            java.lang.String r0 = "message_id"
            r3.N(r0, r10)
            g51.n r0 = i90.l.BG()
            r3.K(r5, r0)
            i22.n r3 = r3.C()
            g51.n r0 = i93.h.BR()
            r12.CG = r7
            r12.CH = r7
            r12.CJ = r7
            r1 = 2
            r12.CM = r1
            i22.k r8 = r8.B
            java.lang.Object r3 = r8.C(r3, r0, r12)
            if (r3 != r4) goto L82
        L81:
            return r4
        L82:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto La3
            if (r0 == 0) goto L8e
            return r3
        L8e:
            d27.f r3 = (d27.f) r3
            java.lang.Object r0 = r3.CG
            j18.f18 r0 = (j18.f18) r0
            j18.hx r0 = r0.B38()
            int r1 = r3.CF
            java.lang.String r2 = "Channel edit ack row failed projection"
            java.lang.String r3 = "channel-edit-ack-drop"
            d27.g r0 = B4(r0, r1, r2, r3)
            return r0
        La3:
            o80.k.X()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.BN(java.lang.String, java.lang.String, java.lang.String, j10.b8):java.lang.Object");
    }

    public final Object BP(String str, String str2, ds8 ds8Var, b9 b9Var) {
        f20 f20Var;
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            int iZ = i97.bj.Z(ds8Var);
            if (iZ == -1) {
                o80.k.X();
                return null;
            }
            if (iZ == 0) {
                f20Var = new f20(Boolean.valueOf(((ds7) ds8Var).B38()), null, null, 14);
            } else if (iZ == 1) {
                f20Var = new f20(null, ((ds6) ds8Var).B38(), null, 13);
            } else {
                if (iZ != 2) {
                    i97.bj.H(ds8Var);
                    throw null;
                }
                bm7 bm7VarB38 = ((ds5) ds8Var).B38();
                f20Var = new f20(null, null, new Integer(bm7VarB38 != null ? bm7VarB38.B() : 0), 11);
            }
            i22.m mVar = new i22.m(i22.bh.CJ, "v1/code/channels/{channel_id}/threads/{thread_id}");
            mVar.P = true;
            mVar.N("channel_id", str);
            mVar.N("thread_id", str2);
            mVar.K(f20Var, i93.p.C6());
            i22.n nVarC = mVar.C();
            g51.n nVarC0 = i93.x.C0();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarC0, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return B4(((f21) fVar.CG).B38(), fVar.CF, "Channel thread update ack row failed projection", "channel-thread-update-ack-drop");
    }

    public final Object BQ(String str, List list, b9 b9Var) {
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/files:write");
            mVar.N("channel_id", str);
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j18.gt gtVar = (j18.gt) it.next();
                arrayList.add(new f95(gtVar.B39(), gtVar.B38()));
            }
            mVar.K(new f97(arrayList), i93.cc.BS());
            mVar.J(bk.C);
            mVar.B1 = true;
            i22.n nVarC = mVar.C();
            g51.n nVarBB = i94.b.BB();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarBB, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, j18.h0.D((f98) fVar.CG));
    }

    public final Object C(String str, String str2, String str3, b8 b8Var) {
        Object objInvoke = b8Var.CK;
        p51.j.F(objInvoke);
        byte b = b8Var.CM;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            j11.bs bsVar = new j11.bs(4, str, str2, 0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            q14.b4 b4Var = new q14.b4(linkedHashMap);
            b8Var.CG = str;
            b8Var.CH = str2;
            b8Var.CJ = str3;
            b8Var.CM = (byte) 1;
            objInvoke = this.H.invoke(bsVar, b4Var, b8Var);
            if (objInvoke != bVar) {
            }
        }
        str3 = b8Var.CJ;
        if (b != 1) {
            return objInvoke;
        }
        str2 = b8Var.CH;
        str = b8Var.CG;
        j18.lh lhVar = new j18.lh(null, str3, (j18.gc) objInvoke, 5);
        b8Var.CG = null;
        b8Var.CH = null;
        b8Var.CJ = null;
        b8Var.CM = (byte) 2;
        Object objB1 = B1(str, str2, lhVar, new b9(this, b8Var, (byte) 5));
        return objB1 == bVar ? bVar : objB1;
    }

    @Override // j10.b6
    public final Object C4(String str, String str2, String str3, p58.f fVar) {
        return BN(str, str2, str3, new b8(this, fVar, (byte) 2));
    }

    @Override // j10.b6
    public final Object C6(String str, String str2, String str3, p58.f fVar) {
        return str3 == null ? BM(str, str2, new bh(this, fVar, (byte) 1)) : BL(str, str3, str2, new bh(this, fVar, (byte) 0));
    }

    @Override // j10.b6
    public final Object C7(String str, String str2, int i, p58.f fVar) {
        return K(str, str2, i, new d38.g1(this, fVar, (byte) 17));
    }

    @Override // j10.b6
    public final Object CH(String str, String str2, p58.f fVar) {
        return this.B.C(wq.K(new i22.m(i22.bh.CK, "v1/code/channels/{channel_id}/messages/{message_id}"), "channel_id", str, "message_id", str2), q13.cm.C, fVar);
    }

    @Override // j10.b6
    public final Object CJ(String str, String str2, Long l, p58.f fVar) {
        return X(str, str2, l, new b9(this, fVar, (byte) 4));
    }

    @Override // j10.b6
    public final Object CS(String str, String str2, j18.kn knVar, p58.f fVar) {
        return BD(str, str2, knVar, new b9(this, fVar, (byte) 8));
    }

    public final Object D(String str, String str2, int i, b9 b9Var) {
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/setup-proposals/{message_id}/items/routine:{index}/apply");
            mVar.N("channel_id", str);
            mVar.N("message_id", str2);
            mVar.N("index", String.valueOf(i));
            i22.n nVarC = mVar.C();
            g51.n nVarC0 = i93.p.C0();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarC0, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        String strBM = bk4.BM((j18.bj) fVar.CG);
        return strBM != null ? new d27.f(fVar.CF, ds2.B(strBM)) : new d27.c(new SerializationException("setup item apply ack missing thread_id"));
    }

    @Override // j10.b6
    public final Object D6(String str, String str2, int i, p58.f fVar) {
        return D(str, str2, i, new b9(this, fVar, (byte) 0));
    }

    @Override // j10.b6
    public final Object D7(String str, String str2, String str3, p58.f fVar) {
        return BC(str, str2, str3, new b9(this, fVar, (byte) 7));
    }

    @Override // j10.b6
    public final Object DG(String str, String str2, String str3, String str4, p58.f fVar) {
        return B5(str, str2, str3, str4, new b9(this, fVar, (byte) 6));
    }

    @Override // j10.b6
    public final Object DR(String str, String str2, String str3, String str4, p80.n nVar, q14.b4 b4Var, p58.f fVar) {
        return B2(str, str2, str3, str4, nVar, b4Var, new bg(this, fVar, (byte) 0));
    }

    @Override // j10.b6
    public final Object DT(String str, Integer num, String str2, Boolean bool, boolean z, boolean z8, boolean z10, boolean z11, Boolean bool2, p58.f fVar) {
        return P(str, num, str2, bool, z, z8, z10, z11, bool2, new bc_(this, fVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00c5, code lost:
    
        if (r2 == r5) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(java.lang.String r14, java.lang.String r15, java.util.List r16, j08.r r17) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.F(java.lang.String, java.lang.String, java.util.List, j08.r):java.lang.Object");
    }

    @Override // j10.b6
    public final Object F7(String str, String str2, String str3, p58.f fVar) {
        return C(str, str2, str3, new b8(this, fVar, (byte) 1));
    }

    @Override // j10.b6
    public final Object F9(String str, String str2, Integer num, String str3, boolean z, boolean z8, boolean z10, p58.f fVar) {
        return M(str, str2, num, str3, z, z8, z10, new bb(this, fVar));
    }

    @Override // j10.b6
    public final Object FB(String str, String str2, p58.f fVar) {
        return this.B.C(wq.K(new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/setup-proposals/{message_id}/items/name/apply"), "channel_id", str, "message_id", str2), q13.cm.C, fVar);
    }

    @Override // j10.b6
    public final Object FL(String str, String str2, int i, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/setup-proposals/{message_id}/items/repo:{index}/apply");
        mVar.N("channel_id", str);
        mVar.N("message_id", str2);
        mVar.N("index", String.valueOf(i));
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    @Override // j10.b6
    public final Object FM(String str, String str2, long j, int i, p58.f fVar) {
        return B7(i, "the attached-output route", null, new bd(this, str, str2, j, i, (byte) 0), new d67.z(this, fVar, (byte) 4));
    }

    @Override // j10.b6
    public final Object FQ(String str, String str2, p58.f fVar) {
        return this.B.C(wq.K(new i22.m(i22.bh.CK, "v1/code/channels/{channel_id}/threads/{thread_id}"), "channel_id", str, "thread_id", str2), q13.cm.C, fVar);
    }

    @Override // j10.b6
    public final Object FT(String str, String str2, boolean z, d71.gz gzVar) {
        return BF(str, str2, z, new b9(this, gzVar, (byte) 9));
    }

    @Override // j10.b6
    public final Object FV(String str, String str2, p58.f fVar) {
        return T(str, str2, new b9(this, fVar, (byte) 3));
    }

    @Override // j10.b6
    public final Object FX(String str, String str2, String str3, j18.k2 k2Var, List list, List list2, String str4, b25 b25Var, j18.gh ghVar, boolean z, p58.f fVar) {
        return BG(str, str2, str3, k2Var, list, list2, str4, b25Var, ghVar, z, new i88.cf(this, fVar, (byte) 4));
    }

    @Override // j10.b6
    public final Object G1(String str, int i, g51.f fVar) {
        return H(str, i, new d64.dl(this, fVar, (byte) 22));
    }

    @Override // j10.b6
    public final Object G6(String str, String str2, p58.f fVar) {
        return BJ(str, str2, new vh(this, fVar, (byte) 5));
    }

    @Override // j10.b6
    public final Object G7(String str, String str2, b08 b08Var) {
        return L(str, str2, new b9(this, b08Var, (byte) 1));
    }

    @Override // j10.b6
    public final Object GB(String str, String str2, i97.l3 l3Var) {
        i22.m mVar = new i22.m(i22.bh.CJ, "v1/code/channels/{channel_id}/messages/{message_id}");
        mVar.R = true;
        mVar.N("channel_id", str);
        mVar.N("message_id", str2);
        mVar.K(new f17(null, null, 3), i90.l.BG());
        return this.B.C(mVar.C(), q13.cm.C, l3Var);
    }

    @Override // j10.b6
    public final Object GD(String str, String str2, ds8 ds8Var, p58.f fVar) {
        return BP(str, str2, ds8Var, new b9(this, fVar, (byte) 10));
    }

    public final Object H(String str, int i, d64.dl dlVar) {
        Object objB = dlVar.CH;
        p51.j.F(objB);
        if (dlVar.CJ) {
            i = dlVar.CG;
        } else {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/files:beginUpload");
            mVar.N("channel_id", str);
            mVar.K(new j18.cq(i), i94.bt.BF());
            mVar.P = true;
            i22.n nVarC = mVar.C();
            g51.n nVarBM = i94.bw.BM();
            dlVar.CG = i;
            dlVar.CJ = true;
            objB = b1.B(this.B, nVarC, nVarBM, dlVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        int iP = d26.g.P(gVar);
        if (iP == -1) {
            o80.k.X();
            return null;
        }
        if (iP == 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        j18.gv gvVarB = ((j18.cr) fVar.CG).B(i, new j01.b1((Object) this.G, false, (byte) 5));
        return gvVarB != null ? new d27.f(fVar.CF, gvVarB) : new d27.c(new IllegalStateException("files:beginUpload answered without a filesystem id, a token, or one distinct path per file"));
    }

    public final Object K(String str, String str2, int i, d38.g1 g1Var) {
        Object objInvoke = g1Var.CH;
        p51.j.F(objInvoke);
        byte b = g1Var.CJ;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            j11.bs bsVar = new j11.bs(4, str, str2, 0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            q14.b4 b4Var = new q14.b4(linkedHashMap);
            g1Var.CK = str;
            g1Var.CL = str2;
            g1Var.CG = i;
            g1Var.CJ = (byte) 1;
            objInvoke = this.H.invoke(bsVar, b4Var, g1Var);
            if (objInvoke != bVar) {
            }
        }
        i = g1Var.CG;
        str2 = (String) g1Var.CL;
        if (b != 1) {
            return objInvoke;
        }
        str = (String) g1Var.CK;
        j18.lh lhVar = new j18.lh(new Integer(i), null, (j18.gc) objInvoke, 6);
        g1Var.CK = null;
        g1Var.CL = null;
        g1Var.CG = i;
        g1Var.CJ = (byte) 2;
        Object objB1 = B1(str, str2, lhVar, new b9(this, g1Var, (byte) 5));
        return objB1 == bVar ? bVar : objB1;
    }

    public final Object L(String str, String str2, b9 b9Var) {
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/draft");
            mVar.P = true;
            mVar.N("channel_id", str);
            if (str2 == null) {
                str2 = null;
            }
            mVar.S("thread_id", str2);
            i22.n nVarC = mVar.C();
            g51.n nVarBN = i94.cs.BN();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarBN, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        j18.gd gdVarB38 = ((j18.gg) fVar.CG).B38();
        if (gdVarB38 == null) {
            gdVarB38 = new j18.gd();
        }
        return new d27.f(i, i90.h.BQ(gdVarB38));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a8, code lost:
    
        if (r3 == r5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.lang.String r7, java.lang.String r8, java.lang.Integer r9, java.lang.String r10, boolean r11, boolean r12, boolean r13, j10.bb r14) {
        /*
            r6 = this;
            java.lang.Object r3 = r14.CK
            p51.j.F(r3)
            byte r0 = r14.CM
            p59.b r5 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L19
            if (r0 == r2) goto L12
            int r4 = r14.CJ
            goto Lab
        L12:
            boolean r13 = r14.CH
            boolean r12 = r14.CG
            boolean r11 = r14.CF
            goto L74
        L19:
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CF
            java.lang.String r1 = "v1/code/channels/{channel_id}/threads/{thread_id}"
            r3.<init>(r0, r1)
            r3.P = r2
            java.lang.String r0 = "channel_id"
            r3.N(r0, r7)
            java.lang.String r0 = "thread_id"
            r3.N(r0, r8)
            java.lang.String r0 = "limit"
            r3.P(r9, r0)
            java.lang.String r0 = "cursor"
            r3.S(r0, r10)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            if (r11 != 0) goto L3f
            r0 = 0
        L3f:
            java.lang.String r1 = "include_draft"
            r3.R(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r12)
            if (r12 != 0) goto L4b
            r0 = 0
        L4b:
            java.lang.String r1 = "include_link_summaries"
            r3.R(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            if (r13 != 0) goto L57
            r0 = 0
        L57:
            java.lang.String r1 = "newest_first"
            r3.R(r1, r0)
            i22.n r3 = r3.C()
            g51.n r0 = i93.b5.C2()
            r14.CF = r11
            r14.CG = r12
            r14.CH = r13
            r14.CM = r2
            i22.k r1 = r6.B
            java.lang.Object r3 = r1.C(r3, r0, r14)
            if (r3 == r5) goto Laa
        L74:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto Lb3
            if (r0 == 0) goto L80
            return r3
        L80:
            d27.f r3 = (d27.f) r3
            int r4 = r3.CF
            java.lang.Object r0 = r3.CG
            j18.kv r0 = (j18.kv) r0
            java.util.List r7 = r0.B38()
            java.lang.String r8 = r0.B41()
            j18.gd r9 = r0.B39()
            java.util.List r10 = r0.B40()
            r14.CF = r11
            r14.CG = r12
            r14.CH = r13
            r14.CJ = r4
            r0 = 2
            r14.CM = r0
            r11 = r14
            java.lang.Object r3 = r6.B3(r7, r8, r9, r10, r11)
            if (r3 != r5) goto Lab
        Laa:
            return r5
        Lab:
            j18.bk0 r3 = (j18.bk0) r3
            d27.f r0 = new d27.f
            r0.<init>(r4, r3)
            return r0
        Lb3:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.M(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, boolean, boolean, boolean, j10.bb):java.lang.Object");
    }

    @Override // j10.b6
    public final Object N(String str, String str2, List list, p58.f fVar) {
        return F(str, str2, list, new j08.r(this, fVar, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d5, code lost:
    
        if (r3 == r4) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P(java.lang.String r6, java.lang.Integer r7, java.lang.String r8, java.lang.Boolean r9, boolean r10, boolean r11, boolean r12, boolean r13, java.lang.Boolean r14, j10.bc_ r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.P(java.lang.String, java.lang.Integer, java.lang.String, java.lang.Boolean, boolean, boolean, boolean, boolean, java.lang.Boolean, j10.bc_):java.lang.Object");
    }

    @Override // j10.b6
    public final Object Q(String str, String str2, Integer num, String str3, p58.f fVar) {
        return R(str, str2, num, str3, new b9(this, fVar, (byte) 2));
    }

    public final Object R(String str, String str2, Integer num, String str3, b9 b9Var) {
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/files:list");
            mVar.N("channel_id", str);
            mVar.K(new z3(str2, num, str3, null), i94.bt.BK());
            i22.n nVarC = mVar.C();
            g51.n nVarBQ = i94.bw.BQ();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarBQ, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, j18.h0.C((z4) fVar.CG));
    }

    @Override // j10.b6
    public final Object S(String str, List list, vc vcVar) {
        return BQ(str, list, new b9(this, vcVar, (byte) 11));
    }

    public final Object T(String str, String str2, b9 b9Var) {
        Object objC = b9Var.CG;
        p51.j.F(objC);
        if (!b9Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/mark_read");
            mVar.N("channel_id", str);
            mVar.K(new zq(str2), i93.b5.C6());
            i22.n nVarC = mVar.C();
            g51.n nVarBN = i93.b7.BN();
            b9Var.CJ = true;
            objC = this.B.C(nVarC, nVarBN, b9Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((zr) fVar.CG).B38());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r3 != r6) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(java.lang.String r11, java.lang.String r12, j18.c7 r13, java.lang.Long r14, d67.w r15) {
        /*
            r10 = this;
            java.lang.Object r3 = r15.CH
            p51.j.F(r3)
            byte r0 = r15.CJ
            r2 = 1
            r9 = 0
            if (r0 == 0) goto L11
            if (r0 == r2) goto L10
            long r4 = r15.CG
            goto L50
        L10:
            return r3
        L11:
            i22.k r3 = r10.B
            p59.b r6 = p59.b.CF
            if (r14 == 0) goto L89
            long r0 = r14.longValue()
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L89
            long r0 = r14.longValue()
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 >= 0) goto L2d
            r0 = r4
        L2d:
            long r4 = j10.bk.B(r0)
            r7 = 4096(0x1000, double:2.0237E-320)
            long r7 = r7 + r4
            r0 = 0
            if (r13 == 0) goto L3b
            java.lang.String r0 = r13.B()
        L3b:
            i22.n r11 = G(r11, r12, r0, r9, r9)
            j10.b7 r0 = new j10.b7
            r1 = 1
            r0.<init>(r10, r7, r1)
            r15.CG = r4
            r1 = 2
            r15.CJ = r1
            java.lang.Object r3 = r3.G(r11, r0, r15)
            if (r3 == r6) goto La0
        L50:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto L85
            if (r0 == 0) goto L5c
            return r3
        L5c:
            d27.f r3 = (d27.f) r3
            java.lang.Object r6 = r3.CG
            j18.c6 r6 = (j18.c6) r6
            r2 = 0
            if (r6 == 0) goto L76
            java.lang.String r0 = r6.B38()
            r1 = 0
            if (r0 == 0) goto L70
            int r1 = r0.length()
        L70:
            long r0 = (long) r1
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L76
            r2 = r6
        L76:
            d27.f r4 = new d27.f
            int r0 = r3.CF
            if (r2 != 0) goto L81
            j18.c6 r2 = new j18.c6
            r2.<init>()
        L81:
            r4.<init>(r0, r2)
            return r4
        L85:
            o80.k.X()
            return r9
        L89:
            r0 = 0
            if (r13 == 0) goto L90
            java.lang.String r0 = r13.B()
        L90:
            i22.n r11 = G(r11, r12, r0, r9, r9)
            g51.n r0 = i93.bm.BP()
            r15.CJ = r2
            java.lang.Object r0 = r3.C(r11, r0, r15)
            if (r0 != r6) goto La1
        La0:
            return r6
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.bj.V(java.lang.String, java.lang.String, j18.c7, java.lang.Long, d67.w):java.lang.Object");
    }

    public final Object W(String str, String str2, long j, bf bfVar) {
        long j30;
        Object objG = bfVar.CH;
        p51.j.F(objG);
        byte b = bfVar.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            j30 = 1024 + ((j / 3) * 4);
            String strC0 = i93.m.C0(str2, str);
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/attachments/{file_id}/content");
            mVar.P = true;
            i22.n nVarK = wq.K(mVar, "channel_id", str, "file_id", strC0);
            b7 b7Var = new b7(this, j30, (byte) 2);
            bfVar.CF = (int) j;
            bfVar.CG = j30;
            bfVar.CK = (byte) 1;
            objG = this.B.G(nVarK, b7Var, bfVar);
            if (objG != bVar) {
            }
        }
        j30 = bfVar.CG;
        if (b != 1) {
            return objG;
        }
        j = bfVar.CF;
        d27.g gVar = (d27.g) objG;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        p90.b4 b4Var = this.F.getDefault();
        c62.bg bgVar = new c62.bg(gVar, j);
        bfVar.CF = (int) j;
        bfVar.CG = j30;
        bfVar.CK = (byte) 2;
        Object objBX = p90.b9.BX(b4Var, bgVar, bfVar);
        return objBX == bVar ? bVar : objBX;
    }

    public final Object X(String str, String str2, Long l, b9 b9Var) {
        Object objB0 = b9Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objB0);
        if (!b9Var.CJ) {
            b20 b20Var = new b20(str2);
            b9Var.CJ = true;
            objB0 = B0(str, b20Var, l, new c68(this, b9Var, (byte) 12));
            if (objB0 == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB0;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        j18.gq gqVarB39 = ((b21) fVar.CG).B39();
        if (gqVarB39 != null) {
            return new d27.f(fVar.CF, gqVarB39);
        }
        c92.h hVar = c92.k.B;
        c92.k.B(c92.j.CH, "ChannelFileContent", null);
        return new d27.c(new SerializationException("files:open answered a result type this build does not read"));
    }

    @Override // j10.b6
    public final Object Z(String str, String str2, j18.c7 c7Var, Long l, p60.l lVar) {
        return V(str, str2, c7Var, l, new d67.w(this, lVar, (byte) 2));
    }
}
