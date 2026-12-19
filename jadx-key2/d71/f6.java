package d71;

import android.content.Context;
import d54.ss;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f6 {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(5, p80.m.SECONDS);
    }

    public static Object B(Context context, Set set, d68.w wVar, k84.h6 h6Var, k84.dk dkVar, k84.hn hnVar, d47.w wVar2) {
        Iterator it;
        p51.j.F(wVar2.CG);
        if (wVar2.CH) {
            it = (Iterator) wVar2.CP;
            hnVar = (k84.hn) wVar2.CN;
            dkVar = (k84.dk) wVar2.CM;
            h6Var = (k84.h6) wVar2.CL;
            set = (Set) wVar2.CK;
            context = (Context) wVar2.CJ;
        } else {
            it = d68.f9.W(wVar).iterator();
        }
        while (it.hasNext()) {
            Set set2 = set;
            d54.j8 j8Var = new d54.j8(set2, (String) it.next(), context, h6Var, dkVar, hnVar, (byte) 4);
            wVar2.CJ = context;
            wVar2.CK = set2;
            wVar2.CL = h6Var;
            wVar2.CM = dkVar;
            wVar2.CN = hnVar;
            wVar2.CP = it;
            wVar2.CH = true;
            Object objC2 = p90.b9.C2(B, j8Var, wVar2);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static Object C(Context context, d68.bm bmVar, String str, k84.h6 h6Var, k84.dk dkVar, k84.hn hnVar, c67.bq bqVar) {
        Object objD = bqVar.CG;
        p51.j.F(objD);
        if (!bqVar.CH) {
            String strB5 = d98.fq.B5("\n(async (id, org) => {\ntry {\n  const kept = JSON.parse(localStorage.getItem(\"frame_kept_boot:\" + id));\n  if (!(kept.until > Date.now() && kept.org === org)) return null;\n  const copy = await fetch(\"/code/artifact/\" + id + \"?kept\", { cache: \"only-if-cached\", mode: \"same-origin\" });\n  if (!(Date.now() - new Date(copy.headers.get(\"date\")) < 7 * 86400000)) return null;\n  const headers = { ...Object.fromEntries(copy.headers), \"cache-control\": \"no-store\" };\n  const body = await copy.text();\n  if (!copy.ok || !body.match(/<html[^>]*>/)[0].includes(\" data-frame-kept=\")) return null;\n  let text = JSON.stringify({ headers, body });\n  for (const [, nonce] of JSON.stringify(headers).matchAll(/'nonce-([^']+)/g))\n    text = text.replaceAll(nonce, crypto.randomUUID());\n  return text;\n} catch {\n  return null;\n}\n})(\"", bmVar.JX, "\", ", f04.f1.BB(str), ").then((copy) => keptCopy.postMessage(String(copy)));\n");
            String str2 = bmVar.K0;
            String strB42 = bmVar.B48().B42();
            bqVar.CH = true;
            objD = D(strB5, str2, strB42, context, h6Var, dkVar, hnVar, new d70.bg(bqVar, (byte) 5));
            p59.b bVar = p59.b.CF;
            if (objD == bVar) {
                return bVar;
            }
        }
        String str3 = (String) objD;
        if (str3 == null) {
            return null;
        }
        q14.b bVar2 = q14.c.F;
        b64.q qVar = bVar2.C;
        pl plVar = (pl) bVar2.B(q10.b.C(g51.p.B(pl.class)), str3);
        if (plVar != null) {
            return new d70.bt(200, "text/html", "UTF-8", p52.bk.BD(plVar.B, d70.f.C), p79.b5.BT(plVar.C));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [k84.h6] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r12v4, types: [android.webkit.WebView, java.lang.Object, k84.cg] */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public static Object D(String str, String str2, String str3, Context context, k84.h6 h6Var, k84.dk dkVar, k84.hn hnVar, d70.bg bgVar) throws Throwable {
        Object objV = bgVar.CG;
        try {
            if (!bgVar.CH) {
                p51.j.F(objV);
                if (b98.r.C("WEB_MESSAGE_LISTENER")) {
                    String strN = ss.N("https://", str2, str3);
                    h6Var = (k84.cg) k84.r.G("ArtifactKeptCopy", new f3(context, h6Var, (byte) 0));
                    if (h6Var != 0) {
                        p90.b0 b0VarC = p90.b9.C();
                        try {
                            h6Var.getSettings().setJavaScriptEnabled(true);
                            h6Var.getSettings().setDomStorageEnabled(true);
                            h6Var.getSettings().setBlockNetworkLoads(true);
                            h6Var.setWebViewClient(new f5(dkVar, hnVar, strN, str, b0VarC));
                            b97.h.D(h6Var, "keptCopy", p52.v.B1("https://" + str2), new f4(b0VarC));
                            h6Var.loadDataWithBaseURL(strN, "", "text/html", "UTF-8", null);
                            bgVar.CJ = h6Var;
                            bgVar.CH = true;
                            objV = b0VarC.V(bgVar);
                            p59.b bVar = p59.b.CF;
                            h6Var = h6Var;
                            if (objV == bVar) {
                                return bVar;
                            }
                        } catch (Throwable th) {
                            th = th;
                            b0.c.Z(h6Var);
                            throw th;
                        }
                    }
                }
                return null;
            }
            k84.cg cgVar = (k84.cg) bgVar.CJ;
            p51.j.F(objV);
            h6Var = cgVar;
            b0.c.Z(h6Var);
            return objV;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
