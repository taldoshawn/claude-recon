package com.anthropic.claude.madewidget.contract;

import e8.l;
import g51.c;
import h88.c1;
import h88.cp;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import o80.k;
import p52.b2;
import p52.bs;
import p70.q;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends c {
    public final List B;
    public final Set C;
    public final Set D;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final int J;
    public final int K;
    public final boolean L;
    public final cp M;
    public final boolean N;
    public final cp P;
    public final int Q;
    public final int R;
    public final Set S;

    public b(List list, Set set, Set set2, boolean z, boolean z8, boolean z10, int i, int i24, boolean z11, cp cpVar, boolean z12, cp cpVar2, int i39, int i100, Set set3) {
        this.B = list;
        this.C = set;
        this.D = set2;
        this.F = z;
        this.G = z8;
        this.H = z10;
        this.J = i;
        this.K = i24;
        this.L = z11;
        this.M = cpVar;
        this.N = z12;
        this.P = cpVar2;
        this.Q = i39;
        this.R = i100;
        this.S = set3;
    }

    public static b B38(b bVar, List list, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, boolean z, boolean z8, boolean z10, int i, int i24, cp cpVar, cp cpVar2, int i39, int i100, LinkedHashSet linkedHashSet3, int i101) {
        if ((i101 & 1) != 0) {
            list = bVar.B;
        }
        Set set = linkedHashSet;
        if ((i101 & 2) != 0) {
            set = bVar.C;
        }
        Set set2 = linkedHashSet2;
        if ((i101 & 4) != 0) {
            set2 = bVar.D;
        }
        if ((i101 & 8) != 0) {
            z = bVar.F;
        }
        if ((i101 & 16) != 0) {
            z8 = bVar.G;
        }
        if ((i101 & 32) != 0) {
            z10 = bVar.H;
        }
        if ((i101 & 64) != 0) {
            i = bVar.J;
        }
        if ((i101 & 128) != 0) {
            i24 = bVar.K;
        }
        boolean z11 = (i101 & 256) != 0 ? bVar.L : true;
        if ((i101 & 512) != 0) {
            cpVar = bVar.M;
        }
        boolean z12 = (i101 & 1024) != 0 ? bVar.N : true;
        if ((i101 & 2048) != 0) {
            cpVar2 = bVar.P;
        }
        if ((i101 & 4096) != 0) {
            i39 = bVar.Q;
        }
        if ((i101 & 8192) != 0) {
            i100 = bVar.R;
        }
        Set set3 = linkedHashSet3;
        if ((i101 & 16384) != 0) {
            set3 = bVar.S;
        }
        return new b(list, set, set2, z, z8, z10, i, i24, z11, cpVar, z12, cpVar2, i39, i100, set3);
    }

    public final b B39(HostError hostError) {
        cp cpVar;
        String str;
        String str2 = hostError.CF;
        boolean z = hostError instanceof HostError.Refused;
        if (z && (str = ((HostError.Refused) hostError).CJ) != null) {
            return B38(this, null, null, bs.B9(this.D, str), false, false, false, 0, this.K + 1, null, null, 0, 0, null, 32635);
        }
        if (z) {
            b bVarB38 = B38(this, null, null, null, false, false, false, 0, this.K + 1, null, null, 0, 0, null, 32639);
            String str3 = ((HostError.Refused) hostError).CH;
            return str3 != null ? bVarB38.B40(str3, str2) : B38(bVarB38, null, null, null, false, false, true, 0, 0, null, null, 0, 0, null, 32735);
        }
        if (hostError instanceof HostError.Unavailable) {
            int i = this.J + 1;
            Set set = this.C;
            String str4 = ((HostError.Unavailable) hostError).CH;
            LinkedHashSet linkedHashSetB8 = bs.B8(set, bs.BC(str4 != null ? new c1(str4, l.B8(str2, " (can be temporary)")) : null));
            boolean z8 = true;
            if (!this.H && str4 != null) {
                z8 = false;
            }
            return B38(this, null, linkedHashSetB8, null, false, false, z8, i, 0, null, null, 0, 0, null, 32669);
        }
        boolean z10 = hostError instanceof HostError.InTrouble;
        if (z10 && ((HostError.InTrouble) hostError).CH == cp.CM) {
            return B38(this, null, null, null, false, false, false, 0, this.K + 1, null, null, 0, 0, null, 31615);
        }
        if (z10 && ((cpVar = ((HostError.InTrouble) hostError).CH) == cp.K4 || cpVar.B() != null)) {
            int i24 = this.K + 1;
            cp cpVar2 = this.P;
            if (cpVar2 != null) {
                cpVar = cpVar2;
            }
            return B38(this, null, null, null, false, false, false, 0, i24, null, cpVar, 0, 0, null, 30591);
        }
        if (!z10) {
            if (hostError instanceof HostError.Declined) {
                return B38(this, null, null, null, false, false, false, 0, 0, null, null, this.Q + 1, 0, null, 28671);
            }
            k.X();
            return null;
        }
        int i39 = this.J + 1;
        cp cpVar3 = this.M;
        if (cpVar3 == null) {
            cpVar3 = ((HostError.InTrouble) hostError).CH;
        }
        return B38(this, null, null, null, false, false, false, i39, 0, cpVar3, null, 0, 0, null, 32191);
    }

    public final b B40(String str, String str2) {
        c1 c1Var = new c1(str, str2);
        return B38(this, b2.BS(b2.D0(this.B, c1Var)), bs.B9(this.C, c1Var), null, false, false, false, 0, 0, null, null, 0, 0, null, 32764);
    }

    public final cp B41(boolean z) {
        List list;
        cp cpVar = this.M;
        if (cpVar == null && (cpVar = this.P) == null) {
            if (!this.N) {
                if (this.J == 0 && !this.H && ((list = this.B) == null || !list.isEmpty())) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            cpVar = cp.CN;
                            break;
                        }
                        if (q.H(((c1) it.next()).C, "this host is not reachable from widgets, so use another source and not a proxy or copy of this one")) {
                            cpVar = cp.K7;
                            break;
                        }
                    }
                } else {
                    cpVar = cp.CN;
                    break;
                }
            } else {
                cpVar = cp.CM;
            }
            if (!z && !this.F && (this.K + this.J <= 0 || this.L)) {
                return null;
            }
        }
        return cpVar;
    }

    public final String toString() {
        return "RequestLog";
    }
}
