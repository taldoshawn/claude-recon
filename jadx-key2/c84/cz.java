package c84;

import j18.lq;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class cz implements q09.c {
    public final /* synthetic */ byte B;
    public final Object C;
    public final Object D;

    public cz(j10.fq fqVar) {
        this.B = (byte) 2;
        this.D = fqVar;
        this.C = new q13.f(g51.p.B(lq.class).C(), (byte) 0);
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        byte b = this.B;
        Object obj = this.C;
        switch (b) {
            case 0:
                return (l) ((g51.n) obj).deserialize(new cw(fVar, this));
            case 1:
                c89.f8 f8Var = (c89.f8) g51.p.B(c89.f7.class).deserialize(fVar);
                f8Var.JX = (String) obj;
                return f8Var;
            default:
                q13.f fVar2 = (q13.f) obj;
                j10.fq fqVar = (j10.fq) this.D;
                q12.c cVarC = fVar.C(fVar2);
                f80.d dVar = new f80.d(fqVar);
                while (true) {
                    int iR = cVarC.R(fVar2);
                    if (iR == -1) {
                        dVar.BR();
                        ArrayList arrayList = (ArrayList) dVar.CF;
                        cVarC.B5(fVar2);
                        return arrayList;
                    }
                    dVar.R((lq) cVarC.BF(fVar2, iR, g51.p.B(lq.class), null));
                }
                break;
        }
    }

    @Override // q09.c
    public final q11.g getDescriptor() {
        byte b = this.B;
        Object obj = this.C;
        switch (b) {
            case 0:
                return ((g51.n) obj).C();
            case 1:
                return (q11.g) this.D;
            default:
                return (q13.f) obj;
        }
    }

    public cz(p69.g gVar) {
        this.B = (byte) 0;
        this.C = g51.p.B(l.class);
        this.D = new q13.g(new cx(gVar), (byte) 0);
    }

    public cz(String str) {
        this.B = (byte) 1;
        this.C = str;
        this.D = g51.p.B(c89.f7.class).getDescriptor();
    }
}
