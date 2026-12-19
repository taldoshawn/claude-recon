package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public /* synthetic */ boolean CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(byte b) {
        super(2, null);
        this.CF = b;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = 2;
        switch (this.CF) {
            case 0:
                j jVar = new j((byte) 0, b, fVar);
                jVar.CG = ((Boolean) obj).booleanValue();
                return jVar;
            case 1:
                j jVar2 = new j((byte) 1, b, fVar);
                jVar2.CG = ((Boolean) obj).booleanValue();
                return jVar2;
            case 2:
                j jVar3 = new j(b, b, fVar);
                jVar3.CG = ((Boolean) obj).booleanValue();
                return jVar3;
            case 3:
                j jVar4 = new j((byte) 3, b, fVar);
                jVar4.CG = ((Boolean) obj).booleanValue();
                return jVar4;
            case 4:
                j jVar5 = new j((byte) 4, b, fVar);
                jVar5.CG = ((Boolean) obj).booleanValue();
                return jVar5;
            case 5:
                j jVar6 = new j((byte) 5, b, fVar);
                jVar6.CG = ((Boolean) obj).booleanValue();
                return jVar6;
            case 6:
                j jVar7 = new j((byte) 6, b, fVar);
                jVar7.CG = ((Boolean) obj).booleanValue();
                return jVar7;
            case 7:
                j jVar8 = new j((byte) 7, b, fVar);
                jVar8.CG = ((Boolean) obj).booleanValue();
                return jVar8;
            case 8:
                j jVar9 = new j((byte) 8, b, fVar);
                jVar9.CG = ((Boolean) obj).booleanValue();
                return jVar9;
            case 9:
                j jVar10 = new j((byte) 9, b, fVar);
                jVar10.CG = ((Boolean) obj).booleanValue();
                return jVar10;
            case 10:
                j jVar11 = new j((byte) 10, b, fVar);
                jVar11.CG = ((Boolean) obj).booleanValue();
                return jVar11;
            case 11:
                j jVar12 = new j((byte) 11, b, fVar);
                jVar12.CG = ((Boolean) obj).booleanValue();
                return jVar12;
            case 12:
                j jVar13 = new j((byte) 12, b, fVar);
                jVar13.CG = ((Boolean) obj).booleanValue();
                return jVar13;
            case 13:
                j jVar14 = new j((byte) 13, b, fVar);
                jVar14.CG = ((Boolean) obj).booleanValue();
                return jVar14;
            case 14:
                j jVar15 = new j((byte) 14, b, fVar);
                jVar15.CG = ((Boolean) obj).booleanValue();
                return jVar15;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j jVar16 = new j((byte) 15, b, fVar);
                jVar16.CG = ((Boolean) obj).booleanValue();
                return jVar16;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                j jVar17 = new j((byte) 16, b, fVar);
                jVar17.CG = ((Boolean) obj).booleanValue();
                return jVar17;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                j jVar18 = new j((byte) 17, b, fVar);
                jVar18.CG = ((Boolean) obj).booleanValue();
                return jVar18;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                j jVar19 = new j((byte) 18, b, fVar);
                jVar19.CG = ((Boolean) obj).booleanValue();
                return jVar19;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j jVar20 = new j((byte) 19, b, fVar);
                jVar20.CG = ((Boolean) obj).booleanValue();
                return jVar20;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                j jVar21 = new j((byte) 20, b, fVar);
                jVar21.CG = ((Boolean) obj).booleanValue();
                return jVar21;
            case 21:
                j jVar22 = new j((byte) 21, b, fVar);
                jVar22.CG = ((Boolean) obj).booleanValue();
                return jVar22;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                j jVar23 = new j((byte) 22, b, fVar);
                jVar23.CG = ((Boolean) obj).booleanValue();
                return jVar23;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                j jVar24 = new j((byte) 23, b, fVar);
                jVar24.CG = ((Boolean) obj).booleanValue();
                return jVar24;
            case 24:
                j jVar25 = new j((byte) 24, b, fVar);
                jVar25.CG = ((Boolean) obj).booleanValue();
                return jVar25;
            case 25:
                j jVar26 = new j((byte) 25, b, fVar);
                jVar26.CG = ((Boolean) obj).booleanValue();
                return jVar26;
            case 26:
                j jVar27 = new j((byte) 26, b, fVar);
                jVar27.CG = ((Boolean) obj).booleanValue();
                return jVar27;
            case 27:
                j jVar28 = new j((byte) 27, b, fVar);
                jVar28.CG = ((Boolean) obj).booleanValue();
                return jVar28;
            case 28:
                j jVar29 = new j((byte) 28, b, fVar);
                jVar29.CG = ((Boolean) obj).booleanValue();
                return jVar29;
            default:
                j jVar30 = new j((byte) 29, b, fVar);
                jVar30.CG = ((Boolean) obj).booleanValue();
                return jVar30;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        boolean z = this.CG;
        switch (b) {
            case 0:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 1:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 2:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 3:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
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
                return Boolean.valueOf(z);
            case 8:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 9:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 10:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case 11:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 12:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 13:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case 14:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                return Boolean.valueOf(!z);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                return Boolean.valueOf(z);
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
                return Boolean.valueOf(!z);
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
                return Boolean.valueOf(z);
            default:
                p51.j.F(obj);
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }
}
