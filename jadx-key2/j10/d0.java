package j10;

import d54.b08;
import d98.cc2;
import f16.bz6;
import f16.rp;
import f16.vc;
import f33.cw8;
import i97.vh;
import i97.vk;
import j18.bm8;
import j18.bm9;
import j18.bn1;
import j18.bp8;
import j18.d17;
import j18.d20;
import j18.d22;
import j18.ds2;
import j18.ds3;
import j18.f06;
import j18.f14;
import j18.f15;
import j18.f16;
import j18.f19;
import j18.f38;
import j18.rx;
import j18.vn;
import j18.z9;
import j18.zd;
import j18.zf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements ct {
    public final i22.k B;
    public final g12.j C;
    public final String D;
    public final q14.c F;
    public final d48.ct G;
    public final i13.c5 H;
    public final f11.k J;

    public d0(i22.k kVar, g12.j jVar, String str, q14.c cVar, d48.ct ctVar, i13.c5 c5Var, f11.k kVar2) {
        this.B = kVar;
        this.C = jVar;
        this.D = str;
        this.F = cVar;
        this.G = ctVar;
        this.H = c5Var;
        this.J = kVar2;
    }

    public static d27.g BF(d27.g gVar) {
        bm8 bm8VarB38;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        j18.jt jtVarB38 = ((j18.js) fVar.CG).B38();
        if (jtVarB38 != null && (bm8VarB38 = jtVarB38.B38()) != null) {
            return new d27.f(fVar.CF, bm8VarB38);
        }
        c92.h hVar = c92.k.B;
        c92.k.B(c92.j.CH, "RemoteControlConsent.status", null);
        return new d27.c(new SerializationException("remote control session response carried no known state"));
    }

    public final Object B(String str, String str2, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/members");
            mVar.N("channel_id", str);
            mVar.K(new j18.f(str2), i94.cs.BM());
            B5(mVar);
            i22.n nVarC = mVar.C();
            g51.n nVarBG = i90.h.BG();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarBG, cvVar);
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
        j18.dk dkVarB38 = ((j18.g) fVar.CG).B38();
        return new d27.f(i, dkVarB38 != null ? i93.bm.BX(dkVarB38, false) : null);
    }

    @Override // j10.ct
    public final Object B0(String str, p58.f fVar) {
        return G(str, new cv(this, fVar, (byte) 2));
    }

    public final Object B1(String str, boolean z, boolean z8, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}");
        mVar.N("channel_id", str);
        mVar.R("include_members", Boolean.valueOf(z));
        Boolean bool = Boolean.TRUE;
        if (!z8) {
            bool = null;
        }
        mVar.R("include_voice_call_refusal", bool);
        B5(mVar);
        return this.B.C(mVar.C(), i90.l.B8(), fVar);
    }

    public final Object B2(String str, cv cvVar) {
        Object objZ = cvVar.CG;
        p51.j.F(objZ);
        if (!cvVar.CJ) {
            f15 f15Var = new f15();
            cvVar.CJ = true;
            objZ = Z(str, f15Var, cvVar);
            p59.b bVar = p59.b.CF;
            if (objZ == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objZ;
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
        f16 f16Var = (f16) fVar.CG;
        j18.j3 j3VarB38 = f16Var.B38();
        j18.j3 j3VarB39 = null;
        if (j3VarB38 != null) {
            List listB40 = f16Var.B40();
            if (listB40 == null) {
                listB40 = p52.b9.CF;
            }
            j3VarB39 = j18.j3.B38(j3VarB38, listB40);
        }
        return new d27.f(i, j3VarB39);
    }

    public final Object B3(String str, String str2, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CK, "v1/code/channels/{channel_id}/members/{account_id}");
            mVar.N("channel_id", str);
            mVar.N("account_id", str2);
            B5(mVar);
            i22.n nVarC = mVar.C();
            g51.n nVarC7 = i93.b5.C7();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarC7, cvVar);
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
        j18.dk dkVarB38 = ((bn1) fVar.CG).B38();
        return new d27.f(i, dkVarB38 != null ? i93.bm.BX(dkVarB38, false) : null);
    }

    @Override // j10.ct
    public final Object B4(String str, String str2, Integer num, boolean z, p60.l lVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/artifacts");
        mVar.N("channel_id", str);
        mVar.S("cursor", str2);
        mVar.P(num, "limit");
        Boolean bool = Boolean.TRUE;
        if (!z) {
            bool = null;
        }
        mVar.R("viewer_only", bool);
        return this.B.C(mVar.C(), i94.b.B8(), lVar);
    }

    public final void B5(i22.m mVar) {
        if (((Boolean) this.J.invoke()).booleanValue()) {
            mVar.H("anthropic-client-capabilities", "channel_rows_v1");
        }
    }

    public final Object B6(String str, j18.k0 k0Var, String str2, j18.j2 j2Var, j18.j2 j2Var2, String str3, String str4, cx cxVar) {
        q14.b4 b4VarP;
        d0 d0Var;
        Object objInvoke = cxVar.CL;
        p51.j.F(objInvoke);
        byte b = cxVar.CN;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            f14 f14VarX = i93.bm.X(k0Var, str2, j2Var, j2Var2, str3, str4);
            j11.bw bwVar = new j11.bw(str);
            b4VarP = q14.p.P(q15.b1.B5(this.F, f14VarX, i94.ch.C4()));
            cxVar.CG = this;
            cxVar.CH = str;
            cxVar.CJ = this;
            cxVar.CK = b4VarP;
            cxVar.CN = (byte) 1;
            objInvoke = this.G.invoke(bwVar, b4VarP, cxVar);
            d0Var = this;
            if (objInvoke != bVar) {
            }
        }
        if (b != 1) {
            return objInvoke;
        }
        b4VarP = cxVar.CK;
        this = cxVar.CJ;
        str = cxVar.CH;
        d0Var = cxVar.CG;
        j18.gc gcVar = (j18.gc) objInvoke;
        if (gcVar != null) {
            b4VarP = new q14.b4(p52.bk.BL(b4VarP, new p51.k("device_signature", q15.b1.B5(this.F, gcVar, i94.ch.BZ()))));
        }
        i22.k kVar = d0Var.B;
        i22.m mVar = new i22.m(i22.bh.CJ, "v1/code/channels/{channel_id}/config");
        mVar.N("channel_id", str);
        mVar.K(b4VarP, q14.b4.Companion.serializer());
        i22.n nVarC = mVar.C();
        q13.cm cmVar = q13.cm.C;
        cxVar.CG = null;
        cxVar.CH = null;
        cxVar.CJ = null;
        cxVar.CK = null;
        cxVar.CN = (byte) 2;
        Object objC = kVar.C(nVarC, cmVar, cxVar);
        return objC == bVar ? bVar : objC;
    }

    @Override // j10.ct
    public final Object B7(String str, b08 b08Var) {
        return Q(str, new cv(this, b08Var, (byte) 7));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a0, code lost:
    
        if (r3 == r5) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B8(java.lang.String r10, boolean r11, j10.cz r12) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.d0.B8(java.lang.String, boolean, j10.cz):java.lang.Object");
    }

    public final Object B9(String str, cv cvVar) {
        Object objX = cvVar.CG;
        p51.j.F(objX);
        if (!cvVar.CJ) {
            f19 f19Var = new f19(null, null, null, null, Boolean.FALSE, null, null, 111);
            cvVar.CJ = true;
            objX = X(str, f19Var, cvVar);
            p59.b bVar = p59.b.CF;
            if (objX == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objX;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, i93.bm.BX(((j18.gl) fVar.CG).B38(), false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x009c, code lost:
    
        if (r3 == r5) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BB(java.lang.String r10, java.lang.String r11, j10.cx r12) {
        /*
            r9 = this;
            java.lang.Object r3 = r12.CL
            p51.j.F(r3)
            byte r0 = r12.CN
            p59.b r5 = p59.b.CF
            r6 = 1
            r8 = 0
            if (r0 == 0) goto L1e
            if (r0 == r6) goto L15
            j10.d0 r0 = r12.CJ
            i22.k r0 = (i22.k) r0
            goto L9f
        L15:
            q14.b4 r4 = r12.CK
            j10.d0 r6 = r12.CJ
            java.lang.String r10 = r12.CH
            j10.d0 r9 = r12.CG
            goto L4b
        L1e:
            j18.f14 r0 = new j18.f14
            r1 = 8187(0x1ffb, float:1.1472E-41)
            r0.<init>(r11, r8, r1)
            j11.bw r3 = new j11.bw
            r3.<init>(r10)
            q14.c r1 = r9.F
            g51.n r2 = i94.ch.C4()
            q14.n r0 = q15.b1.B5(r1, r0, r2)
            q14.b4 r4 = q14.p.P(r0)
            r12.CG = r9
            r12.CH = r10
            r12.CJ = r9
            r12.CK = r4
            r12.CN = r6
            d48.ct r0 = r9.G
            java.lang.Object r3 = r0.invoke(r3, r4, r12)
            r6 = r9
            if (r3 == r5) goto L9e
        L4b:
            j18.gc r3 = (j18.gc) r3
            if (r3 == 0) goto L6a
            q14.b4 r7 = new q14.b4
            q14.c r0 = r6.F
            g51.n r1 = i94.ch.BZ()
            q14.n r0 = q15.b1.B5(r0, r3, r1)
            p51.k r1 = new p51.k
            java.lang.String r2 = "device_signature"
            r1.<init>(r2, r0)
            java.util.Map r0 = p52.bk.BL(r4, r1)
            r7.<init>(r0)
            r4 = r7
        L6a:
            i22.k r6 = r9.B
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CJ
            java.lang.String r1 = "v1/code/channels/{channel_id}/config"
            r3.<init>(r0, r1)
            java.lang.String r0 = "channel_id"
            r3.N(r0, r10)
            q14.b3 r0 = q14.b4.Companion
            q09.d r0 = r0.serializer()
            q09.j r0 = (q09.j) r0
            r3.K(r4, r0)
            i22.n r3 = r3.C()
            g51.n r0 = i94.bt.BJ()
            r12.CG = r8
            r12.CH = r8
            r12.CJ = r8
            r12.CK = r8
            r1 = 2
            r12.CN = r1
            java.lang.Object r3 = r6.C(r3, r0, r12)
            if (r3 != r5) goto L9f
        L9e:
            return r5
        L9f:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto Lc4
            if (r0 == 0) goto Lab
            return r3
        Lab:
            d27.f r3 = (d27.f) r3
            int r4 = r3.CF
            java.lang.Object r0 = r3.CG
            j18.vn r0 = (j18.vn) r0
            j18.g5 r0 = r0.B38()
            if (r0 != 0) goto Lbe
            j18.g5 r0 = new j18.g5
            r0.<init>()
        Lbe:
            d27.f r1 = new d27.f
            r1.<init>(r4, r0)
            return r1
        Lc4:
            o80.k.X()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.d0.BB(java.lang.String, java.lang.String, j10.cx):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a0, code lost:
    
        if (r3 == r5) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BC(java.lang.String r10, boolean r11, j10.cz r12) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.d0.BC(java.lang.String, boolean, j10.cz):java.lang.Object");
    }

    public final Object BD(String str, String str2, boolean z, cz czVar) {
        q14.b4 b4VarP;
        d0 d0Var;
        Object objInvoke = czVar.CM;
        p51.j.F(objInvoke);
        byte b = czVar.CP;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            Map mapSingletonMap = Collections.singletonMap(str2, Boolean.valueOf(z));
            mapSingletonMap.getClass();
            j11.bw bwVar = new j11.bw(str);
            b4VarP = q14.p.P(q15.b1.B5(this.F, mapSingletonMap, new q13.bf(q13.c5.B, q13.k.B)));
            czVar.CG = this;
            czVar.CH = str;
            czVar.CJ = this;
            czVar.CK = b4VarP;
            czVar.CL = z;
            czVar.CP = (byte) 1;
            objInvoke = this.G.invoke(bwVar, b4VarP, czVar);
            d0Var = this;
            if (objInvoke != bVar) {
            }
        }
        z = czVar.CL;
        if (b != 1) {
            return objInvoke;
        }
        b4VarP = czVar.CK;
        d0Var = czVar.CJ;
        str = czVar.CH;
        this = czVar.CG;
        j18.gc gcVar = (j18.gc) objInvoke;
        if (gcVar != null) {
            b4VarP = new q14.b4(p52.bk.BL(b4VarP, new p51.k("device_signature", q15.b1.B5(d0Var.F, gcVar, i94.ch.BZ()))));
        }
        i22.k kVar = this.B;
        i22.m mVar = new i22.m(i22.bh.CJ, "v1/code/channels/{channel_id}/config");
        mVar.N("channel_id", str);
        mVar.K(b4VarP, q14.b4.Companion.serializer());
        i22.n nVarC = mVar.C();
        q13.cm cmVar = q13.cm.C;
        czVar.CG = null;
        czVar.CH = null;
        czVar.CJ = null;
        czVar.CK = null;
        czVar.CL = z;
        czVar.CP = (byte) 2;
        Object objC = kVar.C(nVarC, cmVar, czVar);
        return objC == bVar ? bVar : objC;
    }

    public final Object BG(String str, String str2, String str3, cw cwVar) {
        Object objC = cwVar.CH;
        p51.j.F(objC);
        if (cwVar.CK) {
            this = cwVar.CG;
        } else {
            if (p79.x.D1(str3)) {
                return new d27.c(new IllegalArgumentException("a Remote Control consent call must name its thread"));
            }
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/remote-control-sessions/{session_id}/me/decision");
            mVar.N("channel_id", str);
            mVar.N("session_id", j77.z.C1(str2));
            mVar.K(new f06(str3), i94.c2.BV());
            i22.n nVarC = mVar.C();
            g51.n nVarC1 = i93.x.C1();
            cwVar.CG = this;
            cwVar.CK = true;
            objC = this.B.C(nVarC, nVarC1, cwVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        this.getClass();
        return BF((d27.g) objC);
    }

    public final Object BH(String str, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/unarchive");
            mVar.N("channel_id", str);
            B5(mVar);
            i22.n nVarC = mVar.C();
            g51.n nVarB8 = i90.l.B8();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarB8, cvVar);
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
        return new d27.f(fVar.CF, i93.bm.BX(((j18.gl) fVar.CG).B38(), false));
    }

    @Override // j10.ct
    public final Object BJ(String str, f33.qc qcVar) {
        return B9(str, new cv(this, qcVar, (byte) 12));
    }

    public final Object BK(String str, j18.j3 j3Var, vk vkVar) {
        Object objZ = vkVar.CG;
        p51.j.F(objZ);
        if (vkVar.CH) {
            j3Var = (j18.j3) vkVar.CJ;
        } else {
            f15 f15Var = new f15(j3Var);
            vkVar.CJ = j3Var;
            vkVar.CH = true;
            objZ = Z(str, f15Var, vkVar);
            p59.b bVar = p59.b.CF;
            if (objZ == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objZ;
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
        j18.j3 j3VarB39 = ((f16) fVar.CG).B39();
        if (j3VarB39 != null) {
            j3Var = j18.j3.B38(j3VarB39, j3Var.B42());
        }
        return new d27.f(i, j3Var);
    }

    public final Object BL(String str, String str2, String str3, String str4, String str5, j18.g9 g9Var, cv cvVar) {
        List listB38;
        Boolean bool;
        Object objX = cvVar.CG;
        p51.j.F(objX);
        if (!cvVar.CJ) {
            if (str2 == null && str3 == null && str4 == null && str5 == null && g9Var == null) {
                p99.d.B3("profile update with no fields");
                return null;
            }
            boolean z = g9Var instanceof j18.g8;
            j18.g7 g7Var = j18.g7.CH;
            if (z) {
                listB38 = ((j18.g8) g9Var).B38();
            } else {
                if (!p70.q.H(g9Var, g7Var) && g9Var != null) {
                    o80.k.X();
                    return null;
                }
                listB38 = null;
            }
            if (p70.q.H(g9Var, g7Var)) {
                bool = Boolean.TRUE;
            } else {
                if (!z && g9Var != null) {
                    o80.k.X();
                    return null;
                }
                bool = null;
            }
            f19 f19Var = new f19(str2, str3, str4, str5, null, listB38, bool, 16);
            cvVar.CJ = true;
            objX = X(str, f19Var, cvVar);
            p59.b bVar = p59.b.CF;
            if (objX == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objX;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, i93.bm.BX(((j18.gl) fVar.CG).B38(), false));
    }

    @Override // j10.ct
    public final Object BM(String str, String str2, boolean z, Boolean bool, String str3, Boolean bool2, String str4, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/client/presence");
        mVar.N("channel_id", str);
        if (str3 == null) {
            str3 = null;
        }
        mVar.K(new bp8(str2, z, bool, str3, bool2, str4), i93.cc.BQ());
        mVar.B0 = true;
        mVar.T = true;
        return this.B.C(mVar.C(), i94.bt.BM(), fVar);
    }

    @Override // j10.ct
    public final Object BN(String str, String str2, boolean z, g51.l lVar) {
        return BD(str, str2, z, new cz(this, lVar, (byte) 2));
    }

    @Override // j10.ct
    public final Object BX(String str, String str2, g51.f fVar) {
        return BB(str, str2, new cx(this, fVar, (byte) 1));
    }

    public final Object C(String str, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/archive");
            mVar.N("channel_id", str);
            B5(mVar);
            i22.n nVarC = mVar.C();
            g51.n nVarB8 = i90.l.B8();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarB8, cvVar);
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
        return new d27.f(fVar.CF, i93.bm.BX(((j18.gl) fVar.CG).B38(), false));
    }

    @Override // j10.ct
    public final Object C0(String str, String str2, f34.ch chVar) {
        return B3(str, str2, new cv(this, chVar, (byte) 11));
    }

    @Override // j10.ct
    public final Object C1(String str, ds3 ds3Var, String str2, Integer num, p58.f fVar) {
        return R(str, ds3Var, str2, num, new d62.s(this, fVar, (byte) 9));
    }

    @Override // j10.ct
    public final Object C5(String str, String str2, String str3, String str4, String str5, j18.g9 g9Var, p58.f fVar) {
        return BL(str, str2, str3, str4, str5, g9Var, new cv(this, (g51.f) fVar, (byte) 14));
    }

    @Override // j10.ct
    public final Object CC(String str, String str2, String str3, g51.f fVar) {
        return L(str, str2, str3, new cw(this, fVar, (byte) 1));
    }

    @Override // j10.ct
    public final Object CG(boolean z, String str, Integer num, boolean z8, boolean z10, String str2, p58.f fVar) {
        return S(d20.CF, z, str, num, z8, z10, str2, new cc2(this, fVar, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0145, code lost:
    
        if (r3 == r14) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v2, types: [i22.m] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(java.lang.String r8, j18.d22 r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.util.List r14, java.util.List r15, java.lang.String r16, java.lang.String r17, i97.vh r18) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.d0.D(java.lang.String, j18.d22, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, java.lang.String, java.lang.String, i97.vh):java.lang.Object");
    }

    @Override // j10.ct
    public final Object D0(String str, String str2, String str3, cw8 cw8Var) {
        return BG(str, str2, str3, new cw(this, cw8Var, (byte) 2));
    }

    @Override // j10.ct
    public final Object D3(String str, boolean z, e81.g9 g9Var) {
        return B8(str, z, new cz(this, g9Var, (byte) 0));
    }

    @Override // j10.ct
    public final Object D5(String str, List list, f33.qc qcVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/thread_outputs");
        mVar.N("channel_id", str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mVar.S("thread_ids", ((ds2) it.next()).F());
        }
        return this.B.C(mVar.C(), i93.x.C5(), qcVar);
    }

    @Override // j10.ct
    public final Object D9(String str, p58.f fVar) {
        return T(str, new cv(this, fVar, (byte) 8));
    }

    @Override // j10.ct
    public final Object DD(String str, p58.f fVar) {
        return K(str, new cv(this, fVar, (byte) 4));
    }

    @Override // j10.ct
    public final Object DQ(String str, String str2, rp rpVar) {
        return C5(str, str2, null, null, null, null, rpVar);
    }

    @Override // j10.ct
    public final Object DX(String str, j18.k0 k0Var, String str2, j18.j2 j2Var, j18.j2 j2Var2, String str3, String str4, f34.cz czVar) {
        return B6(str, k0Var, str2, j2Var, j2Var2, str3, str4, new cx(this, czVar, (byte) 0));
    }

    public final Object F(String str, String str2, String str3, String str4, bm9 bm9Var, String str5, cw cwVar) {
        Object objC = cwVar.CH;
        p51.j.F(objC);
        if (cwVar.CK) {
            this = cwVar.CG;
        } else {
            if (p79.x.D1(str3)) {
                return new d27.c(new IllegalArgumentException("a Remote Control consent call must name its thread"));
            }
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/remote-control-sessions/{session_id}/me/decision");
            mVar.N("channel_id", str);
            mVar.N("session_id", j77.z.C1(str2));
            mVar.K(new rx(bm9Var, str4, str3, str5), i94.cs.BQ());
            i22.n nVarC = mVar.C();
            g51.n nVarC1 = i93.x.C1();
            cwVar.CG = this;
            cwVar.CK = true;
            objC = this.B.C(nVarC, nVarC1, cwVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        this.getClass();
        return BF((d27.g) objC);
    }

    @Override // j10.ct
    public final Object F3(String str, bz6 bz6Var) {
        i22.m mVar = new i22.m(i22.bh.CK, "v1/code/channels/{channel_id}");
        mVar.N("channel_id", str);
        return this.B.C(mVar.C(), q13.cm.C, bz6Var);
    }

    @Override // j10.ct
    public final Object F4(String str, j18.jj jjVar, int i, f33.db dbVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/pull_requests");
        mVar.N("channel_id", str);
        mVar.S("group", jjVar.B());
        mVar.P(new Integer(i), "limit");
        return this.B.C(mVar.C(), i94.ch.C1(), dbVar);
    }

    @Override // j10.ct
    public final Object F5(String str, String str2, f34.ch chVar) {
        return B(str, str2, new cv(this, chVar, (byte) 0));
    }

    @Override // j10.ct
    public final Object FN(String str, j18.j3 j3Var, d68.h8 h8Var) {
        return BK(str, j3Var, new vk(this, h8Var, (byte) 8));
    }

    @Override // j10.ct
    public final Object FR(String str, boolean z, e81.g9 g9Var) {
        return BC(str, z, new cz(this, g9Var, (byte) 1));
    }

    @Override // j10.ct
    public final Object FS(String str, String str2, String str3, String str4, bm9 bm9Var, String str5, d55.bg bgVar) {
        return F(str, str2, str3, str4, bm9Var, str5, new cw(this, bgVar, (byte) 0));
    }

    @Override // j10.ct
    public final Object FZ(String str, vc vcVar) {
        return P(str, new cv(this, vcVar, (byte) 6));
    }

    public final Object G(String str, cv cvVar) {
        Object objB1 = cvVar.CG;
        p51.j.F(objB1);
        if (!cvVar.CJ) {
            cvVar.CJ = true;
            objB1 = B1(str, true, false, cvVar);
            p59.b bVar = p59.b.CF;
            if (objB1 == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB1;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, i93.bm.BX(((j18.gl) fVar.CG).B38(), false));
    }

    @Override // j10.ct
    public final Object G2(String str, g51.l lVar) {
        return BH(str, new cv(this, lVar, (byte) 13));
    }

    @Override // j10.ct
    public final Object G4(String str, vc vcVar) {
        return N(str, 50, new cv(this, vcVar, (byte) 5));
    }

    @Override // j10.ct
    public final Object G5(String str, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/mark_read");
        mVar.N("channel_id", str);
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    @Override // j10.ct
    public final Object G9(String str, f15.lt ltVar) {
        return C(str, new cv(this, ltVar, (byte) 1));
    }

    @Override // j10.ct
    public final Object GC(p58.f fVar) {
        return W(new cv(this, fVar, (byte) 9));
    }

    @Override // j10.ct
    public final Object GG(String str, f15.lt ltVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/leave");
        mVar.N("channel_id", str);
        return this.B.C(mVar.C(), q13.cm.C, ltVar);
    }

    public final Object H(String str, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/config");
            mVar.N("channel_id", str);
            i22.n nVarC = mVar.C();
            g51.n nVarBJ = i94.bt.BJ();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarBJ, cvVar);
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
        j18.g5 g5VarB38 = ((vn) fVar.CG).B38();
        if (g5VarB38 == null) {
            g5VarB38 = new j18.g5();
        }
        return new d27.f(i, g5VarB38);
    }

    @Override // j10.ct
    public final Object J(String str, p58.f fVar) {
        return H(str, new cv(this, fVar, (byte) 3));
    }

    public final Object K(String str, cv cvVar) {
        Object objB1 = cvVar.CG;
        p51.j.F(objB1);
        if (!cvVar.CJ) {
            cvVar.CJ = true;
            objB1 = B1(str, false, false, cvVar);
            p59.b bVar = p59.b.CF;
            if (objB1 == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB1;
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
        Object obj = ((j18.gl) fVar.CG).B38().B7;
        if (obj == null) {
            obj = p52.b9.CF;
        }
        return new d27.f(i, obj);
    }

    public final Object L(String str, String str2, String str3, cw cwVar) {
        Object objC = cwVar.CH;
        p51.j.F(objC);
        if (cwVar.CK) {
            this = cwVar.CG;
        } else {
            if (p79.x.D1(str3)) {
                return new d27.c(new IllegalArgumentException("a Remote Control consent call must name its thread"));
            }
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/remote-control-sessions/{session_id}/me");
            mVar.N("channel_id", str);
            mVar.N("session_id", j77.z.C1(str2));
            mVar.S("thread_id", str3);
            i22.n nVarC = mVar.C();
            g51.n nVarC1 = i93.x.C1();
            cwVar.CG = this;
            cwVar.CK = true;
            objC = this.B.C(nVarC, nVarC1, cwVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        this.getClass();
        return BF((d27.g) objC);
    }

    @Override // j10.ct
    public final Object M(String str, p58.f fVar) {
        return B2(str, new cv(this, fVar, (byte) 10));
    }

    public final Object N(String str, int i, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/usage");
            mVar.N("channel_id", str);
            mVar.P(new Integer(i), "top_limit");
            i22.n nVarC = mVar.C();
            g51.n nVarC0 = i93.c4.C0();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarC0, cvVar);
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
        return new d27.f(fVar.CF, i93.cc.C3((j18.l7) fVar.CG));
    }

    public final Object P(String str, cv cvVar) {
        Object objB1 = cvVar.CG;
        p51.j.F(objB1);
        if (!cvVar.CJ) {
            cvVar.CJ = true;
            objB1 = B1(str, false, true, cvVar);
            p59.b bVar = p59.b.CF;
            if (objB1 == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB1;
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
        String str2 = ((j18.gl) fVar.CG).B38().BJ;
        return new d27.f(i, str2 != null ? f38.B(str2) : null);
    }

    public final Object Q(String str, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/{channel_id}/join");
            mVar.N("channel_id", str);
            B5(mVar);
            i22.n nVarC = mVar.C();
            g51.n nVarB8 = i90.l.B8();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarB8, cvVar);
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
        return new d27.f(fVar.CF, i93.bm.BX(((j18.gl) fVar.CG).B38(), false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0073, code lost:
    
        if (r3 == r5) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R(java.lang.String r7, j18.ds3 r8, java.lang.String r9, java.lang.Integer r10, d62.s r11) {
        /*
            r6 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CH
            p59.b r5 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L11
            if (r0 == r2) goto L49
            int r4 = r11.CJ
            goto L76
        L11:
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CF
            java.lang.String r1 = "v1/code/channels/{channel_id}/threads"
            r3.<init>(r0, r1)
            r3.P = r2
            java.lang.String r0 = "channel_id"
            r3.N(r0, r7)
            r0 = 0
            if (r8 == 0) goto L28
            java.lang.String r0 = i93.p.BG(r8)
        L28:
            java.lang.String r1 = "status"
            r3.S(r1, r0)
            java.lang.String r0 = "cursor"
            r3.S(r0, r9)
            java.lang.String r0 = "limit"
            r3.P(r10, r0)
            i22.n r0 = r3.C()
            g51.n r1 = i94.cs.BS()
            r11.CH = r2
            i22.k r2 = r6.B
            java.lang.Object r3 = r2.C(r0, r1, r11)
            if (r3 == r5) goto L75
        L49:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto L7e
            if (r0 == 0) goto L55
            return r3
        L55:
            d27.f r3 = (d27.f) r3
            int r4 = r3.CF
            java.lang.Object r0 = r3.CG
            j18.z8 r0 = (j18.z8) r0
            g12.j r6 = r6.C
            p90.b4 r1 = r6.getDefault()
            i02.hn r2 = new i02.hn
            r3 = 20
            r2.<init>(r0, r3)
            r11.CJ = r4
            r0 = 2
            r11.CH = r0
            java.lang.Object r3 = p90.b9.BX(r1, r2, r11)
            if (r3 != r5) goto L76
        L75:
            return r5
        L76:
            j18.l0 r3 = (j18.l0) r3
            d27.f r0 = new d27.f
            r0.<init>(r4, r3)
            return r0
        L7e:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.d0.R(java.lang.String, j18.ds3, java.lang.String, java.lang.Integer, d62.s):java.lang.Object");
    }

    public final Object S(d20 d20Var, boolean z, String str, Integer num, boolean z8, boolean z10, String str2, cc2 cc2Var) {
        Object objC = cc2Var.CH;
        p51.j.F(objC);
        if (cc2Var.CJ) {
            z10 = cc2Var.CG;
        } else {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels");
            d20Var.getClass();
            mVar.S("scope", "joined");
            mVar.R("include_members", Boolean.valueOf(z));
            Boolean boolValueOf = Boolean.valueOf(z8);
            if (!z8) {
                boolValueOf = null;
            }
            mVar.R("include_archived", boolValueOf);
            mVar.S("cursor", str);
            mVar.P(num, "limit");
            Boolean boolValueOf2 = Boolean.valueOf(z10);
            if (!z10) {
                boolValueOf2 = null;
            }
            mVar.R("include_needs_attention_thread_count", boolValueOf2);
            mVar.S("template", str2);
            B5(mVar);
            i22.n nVarC = mVar.C();
            g51.n nVarB = g51.p.B(z9.class);
            cc2Var.CG = z10;
            cc2Var.CJ = true;
            objC = this.B.C(nVarC, nVarB, cc2Var);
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
        z9 z9Var = (z9) fVar.CG;
        List list = z9Var.B;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i93.bm.BX((j18.dk) it.next(), z10));
        }
        return new d27.f(i, new d17(arrayList, j7.B(z9Var.C), z9Var.D, z9Var.B));
    }

    public final Object T(String str, cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/project-conversions");
            mVar.S("channel_id", str);
            mVar.P(new Integer(1), "limit");
            i22.n nVarC = mVar.C();
            g51.n nVarBD = i90.l.BD();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarBD, cvVar);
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
        return new d27.f(fVar.CF, ((zd) fVar.CG).B38());
    }

    @Override // j10.ct
    public final Object V(String str, d22 d22Var, String str2, String str3, String str4, String str5, List list, List list2, String str6, String str7, e82.bk bkVar) {
        return D(str, d22Var, str2, str3, str4, str5, list, list2, str6, str7, new vh(this, bkVar, (byte) 6));
    }

    public final Object W(cv cvVar) {
        Object objC = cvVar.CG;
        p51.j.F(objC);
        if (!cvVar.CJ) {
            i22.n nVarC = new i22.m(i22.bh.CF, "v1/code/project-templates").C();
            g51.n nVarBM = i93.h.BM();
            cvVar.CJ = true;
            objC = this.B.C(nVarC, nVarBM, cvVar);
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
        return new d27.f(fVar.CF, ((zf) fVar.CG).B38());
    }

    public final Object X(String str, f19 f19Var, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CJ, "v1/code/channels/{channel_id}");
        mVar.N("channel_id", str);
        mVar.K(f19Var, i93.m.BS());
        B5(mVar);
        return this.B.C(mVar.C(), i90.l.B8(), fVar);
    }

    public final Object Z(String str, f15 f15Var, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CJ, "v1/code/channels/{channel_id}/membership");
        mVar.N("channel_id", str);
        mVar.K(f15Var, i94.cs.BW());
        return this.B.C(mVar.C(), i90.h.BP(), fVar);
    }
}
