package f94;

import f34.tv;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public String CJ;
    public boolean CK;
    public final /* synthetic */ bc_ CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(bc_ bc_Var, String str) {
        super(2, null);
        this.CH = (byte) 2;
        this.CL = bc_Var;
        this.CJ = str;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        byte b = this.CH;
        Object obj2 = p51.b2.B;
        bc_ bc_Var = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                try {
                    if (!this.CK) {
                        p51.j.F(obj);
                        str = "SseConversationStore send-refusal read";
                        try {
                            this.CJ = "SseConversationStore send-refusal read";
                            this.CK = true;
                            if (bc_Var.CR(new b3(bc_Var, this, (byte) 1)) == bVar) {
                                obj2 = bVar;
                            }
                        } catch (Throwable th) {
                            th = th;
                            f07.b5.BX(str, th);
                        }
                        break;
                    } else {
                        str = this.CJ;
                        try {
                            p51.j.F(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            f07.b5.BX(str, th);
                        }
                        break;
                    }
                    return obj2;
                } catch (CancellationException e) {
                    throw e;
                }
            case 1:
                try {
                    if (this.CK) {
                        str2 = this.CJ;
                        try {
                            p51.j.F(obj);
                        } catch (Throwable th3) {
                            th = th3;
                            f07.b5.BX(str2, th);
                            return obj2;
                        }
                    } else {
                        p51.j.F(obj);
                        str2 = "SseConversationStore spend tags read";
                        bc_ bc_Var2 = this.CL;
                        try {
                            cm cmVar = bc_Var2.KG;
                            tv tvVar = new tv(2, bc_Var2, null, "", "c4da807aa1de", 0, (byte) 21);
                            this.CJ = "SseConversationStore spend tags read";
                            this.CK = true;
                            cmVar.getClass();
                            obj = cmVar.D(tvVar, new f66.b(cmVar, this, (byte) 11));
                            if (obj == bVar) {
                                return bVar;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            f07.b5.BX(str2, th);
                            return obj2;
                        }
                    }
                    return obj2;
                } catch (CancellationException e14) {
                    throw e14;
                }
            default:
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                String str3 = this.CJ;
                this.CK = true;
                Object objD7 = bc_Var.D7(str3, this);
                return objD7 == bVar ? bVar : objD7;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b6(bc_ bc_Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = bc_Var;
    }
}
