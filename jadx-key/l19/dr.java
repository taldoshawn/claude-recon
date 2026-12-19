package l19;

import com.anthropic.voice.VoiceError;
import com.anthropic.voice.internal.support.SilentException;
import d54.bp5;
import f33.cf1;
import j77.f5;
import j84.c40;
import j84.c79;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import l09.ks;
import l19.b45;
import l19.l2;
import l19.l3;
import l19.rm;
import p52.v;

/* JADX INFO: loaded from: classes6.dex */
public abstract class dr {
    public static final long B;
    public static final long C;
    public static final long D;
    public static final LinkedHashSet F;
    public static final long G;
    public static final long H;
    public static final Map J;
    public static final long K;
    public static final long L;
    public static final long M;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(5, mVar);
        p80.m mVar2 = p80.m.MILLISECONDS;
        C = p80.l.W(50, mVar2);
        D = p80.l.W(15, mVar);
        cq.C1.getClass();
        F = p52.bs.B9(cq.C5, 1009);
        G = p80.l.W(8, mVar);
        H = p80.l.W(5, mVar);
        J = p52.bk.BC(new p51.k("credential_revoked", l09.q.F), new p51.k("credential_expired", l09.q.D));
        K = p80.l.W(10, mVar);
        L = p80.l.W(250, mVar2);
        M = p80.l.W(9, mVar);
    }

    public static final p69.b B(p69.b bVar, dg dgVar) {
        return bVar == null ? new l13.k(0, new dd(), null, "", "1789c18d42aa", 0, (byte) 29) : new l17.b5(dgVar, p51.j.D(new k56.cj(bVar, (byte) 7)), (byte) 16);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public static final j84.b52 D(q5 q5Var, Set set, boolean z, List list, lb lbVar, com.anthropic.voice.internal.conversation.f fVar, d dVar, p69.j jVar, p69.b bVar, boolean z8) {
        boolean z10;
        Object objC;
        if (q5Var != null) {
            objC = mz.B(set, !q5Var.D.isEmpty(), jVar != null, z8);
        } else {
            boolean z11 = true;
            if (list.isEmpty()) {
                lbVar.getClass();
                z11 = false;
            }
            fVar.getClass();
            boolean z12 = dVar instanceof c;
            boolean z13 = lbVar.V != null;
            if (lbVar.W) {
                z10 = jVar != null;
            }
            objC = mz.C(set, z, z11, z8, z12, z13, z10, lbVar.B2 != null);
        }
        return new j84.b52((Object) bVar, objC, (byte) 15);
    }

    public static final p90.b4 F(dj djVar) {
        return djVar.C.FJ(8, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final l13.l G(l11.f fVar, p90.b8 b8Var, ct ctVar, qk qkVar, q5 q5Var, String str, boolean z, String str2, l09.h3 h3Var, l33.x xVar, l28.n nVar, lb lbVar, com.anthropic.voice.internal.conversation.f fVar2, vd vdVar, mw mwVar, d dVar, b45 b45Var, xd xdVar, dj djVar, int i, k87.bj bjVar, gq gqVar, v1 v1Var, b52 b52Var, p6 p6Var, boolean z8, p93.d1 d1Var, fd fdVar, l09.cx cxVar, tl tlVar, l28.d dVar2, gj gjVar, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, AtomicReference atomicReference4, p93.d1 d1Var2, p93.d1 d1Var3, l6 l6Var, nd ndVar, j85.gx gxVar, sf sfVar, w2 w2Var, tv tvVar, p69.b bVar, AtomicReference atomicReference5, n5 n5Var, AtomicReference atomicReference6, AtomicReference atomicReference7, c42.w wVar, l14.g gVar, boolean z10, i94.c4 c4Var, AtomicBoolean atomicBoolean, l9 l9Var, p93.p pVar, l09.jg jgVar) {
        String string;
        f33.nb nbVar;
        p70.b7 b7Var = new p70.b7();
        b7Var.CF = p52.bb.CF;
        p70.b7 b7Var2 = new p70.b7();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean4 = new AtomicBoolean(false);
        p93.d1 d1VarD = p93.v.D(Boolean.FALSE);
        rp rpVar = new rp(l20.b5.B(), new tp(((l11.k) fVar).W, b8Var));
        p93.d1 d1Var4 = ctVar.CP;
        q14.w wVarB = l20.b5.B();
        AtomicReference atomicReference8 = new AtomicReference(null);
        int i24 = 0;
        ctVar.H2(new dg(0, qkVar, null, "", "40040c41be4a", i24, (byte) 14));
        if (q5Var != null) {
            p79.v vVar = q6.B;
            string = d54.ss.N("ws/voice/webrtc/organizations/", str, "/agent_chat");
        } else {
            StringBuilder sbP = d2.fn.P("ws/voice/", z ? "webrtc/" : "", "organizations/", str, "/chat_conversations/");
            sbP.append(str2);
            string = sbP.toString();
        }
        l11.k kVar = (l11.k) fVar;
        l11.b0 b0Var = new l11.b0(kVar.F, new l11.j(kVar, l09.lj.CF, string, new l04.fl((byte) 21)));
        p80.j jVar = new p80.j(h3Var.B);
        long j = C;
        final long j30 = ((p80.j) d37.b5.B8(jVar, j)).CF;
        Float fValueOf = Float.valueOf(0.25f);
        if (Math.abs(0.25f) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        final double dJ = fValueOf != null ? p76.v.J(fValueOf.floatValue(), 0.0f, 1.0f) : 0.0f;
        p96.f fVar3 = kVar.B0;
        p90.b4 b4VarC = kVar.V.C();
        l17.bg bgVar = new l17.bg(wVarB, (byte) 9);
        k56.f7 f7Var = new k56.f7(h3Var, (byte) 13);
        l04.fl flVar = new l04.fl((byte) 23);
        l04.fl flVar2 = new l04.fl((byte) 24);
        p69.g gVar2 = lbVar.BL;
        k07.fk fkVar = lbVar.H;
        byte b = 1;
        l33.l lVarD = l33.b0.D(xVar, b0Var, fVar3, b4VarC, nVar, G, bgVar, f7Var, flVar, flVar2, gVar2 != null, new d3(ctVar, d1Var, (byte) 1), new p69.b() { // from class: l19.db
            @Override // p69.b
            public final Object invoke() {
                double D2 = p74.f.CG.D() * dJ;
                long j60 = j30;
                return new p80.j(p80.j.B2(j60, p80.j.B3(j60, D2)));
            }
        }, K);
        bb bbVar = null;
        if (fkVar != null) {
            dg dgVar = fdVar.F;
            if (dgVar == null && !((l10.g) fkVar.CF).H) {
                p99.d.Q("A fault in the Voice SDK: a call with beats has legs that cannot list.");
                return null;
            }
            bbVar = new bb(fkVar, kVar.B0, djVar, dgVar, xdVar, cxVar.Z, new d3(ctVar, d1Var, (byte) 2), new dm(d1Var, xdVar, (byte) 0));
        }
        vc vcVar = new vc(vdVar, lVarD, objArr2 == true ? 1 : 0);
        fVar2.getClass();
        k57.b bVar2 = new k57.b(fVar2, vcVar, objArr == true ? 1 : 0, (byte) 14);
        dp dpVar = new dp(d1Var, xdVar);
        qkVar.getClass();
        pq pqVar = new pq(new j83.s6(bVar2, qkVar, wVarB, dpVar), wVarB, new d7(d1Var4, (byte) 1), new c40(2, fVar2, null, "", "79e456fa5521", 0, (byte) 23), new d54.j6(d1VarD, d1Var, xdVar), new k88.c(1, rpVar, 0 == true ? 1 : 0, "", "d2bf5256195a", 0, (byte) 19), new d79.w(d1Var, xdVar), new cx(atomicReference8, b));
        String str3 = kVar.J;
        LinkedHashSet linkedHashSetB8 = p52.bs.B8(lbVar.P, p52.bc_.CF);
        String str4 = lbVar.T;
        p51.k kVar2 = null;
        if (fkVar != null && (nbVar = ((l10.g) fkVar.CF).D) != null) {
            kVar2 = new p51.k(Long.valueOf(nbVar.C), nbVar.B);
        }
        j20.bs bsVar = new j20.bs(pqVar, str3, wVarB, str, nVar, new d5(cxVar, (byte) 6), mwVar, new d72.d1(b7Var, (byte) 11), new k73.j((Object) nVar, (Object) tlVar, (Object) b7Var2, (byte) 28), dVar, linkedHashSetB8, str4, new k73.j((Object) tlVar, (Object) d1Var, (Object) xdVar, (byte) 29), new d44.h(lbVar, mwVar, dVar2, gjVar, xdVar, xVar, fVar, atomicReference, atomicReference8, atomicReference2), new b6(bbVar, b), kVar2, b45Var);
        dg dgVar2 = new dg(0, xdVar, null, "", "359d82f2cdb1", i24, (byte) 15);
        dg dgVar3 = new dg(0, qkVar, null, "", "b9d326a2e08e", 0, (byte) 16);
        j88.bk bkVar = new j88.bk(xdVar, xd.class, "aLegHasBeenUp", "getALegHasBeenUp()Z", 0, (byte) 24);
        j88.bk bkVar2 = new j88.bk(xdVar, xd.class, "isHeld", "isHeld()Z", 0, (byte) 25);
        long j60 = h3Var.D;
        dg dgVar4 = new dg(0, nVar, 0 == true ? 1 : 0, "", "810863afe03f", 0, (byte) 17);
        Double dValueOf = Double.valueOf(2.0d);
        if (Math.abs(2.0d) > Double.MAX_VALUE) {
            dValueOf = null;
        }
        double d = 1.0d;
        if (dValueOf != null) {
            double dDoubleValue = dValueOf.doubleValue();
            if (dDoubleValue >= 1.0d) {
                d = dDoubleValue;
            }
        }
        byte b44 = 10;
        cq cqVar = new cq(new dn(d1Var, ctVar, lbVar, b7Var2, gjVar, atomicReference8, atomicReference3, atomicReference4, tlVar, b8Var, djVar, fVar, d1Var2, d1Var3, b7Var, d1Var4, l6Var, xdVar, qkVar, xVar, ndVar, b0Var, bsVar, fVar2, gxVar, sfVar, w2Var, tvVar, bVar, atomicReference5, null), new d54.q6(n5Var, p6Var, atomicReference6, lbVar, atomicReference7, ndVar, wVar, str2, cxVar, gVar, b52Var, gqVar, v1Var, atomicBoolean4, z10, q5Var), djVar, bkVar2, new d5(mwVar, (byte) 7), new l17.b5(h3Var, bjVar, (byte) 13), new l17.b5(c4Var, d1Var, (byte) 14), new d8(h3Var, (byte) 1), new d8(h3Var, (byte) 2), F, new f84.cf(atomicBoolean, d1Var4, atomicReference8, rpVar, atomicBoolean3, w2Var, sfVar, l6Var, xdVar, l9Var, atomicBoolean2, d1VarD, cxVar, bVar, atomicReference3, d1Var, (byte) 2), i, j30, d, ((p80.j) d37.b5.B8(new p80.j(h3Var.C), j)).CF, dJ, bjVar, new l13.bw(pVar, bjVar, (byte) 2), j60, dgVar4, bkVar, new l04.fl((byte) 22), dgVar2, dgVar3, new d1(lbVar, b44), new l17.bg(fdVar, b44));
        atomicReference8.set(cqVar);
        z4 z4Var = lbVar.B6;
        jd jdVar = new jd(gqVar, v1Var, gqVar, cqVar, b52Var, p6Var, z4Var != null ? z4Var.C : new z5());
        l17.b5 b5Var = new l17.b5(jgVar, jdVar, (byte) 15);
        return new l13.l(cqVar, jdVar, z8 ? new l8(cqVar, b5Var) : new l7(cqVar, b5Var), (byte) 5);
    }

    public static final void H(p93.d1 d1Var, p93.d1 d1Var2, xd xdVar, l20.bd bdVar) {
        String str;
        q14.n nVar;
        l20.bf bfVar;
        l20.c4 c4Var = bdVar.B;
        if (c4Var == null || (c4Var instanceof l20.c2)) {
            l20.c2 c2Var = c4Var instanceof l20.c2 ? (l20.c2) c4Var : null;
            if (c2Var == null || (str = c2Var.B) == null) {
                str = "server_error_unknown";
            }
            p80.j jVarB38 = c2Var != null ? c2Var.B38() : null;
            Boolean bool = c2Var != null ? c2Var.F : null;
            String str2 = c2Var != null ? c2Var.G : null;
            VoiceError voiceErrorD = null;
            voiceErrorD = null;
            if (c2Var == null && (bfVar = bdVar.C) != null) {
                String str3 = bfVar.B;
                l20.bf.b bVar = bfVar.C;
                voiceErrorD = l11.b2.D(str3, bVar != null ? bVar.B : null);
            }
            J(d1Var2, xdVar, new j34.b1(c2Var, str.equals("auth_error") ? f0.CH : f1.C(str, c2Var != null ? c2Var.C : null), str, voiceErrorD, jVarB38, bool, str2));
            if (c2Var == null || (nVar = c2Var.D) == null || nVar.equals(q14.b1.INSTANCE) || c2Var.B38() != null || !d1Var.P(Boolean.FALSE, Boolean.TRUE)) {
                return;
            }
            SilentException.C(new SilentException("A fatal error's retry_after_ms was not a whole number of milliseconds, 0 or more, so it was ignored"), 2, 2);
        }
    }

    public static final void J(p93.d1 d1Var, xd xdVar, p69.g gVar) {
        Object value;
        Object b05Var;
        do {
            value = d1Var.getValue();
        } while (!d1Var.P(value, gVar.invoke(value)));
        xdVar.B.H3();
        AtomicReference atomicReference = (AtomicReference) xdVar.K.CF;
        loop1: while (true) {
            Object obj = atomicReference.get();
            b05Var = (b06) obj;
            if (b05Var instanceof b05) {
                b05Var = new b05(true);
            }
            do {
                if (atomicReference.compareAndSet(obj, b05Var)) {
                    break loop1;
                }
            } while (atomicReference.get() == obj);
        }
        if (b05Var instanceof b04) {
            ((b04) b05Var).CF.invoke();
        }
    }

    public static final z6 K(b52 b52Var, gq gqVar, v1 v1Var) {
        b51 b51Var = b52Var.CJ;
        String strH5 = gqVar.H5();
        String strH2 = gqVar.H2();
        b50 b50Var = b51Var.B;
        if (b50Var != null) {
            strH5 = b50Var.B;
        } else if (strH5 == null) {
            strH5 = null;
        } else if (p79.x.D1(strH5)) {
            strH5 = "buttery";
        }
        String str = b51Var.C;
        if (str != null) {
            strH2 = str;
        }
        vg vgVar = new vg(strH5, strH2);
        Float f = b52Var.CK;
        return new z6(vgVar, f != null ? f.floatValue() : v1Var.B().CF, gqVar.H3() ? 2 : 1);
    }

    public static final void L(p90.b8 b8Var, l28.d dVar) {
        p90.b9.B5(b8Var.CG()).BM(new l17.bg(dVar, (byte) 7));
        p90.b9.BF(dVar.C, dVar.D.C(), 0, new j81.nv(dVar), 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f4, code lost:
    
        if (p90.b9.BX(r5, r4, r72) != r11) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0133, code lost:
    
        if (p90.b9.BX(r5, r4, r72) == r11) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object M(l11.k r44, l09.cx r45, java.lang.String r46, java.lang.String r47, p96.f r48, f80.m r49, l19.w2 r50, l19.b28 r51, l19.tv r52, l19.ct r53, l19.lh r54, l19.m3 r55, com.anthropic.voice.internal.conversation.f r56, l19.qk r57, l19.b3 r58, c42.w r59, l13.l r60, l19.k8 r61, boolean r62, l19.lg r63, java.util.Set r64, java.util.List r65, java.util.List r66, d37.hg r67, p69.j r68, l19.n5 r69, l19.lb r70, java.util.Set r71, i88.cf r72) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.dr.M(l11.k, l09.cx, java.lang.String, java.lang.String, p96.f, f80.m, l19.w2, l19.b28, l19.tv, l19.ct, l19.lh, l19.m3, com.anthropic.voice.internal.conversation.f, l19.qk, l19.b3, c42.w, l13.l, l19.k8, boolean, l19.lg, java.util.Set, java.util.List, java.util.List, d37.hg, p69.j, l19.n5, l19.lb, java.util.Set, i88.cf):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    public static Object N(tl tlVar, cq cqVar, d3 d3Var, l17.b5 b5Var, f67.x xVar) {
        long jB2;
        int i;
        tj tjVar;
        tj tjVar2;
        p51.b2 b2Var = p51.b2.B;
        Object obj = xVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        p69.b bVar2 = d3Var;
        p69.b bVar3 = b5Var;
        if (xVar.CH) {
            p69.b bVar4 = (p69.b) xVar.CM;
            p69.b bVar5 = (p69.b) xVar.CL;
            cqVar = (cq) xVar.CK;
            tlVar = (tl) xVar.CJ;
            bVar2 = bVar5;
            bVar3 = bVar4;
        }
        do {
            p80.j jVar = (p80.j) bVar3.invoke();
            int i24 = 1;
            if (jVar == null) {
                jB2 = L;
            } else {
                if (!cqVar.G() || (tjVar = tlVar.D) == null || tjVar.B != 1 || ((tjVar2 = tlVar.D) != null && tjVar2.K)) {
                    jVar = null;
                }
                if (jVar != null) {
                    jB2 = p80.j.B2(jVar.CF, tlVar.B.C);
                } else {
                    jB2 = L;
                }
            }
            if (!p80.j.B0(jB2)) {
                if (!((Boolean) bVar2.invoke()).booleanValue() || ((i = cqVar.BJ) != 0 && i <= cqVar.BK)) {
                    return b2Var;
                }
                boolean zCompareAndSet = tlVar.K.compareAndSet(false, true);
                if (zCompareAndSet) {
                    tlVar.C(5);
                }
                if (zCompareAndSet) {
                    l28.bf bfVar = l28.bc_.B;
                    l28.bc_.B("Voice call: the audio engine is still starting, so the early dial is replaced by one with no media offer", new l28.bd[0], "Log");
                    k88.c cVar = new k88.c(1, tlVar, null, "", "66a48eebc233", i24, (byte) 21);
                    int i39 = cqVar.BJ;
                    if (i39 == 0) {
                        return b2Var;
                    }
                    cqVar.BK = i39;
                    cqVar.X.G(new cd(l20.g1.CH, cVar));
                }
                return b2Var;
            }
            xVar.CJ = tlVar;
            xVar.CK = cqVar;
            xVar.CL = bVar2;
            xVar.CM = bVar3;
            xVar.CH = true;
        } while (p90.b9.W(jB2, xVar) != bVar);
        return bVar;
    }

    public static final ql P(l20.bd bdVar) {
        l20.c4 c4Var = bdVar.B;
        l20.c2 c2Var = c4Var instanceof l20.c2 ? (l20.c2) c4Var : null;
        if (c2Var == null) {
            return null;
        }
        if (!p70.q.H(c2Var.B, "media_unavailable")) {
            c2Var = null;
        }
        if (c2Var == null) {
            return null;
        }
        String str = c2Var.C;
        if (p79.x.D1(str)) {
            str = null;
        }
        return new ql(str, 4);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x046d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0532  */
    /* JADX WARN: Code duplicated, block: B:180:0x0593  */
    /* JADX WARN: Code duplicated, block: B:225:0x0706  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12, types: [l19.n6] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v5, types: [int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object, l19.n6] */
    public static final cv C(l11.f fVar, l09.cx cxVar, String str, String str2, p90.b8 b8Var, f80.m mVar, w2 w2Var, b28 b28Var, tv tvVar, ct ctVar, p69.g gVar, p69.g gVar2, com.anthropic.voice.internal.conversation.f fVar2, qk qkVar, b3 b3Var, c42.w wVar, l13.l lVar, k8 k8Var, boolean z, p69.b bVar, Set set, List list, List list2, p69.j jVar, p69.j jVar2, n5 n5Var, ArrayList arrayList, final lb lbVar, Set set2, AtomicReference atomicReference, p90.c8 c8Var) throws VoiceError.Unsupported, VoiceError.MediaUnavailable {
        Object next;
        l09.cs csVar;
        p69.b czVar;
        tl tlVar;
        l09.h3 h3Var;
        Object next2;
        Object next3;
        b52 b52Var;
        nd ndVar;
        Boolean bool;
        l13.l lVarG;
        b85 b85Var;
        boolean zBooleanValue;
        boolean z8;
        j84.b52 b52VarD;
        boolean z10;
        boolean z11;
        xq xqVar;
        p69.b l6Var;
        p69.b l6Var2;
        p69.g r4Var;
        z3 bVar2;
        long j;
        long j30;
        float fJ;
        l29.c qVar;
        p90.b8 b8VarB1;
        l09.g0 g0Var;
        b87 b87VarB;
        l09.cs csVar2 = l09.cs.CK;
        p80.m mVar2 = p80.m.SECONDS;
        p80.m mVar3 = p80.m.MILLISECONDS;
        l09.cs csVar3 = l09.cs.CF;
        p93.p cgVar = p93.n.CF;
        dj djVar = new dj(fVar);
        byte b = 9;
        p51.p pVarD = p51.j.D(new l17.b5(fVar, cxVar, b));
        sf sfVar = (sf) mVar.CJ;
        fd fdVarB = mVar.B(fVar, cxVar, lbVar, pVarD, djVar, b8Var, w2Var, arrayList);
        l09.ln lnVar = (l09.ln) pVarD.getValue();
        l11.k kVar = (l11.k) fVar;
        l33.x xVarB = l24.b8.B(lnVar, kVar.B0, kVar.V, kVar.W);
        boolean z12 = fdVarB.B;
        gj gjVar = fdVarB.C;
        if (gjVar != null) {
            p51.p pVarD2 = p51.j.D(new k67.ck((Object) ctVar, (Object) fVar, (Object) cxVar, (Object) fVar2, (Object) gjVar, (byte) 6));
            ctVar.H2(new f41.gc(pVarD2, b));
            p90.b9.B5(b8Var.CG()).BM(new d55.lt(pVarD2, b));
        }
        q5 q5Var = lbVar.G;
        if (q5Var != null && !z12) {
            throw l11.r.C("A call to a hosted agent needs a transport with a media leg.");
        }
        byte b44 = 2;
        if (lbVar.B() == 2 && !z12) {
            throw l11.r.C("A call with CallBeats needs a transport with a media connection, such as WebRtcTransport.");
        }
        boolean z13 = q5Var == null;
        cxVar.getClass();
        p52.d dVar = new p52.d(v0.CJ, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (((v0) next).CF != 1.0f);
        v0 v0Var = (v0) next;
        if (v0Var == null) {
            v0Var = v0.CG;
        }
        gq gqVar = new gq(v0Var.name(), ((Boolean) bVar.invoke()).booleanValue(), cxVar.L == l09.hq.CG, cxVar.H, lbVar.B5);
        p76.f fVar3 = b87.JX;
        b87 b87VarB2 = b86.B(cxVar.V, cxVar.W, z12);
        l09.jb jbVar = lbVar.C8;
        b87 b87Var = null;
        byte b56 = 1;
        if (jbVar != null && (b87VarB = b86.B(((p80.j) c68.p.M(new p80.j(jbVar.B), M)).CF, cxVar.W, z12)) != null) {
            b87Var = new b87(b87VarB.B, b87VarB.C, true);
        }
        b45 b45Var = (b45) s8.B("TurnTuning.timing", rm.D, new p69.b() { // from class: com.anthropic.voice.internal.conversation.b
            @Override // p69.b
            public final Object invoke() {
                ks ksVar;
                l09.f fVar4 = lbVar.CR;
                ks ksVar2 = ks.CF;
                if (fVar4 == null || (ksVar = (ks) fVar4.get()) == null) {
                    ksVar = ksVar2;
                }
                l3 l3Var = l3.CF;
                rm rmVar = rm.D;
                if (ksVar == ksVar2) {
                    return rmVar;
                }
                b45 b45Var2 = (b45) l3Var.invoke();
                if (b45Var2 == null) {
                    f5.C5(new TheLibraryHasNoTurnTiming(), "voice: the media library was asked to time a call's turns, and is missing or cannot", 2, null, v.S("turn_timing_missing"), 40);
                    return rmVar;
                }
                AtomicReference atomicReference2 = l28.v.B;
                l28.v.C(2);
                return new l2(ksVar == ks.CH, b45Var2);
            }
        });
        if (z12) {
            try {
                l09.f fVar4 = lbVar.C2;
                if (fVar4 != null && (csVar = (l09.cs) fVar4.get()) != null) {
                    csVar3 = csVar;
                }
            } catch (Throwable th) {
                j77.f5.C5(th, "ConnectTuning.order threw", 2, null, null, 120);
            }
        }
        int iOrdinal = csVar3.ordinal();
        boolean z14 = false;
        if (iOrdinal != 0) {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                o80.k.X();
                return null;
            }
            z14 = true;
        }
        boolean z15 = cxVar.M;
        long j60 = ((p80.j) d37.b5.B8(new p80.j(cxVar.S), B)).CF;
        boolean z16 = lbVar.C7;
        Float f = lbVar.CF;
        l09.f fVar5 = lbVar.CM;
        long j68 = mx.B;
        if (fVar5 == null) {
            czVar = new d8.g(j68, (byte) 4);
        } else {
            czVar = new cz(fVar5, b44);
        }
        l09.f fVar6 = lbVar.CN;
        cz czVar2 = fVar6 != null ? new cz(fVar6, b56) : null;
        boolean z17 = false;
        if (kVar.K && lbVar.BS) {
            z17 = true;
        }
        mw mwVar = new mw(gqVar, z15, j60, z16, new l07.c(b87Var, lbVar, (byte) 13), f, czVar, czVar2, lbVar.CS, lbVar.CT, lbVar.CV, lbVar.C9, set2, new d1(lbVar, (byte) 7), new d5(b87VarB2, (byte) 5), new d1(lbVar, (byte) 4), z17, lbVar.C1, z, new d1(lbVar, (byte) 6), new d1(lbVar, (byte) 8), new d1(lbVar, (byte) 9), new d1(lbVar, (byte) 11), lbVar.BC != null, new d1(lbVar, (byte) 12), new d1(lbVar, (byte) 13), new d1(lbVar, (byte) 0), new d1(lbVar, (byte) 1), new l17.bg(cxVar, (byte) 5), new d1(lbVar, (byte) 2), new d1(lbVar, (byte) 3));
        v1 v1Var = new v1(gqVar);
        q14.w wVarB = l34.b.B();
        l28.n nVar = lbVar.D;
        l28.n nVar2 = nVar;
        if (nVar == null) {
            nVar2 = kVar.W;
        }
        int i = 0;
        dg dgVar = new dg(0, nVar2, null, "", "810863afe03f", i, (byte) 10);
        Long l = lbVar.F;
        if (lbVar.D == null) {
            l = null;
        }
        l6 l6Var3 = new l6(dgVar, l);
        if (z12 && lbVar.M == null && (lnVar instanceof l33.x)) {
            try {
                l09.f fVar7 = lbVar.C3;
                g0Var = null;
                if (fVar7 != null) {
                    g0Var = (l09.g0) fVar7.get();
                }
            } catch (Throwable th2) {
                j77.f5.C5(th2, "ConnectTuning.offerInTheUpgrade threw", 2, null, null, 120);
                g0Var = null;
            }
            if (g0Var != null) {
                tlVar = new tl(g0Var, new dg(0, nVar2, false ? 1 : 0, "", "810863afe03f", i, (byte) 19));
            } else {
                tlVar = null;
            }
        } else {
            tlVar = null;
        }
        long j90 = cxVar.T;
        l09.ln lnVar2 = cxVar.B8;
        if (lnVar2 == null) {
            lnVar2 = kVar.R;
        }
        l24.bj bjVar = lnVar2 instanceof l24.bj ? (l24.bj) lnVar2 : null;
        if (bjVar == null || (h3Var = bjVar.F()) == null) {
            h3Var = new l09.h3();
        }
        Object objInvoke = jVar2.invoke(kVar.B0, djVar);
        kVar.B(objInvoke);
        l28.d dVar2 = (l28.d) objInvoke;
        k87.bj bjVar2 = new k87.bj(dVar2, (byte) 28);
        final p93.p pVar = lbVar.BM;
        p93.p pVarB = cgVar;
        if (pVar != null) {
            final boolean z18 = false ? 1 : 0;
            pVarB = l24.z.B("CallHooks.mayWaitForTheNetwork threw", djVar, new p69.b() { // from class: l19.d2
                @Override // p69.b
                public final Object invoke() {
                    switch (z18) {
                        case 0:
                            return new p93.b3(pVar, new j34.l((byte) 2, 3, null), (byte) 1);
                        default:
                            return pVar;
                    }
                }
            });
        }
        final p93.p pVar2 = lbVar.BN;
        p93.p pVarB2 = cgVar;
        final byte b78 = 1;
        if (pVar2 != null) {
            pVarB2 = l24.z.B("CallHooks.workBesideTheCall threw, which counts as the work's end", djVar, new p69.b() { // from class: l19.d2
                @Override // p69.b
                public final Object invoke() {
                    switch (b78) {
                        case 0:
                            return new p93.b3(pVar2, new j34.l((byte) 2, 3, null), (byte) 1);
                        default:
                            return pVar2;
                    }
                }
            });
        }
        ArrayList arrayListCW = p52.b2.CW(new p76.n(4000, 4999, 1), 4008);
        l09.h3 h3Var2 = h3Var;
        Iterator it = h3Var2.H.iterator();
        do {
            next2 = null;
            if (!it.hasNext()) {
                break;
            }
            next2 = it.next();
        } while (arrayListCW.contains(Integer.valueOf(((Number) next2).intValue())));
        Integer num = (Integer) next2;
        if (num == null) {
            Iterator it2 = h3Var2.G.iterator();
            while (true) {
                next3 = null;
                if (!it2.hasNext()) {
                    break;
                }
                next3 = it2.next();
                int iIntValue = ((Number) next3).intValue();
                if (!arrayListCW.contains(Integer.valueOf(iIntValue)) && !F.contains(Integer.valueOf(iIntValue))) {
                    break;
                }
            }
            Integer num2 = (Integer) next3;
            if (num2 == null) {
                l28.n nVar3 = nVar2;
                fg fgVarB = fdVarB.B(nVar3, z, mwVar.V, new j88.bk(mwVar, mw.class, "playoutCatchUp", "getPlayoutCatchUp()Lcom/anthropic/voice/PlayoutCatchUp;", 0, (byte) 26), new j88.bk(mwVar, mw.class, "replyTailPauseMs", "getReplyTailPauseMs()Ljava/lang/Integer;", 0, (byte) 27));
                xd xdVar = fgVarB.C;
                l14.g gVar3 = fgVarB.B;
                j85.gx gxVar = new j85.gx(bVar, z12, j90, gVar3);
                z4 z4Var = lbVar.B6;
                if (z4Var != null) {
                    b52Var = z4Var.B;
                } else {
                    b52Var = new b52();
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AtomicReference atomicReference2 = new AtomicReference(null);
                p6 p6Var = lbVar.B5 != null ? new p6() : null;
                i94.c4 c4Var = new i94.c4();
                p93.d1 d1VarD = p93.v.D(null);
                AtomicReference atomicReference3 = new AtomicReference(null);
                p93.d1 d1VarD2 = p93.v.D(0);
                p93.d1 d1VarD3 = p93.v.D(null);
                AtomicReference atomicReference4 = new AtomicReference(null);
                AtomicReference atomicReference5 = new AtomicReference(null);
                AtomicReference atomicReference6 = new AtomicReference(null);
                AtomicReference atomicReference7 = new AtomicReference(null);
                ?? n6Var = 0;
                n6Var = 0;
                l9 l9Var = new l9(new dg(0, nVar3, null, "", "810863afe03f", n6Var, (byte) 11));
                l09.jg jgVar = lbVar.B5;
                c42.w wVar2 = new c42.w();
                l09.cs csVar4 = csVar3;
                if (csVar4 != l09.cs.CJ) {
                    ndVar = csVar4 == csVar2 ? new nd(wVar2) : null;
                }
                AtomicReference atomicReference8 = new AtomicReference(null);
                d dVar3 = q5Var;
                if (q5Var == null && ((dVar3 = lbVar.L) == null || !z12)) {
                    dVar3 = null;
                }
                vd vdVar = new vd(nVar3);
                Boolean bool2 = Boolean.FALSE;
                p93.d1 d1VarD4 = p93.v.D(bool2);
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                b52 b52Var2 = b52Var;
                p6 p6Var2 = p6Var;
                boolean z19 = z14;
                tl tlVar2 = tlVar;
                nd ndVar2 = ndVar;
                boolean z20 = z13;
                p93.p pVar3 = pVarB;
                ff ffVarC = null;
                if ((csVar4 == l09.cs.CH || ndVar != null) && !ctVar.CJ.get()) {
                    l13.q qVar2 = fgVarB.G;
                    Boolean bool3 = (Boolean) fgVarB.H.invoke();
                    if (qVar2 != null) {
                        qVar2.C.getClass();
                        if (!Boolean.TRUE.equals(bool3)) {
                            bool3 = null;
                        }
                    }
                    boolean z21 = fgVarB.J;
                    p51.p pVar4 = fgVarB.K;
                    if (z21) {
                        Boolean bool4 = (Boolean) pVar4.getValue();
                        bool4.getClass();
                        bool = bool4.booleanValue() ? null : bool2;
                    }
                    if (bool3 != null && bool != null) {
                        n6Var = new n6(bool3.booleanValue(), bool.booleanValue());
                    }
                    ?? n6Var2 = n6Var;
                    if (n6Var == 0) {
                        n6Var2 = 0;
                        if (ndVar != null) {
                            l13.q qVar3 = fgVarB.G;
                            if (qVar3 != null) {
                                qVar3.C.getClass();
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = ((Boolean) fgVarB.H.invoke()).booleanValue();
                            }
                            boolean z22 = fgVarB.J;
                            boolean z23 = qVar3 != null;
                            k9 k9Var = fgVarB.L;
                            if (z22 && z23) {
                                cf1 cf1Var = k9Var.B;
                                l09.gd gdVar = cf1Var.G(48000) == null ? (l09.gd) ((kn) cf1Var.G).invoke() : null;
                                if (gdVar != null) {
                                    z8 = gdVar.G && p70.q.H(gdVar.C, bool2);
                                }
                            }
                            n6Var2 = new n6(zBooleanValue, z8);
                        }
                    }
                    if (n6Var2 != 0) {
                        j84.b52 b52VarD2 = D(q5Var, set, z12, list, lbVar, fVar2, dVar3, jVar, new k87.bj(n6Var2, (byte) 29), n6Var2.C);
                        if (csVar4 == csVar2 && tlVar != null) {
                            cf1 cf1Var2 = fgVarB.L.B;
                            if (!n6Var2.C) {
                                if (fgVarB.M != null) {
                                    if ((cf1Var2.G(48000) == null ? (l09.gd) ((kn) cf1Var2.G).invoke() : null) == null && (b85Var = (b85) fgVarB.N.getValue()) != null) {
                                        ffVarC = fgVarB.C(b85Var, false);
                                    }
                                } else {
                                    p99.d.Q("A fault in the Voice SDK: asked to make media legs ahead for a call that has none.");
                                    return null;
                                }
                            } else {
                                td tdVar = (td) cf1Var2.F(48000).D1();
                                if (tdVar != null) {
                                    ffVarC = fgVarB.C(tdVar.C, true);
                                }
                            }
                        }
                        if (ndVar != null) {
                            nd ndVar3 = ndVar;
                            ndVar3.C = new n7(b52VarD2, ffVarC != null);
                            ndVar3.B.CF = b52VarD2;
                        } else {
                            wVar2.CF = b52VarD2;
                        }
                        L(b8Var, dVar2);
                        l28.bf bfVar = l28.bc_.B;
                        l28.bc_.B("Voice call: dialled ahead of the audio engine's start", new l28.bd[0], "Log");
                        lVarG = G(fVar, b8Var, ctVar, qkVar, q5Var, str2, z12, str, h3Var, xVarB, nVar2, lbVar, fVar2, vdVar, mwVar, dVar3, b45Var, xdVar, djVar, 5, bjVar2, gqVar, v1Var, b52Var2, p6Var2, z19, d1VarD, fdVarB, cxVar, tlVar2, dVar2, gjVar, atomicReference6, atomicReference7, atomicReference4, atomicReference5, d1VarD3, d1VarD2, l6Var3, ndVar2, gxVar, sfVar, w2Var, tvVar, bVar, atomicReference3, n5Var, atomicReference8, atomicReference2, wVar2, gVar3, z20, c4Var, atomicBoolean, l9Var, pVar3, jgVar);
                        if (ffVarC != null) {
                            dl dlVar = new dl((cq) lVarG.CG, l6Var3, tlVar, atomicReference5);
                            ff ffVar = ffVarC;
                            p70.b7 b7Var = ffVar.B;
                            b85 b85Var2 = ffVar.C;
                            boolean z24 = ffVar.D;
                            p70.b2 b2Var = ffVar.F;
                            lb lbVar2 = ffVar.G;
                            p70.b7 b7Var2 = ffVar.H;
                            l28.n nVar4 = ffVar.J;
                            sf sfVar2 = ffVar.K;
                            w2 w2Var2 = ffVar.L;
                            jw jwVar = ffVar.M;
                            p90.b8 b8Var2 = ffVar.N;
                            ct ctVar2 = ffVar.P;
                            l11.f fVar8 = ffVar.Q;
                            dj djVar2 = ffVar.R;
                            int i24 = ffVar.S;
                            AtomicReference atomicReference9 = ffVar.T;
                            gj gjVar2 = ffVar.V;
                            l24.m mVar4 = ffVar.W;
                            AtomicReference atomicReference10 = ffVar.X;
                            b85 b85VarD = fn.D(b2Var, lbVar2, b7Var2, nVar4, b85Var2);
                            if (b85VarD != null) {
                                b85Var2 = b85VarD;
                            }
                            rb rbVarF = fn.F(sfVar2, w2Var2, jwVar, b8Var2, ctVar2, fVar8, djVar2, i24, atomicReference9, gjVar2, mVar4, atomicReference10, b85Var2, dlVar, z24);
                            rbVarF.C.L();
                            b7Var.CF = rbVarF;
                        }
                        atomicReference.set(new k73.gn(lbVar, d1VarD, d1VarD4, lVarG, (byte) 15));
                        ctVar.H2(new l17.b5(ctVar, atomicReference, (byte) 8));
                        b13.ch chVar = (b13.ch) lVarG.CJ;
                        l8 l8Var = chVar instanceof l8 ? (l8) chVar : null;
                        if (l8Var != null) {
                            p90.b4 b4Var = djVar.C;
                            if (((p90.bf) l8Var.CH) == null) {
                                ((l17.b5) l8Var.CG).invoke();
                                l8Var.CH = p90.b9.M(b8Var, b4Var, 0, new j7((Object) l8Var, (byte) 2), 2);
                            } else {
                                p99.d.Q("dialAhead() called twice for one session");
                            }
                        } else {
                            p99.d.Q("A fault in the Voice SDK: a call that dials from its build does not connect beside its audio.");
                            return null;
                        }
                    } else {
                        lVarG = null;
                    }
                } else {
                    lVarG = null;
                }
                byte b88 = 0;
                d3 d3Var = new d3(ctVar, d1VarD, (byte) 0);
                if (ffVarC != null && tlVar != null && lVarG != null) {
                    p90.b9.BF(p90.b9.BH(p90.b9.BH(b8Var, c8Var), djVar.C), null, 0, new j25.dk((Object) tlVar, (Object) lVarG, (Object) d3Var, (Object) l6Var3, (Object) nVar2, (byte) 23), 3);
                }
                fj fjVarB = fgVarB.B(d3Var);
                atomicReference6.set(fjVarB.K);
                wx wxVar = lbVar.B;
                d4 d4Var = wxVar != null ? new d4(new i06.j(wxVar, new dg(fjVarB, (byte) 22), (byte) 14), (byte) 1) : null;
                d4 d4Var2 = new d4(d4Var, b88);
                d dVar4 = dVar3;
                if (ndVar == null) {
                    b52VarD = (j84.b52) wVar2.CF;
                    if (b52VarD == null) {
                        b52VarD = D(q5Var, set, z12, list, lbVar, fVar2, dVar4, jVar, new dg(fjVarB, (byte) 12, b88), fjVarB.B);
                        wVar2.CF = b52VarD;
                    }
                } else {
                    b52VarD = D(q5Var, set, z12, list, lbVar, fVar2, dVar4, jVar, new dg(fjVarB, (byte) 13, b88), fjVarB.B);
                    nd ndVar4 = ndVar;
                    synchronized (ndVar4.F) {
                        try {
                            nb nbVar = ndVar4.C;
                            n7 n7Var = nbVar instanceof n7 ? (n7) nbVar : null;
                            j84.b52 b52Var3 = n7Var != null ? n7Var.CF : null;
                            ndVar4.B.CF = b52VarD;
                            ndVar4.C = new n9(b52VarD);
                            z10 = false;
                            if (b52Var3 != null && ndVar4.D && (!p70.q.H((Set) b52Var3.CH, (Set) b52VarD.CH) || ((Boolean) ((p69.b) b52Var3.CG).invoke()).booleanValue() != ((Boolean) ((p69.b) b52VarD.CG).invoke()).booleanValue())) {
                                z10 = true;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    if (z10 && ((Boolean) d3Var.invoke()).booleanValue()) {
                        cq cqVar = lVarG != null ? (cq) lVarG.CG : null;
                        Boolean boolValueOf = null;
                        if (cqVar != null) {
                            int i39 = cqVar.BJ;
                            if (i39 == 0 || i39 > cqVar.BK) {
                                l17.bg bgVar = new l17.bg(tlVar, (byte) 6);
                                int i100 = cqVar.BJ;
                                z11 = false;
                                if (i100 != 0) {
                                    cqVar.BK = i100;
                                    cqVar.X.G(new cd(l20.g1.CH, bgVar));
                                    z11 = true;
                                }
                            } else {
                                z11 = true;
                            }
                            boolValueOf = Boolean.valueOf(z11);
                        }
                        if (p70.q.H(boolValueOf, Boolean.TRUE)) {
                            atomicBoolean2.set(true);
                            if (ffVarC == null) {
                                l28.bf bfVar2 = l28.bc_.B;
                                l28.bc_.B("Voice call: the early dial's keeps_early_audio or client_aec turned out wrong, so the call dials again before any media offer", new l28.bd[0], "Log");
                            } else {
                                l28.bf bfVar3 = l28.bc_.B;
                                l28.bc_.B("Voice call: the early dial's keeps_early_audio or client_aec turned out wrong, so the call dials again before any media answer is applied", new l28.bd[0], "Log");
                            }
                        }
                    }
                }
                Set set3 = (Set) b52VarD.CH;
                if (fjVarB.B && !set3.contains(l20.g0.KEEPS_EARLY_AUDIO)) {
                    p99.d.Q("A fault in the Voice SDK: the call's engine takes early audio for declared, and its dial does not declare it.");
                    return null;
                }
                l13.l lVarG2 = lVarG;
                if (lVarG == null) {
                    lVarG2 = G(fVar, b8Var, ctVar, qkVar, q5Var, str2, z12, str, h3Var, xVarB, nVar2, lbVar, fVar2, vdVar, mwVar, dVar3, b45Var, xdVar, djVar, 5, bjVar2, gqVar, v1Var, b52Var2, p6Var2, z19, d1VarD, fdVarB, cxVar, tlVar2, dVar2, gjVar, atomicReference6, atomicReference7, atomicReference4, atomicReference5, d1VarD3, d1VarD2, l6Var3, ndVar2, gxVar, sfVar, w2Var, tvVar, bVar, atomicReference3, n5Var, atomicReference8, atomicReference2, wVar2, gVar3, z20, c4Var, atomicBoolean, l9Var, pVar3, jgVar);
                }
                cq cqVar2 = (cq) lVarG2.CG;
                if (lVarG == null) {
                    L(b8Var, dVar2);
                }
                jd jdVar = (jd) lVarG2.CH;
                p58.f fVar9 = null;
                AtomicReference atomicReference11 = new AtomicReference(null);
                p93.d1 d1VarD5 = p93.v.D(null);
                if (lbVar.B0 != null) {
                    xqVar = new xq(jVar, str2, str, kVar.M(), p90.bm.C, null);
                } else {
                    p90.b8 b8VarM = kVar.M();
                    p90.b4 b4VarF = F(djVar);
                    d79.w wVar3 = new d79.w(d1VarD5, cqVar2);
                    if (!set3.contains(l20.g0.TOOL_APPROVAL_ANSWERS)) {
                        wVar3 = null;
                    }
                    xqVar = new xq(jVar, str2, str, b8VarM, b4VarF, wVar3);
                }
                jp jpVar = new jp(new b14(str2, str, kVar.M(), F(djVar)), kVar.M(), lbVar.B1);
                List list3 = list2.isEmpty() ? null : list2;
                byte b100 = 17;
                rc rcVar = list3 != null ? new rc(list3, b8Var, F(djVar), k8Var, new j88.bk(cqVar2, (byte) 23), new k88.c(cqVar2, (byte) 17), new dk(atomicReference11, fVar9, false ? 1 : 0), gVar) : null;
                fh fhVarK = fjVarB.K(new dl(cqVar2, l6Var3, tlVar, atomicReference5));
                tp tpVar = new tp(kVar.W, b8Var);
                String str3 = n5Var.C().B;
                p69.b bVar3 = lbVar.BD;
                String str4 = "playsTurnEnd";
                byte b101 = 13;
                if (bVar3 == null) {
                    l6Var = new c26.b5((byte) 13);
                } else {
                    l6Var = new d72.l6(bVar3, str4, b101);
                }
                b18 b18Var = new b18(l6Var, b28Var);
                p69.b bVar4 = lbVar.BF;
                String str5 = "playsApprovalNeeded";
                if (bVar4 == null) {
                    l6Var2 = new c26.b5((byte) 13);
                } else {
                    l6Var2 = new d72.l6(bVar4, str5, b101);
                }
                boolean z25 = false;
                if (cxVar.N && q5Var == null) {
                    z25 = true;
                }
                String str6 = n5Var.C().B;
                k88.c cVar = new k88.c(n5Var, (byte) 20);
                dg dgVar2 = new dg(b18Var, (byte) 21);
                p69.g gVar4 = lbVar.BR;
                if (gVar4 == null) {
                    r4Var = new d94.c7((byte) 8);
                } else {
                    r4Var = new j84.r4(gVar4, b100);
                }
                byte b102 = 1;
                q qVar4 = new q(new l07.c(d4Var != null ? new d4(d4Var, b102) : null, new l07.c(atomicBoolean2, l6Var3, (byte) 11), (byte) 10));
                b08.d dVar5 = lbVar.B0;
                if (dVar5 != null) {
                    boolean z26 = lbVar.CZ == 2;
                    d79.bs bsVar = lbVar.B2;
                    if (!set3.contains(l20.g0.LOCAL_TOOL_APPROVALS)) {
                        bsVar = null;
                    }
                    bVar2 = new q0(dVar5, z26, wVarB, k8Var, bsVar, new d5(cqVar2, (byte) 0), new c40(cqVar2, (byte) 24));
                } else {
                    bVar2 = rcVar;
                    if (rcVar == null) {
                        bVar2 = new b67.b(q4.C(list, lVar, b8Var, F(djVar), F(djVar), k8Var, new dk(atomicReference11, false ? 1 : 0, b102), gVar), new d51.t(jpVar, (byte) 21), kVar.M());
                    }
                }
                d79.bs bsVar2 = lbVar.B3;
                bh pzVar = b3Var;
                if (bsVar2 != null) {
                    pzVar = new pz(bsVar2, lbVar.B4, wVarB, new d6(cqVar2, false ? 1 : 0));
                }
                k6 k6Var = new k6(cqVar2, set3.contains(l20.g0.MCP_APPS), djVar.C(), wVar);
                p90.b8 b8VarBH = b8Var;
                if (jgVar != null && (b8VarB1 = jgVar.B1()) != null) {
                    b8VarBH = p90.b9.BH(b8VarB1, new f92.cf(p90.b5.CF, (byte) 4));
                }
                f80.m mVar5 = new f80.m((Object) b52Var, (Object) jdVar, (Object) gqVar, (Object) jgVar, (Object) b8VarBH, (byte) 19);
                rv rvVarB = fhVarK.B();
                b13.ch chVar2 = (b13.ch) lVarG2.CJ;
                p93.p pVar5 = cgVar;
                if (lbVar.BB != null) {
                    pVar5 = fjVarB.F;
                }
                Integer num3 = fjVarB.D;
                boolean zContains = set3.contains(l20.g0.THINKING_STATUS);
                b23.b3 b3Var2 = lbVar.V;
                if (b3Var2 != null) {
                    j = ((p80.j) p76.v.D(p80.j.F(b3Var2.B), p80.j.F(0L))).CF;
                } else {
                    p80.h hVar = p80.j.CG;
                    p80.h hVar2 = p80.j.CG;
                    j = 0;
                }
                b23.b3 b3Var3 = lbVar.V;
                if (b3Var3 != null) {
                    j30 = ((p80.j) p76.v.D(p80.j.F(b3Var3.C), p80.j.F(0L))).CF;
                } else {
                    p80.h hVar3 = p80.j.CG;
                    j30 = 0;
                }
                b29 b29Var = new b29(j, j30);
                p80.h hVar4 = p80.j.CG;
                bf5 bf5Var = new bf5();
                p80.h hVar5 = p80.j.CG;
                p80.l.W(0, mVar3);
                b29 b29Var2 = new b29(((p80.j) p76.v.D(p80.j.F(p80.l.W(1, mVar2)), p80.j.F(0L))).CF, ((p80.j) p76.v.D(p80.j.F(p80.l.W(10, mVar2)), p80.j.F(0L))).CF);
                p80.h hVar6 = p80.j.CG;
                p80.l.W(0, mVar3);
                p80.l.W(1, mVar2);
                p80.l.W(10, mVar2);
                Float fValueOf = Float.valueOf(0.25f);
                if (Float.isNaN(0.25f)) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    fJ = p76.v.J(fValueOf.floatValue(), 0.0f, 1.0f);
                } else {
                    p80.h hVar7 = p80.j.CG;
                    p80.l.W(0, mVar3);
                    p80.l.W(1, mVar2);
                    p80.l.W(10, mVar2);
                    fJ = 0.25f;
                }
                boolean z27 = cxVar.BB != null;
                p82.c cVar2 = lbVar.C;
                if (cVar2 != null) {
                    qVar = new q(cVar2);
                } else {
                    qVar = kVar.X;
                }
                xq xqVar2 = xqVar;
                rc rcVar2 = rcVar;
                j9 j9Var = new j9(str, z25, str6, b8Var, djVar, r4Var, mwVar, gqVar, v1Var, tpVar, d4Var2, qVar4, d1VarD4, bVar2, new d5(ctVar, (byte) 1), pzVar, k6Var, jpVar, jdVar, mVar5, rvVarB, cqVar2, chVar2, new d7(d1VarD, (byte) 0), c4Var, dVar2, l9Var, new f15.dt(cxVar, wVarB, djVar, k8Var, b8Var, gVar2, atomicReference11, xqVar2, lbVar, w2Var, q5Var, d1VarD5, cqVar2), gVar2, z27, qVar, new j84.b52(kVar.X), nVar2, pVar5, num3, zContains, b29Var, bf5Var, pVarB2, b29Var2, fJ, new k21.bb((Object) xqVar2, (Object) rcVar2, (byte) 9), new c79(n5Var, xqVar2, d1VarD5, cqVar2, rcVar2, lVar, (byte) 10), new d5(n5Var, (byte) 2), cVar, dgVar2, l6Var2, l6Var3, tlVar, new dg(vdVar, (byte) 20), lbVar.CW, lbVar.CX, fjVarB.N, b45Var);
                byte b103 = 0;
                p90.b9.BF(b8Var, null, 0, new dh(lVar, l6Var2, j9Var, b103), 3);
                j9Var.M9 = new l07.c(b28Var, sfVar, (byte) 12);
                p70.b7 b7Var3 = new p70.b7();
                p70.b7 b7Var4 = new p70.b7();
                j9Var.MB = new k07.cd((Object) b7Var3, (Object) j9Var, (Object) b28Var, (Object) mwVar, (Object) sfVar, (byte) 9);
                j9Var.MC = new d55.gb((Object) b28Var, (Object) sfVar, (Object) b7Var4, (Object) j9Var, (Object) jgVar, (Object) jdVar, (Object) lbVar, (Object) atomicReference2, (Object) b7Var3, (byte) 18);
                atomicReference4.set(j9Var);
                if (lbVar.B3 == null) {
                    p90.b9.BF(b8Var, null, 0, new k88.f4((Object) b3Var, (Object) cqVar2, (byte) 28), 3);
                }
                Iterator it3 = list2.iterator();
                if (!it3.hasNext()) {
                    p90.b9.BF(b8Var, null, 0, new k88.f4((Object) cqVar2, (Object) xdVar, (byte) 29), 3);
                    if (rcVar != null) {
                        p90.b9.BF(b8Var, null, 0, new df(cqVar2, rcVar, b103), 3);
                    }
                    fjVarB.L();
                    b91 b91Var = j9Var.M0;
                    atomicReference7.set(b91Var);
                    l10.f fVar10 = new l10.f(j9Var);
                    atomicReference.set(null);
                    ctVar.H2(new dg(j9Var, (byte) 0));
                    d8 d8Var = new d8(h3Var, (byte) 0);
                    l09.gg ggVarF = fjVarB.F();
                    cw cwVar = new cw(atomicReference3, (byte) 1);
                    p93.cl clVar = fjVarB.H;
                    Integer num4 = fjVarB.D;
                    if (num4 != null) {
                        cgVar = new p93.cg(new bp5(num4.intValue(), j9Var, null));
                    }
                    return new cv(j9Var, cqVar2, 5, d8Var, gqVar, ggVarF, d1VarD3, cwVar, d1VarD, clVar, cgVar, new wq(fjVarB.H(), new dg(fjVarB, (byte) 1), fjVarB.J(), new j88.bk(j9Var, (byte) 22), B(lbVar.BJ, new dg(j9Var, (byte) 2))), new k88.c(j9Var, (byte) 10), xqVar, new d9(j9Var, b103), fVar10, new k73.j(j9Var, fVar10, tpVar, lbVar), new d9(j9Var, (byte) 1), new d1(lbVar, (byte) 5), new k88.c(j9Var, (byte) 11), new d9(j9Var, (byte) 2), fjVarB.G(), new dg(fjVarB, (byte) 3), fjVarB.D(), new d5(gjVar, (byte) 3), fjVarB.K, fjVarB.C(), new l17.b5(b91Var, j9Var, (byte) 10), fjVarB.B(), fjVarB.N, fhVarK.C(), new d5(gxVar, (byte) 4), z, d1VarD2, z14, lVarG != null, new k51.kf(atomicReference8, b52Var, gqVar, v1Var, (byte) 13), new k88.c(fjVarB, (byte) 12), new k88.c(j9Var, (byte) 13), new dg(j9Var, (byte) 4), new k88.c(j9Var, (byte) 14), new dg(j9Var, (byte) 5), new dg(j9Var, (byte) 6), new l17.b5(b18Var, j9Var, (byte) 11), new l17.b5(l6Var2, j9Var, (byte) 12), j9Var.LN.C(), new k88.c(j9Var, (byte) 15), ctVar, new dg(fjVarB, (byte) 9), new i97.c8(j9Var, (byte) 17), new k88.c(j9Var, (byte) 16));
                }
                ((rd) it3.next()).D.getClass();
                l10.m.B();
                throw null;
            }
            int iIntValue2 = num2.intValue();
            throw l11.r.C("ReconnectPolicy.extraRetryableCodes can name " + p52.b2.C9(F, null, null, null, null, 63) + " and the codes from 4000 to 4999 only, but for 4008, the idle timeout. It names " + iIntValue2 + ".");
        }
        throw l11.r.C("ReconnectPolicy.extraFatalCodes can name the codes from 4000 to 4999 only, but for 4008, the idle timeout. It names " + num.intValue() + ".");
    }
}
