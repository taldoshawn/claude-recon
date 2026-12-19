package com.anthropic.claude.app;

import android.os.Looper;
import c67.bn;
import com.anthropic.claude.core.telemetry.SilentException;
import d44.bl;
import d54.lp;
import e89.f6;
import e92.cj;
import e92.fn;
import g59.bd;
import h9.bf;
import h9.bs;
import h9.ct;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import k32.bp;
import k32.f5;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    /* JADX WARN: Code duplicated, block: B:52:0x00d5  */
    public static final void B(final String str, final fn fnVar, final boolean z, h9.m mVar, final int i, final int i24) {
        int i39;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(483685323);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.L(str != null ? new f5(str) : null) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i100 |= 16;
        }
        int i101 = i24 & 4;
        if (i101 != 0) {
            i100 |= 384;
        } else if ((i & 384) == 0) {
            i100 |= bfVar.M(z) ? 256 : 128;
        }
        if (bfVar.C1((i100 & 147) != 146, i100 & 1)) {
            bfVar.C6();
            p58.f fVar = null;
            if ((i & 1) == 0 || bfVar.BC()) {
                fnVar = (fn) g17.b.B(bfVar).J(fn.class, null);
                i39 = i100 & (-113);
                if (i101 != 0) {
                    z = false;
                }
            } else {
                bfVar.C4();
                i39 = i100 & (-113);
            }
            bfVar.B0();
            if (str == null) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: d37.dm
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i102 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i102 | 1);
                                    com.anthropic.claude.app.q.B(str, fnVar, z, (h9.m) obj, iC2, i24);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i102 | 1);
                                    com.anthropic.claude.app.q.B(str, fnVar, z, (h9.m) obj, iC3, i24);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.C8(965137820, bfVar.BK(fnVar, new f5(str)));
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            byte b44 = 1;
            if (objBV == bsVar) {
                if (fnVar != null) {
                    cj cjVar = fnVar.B;
                    objBV = p93.v.B0(new lp(cjVar.H, h9.j.BX(new f6(cjVar, (byte) 29)), new bl(cjVar, str, fVar, b44), (byte) 3));
                } else {
                    objBV = new c13.p(Boolean.FALSE, (byte) 17);
                }
                bfVar.CQ(objBV);
            }
            p93.p pVar = (p93.p) objBV;
            if (fnVar != null) {
                z8 = fnVar.B(str);
            }
            byte b56 = 6;
            if (((Boolean) h9.j.T(pVar, Boolean.valueOf(z8), bfVar, 0, 6).getValue()).booleanValue()) {
                bfVar.CD(-145180745);
                bfVar.Z(false);
            } else {
                bfVar.CD(-145300870);
                k56.q.D(bfVar, 0);
                if (z) {
                    bfVar.CD(-145190665);
                } else {
                    bfVar.CD(965146267);
                    boolean zN = bfVar.N(fnVar) | ((i39 & 14) == 4);
                    Object objBV2 = bfVar.BV();
                    if (zN || objBV2 == bsVar) {
                        objBV2 = new bn(fnVar, str, b56);
                        bfVar.CQ(objBV2);
                    }
                    h9.j.L(bfVar, p51.b2.B, (p69.j) objBV2);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b78 = 1;
            ctVarB6.F = new p69.j() { // from class: d37.dm
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i102 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i102 | 1);
                            com.anthropic.claude.app.q.B(str, fnVar, z, (h9.m) obj, iC2, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i102 | 1);
                            com.anthropic.claude.app.q.B(str, fnVar, z, (h9.m) obj, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x0066, please report this as an issue */
    public static final ClaudeAppOverlay.FeedbackSheet C(String str, String str2, String str3, String str4, List list) {
        boolean z;
        bp bpVar;
        f5 f5Var;
        boolean z8;
        boolean z10 = bd.K.G;
        if (p70.q.H(Looper.myLooper(), Looper.getMainLooper())) {
            if (!z10) {
                boolean zB9 = k56.q.B9();
                if (zB9 && (str3 != null || str4 != null)) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.C("feedback report left out chat and session ids because a screen that calls KeepOutOfAppFeedback is showing", new g59.b2[0], "Log");
                }
                z = false;
                if (zB9) {
                }
            }
            bpVar = str3 != null ? new bp(str3) : null;
            if (z) {
                bpVar = null;
            }
            String str5 = bpVar != null ? bpVar.B : null;
            f5Var = str4 != null ? new f5(str4) : null;
            if (z) {
                f5Var = null;
            }
            String str6 = f5Var != null ? f5Var.B : null;
            if (z10) {
                str = null;
            }
            if (str2 == null) {
                list = null;
            }
            if (list == null) {
                list = p52.b9.CF;
            }
            if (!z) {
                AtomicReference atomicReference = k56.n.B;
                z8 = k56.n.F() ? false : true;
            }
            return new ClaudeAppOverlay.FeedbackSheet(str2, str5, str6, str, list, false, z8, null);
        }
        SilentException.B(new SilentException("feedback report left out chat and session ids: feedbackSheetFor ran off the main thread"), null, null, 5);
        z = true;
        if (str3 != null) {
        }
        if (z) {
            bpVar = null;
        }
        if (bpVar != null) {
        }
        if (str4 != null) {
        }
        if (z) {
            f5Var = null;
        }
        if (f5Var != null) {
        }
        if (z10) {
            str = null;
        }
        if (str2 == null) {
            list = null;
        }
        if (list == null) {
            list = p52.b9.CF;
        }
        if (!z) {
            AtomicReference atomicReference2 = k56.n.B;
            if (k56.n.F()) {
            }
        }
        return new ClaudeAppOverlay.FeedbackSheet(str2, str5, str6, str, list, false, z8, null);
    }
}
