package d71;

import android.webkit.WebView;
import j84.bt8;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final class gr extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(i75.c1 c1Var, Set set, boolean z, k34.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 8;
        this.CJ = c1Var;
        this.CK = set;
        this.CH = z;
        this.CL = bVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        switch (b) {
            case 0:
                gr grVar = new gr(this.CJ, obj3, obj2, fVar, (byte) 0);
                grVar.CH = ((Boolean) obj).booleanValue();
                return grVar;
            case 1:
                gr grVar2 = new gr((q) obj3, (d69.f0) obj2, (h9.c6) this.CJ, fVar);
                grVar2.CH = ((Boolean) obj).booleanValue();
                return grVar2;
            case 2:
                gr grVar3 = new gr(this.CJ, (d69.g1) obj3, (q) obj2, fVar);
                grVar3.CH = ((Boolean) obj).booleanValue();
                return grVar3;
            case 3:
                gr grVar4 = new gr((k61.cc) obj2, (h9.c6) this.CJ, (h9.c6) obj3, fVar);
                grVar4.CH = ((Boolean) obj).booleanValue();
                return grVar4;
            case 4:
                return new gr(this.CH, (d3.g) obj3, (String) obj2, (h9.c6) this.CJ, fVar);
            case 5:
                gr grVar5 = new gr(obj3, obj2, this.CH, fVar, (byte) 5);
                grVar5.CJ = obj;
                return grVar5;
            case 6:
                gr grVar6 = new gr(this.CJ, obj3, obj2, fVar, (byte) 6);
                grVar6.CH = ((Boolean) obj).booleanValue();
                return grVar6;
            case 7:
                gr grVar7 = new gr(this.CJ, obj3, obj2, fVar, (byte) 7);
                grVar7.CH = ((Boolean) obj).booleanValue();
                return grVar7;
            case 8:
                return new gr((i75.c1) this.CJ, (Set) obj3, this.CH, (k34.b) obj2, fVar);
            case 9:
                gr grVar8 = new gr(this.CJ, obj3, obj2, fVar, (byte) 9);
                grVar8.CH = ((Boolean) obj).booleanValue();
                return grVar8;
            case 10:
                gr grVar9 = new gr((p69.g) obj3, (h9.c6) this.CJ, (m1.bh[]) obj2, fVar);
                grVar9.CH = ((Boolean) obj).booleanValue();
                return grVar9;
            case 11:
                gr grVar10 = new gr(this.CJ, obj3, obj2, fVar, (byte) 11);
                grVar10.CH = ((Boolean) obj).booleanValue();
                return grVar10;
            default:
                gr grVar11 = new gr(obj3, obj2, this.CH, fVar, (byte) 12);
                grVar11.CJ = obj;
                return grVar11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        hd hdVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        Object obj2 = this.CK;
        Object obj3 = this.CL;
        p58.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        byte b44 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        int i = 2;
        byte b56 = 1;
        switch (b) {
            case 0:
                h9.c6 c6Var = (h9.c6) obj2;
                boolean z = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (!z) {
                        return b2Var;
                    }
                    h9.c6 c6Var2 = (h9.c6) this.CJ;
                    List list = h0.D;
                    ((p69.b) c6Var2.getValue()).invoke();
                    ((p69.b) c6Var.getValue()).invoke();
                    p93.b5 b5Var = new p93.b5(h9.j.BX(new gq((h9.c6) obj3, b44)), new d55.t((byte) 19, i, objArr5 == true ? 1 : 0), b56);
                    d55.t tVar = new d55.t((byte) 20, i, objArr4 == true ? 1 : 0);
                    this.CH = z;
                    this.CG = true;
                    if (p93.v.B7(b5Var, tVar, this) == bVar) {
                        return bVar;
                    }
                }
                List list2 = h0.D;
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 1:
                q qVar = (q) obj2;
                d69.f0 f0Var = (d69.f0) obj3;
                boolean z8 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return obj;
                }
                WebView webView = (WebView) qVar.B.K3.getValue();
                if (webView == null) {
                    return Boolean.FALSE;
                }
                if (f0Var.B8(d69.n.CL)) {
                    str = "(() => {\n  const frame = document.querySelector(\"#frame-content.ready\"), page = frame?.contentWindow;\n  if (!page) return false;\n  let holds = false;\n  const hear = ({ source, data }) => { if (source === page && data?.__frame_draft === true) holds = true; };\n  window.__claudeAppDraftAnswer?.();\n  window.__claudeAppDraftAnswer = () => (removeEventListener(\"message\", hear), holds);\n  addEventListener(\"message\", hear);\n  if (false) frame.blur();\n  page.postMessage({ __frame_draft_ask: true, leaving: false }, \"*\");\n  return true;\n})()";
                } else {
                    str = null;
                    if (((Boolean) ((h9.c6) this.CJ).getValue()).booleanValue() && !p70.q.H(f0Var.T(), Boolean.FALSE)) {
                        str = "(() => {\n  const frame = document.querySelector(\"#frame-content.ready\"), page = frame?.contentWindow;\n  if (!page) return false;\n  let holds = false;\n  const hear = ({ source, data }) => { if (source === page && data?.__frame_draft === true) holds = true; };\n  window.__claudeAppDraftAnswer?.();\n  window.__claudeAppDraftAnswer = () => (removeEventListener(\"message\", hear), holds);\n  addEventListener(\"message\", hear);\n  if (true) frame.blur();\n  page.postMessage({ __frame_draft_ask: true, leaving: false }, \"*\");\n  return true;\n})()";
                    }
                }
                p80.h hVar = p80.j.CG;
                long jW = p80.l.W(1, p80.m.SECONDS);
                ks ksVar = new ks(qVar, webView, z8, str);
                this.CH = z8;
                this.CG = true;
                Object objC2 = p90.b9.C2(jW, ksVar, this);
                return objC2 == bVar ? bVar : objC2;
            case 2:
                d69.g1 g1Var = (d69.g1) obj2;
                Object obj4 = this.CJ;
                boolean z10 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (!z10) {
                        return b2Var;
                    }
                    long j = rh.F;
                    this.CH = z10;
                    this.CG = true;
                    if (p90.b9.W(j, this) == bVar) {
                        return bVar;
                    }
                }
                if (obj4 != g1Var.K3.getValue()) {
                    return b2Var;
                }
                q qVar2 = (q) obj3;
                WebView webView2 = (WebView) obj4;
                k84.b9 b9Var = webView2 instanceof k84.b9 ? (k84.b9) webView2 : null;
                if (b9Var != null && (hdVar = qVar2.M) != null && hdVar.C == b9Var) {
                    b9Var.KX = null;
                    hdVar.C = null;
                    hdVar.D = null;
                }
                qVar2.Q(null, webView2);
                d69.g1.L(g1Var, c70.hj.POLICY_BLOCKED, null, null, null, 28);
                return b2Var;
            case 3:
                k61.cc ccVar = (k61.cc) obj3;
                boolean z11 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (!z11) {
                        return b2Var;
                    }
                    if (ccVar.BD()) {
                        this.CH = z11;
                        this.CG = true;
                        if (k61.ch.B(ccVar, false, this) == bVar) {
                            return bVar;
                        }
                    }
                }
                if (!((Boolean) ((p69.b) ((h9.c6) this.CJ).getValue()).invoke()).booleanValue()) {
                    return b2Var;
                }
                ccVar.B6((String) ((h9.c6) obj2).getValue());
                return b2Var;
            case 4:
                String str2 = (String) obj3;
                h9.c6 c6Var3 = (h9.c6) this.CJ;
                try {
                    if (this.CG) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        if (this.CH) {
                            Float f = new Float(1.0f);
                            d3.ck ckVar = e40.d.B;
                            this.CG = true;
                            if (d3.g.C((d3.g) obj2, f, ckVar, null, null, this, 12) == bVar) {
                                return bVar;
                            }
                        }
                    }
                    c6Var3.setValue(str2 != null ? new k32.d7(str2) : null);
                    return b2Var;
                } catch (Throwable th) {
                    c6Var3.setValue(str2 != null ? new k32.d7(str2) : null);
                    throw th;
                }
            case 5:
                f07.br brVar = (f07.br) obj2;
                f07.bl blVar = (f07.bl) this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                d54.d1 d1VarF = g10.b.F(new e99.br(brVar, blVar, (byte) 29));
                f07.bf bfVar = new f07.bf(brVar, blVar, (p90.b8) obj3, this.CH);
                this.CJ = null;
                this.CG = true;
                return d1VarF.B(bfVar, this) == bVar ? bVar : b2Var;
            case 6:
                f0.b8 b8Var = (f0.b8) this.CJ;
                boolean z12 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (z12) {
                        return b2Var;
                    }
                    h34.cm cmVar = new h34.cm((byte) 18);
                    this.CH = z12;
                    this.CG = true;
                    if (h9.j.B7(getContext()).BT(cmVar, this) == bVar) {
                        return bVar;
                    }
                }
                if (b8Var.P.G()) {
                    return b2Var;
                }
                ((h9.cq) obj2).setValue(Boolean.valueOf(((h9.cf) b8Var.G.CH).N() == ((h35.cd) obj3).B));
                return b2Var;
            case 7:
                boolean z13 = this.CH;
                p51.j.F(obj);
                if (this.CG || z13) {
                    return b2Var;
                }
                p69.g gVar = (p69.g) this.CJ;
                ((h82.dj) obj2).K.F(((h81.j) ((h88.bv) obj3)).B.B);
                this.CH = z13;
                this.CG = true;
                return gVar.invoke(this) == bVar ? bVar : b2Var;
            case 8:
                i75.c1 c1Var = (i75.c1) this.CJ;
                p51.j.F(obj);
                if (!this.CG) {
                    e81.jk jkVar = c1Var.CM;
                    boolean z14 = this.CH;
                    this.CG = true;
                    e81.f7 f7Var = (e81.f7) jkVar;
                    f7Var.getClass();
                    obj = f7Var.D1((Set) obj2, z14, new e73.c(f7Var, this, (byte) 5));
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                d27.g gVar2 = (d27.g) obj;
                k34.b bVar2 = (k34.b) obj3;
                if (gVar2 == null) {
                    o80.k.X();
                    return null;
                }
                if (gVar2 instanceof d27.f) {
                    c84.d6 d6Var = (c84.d6) ((d27.f) gVar2).CG;
                    c1Var.Q7();
                    Set set = d6Var.C;
                    if (set == null) {
                        set = p52.bc_.CF;
                    }
                    c1Var.KN.G(set.isEmpty() ? new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140c5a), k42.p.CH, null, null, 0, 28) : new k42.l(bVar2.CN, set.size(), null, 0, null, 28));
                }
                return b2Var;
            case 9:
                i97.l4 l4Var = (i97.l4) obj2;
                boolean z15 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                i97.q1 q1Var = (i97.q1) this.CJ;
                if (q1Var != null && q1Var.HL(z15) && z15 && ((l4Var == null || !((Boolean) l4Var.BH.getValue()).booleanValue()) && l4Var != null)) {
                    l4Var.G();
                }
                if (z15) {
                    return b2Var;
                }
                this.CH = z15;
                this.CG = true;
                return ((i97.q7) obj3).D(this) == bVar ? bVar : b2Var;
            case 10:
                h9.c6 c6Var4 = (h9.c6) this.CJ;
                boolean z16 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    h9.b7 b7Var = bt8.B;
                    c6Var4.setValue(Boolean.FALSE);
                    if (!z16) {
                        return b2Var;
                    }
                    j84.c cVar = new j84.c((m1.bh[]) obj3, (byte) 11);
                    this.CH = z16;
                    this.CG = true;
                    if (j84.p8.F((p69.g) obj2, cVar, this) == bVar) {
                        return bVar;
                    }
                }
                h9.b7 b7Var2 = bt8.B;
                c6Var4.setValue(Boolean.TRUE);
                return b2Var;
            case 11:
                h9.c6 c6Var5 = (h9.c6) this.CJ;
                boolean z17 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (!z17) {
                        c6Var5.setValue(Boolean.TRUE);
                    }
                    p70.b2 b2Var2 = new p70.b2();
                    long j30 = z17 ? k67.fj.B : p80.j.CH;
                    k51.f8 f8Var = new k51.f8(obj2, obj3, (Object) b2Var2, (byte) 8);
                    this.CH = z17;
                    this.CG = true;
                    if (p90.b9.C2(j30, f8Var, this) == bVar) {
                        return bVar;
                    }
                }
                c6Var5.setValue(Boolean.FALSE);
                return b2Var;
            default:
                k88.f fVar2 = (k88.f) obj3;
                k88.j jVar = (k88.j) obj2;
                g12.j jVar2 = jVar.D;
                p90.b8 b8Var2 = (p90.b8) this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return obj;
                }
                p90.b9.BF(b8Var2, jVar2.C(), 0, new k88.g(fVar2, fVar, objArr3 == true ? 1 : 0), 2);
                if (fVar2.D) {
                    p90.b9.BF(b8Var2, jVar2.C(), 0, new k88.g(fVar2, objArr2 == true ? 1 : 0, b56), 2);
                }
                p90.b4 b4VarC = jVar2.C();
                d37.fk fkVar = new d37.fk((Object) jVar, (Object) fVar2, this.CH, (p58.f) (objArr == true ? 1 : 0), (byte) 28);
                this.CJ = null;
                this.CG = true;
                Object objBX = p90.b9.BX(b4VarC, fkVar, this);
                return objBX == bVar ? bVar : objBX;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(boolean z, d3.g gVar, String str, h9.c6 c6Var, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 4;
        this.CH = z;
        this.CK = gVar;
        this.CL = str;
        this.CJ = c6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(p69.g gVar, h9.c6 c6Var, m1.bh[] bhVarArr, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 10;
        this.CK = gVar;
        this.CJ = c6Var;
        this.CL = bhVarArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(q qVar, d69.f0 f0Var, h9.c6 c6Var, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 1;
        this.CK = qVar;
        this.CL = f0Var;
        this.CJ = c6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(k61.cc ccVar, h9.c6 c6Var, h9.c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 3;
        this.CL = ccVar;
        this.CJ = c6Var;
        this.CK = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(Object obj, d69.g1 g1Var, q qVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 2;
        this.CJ = obj;
        this.CK = g1Var;
        this.CL = qVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr(Object obj, Object obj2, Object obj3, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr(Object obj, Object obj2, boolean z, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
        this.CH = z;
    }
}
