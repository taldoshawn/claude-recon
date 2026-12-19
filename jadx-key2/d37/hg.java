package d37;

import android.media.session.MediaSession;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.webkit.WebView;
import com.anthropic.claude.bell.tts.TTSPlaybackService;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.bg4;
import d54.bg5;
import d54.bg6;
import d54.bg7;
import d54.lp;
import d54.tb;
import d54.wc;
import d55.l8;
import d71.rm;
import d72.n5;
import d89.ln;
import d89.mz;
import d98.bn1;
import d98.bv0;
import d98.bv3;
import d98.bv4;
import d98.bv6;
import d98.c37;
import d98.cb4;
import d98.ct4;
import d98.dt9;
import d98.lf;
import d98.lk;
import d98.mm;
import d98.qh;
import e32.rp;
import e32.rq;
import f15.ms;
import f44.r5;
import j18.dq0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import l19.xp;

/* JADX INFO: loaded from: classes3.dex */
public final class hg extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hg(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = obj;
        this.CM = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hg(Object obj, byte b) {
        super(2, null);
        this.CJ = b;
        this.CM = obj;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0431 A[PHI: r15
      0x0431: PHI (r15v18 java.lang.Object) = (r15v0 java.lang.Object), (r15v20 java.lang.Object) binds: [B:148:0x0423, B:150:0x042f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x043a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x043c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0440  */
    /* JADX WARN: Code duplicated, block: B:157:0x0444  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.AutoCloseable, p92.b0] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Exception {
        c37 c37VarJ;
        d61.j jVar;
        PrintDocumentAdapter printDocumentAdapter;
        l09.jl jlVar;
        String str;
        Object objBX;
        p90.cx cxVarBF;
        byte b = 4;
        byte b44 = 9;
        byte b56 = 2;
        byte b78 = 3;
        byte b88 = 19;
        byte b100 = 20;
        p58.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.CJ) {
            case 0:
                ?? r6 = (p92.b0) this.CH;
                p59.b bVar = p59.b.CF;
                try {
                    if (!this.CK) {
                        p51.j.F(obj);
                        d08.bn bnVarB = ((hk) this.CM).K.B(new hf(r6, (byte) 0));
                        this.CH = null;
                        this.CL = bnVarB;
                        this.CK = true;
                        p90.b9.N(this);
                        return bVar;
                    }
                    p51.j.F(obj);
                    throw new KotlinNothingValueException();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        m90.jm.H(r6, th);
                        throw th2;
                    }
                }
            case 1:
                l54.f fVar2 = (l54.f) this.CM;
                d50.bw bwVar = (d50.bw) this.CL;
                p90.b8 b8Var = (p90.b8) this.CH;
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    bwVar.H = p90.b9.B5(b8Var.CG());
                    bwVar.K.setValue(fVar2);
                    l54.f fVarT = d50.bz.T(fVar2);
                    p90.b9.BF(b8Var, null, 4, new c67.bn(bwVar, fVarT, b88), 1);
                    l45.z zVar = bwVar.D;
                    this.CH = null;
                    this.CK = true;
                    if (zVar.C(fVarT, this) == bVar2) {
                        return bVar2;
                    }
                }
                return p51.b2.B;
            case 2:
                d54.jb jbVar = (d54.jb) this.CL;
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p59.b bVar3 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p52.bc_ bc_Var = p52.bc_.CF;
                    jbVar.D(bc_Var);
                    jbVar.J.setValue(bc_Var);
                    jbVar.K.clear();
                    p70.b7 b7Var = new p70.b7();
                    HashMap map = new HashMap();
                    p93.cg cgVarBX = h9.j.BX(new d45.ct((d38.gf) this.CM, b56));
                    d5.bd bdVar = new d5.bd((Object) b7Var, (Object) map, (Object) jbVar, (Object) b8Var2, (byte) 2);
                    this.CH = null;
                    this.CK = true;
                    if (cgVarBX.B(bdVar, this) == bVar3) {
                        return bVar3;
                    }
                }
                return p51.b2.B;
            case 3:
                h9.cq cqVar = (h9.cq) this.CH;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    cqVar = (h9.cq) this.CL;
                } else {
                    d54.d1 d1VarF = g10.b.F(new tb((g74.n) this.CM, (byte) 0));
                    cm cmVar = new cm((byte) 20, 2, null);
                    this.CH = null;
                    this.CL = cqVar;
                    this.CK = true;
                    obj = p93.v.B7(d1VarF, cmVar, this);
                    if (obj == bVar4) {
                        return bVar4;
                    }
                }
                cqVar.setValue(obj);
                return p51.b2.B;
            case 4:
                bg7 bg7Var = (bg7) this.CL;
                p90.b8 b8Var3 = (p90.b8) this.CH;
                p59.b bVar5 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    h9.cj cjVar = bg7Var.K;
                    Boolean bool = Boolean.TRUE;
                    cjVar.setValue(bool);
                    bg7Var.L.setValue(bool);
                    p90.b9.BF(b8Var3, null, 0, new bg6(bg7Var, objArr == true ? 1 : 0), 3);
                    p93.cg cgVarBX2 = h9.j.BX(new bg5(bg7Var, (byte) 0));
                    cm cmVar2 = new cm((byte) 22, 2, null);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.B7(cgVarBX2, cmVar2, this) == bVar5) {
                        return bVar5;
                    }
                }
                if (((Boolean) ((c18.t) this.CM).invoke()).booleanValue()) {
                    bg7Var.M.setValue(Boolean.TRUE);
                } else {
                    bg7Var.Q(bg4.CF);
                }
                return p51.b2.B;
            case 5:
                String str2 = (String) this.CH;
                p59.b bVar6 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                wc wcVar = (wc) this.CL;
                c62.b6 b6Var = new c62.b6(this.CM, (Object) str2, (byte) 12);
                this.CH = null;
                this.CK = true;
                Object objF = wcVar.B0.F(b6Var, this);
                return objF == bVar6 ? bVar6 : objF;
            case 6:
                p51.b2 b2Var = p51.b2.B;
                h9.cq cqVar2 = (h9.cq) this.CH;
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var;
                }
                cqVar2.setValue(null);
                String str3 = (String) this.CL;
                if (str3 == null || (c37VarJ = ((bn1) this.CM).J(str3)) == null) {
                    return b2Var;
                }
                d54.d1 d1VarF2 = g10.b.F(new d45.ct(c37VarJ, b));
                l8 l8Var = new l8(cqVar2, (byte) 0);
                this.CH = null;
                this.CK = true;
                return d1VarF2.B(l8Var, this) == bVar7 ? bVar7 : b2Var;
            case 7:
                String str4 = (String) this.CH;
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    jVar = (d61.j) this.CL;
                } else {
                    jVar = (d61.j) this.CM;
                    this.CH = null;
                    this.CL = jVar;
                    this.CK = true;
                    obj = jVar.F(str4, new d20.k(jVar, this, (byte) 2));
                    if (obj == bVar8) {
                        return bVar8;
                    }
                }
                g12.q qVar = (g12.q) obj;
                jVar.getClass();
                if (p70.q.H(qVar, g12.m.CH)) {
                    long j = jVar.JZ;
                    jVar.JZ = ((p80.j) c68.p.M(new p80.j(p80.j.B4(j, 2)), d61.j.K2)).CF;
                    return new g12.n(p80.j.B3(j, jVar.CK.G() + 1.0d));
                }
                if (qVar instanceof g12.n) {
                    jVar.JX = ((g12.n) qVar).B;
                }
                jVar.JZ = jVar.JX;
                return qVar;
            case 8:
                d62.z zVar2 = (d62.z) this.CM;
                String str5 = (String) this.CH;
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    m4.cg cgVar = (m4.cg) this.CL;
                    p92.k kVar = zVar2.CP;
                    this.CH = null;
                    this.CK = true;
                    obj = j78.c0.CD(cgVar, str5, kVar, 0, null, null, this, 28);
                    if (obj == bVar9) {
                        return bVar9;
                    }
                }
                if (obj instanceof k38.l) {
                    zVar2.P6(new c70.d("", 4, (byte) 1));
                }
                return p51.b2.B;
            case 9:
                d64.bm bmVar = (d64.bm) this.CL;
                p90.b8 b8Var4 = (p90.b8) this.CH;
                p59.b bVar10 = p59.b.CF;
                try {
                    if (this.CK) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        p90.b9.BF(b8Var4, null, 0, new h4((Object) bmVar, (byte) 28), 3);
                        p93.cg cgVarBX3 = h9.j.BX(new d55.kn((d55.kn) this.CM, bmVar, b88));
                        h3 h3Var = new h3(bmVar, (byte) 7);
                        this.CH = null;
                        this.CK = true;
                        if (cgVarBX3.B(h3Var, this) == bVar10) {
                            return bVar10;
                        }
                    }
                    bmVar.B.B();
                    return p51.b2.B;
                } catch (Throwable th3) {
                    bmVar.B.B();
                    throw th3;
                }
            case 10:
                p51.b2 b2Var2 = p51.b2.B;
                p51.k kVar2 = (p51.k) this.CH;
                p59.b bVar11 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    if (((Boolean) kVar2.CF).booleanValue()) {
                        return b2Var2;
                    }
                    long j30 = d68.kz.J;
                    this.CH = null;
                    this.CK = true;
                    if (p90.b9.W(j30, this) == bVar11) {
                        return bVar11;
                    }
                }
                if (((Boolean) ((d68.jc) this.CL).L.invoke()).booleanValue()) {
                    return b2Var2;
                }
                h9.c6 c6Var = (h9.c6) this.CM;
                c26.b5 b5Var = d68.kz.B;
                c6Var.setValue(Boolean.TRUE);
                return b2Var2;
            case 11:
                d68.f3 f3Var = (d68.f3) this.CH;
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                ms msVar = (ms) this.CL;
                dq0 dq0Var = (dq0) this.CM;
                d68.dk dkVar = new d68.dk(dq0Var.B, dq0Var.C);
                this.CH = null;
                this.CK = true;
                msVar.getClass();
                Object objB = msVar.B(dkVar, f3Var, new d71.kb(msVar, this, b78));
                return objB == bVar12 ? bVar12 : objB;
            case 12:
                d69.g1 g1Var = (d69.g1) this.CM;
                d68.jq jqVar = (d68.jq) this.CL;
                p90.b8 b8Var5 = (p90.b8) this.CH;
                p59.b bVar13 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p90.b9.BF(b8Var5, null, 0, new d65.n((Object) jqVar, (byte) 8), 3);
                    d54.d1 d1VarF3 = g10.b.F(new d68.k5((Object) g1Var, (Object) jqVar, (byte) 23));
                    d71.j8 j8Var = new d71.j8(g1Var, objArr2 == true ? 1 : 0);
                    this.CH = null;
                    this.CK = true;
                    if (d1VarF3.B(j8Var, this) == bVar13) {
                        return bVar13;
                    }
                }
                return p51.b2.B;
            case 13:
                Object obj2 = this.CH;
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                d71.q qVar2 = (d71.q) this.CL;
                d68.bm bmVar2 = ((d68.fc) this.CM).C;
                this.CH = null;
                this.CK = true;
                Object objM = qVar2.M((WebView) obj2, bmVar2, new c72.b9(qVar2, this, b44));
                return objM == bVar14 ? bVar14 : objM;
            case 14:
                p51.b2 b2Var3 = p51.b2.B;
                d69.gh ghVar = (d69.gh) this.CH;
                p59.b bVar15 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    d69.g1 g1Var2 = (d69.g1) this.CL;
                    d69.gh ghVar2 = d69.gh.CF;
                    g1Var2.MD.setValue(Boolean.valueOf(ghVar != ghVar2));
                    if (ghVar == ghVar2) {
                        return b2Var3;
                    }
                    if (ghVar == d69.gh.CG) {
                        long j60 = rm.D;
                        this.CH = null;
                        this.CK = true;
                        if (p90.b9.W(j60, this) == bVar15) {
                            return bVar15;
                        }
                    }
                }
                ((d71.kj) this.CM).invoke();
                return b2Var3;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                String str6 = (String) this.CH;
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                c79.dd ddVar = (c79.dd) this.CL;
                String str7 = ((g66.bg) this.CM).F;
                this.CH = null;
                this.CK = true;
                i22.k kVar3 = ((c79.dg) ddVar).B;
                i22.m mVar = new i22.m(i22.bh.CG, "frame/folders");
                j82.g.T(mVar);
                mVar.S("org", str7);
                mVar.K(new c79.dr(str6), g51.p.B(c79.dr.class));
                Object objC = kVar3.C(mVar.C(), g51.p.B(c79.b0.class), this);
                return objC == bVar16 ? bVar16 : objC;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d23.j jVar2 = (d23.j) this.CH;
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                d23.k kVar4 = (d23.k) this.CL;
                String str8 = ((d72.jg) this.CM).CJ;
                this.CH = null;
                this.CK = true;
                Object objB2 = ((f72.v) kVar4).B.B(new r5(str8, jVar2, (byte) 26), this);
                return objB2 == bVar17 ? bVar17 : objB2;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.b2 b2Var4 = p51.b2.B;
                PrintAttributes.MediaSize mediaSize = (PrintAttributes.MediaSize) this.CM;
                d76.v vVar = (d76.v) this.CL;
                p90.b8 b8Var6 = (p90.b8) this.CH;
                Object obj3 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    d39.b2 b2Var5 = vVar.F;
                    this.CH = b8Var6;
                    this.CK = true;
                    obj = b2Var5.invoke(mediaSize, this);
                    if (obj != obj3) {
                        printDocumentAdapter = (PrintDocumentAdapter) obj;
                        obj3 = b2Var4;
                        if (!p90.b9.BC(b8Var6)) {
                            vVar.B = mediaSize;
                            if (printDocumentAdapter != null) {
                                vVar.C.onFinish();
                                vVar.C = printDocumentAdapter;
                            }
                        } else if (printDocumentAdapter != null) {
                            printDocumentAdapter.onFinish();
                        }
                    }
                } else {
                    printDocumentAdapter = (PrintDocumentAdapter) obj;
                    obj3 = b2Var4;
                    if (!p90.b9.BC(b8Var6)) {
                        vVar.B = mediaSize;
                        if (printDocumentAdapter != null) {
                            vVar.C.onFinish();
                            vVar.C = printDocumentAdapter;
                        }
                    } else if (printDocumentAdapter != null) {
                        printDocumentAdapter.onFinish();
                    }
                }
                return obj3;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                l09.jk jkVar = (l09.jk) this.CH;
                p59.b bVar18 = p59.b.CF;
                try {
                    if (!this.CK) {
                        p51.j.F(obj);
                        str = ((xp) jkVar).B;
                        int i = ((d89.q) ((AtomicReference) ((b01.c) ((b63.q) this.CM).C).CK).get()).B;
                        if (!((Boolean) ((d89.c1) ((b63.q) this.CM).D).invoke()).booleanValue()) {
                            return p51.b2.B;
                        }
                        b63.q qVar3 = (b63.q) this.CM;
                        synchronized (((o88.f) qVar3.G)) {
                            ((LinkedHashMap) qVar3.H).put(str, jkVar);
                        }
                        ((p92.k) ((b63.q) this.CM).J).G(new p51.k(jkVar, new Integer(i)));
                        this.CH = jkVar;
                        this.CL = str;
                        this.CK = true;
                        p90.b9.N(this);
                        return bVar18;
                    }
                    p51.j.F(obj);
                    throw new KotlinNothingValueException();
                } catch (Throwable th4) {
                    b63.q qVar4 = (b63.q) this.CM;
                    synchronized (((o88.f) qVar4.G)) {
                        boolean zH = p70.q.H(((LinkedHashMap) qVar4.H).get(str), jkVar);
                        if (zH) {
                            ((LinkedHashMap) qVar4.H).remove(str);
                            break;
                        }
                        if (((Boolean) ((d89.c1) ((b63.q) this.CM).D).invoke()).booleanValue() && (jlVar = (l09.jl) ((xp) jkVar).H.CF.getValue()) != null) {
                            if (!jlVar.equals(l09.jl.G) && !jlVar.equals(l09.jl.D) && !jlVar.equals(l09.jl.F)) {
                                boolean zEquals = jlVar.equals(l09.jl.C);
                                b01.c cVar = (b01.c) ((b63.q) this.CM).C;
                                if (zEquals) {
                                    cVar.BR(str, false);
                                } else {
                                    cVar.BR(str, false);
                                    ((p69.g) ((b63.q) this.CM).F).invoke(new SilentException("Voice SDK adapter: a server tool request ended for a cause that this build does not know, and its prompt was taken down as settled: ".concat(jlVar.B)));
                                }
                            } else if (zH) {
                                ((mz) ((b01.c) ((b63.q) this.CM).C).CF).H(str);
                            }
                        }
                        throw th4;
                    }
                }
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                d92.bg bgVar = (d92.bg) this.CM;
                l09.cg cgVar2 = (l09.cg) this.CH;
                p59.b bVar19 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p69.j jVar3 = (p69.j) this.CL;
                    d89.d dVarBR = n5.BR(cgVar2, bgVar.Q);
                    this.CH = null;
                    this.CK = true;
                    obj = jVar3.invoke(dVarBR, this);
                    if (obj == bVar19) {
                        return bVar19;
                    }
                }
                l09.jr jrVar = (l09.jr) obj;
                AtomicInteger atomicInteger = bgVar.V;
                if (jrVar != null) {
                    atomicInteger.addAndGet(1);
                }
                int iAddAndGet = bgVar.W.addAndGet(1);
                p61.c cVar2 = l09.cg.JZ;
                if (iAddAndGet == cVar2.B()) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.C("Bell Mode: SDK call fetched its sounds", new g59.b2[]{new g59.b2("fetched", Integer.valueOf(atomicInteger.get())), new g59.b2("slots", Integer.valueOf(cVar2.B())), new g59.b2("decoded_when_made", Integer.valueOf(bgVar.T))}, "Log");
                }
                return obj;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.b2 b2Var6 = p51.b2.B;
                p59.b bVar20 = p59.b.CF;
                try {
                    if (this.CK) {
                        p51.j.F(obj);
                        return b2Var6;
                    }
                    p51.j.F(obj);
                    if (((d92.br) this.CL).BK()) {
                        return b2Var6;
                    }
                    j19.j jVar4 = (j19.j) this.CM;
                    this.CH = null;
                    this.CK = true;
                    jVar4.B.L(j19.k.K0, null);
                    if (!jVar4.G || (objBX = p90.b9.BX(p90.cr.CG, new h50.cv((Object) jVar4, (byte) 10), this)) != bVar20) {
                        objBX = b2Var6;
                    }
                    return objBX == bVar20 ? bVar20 : b2Var6;
                } catch (Throwable unused) {
                    return b2Var6;
                }
            case 21:
                TTSPlaybackService tTSPlaybackService = (TTSPlaybackService) this.CM;
                d94.d dVar = (d94.d) this.CH;
                p59.b bVar21 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK && dVar != null) {
                    if (dVar instanceof d94.c) {
                        d94.c cVar3 = (d94.c) dVar;
                        d54.d1 d1VarR = p93.v.R(cVar3.B, cVar3.C, cVar3.D, ((ln) this.CL).D, new d94.c6(5, 4, tTSPlaybackService, "4479fee13568"));
                        this.CH = null;
                        this.CK = true;
                        if (p93.v.N(d1VarR, this) == bVar21) {
                            return bVar21;
                        }
                    } else {
                        d94.c5 c5Var = TTSPlaybackService.CM;
                        tTSPlaybackService.R();
                        MediaSession mediaSession = new MediaSession(tTSPlaybackService, "TTSPlayback");
                        mediaSession.setActive(true);
                        tTSPlaybackService.CF = mediaSession;
                        tTSPlaybackService.T(true);
                        tTSPlaybackService.P(tTSPlaybackService.H());
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ct4 ct4Var = (ct4) this.CM;
                p90.b8 b8Var7 = (p90.b8) this.CH;
                p59.b bVar22 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    cxVarBF = (p90.cx) this.CL;
                } else {
                    cxVarBF = p90.b9.BF(b8Var7, null, 0, new lk(ct4Var, objArr3 == true ? 1 : 0), 3);
                    this.CH = null;
                    this.CL = cxVarBF;
                    this.CK = true;
                    if (ct4Var.S(this) == bVar22) {
                        return bVar22;
                    }
                }
                cxVarBF.J(null);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                mm mmVar = (mm) this.CL;
                p90.b8 b8Var8 = (p90.b8) this.CH;
                p59.b bVar23 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    d54.d1 d1VarF4 = g10.b.F(new d38.gf(mmVar.LS.F(b8Var8), mmVar, b44));
                    d50.bj bjVar = new d50.bj(mmVar, (dt9) this.CM, fVar, (byte) 6);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(d1VarF4, bjVar, this) == bVar23) {
                        return bVar23;
                    }
                }
                return p51.b2.B;
            case 24:
                bv6 bv6Var = (bv6) this.CL;
                p90.b8 b8Var9 = (p90.b8) this.CH;
                p59.b bVar24 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    HashSet hashSet = new HashSet();
                    p93.p pVarB0 = p93.v.B0(new lp(g10.b.F(new bv0(bv6Var, b56)), bv6Var.CJ, new bv3((byte) 0, 3, null), (byte) 3));
                    bv4 bv4Var = new bv4(hashSet, (lf) this.CM, b8Var9, bv6Var, (p58.f) null);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(pVarB0, bv4Var, this) == bVar24) {
                        return bVar24;
                    }
                }
                return p51.b2.B;
            case 25:
                e0.f4 f4Var = (e0.f4) this.CH;
                p59.b bVar25 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    d3.ck ckVar = cb4.B;
                    qh qhVar = new qh((e6.b8) this.CL, (d98.b3) this.CM, b100);
                    this.CH = null;
                    this.CK = true;
                    if (cb4.C(f4Var, ckVar, new b7.m((byte) 27), qhVar, new d47.w(this, b78)) == bVar25) {
                        return bVar25;
                    }
                }
                return p51.b2.B;
            case 26:
                p51.b2 b2Var7 = p51.b2.B;
                rp rpVar = (rp) this.CL;
                p90.b8 b8Var10 = (p90.b8) this.CH;
                p59.b bVar26 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var7;
                }
                p70.b2 b2Var8 = new p70.b2();
                b2Var8.CF = rpVar.M() == rq.CH;
                p70.b4 b4Var = new p70.b4();
                b4Var.CF = ((Number) rpVar.F.H.getValue()).floatValue();
                d54.d1 d1VarF5 = g10.b.F(new e04.q((e32.r) this.CM, b4Var, rpVar, (byte) 16));
                d5.bd bdVar2 = new d5.bd((Object) b4Var, (Object) b2Var8, (Object) b8Var10, (Object) rpVar, (byte) 14);
                this.CH = null;
                this.CK = true;
                Object objB3 = d1VarF5.B(new j25.bg(bdVar2, (byte) 21), this);
                if (objB3 != bVar26) {
                    objB3 = b2Var7;
                }
                return objB3 == bVar26 ? bVar26 : b2Var7;
            case 27:
                k42.t tVar = (k42.t) this.CH;
                p59.b bVar27 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK && ((LinkedHashSet) this.CL).add(tVar)) {
                    p92.k kVar5 = ((e32.k0) this.CM).KM;
                    this.CH = null;
                    this.CK = true;
                    if (kVar5.N(tVar, this) == bVar27) {
                        return bVar27;
                    }
                }
                return p51.b2.B;
            case 28:
                String str9 = (String) this.CH;
                p59.b bVar28 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                e81.bp bpVar = (e81.bp) this.CL;
                String str10 = (String) this.CM;
                this.CH = null;
                this.CK = true;
                Object objB4 = bpVar.B(str10, str9, this);
                return objB4 == bVar28 ? bVar28 : objB4;
            default:
                k2.f fVar3 = (k2.f) this.CH;
                p59.b bVar29 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK && ((Boolean) ((p69.b) ((h9.c6) this.CM).getValue()).invoke()).booleanValue()) {
                    f1.d dVar2 = (f1.d) this.CL;
                    this.CH = null;
                    this.CK = true;
                    if (dVar2.B(fVar3, this) == bVar29) {
                        return bVar29;
                    }
                }
                return p51.b2.B;
        }
    }
}
