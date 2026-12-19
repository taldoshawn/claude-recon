package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ gc(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0107  */
    /* JADX WARN: Code duplicated, block: B:71:0x0112  */
    @Override // p69.b
    public final Object invoke() {
        h9 h9VarV8;
        boolean zEquals;
        int iIntValue;
        byte b = this.CF;
        z = false;
        z = false;
        z = false;
        boolean z = false;
        z = false;
        boolean z8 = false;
        z = false;
        z = false;
        boolean z10 = false;
        z = false;
        boolean z11 = false;
        z = false;
        z = false;
        boolean z12 = false;
        z = false;
        boolean z13 = false;
        z = false;
        z = false;
        z = false;
        boolean z14 = false;
        z = false;
        z = false;
        boolean z15 = false;
        z = false;
        boolean z16 = false;
        z = false;
        z = false;
        z = false;
        boolean z17 = false;
        z = false;
        z = false;
        z = false;
        boolean z18 = false;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                g21.k kVar = k0Var.JZ.B;
                k2.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, k2.X()));
            case 1:
                return Boolean.valueOf(k0Var.TX().length() > 0 || k0Var.RN().X());
            case 2:
                if (k0Var.S5().CR() && k0Var.V3() != null && !k0Var.Z8() && !k0Var.Z5()) {
                    z18 = true;
                }
                return Boolean.valueOf(z18);
            case 3:
                if (((k0Var.XG() || k0Var.S5().BK() != null) ? p70.q.H(k0Var.S5().BD(), Boolean.FALSE) : k0Var.S5().B0() == null) && k0Var.VG() == null && !k0Var.XS() && p70.q.H(k0Var.S5().B(), k26.r.INSTANCE)) {
                    z17 = true;
                }
                return Boolean.valueOf(z17);
            case 4:
                return Boolean.valueOf(k0Var.S5().B3());
            case 5:
                if (k0Var.XS() || k0Var.WK()) {
                    g21.k kVar2 = k0Var.JZ.B;
                    k2.C.getClass();
                    if (g21.p.N(kVar2, k2.BC())) {
                        z16 = true;
                    }
                }
                return Boolean.valueOf(z16);
            case 6:
                return Boolean.valueOf(k0Var.XS());
            case 7:
                String strW5 = k0Var.W5();
                if (strW5 != null && (!strW5.equals(k0Var.N3.G().CH.toString())) && !k0Var.RX.G()) {
                    z15 = true;
                }
                return Boolean.valueOf(z15);
            case 8:
                p51.k kVar3 = (p51.k) k0Var.CJ.J.get(new lz(k0Var.TQ(), k0Var.V4()));
                if (kVar3 != null) {
                    return (pp) kVar3.CF;
                }
                return null;
            case 9:
                mz mzVar = k0Var.L5;
                if (((ms) ((h9.cj) mzVar.F).getValue()) == ms.CJ && !mzVar.D().isEmpty() && p79.x.D1(k0Var.BC6()) && !k0Var.RN().X()) {
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            case 10:
                return (c84.cd) k0Var.NJ.getValue();
            case 11:
                return Boolean.valueOf(k0Var.NK.C());
            case 12:
                return k0Var.NL.D();
            case 13:
                return (l9) k0Var.NK.C.getValue();
            case 14:
                return (l9) k0Var.NL.F.getValue();
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                hm hmVarVV = k0Var.VV();
                if (hmVarVV != null && (!k0Var.BB4(hmVarVV))) {
                    z13 = true;
                }
                return Boolean.valueOf(z13);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                if (!k0Var.SW() && k0Var.NB.N() == 0 && ((h9VarV8 = k0Var.V8()) == null || !p79.x.D1(h9VarV8.B) || !new px(h9VarV8.C).equals(k0Var.VD()))) {
                    z12 = true;
                }
                return Boolean.valueOf(z12);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(!k0Var.SW());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return Boolean.valueOf(k0Var.XG());
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.valueOf(!k0Var.SW());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                if (k0Var.SR()) {
                    return Boolean.valueOf(k0Var.T9());
                }
                return null;
            case 21:
                if (!k0Var.SR()) {
                    return null;
                }
                if (k0Var.SW() && k0Var.WB() != null) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Boolean.valueOf(k0Var.VG() != null);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return k0Var.RR();
            case 24:
                if (!k0Var.SR()) {
                    return null;
                }
                if (k0Var.SW()) {
                    rs rsVar = k0Var.CG.K;
                    rsVar.getClass();
                    if (rsVar != rs.CF || k0Var.XS() || k0Var.RX.G() || k0Var.X7()) {
                        z10 = true;
                    } else if (((Boolean) k0Var.KX.getValue()).booleanValue()) {
                        k32.dn dnVar = (k32.dn) k0Var.L0.getValue();
                        String str = dnVar != null ? dnVar.B : null;
                        String strVG = k0Var.VG();
                        if (str == null) {
                            if (strVG == null) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (strVG == null) {
                            zEquals = false;
                        } else {
                            zEquals = str.equals(strVG);
                        }
                        if (!zEquals) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 25:
                if (k0Var.JZ.D() && k0Var.JX.D() == null) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 26:
                k3 k3Var = k0Var.JZ;
                g3.w wVar = k0Var.N3;
                if (k3Var.D() && k0Var.JX.D() == null) {
                    long j = wVar.G().CJ;
                    if (n4.br.F(j) && k30.b.K(wVar.G().CH, (int) (j >> 32), '/') != null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 27:
                Boolean boolValueOf = Boolean.valueOf(k0Var.S5().CM());
                if (!k0Var.SR() || k0Var.Z0()) {
                    return null;
                }
                return boolValueOf;
            case 28:
                e37.j jVarPN = k0.PN(k0Var, k0Var.V6(), 2);
                m1 m1Var = k0Var.KL;
                m3 m3Var = m1Var.B;
                lz lzVar = new lz(m1Var.C, m1Var.D);
                synchronized (m3Var.C) {
                    Integer num = (Integer) m3Var.F.get(lzVar);
                    iIntValue = num != null ? num.intValue() : 0;
                    break;
                }
                return new p51.k(jVarPN, Integer.valueOf(iIntValue - m1Var.L.N()));
            default:
                return Boolean.valueOf(k0Var.RQ);
        }
    }
}
