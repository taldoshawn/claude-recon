package d37;

import d54.xf;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd extends p70.x {
    public final /* synthetic */ byte CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(Object obj, byte b) {
        super(obj, i68.l.class, "isGuestPassReferralEnabled", "isGuestPassReferralEnabled()Z", 0);
        this.CG = b;
        switch (b) {
            case 1:
                super(obj, k73.dt.class, "isUsageScreenEnabled", "isUsageScreenEnabled()Z", 0);
                break;
            case 2:
            case 5:
            case 6:
            case 7:
            case 8:
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
            case 21:
            default:
                break;
            case 3:
                super(obj, e81.f7.class, "knowsNothingIsListed", "getKnowsNothingIsListed()Z", 0);
                break;
            case 4:
                super(obj, d89.d0.class, "endsCodeReadWithGoneSession", "getEndsCodeReadWithGoneSession()Z", 0);
                break;
            case 9:
                super(obj, e59.h.class, "accountHasHadAnIncognitoChat", "getAccountHasHadAnIncognitoChat()Z", 0);
                break;
            case 10:
                super(obj, e59.h.class, "accountHasHadAnIncognitoChat", "getAccountHasHadAnIncognitoChat()Z", 0);
                break;
            case 11:
                super(obj, e59.h.class, "accountHasHadAnIncognitoChat", "getAccountHasHadAnIncognitoChat()Z", 0);
                break;
            case 12:
                super(obj, e59.j.class, "byAnyAccountInThisRunOrTheOneRestored", "getByAnyAccountInThisRunOrTheOneRestored()Z", 0);
                break;
            case 13:
                super(obj, e59.h.class, "accountHasHadAnIncognitoChat", "getAccountHasHadAnIncognitoChat()Z", 0);
                break;
            case 14:
                super(obj, e59.j.class, "byAnyAccountInThisRunOrTheOneRestored", "getByAnyAccountInThisRunOrTheOneRestored()Z", 0);
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                super(obj, i68.l.class, "isGuestPassReferralEnabled", "isGuestPassReferralEnabled()Z", 0);
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                super(obj, k73.dt.class, "isUsageScreenEnabled", "isUsageScreenEnabled()Z", 0);
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                super(obj, j20.s.class, "isEntryOn", "isEntryOn()Z", 0);
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                super(obj, e81.f7.class, "isSearchAvailable", "isSearchAvailable()Z", 0);
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                super(obj, j20.s.class, "peekIsKnownOff", "getPeekIsKnownOff()Z", 0);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:74:0x019f  */
    @Override // p77.f
    public final Object get() {
        boolean z;
        boolean z8;
        boolean z10;
        switch (this.CG) {
            case 0:
                return Boolean.valueOf(((i68.l) this.receiver).B());
            case 1:
                return Boolean.valueOf(((k73.dt) this.receiver).C());
            case 2:
                return Boolean.valueOf(((e59.j) this.receiver).B());
            case 3:
                e81.f7 f7Var = (e81.f7) this.receiver;
                if (f7Var.BP() && !f7Var.BW.P) {
                    z = f7Var.BW().isEmpty();
                }
                return Boolean.valueOf(z);
            case 4:
                g21.k kVar = ((d89.d0) this.receiver).B;
                d89.fx.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, d89.fx.S()));
            case 5:
                return Boolean.valueOf(((d48.d5) this.receiver).NZ());
            case 6:
                Boolean bool = (Boolean) ((d93.r) this.receiver).W.getValue();
                bool.booleanValue();
                return bool;
            case 7:
                return ((k59.hz) this.receiver).C();
            case 8:
                return Boolean.valueOf(((e59.h) this.receiver).P());
            case 9:
                return Boolean.valueOf(((e59.h) this.receiver).P());
            case 10:
                return Boolean.valueOf(((e59.h) this.receiver).P());
            case 11:
                return Boolean.valueOf(((e59.h) this.receiver).P());
            case 12:
                return Boolean.valueOf(((e59.j) this.receiver).B());
            case 13:
                return Boolean.valueOf(((e59.h) this.receiver).P());
            case 14:
                return Boolean.valueOf(((e59.j) this.receiver).B());
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(((i68.l) this.receiver).B());
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(((k73.dt) this.receiver).C());
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(((j49.dh) ((j20.s) this.receiver)).B());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return Boolean.valueOf(((e81.f7) this.receiver).C4());
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                String str = ((l04.cp) ((xf) this.receiver).B.D.getValue()).C;
                if (str != null) {
                    return new l04.fk(str);
                }
                return null;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return ((h9.dq) this.receiver).getValue();
            case 21:
                j49.dh dhVar = (j49.dh) ((j20.s) this.receiver);
                if (dhVar.B.C()) {
                    z8 = dhVar.B() ? false : true;
                }
                return Boolean.valueOf(z8);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g21.k kVar2 = ((j49.dh) ((j20.s) this.receiver)).B;
                if (kVar2.C()) {
                    j49.df.C.getClass();
                    z10 = g21.p.N(kVar2, j49.df.T()) ? false : true;
                }
                return Boolean.valueOf(z10);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Boolean.valueOf(((d69.g1) this.receiver).LP);
            case 24:
                return Boolean.valueOf(((d69.g1) this.receiver).B9());
            case 25:
                return ((d69.g1) this.receiver).M0;
            case 26:
                return Boolean.valueOf(((g66.bg) this.receiver).M());
            case 27:
                return ((h9.dq) this.receiver).getValue();
            case 28:
                return Boolean.valueOf(((d69.g1) this.receiver).B4());
            default:
                return Boolean.valueOf(((e59.j) this.receiver).B());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.CG = b;
    }
}
