package f33;

import com.anthropic.claude.networking.sse.SseStreamException;
import j18.dq5;
import j18.dq6;
import j18.dq7;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bj2 extends p60.l implements p69.k {
    public final /* synthetic */ byte CF = 1;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public /* synthetic */ Object CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2(f16.wh whVar, e81.f7 f7Var, com.anthropic.claude.code.remote.stores.b bVar, f16.zq zqVar, g12.z zVar, f34.d0 d0Var, p58.f fVar) {
        super(3, fVar);
        this.CK = whVar;
        this.CL = f7Var;
        this.CM = bVar;
        this.CN = zqVar;
        this.CP = zVar;
        this.JX = d0Var;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.JX;
        Object obj5 = this.CP;
        Object obj6 = this.CN;
        Object obj7 = this.CM;
        Object obj8 = this.CL;
        switch (b) {
            case 0:
                bj2 bj2Var = new bj2((String) obj8, (bj5) obj6, this.CH, (String) obj7, (hw) obj5, (f10.n) obj4, (p58.f) obj3);
                bj2Var.CJ = (p93.q) obj;
                bj2Var.CK = (Throwable) obj2;
                return bj2Var.invokeSuspend(b2Var);
            default:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                bj2 bj2Var2 = new bj2((f16.wh) this.CK, (e81.f7) obj8, (com.anthropic.claude.code.remote.stores.b) obj7, (f16.zq) obj6, (g12.z) obj5, (f34.d0) obj4, (p58.f) obj3);
                bj2Var2.CJ = (dq7) obj;
                bj2Var2.CH = zBooleanValue;
                return bj2Var2.invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        d27.d dVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.JX;
        Object obj3 = this.CP;
        Object obj4 = this.CN;
        Object obj5 = this.CM;
        Object obj6 = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                bj5 bj5Var = (bj5) obj4;
                p93.q qVar = (p93.q) this.CJ;
                Throwable th = (Throwable) this.CK;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                if (((String) obj6) == null) {
                    throw th;
                }
                p55.b bVar2 = bj5.F3;
                bj5Var.getClass();
                if (!bj5.BS(th)) {
                    throw th;
                }
                SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
                d32.b bVarP = null;
                if (sseStreamException != null && (dVar = sseStreamException.CF) != null) {
                    bVarP = j69.h.P(dVar);
                }
                if (bVarP != null) {
                    throw th;
                }
                if (this.CH) {
                    bj5Var.CQ("channel-timeline-resume-refused", "Timeline resume id refused; reconnected at the tail", p52.bb.CF);
                }
                bj5Var.C3 = false;
                j10.c8 c8Var = bj5Var.F;
                String strB21 = bj5Var.C.B21();
                String str = (String) obj5;
                boolean z = this.CH;
                p93.p pVarG = ((j10.pk) c8Var).G(strB21, str, null, z ? (hw) obj3 : (f10.n) obj2, z, bj5Var.BN);
                this.CJ = null;
                this.CK = null;
                this.CG = true;
                return p93.v.B4(qVar, pVarG, this) == bVar ? bVar : b2Var;
            default:
                dq7 dq7Var = (dq7) this.CJ;
                boolean z8 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (!z8) {
                        ((d40.w) ((f16.wh) this.CK)).B();
                    } else if (dq7Var instanceof dq5) {
                        Set setB1 = p52.v.B1(new k32.bp(((dq5) dq7Var).B));
                        this.CJ = null;
                        this.CH = z8;
                        this.CG = true;
                        if (((e81.f7) obj6).CF(setB1, this) == bVar) {
                            return bVar;
                        }
                    } else if (dq7Var instanceof dq6) {
                        dq6 dq6Var = (dq6) dq7Var;
                        ((com.anthropic.claude.code.remote.stores.b) obj5).N(dq6Var.B);
                        ((f16.zq) obj4).B(dq6Var.B, null, true);
                    }
                }
                p90.b9.BF((g12.z) obj3, null, 0, new f16.fg((f34.d0) obj2, (byte) 5), 3);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2(String str, bj5 bj5Var, boolean z, String str2, hw hwVar, f10.n nVar, p58.f fVar) {
        super(3, fVar);
        this.CL = str;
        this.CN = bj5Var;
        this.CH = z;
        this.CM = str2;
        this.CP = hwVar;
        this.JX = nVar;
    }
}
