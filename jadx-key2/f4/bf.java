package f4;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class bf extends p60.l implements p69.j {
    public final /* synthetic */ byte CF;
    public byte CG;
    public final /* synthetic */ Object CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf(Object obj, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = obj;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CH;
        switch (b) {
            case 0:
                bf bfVar = new bf((g5.b7) obj2, fVar, (byte) 0);
                long j = ((k2.d) obj).B;
                return bfVar;
            case 1:
                return new bf((h6.q) obj2, fVar, (byte) 1);
            case 2:
                return new bf((l8.bk) obj2, fVar, (byte) 2);
            default:
                return new bf((q19.b3) obj2, fVar, (byte) 3);
        }
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                long j = ((k2.d) obj).B;
                return new bf((g5.b7) this.CH, (p58.f) obj2, (byte) 0).invokeSuspend(b2Var);
            case 1:
                return ((bf) create((p90.b8) obj, (p58.f) obj2)).invokeSuspend(b2Var);
            case 2:
                return ((bf) create((p90.b8) obj, (p58.f) obj2)).invokeSuspend(b2Var);
            default:
                return ((bf) create((p90.b8) obj, (p58.f) obj2)).invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        Object obj2 = this.CH;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 1;
        switch (b) {
            case 0:
                g5.b7 b7Var = (g5.b7) obj2;
                g4.d1 d1Var = b7Var.B;
                byte b56 = this.CG;
                if (b56 == 0) {
                    p51.j.F(obj);
                    this.CG = (byte) 1;
                    b7Var.BG();
                    if (b2Var == bVar) {
                        return bVar;
                    }
                } else {
                    if (b56 != 1) {
                        if (b56 == 2) {
                            p51.j.F(obj);
                            return b2Var;
                        }
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj);
                }
                g8.q qVar = b7Var.H;
                if (qVar == null) {
                    return b2Var;
                }
                CharSequence charSequence = d1Var.H().CH;
                long j = d1Var.H().CJ;
                this.CG = (byte) 2;
                Object objF = ((g8.w) qVar).F(charSequence, j, this);
                if (objF != bVar) {
                    objF = b2Var;
                }
                return objF == bVar ? bVar : b2Var;
            case 1:
                byte b78 = this.CG;
                if (b78 == 0) {
                    p51.j.F(obj);
                    h6.q qVar2 = (h6.q) obj2;
                    if (qVar2.K5) {
                        this.CG = (byte) 2;
                        if (qVar2.FT(this) == bVar) {
                            return bVar;
                        }
                    } else {
                        this.CG = (byte) 1;
                        if (qVar2.FS(this) == bVar) {
                            return bVar;
                        }
                    }
                } else {
                    if (b78 != 1 && b78 != 2) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj);
                }
                return b2Var;
            case 2:
                l8.bk bkVar = (l8.bk) obj2;
                byte b88 = this.CG;
                if (b88 == 0) {
                    p51.j.F(obj);
                    PointerInputEventHandler pointerInputEventHandler = bkVar.K6;
                    this.CG = (byte) 2;
                    if (pointerInputEventHandler.invoke(bkVar, this) == bVar) {
                        return bVar;
                    }
                } else {
                    if (b88 != 1 && b88 != 2) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj);
                }
                return b2Var;
            default:
                q19.b3 b3Var = (q19.b3) obj2;
                byte b100 = this.CG;
                try {
                    if (b100 == 0) {
                        p51.j.F(obj);
                        float fJ = b3Var.K5.J();
                        q19.t tVar = b3Var.K5;
                        if (fJ < 1.0f) {
                            this.CG = (byte) 1;
                            if (tVar.D(1.0f, 0L, d3.h.B6(0.0f, 0.0f, null, 7), this) == bVar) {
                                return bVar;
                            }
                        } else {
                            this.CG = (byte) 2;
                            tVar.getClass();
                            Object objT = p90.b9.T(new q19.s(tVar, null, b44), this);
                            if (objT != bVar) {
                                objT = b2Var;
                            }
                            if (objT == bVar) {
                                return bVar;
                            }
                        }
                    } else {
                        if (b100 != 1 && b100 != 2) {
                            p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        p51.j.F(obj);
                    }
                    b3Var.K5.L.setValue(Boolean.FALSE);
                    return b2Var;
                } catch (Throwable th) {
                    b3Var.K5.L.setValue(Boolean.FALSE);
                    throw th;
                }
        }
    }
}
