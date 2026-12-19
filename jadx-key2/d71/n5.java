package d71;

import android.webkit.WebChromeClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n5 extends p70.n implements p69.b {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(Object obj, byte b) {
        super(0, obj, null, "", "3cb029ddd902", 0);
        this.CF = b;
        switch (b) {
            case 13:
                super(0, obj, null, "", "d721b88ef346", 0);
                break;
            case 14:
                super(0, obj, null, "", "830060d62a49", 0);
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
            case 21:
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
            default:
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                super(0, obj, null, "", "d187ba2310ed", 0);
                break;
            case 24:
                super(0, obj, null, "", "59acba6f411c", 0);
                break;
            case 25:
                super(0, obj, null, "", "772f96a3f69d", 0);
                break;
            case 26:
                super(0, obj, null, "", "36a9425151cd", 0);
                break;
            case 27:
                super(0, obj, null, "", "fd0711b4d14a", 0);
                break;
            case 28:
                super(0, obj, null, "", "c5a1642738f1", 0);
                break;
            case 29:
                super(0, obj, null, "", "8f1fbf52bfa6", 0);
                break;
        }
    }

    @Override // p69.b
    public final Object invoke() {
        String str;
        p90.cx cxVar;
        c79.b5 b5Var;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                d69.g1 g1Var = (d69.g1) this.receiver;
                g1Var.M5.P(g1Var.M5.N() + 1);
                return b2Var;
            case 1:
                d2.fn.Q(1, ((d69.g1) this.receiver).M6);
                return b2Var;
            case 2:
                d69.f8 f8Var = (d69.f8) this.receiver;
                if (((Boolean) f8Var.J.getValue()).booleanValue()) {
                    f8Var.K.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 3:
                ((WebChromeClient.CustomViewCallback) this.receiver).onCustomViewHidden();
                return b2Var;
            case 4:
                ((i05.cj) this.receiver).B();
                return b2Var;
            case 5:
                q qVar = ((hf) this.receiver).B;
                g1.B6(qVar.B, qVar.F, true);
                return b2Var;
            case 6:
                ((d69.g1) this.receiver).H();
                return b2Var;
            case 7:
                d72.dn dnVar = (d72.dn) this.receiver;
                d72.ct ctVarB = dnVar.B();
                d72.ds dsVar = dnVar.V;
                d72.cr crVar = ctVarB instanceof d72.cr ? (d72.cr) ctVarB : null;
                if (crVar != null) {
                    d72.hl hlVar = crVar.C;
                    if (!(hlVar instanceof d72.hj) && !(hlVar instanceof d72.hg)) {
                        d72.ds.T(dsVar, false, dnVar.D, 2);
                        if (dsVar.N().contains(dnVar)) {
                            d72.dn.G(dnVar, crVar, null, null, 30);
                        }
                    }
                }
                return b2Var;
            case 8:
                d72.dn dnVar2 = (d72.dn) this.receiver;
                d72.ct ctVarB2 = dnVar2.B();
                d72.cp cpVar = !(ctVarB2 instanceof d72.cp) ? null : (d72.cp) ctVarB2;
                if (cpVar != null) {
                    if (f07.b5.BT(true, p70.q.H(cpVar.B, d72.hp.CH), ((Boolean) dnVar2.V.M.invoke()).booleanValue())) {
                        dnVar2.K.B();
                    } else {
                        dnVar2.J();
                    }
                }
                return b2Var;
            case 9:
                d72.dn dnVar3 = (d72.dn) this.receiver;
                d72.ct ctVarB3 = dnVar3.B();
                d72.cr crVar2 = ctVarB3 instanceof d72.cr ? (d72.cr) ctVarB3 : null;
                if (crVar2 == null) {
                    return b2Var;
                }
                d72.hl hlVar2 = crVar2.C;
                if (hlVar2 instanceof d72.hf) {
                    str = ((d72.hf) hlVar2).B;
                    if (str == null) {
                        return b2Var;
                    }
                } else {
                    if (!(hlVar2 instanceof d72.hh)) {
                        if (p70.q.H(hlVar2, d72.hj.CH) || (hlVar2 instanceof d72.hg) || (hlVar2 instanceof d72.hk)) {
                            return b2Var;
                        }
                        o80.k.X();
                        return null;
                    }
                    str = ((d72.hh) hlVar2).B;
                }
                dnVar3.J.setValue(d72.cr.B38(crVar2, null, new d72.hg(str), 13));
                d72.m1 m1Var = (d72.m1) dnVar3.G.getValue();
                d72.ds dsVar2 = dnVar3.V;
                dnVar3.M = p90.b9.BF(dsVar2.B, null, 0, new c72.b7((Object) dnVar3, (Object) m1Var, (Object) str, (Object) crVar2, (Object) dsVar2, (byte) 5), 3);
                return b2Var;
            case 10:
                return Float.valueOf(((k56.bk) this.receiver).C());
            case 11:
                ((e50.cb) this.receiver).G();
                return b2Var;
            case 12:
                ((d72.np) this.receiver).C(new c70.b((byte) 7));
                return b2Var;
            case 13:
                ((d72.np) this.receiver).C(new c70.b((byte) 8));
                return b2Var;
            case 14:
                ((d72.np) this.receiver).C(new c70.b((byte) 9));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((g12.z) this.receiver).D();
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((g12.z) this.receiver).J();
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Long.valueOf(((g62.c) this.receiver).B());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((d72.jg) this.receiver).R2();
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Long.valueOf(((g62.c) this.receiver).B());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                d72.cw cwVarJ = ((d72.cz) this.receiver).J();
                if (cwVarJ != null) {
                    cwVarJ.H.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 21:
                return Long.valueOf(((g62.c) this.receiver).B());
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                d72.jg jgVar = (d72.jg) this.receiver;
                boolean z = true;
                if (!jgVar.P2() && (((cxVar = jgVar.MT) == null || !cxVar.F()) && !jgVar.N1.C(jgVar.MR.B))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d72.jg jgVar2 = (d72.jg) this.receiver;
                if (((d72.q1) jgVar2.MC.getValue()) == null) {
                    jgVar2.MC.setValue(d72.q1.CF);
                    p90.b9.BF(jgVar2.CF, null, 0, new d37.c0(jgVar2, (byte) 11), 3);
                }
                return b2Var;
            case 24:
                d72.jg jgVar3 = (d72.jg) this.receiver;
                c79.dw dwVarPF = jgVar3.PF();
                h9.cj cjVar = jgVar3.M8;
                if (dwVarPF != null && (b5Var = dwVarPF.G) != null) {
                    if (((Boolean) cjVar.getValue()).booleanValue()) {
                        b5Var = null;
                    }
                    if (b5Var != null) {
                        cjVar.setValue(Boolean.TRUE);
                        c68.m.H(jgVar3.CL, new c70.w((byte) 5, b5Var.C));
                        p90.b9.BF(jgVar3.CF, null, 0, new d69.fp((Object) jgVar3, (Object) b5Var, (byte) 24), 3);
                    }
                }
                return b2Var;
            case 25:
                d72.jg jgVar4 = (d72.jg) this.receiver;
                jgVar4.N5.setValue(null);
                jgVar4.LD.setValue(Boolean.FALSE);
                return b2Var;
            case 26:
                d72.jg jgVar5 = (d72.jg) this.receiver;
                d72.g8 g8Var = (d72.g8) jgVar5.ND.getValue();
                if (g8Var != null) {
                    String str2 = g8Var.K0;
                    String str3 = g8Var.JZ;
                    jgVar5.ND.setValue(null);
                    jgVar5.CH.B(str3, jgVar5.CJ, str2, c70.c3.GALLERY);
                    jgVar5.NF.setValue(new d72.hb(str3, g8Var.KV, str2));
                }
                return b2Var;
            case 27:
                ((d72.jg) this.receiver).ND.setValue(null);
                return b2Var;
            case 28:
                d72.jg jgVar6 = (d72.jg) this.receiver;
                d72.g8 g8Var2 = (d72.g8) jgVar6.N7.getValue();
                if (g8Var2 != null) {
                    jgVar6.N7.setValue(null);
                    d72.bg bgVar = jgVar6.KF;
                    if (bgVar != null) {
                        p90.b9.BF(jgVar6.CF, null, 0, new d72.hx(bgVar, g8Var2, jgVar6, jgVar6.N9), 3);
                    }
                }
                return b2Var;
            default:
                ((d72.jg) this.receiver).N7.setValue(null);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n5(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }
}
