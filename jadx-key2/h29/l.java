package h29;

import c70.q7;
import com.anthropic.voice.VoiceError;
import com.anthropic.voice.internal.dictation.MicrophoneInputLostException;
import d98.c68;
import f15.dz;
import h0.jh;
import h34.kj;
import j78.m2;
import j83.dp;
import j83.dt;
import j84.v3;
import j84.x3;
import l09.km;
import l09.lt;
import p90.cx;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = obj;
        this.CM = obj2;
        this.CN = obj3;
        this.CP = obj4;
    }

    private final Object K(Object obj) {
        cx cxVarBF;
        h16.b4 b4Var = (h16.b4) this.CN;
        jh jhVar = (jh) this.CM;
        p70.b2 b2Var = (p70.b2) this.CP;
        p90.b8 b8Var = (p90.b8) this.CH;
        p51.j.F(obj);
        if (this.CK) {
            cxVarBF = (cx) this.CL;
        } else {
            cxVarBF = p90.b9.BF(b8Var, null, 0, new m2((Object) b2Var, (Object) jhVar, (Object) b4Var, (byte) 14), 3);
            this.CH = null;
            this.CL = cxVarBF;
            this.CK = true;
            Object objC = jhVar.C(b4Var, this);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        b2Var.CF = true;
        cxVarBF.J(null);
        return p51.b2.B;
    }

    private final Object L(Object obj) {
        cx cxVarBF;
        x3 x3Var = (x3) this.CM;
        p90.b8 b8Var = (p90.b8) this.CH;
        p51.j.F(obj);
        if (this.CK) {
            cxVarBF = (cx) this.CL;
        } else {
            cx cxVarBF2 = p90.b9.BF(b8Var, null, 4, new v3((Object) x3Var, this.CN, (byte) 4), 1);
            cxVarBF = p90.b9.BF(b8Var, null, 0, new m2((Object) x3Var, this.CP, (Object) cxVarBF2, (byte) 21), 3);
            this.CH = null;
            this.CL = cxVarBF;
            this.CK = true;
            Object objC6 = cxVarBF2.C6(this);
            p59.b bVar = p59.b.CF;
            if (objC6 == bVar) {
                return bVar;
            }
        }
        cxVarBF.J(null);
        return p51.b2.B;
    }

    private final Object M(Object obj) throws Throwable {
        byte[] bArr = (byte[]) this.CM;
        q41.bf bfVar = (q41.bf) this.CH;
        p51.j.F(obj);
        if (!this.CK) {
            j97.b3 b3Var = (j97.b3) this.CL;
            this.CH = bfVar;
            this.CK = true;
            k05.q qVar = (k05.q) b3Var;
            obj = qVar.B(bArr, bfVar, new c68(qVar, this, (byte) 13));
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        j97.b8 b8Var = (j97.b8) obj;
        if (!p70.q.H(b8Var, j97.b6.CH)) {
            if (!(b8Var instanceof j97.b5)) {
                if (b8Var instanceof j97.b7) {
                    throw ((j97.b7) b8Var).CF;
                }
                o80.k.X();
                return null;
            }
            q41.bh bhVar = new q41.bh(q41.w.CF.BV(bfVar, false));
            try {
                bhVar.write(bArr);
                try {
                    bhVar.close();
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    bhVar.close();
                } catch (Throwable th3) {
                    l58.b.C(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
            ((p70.b7) this.CN).CF = q7.FALLBACK_UNSIGNED;
            ((p70.b7) this.CP).CF = ((j97.b5) b8Var).CF;
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    private final Object N(Object obj) {
        boolean z;
        Boolean bool = (Boolean) this.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (this.CK) {
            ((p90.b0) this.CP).C5(new MicrophoneInputLostException(1));
        } else {
            if (((l21.bm) this.CL).K && bool != null) {
                l21.bk bkVar = (l21.bk) this.CM;
                if (!bool.booleanValue()) {
                    z = p70.q.H(((l21.bk) this.CM).K8, Boolean.TRUE);
                }
                bkVar.K8 = Boolean.valueOf(z);
            }
            if (p70.q.H(bool, Boolean.FALSE)) {
                ((p70.b2) this.CN).CF = true;
            } else if (p70.q.H(bool, Boolean.TRUE)) {
                if (((p70.b2) this.CN).CF) {
                    long j = ((l21.bm) this.CL).D.D;
                    this.CH = null;
                    this.CK = true;
                    if (p90.b9.V(j, this) == bVar) {
                        return bVar;
                    }
                    ((p90.b0) this.CP).C5(new MicrophoneInputLostException(1));
                }
            } else if (bool != null) {
                o80.k.X();
                return null;
            }
        }
        return p51.b2.B;
    }

    private final Object P(Object obj) {
        p90.b0 b0Var;
        Object lVar;
        boolean z = this.CK;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            b0Var = (p90.b0) this.CL;
            try {
                p51.j.F(obj);
                lVar = b2Var;
            } catch (Throwable th) {
                th = th;
                lVar = new p51.l(th);
            }
        } else {
            p51.j.F(obj);
            b0Var = (p90.b0) this.CM;
            km kmVar = (km) this.CN;
            lt ltVar = (lt) this.CP;
            try {
                this.CH = null;
                this.CL = b0Var;
                this.CK = true;
                l33.w wVar = ((l31.b3) kmVar).B;
                if (wVar == null) {
                    p70.q.M("socket");
                    throw null;
                }
                if (!wVar.C(p79.b5.BQ(ltVar.B))) {
                    throw new VoiceError.ConnectionLost("The message was not sent: the connection is closed or closing.", true);
                }
                p59.b bVar = p59.b.CF;
                if (b2Var == bVar) {
                    return bVar;
                }
                lVar = b2Var;
            } catch (Throwable th2) {
                th = th2;
                lVar = new p51.l(th);
            }
        }
        b0Var.C5(new p51.m(lVar));
        return b2Var;
    }

    private final Object R(Object obj) {
        l14.d dVar = (l14.d) this.CM;
        p90.b8 b8Var = (p90.b8) this.CH;
        p51.j.F(obj);
        if (!this.CK) {
            cx cxVarBF = p90.b9.BF(b8Var, null, 0, new com.anthropic.voice.internal.readaloud.c(dVar, (kj) this.CN, (dz) this.CP), 3);
            p69.l lVar = (p69.l) this.CL;
            this.CH = null;
            this.CK = true;
            Object objInvoke = lVar.invoke(b8Var, dVar, cxVarBF, this);
            p59.b bVar = p59.b.CF;
            if (objInvoke == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static final boolean S(h9.c6 c6Var) {
        dt dtVar = (dt) ((p69.b) c6Var.getValue()).invoke();
        return (dtVar == null || (dtVar instanceof dp)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:283:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:287:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:289:0x05db  */
    /* JADX WARN: Code duplicated, block: B:292:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:387:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:395:0x0907  */
    /* JADX WARN: Code duplicated, block: B:467:0x05e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x05c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x011a  */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x08f9, code lost:
    
        r16 = th;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:287:0x05cf, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Object, p70.b2] */
    /* JADX WARN: Type inference failed for: r10v16, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p69.g gVar, i71.b bVar, p69.b bVar2) {
        super(2, null);
        this.CJ = (byte) 16;
        this.CM = gVar;
        this.CP = bVar;
        this.CN = bVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CJ = b;
        this.CM = obj;
        this.CN = obj2;
        this.CP = obj3;
    }
}
