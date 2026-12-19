package com.anthropic.claude.chat.navigation;

import com.anthropic.claude.project.navigation.ProjectDetails;
import com.anthropic.claude.ui.navigation.PickedFromList;
import com.anthropic.router.model.Destination;
import d54.dz;
import d98.b49;
import d98.b50;
import i75.cg;
import j77.z;
import k26.g;
import k26.r;
import k26.s;
import k32.bp;
import k58.bg;
import k58.c5;
import k58.cv;
import k58.dn;
import o80.k;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public final class Chat implements Destination, bg, PickedFromList, cv, c5, dn {
    public static final String a = "com.anthropic.claude.chat.navigation.Chat\nparams\nc:#0";
    public final b50 B;

    public Chat(b50 b50Var) {
        this.B = b50Var;
    }

    public static Object a(int i, Object obj) {
        return b49.B;
    }

    @Override // g32.j
    public final int B() {
        b50 b50Var = this.B;
        g gVar = b50Var.B;
        if (gVar == null) {
            k.X();
            return 0;
        }
        if (gVar instanceof k26.c) {
            if (b50Var.L() != null) {
                return 2;
            }
        } else if (!(gVar instanceof k26.f) || ((k26.f) gVar).B.ordinal() == 1) {
            return 2;
        }
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean B30() {
        return true;
    }

    @Override // k58.dn
    public final String B35() {
        return this.B.M();
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.claude.ui.navigation.PickedFromList
    public final Object CJ() {
        b50 b50Var = this.B;
        if (b50Var.D) {
            return null;
        }
        return b50Var.B;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    @Override // com.anthropic.router.model.Destination
    public final Destination CM(Destination destination) {
        boolean z;
        b50 b50Var = this.B;
        if (!b50Var.Q) {
            z = destination.TH();
        }
        return new Chat(b50.B(b50Var, null, null, null, false, null, false, false, false, z, destination.FB(), false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, -12289, -1, 4095));
    }

    @Override // com.anthropic.router.model.Destination
    public final l04.c CT() {
        return j67.b.CH;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean FB() {
        return this.B.R;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean JD(Destination destination) {
        String strM = this.B.M();
        if (strM != null && (destination instanceof dn) && !(destination instanceof Chat)) {
            String strB35 = ((dn) destination).B35();
            String strC0 = strB35 != null ? z.C0(strB35) : null;
            if (strC0 != null ? strC0.equals(z.C0(strM)) : false) {
                return true;
            }
        }
        return false;
    }

    @Override // com.anthropic.router.model.Destination
    public final int K2() {
        b50 b50Var = this.B;
        return ((b50Var.B instanceof k26.d) && q.H(b50Var.BT, r.INSTANCE)) ? 1 : 3;
    }

    @Override // k58.bg
    public final boolean MD() {
        return this.B.N;
    }

    @Override // com.anthropic.router.model.Destination
    public final int SD() {
        b50 b50Var = this.B;
        return ((b50Var.B instanceof k26.d) && q.H(b50Var.BT, r.INSTANCE)) ? 1 : 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean TH() {
        return this.B.Q;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return this.B.K;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VX(Destination destination) {
        if ((this.B.P() == null && this.B.N() == null) || this.B.H() || !(destination instanceof Chat)) {
            return false;
        }
        b50 b50Var = ((Chat) destination).B;
        return (b50Var.K || b50Var.P) ? false : true;
    }

    @Override // k58.cv
    public final boolean XM(Destination destination) {
        if (!(destination instanceof Chat)) {
            return false;
        }
        b50 b50Var = this.B;
        b50 b50Var2 = ((Chat) destination).B;
        g gVar = b50Var.B;
        int iB8 = dz.B8(gVar);
        if (iB8 == -1) {
            k.X();
            return false;
        }
        boolean zEquals = false;
        if (iB8 != 0) {
            if (iB8 != 1) {
                zEquals = b50Var2.C1;
            } else {
                String str = b50Var2.L;
                String str2 = ((k26.f) gVar).C;
                if (str != null) {
                    zEquals = str.equals(str2);
                }
            }
        }
        return zEquals;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Chat) && q.H(this.B, ((Chat) obj).B);
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        s sVar = this.B.BT;
        if (q.H(sVar, r.INSTANCE)) {
            return new bp(this.B.C());
        }
        if (sVar instanceof k26.q) {
            return new p51.k(new bp(this.B.C()), sVar);
        }
        k.X();
        return null;
    }

    @Override // com.anthropic.router.model.Destination
    public final Destination getParent() {
        String str = this.B.C;
        if (str != null) {
            return new ProjectDetails(new cg(str));
        }
        return null;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }
}
