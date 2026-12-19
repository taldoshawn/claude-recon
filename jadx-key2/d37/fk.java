package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class fk extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public Object CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(boolean z, boolean z8, k1.b2 b2Var, h9.c6 c6Var, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 16;
        this.CG = z;
        this.CH = z8;
        this.CJ = b2Var;
        this.CK = c6Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CK;
        switch (b) {
            case 0:
                fk fkVar = new fk(obj2, fVar, (byte) 0);
                fkVar.CH = ((Boolean) obj).booleanValue();
                return fkVar;
            case 1:
                fk fkVar2 = new fk(this.CJ, obj2, fVar, (byte) 1);
                fkVar2.CH = ((Boolean) obj).booleanValue();
                return fkVar2;
            case 2:
                fk fkVar3 = new fk(this.CH, obj2, fVar, (byte) 2);
                fkVar3.CJ = obj;
                return fkVar3;
            case 3:
                fk fkVar4 = new fk(this.CJ, obj2, fVar, (byte) 3);
                fkVar4.CH = ((Boolean) obj).booleanValue();
                return fkVar4;
            case 4:
                fk fkVar5 = new fk(this.CJ, obj2, fVar, (byte) 4);
                fkVar5.CH = ((Boolean) obj).booleanValue();
                return fkVar5;
            case 5:
                fk fkVar6 = new fk(this.CJ, obj2, fVar, (byte) 5);
                fkVar6.CH = ((Boolean) obj).booleanValue();
                return fkVar6;
            case 6:
                return new fk(this.CJ, obj2, this.CH, fVar, (byte) 6);
            case 7:
                fk fkVar7 = new fk(this.CH, obj2, fVar, (byte) 7);
                fkVar7.CJ = ((k32.cz) obj).B;
                return fkVar7;
            case 8:
                return new fk(this.CJ, obj2, this.CH, fVar, (byte) 8);
            case 9:
                return new fk(this.CJ, this.CH, obj2, fVar, (byte) 9);
            case 10:
                fk fkVar8 = new fk(obj2, this.CH, fVar, (byte) 10);
                fkVar8.CJ = obj;
                return fkVar8;
            case 11:
                fk fkVar9 = new fk(obj2, this.CH, fVar, (byte) 11);
                fkVar9.CJ = obj;
                return fkVar9;
            case 12:
                fk fkVar10 = new fk(this.CJ, obj2, fVar, (byte) 12);
                fkVar10.CH = ((Boolean) obj).booleanValue();
                return fkVar10;
            case 13:
                return new fk(this.CH, this.CJ, obj2, fVar, (byte) 13);
            case 14:
                return new fk(this.CH, this.CJ, obj2, fVar, (byte) 14);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new fk(this.CJ, obj2, this.CH, fVar, (byte) 15);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new fk(this.CG, this.CH, (k1.b2) this.CJ, (h9.c6) obj2, fVar);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new fk(this.CJ, obj2, this.CH, fVar, (byte) 17);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                fk fkVar11 = new fk(this.CJ, obj2, fVar, (byte) 18);
                fkVar11.CH = ((Boolean) obj).booleanValue();
                return fkVar11;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                fk fkVar12 = new fk(this.CJ, obj2, fVar, (byte) 19);
                fkVar12.CH = ((Boolean) obj).booleanValue();
                return fkVar12;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                fk fkVar13 = new fk(obj2, fVar, (byte) 20);
                fkVar13.CH = ((Boolean) obj).booleanValue();
                return fkVar13;
            case 21:
                fk fkVar14 = new fk((p69.g) obj2, (p69.j) this.CJ, fVar);
                fkVar14.CH = ((Boolean) obj).booleanValue();
                return fkVar14;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new fk(this.CJ, this.CH, obj2, fVar, (byte) 22);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                fk fkVar15 = new fk(this.CJ, obj2, fVar, (byte) 23);
                fkVar15.CH = ((Boolean) obj).booleanValue();
                return fkVar15;
            case 24:
                fk fkVar16 = new fk(this.CJ, obj2, fVar, (byte) 24);
                fkVar16.CH = ((Boolean) obj).booleanValue();
                return fkVar16;
            case 25:
                fk fkVar17 = new fk(this.CJ, obj2, fVar, (byte) 25);
                fkVar17.CH = ((Boolean) obj).booleanValue();
                return fkVar17;
            case 26:
                fk fkVar18 = new fk(this.CJ, obj2, fVar, (byte) 26);
                fkVar18.CH = ((Boolean) obj).booleanValue();
                return fkVar18;
            case 27:
                fk fkVar19 = new fk(this.CJ, obj2, fVar, (byte) 27);
                fkVar19.CH = ((Boolean) obj).booleanValue();
                return fkVar19;
            default:
                return new fk(this.CJ, obj2, this.CH, fVar, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0274  */
    /* JADX WARN: Code duplicated, block: B:235:0x050f  */
    /* JADX WARN: Code duplicated, block: B:64:0x017e A[LOOP:0: B:52:0x0139->B:64:0x017e, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0139, code lost:
    
        r3.T5++;
        ((p69.g) r9).invoke(new p80.j(j78.m5.C));
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 1864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.fk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(Object obj, Object obj2, boolean z, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CH = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(Object obj, boolean z, Object obj2, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CH = z;
        this.CK = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(p69.g gVar, p69.j jVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 21;
        this.CK = gVar;
        this.CJ = jVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(boolean z, Object obj, Object obj2, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = z;
        this.CJ = obj;
        this.CK = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(Object obj, Object obj2, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(Object obj, boolean z, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CK = obj;
        this.CH = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(boolean z, Object obj, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = z;
        this.CK = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(Object obj, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CK = obj;
    }
}
