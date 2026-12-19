package d40;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import c09.b3;
import c67.bp;
import c70.qc;
import c72.bd;
import com.anthropic.claude.artifactapp.ArtifactAppActivity;
import d2.fn;
import d37.cm;
import d48.d5;
import d51.bf;
import d51.bh;
import d52.bq;
import d54.bh5;
import d54.bh8;
import d54.hq;
import d54.hs;
import d54.st;
import d54.vc;
import d54.z4;
import d64.c4;
import d68.fp;
import d68.fq;
import d68.hj;
import d68.hk;
import d68.hl;
import d68.l7;
import d69.g1;
import d71.kg;
import d71.ml;
import d71.rk;
import d72.bg;
import d72.cn;
import d72.gl;
import d72.gt;
import d72.m5;
import d72.m7;
import d72.mc;
import d72.nd;
import d72.q6;
import d74.bm;
import d77.fh;
import d77.fr;
import d77.ft;
import d79.d9;
import d89.ks;
import d89.kx;
import d89.mz;
import e32.k0;
import e6.b8;
import e81.cp;
import e81.f7;
import f34.kj;
import f34.kl;
import g74.b1;
import h75.hv;
import h9.c6;
import h9.cf;
import h9.cj;
import h9.dq;
import i22.b6;
import j4.b4;
import j78.c0;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import k09.pc;
import k32.c2;
import k32.dg;
import k84.hn;
import m4.cg;
import org.chromium.net.R;
import p51.b2;
import p52.bs;
import p70.b7;
import p90.b9;
import p93.b5;
import p93.br;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public Object CK;
    public Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(hn hnVar, g1 g1Var, d71.q qVar, Object obj) {
        super(2, null);
        this.CH = (byte) 13;
        this.CK = hnVar;
        this.CL = g1Var;
        this.CM = qVar;
        this.CN = obj;
    }

    /* JADX WARN: Code duplicated, block: B:372:0x084f  */
    /* JADX WARN: Code duplicated, block: B:381:0x0870  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [p58.f] */
    /* JADX WARN: Type inference failed for: r9v1, types: [g92.w] */
    /* JADX WARN: Type inference failed for: r9v14 */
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
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object objNZ;
        d5 d5Var;
        Object objInvoke;
        c6 c6Var;
        Object objValueOf;
        p69.g gVar;
        f7 f7Var;
        Iterator it;
        Object objB;
        Object objInvoke2;
        hk hkVar;
        Object objB6;
        Object objD;
        Object objInvoke3;
        mc mcVar;
        Object objX5;
        Object objBX;
        Object objInvoke4;
        Object objV;
        Object objInvoke5;
        byte b = 17;
        byte b44 = 8;
        byte b56 = 27;
        byte b78 = 14;
        byte b88 = 2;
        byte b100 = 3;
        boolean z = false;
        ?? r10 = 0;
        boolean z8 = true;
        boolean z10 = true;
        switch (this.CH) {
            case 0:
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    n nVar = (n) this.CK;
                    k kVar = new k(nVar.B.X, nVar, (String) this.CL, z ? (byte) 1 : (byte) 0);
                    bd bdVar = new bd((p69.j) this.CM, (b3) this.CN, b100);
                    this.CJ = true;
                    if (kVar.B(bdVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2.B;
            case 1:
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    d5Var = (d5) this.CK;
                    objNZ = obj;
                } else {
                    d5 d5Var2 = (d5) this.CL;
                    d48.l lVar = (d48.l) this.CM;
                    c78.j jVar = (c78.j) this.CN;
                    this.CK = d5Var2;
                    this.CJ = true;
                    lVar.getClass();
                    objNZ = lVar.NZ(jVar, new bp(lVar, this, (byte) 10));
                    if (objNZ == bVar2) {
                        return bVar2;
                    }
                    d5Var = d5Var2;
                }
                Boolean bool = (Boolean) objNZ;
                bool.getClass();
                d5Var.CG.setValue(bool);
                return b2.B;
            case 2:
                c6 c6Var2 = (c6) this.CM;
                p59.b bVar3 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    c6Var = (c6) this.CK;
                    objInvoke = obj;
                } else {
                    c6Var2.setValue(Boolean.TRUE);
                    c6 c6Var3 = (c6) this.CN;
                    p69.g gVar2 = (p69.g) this.CL;
                    this.CK = c6Var3;
                    this.CJ = true;
                    objInvoke = gVar2.invoke(this);
                    if (objInvoke == bVar3) {
                        return bVar3;
                    }
                    c6Var = c6Var3;
                }
                c6Var.setValue(Boolean.valueOf(!((Boolean) objInvoke).booleanValue()));
                c6Var2.setValue(Boolean.FALSE);
                return b2.B;
            case 3:
                c6 c6Var4 = (c6) this.CM;
                b2 b2Var = b2.B;
                d56.x xVar = (d56.x) this.CK;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    objValueOf = obj;
                } else {
                    if (((Boolean) c6Var4.getValue()).booleanValue() || ((g3.w) xVar.K6.CK).G().CH.length() > 0) {
                        return b2Var;
                    }
                    c6Var4.setValue(Boolean.TRUE);
                    g21.k kVar2 = xVar.CL.B;
                    bh.C.getClass();
                    g21.m mVarP = g21.p.P(kVar2, bh.Q());
                    if (mVarP == null) {
                        b88 = 1;
                    } else if (!mVarP.D()) {
                        if (mVarP.C.C()) {
                            b88 = 3;
                        } else {
                            b88 = 1;
                        }
                    }
                    bf bfVar = new bf((i33.z) this.CN, (byte) 1);
                    this.CJ = true;
                    int iX = fn.X(b88);
                    if (iX != 0) {
                        if (iX == 1) {
                            objValueOf = bfVar.invoke(this);
                        }
                        if (objValueOf == bVar4) {
                            return bVar4;
                        }
                    } else {
                        z8 = false;
                    }
                    objValueOf = Boolean.valueOf(z8);
                    if (objValueOf == bVar4) {
                        return bVar4;
                    }
                }
                if (!((Boolean) objValueOf).booleanValue() || (gVar = (p69.g) this.CL) == null) {
                    return b2Var;
                }
                gVar.invoke(new bq(xVar, z ? (byte) 1 : (byte) 0));
                return b2Var;
            case 4:
                p59.b bVar5 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    it = (Iterator) this.CL;
                    f7Var = (f7) this.CK;
                } else {
                    Iterable iterable = (Iterable) ((b7) this.CM).CF;
                    f7Var = (f7) this.CN;
                    it = iterable.iterator();
                }
                while (it.hasNext()) {
                    String str = ((k32.bp) it.next()).B;
                    this.CK = f7Var;
                    this.CL = it;
                    this.CJ = true;
                    f7Var.getClass();
                    if (f7Var.CW(str, new cp(f7Var, this, (byte) 3)) == bVar5) {
                        return bVar5;
                    }
                }
                return b2.B;
            case 5:
                p59.b bVar6 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p94.m mVarD = br.D(new b5(((e59.h) this.CK).BV, new hq(z ? (byte) 1 : (byte) 0, b88, r10)), new hs((p58.f) null, (f7) this.CM, (z4) this.CL, (dq) this.CN));
                    cm cmVar = new cm((byte) 16, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(mVarD, cmVar, this) == bVar6) {
                        return bVar6;
                    }
                }
                g56.c cVar = ((z4) this.CL).F;
                synchronized (cVar.C) {
                    if (!cVar.D) {
                        i58.p pVarB = cVar.B.B();
                        pVarB.D("seen_a_conversation", true);
                        pVarB.B();
                        cVar.J.setValue(Boolean.TRUE);
                    }
                    break;
                }
                return b2.B;
            case 6:
                b2 b2Var2 = b2.B;
                f7 f7Var2 = (f7) this.CK;
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ || ((String) this.CL) == null || f7Var2.C3()) {
                    return b2Var2;
                }
                bh5 bh5Var = (bh5) this.CM;
                long jB = bh5Var.B.B();
                Long l = bh5Var.G;
                if (l != null && jB - l.longValue() < p80.j.P(bh8.D)) {
                    return b2Var2;
                }
                bh5Var.G = Long.valueOf(jB);
                kl klVar = (kl) this.CN;
                long j = bh8.D;
                b9.BF(klVar.F, null, 0, new kj(klVar, j, z ? (byte) 1 : (byte) 0), 3);
                if (f7Var2.BM.C(j)) {
                    return b2Var2;
                }
                this.CJ = true;
                return f7Var2.F6(new cp(f7Var2, this, (byte) 14)) == bVar7 ? bVar7 : b2Var2;
            case 7:
                b2 b2Var3 = b2.B;
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    objB = obj;
                } else {
                    Context context = (Context) this.CK;
                    this.CJ = true;
                    objB = hv.B(context, new g29.g(this, (byte) 5));
                    if (objB == bVar8) {
                        return bVar8;
                    }
                }
                PendingIntent pendingIntent = (PendingIntent) objB;
                if (pendingIntent == null || !((Boolean) ((p69.b) this.CL).invoke()).booleanValue()) {
                    return b2Var3;
                }
                ((p69.g) this.CM).invoke(pendingIntent);
                ((p69.b) ((c6) this.CN).getValue()).invoke();
                return b2Var3;
            case 8:
                b2 b2Var4 = b2.B;
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    String str2 = (String) this.CL;
                    if (str2 == null) {
                        return b2Var4;
                    }
                    Iterator it2 = ((List) this.CK).iterator();
                    int i = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i = -1;
                        } else if (!p70.q.H(((c4) it2.next()).getKey(), str2)) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        b8 b8Var = (b8) this.CM;
                        this.CJ = true;
                        j3.n nVar2 = b8.B5;
                        if (b8Var.B1(i, 0, this) == bVar9) {
                            return bVar9;
                        }
                    }
                }
                ((p69.b) this.CN).invoke();
                return b2Var4;
            case 9:
                p59.b bVar10 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    hkVar = (hk) this.CK;
                    objInvoke2 = obj;
                } else {
                    hk hkVar2 = (hk) this.CL;
                    p69.g gVar3 = ((hl) this.CM).CJ;
                    this.CK = hkVar2;
                    this.CJ = true;
                    objInvoke2 = gVar3.invoke(this);
                    if (objInvoke2 == bVar10) {
                        return bVar10;
                    }
                    hkVar = hkVar2;
                }
                g92.t tVar = (g92.t) objInvoke2;
                hkVar.C = tVar != null ? tVar.BZ((g92.r) this.CN) : 0;
                return b2.B;
            case 10:
                p59.b bVar11 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                b6 b6Var = (b6) ((p51.p) this.CN).getValue();
                String str3 = (String) this.CL;
                String str4 = (String) this.CK;
                String str5 = (String) this.CM;
                p79.v vVar = hj.B;
                Map mapSingletonMap = Collections.singletonMap("X-Frame-Asset-Token", str5);
                mapSingletonMap.getClass();
                p80.h hVar = p80.j.CG;
                p80.j jVar2 = new p80.j(p80.l.W(15, p80.m.SECONDS));
                d27.t tVar2 = new d27.t(b, b88, r10);
                this.CJ = true;
                Object objB2 = b6.B(b6Var, str3, str4, mapSingletonMap, jVar2, tVar2, this, 16);
                return objB2 == bVar11 ? bVar11 : objB2;
            case 11:
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    k58.bd bdVarB2 = p93.v.B2(h9.j.BX(new d67.l((fq) this.CK, (b1) this.CL, (fp) this.CM, b)), 1);
                    st stVar = new st((c6) this.CN, b100);
                    this.CJ = true;
                    if (bdVarB2.B(stVar, this) == bVar12) {
                        return bVar12;
                    }
                }
                return b2.B;
            case 12:
                p59.b bVar13 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    objB6 = obj;
                } else {
                    cg cgVar = (cg) this.CK;
                    String str6 = (String) this.CL;
                    this.CJ = true;
                    objB6 = c0.B6(cgVar, str6, null, new k00.cg(this, (byte) 8));
                    if (objB6 == bVar13) {
                        return bVar13;
                    }
                }
                if (((Boolean) objB6).booleanValue()) {
                    ((k54.p) this.CM).D((String) this.CN, false, false, false);
                }
                return b2.B;
            case 13:
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    hn hnVar = (hn) this.CK;
                    this.CJ = true;
                    hnVar.getClass();
                    if (hnVar.D(new k80.c(hnVar, this, (byte) 7)) == bVar14) {
                        return bVar14;
                    }
                }
                ((g1) this.CL).BH();
                d71.q qVar = (d71.q) this.CM;
                WebView webView = (WebView) this.CN;
                qVar.J(webView);
                webView.stopLoading();
                webView.loadUrl("about:blank");
                return b2.B;
            case 14:
                l7 l7Var = (l7) this.CK;
                p59.b bVar15 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    l7Var.C((String) this.CL);
                    z9.x xVar2 = (z9.x) this.CM;
                    z9.w wVar = z9.w.CJ;
                    d37.c0 c0Var = new d37.c0(l7Var, (c6) this.CN, b44);
                    this.CJ = true;
                    if (z9.c0.L(xVar2, wVar, c0Var, this) == bVar15) {
                        return bVar15;
                    }
                }
                return b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d72.q qVar2 = (d72.q) this.CK;
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    objD = obj;
                } else {
                    mc mcVar2 = qVar2.B;
                    String str7 = (String) this.CL;
                    String str8 = (String) this.CM;
                    String str9 = (String) this.CN;
                    kg kgVar = new kg(2, qVar2.G, null, "", "23f52e9f6e88", 0, (byte) 5);
                    this.CJ = true;
                    objD = mc.D(mcVar2, str7, str8, str9, kgVar, null, this, 16);
                    if (objD == bVar16) {
                        return bVar16;
                    }
                }
                d27.d dVar = (d27.d) objD;
                if (dVar != null) {
                    return new p51.k(new c2((String) this.CL), dVar);
                }
                return null;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                String str10 = (String) this.CL;
                bg bgVar = (bg) this.CK;
                b4 b4Var = bgVar.F;
                cf cfVar = bgVar.G;
                Object obj2 = p59.b.CF;
                try {
                    if (!this.CJ) {
                        p51.j.F(obj);
                        vc vcVar = bgVar.C;
                        c2 c2Var = new c2(str10);
                        dg dgVar = new dg((String) this.CM);
                        this.CJ = true;
                        objInvoke3 = vcVar.invoke(c2Var, dgVar, this);
                        if (objInvoke3 == obj2) {
                        }
                        return obj2;
                    }
                    p51.j.F(obj);
                    objInvoke3 = obj;
                    p69.g gVar4 = (p69.g) this.CN;
                    d27.g gVar5 = (d27.g) objInvoke3;
                    if (gVar5 instanceof d27.f) {
                        bgVar.D.invoke(new c2(str10), ((d27.f) gVar5).CG, gVar4.invoke(((d27.f) gVar5).CG));
                    }
                    obj2 = (d27.g) objInvoke3;
                    b4Var.remove(new c2(str10));
                    cfVar.P(cfVar.N() + 1);
                    return obj2;
                } catch (Throwable th) {
                    b4Var.remove(new c2(str10));
                    cfVar.P(cfVar.N() + 1);
                    throw th;
                }
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                gl glVar = ((cn) this.CK).M;
                q6 q6Var = (q6) this.CM;
                String str11 = (String) this.CL;
                k32.w wVar2 = str11 != null ? new k32.w(str11) : null;
                String str12 = (String) this.CN;
                k32.w wVar3 = str12 != null ? new k32.w(str12) : null;
                this.CJ = true;
                Object objInvoke6 = glVar.invoke(q6Var, wVar2, wVar3, this);
                return objInvoke6 == bVar17 ? bVar17 : objInvoke6;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p59.b bVar18 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                gl glVar2 = ((cn) this.CK).N;
                List list = (List) this.CM;
                String str13 = ((nd) this.CN).B;
                k32.w wVar4 = str13 != null ? new k32.w(str13) : null;
                String str14 = (String) this.CL;
                k32.w wVar5 = str14 != null ? new k32.w(str14) : null;
                this.CJ = true;
                Object objInvoke7 = glVar2.invoke(list, wVar4, wVar5, this);
                return objInvoke7 == bVar18 ? bVar18 : objInvoke7;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                mc mcVar3 = (mc) this.CK;
                String str15 = (String) this.CL;
                p59.b bVar19 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    mcVar = mcVar3;
                    objX5 = obj;
                } else {
                    gt gtVar = mcVar3.D;
                    c2 c2Var2 = new c2(str15);
                    String str16 = (String) this.CM;
                    d71.hq hqVar = new d71.hq(mcVar3, str15, b56);
                    this.CJ = true;
                    mcVar = mcVar3;
                    objX5 = gtVar.X5(c2Var2, str16, mcVar, hqVar, this);
                    if (objX5 == bVar19) {
                        return bVar19;
                    }
                }
                e81.k kVar3 = (e81.k) objX5;
                LinkedHashMap linkedHashMap = mcVar.B5;
                j4.b1 b1Var = mcVar.Z;
                Object obj3 = (m5) linkedHashMap.remove(new c2(str15));
                if (kVar3 == null) {
                    o80.k.X();
                    return null;
                }
                if (kVar3 instanceof e81.j) {
                    c2 c2Var3 = new c2(str15);
                    String str17 = ((e81.j) kVar3).B;
                    long j30 = mcVar.B6 + 1;
                    mcVar.B6 = j30;
                    b1Var.put(c2Var3, new m5(j30, str17));
                } else {
                    if (obj3 == null) {
                        obj3 = (m7) this.CN;
                    }
                    if (obj3 == null) {
                        b1Var.remove(new c2(str15));
                    } else {
                        b1Var.put(new c2(str15), obj3);
                    }
                    g35.h hVarL = e51.j.L(kVar3);
                    if (hVarL != null) {
                        mcVar.B8.C(hVarL);
                    }
                }
                return b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p59.b bVar20 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    cg cgVar2 = (cg) this.CK;
                    String strB = ((d73.b) this.CL).B.B();
                    p92.p pVar = (p92.p) this.CM;
                    p69.b bVar21 = (p69.b) this.CN;
                    this.CJ = true;
                    if (c0.CD(cgVar2, strB, pVar, 0, bVar21, null, this, 20) == bVar20) {
                        return bVar20;
                    }
                }
                return b2.B;
            case 21:
                p59.b bVar22 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX = h9.j.BX(new rk((p69.b) this.CK, (fh) this.CM, (ft) this.CN, (String) this.CL, (byte) 8));
                d27.t tVar3 = new d27.t((byte) 23, b88, r10);
                this.CJ = true;
                Object objB7 = p93.v.B7(cgVarBX, tVar3, this);
                return objB7 == bVar22 ? bVar22 : objB7;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                b2 b2Var5 = b2.B;
                d79.s sVar = (d79.s) this.CN;
                ArtifactAppActivity artifactAppActivity = (ArtifactAppActivity) this.CK;
                p59.b bVar23 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    objBX = obj;
                } else {
                    int i24 = ArtifactAppActivity.KV;
                    p90.b4 b4VarC = ((g12.j) artifactAppActivity.K7.getValue()).C();
                    d79.f fVar = new d79.f(artifactAppActivity, sVar, z10 ? 1 : 0);
                    this.CJ = true;
                    objBX = b9.BX(b4VarC, fVar, this);
                    if (objBX == bVar23) {
                        return bVar23;
                    }
                }
                if (((Boolean) objBX).booleanValue()) {
                    return b2Var5;
                }
                artifactAppActivity.setIntent(((Intent) this.CL).replaceExtras((Bundle) this.CM));
                artifactAppActivity.KR.setValue(sVar.C);
                b9.BF(z9.c0.G(artifactAppActivity), null, 0, new fr(artifactAppActivity, sVar, b88), 3);
                return b2Var5;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p59.b bVar24 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    z9.x lifecycle = ((z9.b4) this.CK).getLifecycle();
                    z9.w wVar6 = z9.w.CK;
                    d67.v vVar2 = new d67.v((d79.b2) this.CM, (Context) this.CN, (String) this.CL, b56);
                    this.CJ = true;
                    if (z9.c0.L(lifecycle, wVar6, vVar2, this) == bVar24) {
                        return bVar24;
                    }
                }
                return b2.B;
            case 24:
                String str18 = (String) this.CL;
                d79.b9 b9Var = (d79.b9) this.CK;
                p59.b bVar25 = p59.b.CF;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        String str19 = (String) this.CM;
                        b13.c4 c4Var = (b13.c4) this.CN;
                        this.CJ = true;
                        if (b9Var.G(str18, str19, c4Var, new d79.b6(b9Var, this)) == bVar25) {
                            return bVar25;
                        }
                    }
                    d9 d9VarD = b9Var.D();
                    String strK4 = d9VarD != null ? d9VarD.K4() : null;
                    if (strK4 != null ? strK4.equals(str18) : false) {
                        b9Var.H(null);
                        b9Var.X = null;
                    }
                    return b2.B;
                } catch (Throwable th2) {
                    d9 d9VarD2 = b9Var.D();
                    String strK5 = d9VarD2 != null ? d9VarD2.K4() : null;
                    if (strK5 != null ? strK5.equals(str18) : false) {
                        b9Var.H(null);
                        b9Var.X = null;
                    }
                    throw th2;
                }
            case 25:
                p59.b bVar26 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d79.cp cpVar = (d79.cp) this.CK;
                p93.p pVarB2 = e66.c.B(cpVar.C, (c84.h) this.CM, cpVar.H.F, (String) this.CL, false, null, null, new ml((AtomicBoolean) this.CN, b78), null, false, false, 1952);
                this.CJ = true;
                Object objCJ = bm.CJ(pVarB2, new c72.b9(this, (byte) 12));
                return objCJ == bVar26 ? bVar26 : objCJ;
            case 26:
                ks ksVar = (ks) this.CM;
                kx kxVar = (kx) this.CL;
                cj cjVar = (cj) kxVar.D;
                p59.b bVar27 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    objInvoke4 = obj;
                } else {
                    p69.g gVar6 = (p69.g) this.CK;
                    this.CJ = true;
                    objInvoke4 = gVar6.invoke(this);
                    if (objInvoke4 == bVar27) {
                        return bVar27;
                    }
                }
                if ((objInvoke4 instanceof d27.d) && ((LinkedHashMap) kxVar.Q).get(ksVar) == this.CN) {
                    cjVar.setValue(bs.B9((Set) cjVar.getValue(), ksVar));
                }
                return b2.B;
            case 27:
                b2 b2Var6 = b2.B;
                String str20 = (String) this.CL;
                mz mzVar = (mz) this.CK;
                p59.b bVar28 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!mzVar.S(str20)) {
                        pc pcVar = (pc) this.CM;
                        String str21 = pcVar.B;
                        boolean z11 = !pcVar.C;
                        this.CJ = true;
                        objV = mzVar.V(str20, str21, z11, this);
                        if (objV == bVar28) {
                            return bVar28;
                        }
                    }
                    return b2Var6;
                }
                objV = obj;
                d27.g gVar7 = (d27.g) objV;
                String str22 = (String) this.CN;
                if (gVar7 == null) {
                    o80.k.X();
                    return null;
                }
                if (!(gVar7 instanceof d27.f)) {
                    d27.d dVar2 = (d27.d) gVar7;
                    qc qcVarT = ((k01.b1) mzVar.CM).T(str22);
                    String str23 = "third_party";
                    if (!c68.q.D(str22)) {
                        String strB2 = c68.q.B(str22, qcVarT, false, null);
                        if (c68.q.C.contains(strB2)) {
                            str23 = "other";
                        } else if (!c68.q.D(strB2)) {
                            str23 = strB2;
                        }
                    }
                    mz.R("Failed to send Bell tool result for ".concat(str23), dVar2, g59.z.CH);
                }
                return b2Var6;
            case 28:
                p59.b bVar29 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.p pVar2 = (p93.p) this.CK;
                    j jVar3 = new j((d92.br) this.CL, (d92.bg) this.CM, (p69.g) this.CN, (byte) 9);
                    this.CJ = true;
                    if (pVar2.B(jVar3, this) == bVar29) {
                        return bVar29;
                    }
                }
                return b2.B;
            default:
                p59.b bVar30 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    objInvoke5 = obj;
                } else {
                    p69.g gVar8 = (p69.g) this.CK;
                    this.CJ = true;
                    objInvoke5 = gVar8.invoke(this);
                    if (objInvoke5 == bVar30) {
                        return bVar30;
                    }
                }
                if (((Boolean) objInvoke5).booleanValue() && ((k0) this.CL).XR()) {
                    ((k61.h) this.CM).B6(((g35.b) ((g35.j) ((c6) this.CN).getValue())).C(R.string._0_resource_name_obfuscated_res_0x7f140b43));
                }
                return b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(byte b, Serializable serializable, Object obj, Object obj2, String str) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CM = obj2;
        this.CL = str;
        this.CN = serializable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, Object obj2, Object obj3, String str, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CM = obj2;
        this.CN = obj3;
        this.CL = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(String str, Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = str;
        this.CK = obj;
        this.CM = obj2;
        this.CN = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
        this.CN = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b7 b7Var, f7 f7Var) {
        super(2, null);
        this.CH = (byte) 4;
        this.CM = b7Var;
        this.CN = f7Var;
    }
}
