package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ n CG;

    public /* synthetic */ l(n nVar, byte b) {
        this.CF = b;
        this.CG = nVar;
    }

    @Override // p69.b
    public final Object invoke() {
        p69.g gVarG;
        byte b = this.CF;
        boolean z = false;
        n nVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(nVar.B.C());
            case 1:
                g21.k kVar = nVar.B;
                k.C.getClass();
                g21.p.C(kVar, k.Q());
                return p51.b2.B;
            case 2:
                g21.k kVar2 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar2, k.Q()));
            case 3:
                j4.l lVarB = j4.k.B();
                gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    g21.k kVar3 = nVar.B;
                    k.C.getClass();
                    return Boolean.valueOf(g21.p.C(kVar3, k.BZ()));
                } finally {
                    j4.k.F(lVarB, lVarC, gVarG);
                }
            case 4:
                j4.l lVarB2 = j4.k.B();
                gVarG = lVarB2 != null ? lVarB2.G() : null;
                j4.l lVarC2 = j4.k.C(lVarB2);
                try {
                    g21.k kVar4 = nVar.B;
                    k.C.getClass();
                    return Boolean.valueOf(g21.p.C(kVar4, k.D5()));
                } finally {
                    j4.k.F(lVarB2, lVarC2, gVarG);
                }
            case 5:
                j4.l lVarB3 = j4.k.B();
                gVarG = lVarB3 != null ? lVarB3.G() : null;
                j4.l lVarC3 = j4.k.C(lVarB3);
                try {
                    g21.k kVar5 = nVar.B;
                    k.C.getClass();
                    return Boolean.valueOf(g21.p.C(kVar5, k.CQ()));
                } finally {
                    j4.k.F(lVarB3, lVarC3, gVarG);
                }
            case 6:
                j4.l lVarB4 = j4.k.B();
                gVarG = lVarB4 != null ? lVarB4.G() : null;
                j4.l lVarC4 = j4.k.C(lVarB4);
                try {
                    g21.k kVar6 = nVar.B;
                    k.C.getClass();
                    return Boolean.valueOf(g21.p.N(kVar6, k.CX()));
                } finally {
                    j4.k.F(lVarB4, lVarC4, gVarG);
                }
            case 7:
                if ((nVar.D || nVar.C) && nVar.G()) {
                    j4.l lVarB5 = j4.k.B();
                    gVarG = lVarB5 != null ? lVarB5.G() : null;
                    j4.l lVarC5 = j4.k.C(lVarB5);
                    try {
                        g21.k kVar7 = nVar.B;
                        k.C.getClass();
                        boolean zC = g21.p.C(kVar7, k.BW());
                        j4.k.F(lVarB5, lVarC5, gVarG);
                        if (zC) {
                            z = true;
                        }
                    } catch (Throwable th) {
                        j4.k.F(lVarB5, lVarC5, gVarG);
                        throw th;
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                g21.k kVar8 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar8, k.T()));
            case 9:
                g21.k kVar9 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar9, k.BF()));
            case 10:
                g21.k kVar10 = nVar.B;
                if (!kVar10.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar10, k.D1()));
            case 11:
                g21.k kVar11 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar11, k.Z()));
            case 12:
                g21.k kVar12 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar12, k.B5()));
            case 13:
                g21.k kVar13 = nVar.B;
                if (!kVar13.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar13, k.X()));
            case 14:
                g21.k kVar14 = nVar.B;
                if (!kVar14.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar14, k.B9()));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g21.k kVar15 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar15, k.R()));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(nVar.G());
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g21.k kVar16 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar16, k.C3()));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g21.k kVar17 = nVar.B;
                k.C.getClass();
                if (g21.p.N(kVar17, k.DS()) && g21.p.C(kVar17, k.DS())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g21.k kVar18 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar18, k.DL()));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g21.k kVar19 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar19, k.CT()));
            case 21:
                j4.l lVarB6 = j4.k.B();
                gVarG = lVarB6 != null ? lVarB6.G() : null;
                j4.l lVarC6 = j4.k.C(lVarB6);
                try {
                    g21.k kVar20 = nVar.B;
                    k.C.getClass();
                    return Boolean.valueOf(g21.p.C(kVar20, k.CS()));
                } finally {
                    j4.k.F(lVarB6, lVarC6, gVarG);
                }
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g21.k kVar21 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar21, k.CW()));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g21.k kVar22 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar22, k.DK()));
            case 24:
                j4.l lVarB7 = j4.k.B();
                gVarG = lVarB7 != null ? lVarB7.G() : null;
                j4.l lVarC7 = j4.k.C(lVarB7);
                try {
                    g21.k kVar23 = nVar.B;
                    k.C.getClass();
                    return Boolean.valueOf(g21.p.N(kVar23, k.BX()));
                } finally {
                    j4.k.F(lVarB7, lVarC7, gVarG);
                }
            case 25:
                g21.k kVar24 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar24, k.B4()));
            case 26:
                g21.k kVar25 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar25, k.L()));
            case 27:
                g21.k kVar26 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar26, k.F0()));
            case 28:
                g21.k kVar27 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar27, k.DZ()));
            default:
                g21.k kVar28 = nVar.B;
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar28, k.DL()));
        }
    }
}
