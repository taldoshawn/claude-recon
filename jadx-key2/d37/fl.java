package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class fl extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public byte CG;
    public /* synthetic */ boolean CH;
    public Object CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(Object obj, Object obj2, Object obj3, p51.d dVar, Object obj4, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CM = dVar;
        this.CN = obj4;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CN;
        Object obj3 = this.CM;
        Object obj4 = this.CL;
        switch (b) {
            case 0:
                fl flVar = new fl((p93.k) this.CJ, (b7.b0) this.CK, (kl) obj4, (km) obj3, (c72.c3) obj2, fVar, (byte) 0);
                flVar.CH = ((Boolean) obj).booleanValue();
                return flVar;
            case 1:
                fl flVar2 = new fl((d69.g1) this.CJ, (p70.b2) this.CK, (p93.p) obj4, (d71.kj) obj3, (p69.j) obj2, fVar, (byte) 1);
                flVar2.CH = ((Boolean) obj).booleanValue();
                return flVar2;
            case 2:
                fl flVar3 = new fl(this.CH, (e81.gl) obj4, (String) obj3, (p69.g) obj2, fVar);
                flVar3.CK = obj;
                return flVar3;
            default:
                fl flVar4 = new fl((j83.d0) this.CJ, (j83.dd) this.CK, (k61.cc) obj4, (p69.g) obj3, (String) obj2, fVar, (byte) 3);
                flVar4.CH = ((Boolean) obj).booleanValue();
                return flVar4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0162  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0071, code lost:
    
        if (p93.v.B7(r0, r1, r14) == r8) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0148, code lost:
    
        if (p93.v.B7(r3, r0, r14) != r8) goto L63;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.fl.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(boolean z, e81.gl glVar, String str, p69.g gVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 2;
        this.CH = z;
        this.CL = glVar;
        this.CM = str;
        this.CN = gVar;
    }
}
