package f60;

import com.anthropic.claude.core.telemetry.SilentException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public final class g7 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ p69.g CK;
    public final /* synthetic */ String CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g7(p69.g gVar, String str, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = gVar;
        this.CL = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [f60.g7, g51.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [g51.f] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Exception {
        byte b = this.CH;
        p69.g gVar = this.CK;
        p59.b bVar = p59.b.CF;
        String str = this.CL;
        switch (b) {
            case 0:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        this.CJ = true;
                        obj = gVar.invoke(this);
                        if (obj == bVar) {
                            return bVar;
                        }
                    }
                    return (dj) obj;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    p58.k kVar = this.CG;
                    kVar.getClass();
                    p90.b9.X(kVar);
                    SilentException.B(new SilentException(e8.l.X(str, " threw: ", i3.b.B4(e14))), null, null, 7);
                    return new dg(new d27.c(e14), null);
                }
            case 1:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        this.CJ = true;
                        if (gVar.invoke(this) == bVar) {
                            return bVar;
                        }
                    }
                    break;
                } catch (Exception e97) {
                    if (e97 instanceof CancellationException) {
                        throw e97;
                    }
                    SilentException.B(new SilentException(j7.b.V("GooglePlaySubscriptionManager: Failed to ", str, ": ", i3.b.B4(e97))), null, null, 7);
                }
                return p51.b2.B;
            default:
                boolean z = true;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                        this = this;
                    } else {
                        p51.j.F(obj);
                        this.CJ = true;
                        Object objInvoke = gVar.invoke(this);
                        this = objInvoke;
                        if (objInvoke == bVar) {
                            return bVar;
                        }
                    }
                    break;
                } catch (Exception e100) {
                    p58.k kVar2 = this.CG;
                    kVar2.getClass();
                    p90.b9.X(kVar2);
                    if (e100 instanceof CancellationException) {
                        return Boolean.FALSE;
                    }
                    f04.dp.C8(p52.v.T("usage_widget", str), g59.z.CG, d98.fq.B5("usage_widget: ", str, " failed (", i3.b.B4(e100), ")"), e100, false, null, null, 232);
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
