package d71;

import com.anthropic.claude.chat.parse.sse.ServerSentEventError;
import com.anthropic.claude.chat.parse.sse.ServerSentEventException;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.claude.stt.repo.SpeechToTextLanguageNotFoundException;
import com.anthropic.voice.internal.dictation.offline.SocketGivenUp;
import d98.b50;
import d98.bm2;
import d98.d82;
import d98.dp5;
import f16.b02;
import f16.b06;
import f16.bq9;
import f16.xf;
import f33.ts;
import j18.dh0;
import j84.c98;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class rd implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public rd(f39.z zVar, g74.b1 b1Var, z9.x xVar, p69.b bVar, p69.b bVar2) {
        this.CF = (byte) 8;
        this.CG = zVar;
        this.CH = b1Var;
        this.CJ = xVar;
        this.CL = bVar;
        this.CK = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080 A[PHI: r4
      0x0080: PHI (r4v8 d69.g1) = (r4v6 d69.g1), (r4v9 d69.g1) binds: [B:20:0x0065, B:25:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        if (r3 == r6) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(c72.c7 r11) {
        /*
            r10 = this;
            java.lang.Object r5 = r10.CG
            h9.c6 r5 = (h9.c6) r5
            java.lang.Object r3 = r11.CJ
            byte r0 = r11.CH
            p59.b r6 = p59.b.CF
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L24
            if (r0 == r2) goto L20
            java.lang.Object r4 = r11.CG
            if (r0 == r1) goto L1a
            d69.g1 r4 = (d69.g1) r4
            p51.j.F(r3)
            goto L77
        L1a:
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L1e
            goto L56
        L1e:
            r0 = move-exception
            goto L87
        L20:
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L1e
            goto L3a
        L24:
            p51.j.F(r3)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.setValue(r0)
            java.lang.Object r3 = r10.CH     // Catch: java.lang.Throwable -> L1e
            p69.j r3 = (p69.j) r3     // Catch: java.lang.Throwable -> L1e
            d69.gf r0 = d69.gf.Microphone     // Catch: java.lang.Throwable -> L1e
            r11.CH = r2     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r3 = r3.invoke(r0, r11)     // Catch: java.lang.Throwable -> L1e
            if (r3 == r6) goto L76
        L3a:
            java.lang.Object r4 = r10.CL     // Catch: java.lang.Throwable -> L1e
            p69.b r4 = (p69.b) r4     // Catch: java.lang.Throwable -> L1e
            r0 = r3
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L1e
            r0.getClass()     // Catch: java.lang.Throwable -> L1e
            long r8 = d71.rh.D     // Catch: java.lang.Throwable -> L1e
            d68.kr r7 = new d68.kr     // Catch: java.lang.Throwable -> L1e
            r7.<init>(r4, r1)     // Catch: java.lang.Throwable -> L1e
            r11.CG = r3     // Catch: java.lang.Throwable -> L1e
            r11.CH = r1     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r0 = p90.b9.C2(r8, r7, r11)     // Catch: java.lang.Throwable -> L1e
            r4 = r3
            if (r0 == r6) goto L76
        L56:
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L1e
            boolean r0 = r4.booleanValue()     // Catch: java.lang.Throwable -> L1e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.setValue(r1)
            java.lang.Object r4 = r10.CJ
            d69.g1 r4 = (d69.g1) r4
            if (r0 == 0) goto L80
            java.lang.Object r0 = r10.CK
            p93.p r0 = (p93.p) r0
            r11.CG = r4
            r1 = 3
            r11.CH = r1
            java.lang.Object r3 = p93.v.B6(r0, r11)
            if (r3 != r6) goto L77
        L76:
            return r6
        L77:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            r1 = 1
            if (r0 == 0) goto L81
        L80:
            r1 = 0
        L81:
            r4.C(r1)
            p51.b2 r0 = p51.b2.B
            return r0
        L87:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.setValue(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.rd.B(c72.c7):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x0143  */
    public Object D(dp5 dp5Var, e39.bc_ bc_Var) {
        String str;
        e37.j jVar;
        dp5 dp5Var2 = dp5Var;
        e58.b6 b6Var = (e58.b6) this.CJ;
        p69.b bVar = (p69.b) this.CH;
        d98.mm mmVar = (d98.mm) this.CK;
        e58.d3 d3Var = (e58.d3) this.CG;
        Object objC7 = bc_Var.CH;
        p51.j.F(objC7);
        boolean z = bc_Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            p51.k kVar = d3Var.CH;
            if (kVar != null) {
                if (!p70.q.H(((k32.bp) kVar.CF).B, mmVar.RP)) {
                    kVar = null;
                }
                if (kVar != null) {
                    dp5 dp5Var3 = (dp5) kVar.CG;
                    d3Var.CH = null;
                    if (dp5Var3 == dp5Var2) {
                        d3Var.CF.setValue(null);
                    }
                    d82.C9(mmVar, dp5Var3, true);
                    return b2Var;
                }
            }
            str = ((k32.bp) ((p69.b) this.CL).invoke()).B;
            jVar = null;
            if (((Boolean) bVar.invoke()).booleanValue()) {
                bc_Var.CK = dp5Var2;
                bc_Var.CG = str;
                bc_Var.CJ = true;
                b09.t tVar = dp5Var2.B;
                objC7 = tVar.C7(str, new c67.bp(tVar, bc_Var, (byte) 27));
                p59.b bVar2 = p59.b.CF;
                if (objC7 == bVar2) {
                    return bVar2;
                }
            }
            if (p70.q.H(b6Var.B().C(), mmVar.RP)) {
                if (jVar == null && ((Boolean) bVar.invoke()).booleanValue()) {
                    d3Var.CH = new p51.k(new k32.bp(str), dp5Var2);
                    b6Var.D(b50.B(b6Var.C(jVar.C, null, str), null, null, null, false, null, false, false, false, false, false, false, false, false, ((e32.hn) dp5Var2.B.CF).B, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, dp5Var2.D, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, -2097153, -129, 4095));
                    return b2Var;
                }
                if (dp5Var2 != ((dp5) d3Var.CG.getValue())) {
                    d3Var.CG.setValue(dp5Var2);
                    d82.C9(mmVar, dp5Var2, false);
                }
            }
            return b2Var;
        }
        str = (String) bc_Var.CG;
        dp5Var2 = (dp5) bc_Var.CK;
        jVar = (e37.j) objC7;
        if (p70.q.H(b6Var.B().C(), mmVar.RP)) {
            if (jVar == null) {
            }
            if (dp5Var2 != ((dp5) d3Var.CG.getValue())) {
                d3Var.CG.setValue(dp5Var2);
                d82.C9(mmVar, dp5Var2, false);
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3 A[Catch: all -> 0x00fb, TryCatch #3 {, blocks: (B:32:0x00a0, B:37:0x00aa, B:42:0x00b5, B:44:0x00bb, B:46:0x00c3, B:47:0x00c6, B:48:0x00d1, B:41:0x00b3), top: B:138:0x00a0 }] */
    public Object F(j76.q qVar, j49.g6 g6Var) {
        Object obj = g6Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (g6Var.CH) {
            if (((j73.s) this.CG).W) {
                ((j73.s) this.CG).B3((j76.d) this.CK);
            } else {
                ((j76.d) this.CK).F((String) this.CL);
            }
        } else if (!p70.q.H(qVar, j76.k.CH)) {
            if (qVar instanceof j76.p) {
                ((j73.s) this.CG).G.CL(d54.dz.H(((j76.p) qVar).B, -2.0f, 12.0f, 0.0f, 1.0f), ((j73.s) this.CG).F.B());
            } else if (qVar instanceof j76.n) {
                if (!p79.x.D1(((j76.n) qVar).B)) {
                    ((p70.b5) this.CH).CF = 0;
                    ((j73.s) this.CG).H = 0;
                }
                j73.s sVar = (j73.s) this.CG;
                p90.c7 c7Var = (p90.c7) this.CJ;
                synchronized (sVar.J) {
                    if (c7Var.F()) {
                        sVar.L = ((j76.n) qVar).B;
                        sVar.D();
                    }
                }
            } else if (qVar instanceof j76.m) {
                j76.m mVar = (j76.m) qVar;
                if (!p79.x.D1(mVar.B)) {
                    ((p70.b5) this.CH).CF = 0;
                    ((j73.s) this.CG).H = 0;
                }
                j73.s sVar2 = (j73.s) this.CG;
                p90.c7 c7Var2 = (p90.c7) this.CJ;
                String str = mVar.B;
                synchronized (sVar2.J) {
                    if (c7Var2.F()) {
                        if (str == null) {
                            str = sVar2.L;
                        } else {
                            if (p79.x.D1(str)) {
                                str = null;
                            }
                            if (str == null) {
                                str = sVar2.L;
                            }
                        }
                        if (!p79.x.D1(str)) {
                            StringBuilder sb = sVar2.K;
                            if (sb.length() > 0) {
                                sb.append(' ');
                            }
                            sb.append(p79.x.FG(str).toString());
                        }
                        sVar2.L = "";
                        sVar2.D();
                    }
                }
                if (((j73.s) this.CG).W) {
                    ((j73.s) this.CG).B3((j76.d) this.CK);
                } else {
                    ((j76.d) this.CK).F((String) this.CL);
                }
            } else {
                if (!(qVar instanceof j76.l)) {
                    o80.k.X();
                    return null;
                }
                int iX = d2.fn.X(((j76.l) qVar).JX);
                if (iX == 0) {
                    j73.s sVar3 = (j73.s) this.CG;
                    p90.c7 c7Var3 = (p90.c7) this.CJ;
                    synchronized (sVar3.J) {
                        if (c7Var3.F()) {
                            String str2 = sVar3.L;
                            if (!p79.x.D1(str2)) {
                                StringBuilder sb2 = sVar3.K;
                                if (sb2.length() > 0) {
                                    sb2.append(' ');
                                }
                                sb2.append(p79.x.FG(str2).toString());
                            }
                            sVar3.L = "";
                            sVar3.D();
                        }
                    }
                    if (((j73.s) this.CG).W) {
                        ((j73.s) this.CG).B3((j76.d) this.CK);
                    } else {
                        ((j76.d) this.CK).F((String) this.CL);
                    }
                } else if (iX == 1) {
                    ((p70.b5) this.CH).CF++;
                    if (((j73.s) this.CG).W || ((p70.b5) this.CH).CF >= 3) {
                        if (!((j73.s) this.CG).W) {
                            ((j73.s) this.CG).C();
                        }
                        ((j73.s) this.CG).B3((j76.d) this.CK);
                    } else {
                        g6Var.CH = true;
                        if (p90.b9.V(250L, g6Var) == bVar) {
                            return bVar;
                        }
                        if (((j73.s) this.CG).W) {
                            ((j73.s) this.CG).B3((j76.d) this.CK);
                        } else {
                            ((j76.d) this.CK).F((String) this.CL);
                        }
                    }
                } else if (iX != 2) {
                    ((p70.b5) this.CH).CF++;
                    if (((j73.s) this.CG).W || ((p70.b5) this.CH).CF >= 3) {
                        if (!((j73.s) this.CG).W) {
                            ((j73.s) this.CG).C();
                        }
                        ((j73.s) this.CG).B3((j76.d) this.CK);
                    } else {
                        j73.s sVar4 = (j73.s) this.CG;
                        p90.c7 c7Var4 = (p90.c7) this.CJ;
                        synchronized (sVar4.J) {
                            if (c7Var4.F()) {
                                String str3 = sVar4.L;
                                if (!p79.x.D1(str3)) {
                                    StringBuilder sb3 = sVar4.K;
                                    if (sb3.length() > 0) {
                                        sb3.append(' ');
                                    }
                                    sb3.append(p79.x.FG(str3).toString());
                                }
                                sVar4.L = "";
                                sVar4.D();
                            }
                        }
                        ((j76.d) this.CK).F((String) this.CL);
                    }
                } else {
                    g59.b1.M(g59.b1.B, new SilentException("On-device STT unavailable mid-recording"), "OnDeviceSttRepo: recognizer unavailable", g59.z.CG, null, null, 56);
                    ((j73.s) this.CG).Z = new SpeechToTextLanguageNotFoundException();
                    ((j73.s) this.CG).B3((j76.d) this.CK);
                }
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:55:0x0174  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181 A[RETURN] */
    public Object H(Object obj, j10.l7 l7Var) {
        j10.cr crVarB;
        Object obj2 = l7Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj2);
        if (!l7Var.CH) {
            p93.q qVar = (p93.q) this.CG;
            i29.g gVar = (i29.g) obj;
            if (p70.q.H(gVar.C, "private_notice_changed")) {
                try {
                    j18.jd jdVar = new j18.jd(((j18.j9) ((j10.pk) this.CH).D.B(g51.p.B(j18.j9.class), gVar.D())).B);
                    if (jdVar.B.length() <= 0) {
                        jdVar = null;
                    }
                    String str = jdVar != null ? jdVar.B : null;
                    if (str == null) {
                        i93.bm.BL(15);
                        str = null;
                        if (str != null) {
                            ((j10.pk) this.CH).G.B.C(new j10.h1((String) this.CL));
                        }
                    } else if (str != null) {
                        ((j10.pk) this.CH).G.B.C(new j10.h1((String) this.CL));
                    }
                } catch (Exception e) {
                    g31.c cVar = g31.c.CG;
                    c48.m mVar = g31.l.B;
                    if (mVar != null && mVar.H(cVar)) {
                        mVar.J(cVar, "ChannelStream", "dropping private_notice_changed frame: " + c68.p.N(e));
                    }
                    i93.bm.BL(15);
                }
            } else if (p70.q.H(gVar.C, "session_requires_action") && ((p69.g) this.CJ) != null) {
                j10.c2 c2VarC = ((j10.pk) this.CH).C(dh0.C(gVar.D()));
                if (c2VarC != null) {
                    ((p69.g) this.CJ).invoke(c2VarC.B);
                }
            } else if (p70.q.H(gVar.C, "private_session_requires_action") && ((p69.g) this.CJ) != null && ((String) this.CK) == null) {
                j10.c2 c2VarC2 = ((j10.pk) this.CH).C(dh0.C(gVar.D()));
                if (c2VarC2 != null) {
                    p69.g gVar2 = (p69.g) this.CJ;
                    j18.kh khVar = c2VarC2.B;
                    gVar2.invoke(new j18.kh(khVar.B, khVar.C, khVar.D, khVar.F, khVar.G, khVar.H, khVar.J, khVar.K, khVar.L, khVar.M, khVar.N, khVar.P, khVar.Q, true, khVar.S));
                }
            } else {
                if (!p70.q.H(gVar.C, "template_data_changed")) {
                    if (p70.q.H(gVar.C, "browser_windows_changed")) {
                        ((j10.pk) this.CH).H((String) this.CL, dh0.C(gVar.D()));
                    } else {
                        p70.q.H(gVar.C, "session_artifact_draft");
                        crVarB = (p70.q.H(gVar.C, "session_model") && ((String) this.CK) == null) ? null : ((j10.pk) this.CH).B(gVar.C, dh0.C(gVar.D()));
                    }
                }
                if (crVarB != null) {
                    l7Var.CH = true;
                    if (qVar.emit(crVarB, l7Var) == bVar) {
                        return bVar;
                    }
                }
            }
            if (crVarB != null) {
                l7Var.CH = true;
                if (qVar.emit(crVarB, l7Var) == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public Object J(String str, d64.fd fdVar) {
        p70.b2 b2Var = (p70.b2) this.CK;
        p70.b7 b7Var = (p70.b7) this.CH;
        p51.j.F(fdVar.CG);
        if (fdVar.CH) {
            str = (String) fdVar.CJ;
        } else {
            String str2 = (String) b7Var.CF;
            if ((str2 != null ? ((d98.mm) this.CJ).XN(str2) : null) != null && !((k61.cc) ((h9.c6) this.CG).getValue()).BD() && !b2Var.CF) {
                e6.b8 b8Var = (e6.b8) this.CL;
                fdVar.CJ = str;
                fdVar.CH = true;
                j3.n nVar = e6.b8.B5;
                Object objB1 = b8Var.B1(Integer.MAX_VALUE, 0, fdVar);
                p59.b bVar = p59.b.CF;
                if (objB1 == bVar) {
                    return bVar;
                }
            }
        }
        if (((String) b7Var.CF) == null || str == null) {
            b2Var.CF = false;
        }
        b7Var.CF = str;
        return p51.b2.B;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:122:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:232:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:274:0x0555  */
    /* JADX WARN: Code duplicated, block: B:307:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x0240  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x02c3, please report this as an issue */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) throws Throwable {
        Object objInvoke;
        boolean z;
        g35.h hVar;
        boolean z8;
        l09.cf cfVar;
        List list;
        k32.fm fmVar;
        boolean zEquals;
        boolean z10;
        f39.bx bxVarT;
        Object obj2;
        boolean z11;
        boolean z12;
        byte b = 1;
        switch (this.CF) {
            case 0:
                return B(new c72.c7(this, fVar, (byte) 16));
            case 1:
                p51.q qVar = (p51.q) obj;
                p51.b2 b2Var = p51.b2.B;
                e99.dj djVar = (e99.dj) this.CH;
                boolean zBooleanValue = ((Boolean) qVar.CF).booleanValue();
                l09.dw dwVar = (l09.dw) qVar.CG;
                String str = (String) qVar.CH;
                if (str != null) {
                    ((e90.w) this.CG).invoke(str);
                    djVar.invoke();
                    return b2Var;
                }
                if (zBooleanValue && (dwVar == null || dwVar.B == l09.dv.CF || !((Boolean) ((f04.bn) this.CJ).invoke()).booleanValue())) {
                    djVar.invoke();
                    return b2Var;
                }
                if ((dwVar != null ? dwVar.B : null) != l09.dv.JX) {
                    return (zBooleanValue && (objInvoke = ((e82.b3) this.CL).invoke(fVar)) == p59.b.CF) ? objInvoke : b2Var;
                }
                ((e99.br) this.CK).invoke();
                djVar.invoke();
                return b2Var;
            case 2:
                p51.q qVar2 = (p51.q) obj;
                p70.b2 b2Var2 = (p70.b2) this.CK;
                p70.b7 b7Var = (p70.b7) this.CH;
                d89.lg lgVar = (d89.lg) this.CJ;
                l09.cf cfVar2 = (l09.cf) qVar2.CF;
                Boolean bool = (Boolean) qVar2.CG;
                boolean zBooleanValue2 = bool.booleanValue();
                boolean zBooleanValue3 = ((Boolean) qVar2.CH).booleanValue();
                p70.b7 b7Var2 = (p70.b7) this.CG;
                boolean z13 = false;
                if (p70.q.H(b7Var2.CF, Boolean.FALSE) && zBooleanValue2) {
                    z13 = true;
                }
                if (d73.l.BW(cfVar2)) {
                    z = true;
                } else {
                    z = false;
                    if (cfVar2 == l09.cf.K3 && (cfVar = (l09.cf) b7Var.CF) != null && d73.l.BW(cfVar)) {
                        z = true;
                    }
                }
                Object obj3 = b7Var.CF;
                if (cfVar2 != obj3) {
                    l09.cf cfVar3 = (l09.cf) obj3;
                    boolean z14 = ((d92.br) lgVar).BR() != null;
                    l09.cf cfVar4 = l09.cf.K7;
                    int iOrdinal = cfVar2.ordinal();
                    if (iOrdinal == 1) {
                        hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14281c);
                    } else if (iOrdinal == 2 || iOrdinal == 3) {
                        hVar = null;
                    } else if (iOrdinal == 4 || iOrdinal == 5) {
                        if (cfVar3 == null || !d73.l.BM(cfVar3)) {
                            hVar = null;
                        } else {
                            l09.cf cfVar5 = l09.cf.CL;
                            int i = R.string._0_resource_name_obfuscated_res_0x7f1428be;
                            if (cfVar2 == cfVar5) {
                                i = R.string._0_resource_name_obfuscated_res_0x7f14281d;
                            }
                            hVar = new g35.h(i);
                        }
                    } else if (iOrdinal != 11) {
                        switch (iOrdinal) {
                            case 13:
                                if (!z14 && cfVar3 != null) {
                                    switch (cfVar3.ordinal()) {
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 13:
                                        case 14:
                                        case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                                        case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                                        case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                                        case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                                            if (cfVar3 != cfVar4) {
                                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142823);
                                                break;
                                            }
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        default:
                                            hVar = null;
                                            break;
                                    }
                                } else {
                                    hVar = null;
                                    break;
                                }
                                break;
                            case 14:
                                if (cfVar3 == null || d73.l.BW(cfVar3)) {
                                    hVar = null;
                                } else {
                                    hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142885);
                                }
                                break;
                            default:
                                hVar = null;
                                break;
                        }
                    } else if (cfVar3 == null || cfVar3 == cfVar4) {
                        hVar = null;
                    } else {
                        hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142822);
                    }
                } else {
                    hVar = null;
                }
                g35.h hVar2 = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142885);
                if (!z13 || !z) {
                    hVar2 = null;
                }
                g35.h hVar3 = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142886);
                if (!b2Var2.CF || zBooleanValue3 || ((d92.br) lgVar).CL() || d73.l.BM(cfVar2) || cfVar2 == l09.cf.K6) {
                    hVar3 = null;
                }
                List listC0 = p52.t.C0(new g35.h[]{hVar, hVar2, hVar3});
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) listC0;
                int size = arrayList2.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj4 = arrayList2.get(i24);
                    i24++;
                    if (((g35.h) obj4).B == R.string._0_resource_name_obfuscated_res_0x7f142885) {
                        d92.br brVar = (d92.br) lgVar;
                        if (!brVar.NR || brVar.CM()) {
                        }
                    }
                    arrayList.add(obj4);
                }
                b7Var.CF = cfVar2;
                b7Var2.CF = bool;
                if (zBooleanValue3) {
                    z8 = true;
                } else {
                    z8 = false;
                    if (b2Var2.CF && zBooleanValue2 && !((d92.br) lgVar).CM() && !d73.l.BM(cfVar2)) {
                        z8 = true;
                    }
                }
                b2Var2.CF = z8;
                Object objEmit = ((p93.q) this.CL).emit(new p51.k(cfVar2, arrayList), fVar);
                return objEmit != p59.b.CF ? p51.b2.B : objEmit;
            case 3:
                k32.d5 d5Var = (k32.d5) obj;
                return J(d5Var != null ? d5Var.B : null, new d64.fd(this, fVar, (byte) 28));
            case 4:
                return D((dp5) obj, new e39.bc_(this, fVar, (byte) 2));
            case 5:
                p51.q qVar3 = (p51.q) obj;
                p51.b2 b2Var3 = p51.b2.B;
                Set set = (Set) this.CJ;
                e64.b2 b2Var4 = (e64.b2) qVar3.CF;
                int iIntValue = ((Number) qVar3.CG).intValue();
                int iIntValue2 = ((Number) qVar3.CH).intValue();
                p70.b5 b5Var = (p70.b5) this.CG;
                boolean z15 = iIntValue > b5Var.CF;
                b5Var.CF = iIntValue;
                p70.b5 b5Var2 = (p70.b5) this.CH;
                boolean z16 = iIntValue2 > b5Var2.CF;
                b5Var2.CF = iIntValue2;
                String str2 = null;
                if (b2Var4 != null && (list = b2Var4.B) != null && (fmVar = (k32.fm) p52.b2.CF(list)) != null) {
                    str2 = fmVar.B;
                }
                boolean z17 = false;
                if (str2 != null && !set.contains(new k32.fm(str2)) && (!set.isEmpty() || b2Var4.C)) {
                    z17 = true;
                }
                if (b2Var4 != null) {
                    p52.b7.BB(set, b2Var4.B);
                }
                if (z15 || z17) {
                    ((p70.b2) this.CK).CF = true;
                }
                if (z15 || z17 || z16) {
                    ((p92.k) this.CL).G(b2Var3);
                }
                return b2Var3;
            case 6:
                i29.g gVar = (i29.g) obj;
                p51.b2 b2Var5 = p51.b2.B;
                p69.b bVar = (p69.b) this.CL;
                if (bVar != null) {
                    bVar.invoke();
                }
                String strD = gVar.D();
                String str3 = gVar.C;
                e68.j jVar = (e68.j) this.CG;
                if (jVar != null) {
                    try {
                        jVar.B(str3, strD);
                        break;
                    } catch (Throwable unused) {
                    }
                }
                d79.bs bsVar = (d79.bs) this.CH;
                i22.n nVar = (i22.n) this.CJ;
                int i39 = e66.b.H;
                try {
                    e68.g gVarCJ = bsVar.CJ(str3, strD);
                    if (gVarCJ instanceof e68.f) {
                        return b2Var5;
                    }
                    if (gVarCJ instanceof e68.c) {
                        throw new ServerSentEventError(((e68.c) gVarCJ).B, true);
                    }
                    Object objN = ((p92.z) ((p92.b0) this.CK)).CK.N(((e68.d) gVarCJ).B, fVar);
                    return objN == p59.b.CF ? objN : b2Var5;
                } catch (Exception e) {
                    p6.f.CF(e, nVar.L, new e38.bx(nVar, (byte) 29));
                    throw new ServerSentEventException(e);
                }
            case 7:
                b02 b02Var = (b02) obj;
                String str4 = (String) this.CK;
                ts tsVar = ((xf) this.CG).KK.B0;
                b06 b06Var = (b06) ((bq9) this.CH);
                if (b06Var.D() != null || !p70.q.H(tsVar.T(), b02Var.B)) {
                    b06Var.N();
                } else if (((bm2) this.CJ).C.B71.D(str4, null)) {
                    b06Var.N();
                    tsVar.BM(b02Var.B);
                    ((k61.cc) this.CL).B6(str4);
                }
                return p51.b2.B;
            case 8:
                f39.z zVar = (f39.z) this.CG;
                f39.bs bsVar2 = zVar.V;
                boolean z18 = false;
                if (((Boolean) ((p51.k) obj).CG).booleanValue() && !zVar.R()) {
                    z18 = true;
                }
                if (z18) {
                    g74.b1 b1Var = (g74.b1) this.CH;
                    f39.bs bsVar3 = zVar.P;
                    f04.bl blVar = zVar.B;
                    String strP = zVar.P();
                    if (strP != null) {
                        if (bsVar3.L()) {
                            String strJ = bsVar3.J();
                            if (!(strJ != null ? strJ.equals(strP) : false)) {
                                k32.bp bpVar = (k32.bp) blVar.H().getValue();
                                String str5 = bpVar != null ? bpVar.B : null;
                                zEquals = str5 != null ? str5.equals(strP) : false;
                                z10 = false;
                                if (zEquals && !blVar.C()) {
                                    z10 = true;
                                }
                                if (bsVar2.G() == null && zVar.M() && z10 && !blVar.J(strP, b1Var, false) && (bxVarT = zVar.T(f44.r3.CF)) != null) {
                                    bsVar2.K(b1Var, bxVarT, true);
                                }
                            }
                        } else {
                            k32.bp bpVar2 = (k32.bp) blVar.H().getValue();
                            if (bpVar2 != null) {
                            }
                            if (str5 != null) {
                            }
                            z10 = false;
                            if (zEquals) {
                                z10 = true;
                            }
                            if (bsVar2.G() == null) {
                                bsVar2.K(b1Var, bxVarT, true);
                            }
                        }
                    }
                }
                if (!z18 || ((z9.x) this.CJ).C().B(z9.w.CK)) {
                    ((p69.b) this.CK).invoke();
                } else {
                    bsVar2.R(((Boolean) ((p69.b) this.CL).invoke()).booleanValue());
                }
                return p51.b2.B;
            case 9:
                e6.s sVar = (e6.s) obj;
                e6.b8 b8Var = (e6.b8) this.CK;
                p70.b2 b2Var6 = (p70.b2) this.CJ;
                p70.b7 b7Var3 = (p70.b7) this.CH;
                p51.b2 b2Var7 = p51.b2.B;
                h9.c6 c6Var = (h9.c6) this.CG;
                c26.b5 b5Var3 = h50.bw.B;
                h50.cx cxVar = (h50.cx) c6Var.getValue();
                List listM = sVar.M();
                int size2 = listM.size();
                int i100 = 0;
                while (true) {
                    obj2 = null;
                    if (i100 < size2) {
                        obj2 = listM.get(i100);
                        if (!p70.q.H(((e6.n) obj2).getKey(), cxVar.J)) {
                            i100++;
                        }
                    }
                }
                e6.n nVar2 = (e6.n) obj2;
                if (nVar2 != null) {
                    int index = nVar2.getIndex();
                    Integer num = cxVar.C;
                    if (num != null && index == num.intValue()) {
                        z11 = false;
                        if (nVar2 != null && nVar2.getOffset() >= sVar.T() && nVar2.getOffset() + nVar2.C() <= sVar.J()) {
                            z11 = true;
                        }
                        if (cxVar.B((h50.cx) b7Var3.CF) && b2Var6.CF && !z11 && !b8Var.M.G()) {
                            p90.b9.BF((p90.b8) this.CL, null, 0, new f19.kv(b, b8Var, c6Var), 3);
                        }
                        b7Var3.CF = cxVar;
                        b2Var6.CF = z11;
                    }
                } else {
                    z11 = false;
                    if (nVar2 != null) {
                        z11 = true;
                    }
                    if (cxVar.B((h50.cx) b7Var3.CF)) {
                        p90.b9.BF((p90.b8) this.CL, null, 0, new f19.kv(b, b8Var, c6Var), 3);
                    }
                    b7Var3.CF = cxVar;
                    b2Var6.CF = z11;
                }
                return b2Var7;
            case 10:
                h77.c cVar = new h77.c((k84.cs) this.CG, (byte) 1);
                e81.d7 d7Var = new e81.d7((k84.h6) this.CH, (i17.p) this.CJ, (g37.j) this.CK, (g12.j) this.CL);
                List list2 = h78.t.B;
                Object objF = h78.t.F(cVar, d7Var, new h35.c7(fVar, (byte) 1));
                return objF != p59.b.CF ? p51.b2.B : objF;
            case 11:
                return H(obj, new j10.l7(this, fVar, (byte) 3));
            case 12:
                return F((j76.q) obj, new j49.g6(this, fVar, (byte) 14));
            case 13:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                k61.h hVar4 = (k61.h) this.CK;
                p51.b2 b2Var8 = p51.b2.B;
                j78.m3 m3Var = (j78.m3) this.CH;
                h9.cj cjVar = m3Var.Q2;
                if (!zBooleanValue4 && ((Boolean) cjVar.getValue()).booleanValue()) {
                    cjVar.setValue(Boolean.FALSE);
                    String str6 = ((String[]) this.CJ)[0];
                    if (str6 != null && hVar4.BD() && m3Var.RP()) {
                        h9.c6 c6Var2 = (h9.c6) this.CG;
                        Set set2 = c98.B;
                        if (((m4.dt) c6Var2.getValue()).C() && !((Boolean) ((p69.b) ((h9.c6) this.CL).getValue()).invoke()).booleanValue()) {
                            hVar4.B6(str6);
                        }
                    }
                }
                return b2Var8;
            case 14:
                p51.b2 b2Var9 = p51.b2.B;
                p70.b2 b2Var10 = (p70.b2) this.CK;
                p70.b5 b5Var4 = (p70.b5) this.CJ;
                d5.dl dlVar = (d5.dl) this.CH;
                n4.bn bnVar = (n4.bn) ((p69.b) ((h9.c6) this.CG).getValue()).invoke();
                if (bnVar != null) {
                    long j = ((g3.w) this.CL).G().CJ;
                    int i101 = n4.br.D;
                    int i102 = (int) (j & 4294967295L);
                    int length = bnVar.B.B.CG.length();
                    if (i102 > length) {
                        i102 = length;
                    }
                    o6.n nVarB0 = o6.p.B0(bnVar.D(i102));
                    int i103 = nVarB0.C;
                    int i104 = nVarB0.F;
                    h9.cf cfVar6 = dlVar.B;
                    h9.cf cfVar7 = dlVar.C;
                    int iN = cfVar6.N();
                    int iN2 = cfVar7.N() + iN;
                    boolean z19 = iN == dlVar.H.N();
                    int i105 = b5Var4.CF;
                    if (iN != i105 && (!z19 || iN >= i105)) {
                        if (i104 > iN) {
                            z12 = true;
                            if (i103 >= iN2 && !z19) {
                                z12 = false;
                            }
                        } else {
                            z12 = false;
                        }
                        b2Var10.CF = z12;
                    }
                    if (b2Var10.CF && !dlVar.K.G() && nVarB0.D() <= cfVar7.N()) {
                        dlVar.Q(i104 > iN2 ? i104 - iN2 : Math.min(i103 - iN, 0));
                    }
                    b5Var4.CF = dlVar.B.N();
                }
                return b2Var9;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                if (!((l19.mt) this.CG).CM && ((l19.j9) this.CH).HG(true) == l19.jg.K7) {
                    l19.mt mtVar = (l19.mt) this.CG;
                    l19.cv cvVar = (l19.cv) this.CJ;
                    p70.b7 b7Var4 = (p70.b7) this.CK;
                    p90.b8 b8Var2 = (p90.b8) this.CL;
                    l19.j9 j9Var = (l19.j9) this.CH;
                    l19.mt.CF(mtVar, cvVar, b7Var4, b8Var2, j9Var, j9Var.HG(true));
                }
                return p51.b2.B;
            default:
                long jLongValue = ((Number) obj).longValue();
                if (((l23.b0) this.CG).J || ((p90.c7) this.CH).S() || jLongValue < ((l23.b5) this.CJ).J) {
                    if (!((l23.b0) this.CG).J && !((p90.c7) this.CH).S()) {
                        return p51.b2.B;
                    }
                    m00.d.J("flush watch done");
                    return null;
                }
                ((l23.b0) this.CG).F = true;
                ((l22.x) this.CK).G(new SocketGivenUp("flush stalled"));
                ((p90.c7) ((p70.b7) this.CL).CF).J(null);
                m00.d.J("flush stalled");
                return null;
        }
    }

    public rd(e58.d3 d3Var, p69.b bVar, p69.b bVar2, e58.b6 b6Var, d98.mm mmVar) {
        this.CF = (byte) 4;
        this.CG = d3Var;
        this.CL = bVar;
        this.CH = bVar2;
        this.CJ = b6Var;
        this.CK = mmVar;
    }

    public rd(p69.b bVar, e68.j jVar, e66.b bVar2, d79.bs bsVar, i22.n nVar, p92.b0 b0Var) {
        this.CF = (byte) 6;
        this.CL = bVar;
        this.CG = jVar;
        this.CH = bsVar;
        this.CJ = nVar;
        this.CK = b0Var;
    }

    public /* synthetic */ rd(Object obj, Serializable serializable, Object obj2, h9.c6 c6Var, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = serializable;
        this.CK = obj2;
        this.CG = c6Var;
        this.CL = obj3;
    }

    public /* synthetic */ rd(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
    }

    public /* synthetic */ rd(p70.b7 b7Var, Object obj, Object obj2, Object obj3, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CH = b7Var;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CG = c6Var;
    }
}
