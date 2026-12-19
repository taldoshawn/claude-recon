package d71;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ph implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ m3.cf CG;

    public /* synthetic */ ph(m3.cf cfVar, byte b) {
        this.CF = b;
        this.CG = cfVar;
    }

    @Override // p69.b
    public final Object invoke() {
        m1.bh bhVarF;
        byte b = this.CF;
        boolean z = false;
        p51.b2 b2Var = p51.b2.B;
        m3.cf cfVar = this.CG;
        switch (b) {
            case 0:
                return (n4.bn) cfVar.B;
            case 1:
                cfVar.B = Boolean.TRUE;
                return b2Var;
            case 2:
                return (n4.bn) cfVar.B;
            case 3:
                return (m1.bh) cfVar.B;
            case 4:
                m1.bh bhVar = (m1.bh) cfVar.B;
                if (bhVar == null || (bhVarF = bhVar.F()) == null) {
                    return null;
                }
                if (!bhVarF.H()) {
                    bhVarF = null;
                }
                if (bhVarF != null) {
                    return m1.x.H(bhVarF, true);
                }
                return null;
            case 5:
                return (m1.bh) cfVar.B;
            case 6:
                cfVar.B = Boolean.TRUE;
                return b2Var;
            case 7:
                return (n4.bn) cfVar.B;
            case 8:
                return (n4.bn) cfVar.B;
            case 9:
                return (n4.bn) cfVar.B;
            case 10:
                return (n4.bn) cfVar.B;
            case 11:
                p69.b bVar = (p69.b) cfVar.B;
                if (bVar != null) {
                    return (n4.bn) bVar.invoke();
                }
                return null;
            case 12:
                m1.bh bhVar2 = (m1.bh) cfVar.B;
                if (bhVar2 == null) {
                    return null;
                }
                if (!bhVar2.H()) {
                    bhVar2 = null;
                }
                if (bhVar2 != null) {
                    return m1.x.H(bhVar2, true);
                }
                return null;
            case 13:
                return Boolean.valueOf(p70.q.H(cfVar.B, Boolean.TRUE));
            case 14:
                m1.bh bhVar3 = (m1.bh) cfVar.B;
                if (bhVar3 == null) {
                    return null;
                }
                if (!bhVar3.H()) {
                    bhVar3 = null;
                }
                if (bhVar3 != null) {
                    return m1.x.H(bhVar3, true);
                }
                return null;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                k53.c cVar = (k53.c) cfVar.B;
                if (cVar != null && cVar.G()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k53.c cVar2 = (k53.c) cfVar.B;
                if (cVar2 != null && cVar2.B()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h14.h3 h3Var = (h14.h3) cfVar.B;
                if (h3Var != null && !h3Var.Q()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return (n4.bn) cfVar.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p24.b0 b0Var = (p24.b0) cfVar.B;
                Iterable iterableB = b0Var != null ? h95.f.B(b0Var, (3 & 1) == 0, false) : null;
                if (iterableB == null) {
                    iterableB = p52.b9.CF;
                }
                return p52.b2.C9(iterableB, "\n", null, null, null, 62);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                m1.bh bhVar4 = (m1.bh) cfVar.B;
                if (bhVar4 == null) {
                    return null;
                }
                if (!bhVar4.H()) {
                    bhVar4 = null;
                }
                if (bhVar4 != null) {
                    return m1.x.H(bhVar4, true);
                }
                return null;
            case 21:
                return (n4.bn) cfVar.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (n4.bn) cfVar.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (n4.bn) cfVar.B;
            case 24:
                p69.b bVar2 = (p69.b) cfVar.B;
                if (bVar2 != null) {
                    bVar2.invoke();
                }
                return b2Var;
            case 25:
                cfVar.B = Boolean.FALSE;
                return b2Var;
            case 26:
                return (n4.bn) cfVar.B;
            case 27:
                h03.cb cbVar = (h03.cb) cfVar.B;
                if (cbVar != null && cbVar.B) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 28:
                return (m1.bh) cfVar.B;
            default:
                cfVar.B = Boolean.TRUE;
                return b2Var;
        }
    }
}
