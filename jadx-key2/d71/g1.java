package d71;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.ServiceWorkerController;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d54.bd4;
import d54.sm;
import d54.ss;
import d54.zc;
import d98.df5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g1 {
    public static final d69.b2 B = new d69.b2(0, false, false, false, false);
    public static volatile i9.d C;
    public static volatile i9.d D;

    public static final void B(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1811636292);
        boolean z = false;
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, false, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400c2, bfVar);
            g51.h.B(bfVar, d5.t.R(k1.d.F(n1.x.B(j6.s.CF, (p69.g) g51.r.C(bfVar, bfVar.L(strS), new d55.hz(strS, (byte) 15))), (p69.g) g51.r.C(bfVar, false, new qs((byte) 12)))), e4.z.D(j6.c.CF, false));
            g86.w.C(strS, null, false, null, null, g86.b6.H, null, null, null, 1, null, null, null, bVar, bfVar, 805502976, (iG7 << 6) & 7168, 7638);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.v(bVar, z, i, (byte) 10);
        }
    }

    public static final void B0(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(644638355);
        if (g51.d.J9(bfVar, g51.d.P(bfVar, wVar, i, 0, i))) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402b9, bfVar);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
            h0.kt.C(strS, n1.x.C(e4.q.B9(e4.dn.H(wVar, 1.0f), 16.0f, 8.0f, 16.0f, 4.0f), false, (p69.g) g51.r.C(bfVar, false, new fb((byte) 18))), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.cc(wVar, i, (byte) 9);
        }
    }

    public static final void B1(final d69.bl blVar, final j6.w wVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1154361201);
        int iV = g51.d.V(bfVar, wVar, i, g51.d.H4(bfVar, blVar, i, i));
        final byte b = 1;
        if (g51.d.J6(bfVar, iV)) {
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
            long jBQ = j93.b4.B(bfVar).B.BQ();
            final byte b44 = 0;
            if (d2.fn.X(blVar.K2) != 1) {
                bfVar.CD(-228236542);
                if (blVar.K1 != null) {
                    bfVar.CD(-228194227);
                    pk.C(R.string._0_resource_name_obfuscated_res_0x7f140205, blVar.K1, bsVar, jBQ, wVar, new o5.m(3), bfVar, (iV << 9) & 57344, 0);
                    ctVarB5 = ss.F(bfVar, false, false);
                    if (ctVarB5 == null) {
                        return;
                    } else {
                        jVar = new p69.j() { // from class: d71.f2
                            @Override // p69.j
                            public final Object invoke(Object obj, Object obj2) {
                                byte b56 = b44;
                                p51.b2 b2Var = p51.b2.B;
                                int i39 = i;
                                j6.w wVar2 = wVar;
                                d69.bl blVar2 = blVar;
                                h9.m mVar2 = (h9.m) obj;
                                ((Integer) obj2).getClass();
                                switch (b56) {
                                    case 0:
                                        g1.B1(blVar2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                        break;
                                    default:
                                        g1.B1(blVar2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                        break;
                                }
                                return b2Var;
                            }
                        };
                    }
                } else {
                    h0.ct.B4(bfVar, -228067375, false, false);
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140204;
                }
                ctVarB5.F = jVar;
            }
            bfVar.CD(1239560568);
            bfVar.Z(false);
            i24 = R.string._0_resource_name_obfuscated_res_0x7f140206;
            h0.kt.C(g35.f.S(i24, bfVar), wVar, jBQ, null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar, bfVar, iV & 112, 0, 130040);
        } else {
            bfVar.C4();
        }
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jVar = new p69.j() { // from class: d71.f2
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b56 = b;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    j6.w wVar2 = wVar;
                    d69.bl blVar2 = blVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b56) {
                        case 0:
                            g1.B1(blVar2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            g1.B1(blVar2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    public static final void B2(String str, mw mwVar, d69.b2 b2Var, boolean z, boolean z8, p69.b bVar, p69.b bVar2, j6.w wVar, k61.cp cpVar, b19.f fVar, p69.j jVar, boolean z10, h9.m mVar, int i, int i24) {
        boolean z11;
        float f;
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-25993938);
        byte b = 0;
        int iG3 = g51.d.G3(bfVar, fVar, i, 0, g51.d.J0(bfVar, cpVar, i, 0, g51.d.F4(bfVar, wVar, i, 0, g51.d.GQ(bfVar, bVar2, i, g51.d.GM(bfVar, bVar, i, g51.d.CC(bfVar, z8, i, g51.d.BV(bfVar, z, i, g51.d.HB(bfVar, b2Var, i, g51.d.H7(bfVar, mwVar, i, g51.d.F(bfVar, str, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.N(jVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.M(z10) ? 32 : 16;
        }
        if ((iG3 & 306783379) == 306783378) {
            z11 = (i39 & 19) != 18;
        }
        if (bfVar.C1(z11, iG3 & 1)) {
            j93.b3 b3Var = j93.b4.B;
            long jDT = j93.b4.B(bfVar).B.DT();
            if (b2Var != null) {
                f = !b2Var.B ? 0.0f : 0.1f;
            }
            d3.j jVarC = d2.f8.C(k3.b1.D(jDT, f), d3.h.B7(250, 0, j93.cp.Q, 2), "bar tint", bfVar, 384, 8);
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.ds dsVar = e4.cx.F(bfVar).P;
            j93.b1 b1Var = j93.b4.D;
            j6.j jVar2 = bfVar.Q(m4.cm.N) == o6.r.CG ? j6.b.F : j6.b.D;
            j6.l lVar = j6.c.JZ;
            g51.h.B(bfVar, e4.q.BB(k0.l.G(e4.dn.H(wVar, 1.0f), (p69.g) g51.r.C(bfVar, bfVar.L(jVarC) | bfVar.L(dsVar), new hq(dsVar, jVarC, (byte) 10))), 16.0f, 0.0f, 8.0f, 0.0f, 10), e4.dc.B(e4.q.B, lVar, bfVar, 48));
            if (jVar == null) {
                bfVar.CD(1394638547);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(1394638548);
                dVarG = i9.k.G(-618765114, new mj(jVar, b), bfVar);
                bfVar.Z(false);
            }
            bfVar.CD(1984656297);
            float fC = d26.g.C((o6.d) bfVar.Q(m4.cm.H), j93.b4.D(bfVar).W.B.R.B.D, 8.0f, 0.0f);
            bfVar.Z(false);
            j6.k kVar = j6.c.K1;
            if (1.0f <= 0.0d) {
                e5.b.B("invalid weight; must be greater than zero");
            }
            e4.cj cjVar = new e4.cj(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            j6.w wVarB6 = j6.s.CF;
            if (z10) {
                bfVar.CD(1984668450);
                if (!com.anthropic.claude.ui.utils.motion.c.B(bfVar)) {
                    wVarB6 = e4.q.B6(d2.r.W(k56.cr.BK(wVarB6, 13.0f, 13.0f, 13.0f, 13.0f), j93.cp.K, 2), 13.0f);
                }
            } else {
                bfVar.CD(1984669146);
            }
            bfVar.Z(false);
            f07.x.F(dVarG, n1.x.C(e4.dn.M(cjVar.TS(wVarB6), ((o6.h) h0.ct.N(g86.b3.H.C(bfVar), new o6.h(48.0f))).CF, 0.0f, 2), false, (p69.g) g51.r.C(bfVar, false, new fb((byte) 15))), 0, fC, 8.0f, 0.0f, lVar, null, null, kVar, false, null, null, i9.k.G(1685265485, new d48.c((Object) str, (Object) b1Var, (Object) jVar2, (Object) b2Var, (Object) mwVar, (byte) 9), bfVar), bfVar, 807100416, 3072, 7556);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV;
            if (b2Var != null) {
                cfVar.B = b2Var;
            }
            L(b2Var != null, i9.k.G(1352725675, new d37.fn(cfVar, b2Var, bVar, (byte) 21), bfVar), bfVar, 390);
            L(z, i9.k.G(1978511010, new mk(z8, z, (Object) bVar2, (Object) cpVar, (byte) 0), bfVar), bfVar, ((iG3 >> 6) & 112) | 390);
            if (fVar != null) {
                bfVar.CD(1396991944);
                L(fVar.CF, i9.k.G(-1644458755, new b63.g(fVar, (byte) 19), bfVar), bfVar, 390);
                M(g98.d.F.S, R.string._0_resource_name_obfuscated_res_0x7f1403b7, true, (p69.b) fVar.CJ, null, bfVar, 384, 16);
                bfVar.Z(false);
            } else {
                bfVar.CD(1397307152);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.bd(str, mwVar, b2Var, z, z8, bVar, bVar2, wVar, cpVar, fVar, jVar, z10, i, i24);
        }
    }

    public static final void B3(nq nqVar, boolean z, i9.d dVar, h9.m mVar, int i) {
        float fMin;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2082275661);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, dVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, nqVar, i, i))))) {
            l07.g gVar = (l07.g) nqVar.B.getValue();
            k2.f fVar = (k2.f) bfVar.Q(k67.g8.B);
            boolean z8 = bfVar.Q(m4.cm.N) == o6.r.CG;
            int iB = (int) (((m4.dt) bfVar.Q(m4.cm.X)).B() >> 32);
            o6.d dVar2 = (o6.d) bfVar.Q(m4.cm.H);
            if (fVar != null) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.H() >> 32));
                if (!z8) {
                    fIntBitsToFloat = iB - fIntBitsToFloat;
                }
                fMin = dVar2.D3(fIntBitsToFloat);
            } else {
                fMin = Math.min((dVar2.D1(iB) / 2.0f) + 0.0f, 440.0f);
            }
            h9.j.C(l07.j.F.B(Boolean.valueOf(z)), i9.k.G(235581939, new df(gVar, z, fMin, dVar), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.r((Object) nqVar, z, (Object) dVar, i, (byte) 3);
        }
    }

    public static final void B4(String str, String str2, p69.b bVar, int i, int i24, h9.m mVar, int i39) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(203808968);
        int iD3 = g51.d.D3(bfVar, i24, i39, 0, g51.d.CL(bfVar, i, i39, 0, g51.d.GF(bfVar, bVar, i39, g51.d.BC(bfVar, false, i39, g51.d.V(bfVar, str2, i39, g51.d.F(bfVar, str, i39, i39))))));
        if (g51.d.J5(bfVar, iD3)) {
            j6.w wVarB7 = e4.q.B7(j6.s.CF, 24.0f, 16.0f);
            byte b = 9;
            if (((o6.d) bfVar.Q(m4.cm.H)).D7() > 1.3f) {
                bfVar.CD(-1410508413);
                g51.h.B(bfVar, wVarB7, e4.b5.B(new e4.m(16.0f, true, new f62.bs(b)), j6.c.K1, bfVar, 6));
                h0.D(str, str2, null, Integer.MAX_VALUE, 0, null, bfVar, (iD3 & 14) | 3072 | (iD3 & 112), 52);
                B(bVar, bfVar, (iD3 >> 6) & 126);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1410319468);
                int i100 = iD3 >> 3;
                h0.D(str, str2, ss.C(bfVar, wVarB7, e4.dc.B(new e4.m(16.0f, true, new f62.bs(b)), j6.c.JZ, bfVar, 54), 1.0f, true), i, i24, null, bfVar, (i100 & 7168) | (iD3 & 126) | (i100 & 57344), 32);
                B(bVar, bfVar, (iD3 >> 6) & 126);
                bfVar.Z(true);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new rv(str, str2, bVar, i, i24, i39);
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0374  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f6  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n7 B5(Context context, d68.fc fcVar, q qVar, mg mgVar, boolean z, g56.k kVar, p69.b bVar, p69.b bVar2) {
        boolean z8;
        boolean z10;
        boolean z11;
        Set setB6;
        boolean z12;
        d70.bw bwVar;
        hd hdVar;
        String str;
        String strW;
        j83.h0 h0Var;
        d68.bg bgVar = d68.bg.LeaveLosesWork;
        d68.bg bgVar2 = d68.bg.AskClaude;
        d68.bg bgVar3 = d68.bg.PlanOffer;
        d68.bg bgVar4 = d68.bg.VoiceCall;
        d68.bg bgVar5 = d68.bg.ContactPick;
        d69.g1 g1Var = qVar.B;
        d69.g2.C = g1Var;
        g59.b1.B("building", "viewer_phase");
        int i = 0;
        if (!k84.gn.G(context)) {
            k84.k kVar2 = new k84.k(new MutableContextWrapper(context), z);
            k84.b9 b9Var = (k84.b9) k84.r.G("ArtifactViewerSheet", new d68.k5((Object) kVar2, (Object) qVar, (byte) 28));
            if (b9Var != null) {
                int i24 = Build.VERSION.SDK_INT;
                fn flVar = (i24 < 29 || b9Var.getContext() != kVar2) ? new fl(z) : new fm(kVar2);
                b9Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                byte b = 0;
                b9Var.setBackgroundColor(0);
                b9Var.setLayerType(2, null);
                if (i24 >= 29) {
                    b9Var.addOnAttachStateChangeListener(new qj(b9Var));
                }
                d70.c1 c1Var = qVar.Z;
                if (c1Var != null) {
                    b9Var.addOnAttachStateChangeListener(new kk(c1Var, b));
                }
                WebSettings settings = b9Var.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setDomStorageEnabled(true);
                qVar.P.getClass();
                String userAgentString = settings.getUserAgentString();
                qVar.P.getClass();
                settings.setUserAgentString(userAgentString + " ClaudeAndroid/1.261211.51");
                qVar.P.getClass();
                k84.bk.H(settings);
                fb fbVar = new fb((byte) 13);
                try {
                    ServiceWorkerController serviceWorkerControllerC = b98.r.C("MULTI_PROFILE") ? b97.h.F(b9Var).C() : ServiceWorkerController.getInstance();
                    serviceWorkerControllerC.getClass();
                    serviceWorkerControllerC.setServiceWorkerClient(new k84.fr(fbVar));
                    z8 = true;
                } catch (RuntimeException e) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.L(e, "Could not refuse service workers", g59.z.CG, 8);
                    z8 = false;
                }
                qVar.B3 = z8;
                b9Var.setWebViewClient(mgVar);
                byte b44 = 21;
                d55.kv kvVar = qVar.J != null ? new d55.kv(bVar2, g1Var, b9Var, b44) : null;
                d68.bm bmVar = fcVar.C;
                d55.kv kvVar2 = new d55.kv((Object) g1Var, (Object) b9Var, (Object) qVar, (byte) 22);
                boolean z13 = fcVar.D != null;
                if (b98.r.C("WEB_MESSAGE_LISTENER") && b98.r.C("DOCUMENT_START_SCRIPT")) {
                    Set setB1 = p52.v.B1("https://" + bmVar.K0);
                    b97.h.D(b9Var, "artifactChromeState", setB1, new b20.g(bmVar, kvVar2, new c84.d(new p70.b7(), (byte) 3), kvVar));
                    b97.h.B(b9Var, z13 ? "(() => {\n  if (window.top !== window) return;\n  const name = Array.from(crypto.getRandomValues(new Uint32Array(2)), (n) => n.toString(36)).join(\"\");\n  const send = (data) => {\n    if (typeof artifactChromeState !== \"object\") return false;\n    let body;\n    try {\n      body = JSON.stringify(data);\n    } catch (e) {\n      return false;\n    }\n    artifactChromeState.postMessage(body);\n    return true;\n  };\n  const announce = () => send({ __frame_chrome_state: true, state: \"document_start\", __frame_document: name });\n  let announced = announce();\n  window.addEventListener(\"message\", (event) => {\n    if (event.source !== window || event.origin !== location.origin) return;\n    const data = event.data;\n    if (!data || data.__frame_chrome_state !== true || data.state === \"document_start\") return;\n    announced = announced || announce();\n    send(data.state === \"invite_hold\" ? { ...data, __frame_document: name } : data);\n  });\n})();" : "(() => {\n  if (window.top !== window) return;\n  window.addEventListener(\"message\", (event) => {\n    if (event.source !== window || event.origin !== location.origin) return;\n    const data = event.data;\n    if (!data || data.__frame_chrome_state !== true) return;\n    if (typeof artifactChromeState !== \"object\") return;\n    let body;\n    try {\n      body = JSON.stringify(data);\n    } catch (e) {\n      return;\n    }\n    artifactChromeState.postMessage(body);\n  });\n})();", setB1);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (h0Var = g1Var.LS) != null) {
                    d68.bm bmVar2 = fcVar.C;
                    d55.kv kvVar3 = new d55.kv((Object) g1Var, (Object) b9Var, (Object) h0Var, (byte) 23);
                    b9Var.setFilterTouchesWhenObscured(true);
                    Set setB2 = p52.v.B1("https://" + bmVar2.K0);
                    b97.h.D(b9Var, "artifactEditorLine", setB2, new b15.d(bmVar2, kvVar3, b44));
                    b97.h.B(b9Var, "(() => {\n  if (window.top !== window) return;\n  const tell = (body) => typeof artifactEditorLine === \"object\" && (artifactEditorLine.postMessage(body), true);\n  let announced = tell(\"\"), ready = {}, access = {};\n  window.addEventListener(\"message\", (event) => {\n    if (event.source !== window || event.origin !== location.origin) return;\n    const data = event.data;\n    if (!data || data.__frame_chrome_state !== true) return;\n    if (data.state === \"resident\" && data.op === \"ready\") ready = data;\n    if (data.state === \"access\") access = data;\n    const caps = (document.documentElement.dataset.hostcaps ?? \"\").split(\" \");\n    if (ready.talk === true && access.mayTalk === true && !caps.includes(\"no-incognito-chat\")) {\n      window.postMessage({ __frame_chrome: true, cmd: \"hostcaps\", caps: [...caps, \"no-incognito-chat\"] }, location.origin);\n    }\n    if (![\"access\", \"title\", \"chrome\", \"version\", \"resident\"].includes(data.state)) return;\n    announced = announced || tell(\"\");\n    tell(JSON.stringify(data));\n  });\n})();", setB2);
                }
                boolean zC = b98.r.C("MUTE_AUDIO");
                Set setB5 = qVar.C;
                if (!zC) {
                    setB5 = p52.bs.B5(p52.bs.B5(setB5, d68.bg.ReadAloudButton), bgVar4);
                }
                if (Build.VERSION.SDK_INT >= 34) {
                    z11 = ((Boolean) k84.f7.D.getValue()).booleanValue();
                }
                if (z10) {
                    d68.bg bgVar6 = d68.bg.UnderTheBar;
                    if (z11) {
                        bgVar6 = null;
                    }
                    d68.bg bgVar7 = qVar.B0 ? null : bgVar5;
                    d68.bg bgVar8 = d68.bg.KeptCopy;
                    if (!qVar.Q.G()) {
                        bgVar8 = null;
                    }
                    setB6 = p52.bs.B6(setB5, p52.bs.BD(bgVar6, bgVar7, bgVar8));
                } else {
                    setB6 = p52.bc_.CF;
                }
                if (!setB6.contains(bgVar3) && !setB6.contains(bgVar5)) {
                    z12 = setB6.contains(bgVar2);
                }
                j1 j1Var = new j1(i, qVar.F, null, "", "4f33987764dd", 0, (byte) 8);
                j1 j1Var2 = new j1(0 == true ? 1 : 0, qVar.F, null, "", "91c768cd0c34", 0, (byte) 9);
                b19.f fVar = new b19.f();
                fVar.CF = z12;
                fVar.CH = j1Var;
                fVar.CJ = j1Var2;
                hq hqVar = new hq(g1Var, fVar, (byte) 6);
                b9Var.setOnTouchListener(!z12 ? new q5(ViewConfiguration.get(b9Var.getContext()).getScaledTouchSlop(), ViewConfiguration.getLongPressTimeout(), hqVar, new d68.k5((Object) g1Var, (Object) b9Var, (byte) 29)) : new q5(ViewConfiguration.get(b9Var.getContext()).getScaledTouchSlop(), ViewConfiguration.getLongPressTimeout(), hqVar, new d67.l((Object) g1Var, (Object) b9Var, (Object) fVar, (byte) 21)));
                kj kjVar = new kj(qVar, b9Var, (byte) 0);
                b2 b2Var = new b2(b9Var, fcVar.C, g1Var);
                if (!setB6.contains(bgVar4)) {
                    b2Var = null;
                }
                b9Var.setWebChromeClient(new hz(kjVar, bVar, b2Var, new d55.kv((Object) g1Var, (Object) b9Var, (Object) fcVar, (byte) 20), new hq(g1Var, b9Var, (byte) 5)));
                d68.bm bmVar3 = fcVar.C;
                if (b98.r.C("DOCUMENT_START_SCRIPT")) {
                    char c = 3;
                    if (!(flVar instanceof fm)) {
                        c = 1;
                        if (((fl) flVar).B) {
                            c = 2;
                        }
                    }
                    Context context2 = b9Var.getContext();
                    context2.getClass();
                    String strC = g30.g.C(context2);
                    if (c == 1) {
                        str = "light";
                    } else if (c != 2) {
                        str = null;
                        if (c != 3) {
                            throw null;
                        }
                    } else {
                        str = "dark";
                    }
                    String strN = str != null ? ss.N(", mode: \"", str, "\"") : null;
                    if (strN == null) {
                        strN = "";
                    }
                    String strConcat = ", locale: ".concat(f04.f1.BB(strC));
                    String str2 = kVar == g56.k.SYSTEM ? ", font: \"system\"" : "";
                    if (setB6.isEmpty()) {
                        strW = d98.fq.B5("window.claudeDesktopArtifactPane = { embedded: true", strN, strConcat, str2, " };");
                    } else {
                        p61.c cVar = d68.bg.L9;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : cVar) {
                            if (setB6.contains((d68.bg) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        strW = j7.b.W(d2.fn.P("window.claudeDesktopArtifactPane = { embedded: true", strN, ", chrome: \"none\", hostcaps: \"", p52.b2.C9(arrayList, " ", null, null, new d55.m6((byte) 27), 30), "\""), strConcat, str2, " };");
                    }
                    b97.h.B(b9Var, strW, p52.v.B1("https://" + bmVar3.K0));
                }
                d70.c cVar2 = qVar.X;
                if (cVar2 != null) {
                    d68.bm bmVar4 = fcVar.C;
                    bwVar = cVar2.Q;
                    if (bwVar == null) {
                        bwVar = null;
                    } else {
                        if (!bwVar.B.equals(bmVar4)) {
                            bwVar = null;
                        }
                        if (bwVar != null) {
                            cVar2.Q = null;
                        } else {
                            bwVar = null;
                        }
                    }
                } else {
                    bwVar = null;
                }
                b2 b2Var2 = mgVar.Z;
                if (b2Var2 != null) {
                    ((d70.bw) b2Var2.B).B();
                }
                mgVar.Z = bwVar != null ? new b2(bwVar, b9Var, kh.B(b9Var, bwVar.F, mgVar.F)) : null;
                b9Var.P();
                d68.bg bgVar9 = d68.bg.SelectionMenu;
                if (setB6.contains(bgVar9) && (hdVar = qVar.M) != null) {
                    hdVar.C = b9Var;
                    b9Var.KX = new d68.h6(1, hdVar, null, "", "627af40bdf86", 0, (byte) 20);
                    hd.B(b9Var, hdVar.F);
                }
                d44.h3 h3Var = new d44.h3((Object) g1Var, (Object) b9Var, (Object) qVar, (Object) fVar, (byte) 13);
                if ((qVar.F.CM && setB6.contains(bgVar9)) || setB6.contains(bgVar5) || setB6.contains(bgVar2) || setB6.contains(bgVar)) {
                    b9Var.KR = h3Var;
                }
                if (setB6.contains(bgVar)) {
                    b9Var.KQ = new d67.l((Object) g1Var, (Object) b9Var, (Object) qVar, (byte) 22);
                }
                qVar.F.L8 = setB6.contains(bgVar3) ? new kj(b9Var, h3Var) : null;
                return new n7(b9Var, setB6, z10, flVar);
            }
        }
        return null;
    }

    public static final void B6(d69.g1 g1Var, d69.f0 f0Var, boolean z) {
        h9.cf cfVar = f0Var.KM;
        if (f0Var.B6()) {
            Object value = g1Var.K3.getValue();
            if (value != null) {
                g1Var.CM.invoke(value, "window.postMessage({ __frame_chrome: true, cmd: \"dismiss\" }, location.origin)");
            }
            if (!z) {
                f0Var.C();
                return;
            }
            d69.dw dwVarX = f0Var.X();
            if (dwVarX != null && dwVarX.B) {
                cfVar.P(cfVar.N() + 1);
            }
            f0Var.C();
        }
    }

    public static final hz B7(k86.bc_ bc_Var, p69.j jVar, df5 df5Var) {
        return new hz(df5Var, new d68.k5((Object) jVar, (Object) bc_Var, (byte) 22), null, new fb((byte) 9), new fb((byte) 10));
    }

    public static final r8 B8(d68.l5 l5Var) {
        int iOrdinal = l5Var.ordinal();
        if (iOrdinal == 0) {
            return r8.StandingTall;
        }
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? r8.Standing : r8.FullBleed;
        }
        return r8.Floating;
    }

    public static final h23.b9 B9(b0 b0Var, p69.g gVar, p69.g gVar2, LinkedHashMap linkedHashMap, p69.j jVar, boolean z) {
        h23.bf bbVar;
        Object kVar = b0Var.JX;
        Integer num = (Integer) linkedHashMap.get(kVar);
        int iIntValue = num != null ? num.intValue() : 0;
        linkedHashMap.put(kVar, Integer.valueOf(iIntValue + 1));
        if (iIntValue != 0) {
            kVar = new p51.k(kVar, Integer.valueOf(iIntValue));
        }
        String str = (String) gVar.invoke(new g35.h(b0Var.K0));
        g98.d dVar = b0Var.JZ;
        g35.h hVar = b0Var.K3;
        if (hVar != null) {
            bbVar = new h23.bb((String) gVar.invoke(hVar), false);
        } else {
            bbVar = !b0Var.K2 ? h23.bc_.CH : h23.bd.CH;
        }
        int i = b0Var.K7;
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        h23.bg bgVar = numValueOf != null ? (h23.bg) gVar2.invoke(numValueOf) : null;
        Boolean bool = b0Var.K4;
        h23.bq bqVar = bool != null ? new h23.bq(bool.booleanValue()) : null;
        g35.h hVar2 = b0Var.K6;
        return new h23.b9(kVar, str, dVar, bbVar, bgVar, bqVar, hVar2 != null ? (String) gVar.invoke(hVar2) : null, null, false, null, null, b0Var.K5, new d03.b0((Object) jVar, (Object) b0Var, z, (byte) 9), 1920);
    }

    public static final boolean BB(d69.g1 g1Var, d69.f0 f0Var) {
        boolean zBooleanValue;
        if (g1Var.K3.getValue() == null) {
            return false;
        }
        Boolean boolB1 = f0Var.B1();
        if (boolB1 != null) {
            zBooleanValue = boolB1.booleanValue();
        } else {
            zBooleanValue = false;
            if (!g1Var.V()) {
                zBooleanValue = true;
            }
        }
        return zBooleanValue;
    }

    public static final boolean BC(d69.g1 g1Var, d69.f0 f0Var, boolean z, boolean z8) {
        boolean zBB;
        if (f0Var.B5()) {
            return false;
        }
        if (z8) {
            zBB = false;
            if (f0Var.B2() && g1Var.S() == null) {
                zBB = true;
            }
        } else {
            zBB = BB(g1Var, f0Var);
        }
        if (!zBB) {
            return false;
        }
        boolean z10 = false;
        if (z && !f0Var.B6()) {
            z10 = true;
        }
        return g1Var.BR(z8 ? "window.postMessage({ __frame_chrome: true, cmd: \"share\", askPublic: true }, location.origin)" : "window.postMessage({ __frame_chrome: true, cmd: \"share\" }, location.origin)", z10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public static final void C(final d69.b2 b2Var, final d69.fq fqVar, final nn nnVar, final j6.w wVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2020227590);
        byte b = 0;
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.BB(bfVar, nnVar, i, g51.d.V(bfVar, fqVar, i, g51.d.H4(bfVar, b2Var, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            if (fqVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar = new p69.j() { // from class: d71.d5
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var2 = p51.b2.B;
                        int i24 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                g1.C(b2Var, fqVar, nnVar, wVar, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                g1.C(b2Var, fqVar, nnVar, wVar, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var2;
                    }
                };
            } else {
                if (b2Var != null) {
                    z = b2Var.F;
                }
                j93.b4.D.getClass();
                d2.cc ccVar = j93.b1.J;
                d3.b1 b1Var = j93.cp.Q;
                d3.d9 d9VarB7 = d3.h.B7(250, 0, b1Var, 2);
                j6.l lVar = j6.c.JX;
                d2.r.G(196608, 16, ccVar.B(d2.c5.G(d9VarB7, lVar, false, null, 12)), j93.b1.K.B(d2.c5.R(d3.h.B7(250, 0, b1Var, 2), lVar, false, null, 12)), bfVar, m1.x.V(wVar, (p69.g) g51.r.C(bfVar, g51.r.D(iC5, 256), new d6(nnVar, (byte) 0))), null, i9.k.G(2077547218, new d7(nnVar, z, fqVar, b), bfVar), z);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar = new p69.j() { // from class: d71.d5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i24 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            g1.C(b2Var, fqVar, nnVar, wVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            g1.C(b2Var, fqVar, nnVar, wVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(d69.c3 c3Var, long j, p69.b bVar, p69.b bVar2, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1105715973);
        byte b = 0;
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.T(bfVar, j, i, g51.d.H4(bfVar, c3Var, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            d69.bl blVarHH = c3Var.HH();
            boolean z = c3Var instanceof d69.bx;
            int iOrdinal = blVarHH.JZ.ordinal();
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f140202;
            if (iOrdinal != 0) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1401ff;
                if (iOrdinal != 1) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140200;
                    if (iOrdinal != 2) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f140201;
                    }
                }
            }
            String strS = g35.f.S(i24, bfVar);
            boolean zL = bfVar.L(blVarHH.JX);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            g90.gt.B(bfVar, 0);
            k67.d6.C(bfVar, 0);
            j6.k kVar = j6.c.K2;
            e4.m mVar2 = new e4.m(12.0f, false, new b05.d2((Object) j6.c.JZ, (byte) 23));
            j6.w wVarK = d5.t.K(n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, bfVar.L(strS), new d55.hz(strS, (byte) 9))), j, k3.k.C);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = dz.CH;
                bfVar.CQ(objBV2);
            }
            g51.h.B(bfVar, e4.q.B6(d5.t.B7(l8.bd.C(wVarK, p51.b2.B, (PointerInputEventHandler) objBV2), d5.t.B0(0, bfVar, 0, 1), false, null, false, 14), 24.0f), e4.b5.B(mVar2, kVar, bfVar, 54));
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(strS, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 130042);
            String str = blVarHH.K0;
            String strQ = str;
            if (str == null) {
                strQ = d37.b5.Q(bfVar, 1979968646, R.string._0_resource_name_obfuscated_res_0x7f140203, bfVar, false);
            } else {
                bfVar.CD(1979968026);
                bfVar.Z(false);
            }
            n4.bs bsVar2 = j93.b4.D(bfVar).W.B.D;
            long jDR = j93.b4.B(bfVar).B.DR();
            p69.g gVar = (p69.g) g51.r.C(bfVar, false, new d68.dn((byte) 26));
            j6.s sVar = j6.s.CF;
            j93.bh.B(strQ, n1.x.C(sVar, false, gVar), jDR, new o5.m(3), 0, 0, null, bsVar2, bfVar, 0, 112);
            String str2 = blVarHH.K1;
            if (str2 == null) {
                bfVar.CD(1249786490);
                bfVar.Z(false);
            } else {
                bfVar.CD(1249786491);
                pk.C(R.string._0_resource_name_obfuscated_res_0x7f1401f9, str2, j93.b4.D(bfVar).W.B.N, j93.b4.B(bfVar).B.BQ(), null, new o5.m(3), bfVar, 0, 16);
                bfVar.Z(false);
            }
            B1(blVarHH, e4.q.BB(sVar, 0.0f, 12.0f, 0.0f, 0.0f, 13), bfVar, 48);
            g86.ds.B(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1401f7, bfVar), z, e4.dn.H(e4.dn.B4(sVar, 0.0f, 320.0f, 1), 1.0f), false, null, null, g86.b3.H, null, null, g90.d2.B9(sVar, true, (p69.g) g51.r.C(bfVar, bfVar.M(z) | bfVar.L(c6Var), new f0(z, c6Var, b))), 0, null, null, false, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var) | g51.r.D(iCN, 256), new d37.bf(bVar, c6Var, (byte) 5)), bfVar, 1573248, 0, 31672);
            boolean zBooleanValue = ((Boolean) c6Var.getValue()).booleanValue();
            g35.h hVar = null;
            if (!z) {
                if (c3Var instanceof d69.c1) {
                    hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14124e);
                    if (!zBooleanValue) {
                        hVar = null;
                    }
                } else {
                    int i39 = R.string._0_resource_name_obfuscated_res_0x7f14124e;
                    if (!zBooleanValue) {
                        int iX = d2.fn.X(((d69.c2) c3Var).JZ);
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f1401fd;
                        if (iX != 0) {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1401f8;
                        }
                    }
                    hVar = new g35.h(i39);
                }
            }
            if (hVar == null) {
                bfVar.CD(1250949238);
                bfVar.Z(false);
            } else {
                bfVar.CD(1250949239);
                h0.kt.C(g35.f.S(hVar.B, bfVar), n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new d68.dn((byte) 27))), j93.b4.B(bfVar).B.M(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 130040);
                bfVar.Z(false);
            }
            e4.d3 d3Var = h0.b3.B;
            g86.ff.C(bVar2, null, !z, null, h0.b3.G(0L, j93.b4.B(bfVar).B.BW(), 0L, bfVar, 13), null, null, null, null, false, i9.k.G(1384703732, new d45.c6((byte) 1, z), bfVar), bfVar, (iCN >> 9) & 14, 6, 1002);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f1((Object) c3Var, j, bVar, (Object) bVar2, (Object) wVar, i, (byte) 0);
        }
    }

    public static final void F(boolean z, p69.b bVar, nn nnVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(-268308181);
        int iC5 = g51.d.C5(bfVar2, wVar, i, 0, g51.d.BB(bfVar2, nnVar, i, g51.d.G7(bfVar2, bVar, i, g51.d.G(bfVar2, z, i, i))));
        if (g51.d.JC(bfVar2, iC5)) {
            h9.j.J(nnVar, (p69.g) g51.r.C(bfVar2, g51.r.D(iC5, 256), new d6(nnVar, (byte) 3)), bfVar2);
            bfVar = bfVar2;
            g86.ds.B(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402b2, bfVar2), z, e4.q.B6(h14.hj.C(m1.x.V(qp.D(wVar, bfVar2, (iC5 >> 9) & 14), (p69.g) g51.r.C(bfVar2, g51.r.D(iC5, 256), new d6(nnVar, (byte) 4))), false, null, 3), 24.0f), false, null, null, null, null, null, null, 0, null, null, false, bVar, bfVar, (iC5 << 3) & 112, (iC5 << 12) & 458752, 32760);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf(z, (Object) bVar, (Object) nnVar, wVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0229  */
    public static final void G(d69.g1 g1Var, d69.f0 f0Var, d68.c8 c8Var, d69.fq fqVar, String str, k3.bd bdVar, String str2, p69.g gVar, p69.g gVar2, p69.b bVar, p69.b bVar2, j6.w wVar, b2 b2Var, i9.d dVar, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        j6.w wVarC;
        boolean z10;
        d69.dw dwVarX;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1584670692);
        int iH1 = g51.d.H1(bfVar, bVar, i, g51.d.GX(bfVar, gVar2, i, g51.d.GT(bfVar, gVar, i, g51.d.DB(bfVar, str2, i, g51.d.HM(bfVar, bdVar, i, g51.d.CB(bfVar, str, i, g51.d.BT(bfVar, fqVar, i, g51.d.HB(bfVar, c8Var, i, g51.d.V(bfVar, f0Var, i, g51.d.F(bfVar, g1Var, i, i))))))))));
        int iG5 = g51.d.G5(bfVar, bVar2, i24, i24);
        if ((i24 & 48) == 0) {
            iG5 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            iG5 |= (i24 & 512) == 0 ? bfVar.L(b2Var) : bfVar.N(b2Var) ? 256 : 128;
        }
        int iGF = g51.d.GF(bfVar, dVar, i24, iG5);
        if ((306783379 & iH1) == 306783378) {
            z = (iGF & 1171) != 1170;
        }
        if (bfVar.C1(z, iH1 & 1)) {
            boolean zM = d68.f9.M(c8Var);
            if (!k67.bc_.R(bfVar)) {
                z8 = zM;
            }
            d69.f6 f6VarB3 = f0Var.B3();
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            h9.j.L(bfVar, f6VarB3, (p69.j) g51.r.C(bfVar, bfVar.N(f6VarB3) | bfVar.L(c6VarBS), new c67.t(f6VarB3, c6VarBS, (byte) 28)));
            boolean zB6 = f0Var.B6();
            boolean z11 = false;
            if (f0Var.B6() && (((dwVarX = f0Var.X()) != null && !dwVarX.C) || ((Boolean) f0Var.KN.getValue()).booleanValue())) {
                z11 = true;
            }
            r5 r5VarBW = g3.BW(zB6, z11, (p69.b) g51.r.C(bfVar, g51.r.D(iH1, 36), new kj(g1Var, f0Var, (byte) 13)), bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = ss.R(bfVar);
            }
            k61.cp cpVar = (k61.cp) objBV;
            g3.N(f0Var, (p69.b) g51.r.C(bfVar, g51.r.D(iH1, 32), new fc(f0Var, (byte) 4)), (p69.b) g51.r.C(bfVar, g51.r.D(iH1, 32), new fc(f0Var, (byte) 5)), (p69.b) g51.r.C(bfVar, g51.r.D(iH1, 4), new d68.ch(g1Var, (byte) 18)), cpVar, bfVar, ((iH1 >> 3) & 14) | 32768);
            j6.w wVarTS = wVar.TS(r5VarBW.B(null, false, bfVar, 3));
            j6.s sVar = j6.s.CF;
            if (zM) {
                bfVar.CD(-1844802228);
                bfVar.Z(false);
                wVarC = sVar;
            } else {
                bfVar.CD(-1844801463);
                wVarC = n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new fb((byte) 17)));
                bfVar.Z(false);
            }
            g51.h.B(bfVar, wVarTS.TS(wVarC), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            e4.b7 b7Var = e4.b7.B;
            j6.w wVarH = e4.dn.H(b7Var.C(sVar, 1.0f, true), 1.0f);
            j6.m mVar2 = j6.c.CF;
            g51.h.B(bfVar, wVarH, e4.z.D(mVar2, false));
            j6.w wVarF = e4.dn.F(sVar, 1.0f);
            r5VarBW.M.setValue(new o6.h(0.0f));
            g51.h.B(bfVar, wVarF.TS(r5VarBW.R), e4.z.D(mVar2, false));
            d98.fq.W((iGF >> 9) & 14, dVar, bfVar, true);
            if (fqVar == null) {
                bfVar.CD(-2110194528);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2110194527);
                h16.n.B(fqVar.N, e4.dn.H(e4.b3.B.B(sVar, j6.c.CN), 1.0f), null, null, null, false, bfVar, 0, 60);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (zM) {
                bfVar.CD(698713512);
            } else {
                bfVar.CD(576727296);
                B0(r5VarBW.C("notice", bfVar, 6), bfVar, 0);
            }
            bfVar.Z(false);
            if (k67.bc_.S(bfVar)) {
                z10 = z8 ? false : true;
            }
            d3.b1 b1Var = j93.cp.Q;
            d2.r.L(b7Var, z10, null, d2.c5.G(d3.h.B7(250, 0, b1Var, 2), null, false, null, 14), d2.c5.R(d3.h.B7(250, 0, b1Var, 2), null, false, null, 14), null, i9.k.G(-1556634062, new mn(c8Var, f0Var, f6VarB3, fqVar, g1Var, b2Var, r5VarBW, str, str2, bdVar, cpVar, bVar, bVar2, gVar2, zM), bfVar), bfVar, 1572870, 18);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.jx(g1Var, f0Var, c8Var, fqVar, str, bdVar, str2, gVar, gVar2, bVar, bVar2, wVar, b2Var, dVar, i, i24);
        }
    }

    public static final void H(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1567059521);
        if (g51.d.J9(bfVar, g51.d.P(bfVar, wVar, i, 0, i))) {
            g51.h.B(bfVar, wVar, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            g51.h.B(bfVar, e4.dn.H(new e4.cj(1.0f, true), 1.0f), e4.z.D(j6.c.CK, false));
            h02.m.B(null, null, 0L, false, false, bfVar, 0, 31);
            bfVar.Z(true);
            e4.q.F(e4.dn.K(e4.dn.H(j6.s.CF, 1.0f), ((o6.h) h0.ct.N(g86.b3.H.C(bfVar), new o6.h(48.0f))).CF), bfVar);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.cc(wVar, i, (byte) 8);
        }
    }

    public static final void J(d68.jm jmVar, h9.m mVar, int i) {
        String strQ;
        String strT;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(196875854);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, jmVar, i, i))) {
            e4.b6 b6VarB = e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, b6VarB);
            boolean z = jmVar.G == d68.jl.CG;
            if (z) {
                strQ = d37.b5.Q(bfVar, -29515701, R.string._0_resource_name_obfuscated_res_0x7f140226, bfVar, false);
            } else {
                bfVar.CD(-29513796);
                bfVar.Z(false);
                strQ = jmVar.F;
            }
            String strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140227, new Object[]{jmVar.D}, bfVar);
            if (z) {
                bfVar.CD(-29509860);
                bfVar.Z(false);
                strT = strQ;
            } else {
                bfVar.CD(-29509482);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140225, new Object[]{strQ}, bfVar);
                bfVar.Z(false);
            }
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.N;
            h0.kt.C(jmVar.D, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, bfVar.L(strT2), new d55.hz(strT2, (byte) 13))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, z ? o5.n.F : null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 130552);
            if (p79.x.D1(strQ)) {
                bfVar.CD(-914361366);
            } else {
                bfVar.CD(-29499093);
                h0.kt.C(strQ, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, bfVar.L(strT), new d55.hz(strT, (byte) 14))), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(jmVar, i, (byte) 16);
        }
    }

    public static final void K(final d68.bm bmVar, final String str, final String str2, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.j jVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar2;
        k26.k kVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(560667559);
        int iGQ = g51.d.GQ(bfVar, jVar, i, g51.d.GM(bfVar, bVar3, i, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bmVar, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            d70.x xVar = (d70.x) ((d68.fb) g17.b.C(d68.fb.class, bfVar));
            byte b = 2;
            if (xVar.BM(bmVar, xVar.C4) != 2) {
                bfVar.CD(-280288817);
                jVar.invoke(bfVar, Integer.valueOf((iGQ >> 18) & 14));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar2 = new p69.j() { // from class: d71.mq
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i24 | 1);
                                g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC4);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(-280277285);
                bfVar.Z(false);
                String str3 = bmVar.JX;
                d68.j9 j9Var = (d68.j9) g17.b.C(d68.j9.class, bfVar);
                h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
                boolean zL = bfVar.L(j9Var) | bfVar.L(str3) | g51.r.D(iGQ, 256);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (zL || objBV == bsVar) {
                    objBV = new d68.l7(new p51.f(j9Var), null, new h6((byte) 7), new c68.cj(str2, b), d68.l6.CF, new gq(c6VarBS, (byte) 12), new c26.b5((byte) 13), new d65.b4((byte) 18), new d37.db((byte) 26));
                    bfVar.CQ(objBV);
                }
                d68.l7 l7Var = (d68.l7) objBV;
                z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
                boolean zL2 = bfVar.L(l7Var) | bfVar.L(str3) | bfVar.N(lifecycle) | bfVar.L(c6VarBS);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == bsVar) {
                    objBV2 = new d40.l((Object) l7Var, (Object) str3, (Object) lifecycle, (Object) c6VarBS, (byte) 14);
                    bfVar.CQ(objBV2);
                }
                h9.j.P(l7Var, lifecycle, (p69.j) objBV2, bfVar);
                boolean zL3 = bfVar.L(j9Var) | bfVar.L(str3);
                Object objBV3 = bfVar.BV();
                if (zL3 || objBV3 == bsVar) {
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    try {
                        boolean zH = j9Var.H(str3);
                        j4.k.F(lVarB, lVarC, gVarG);
                        objBV3 = Boolean.valueOf(zH);
                        bfVar.CQ(objBV3);
                    } catch (Throwable th) {
                        j4.k.F(lVarB, lVarC, gVarG);
                        throw th;
                    }
                }
                if (((Boolean) objBV3).booleanValue()) {
                    bfVar.CD(-279318641);
                    jVar.invoke(bfVar, Integer.valueOf((iGQ >> 18) & 14));
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b56 = 1;
                    jVar2 = new p69.j() { // from class: d71.mq
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b510 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            switch (b510) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i24 | 1);
                                    g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC4);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    bfVar.CD(-279307109);
                    bfVar.Z(false);
                    if (j9Var.M(str3) == d68.l5.CG) {
                        bfVar.CD(1930658101);
                        kVar = new k26.k(nf.F(str, null, bfVar).C, "Slides", null);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-279029226);
                        bfVar.Z(false);
                        kVar = null;
                    }
                    h9.b7 b7Var = k65.b3.C;
                    k65.bb bbVar = (k65.bb) bfVar.Q(b7Var);
                    h9.j.C(b7Var.B(bbVar != null ? (k65.bb) bbVar.L.getValue() : null), i9.k.G(1588498151, new d55.gn((Object) str3, (Object) str, (Object) kVar, (Object) bmVar, (Object) l7Var, (Object) bVar2, (Object) bVar3, (byte) 1), bfVar), bfVar, 56);
                }
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 2;
            jVar2 = new p69.j() { // from class: d71.mq
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i24 | 1);
                            g1.K(bmVar, str, str2, bVar, bVar2, bVar3, jVar, (h9.m) obj, iC4);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void L(boolean z, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1770581863);
        e4.dh dhVar = e4.dh.B;
        int iGB = g51.d.GB(bfVar, dVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, dhVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            j93.b4.D.getClass();
            d2.cc ccVar = j93.b1.S;
            d2.cd cdVar = j93.b1.T;
            j6.w wVarB = j6.s.CF;
            if (z) {
                bfVar.CD(-722112607);
            } else {
                bfVar.CD(-722111856);
                wVarB = n1.x.B(wVarB, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19)));
            }
            bfVar.Z(false);
            d2.r.N(dhVar, z, wVarB, ccVar, cdVar, null, i9.k.G(-782482239, new d47.bf(dVar, (byte) 3), bfVar), bfVar, (iGB & 112) | (iGB & 14) | 1572864, 16);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.fz(z, dVar, i, (byte) 2);
        }
    }

    public static final void M(g98.d dVar, int i, boolean z, p69.b bVar, j6.w wVar, h9.m mVar, int i24, int i39) {
        j6.w wVar2 = wVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-84876191);
        int iCN = g51.d.CN(bfVar, wVar2, i24, i39, g51.d.GF(bfVar, bVar, i24, g51.d.BC(bfVar, z, i24, g51.d.S(bfVar, i, i24, g51.d.F(bfVar, dVar, i24, i24)))));
        if (g51.d.J8(bfVar, iCN)) {
            if ((i39 & 16) != 0) {
                wVar2 = j6.s.CF;
            }
            String strS = g35.f.S(i, bfVar);
            String str = z ? null : "";
            g86.b3 b3Var = g86.b3.H;
            j93.b3 b3Var2 = j93.b4.B;
            int i100 = (iCN & 14) | 196608 | ((iCN >> 6) & 896);
            int i101 = iCN << 3;
            g86.cb.B(dVar, strS, wVar2, z, false, b3Var, new g86.bf(new k3.b1(j93.b4.B(bfVar).B.BQ()), null, 2), null, null, null, str, null, false, null, bVar, bfVar, i100 | (i101 & 7168), i101 & 57344, 15248);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new mm(dVar, i, z, bVar, wVar2, i24, i39);
        }
    }

    public static final void N(String str, mw mwVar, h9.m mVar, int i) {
        j6.w wVarB1;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-510263932);
        int iH7 = g51.d.H7(bfVar, mwVar, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            boolean zD = g51.r.D(iH7, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            boolean zD2 = g51.r.D(iH7, 4);
            Object objBV2 = bfVar.BV();
            if (zD2 || objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var2 = (h9.c6) objBV2;
            boolean zBooleanValue = ((Boolean) c6Var2.getValue()).booleanValue();
            j6.w wVarB7 = j6.s.CF;
            byte b = 2;
            if (zBooleanValue || ((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(-1383319550);
                j6.w wVarM = e4.dn.M(wVarB7, 48.0f, 0.0f, 2);
                boolean zBooleanValue2 = ((Boolean) c6Var.getValue()).booleanValue();
                int i24 = R.string._0_resource_name_obfuscated_res_0x7f1402b8;
                if (zBooleanValue2) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1402b7;
                }
                wVarB1 = k51.b4.B1(wVarM, false, g35.f.S(i24, bfVar), 0.0f, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new gq(c6Var, (byte) 11)), bfVar, 25);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1382855418);
                bfVar.Z(false);
                wVarB1 = wVarB7;
            }
            g51.h.B(bfVar, d2.r.W(wVarB1, d3.h.B7(250, 0, j93.cp.Q, 2), 2), e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            if (mwVar.equals(mv.CH)) {
                bfVar.CD(1014157346);
                bfVar.Z(false);
            } else {
                bfVar.CD(1013659548);
                g51.h.B(bfVar, e4.dn.W(wVarB7, k67.bc_.J(16, bfVar)), e4.z.D(j6.c.CF, false));
                if (mwVar instanceof mt) {
                    bfVar.CD(1174600526);
                    d5.t.H(((mt) mwVar).CF, null, e4.b3.B.C(wVarB7), null, null, null, bfVar, 48, 120);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1174915331);
                    bfVar.Z(false);
                }
                bfVar.Z(true);
                e4.q.F(e4.dn.B2(wVarB7, 8.0f), bfVar);
                bfVar.Z(false);
            }
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar2 = j93.b4.D(bfVar).W.B.R;
            long jBQ = j93.b4.B(bfVar).B.BQ();
            int i39 = ((Boolean) c6Var.getValue()).booleanValue() ? Integer.MAX_VALUE : 2;
            j6.w wVarC = n1.x.C(wVarB7, false, (p69.g) g51.r.C(bfVar, false, new fb((byte) 16)));
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(-1075643931);
                wVarB7 = d5.t.B7(e4.dn.M(wVarB7, 0.0f, 240.0f, 1), d5.t.B0(0, bfVar, 0, 1), false, null, false, 14);
            } else {
                bfVar.CD(-1075642584);
            }
            bfVar.Z(false);
            h0.kt.C(str, wVarC.TS(wVarB7), jBQ, null, 0L, null, null, 0L, null, null, 0L, 2, false, i39, 0, (p69.g) g51.r.C(bfVar, bfVar.L(c6Var) | bfVar.L(c6Var2), new d55.mx(c6Var, c6Var2, b)), bsVar2, bfVar, iH7 & 14, 384, 45048);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) str, (Object) mwVar, i, (byte) 28);
        }
    }

    public static final void P(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2056869184);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            g51.h.B(bfVar, e4.q.B9(g87.h.C(e4.dn.H(e4.dn.B4(wVar, 0.0f, 400.0f, 1), 1.0f), f3.n.B, null, null, null, bfVar, 14), 20.0f, 8.0f, 8.0f, 8.0f), e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            Object objQ = bfVar.Q(d68.t.B);
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f14028c;
            if (objQ != null) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f14028e;
            }
            String strS = g35.f.S(i24, bfVar);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.N;
            h0.kt.C(strS, new e4.cj(1.0f, true), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
            g86.cl.J(iB5 & 14, 54, bfVar, null, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14028d, bfVar), bVar, false, false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd4(bVar, wVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    public static final void Q(d69.b2 b2Var, p69.b bVar, h9.m mVar, int i) {
        String strP;
        int i24;
        boolean z;
        long jBQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-443949620);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, b2Var, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            g98.d dVar = b2Var.B ? g98.d.F.PC : g98.d.F.PB;
            int i39 = b2Var.G;
            Integer numValueOf = Integer.valueOf(i39);
            if (i39 <= 0) {
                numValueOf = null;
            }
            k3.b1 b1Var = null;
            if (numValueOf == null) {
                bfVar.CD(-1498633114);
                bfVar.Z(false);
                strP = null;
            } else {
                bfVar.CD(-1498633113);
                int iIntValue = numValueOf.intValue();
                strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12001d, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, bfVar);
                bfVar.Z(false);
            }
            if (strP == null) {
                strP = d37.b5.Q(bfVar, -1433813686, R.string._0_resource_name_obfuscated_res_0x7f1403ab, bfVar, false);
            } else {
                bfVar.CD(-1433817499);
                bfVar.Z(false);
            }
            boolean z8 = b2Var.B;
            if (z8) {
                boolean z10 = b2Var.C;
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1403af;
                if (!z10) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ae;
                    if (!z8) {
                        if (b2Var.C) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                        } else {
                            z = b2Var.D;
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ac;
                            if (z) {
                                i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                            }
                        }
                    }
                }
            } else {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ae;
                if (!z8) {
                    if (b2Var.C) {
                        z = b2Var.D;
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ac;
                        if (z) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                        }
                    } else {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f1403ad;
                    }
                }
            }
            byte b = 2;
            j6.w wVarC = n1.x.C(j6.s.CF, false, new d56.b3(z8, g35.f.S(i24, bfVar), b));
            g86.b3 b3Var = g86.b3.H;
            if (b2Var.B) {
                bfVar.CD(-1433804297);
                j93.b3 b3Var2 = j93.b4.B;
                jBQ = j93.b4.B(bfVar).B.DR();
            } else {
                bfVar.CD(-1433803143);
                j93.b3 b3Var3 = j93.b4.B;
                jBQ = j93.b4.B(bfVar).B.BQ();
            }
            bfVar.Z(false);
            g86.cb.B(dVar, strP, wVarC, false, false, b3Var, new g86.bf(new k3.b1(jBQ), b1Var, b), null, null, null, null, null, false, null, bVar, bfVar, 196608, (iG7 << 9) & 57344, 16280);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) b2Var, (Object) bVar, i, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x0241  */
    public static final void R(String str, String str2, String str3, d68.l5 l5Var, p69.g gVar, p69.b bVar, j6.w wVar, p69.b bVar2, k56.jb jbVar, h9.m mVar, int i, int i24) {
        String strQ;
        boolean z;
        boolean z8;
        boolean z10;
        String str4;
        c37.g gVarF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(983303399);
        int iBB = g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)));
        if ((i & 3072) == 0) {
            iBB |= bfVar.J(l5Var.ordinal()) ? 2048 : 1024;
        }
        int iFM = g51.d.FM(bfVar, jbVar, i, i24, g51.d.GW(bfVar, bVar2, i, i24, g51.d.DM(bfVar, wVar, i, i24, g51.d.GM(bfVar, bVar, i, g51.d.GJ(bfVar, gVar, i, iBB)))));
        if (g51.d.J7(bfVar, iFM)) {
            if ((i24 & 64) != 0) {
                wVar = j6.s.CF;
            }
            if ((i24 & 128) != 0) {
                bVar2 = null;
            }
            if ((i24 & 256) != 0) {
                jbVar = null;
            }
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            long jN = k3.k.N(xVarB.B.B3(), xVarB.B.BK());
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.L;
            int i39 = (iFM >> 6) & 112;
            n8 n8VarBX = g3.BX(str, l5Var, jN, lVar, B8(l5Var).CL ? 16.0f : 8.0f, bfVar, (iFM & 14) | i39);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV;
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, bfVar.L(n8VarBX) | bfVar.N(cfVar) | g51.r.D(iFM, 131072), new d67.l((Object) n8VarBX, (Object) cfVar, (Object) bVar, (byte) 28));
            j6.w wVarTS = wVar.TS(n8VarBX.H);
            d5.cc ccVarBF = g3.BF(n8VarBX, bfVar);
            int i100 = iFM >> 3;
            int i101 = iFM >> 12;
            int i102 = (i101 & 7168) | (i100 & 112) | (i101 & 57344);
            j6.w wVarG = k51.cx.G(g3.BB(d5.t.K(wVarTS, j93.b4.B(bfVar).B.BK(), lVar), null, null, bfVar, 3), null, bfVar, 0, 1);
            if (bVar2 == null) {
                bfVar.CD(1750364779);
                bfVar.Z(false);
                strQ = null;
            } else {
                strQ = d37.b5.Q(bfVar, 1750364780, R.string._0_resource_name_obfuscated_res_0x7f1412c2, bfVar, false);
            }
            byte b = 0;
            j6.w wVarV = k56.h8.V(wVarG, bVar3, bVar2, false, false, null, strQ, new n1.r(0), null, ccVarBF, false, jbVar, null, null, null, bfVar, (i102 >> 3) & 1008, (i102 >> 6) & 896, 30108);
            boolean z11 = true;
            if ((((i102 & 112) ^ 48) <= 32 || !bfVar.L(str3)) && (i102 & 48) != 32) {
                z11 = false;
            }
            g51.h.B(bfVar, d5.t.M(n1.x.C(wVarV, false, (p69.g) g51.r.C(bfVar, z11, new d55.hz(str3, (byte) 12))), 0.0f, j93.b4.B(bfVar).DH, lVar), e4.z.D(j6.c.CF, false));
            bfVar.C8(-1580505328, new k32.c2(str));
            boolean z12 = j93.b4.B(bfVar).C;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var = (h9.c6) objBV2;
            if (z12) {
                z = ((Boolean) c6Var.getValue()).booleanValue() ? false : true;
            }
            String str5 = (String) gVar.invoke(Boolean.valueOf(z));
            if (z12) {
                z8 = p70.q.H(str5, gVar.invoke(Boolean.FALSE));
            }
            Context context = (Context) bfVar.Q(m4.bf.C);
            boolean zL = bfVar.L(str5);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = null;
                if (str5 != null) {
                    c42.g gVar2 = new c42.g(context);
                    k40.b5.W(gVar2, str5);
                    gVar2.H().B(c27.n.C, Boolean.TRUE);
                    objBV3 = gVar2.B();
                }
                bfVar.CQ(objBV3);
            }
            c42.l lVar2 = (c42.l) objBV3;
            c26.v vVar = (c26.v) g17.b.C(c26.v.class, bfVar);
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                c37.f fVarB = null;
                if (lVar2 != null && (str4 = lVar2.G) != null && (gVarF = vVar.F()) != null) {
                    fVarB = gVarF.B(new c37.d(str4));
                }
                objBV4 = d37.b5.G(fVarB != null, bfVar);
            }
            h9.c6 c6Var2 = (h9.c6) objBV4;
            if (((Boolean) c6Var2.getValue()).booleanValue()) {
                z10 = str5 != null;
            }
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(cfVar) | bfVar.M(z10), new b72.g((Object) cfVar, z10, (byte) 13)), bfVar);
            T(str2, l5Var, z10, i9.k.G(-425561657, new p8(z8, l5Var, n8VarBX, lVar2, vVar, z12, c6Var2, c6Var, b), bfVar), bfVar, (i100 & 14) | 3072 | i39);
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p9(str, str2, str3, l5Var, gVar, bVar, wVar, bVar2, jbVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    public static final void S(q qVar, h9.m mVar, int i) {
        h9.ct ctVarB5;
        d68.jz jzVar;
        boolean z;
        boolean z8;
        boolean zBooleanValue;
        d69.g1 g1Var = qVar.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-344347104);
        int iH4 = g51.d.H4(bfVar, qVar, i, i);
        if (g51.d.J9(bfVar, iH4)) {
            WebView webView = (WebView) g1Var.K3.getValue();
            if (webView == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jzVar = new d68.jz(qVar, i, (byte) 3);
                }
            } else {
                l07.k kVar = (l07.k) bfVar.Q(l07.j.B);
                byte b = 4;
                if (kVar == null) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    } else {
                        jzVar = new d68.jz(qVar, i, b);
                    }
                } else if (!qVar.F.B4() || g1Var.MJ.C() || kVar.D()) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    } else {
                        jzVar = new d68.jz(qVar, i, (byte) 5);
                    }
                } else {
                    g16.b2 b2VarB = g17.b.B(bfVar);
                    boolean zL = bfVar.L(b2VarB);
                    Object objBV = bfVar.BV();
                    h9.bs bsVar = h9.l.B;
                    if (zL || objBV == bsVar) {
                        g21.k kVar2 = (g21.k) b2VarB.J(g21.k.class, null);
                        if (kVar2 != null) {
                            d68.bb.C.getClass();
                            z = g21.p.C(kVar2, d68.bb.BP());
                        }
                        objBV = Boolean.valueOf(z);
                        bfVar.CQ(objBV);
                    }
                    if (((Boolean) objBV).booleanValue()) {
                        boolean zL2 = bfVar.L(webView);
                        Object objBV2 = bfVar.BV();
                        if (zL2 || objBV2 == bsVar) {
                            objBV2 = new i05.cj(webView, false);
                            bfVar.CQ(objBV2);
                        }
                        i05.cj cjVar = (i05.cj) objBV2;
                        boolean zL3 = bfVar.L(webView);
                        Object objBV3 = bfVar.BV();
                        if (zL3 || objBV3 == bsVar) {
                            objBV3 = h9.j.BH(Boolean.FALSE);
                            bfVar.CQ(objBV3);
                        }
                        h9.c6 c6Var = (h9.c6) objBV3;
                        boolean zN = bfVar.N(kVar) | bfVar.N(webView) | bfVar.N(cjVar) | bfVar.L(c6Var);
                        if ((iH4 & 14) != 4) {
                            int i24 = iH4 & 8;
                            z8 = false;
                            if (i24 != 0 && bfVar.N(qVar)) {
                                z8 = true;
                            }
                        } else {
                            z8 = true;
                        }
                        h9.j.H(webView, kVar, (p69.g) g51.r.C(bfVar, zN | z8, new d25.p(webView, cjVar, kVar, c6Var, qVar, (byte) 14)), bfVar);
                        if (((Boolean) cjVar.F.getValue()).booleanValue()) {
                            if (kVar.J()) {
                                bfVar.CD(-2061339166);
                            } else {
                                bfVar.CD(-205043198);
                                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new gq(c6Var, (byte) 15)), bfVar);
                            }
                            bfVar.Z(false);
                            p69.b bVar = (p69.b) bfVar.Q(k67.dq.C);
                            if (bVar == null) {
                                bfVar.CD(-2061217554);
                            } else {
                                bfVar.CD(-2061217553);
                                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(bVar), new d37.b6(bVar, (byte) 20)));
                            }
                            bfVar.Z(false);
                            if (!g1Var.ML.isEmpty() || (kVar.J() && !((Boolean) c6Var.getValue()).booleanValue())) {
                                bfVar.CD(-2061155998);
                                zBooleanValue = true;
                            } else {
                                bfVar.CD(-205033177);
                                zBooleanValue = ((Boolean) bfVar.Q(l01.n.C)).booleanValue();
                            }
                            bfVar.Z(false);
                            if (zBooleanValue) {
                                bfVar.CD(-205032867);
                                h9.j.R((p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(cjVar), new n5(0, cjVar, null, "", "dea3cbbced1c", 0, (byte) 4))), bfVar);
                            } else {
                                bfVar.CD(-2061023710);
                            }
                            bfVar.Z(false);
                        } else {
                            ctVarB5 = bfVar.B5();
                            if (ctVarB5 == null) {
                                return;
                            } else {
                                jzVar = new d68.jz(qVar, i, (byte) 7);
                            }
                        }
                    } else {
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 == null) {
                            return;
                        } else {
                            jzVar = new d68.jz(qVar, i, (byte) 6);
                        }
                    }
                }
            }
            ctVarB5.F = jzVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jzVar = new d68.jz(qVar, i, (byte) 8);
            ctVarB5.F = jzVar;
        }
    }

    public static final void T(String str, d68.l5 l5Var, boolean z, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(541217789);
        int iF = g51.d.F(bfVar, str, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.J(l5Var.ordinal()) ? 32 : 16;
        }
        if (g51.d.JC(bfVar, g51.d.GF(bfVar, dVar, i, g51.d.BC(bfVar, z, i, iF)))) {
            d3.j jVarC = d3.k.C(z ? 1.0f : 0.0f, j93.cp.B2, 0.0f, null, bfVar, 0, 28);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.dl.C(new sm(jVarC, (byte) 10));
                bfVar.CQ(objBV);
            }
            boolean zBooleanValue = ((Boolean) ((h9.dq) objBV).getValue()).booleanValue();
            j6.s sVar = j6.s.CF;
            if (zBooleanValue) {
                bfVar.CD(112216859);
                g3.R(r8.Standing, null, n1.x.B(e4.q.B8(k3.k.S(sVar, (p69.g) g51.r.C(bfVar, bfVar.L(jVarC), new d52.cb(jVarC, (byte) 4))), 16.0f, 0.0f, 2), (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), false, null, i9.k.G(1008435274, new d52.b6(str, (byte) 6), bfVar), bfVar, 196662, 24);
                bfVar.Z(false);
            } else {
                bfVar.CD(112749253);
                bfVar.Z(false);
            }
            r8 r8VarB8 = B8(l5Var);
            g3.R(r8VarB8, null, e4.q.B8(k3.k.S(sVar, (p69.g) g51.r.C(bfVar, bfVar.L(jVarC), new d52.cb(jVarC, (byte) 5))), r8VarB8.CL ? 0.0f : 16.0f, 0.0f, 2), false, null, i9.k.G(1045984901, new b63.k(dVar, r8VarB8, (byte) 20), bfVar), bfVar, 196656, 24);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf((Object) str, (Object) l5Var, z, (Object) dVar, i, (byte) 3);
        }
    }

    public static final void V(final long j, final j6.w wVar, final boolean z, final boolean z8, final boolean z10, final n6 n6Var, h9.m mVar, final int i, final int i24) {
        q qVar = n6Var.D;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-586957939);
        int iHM = g51.d.HM(bfVar, n6Var, i, g51.d.CP(bfVar, z10, i, i24, g51.d.C6(bfVar, z8, i, i24, g51.d.BP(bfVar, z, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.D(bfVar, j, i, i))))));
        if (g51.d.J5(bfVar, iHM)) {
            if ((i24 & 4) != 0) {
                z = false;
            }
            if ((i24 & 8) != 0) {
                z8 = false;
            }
            int i39 = iHM & 524286;
            bfVar.CD(-852612020);
            final p69.g gVar = n6Var.Q;
            final nn nnVar = n6Var.B0;
            final q4 q4Var = n6Var.B7;
            final h9.cj cjVar = q4Var.D;
            d69.fq fqVar = n6Var.P;
            byte b = 0;
            if (fqVar == null) {
                bfVar.CD(272539201);
            } else {
                bfVar.CD(272539202);
                hw.N(fqVar, cjVar, bfVar, 0);
            }
            bfVar.Z(false);
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            h9.j.H(qVar.B, dtVar, (p69.g) g51.r.C(bfVar, bfVar.N(n6Var) | bfVar.L(dtVar), new hq(n6Var, dtVar, (byte) 11)), bfVar);
            h9.j.J(n6Var.H, (p69.g) g51.r.C(bfVar, bfVar.N(n6Var), new n1(n6Var, b)), bfVar);
            hw.C(q4Var, bfVar, 0);
            final p69.b bVarG = qp.G(n6Var.L, bfVar);
            final boolean z11 = z;
            final boolean z12 = z8;
            hw.K(qVar, nnVar, wVar, i9.k.G(1520691348, new p69.k() { // from class: d71.n2
                /* JADX WARN: Code duplicated, block: B:13:0x0085  */
                /* JADX WARN: Code duplicated, block: B:27:0x0122  */
                /* JADX WARN: Code duplicated, block: B:51:0x0231  */
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    n6 n6Var2 = n6Var;
                    q qVar2 = n6Var2.D;
                    j6.w wVar2 = (j6.w) obj;
                    h9.m mVar2 = (h9.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    j6.m mVar3 = j6.c.CN;
                    if (g51.d.J6(mVar2, g51.d.F(mVar2, wVar2, iIntValue, iIntValue))) {
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        nn nnVar2 = nnVar;
                        g51.h.B(bfVar2, m1.x.V(wVar2, (p69.g) g51.r.C(bfVar2, bfVar2.L(nnVar2), new d6(nnVar2, (byte) 7))), e4.z.D(j6.c.CF, false));
                        if (z10) {
                            bfVar2.CD(1933275088);
                            hw.H(qVar2, bfVar2, 6);
                        } else {
                            bfVar2.CD(-197981740);
                        }
                        bfVar2.Z(false);
                        d69.g1 g1Var = qVar2.B;
                        d69.f0 f0Var = qVar2.F;
                        h9.dq dqVar = n6Var2.B3;
                        d69.fq fqVar2 = n6Var2.P;
                        d68.fc fcVar = n6Var2.B;
                        p69.b bVar = n6Var2.F;
                        p69.b bVar2 = n6Var2.G;
                        p69.b bVar3 = n6Var2.J;
                        int i100 = n6Var2.K;
                        boolean z16 = z11;
                        boolean z17 = z12;
                        if (z16) {
                            z13 = z17 ? false : true;
                        }
                        k3.b1 b1Var = n6Var2.B6;
                        boolean zL = bfVar2.L(nnVar2);
                        h9.cj cjVar2 = cjVar;
                        boolean zL2 = zL | bfVar2.L(cjVar2);
                        Object objBV = bfVar2.BV();
                        j6.s sVar = j6.s.CF;
                        if (zL2 || objBV == h9.l.B) {
                            objBV = e4.dn.F(m1.x.P(k1.d.N(sVar, new zc(cjVar2, (byte) 1)), new d45.bq(new b63.g(nnVar2, (byte) 14), (byte) 4)), 1.0f);
                            bfVar2.CQ(objBV);
                        }
                        p69.g gVar2 = gVar;
                        g1.X(fcVar, bVar, bVar2, bVar3, i100, bVarG, (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar2), new d43.g(gVar2, (byte) 25)), (j6.w) objBV, j, z13, b1Var, qVar2, bfVar2, 0, 0, 0);
                        rm.C(qVar2, dqVar, cjVar2, bfVar2, 0);
                        rh.C(qVar2, dqVar, cjVar2, bfVar2, 0);
                        hw.L(qVar2, bfVar2, 0);
                        d69.g1 g1Var2 = qVar2.B;
                        d69.b8 b8Var = (d69.b8) g1Var2.LV.getValue();
                        d69.b8 b8Var2 = d69.b8.CH;
                        if (b8Var == b8Var2 && g1Var2.BC() && !n6Var2.H()) {
                            z14 = qVar2.F.B6() ? false : true;
                        }
                        hw.M(g1Var, z14, bfVar2, 0);
                        if (z16 && z17) {
                            bfVar2.CD(1933314670);
                            k30.b.B(bfVar2, 0);
                        } else {
                            bfVar2.CD(-196756620);
                        }
                        bfVar2.Z(false);
                        if (g1Var.K3.getValue() == null || !g1Var.M0.contains(d68.bg.Permissions)) {
                            bfVar2.CD(-196160428);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-196554438);
                            bfVar2.CD(1647575078);
                            m4.dt dtVar2 = (m4.dt) bfVar2.Q(m4.cm.X);
                            k61.h hVarBJ = k26.h.BJ(bfVar2);
                            p69.j jVar = (p69.j) g51.r.C(bfVar2, bfVar2.N(qVar2) | bfVar2.L(hVarBJ) | bfVar2.L(dtVar2), new d39.b2(dtVar2, qVar2, hVarBJ, (byte) 2));
                            bfVar2.Z(false);
                            hw.J(g1Var, g1Var.M5.N(), jVar, (p69.b) g51.r.C(bfVar2, bfVar2.N(n6Var2), new n3(n6Var2, (byte) 1)), bfVar2, 0);
                            hw.J(g1Var, g1Var.M6.N(), jVar, (p69.b) g51.r.C(bfVar2, bfVar2.N(n6Var2), new n3(n6Var2, (byte) 2)), bfVar2, 0);
                            bfVar2.Z(false);
                        }
                        bfVar2.CD(-1421459560);
                        bfVar2.Z(false);
                        g3.N(f0Var, (p69.b) g51.r.C(bfVar2, bfVar2.N(n6Var2), new n3(n6Var2, (byte) 3)), (p69.b) g51.r.C(bfVar2, bfVar2.N(n6Var2), new n3(n6Var2, (byte) 4)), (p69.b) g51.r.C(bfVar2, bfVar2.N(n6Var2), new n3(n6Var2, (byte) 5)), n6Var2.BF, bfVar2, 32768);
                        if (bfVar2.Q(d68.t.B) != null) {
                            o80.k.T();
                            return null;
                        }
                        bfVar2.CD(-195868347);
                        bfVar2.Z(false);
                        if ((fqVar2 != null ? fqVar2.J() : null) == null) {
                            d69.db dbVar = n6Var2.N;
                            z15 = (dbVar != null ? (d69.d6) dbVar.J.getValue() : null) != null;
                        }
                        hw.D(f0Var, z15, bfVar2, 0);
                        d64.dg dgVarJ = fqVar2 != null ? fqVar2.J() : null;
                        d64.f9 f9Var = dgVarJ instanceof d64.f9 ? (d64.f9) dgVarJ : null;
                        if (f9Var == null) {
                            bfVar2.CD(-195473841);
                            bfVar2.Z(false);
                            f9Var = null;
                        } else {
                            bfVar2.CD(-195473840);
                            if (!com.anthropic.claude.artifact.frame.ui.p.L(qVar2.C.contains(d68.bg.CommentDraftReveal), bfVar2)) {
                                f9Var = null;
                            }
                            bfVar2.Z(false);
                        }
                        e4.b3 b3Var = e4.b3.B;
                        if (fqVar2 == null || f9Var == null) {
                            d69.g1 g1Var3 = qVar2.B;
                            if (((d69.b8) g1Var3.LV.getValue()) != b8Var2 || !g1Var3.BC() || n6Var2.H() || qVar2.F.B6()) {
                                bfVar2.CD(-194935556);
                                d69.b2 b2VarH = qVar2.F.H();
                                if (b2VarH == null || n6Var2.H()) {
                                    b2VarH = null;
                                }
                                g1.C(b2VarH, n6Var2.P, nnVar2, b3Var.B(sVar, mVar3), bfVar2, 0);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-195147069);
                                g1.F(((Boolean) ((h9.cj) n6Var2.T.CJ).getValue()).booleanValue(), (p69.b) g51.r.C(bfVar2, bfVar2.N(n6Var2), new n3(n6Var2, (byte) 6)), nnVar2, b3Var.B(sVar, mVar3), bfVar2, 0);
                                bfVar2.Z(false);
                            }
                        } else {
                            bfVar2.CD(-195346492);
                            bfVar2.C8(1933361814, f9Var);
                            com.anthropic.claude.artifact.frame.ui.p.F(n6Var2.P, f9Var, g1Var, f0Var, nnVar2, cjVar2, b3Var.B(sVar, mVar3), bfVar2, 0);
                            bfVar2.Z(false);
                            bfVar2.Z(false);
                        }
                        hw.G(q4Var, f0Var, bfVar2, 6);
                        bfVar2.Z(true);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((i39 << 3) & 896) | 3072);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d71.hh
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    g1.V(j, wVar, z, z8, z10, n6Var, (h9.m) obj, iC2, i24);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void W(d68.jp jpVar, boolean z, p69.b bVar, p69.b bVar2, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-886460024);
        int iCN = g51.d.CN(bfVar, wVar, i, 16, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, jpVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            String str = jpVar.B;
            String strB = str != null ? k33.h.B(str) : null;
            if (strB == null) {
                strB = d37.b5.Q(bfVar, -1484552605, R.string._0_resource_name_obfuscated_res_0x7f1403a5, bfVar, false);
            } else {
                bfVar.CD(-1484553659);
                bfVar.Z(false);
            }
            d3.d9 d9VarB7 = d3.h.B7(200, 0, j93.cp.Q, 2);
            wVar = j6.s.CF;
            j6.w wVarW = d2.r.W(wVar, d9VarB7, 2);
            e4.j jVar = e4.q.D;
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarW, e4.b5.B(jVar, kVar, bfVar, 0));
            bfVar.CD(1459845953);
            f04.f1.C(bVar, e4.dn.M(wVar, 48.0f, 0.0f, 2), e4.q.C(0.0f, 6.0f, 1), Boolean.valueOf(z), false, i9.k.G(1159859483, new d51.bx(strB, (byte) 3), bfVar), bfVar, ((iCN << 6) & 7168) | ((iCN >> 6) & 14) | 196992, 16);
            if (z) {
                j6.w wVarBB = e4.q.BB(wVar, 0.0f, 0.0f, 0.0f, 8.0f, 7);
                j93.b3 b3Var = j93.b4.B;
                g51.h.B(bfVar, e4.q.BB(k56.h8.T(wVarBB, j93.b4.B(bfVar).DG, 1.0f, 0.0f, 12), 16.0f, 0.0f, 0.0f, 0.0f, 14), e4.b5.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 6));
                bfVar.CD(-1051417465);
                Iterator it = jpVar.C.iterator();
                while (it.hasNext()) {
                    J((d68.jm) it.next(), bfVar, 0);
                }
                bfVar.Z(false);
                if (bVar2 != null) {
                    bfVar.CD(-1051415575);
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141848, bfVar), null, false, null, g86.bp.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar2, bfVar, 221184, iCN & 7168, 8142);
                } else {
                    bfVar.CD(1765967982);
                }
                bfVar.Z(false);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d44.dr((Object) jpVar, z, bVar, bVar2, wVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x007a  */
    /* JADX WARN: Code duplicated, block: B:8:0x005f  */
    public static final void X(final d68.fc fcVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final int i, final p69.b bVar4, final p69.b bVar5, final j6.w wVar, final long j, final boolean z, final k3.b1 b1Var, final q qVar, h9.m mVar, final int i24, final int i39, final int i100) {
        boolean z8;
        int i101;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(866419774);
        int iG4 = g51.d.G4(bfVar, z, i24, i100, g51.d.FF(bfVar, j, i24, i100, g51.d.DS(bfVar, wVar, i24, g51.d.GQ(bfVar, bVar5, i24, g51.d.GM(bfVar, bVar4, i24, g51.d.C8(bfVar, i, i24, g51.d.GF(bfVar, bVar3, i24, g51.d.GB(bfVar, bVar2, i24, g51.d.G7(bfVar, bVar, i24, g51.d.H4(bfVar, fcVar, i24, i24))))))))));
        int i102 = i39;
        if ((i39 & 6) == 0) {
            if ((i100 & 1024) == 0) {
                i101 = bfVar.L(b1Var) ? 4 : 2;
            }
            i102 = i101 | i39;
        }
        int iH7 = g51.d.H7(bfVar, qVar, i39, i102);
        if ((306783379 & iG4) == 306783378) {
            z8 = (iH7 & 19) != 18;
        }
        if (bfVar.C1(z8, iG4 & 1)) {
            bfVar.C6();
            if ((i24 & 1) == 0 || bfVar.BC()) {
                if ((i100 & 256) != 0) {
                    j93.b3 b3Var = j93.b4.B;
                    j = j93.b4.B(bfVar).B.B2();
                    iG4 &= -234881025;
                }
                if ((i100 & 512) != 0) {
                    z = false;
                }
                if ((i100 & 1024) != 0) {
                    j93.b3 b3Var2 = j93.b4.B;
                    boolean z10 = j93.b4.B(bfVar).C;
                    Integer num = fcVar.F;
                    b1Var = null;
                    if (num != null) {
                        if (z10) {
                            num = null;
                        }
                        if (num != null) {
                            b1Var = new k3.b1(((long) num.intValue()) << 32);
                        }
                    }
                    iH7 &= -15;
                }
            } else {
                bfVar.C4();
                if ((i100 & 256) != 0) {
                    iG4 &= -234881025;
                }
                if ((i100 & 1024) != 0) {
                    iH7 &= -15;
                }
            }
            bfVar.B0();
            int i103 = 2147483646 & iG4;
            bfVar.CD(-550351203);
            int i104 = i103 << 3;
            k9.B(fcVar, qVar, bVar, bVar2, bVar3, i, bVar4, bVar5, j, z, b1Var, wVar, bfVar, (iG4 & 14) | (iH7 & 112) | (i104 & 896) | (i104 & 7168) | (57344 & i104) | (458752 & i104) | (3670016 & i104) | (i104 & 29360128) | (234881024 & iG4) | (iG4 & 1879048192), ((i103 >> 18) & 112) | (iH7 & 14));
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d71.kt
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    g1.X(fcVar, bVar, bVar2, bVar3, i, bVar4, bVar5, wVar, j, z, b1Var, qVar, (h9.m) obj, iC2, iC3, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void Z(j6.w wVar, n6 n6Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2034034751);
        if (g51.d.J6(bfVar, g51.d.H7(bfVar, n6Var, i, g51.d.P(bfVar, wVar, i, 0, i)))) {
            bfVar.CD(720016583);
            h0.jh jhVarK = n6Var.K();
            if (jhVarK == null) {
                bfVar.CD(947415324);
            } else {
                bfVar.CD(947415325);
                h16.n.B(jhVarK, wVar.TS(new pn(n6Var.B0)), null, null, null, false, bfVar, 0, 60);
            }
            bfVar.Z(false);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq(wVar, (Object) n6Var, i, (byte) 22);
        }
    }
}
