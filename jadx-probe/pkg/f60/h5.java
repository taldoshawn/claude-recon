package f60;

import f88.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class h5 extends g51.c {
    public final String JX;
    public final boolean JZ;
    public final Long K0;
    public final Long K1;
    public final c70.gn K2;
    public final f88.l K3;
    public final kd K4;
    public final f88.b K5;

    public h5(String str, boolean z, Long l, Long l52, c70.gn gnVar, f88.l lVar, kd kdVar, f88.b bVar) {
        this.JX = str;
        this.JZ = z;
        this.K0 = l;
        this.K1 = l52;
        this.K2 = gnVar;
        this.K3 = lVar;
        this.K4 = kdVar;
        this.K5 = bVar;
    }

    public static h5 B38(h5 h5Var, kd kdVar, f88.b bVar, int i) {
        String str = h5Var.JX;
        boolean z = h5Var.JZ;
        Long l = h5Var.K0;
        Long l52 = h5Var.K1;
        c70.gn gnVar = h5Var.K2;
        f88.l lVar = h5Var.K3;
        if ((i & 64) != 0) {
            kdVar = h5Var.K4;
        }
        if ((i & 128) != 0) {
            bVar = h5Var.K5;
        }
        h5Var.getClass();
        return new h5(str, z, l, l52, gnVar, lVar, kdVar, bVar);
    }

    @Override // g51.c
    public final Object B37() {
        String str = this.JX;
        k32.dn dnVar = str != null ? new k32.dn(str) : null;
        Boolean boolValueOf = Boolean.valueOf(this.JZ);
        c70.gn gnVar = this.K2;
        return new Object[]{dnVar, boolValueOf, this.K0, this.K1, gnVar != null ? Integer.valueOf(gnVar.ordinal() + 1) : null, this.K3, this.K4, this.K5};
    }

    public final f88.b B39() {
        return this.K5;
    }

    public final f88.l B40() {
        return this.K3;
    }

    public final c70.gn B41() {
        return this.K2;
    }

    public final kd B42() {
        return this.K4;
    }

    public final String B43() {
        return this.JX;
    }

    public final boolean B44() {
        return this.JZ;
    }

    public final Long B45() {
        return this.K0;
    }

    public final Long B46() {
        return this.K1;
    }

    public /* synthetic */ h5(String str, boolean z, Long l, Long l52, c70.gn gnVar, f88.l lVar) {
        this(str, z, l, l52, gnVar, lVar, null, null);
    }
}
