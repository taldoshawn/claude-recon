package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class cm extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public /* synthetic */ boolean CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm(byte b) {
        super(2, null);
        this.CF = b;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = 2;
        switch (this.CF) {
            case 0:
                cm cmVar = new cm((byte) 0, b, fVar);
                cmVar.CG = ((Boolean) obj).booleanValue();
                return cmVar;
            case 1:
                cm cmVar2 = new cm((byte) 1, b, fVar);
                cmVar2.CG = ((Boolean) obj).booleanValue();
                return cmVar2;
            case 2:
                cm cmVar3 = new cm(b, b, fVar);
                cmVar3.CG = ((Boolean) obj).booleanValue();
                return cmVar3;
            case 3:
                cm cmVar4 = new cm((byte) 3, b, fVar);
                cmVar4.CG = ((Boolean) obj).booleanValue();
                return cmVar4;
            case 4:
                cm cmVar5 = new cm((byte) 4, b, fVar);
                cmVar5.CG = ((Boolean) obj).booleanValue();
                return cmVar5;
            case 5:
                cm cmVar6 = new cm((byte) 5, b, fVar);
                cmVar6.CG = ((Boolean) obj).booleanValue();
                return cmVar6;
            case 6:
                cm cmVar7 = new cm((byte) 6, b, fVar);
                cmVar7.CG = ((Boolean) obj).booleanValue();
                return cmVar7;
            case 7:
                cm cmVar8 = new cm((byte) 7, b, fVar);
                cmVar8.CG = ((Boolean) obj).booleanValue();
                return cmVar8;
            case 8:
                cm cmVar9 = new cm((byte) 8, b, fVar);
                cmVar9.CG = ((Boolean) obj).booleanValue();
                return cmVar9;
            case 9:
                cm cmVar10 = new cm((byte) 9, b, fVar);
                cmVar10.CG = ((Boolean) obj).booleanValue();
                return cmVar10;
            case 10:
                cm cmVar11 = new cm((byte) 10, b, fVar);
                cmVar11.CG = ((Boolean) obj).booleanValue();
                return cmVar11;
            case 11:
                cm cmVar12 = new cm((byte) 11, b, fVar);
                cmVar12.CG = ((Boolean) obj).booleanValue();
                return cmVar12;
            case 12:
                cm cmVar13 = new cm((byte) 12, b, fVar);
                cmVar13.CG = ((Boolean) obj).booleanValue();
                return cmVar13;
            case 13:
                cm cmVar14 = new cm((byte) 13, b, fVar);
                cmVar14.CG = ((Boolean) obj).booleanValue();
                return cmVar14;
            case 14:
                cm cmVar15 = new cm((byte) 14, b, fVar);
                cmVar15.CG = ((Boolean) obj).booleanValue();
                return cmVar15;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                cm cmVar16 = new cm((byte) 15, b, fVar);
                cmVar16.CG = ((Boolean) obj).booleanValue();
                return cmVar16;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                cm cmVar17 = new cm((byte) 16, b, fVar);
                cmVar17.CG = ((Boolean) obj).booleanValue();
                return cmVar17;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                cm cmVar18 = new cm((byte) 17, b, fVar);
                cmVar18.CG = ((Boolean) obj).booleanValue();
                return cmVar18;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                cm cmVar19 = new cm((byte) 18, b, fVar);
                cmVar19.CG = ((Boolean) obj).booleanValue();
                return cmVar19;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                cm cmVar20 = new cm((byte) 19, b, fVar);
                cmVar20.CG = ((Boolean) obj).booleanValue();
                return cmVar20;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                cm cmVar21 = new cm((byte) 20, b, fVar);
                cmVar21.CG = ((Boolean) obj).booleanValue();
                return cmVar21;
            case 21:
                cm cmVar22 = new cm((byte) 21, b, fVar);
                cmVar22.CG = ((Boolean) obj).booleanValue();
                return cmVar22;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                cm cmVar23 = new cm((byte) 22, b, fVar);
                cmVar23.CG = ((Boolean) obj).booleanValue();
                return cmVar23;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                cm cmVar24 = new cm((byte) 23, b, fVar);
                cmVar24.CG = ((Boolean) obj).booleanValue();
                return cmVar24;
            case 24:
                cm cmVar25 = new cm((byte) 24, b, fVar);
                cmVar25.CG = ((Boolean) obj).booleanValue();
                return cmVar25;
            case 25:
                cm cmVar26 = new cm((byte) 25, b, fVar);
                cmVar26.CG = ((Boolean) obj).booleanValue();
                return cmVar26;
            case 26:
                cm cmVar27 = new cm((byte) 26, b, fVar);
                cmVar27.CG = ((Boolean) obj).booleanValue();
                return cmVar27;
            case 27:
                cm cmVar28 = new cm((byte) 27, b, fVar);
                cmVar28.CG = ((Boolean) obj).booleanValue();
                return cmVar28;
            case 28:
                cm cmVar29 = new cm((byte) 28, b, fVar);
                cmVar29.CG = ((Boolean) obj).booleanValue();
                return cmVar29;
            default:
                cm cmVar30 = new cm((byte) 29, b, fVar);
                cmVar30.CG = ((Boolean) obj).booleanValue();
                return cmVar30;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        boolean z = this.CG;
        switch (b) {
            case 0:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 1:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 2:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 3:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 4:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 5:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 6:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 7:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 8:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 9:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 10:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 11:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 12:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 13:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 14:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 21:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 24:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 25:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 26:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 27:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 28:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            default:
                p51.j.F(obj);
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }
}
