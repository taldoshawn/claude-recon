package e32;

import c70.tl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class c5 extends p60.l implements p69.l {
    public p70.b2 CF;
    public p70.b7 CG;
    public boolean CH;
    public /* synthetic */ j63.n CJ;
    public /* synthetic */ p69.b CK;
    public /* synthetic */ p69.b CL;
    public final /* synthetic */ AtomicInteger CM;
    public final /* synthetic */ c9 CN;
    public final /* synthetic */ String CP;
    public final /* synthetic */ tl JX;
    public final /* synthetic */ p69.j JZ;
    public final /* synthetic */ p69.b K0;
    public final /* synthetic */ p69.b K1;
    public final /* synthetic */ c72.bk K2;
    public final /* synthetic */ p70.b5 K3;
    public final /* synthetic */ p69.j K4;
    public final /* synthetic */ j63.b1 K5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(AtomicInteger atomicInteger, c9 c9Var, String str, tl tlVar, p69.j jVar, p69.b bVar, p69.b bVar2, c72.bk bkVar, p70.b5 b5Var, p69.j jVar2, j63.b1 b1Var, p58.f fVar) {
        super(4, fVar);
        this.CM = atomicInteger;
        this.CN = c9Var;
        this.CP = str;
        this.JX = tlVar;
        this.JZ = jVar;
        this.K0 = bVar;
        this.K1 = bVar2;
        this.K2 = bkVar;
        this.K3 = b5Var;
        this.K4 = jVar2;
        this.K5 = b1Var;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        p69.j jVar = this.K4;
        j63.b1 b1Var = this.K5;
        c5 c5Var = new c5(this.CM, this.CN, this.CP, this.JX, this.JZ, this.K0, this.K1, this.K2, this.K3, jVar, b1Var, (p58.f) obj4);
        c5Var.CJ = (j63.n) obj;
        c5Var.CK = (p69.b) obj2;
        c5Var.CL = (p69.b) obj3;
        return c5Var.invokeSuspend(p51.b2.B);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        p70.b2 b2Var;
        p70.b7 b7Var;
        p51.k kVar;
        p51.k kVar2;
        c72.bk bkVar;
        j63.n nVar = this.CJ;
        p69.b bVar = this.CK;
        p69.b bVar2 = this.CL;
        boolean z = this.CH;
        c9 c9Var = this.CN;
        if (z) {
            b7Var = this.CG;
            b2Var = this.CF;
            try {
                p51.j.F(obj);
                kVar2 = (p51.k) b7Var.CF;
                if (kVar2 != null) {
                    c9Var.BL(((e38.d7) kVar2.CG).B, (q41.bf) kVar2.CF);
                }
                if (b2Var.CF && (bkVar = this.K2) != null) {
                    bkVar.C(new c72.bv(12, "client_error", false, "file_refused"));
                }
                return p51.b2.B;
            } catch (Throwable th) {
                th = th;
                kVar = (p51.k) b7Var.CF;
                if (kVar != null) {
                    c9Var.BL(((e38.d7) kVar.CG).B, (q41.bf) kVar.CF);
                }
                throw th;
            }
        }
        p51.j.F(obj);
        this.CM.addAndGet(1);
        b2Var = new p70.b2();
        b2Var.CF = true;
        b7Var = new p70.b7();
        try {
            e38.bt btVar = c9Var.B;
            String str = nVar.JX;
            String str2 = this.CP;
            c70.df dfVar = c70.df.APP_SHARE;
            tl tlVar = this.JX;
            p69.j jVar = this.JZ;
            String str3 = nVar.K0;
            try {
                d44.cz czVar = new d44.cz(b2Var, b7Var, nVar, c9Var, this.K3, this.K2, bVar, this.K4);
                try {
                    p69.b bVar3 = this.K0;
                    try {
                        d77.bd bdVar = new d77.bd(b2Var, c9Var, nVar, this.K5, bVar, (byte) 22);
                        p69.b bVar4 = this.K1;
                        boolean z8 = nVar.K2;
                        byte b = 23;
                        try {
                            d72.kq kqVar = new d72.kq(nVar, j63.n.class, "sizeOnArrival", "getSizeOnArrival()Ljava/lang/Long;", 0, (byte) 23);
                            try {
                                d37.km kmVar = new d37.km(c9Var, nVar, b7Var, b);
                                this.CJ = null;
                                this.CK = null;
                                this.CL = null;
                                this.CF = b2Var;
                                this.CG = b7Var;
                                this.CH = true;
                                try {
                                    Object objB = e38.bt.B(btVar, str, str2, dfVar, tlVar, jVar, str3, czVar, bVar2, bVar3, bdVar, null, bVar4, z8, kqVar, kmVar, this, 1024);
                                    p59.b bVar5 = p59.b.CF;
                                    if (objB == bVar5) {
                                        return bVar5;
                                    }
                                    kVar2 = (p51.k) b7Var.CF;
                                    if (kVar2 != null) {
                                        c9Var.BL(((e38.d7) kVar2.CG).B, (q41.bf) kVar2.CF);
                                    }
                                    if (b2Var.CF) {
                                        bkVar.C(new c72.bv(12, "client_error", false, "file_refused"));
                                    }
                                    return p51.b2.B;
                                } catch (Throwable th2) {
                                    th = th2;
                                    kVar = (p51.k) b7Var.CF;
                                    if (kVar != null) {
                                        c9Var.BL(((e38.d7) kVar.CG).B, (q41.bf) kVar.CF);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }
}
