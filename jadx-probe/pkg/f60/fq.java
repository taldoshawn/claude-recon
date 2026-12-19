package f60;

/* JADX INFO: loaded from: classes.dex */
public final class fq extends g51.c implements fv {
    public final fk JX;
    public final String JZ;
    public final hr K0;
    public final boolean K1;
    public final boolean K2;
    public final boolean K3;
    public final hs K4;
    public final String K5;
    public final boolean K6;

    public fq(fk fkVar, String str, hr hrVar, boolean z, boolean z8, boolean z10, hs hsVar, String str2, boolean z11, int i) {
        str = (i & 2) != 0 ? null : str;
        hrVar = (i & 4) != 0 ? null : hrVar;
        z = (i & 8) != 0 ? false : z;
        z8 = (i & 16) != 0 ? false : z8;
        z10 = (i & 32) != 0 ? false : z10;
        hsVar = (i & 64) != 0 ? null : hsVar;
        str2 = (i & 128) != 0 ? null : str2;
        z11 = (i & 256) != 0 ? false : z11;
        this.JX = fkVar;
        this.JZ = str;
        this.K0 = hrVar;
        this.K1 = z;
        this.K2 = z8;
        this.K3 = z10;
        this.K4 = hsVar;
        this.K5 = str2;
        this.K6 = z11;
    }

    @Override // g51.c
    public final Object B37() {
        Integer numValueOf = Integer.valueOf(this.JX.ordinal() + 1);
        hr hrVar = this.K0;
        Integer numValueOf2 = hrVar != null ? Integer.valueOf(hrVar.ordinal() + 1) : null;
        Boolean boolValueOf = Boolean.valueOf(this.K1);
        Boolean boolValueOf2 = Boolean.valueOf(this.K2);
        Boolean boolValueOf3 = Boolean.valueOf(this.K3);
        hs hsVar = this.K4;
        return new Object[]{numValueOf, this.JZ, numValueOf2, boolValueOf, boolValueOf2, boolValueOf3, hsVar != null ? Integer.valueOf(hsVar.ordinal() + 1) : null, this.K5, Boolean.valueOf(this.K6)};
    }
}
