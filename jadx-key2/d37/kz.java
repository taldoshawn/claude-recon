package d37;

import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.router.model.Overlay;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kz {
    public final p69.b B;
    public final p69.g C;
    public final p69.g D;
    public final i33.bl F;
    public final g29.d G;
    public final k67.dr H;
    public Overlay J;
    public Overlay K;
    public boolean L;

    public kz(p69.b bVar, p69.g gVar, p69.g gVar2, i33.bl blVar, g29.d dVar, k67.dr drVar) {
        this.B = bVar;
        this.C = gVar;
        this.D = gVar2;
        this.F = blVar;
        this.G = dVar;
        this.H = drVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    public final kw B(kx kxVar) {
        kw kvVar;
        boolean z;
        Overlay overlay = this.J;
        Overlay overlay2 = this.K;
        Overlay overlay3 = kxVar.B;
        ClaudeAppOverlay.None none = ClaudeAppOverlay.None.INSTANCE;
        if (!p70.q.H(overlay3, none) || (!p70.q.H(overlay, ClaudeAppOverlay.QuietHoursNotice.INSTANCE) && !p70.q.H(overlay, ClaudeAppOverlay.BreakSuggestionSheet.INSTANCE))) {
            overlay = overlay2;
        }
        if (overlay == null) {
            overlay = null;
        } else {
            if (overlay.equals(ClaudeAppOverlay.QuietHoursNotice.INSTANCE)) {
                z = kxVar.H;
            } else {
                z = true;
                if (overlay.equals(ClaudeAppOverlay.BreakSuggestionSheet.INSTANCE)) {
                    z = kxVar.J;
                }
            }
            if (!z) {
                overlay = null;
            }
        }
        this.K = overlay;
        boolean z8 = false;
        if (kxVar.C && (this.L || kxVar.F)) {
            z8 = true;
        }
        this.L = z8;
        kx kxVarB = kx.B(kxVar, z8, 119);
        boolean z10 = kxVarB.J;
        boolean z11 = kxVarB.H;
        Overlay overlay4 = this.K;
        Overlay overlay5 = kxVarB.B;
        boolean z12 = kxVarB.F;
        boolean z13 = kxVarB.C;
        kt ktVar = kt.CH;
        ks ksVar = ks.CH;
        if (z13) {
            ClaudeAppOverlay.QuietHoursNotice quietHoursNotice = ClaudeAppOverlay.QuietHoursNotice.INSTANCE;
            if (p70.q.H(overlay5, quietHoursNotice)) {
                if (!z12) {
                    if (kxVarB.G) {
                        if (!overlay5.equals(quietHoursNotice)) {
                            z11 = z10;
                            if (!overlay5.equals(ClaudeAppOverlay.BreakSuggestionSheet.INSTANCE)) {
                                z11 = true;
                            }
                        }
                        if (!z11) {
                        }
                    }
                    kvVar = ksVar;
                }
                kvVar = ktVar;
            } else {
                ClaudeAppOverlay.BreakSuggestionSheet breakSuggestionSheet = ClaudeAppOverlay.BreakSuggestionSheet.INSTANCE;
                if (p70.q.H(overlay5, breakSuggestionSheet)) {
                    if (z12) {
                        kvVar = ktVar;
                    }
                } else if (p70.q.H(overlay5, none) && !kxVarB.D && !z12) {
                    if (z11 && !p70.q.H(overlay4, quietHoursNotice)) {
                        kvVar = new kv(quietHoursNotice);
                    } else if (z10 && !p70.q.H(overlay4, breakSuggestionSheet)) {
                        kvVar = new kv(breakSuggestionSheet);
                    }
                }
                kvVar = ksVar;
            }
        } else {
            kvVar = ksVar;
        }
        if (kvVar.equals(ktVar)) {
            this.D.invoke(overlay3);
        } else if (kvVar instanceof kv) {
            this.C.invoke(((kv) kvVar).B38());
        } else if (!kvVar.equals(ksVar)) {
            o80.k.X();
            return null;
        }
        this.J = overlay3;
        return kvVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    public final kx C() {
        boolean z;
        p80.n nVar;
        boolean zC;
        Overlay overlay = (Overlay) this.B.invoke();
        boolean zF = this.G.F();
        i33.bl blVar = this.F;
        h9.cj cjVar = blVar.S;
        g62.c cVar = blVar.J;
        g07.b bVar = blVar.K;
        i33.b2 b2Var = blVar.C;
        h9.cj cjVar2 = blVar.V;
        boolean zBooleanValue = ((Boolean) cjVar.getValue()).booleanValue();
        k67.dr drVar = this.H;
        boolean z8 = false;
        if (drVar != null && drVar.B.N() > 0) {
            z8 = true;
        }
        boolean z10 = ((List) cjVar2.getValue()) != null;
        if (b2Var.C()) {
            if (!((i59.b) bVar).B() || !((Boolean) blVar.Z.getValue()).booleanValue()) {
                p80.n nVarF = cVar.F();
                p80.n nVar2 = (p80.n) blVar.W.getValue();
                List list = (List) cjVar2.getValue();
                if (list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            p76.t tVar = (p76.t) it.next();
                            if (!tVar.B(nVarF) || (nVar2 != null && ((p80.n) tVar.B6()).compareTo(nVar2) <= 0)) {
                            }
                        }
                    }
                }
                z = false;
            }
            z = true;
        } else {
            z = false;
        }
        if (!b2Var.C()) {
            zC = false;
        } else if (((i59.b) bVar).B()) {
            zC = true;
            if (!((Boolean) blVar.B0.getValue()).booleanValue()) {
                if (!((Boolean) blVar.X.getValue()).booleanValue() || ((Boolean) blVar.D.S.getValue()).booleanValue() || ((nVar = (p80.n) blVar.BD.getValue()) != null && cVar.F().compareTo(nVar) < 0)) {
                    zC = false;
                } else {
                    zC = blVar.C(blVar.J());
                }
            }
        } else if (((Boolean) blVar.X.getValue()).booleanValue()) {
            zC = false;
        } else {
            zC = false;
        }
        return new kx(overlay, zF, zBooleanValue, z8, z10, z, zC);
    }
}
