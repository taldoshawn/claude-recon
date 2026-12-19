package d08;

import c70.wq;
import c89.dx;
import k32.fm;

/* JADX INFO: loaded from: classes3.dex */
public final class bg extends g51.c {
    public final e65.c6 JX;
    public final String JZ;
    public final String K0;
    public final String K1;
    public final String K2;
    public final String K3;
    public final String K4;
    public final q14.b4 K5;
    public final boolean K6;
    public final bh K7;
    public final int K8;
    public final boolean K9;
    public final boolean KB;
    public final dx KC;
    public final String KD;
    public final String KF;
    public final String KG;
    public final String KH;
    public final String KJ;
    public final String KK;

    public bg(e65.c6 c6Var, String str, String str2, String str3, String str4, String str5, String str6, q14.b4 b4Var, boolean z, bh bhVar, int i, boolean z8, boolean z10, dx dxVar, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.JX = c6Var;
        this.JZ = str;
        this.K0 = str2;
        this.K1 = str3;
        this.K2 = str4;
        this.K3 = str5;
        this.K4 = str6;
        this.K5 = b4Var;
        this.K6 = z;
        this.K7 = bhVar;
        this.K8 = i;
        this.K9 = z8;
        this.KB = z10;
        this.KC = dxVar;
        this.KD = str7;
        this.KF = str8;
        this.KG = str9;
        this.KH = str10;
        this.KJ = str11;
        this.KK = str12;
    }

    public static bg B40(bg bgVar, e65.c6 c6Var) {
        return new bg(c6Var, bgVar.JZ, bgVar.K0, bgVar.K1, bgVar.K2, bgVar.K3, bgVar.K4, bgVar.K5, bgVar.K6, bgVar.K7, bgVar.K8, bgVar.K9, bgVar.KB, bgVar.KC, bgVar.KD, bgVar.KF, bgVar.KG, bgVar.KH, bgVar.KJ, bgVar.KK);
    }

    @Override // g51.c
    public final Object B37() {
        fm fmVar = new fm(this.K0);
        Boolean boolValueOf = Boolean.valueOf(this.K6);
        int i = this.K8;
        return new Object[]{this.JX, this.JZ, fmVar, this.K1, this.K2, this.K3, this.K4, this.K5, boolValueOf, this.K7, i != 0 ? wq.L(i, 1) : null, Boolean.valueOf(this.K9), Boolean.valueOf(this.KB), this.KC, this.KD, this.KF, this.KG, this.KH, this.KJ, new fm(this.KK)};
    }

    public final String B38() {
        String str = this.KH;
        if (str != null) {
            return str;
        }
        String str2 = this.JZ;
        String str3 = this.K2;
        return (str3 == null || !p79.b5.C5(str2, str3.concat(":"), false)) ? p79.x.F1(str2, ":", str2) : p79.x.DF(str2, str3.concat(":"));
    }

    public final String B39() {
        String str = this.KD;
        return str == null ? this.K2 : str;
    }

    public final int B41() {
        return this.K8;
    }

    public final boolean B42() {
        bh bhVar = this.K7;
        if (bhVar != null) {
            return !bhVar.C;
        }
        return this.K8 == 1;
    }

    public final String B43() {
        return this.KG;
    }

    public final boolean B44() {
        return (this.K2 == null && this.KG != null) || this.KC == dx.CF;
    }

    public final String B45() {
        return this.KJ;
    }

    public final String B46() {
        return this.KF;
    }

    public final dx B47() {
        return this.KC;
    }

    public final bh B48() {
        return this.K7;
    }

    public final boolean B49() {
        return this.K7 == null && !this.KB;
    }

    public final int B50() {
        if (this.KB) {
            return 1;
        }
        return this.K7 != null ? 2 : 0;
    }

    public final Object B51(p69.g gVar, p69.g gVar2) {
        String str = this.K2;
        if (str != null) {
            return gVar2.invoke(str);
        }
        String str2 = this.KG;
        if (str2 != null) {
            return gVar.invoke(str2);
        }
        String str3 = this.KF;
        if (str3 != null) {
            return gVar2.invoke(str3);
        }
        return null;
    }

    public final boolean MM() {
        return this.KB;
    }

    public final String PR() {
        return this.K3;
    }

    public final String QS() {
        return this.JZ;
    }

    public final String WC() {
        return this.K0;
    }

    public final e65.c6 getId() {
        return this.JX;
    }
}
