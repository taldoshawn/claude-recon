package d37;

import com.anthropic.claude.firebase.fcm.AnthropicFirebaseMessagingService;
import d54.ss;
import d98.bq1;
import l19.b14;

/* JADX INFO: loaded from: classes.dex */
public final class kl extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl(b14 b14Var, l09.fx fxVar) {
        super(1, null);
        this.CH = (byte) 11;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        byte b44 = 17;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d2.w wVar = new d2.w((byte) 10);
                this.CJ = true;
                p58.k kVar = this.CG;
                kVar.getClass();
                return h9.j.B7(kVar).BT(wVar, this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d2.w wVar2 = new d2.w(b44);
                this.CJ = true;
                p58.k kVar2 = this.CG;
                kVar2.getClass();
                return h9.j.B7(kVar2).BT(wVar2, this) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                bq1 bq1Var = new bq1((byte) 16);
                this.CJ = true;
                p58.k kVar3 = this.CG;
                kVar3.getClass();
                return h9.j.B7(kVar3).BT(bq1Var, this) == bVar ? bVar : b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d99.c cVar = new d99.c(b44);
                this.CJ = true;
                p58.k kVar4 = this.CG;
                kVar4.getClass();
                return h9.j.B7(kVar4).BT(cVar, this) == bVar ? bVar : b2Var;
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                c73.n nVar = (c73.n) ss.H(c73.n.class, null);
                this.CJ = true;
                Object objV = ((c73.d) nVar).C.V(this);
                return objV == bVar ? bVar : objV;
            case 5:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                this.CJ = true;
                p90.b9.N(this);
                return bVar;
            case 6:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                this.CJ = true;
                p90.b9.N(this);
                return bVar;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                this.CJ = true;
                p90.b9.N(this);
                return bVar;
            case 8:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                this.CJ = true;
                p90.b9.N(this);
                return bVar;
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                this.CJ = true;
                p90.b9.N(this);
                return bVar;
            case 10:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d94.c7 c7Var = new d94.c7((byte) 8);
                this.CJ = true;
                p58.k kVar5 = this.CG;
                kVar5.getClass();
                Object objBT = h9.j.B7(kVar5).BT(c7Var, this);
                return objBT == bVar ? bVar : objBT;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService) {
        super(1, null);
        this.CH = (byte) 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl(byte b) {
        super(1, null);
        this.CH = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CH = b;
    }
}
