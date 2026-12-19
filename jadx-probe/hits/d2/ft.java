package d2;

/* JADX INFO: loaded from: classes.dex */
public final class ft extends j6.v implements m3.n {
    public d3.cz K3;
    public cc K4;
    public cd K5;
    public dd K6;

    /* JADX WARN: Code duplicated, block: B:9:0x0043  */
    @Override // m3.n
    public final void B0(k6.f fVar) {
        boolean z;
        fVar.F1();
        d3.cz czVar = this.K3;
        b63.b bVar = new b63.b(this, (byte) 16);
        dd ddVar = this.K6;
        d3.cx cxVarB = czVar.B(bVar, ddVar.C() ? new k3.b1(ddVar.J) : null, null, new fs(this, false, (byte) 0));
        dd ddVar2 = this.K6;
        long j = ((k3.b1) cxVarB.getValue()).B;
        fp fpVar = ddVar2.F;
        p51.h hVar = ddVar2.B6;
        ddVar2.V = j;
        if (ddVar2.D()) {
            z = fpVar.D();
        }
        cp cpVar = cp.CH;
        if (z && ddVar2.B() == cpVar && ((d3.g) hVar.getValue()).J()) {
            j = ((k3.b1) ((d3.g) hVar.getValue()).G()).B;
        } else if (z && (ddVar2.B() == cpVar || ddVar2.B() == cp.CJ)) {
            j = ((k3.b1) fpVar.M.getValue()).B;
        }
        if (ddVar2.D()) {
            ddVar2.J = j;
        }
        if (k3.b1.F(j) == 0.0f) {
            return;
        }
        fq fqVar = this.K4.B.G;
        if (fqVar == null) {
            fqVar = this.K5.B.G;
        }
        if (fqVar == null || !fqVar.F) {
            k6.h.DJ(fVar, j, 0L, 0L, 0.0f, null, null, 0, 126);
            return;
        }
        m3.c3 c3VarV = m3.d.V(this);
        m1.bh bhVarF = c3VarV.F();
        long jFloatToRawIntBits = 0;
        if (bhVarF != null) {
            long j30 = ((m3.c3) bhVarF).CH;
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j30 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j30 >> 32))) << 32);
        }
        k6.h.DJ(fVar, j, m1.x.W(c3VarV) ^ (-9223372034707292160L), jFloatToRawIntBits, 0.0f, null, null, 0, 120);
    }
}
