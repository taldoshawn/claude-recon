package f92;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import f88.jm;
import j84.b01;
import j84.bn0;
import j84.c07;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class cr extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 1;
    public boolean CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(j01.bl blVar, boolean z, i99.bt btVar, m3.cf cfVar, AccessibilityManager accessibilityManager, m3.cf cfVar2, boolean z8, InputMethodManager inputMethodManager, boolean z10, i99.f2 f2Var) {
        super(2, null);
        this.CM = blVar;
        this.CJ = z;
        this.CN = btVar;
        this.CP = cfVar;
        this.JX = accessibilityManager;
        this.JZ = cfVar2;
        this.CK = z8;
        this.K0 = inputMethodManager;
        this.CL = z10;
        this.K1 = f2Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:55:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x011f A[ADDED_TO_REGION] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        i99.j jVarB1;
        i99.f5 f5VarBW;
        byte b = this.CH;
        boolean z = this.CK;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.K1;
        Object obj3 = this.K0;
        Object obj4 = this.JX;
        Object obj5 = this.CM;
        Object obj6 = this.CN;
        Object obj7 = this.JZ;
        Object obj8 = this.CP;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objK = cs.K((String) obj5, (ct) obj6, (h5) obj8, (jm) obj4, this.CK, this.CL, (p70.b2) obj7, (p70.b2) obj3, (k) obj2, new d38.gw(this, (byte) 21));
                p59.b bVar = p59.b.CF;
                return objK == bVar ? bVar : objK;
            case 1:
                m3.cf cfVar = (m3.cf) obj8;
                boolean z8 = this.CJ;
                InputMethodManager inputMethodManager = (InputMethodManager) obj3;
                i99.bt btVar = (i99.bt) obj6;
                p51.j.F(obj);
                j02.q qVarH = j01.b3.H((j01.bl) obj5);
                if (qVarH != null) {
                    qVarH.LL = z8;
                    qVarH.M2 = btVar.BW();
                    Object obj9 = cfVar.B;
                    p51.k kVar = new p51.k(qVarH, btVar.Z());
                    i99.f2 f2Var = (i99.f2) obj2;
                    if (!z8 || f2Var != i99.f2.CF) {
                        kVar = null;
                    }
                    cfVar.B = kVar;
                    if (obj9 == null || !obj9.equals(kVar) || (f5VarBW = btVar.BW()) == null || !f5VarBW.B39()) {
                        if (!z8) {
                            ((m3.cf) obj7).B = Boolean.TRUE;
                        }
                        if (z8) {
                            if (z || (jVarB1 = btVar.B1()) == null || !jVarB1.K5) {
                                qVarH.requestFocus();
                            }
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(qVarH);
                            }
                            if (this.CL && inputMethodManager != null) {
                                inputMethodManager.showSoftInput(qVarH, 0);
                            }
                        } else if (qVarH.isFocused() || btVar.C3()) {
                            if (inputMethodManager != null) {
                                inputMethodManager.hideSoftInputFromWindow(qVarH.getWindowToken(), 0);
                            }
                            if (btVar.DT.N() > 0 && inputMethodManager != null) {
                                inputMethodManager.restartInput(qVarH);
                            }
                        }
                    } else {
                        AccessibilityManager accessibilityManager = (AccessibilityManager) obj4;
                        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager != null ? accessibilityManager.getEnabledAccessibilityServiceList(1) : null;
                        if (enabledAccessibilityServiceList != null && !enabledAccessibilityServiceList.isEmpty()) {
                            if (!z8) {
                                ((m3.cf) obj7).B = Boolean.TRUE;
                            }
                            if (z8) {
                                if (z) {
                                    qVarH.requestFocus();
                                } else {
                                    qVarH.requestFocus();
                                }
                                if (inputMethodManager != null) {
                                    inputMethodManager.restartInput(qVarH);
                                }
                                if (this.CL) {
                                    inputMethodManager.showSoftInput(qVarH, 0);
                                }
                            } else if (qVarH.isFocused()) {
                                if (inputMethodManager != null) {
                                    inputMethodManager.hideSoftInputFromWindow(qVarH.getWindowToken(), 0);
                                }
                                if (btVar.DT.N() > 0) {
                                    inputMethodManager.restartInput(qVarH);
                                }
                            } else {
                                if (inputMethodManager != null) {
                                    inputMethodManager.hideSoftInputFromWindow(qVarH.getWindowToken(), 0);
                                }
                                if (btVar.DT.N() > 0) {
                                    inputMethodManager.restartInput(qVarH);
                                }
                            }
                        }
                    }
                }
                return b2Var;
            default:
                h9.c6 c6Var = (h9.c6) obj7;
                bn0 bn0Var = (bn0) obj6;
                p51.j.F(obj);
                if (this.CJ) {
                    p90.b9.BF((p90.b8) obj4, null, 0, new g00.c8(bn0Var, (k61.cc) obj3, (p69.g) obj8, this.CL, (b01) obj2, c6Var), 3);
                } else {
                    if (!z) {
                        ((p69.b) obj5).invoke();
                    }
                    List listS = p52.v.S("no-bank-words");
                    p69.g gVar = (p69.g) obj8;
                    c07 c07Var = new c07(c6Var, (byte) 23);
                    boolean z10 = this.CK;
                    boolean z11 = this.CL;
                    boolean z12 = false;
                    if (z11 && !z10) {
                        z12 = true;
                    }
                    bn0.N(bn0Var, null, listS, gVar, c07Var, true, z10, null, z12, z11, false, false, null, null, null, false, null, null, null, null, null, 0L, null, false, new c26.b5((byte) 13), 33553984);
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(boolean z, boolean z8, p69.b bVar, bn0 bn0Var, p69.g gVar, boolean z10, p90.b8 b8Var, h9.c6 c6Var, k61.cc ccVar, b01 b01Var) {
        super(2, null);
        this.CJ = z;
        this.CK = z8;
        this.CM = bVar;
        this.CN = bn0Var;
        this.CP = gVar;
        this.CL = z10;
        this.JX = b8Var;
        this.JZ = c6Var;
        this.K0 = ccVar;
        this.K1 = b01Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(String str, ct ctVar, h5 h5Var, jm jmVar, boolean z, boolean z8, p70.b2 b2Var, p70.b2 b2Var2, k kVar) {
        super(2, null);
        this.CM = str;
        this.CN = ctVar;
        this.CP = h5Var;
        this.JX = jmVar;
        this.CK = z;
        this.CL = z8;
        this.JZ = b2Var;
        this.K0 = b2Var2;
        this.K1 = kVar;
    }
}
