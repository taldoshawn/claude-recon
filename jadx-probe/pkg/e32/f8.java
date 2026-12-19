package e32;

import d98.d89;

/* JADX INFO: loaded from: classes.dex */
public final class f8 implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p93.q CG;
    public final /* synthetic */ k0 CH;

    public /* synthetic */ f8(p93.q qVar, k0 k0Var, byte b) {
        this.CF = b;
        this.CG = qVar;
        this.CH = k0Var;
    }

    public Object B(Object obj, d98.n5 n5Var) {
        p51.j.F(n5Var.CG);
        if (!n5Var.CH) {
            ((Boolean) obj).getClass();
            if (this.CH.TD()) {
                n5Var.CH = true;
                Object objEmit = this.CG.emit(obj, n5Var);
                p59.b bVar = p59.b.CF;
                if (objEmit == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public Object D(Object obj, d89 d89Var) {
        p51.j.F(d89Var.CG);
        if (!d89Var.CH && ((Boolean) obj).booleanValue()) {
            k0 k0Var = this.CH;
            if (!k0Var.Z8() && k0Var.VB() == null && !k0Var.KG.D(k0Var.TQ())) {
                d89Var.CH = true;
                Object objEmit = this.CG.emit(obj, d89Var);
                p59.b bVar = p59.b.CF;
                if (objEmit == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8 A[RETURN] */
    public Object F(Object obj, js jsVar) {
        hm hmVarVV;
        m0 m0Var;
        String str;
        Object obj2 = jsVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj2);
        if (!jsVar.CH) {
            p93.q qVar = this.CG;
            int iIntValue = ((Number) ((p51.k) obj).CG).intValue();
            k0 k0Var = this.CH;
            boolean z = k0Var.M7;
            k0Var.M7 = false;
            String string = p79.x.FG(k0Var.BC6()).toString();
            String str2 = k0Var.M6;
            k0Var.M6 = string;
            boolean zH = p70.q.H(string, str2);
            m1 m1Var = k0Var.KL;
            Integer num = m1Var.K;
            int iIntValue2 = iIntValue;
            if (num != null) {
                iIntValue2 = num.intValue();
            }
            m1Var.K = Integer.valueOf(Math.max(iIntValue2, iIntValue));
            if (num != null && iIntValue > num.intValue()) {
                m1 m1Var2 = k0Var.KL;
                m3 m3Var = m1Var2.B;
                lz lzVar = new lz(m1Var2.C, m1Var2.D);
                synchronized (m3Var.C) {
                    m0Var = (m0) m3Var.G.get(lzVar);
                }
                m2 m2VarC = null;
                if (m0Var != null) {
                    if (m0Var.B() == m1Var2) {
                        m0Var = null;
                    }
                    if (m0Var != null) {
                        m2VarC = m0Var.C();
                    }
                }
                if (m2VarC != null) {
                    k0Var.ZS(m2VarC);
                }
                if (zH) {
                    m1 m1Var3 = k0Var.KL;
                    synchronized (m1Var3.B.C) {
                        str = m1Var3.G.G;
                    }
                    if (str != null && !p79.b5.C5(str, string, false)) {
                        if (!zH) {
                            if (!z) {
                                hmVarVV = k0Var.VV();
                                if (hmVarVV == null) {
                                    jsVar.CH = true;
                                    if (qVar.emit(obj, jsVar) == bVar) {
                                        return bVar;
                                    }
                                } else {
                                    if (!hmVarVV.C.equals(hk.CH)) {
                                        hmVarVV = null;
                                    }
                                    if (hmVarVV != null) {
                                        jsVar.CH = true;
                                        if (qVar.emit(obj, jsVar) == bVar) {
                                            return bVar;
                                        }
                                    } else {
                                        jsVar.CH = true;
                                        if (qVar.emit(obj, jsVar) == bVar) {
                                            return bVar;
                                        }
                                    }
                                }
                            }
                        } else if (!z) {
                            hmVarVV = k0Var.VV();
                            if (hmVarVV == null) {
                                jsVar.CH = true;
                                if (qVar.emit(obj, jsVar) == bVar) {
                                    return bVar;
                                }
                            } else {
                                if (!hmVarVV.C.equals(hk.CH)) {
                                    hmVarVV = null;
                                }
                                if (hmVarVV != null) {
                                    jsVar.CH = true;
                                    if (qVar.emit(obj, jsVar) == bVar) {
                                        return bVar;
                                    }
                                } else {
                                    jsVar.CH = true;
                                    if (qVar.emit(obj, jsVar) == bVar) {
                                        return bVar;
                                    }
                                }
                            }
                        }
                    }
                } else if (!zH) {
                    if (!z) {
                        hmVarVV = k0Var.VV();
                        if (hmVarVV == null) {
                            jsVar.CH = true;
                            if (qVar.emit(obj, jsVar) == bVar) {
                                return bVar;
                            }
                        } else {
                            if (!hmVarVV.C.equals(hk.CH)) {
                                hmVarVV = null;
                            }
                            if (hmVarVV != null) {
                                jsVar.CH = true;
                                if (qVar.emit(obj, jsVar) == bVar) {
                                    return bVar;
                                }
                            } else {
                                jsVar.CH = true;
                                if (qVar.emit(obj, jsVar) == bVar) {
                                    return bVar;
                                }
                            }
                        }
                    }
                } else if (!z) {
                    hmVarVV = k0Var.VV();
                    if (hmVarVV == null) {
                        jsVar.CH = true;
                        if (qVar.emit(obj, jsVar) == bVar) {
                            return bVar;
                        }
                    } else {
                        if (!hmVarVV.C.equals(hk.CH)) {
                            hmVarVV = null;
                        }
                        if (hmVarVV != null) {
                            jsVar.CH = true;
                            if (qVar.emit(obj, jsVar) == bVar) {
                                return bVar;
                            }
                        } else {
                            jsVar.CH = true;
                            if (qVar.emit(obj, jsVar) == bVar) {
                                return bVar;
                            }
                        }
                    }
                }
            } else if (!zH && !k0Var.XS()) {
                e37.cc ccVar = k0Var.KG;
                String strTQ = k0Var.TQ();
                e59.h hVar = ccVar.B;
                if (!(hVar != null ? hVar.B1(strTQ) : false)) {
                    if (!z) {
                        hmVarVV = k0Var.VV();
                        if (hmVarVV == null) {
                            jsVar.CH = true;
                            if (qVar.emit(obj, jsVar) == bVar) {
                                return bVar;
                            }
                        } else {
                            if (!hmVarVV.C.equals(hk.CH)) {
                                hmVarVV = null;
                            }
                            if (hmVarVV != null) {
                                jsVar.CH = true;
                                if (qVar.emit(obj, jsVar) == bVar) {
                                    return bVar;
                                }
                            } else {
                                jsVar.CH = true;
                                if (qVar.emit(obj, jsVar) == bVar) {
                                    return bVar;
                                }
                            }
                        }
                    }
                }
            } else if (!z) {
                hmVarVV = k0Var.VV();
                if (hmVarVV == null) {
                    jsVar.CH = true;
                    if (qVar.emit(obj, jsVar) == bVar) {
                        return bVar;
                    }
                } else {
                    if (!hmVarVV.C.equals(hk.CH)) {
                        hmVarVV = null;
                    }
                    if (hmVarVV != null || !k0Var.BB4(hmVarVV)) {
                        jsVar.CH = true;
                        if (qVar.emit(obj, jsVar) == bVar) {
                            return bVar;
                        }
                    }
                }
            }
        }
        return p51.b2.B;
    }

    public Object H(Object obj, d98.n5 n5Var) {
        p51.j.F(n5Var.CG);
        if (!n5Var.CH) {
            ((Boolean) obj).getClass();
            if (this.CH.TD()) {
                n5Var.CH = true;
                Object objEmit = this.CG.emit(obj, n5Var);
                p59.b bVar = p59.b.CF;
                if (objEmit == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public Object J(Object obj, d89 d89Var) {
        p51.j.F(d89Var.CG);
        if (!d89Var.CH) {
            p51.k kVar = (p51.k) obj;
            e37.j jVar = (e37.j) kVar.CF;
            int iIntValue = ((Number) kVar.CG).intValue();
            if (jVar != null || iIntValue >= 0 || this.CH.S9() != null) {
                d89Var.CH = true;
                Object objEmit = this.CG.emit(obj, d89Var);
                p59.b bVar = p59.b.CF;
                if (objEmit == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return B(obj, new d98.n5(this, fVar, (byte) 23));
            case 1:
                return H(obj, new d98.n5(this, fVar, (byte) 29));
            case 2:
                return D(obj, new d89(this, fVar, (byte) 13));
            case 3:
                return F(obj, new js(this, fVar, (byte) 22));
            default:
                return J(obj, new d89(this, fVar, (byte) 16));
        }
    }
}
