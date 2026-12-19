package f60;

import f88.k7;
import f88.m2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class hc extends g51.c implements hf {
    public final jl JX;
    public final String JZ;
    public final String K0;
    public final k7 K1;
    public final String K2;
    public final List K3;
    public final List K4;
    public final boolean K5;
    public final Set K6;
    public final jk K7;
    public final List K8;
    public final List K9;
    public final Boolean KB;
    public final boolean KC;
    public final boolean KD;
    public final m2 KF;
    public final List KG;
    public final List KH;
    public final String KJ;
    public final k26.b9 KK;

    public hc(jl jlVar, String str, String str2, k7 k7Var, String str3, List list, List list2, boolean z, Set set, jk jkVar, List list3, List list4, Boolean bool, boolean z8, boolean z10, m2 m2Var, List list5, List list6, String str4, k26.b9 b9Var) {
        this.JX = jlVar;
        this.JZ = str;
        this.K0 = str2;
        this.K1 = k7Var;
        this.K2 = str3;
        this.K3 = list;
        this.K4 = list2;
        this.K5 = z;
        this.K6 = set;
        this.K7 = jkVar;
        this.K8 = list3;
        this.K9 = list4;
        this.KB = bool;
        this.KC = z8;
        this.KD = z10;
        this.KF = m2Var;
        this.KG = list5;
        this.KH = list6;
        this.KJ = str4;
        this.KK = b9Var;
    }

    public static hc B38(hc hcVar, k7 k7Var, String str, ArrayList arrayList, List list, LinkedHashSet linkedHashSet, List list2, List list3, Boolean bool, boolean z, boolean z8, m2 m2Var, ArrayList arrayList2, List list4, String str2, k26.b9 b9Var, int i) {
        jl jlVar = hcVar.JX;
        String str3 = hcVar.JZ;
        String str4 = hcVar.K0;
        if ((i & 8) != 0) {
            k7Var = hcVar.K1;
        }
        if ((i & 16) != 0) {
            str = hcVar.K2;
        }
        List list5 = arrayList;
        if ((i & 32) != 0) {
            list5 = hcVar.K3;
        }
        if ((i & 64) != 0) {
            list = hcVar.K4;
        }
        boolean z10 = hcVar.K5;
        Set set = linkedHashSet;
        if ((i & 256) != 0) {
            set = hcVar.K6;
        }
        jk jkVar = hcVar.K7;
        if ((i & 1024) != 0) {
            list2 = hcVar.K8;
        }
        if ((i & 2048) != 0) {
            list3 = hcVar.K9;
        }
        if ((i & 4096) != 0) {
            bool = hcVar.KB;
        }
        if ((i & 8192) != 0) {
            z = hcVar.KC;
        }
        if ((i & 16384) != 0) {
            z8 = hcVar.KD;
        }
        if ((32768 & i) != 0) {
            m2Var = hcVar.KF;
        }
        List list6 = arrayList2;
        if ((65536 & i) != 0) {
            list6 = hcVar.KG;
        }
        if ((131072 & i) != 0) {
            list4 = hcVar.KH;
        }
        if ((262144 & i) != 0) {
            str2 = hcVar.KJ;
        }
        if ((524288 & i) != 0) {
            b9Var = hcVar.KK;
        }
        hcVar.getClass();
        return new hc(jlVar, str3, str4, k7Var, str, list5, list, z10, set, jkVar, list2, list3, bool, z, z8, m2Var, list6, list4, str2, b9Var);
    }

    @Override // g51.c
    public final Object B37() {
        k32.d5 d5Var = new k32.d5(this.JZ);
        k32.d5 d5Var2 = new k32.d5(this.K0);
        Boolean boolValueOf = Boolean.valueOf(this.K5);
        Boolean boolValueOf2 = Boolean.valueOf(this.KC);
        Boolean boolValueOf3 = Boolean.valueOf(this.KD);
        m2 m2Var = this.KF;
        Integer numValueOf = m2Var != null ? Integer.valueOf(m2Var.ordinal() + 1) : null;
        String str = this.KJ;
        return new Object[]{this.JX, d5Var, d5Var2, this.K1, this.K2, this.K3, this.K4, boolValueOf, this.K6, this.K7, this.K8, this.K9, this.KB, boolValueOf2, boolValueOf3, numValueOf, this.KG, this.KH, str != null ? new k32.c2(str) : null, this.KK};
    }

    public final List B39() {
        return this.K4;
    }

    public final List B40() {
        return this.K3;
    }

    public final List B41() {
        return this.K8;
    }

    public final List B42() {
        return this.KH;
    }

    public final boolean B43() {
        return this.K5;
    }

    public final Set B44() {
        return this.K6;
    }

    public final k26.b9 B45() {
        return this.KK;
    }

    public final List B46() {
        return this.K9;
    }

    public final m2 B47() {
        return this.KF;
    }

    public final String B48() {
        return this.KK == null ? this.K2 : "";
    }

    public final Boolean B49() {
        return this.KB;
    }

    public final jk B50() {
        return this.K7;
    }

    public final jl B51() {
        return this.JX;
    }

    @Override // f60.hf
    public final jn CG() {
        return this.JX;
    }

    @Override // f60.hf
    public final String FJ() {
        return this.K0;
    }

    @Override // f60.hf
    public final String PV() {
        return this.JZ;
    }

    @Override // f60.hf
    public final k7 getIntent() {
        return this.K1;
    }

    public final String getText() {
        return this.K2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ hc(jl jlVar, String str, String str2, k7 k7Var, String str3, List list, List list2, boolean z, Set set, jk jkVar, Boolean bool) {
        p52.b9 b9Var = p52.b9.CF;
        this(jlVar, str, str2, k7Var, str3, list, list2, z, set, jkVar, b9Var, b9Var, bool, false, false, null, b9Var, b9Var, null, null);
    }
}
