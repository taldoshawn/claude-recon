package com.anthropic.claude.sessions.store;

import g51.g;
import i97.l3;
import i97.w7;
import j18.dj5;
import j18.dj7;
import java.util.List;
import p69.j;
import p70.b5;
import p90.b8;
import p90.b9;
import p90.bf;
import p90.cx;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends g implements j {
    public cx CJ;
    public boolean CK;
    public final /* synthetic */ f CL;
    public final /* synthetic */ String CM;
    public final /* synthetic */ List CN;
    public final /* synthetic */ p69.b CP;
    public final /* synthetic */ b5 JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, String str, List list, p69.b bVar, b5 b5Var) {
        super(2, null);
        this.CL = fVar;
        this.CM = str;
        this.CN = list;
        this.CP = bVar;
        this.JX = b5Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        cx cxVarBF;
        b8 b8Var = (b8) this.CH;
        try {
            try {
                if (this.CK) {
                    cxVarBF = this.CJ;
                    p51.j.F(obj);
                } else {
                    p51.j.F(obj);
                    p69.b bVar = this.CP;
                    f fVar = this.CL;
                    bf bfVarM = b9.M(b8Var, null, 0, new w7((Object) fVar, (Object) this.CM, (Object) this.CN, (Object) bVar, (byte) 13), 3);
                    cxVarBF = b9.BF(b8Var, null, 0, new l3((Object) fVar, (Object) bfVarM, (Object) this.JX, (byte) 22), 3);
                    try {
                        this.CH = null;
                        this.CJ = cxVarBF;
                        this.CK = true;
                        obj = bfVarM.V(this);
                        p59.b bVar2 = p59.b.CF;
                        if (obj == bVar2) {
                            return bVar2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cxVarBF.J(null);
                        throw th;
                    }
                }
                dj7 dj7Var = (dj7) obj;
                cxVarBF.J(null);
                return dj7Var;
            } catch (SessionEventStore$StreamCouldNotBeRevived unused) {
                dj5 dj5Var = dj5.CH;
                cxVarBF.J(null);
                return dj5Var;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
