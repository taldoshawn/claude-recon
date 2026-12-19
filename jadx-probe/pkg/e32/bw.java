package e32;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import d54.bj9;
import f16.b60;
import j18.f01;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class bw extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        super(2, null);
        this.CJ = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
        this.CP = obj5;
        this.JX = obj6;
        this.JZ = obj7;
        this.K0 = obj8;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0182  */
    /* JADX WARN: Code duplicated, block: B:90:0x018d  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean zEquals;
        Object lVar;
        Window window;
        View decorView;
        q8.c0 bsVar;
        int iD;
        byte b = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.K0;
        Object obj3 = this.JZ;
        Object obj4 = this.JX;
        Object obj5 = this.CN;
        Object obj6 = this.CK;
        Object obj7 = this.CM;
        Object obj8 = this.CP;
        Object obj9 = this.CL;
        byte b44 = 0;
        byte b56 = 3;
        switch (b) {
            case 0:
                c9 c9Var = (c9) obj9;
                p90.b8 b8Var = (p90.b8) this.CH;
                p51.j.F(obj);
                for (p51.k kVar : (List) obj6) {
                    p90.b9.BF(b8Var, null, 4, new bj9((Object) c9Var, kVar.CG, (String) obj5, (Serializable) obj8, obj4, kVar.CF, obj3, obj2, (byte) 4), 1);
                    c9Var.BB(1);
                    ((p70.b5) obj7).CF--;
                }
                break;
            case 1:
                f34.nj njVar = (f34.nj) obj5;
                f31.dm dmVar = (f31.dm) obj6;
                f15.gb gbVar = (f15.gb) obj9;
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p51.j.F(obj);
                h9.c6 c6Var = (h9.c6) obj8;
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    f01 f01VarN = dmVar.N();
                    String str = f01VarN != null ? f01VarN.B : null;
                    String str2 = gbVar != null ? ((f01) gbVar.CF).B : null;
                    if (str == null) {
                        zEquals = true;
                        if (str2 != null) {
                            zEquals = false;
                        }
                    } else if (str2 != null) {
                        zEquals = str.equals(str2);
                    } else {
                        zEquals = false;
                    }
                    z = zEquals ? false : true;
                }
                if (z) {
                    if (gbVar != null) {
                        f01 f01Var = (f01) gbVar.CF;
                        dmVar.BC();
                        dmVar.V.setValue(f31.d1.CG);
                        dmVar.BQ.setValue(f01Var.B50());
                        dmVar.B8(f01Var);
                        dmVar.B6.BQ(f01Var.B);
                        c68.m.H(dmVar.D, new c70.r((c70.ld) obj7, f01Var.B, c70.kb.CODE, (byte) 11));
                    } else {
                        dmVar.BC();
                    }
                    c6Var.setValue(Boolean.TRUE);
                }
                if (gbVar == null) {
                    p90.b9.BF(b8Var2, null, 0, new f16.js((com.anthropic.claude.code.remote.stores.b) obj4, b56), 3);
                }
                if (gbVar == null && (!njVar.L() || njVar.K() != null)) {
                    p90.b9.BF(b8Var2, null, 0, new b60(njVar, (byte) 4), 3);
                }
                p90.b9.BF(b8Var2, null, 0, new d37.hw(z, (Object) gbVar, obj3, obj2, (byte) 24), 3);
                if (gbVar == null) {
                    p90.b9.BF(b8Var2, null, 0, new f31.cf(dmVar, b44), 3);
                }
                break;
            default:
                j59.bd bdVar = (j59.bd) obj9;
                h34.gf gfVar = (h34.gf) obj8;
                j59.k kVar2 = (j59.k) obj7;
                p51.j.F(obj);
                j59.l lVar2 = (j59.l) obj6;
                WebView webViewG = lVar2.N() ? null : k84.r.G("Path-locked page loaded ahead", new j49.d3(kVar2, (Context) obj5, gfVar, (byte) 10));
                if (webViewG != null) {
                    m4.dt dtVar = (m4.dt) obj4;
                    e4.f2 f2Var = (e4.f2) obj3;
                    o6.d dVar = (o6.d) obj2;
                    try {
                        kVar2.G(webViewG, gfVar);
                        j59.bl blVar = kVar2.K;
                        blVar.B = lVar2.B;
                        webViewG.setWebViewClient(blVar);
                        try {
                            webViewG.layout(0, 0, (int) (dtVar.B() >> 32), (int) (dtVar.B() & 4294967295L));
                            if (bdVar.X) {
                                k84.cg cgVar = webViewG instanceof k84.cg ? (k84.cg) webViewG : null;
                                if (cgVar != null && cgVar.KJ != (iD = f2Var.D(dVar))) {
                                    cgVar.KJ = iD;
                                    if (!cgVar.KL) {
                                        cgVar.KL = true;
                                        cgVar.post(new k84.cd(cgVar, (byte) 3));
                                    }
                                }
                                Activity activity = (Activity) gfVar.F;
                                if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                                    Field field = q8.bc_.B;
                                    q8.cd cdVarB = q8.b3.B(decorView);
                                    if (cdVarB != null) {
                                        int i = Build.VERSION.SDK_INT;
                                        if (i >= 36) {
                                            bsVar = new q8.bz(cdVarB);
                                        } else if (i >= 35) {
                                            bsVar = new q8.bx(cdVarB);
                                        } else if (i >= 34) {
                                            bsVar = new q8.bw(cdVarB);
                                        } else if (i >= 31) {
                                            bsVar = new q8.bv(cdVarB);
                                        } else if (i >= 30) {
                                            bsVar = new q8.bt(cdVarB);
                                        } else {
                                            bsVar = i >= 29 ? new q8.bs(cdVarB) : new q8.br(cdVarB);
                                        }
                                        bsVar.F(8, p8.c.G);
                                        bsVar.M(8, false);
                                        q8.bc_.D(webViewG, bsVar.C());
                                    }
                                }
                            }
                            boolean zD = kVar2.D(webViewG, true);
                            if (lVar2.N()) {
                                webViewG.loadUrl(lVar2.C);
                            }
                            lVar = Boolean.valueOf(zD);
                        } catch (Throwable th) {
                            th = th;
                            lVar = new p51.l(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    Throwable thB = p51.m.B(lVar);
                    if (thB != null) {
                        g59.b1 b1Var = g59.b1.B;
                        g59.b1.L(thB, "A path-locked page couldn't be loaded ahead", g59.z.CG, 8);
                    }
                    if (lVar instanceof p51.l) {
                        lVar = null;
                    }
                    if (!p70.q.H(lVar, Boolean.TRUE)) {
                        if (lVar2.N()) {
                            lVar2.L();
                        } else {
                            try {
                                kVar2.B(webViewG);
                                break;
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                bdVar.J.invoke();
                break;
        }
        return b2Var;
    }
}
