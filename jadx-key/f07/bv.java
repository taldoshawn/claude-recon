package f07;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import c61.ch6;
import c84.d0;
import c89.dk;
import com.anthropic.claude.api.errors.ClaudeApiError$AuthError;
import com.anthropic.claude.api.errors.ClaudeApiError$ServerError;
import com.anthropic.claude.chat.parse.sse.ServerSentEventError;
import com.anthropic.claude.chat.parse.sse.ServerSentEventException;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.claude.mainactivity.MainActivity;
import com.anthropic.claude.notification.NotificationAnswerActivity;
import d37.j8;
import d37.k5;
import d54.mm;
import d54.sl;
import d54.ss;
import d71.kq;
import d77.f6;
import d98.bm5;
import d98.d03;
import d98.d05;
import d98.d75;
import d98.fq;
import d98.h3;
import e4.d3;
import e4.dc;
import e4.dn;
import f04.f0;
import f04.f1;
import f07.bv;
import f15.r3;
import f16.b00;
import f16.bj2;
import f16.c50;
import f16.cn4;
import f16.dc6;
import f16.fz;
import f16.zq;
import f19.fn;
import f19.gc;
import f19.jj;
import f19.l5;
import f19.l6;
import f33.c91;
import f33.cn8;
import f33.gv;
import f33.j4;
import f33.jd;
import f33.jf;
import f33.jg;
import f36.b26;
import f36.hc;
import f36.jk;
import f36.jm;
import f36.rh;
import f41.ff;
import f53.cz;
import f60.d4;
import f60.d5;
import f60.d6;
import f60.d7;
import f60.d8;
import f60.db;
import f60.gt;
import f62.dm;
import f62.dr;
import f62.jc;
import f62.jz;
import f84.cl;
import f88.cq;
import f88.cs;
import f88.cv;
import f88.cw;
import f88.dh;
import f88.dj;
import f88.dx;
import f88.g6;
import f88.hn;
import f88.hr;
import f88.k3;
import f88.k7;
import f88.kc;
import f88.kg;
import f88.kj;
import f88.kp;
import f88.kr;
import f88.ks;
import f88.kt;
import f88.kw;
import f88.ll;
import f88.lm;
import f88.ln;
import f88.lq;
import f88.lt;
import f88.lz;
import f88.m0;
import f88.t8;
import f88.t9;
import f88.tb;
import f88.tc;
import f88.tf;
import f88.tp;
import f88.v7;
import f88.vd;
import g90.d2;
import h9.c6;
import h9.cj;
import h9.ct;
import h9.dl;
import h9.dq;
import h9.j;
import h9.m;
import j18.b01;
import j18.b45;
import j18.bm2;
import j18.bm6;
import j18.cc;
import j18.d04;
import j18.d59;
import j18.df4;
import j18.pd;
import j18.pf;
import j77.fc;
import j77.fg;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import k32.dg;
import k58.c7;
import k58.dd;
import k58.df;
import k67.cr;
import m1.bh;
import okhttp3.OkHttpClient;
import org.chromium.net.R;
import p51.b2;
import p70.q;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bv {
    public static volatile i9.d B;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    public static final void B(String str, p69.b bVar, h9.m mVar, int i) {
        boolean zBooleanValue;
        boolean z;
        Boolean boolValueOf;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1630024041);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            df dfVar = (df) bfVar.Q(cr.B);
            boolean z8 = false;
            ?? r11 = 0;
            if (dfVar == null) {
                bfVar.CD(1146071153);
                bfVar.Z(false);
                boolValueOf = null;
            } else {
                bfVar.CD(-1209955952);
                b65.f fVarP = f89.t.P(bfVar);
                int i24 = iG7 << 3;
                h9.bs bsVar = h9.bs.CL;
                l04.b6 b6Var = dfVar.B;
                int i39 = dfVar.C;
                bfVar.CD(964647946);
                if (fVarP != dfVar.D) {
                    bfVar.CD(201041614);
                    bfVar.Z(false);
                    zBooleanValue = true;
                } else {
                    bfVar.CD(-686250095);
                    zBooleanValue = ((Boolean) bfVar.Q(l07.j.F)).booleanValue();
                    bfVar.Z(false);
                }
                if (zBooleanValue) {
                    bfVar.Z(false);
                    z = true;
                } else {
                    l04.f fVarK = k58.j.K(new l04.bf(i39), str, false, bfVar, (i24 & 112) | 384);
                    c6 c6VarV = h9.j.V(b6Var.D, bfVar, 0, 3);
                    boolean zBooleanValue2 = ((Boolean) k58.j.G(c6VarV, bfVar).getValue()).booleanValue();
                    dfVar.B(fVarK, zBooleanValue2, bVar, bfVar, i24 & 896);
                    boolean zL = bfVar.L(fVarK) | bfVar.L((c7) bfVar.Q(k58.x.J)) | bfVar.L(c6VarV);
                    Object objBV = bfVar.BV();
                    h9.bs bsVar2 = h9.l.B;
                    Object obj = objBV;
                    if (zL || objBV == bsVar2) {
                        dd ddVar = new dd(dfVar, c6VarV, fVarK);
                        f75.q qVar = dl.B;
                        h9.b3 b3Var = new h9.b3(bsVar, ddVar);
                        bfVar.CQ(b3Var);
                        obj = b3Var;
                    }
                    dq dqVar = (dq) obj;
                    boolean zL2 = bfVar.L(fVarK) | bfVar.L(c6VarV);
                    Object objBV2 = bfVar.BV();
                    Object obj2 = objBV2;
                    if (zL2 || objBV2 == bsVar2) {
                        dd ddVar2 = new dd(c6VarV, dfVar, fVarK);
                        f75.q qVar2 = dl.B;
                        h9.b3 b3Var2 = new h9.b3(bsVar, ddVar2);
                        bfVar.CQ(b3Var2);
                        obj2 = b3Var2;
                    }
                    z8 = false;
                    z = !zBooleanValue2 || ((((Boolean) dqVar.getValue()).booleanValue() || (((Boolean) ((dq) obj2).getValue()).booleanValue() && ((Boolean) k58.j.J(b6Var, new l04.bf(i39), c6VarV, bfVar, 0).getValue()).booleanValue())) && !((Boolean) k58.b5.J(bfVar).getValue()).booleanValue());
                    bfVar.Z(false);
                }
                bfVar.Z(z8);
                boolValueOf = Boolean.valueOf(z);
                r11 = z8;
            }
            f93.h.B(bVar, boolValueOf != null ? boolValueOf.booleanValue() : true, bfVar, iG7 & 112, r11);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f6(str, bVar, i, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:161:0x0312  */
    /* JADX WARN: Code duplicated, block: B:192:0x0376  */
    /* JADX WARN: Code duplicated, block: B:215:0x03db  */
    /* JADX WARN: Code duplicated, block: B:226:0x0454  */
    /* JADX WARN: Code duplicated, block: B:228:0x0458  */
    /* JADX WARN: Code duplicated, block: B:230:0x045b  */
    /* JADX WARN: Code duplicated, block: B:234:0x0467  */
    /* JADX WARN: Code duplicated, block: B:296:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:298:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:301:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:302:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    /* JADX WARN: Instruction removed from duplicated block: B:296:0x05c7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void B0(g04.h hVar, d8 d8Var, g04.b3 b3Var, String str) {
        String strQ;
        kt ktVarDW;
        Object objPrevious;
        kt ktVarBN;
        tp tpVar;
        boolean z;
        String strC;
        boolean z8;
        int iNextIndex;
        boolean z10;
        boolean zEquals;
        k3 k3Var;
        k7 k7VarF;
        Object next;
        dj djVar;
        lq llVar;
        int iT;
        g59.m mVar;
        tp tpVar2;
        Object objPrevious2;
        int iNextIndex2;
        boolean z11;
        boolean z12 = d8Var instanceof d4;
        d4 d4Var = z12 ? (d4) d8Var : null;
        String str2 = d4Var != null ? d4Var.B : null;
        kt ktVarBM = str2 != null ? BM(hVar, str2) : null;
        byte b = 0;
        if (str2 != null && ktVarBM == null) {
            f60.b1.C(hVar, "send failure names a send no longer open", new g59.b2[0]);
            return;
        }
        int i = 0;
        int i24 = 0;
        if ((ktVarBM != null ? ktVarBM.KB : null) instanceof lt) {
            String str3 = ktVarBM.CG.B;
            kj kjVarV = b.V(d8Var);
            if (kjVarV == null || (!(kjVarV instanceof f88.ct) && (!(kjVarV instanceof cq) || ((cq) kjVarV).C == null))) {
                kjVarV = null;
            }
            boolean z13 = d4Var.J;
            p83.j jVarC9 = hVar.C9();
            ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
            while (true) {
                iNextIndex2 = -1;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                kw kwVar = (kw) listIterator.previous();
                if (kwVar instanceof kt) {
                    kt ktVar = (kt) kwVar;
                    if ((ktVar.KB instanceof lt) && p70.q.H(ktVar.CG.B, str3)) {
                        iNextIndex2 = listIterator.nextIndex();
                        break;
                    }
                }
            }
            if (iNextIndex2 >= 0) {
                Object obj = hVar.C9().get(iNextIndex2);
                obj.getClass();
                kt ktVar2 = (kt) obj;
                m0 m0Var = ktVar2.KB;
                m0Var.getClass();
                lt ltVar = (lt) m0Var;
                vd vdVarBB = p6.f.BB(ltVar);
                v7 v7Var = vdVarBB instanceof v7 ? (v7) vdVarBB : null;
                if (v7Var == null || !z13) {
                    v7Var = null;
                }
                if (kjVarV == null) {
                    kjVarV = v7Var != null ? new kg(v7Var.B()) : null;
                    if (kjVarV == null) {
                        kjVarV = ltVar.B;
                    }
                }
                p83.j jVarC10 = hVar.C9();
                lt ltVar2 = new lt(kjVarV, ltVar.C);
                if (ktVar2.JZ) {
                    z11 = z13 ? false : true;
                }
                hVar.BZ(((p84.b) jVarC10).set(iNextIndex2, (Object) kt.B(ktVar2, null, null, null, false, null, null, z11, null, null, false, false, false, false, false, ltVar2, 2096127)));
            }
            hVar.X(null);
            return;
        }
        if (ktVarBM != null) {
            strQ = ktVarBM.CG.B;
        } else {
            strQ = str;
            if (str == null) {
                strQ = g04.b8.Q(hVar);
            }
        }
        boolean z14 = d8Var instanceof d5;
        cv cvVar = cv.CH;
        byte b44 = 1;
        if (z14) {
            d5 d5Var = (d5) d8Var;
            kt ktVarDW2 = hVar.DW();
            String strCJ = hVar.CJ();
            if (d5Var.B && ktVarDW2 != null && strCJ == null) {
                C3(hVar);
            }
            dx dxVarC1 = hVar.C1();
            if (dxVarC1 == null) {
                dxVarC1 = dx.J;
            }
            k3 k3Var2 = strCJ != null ? (k3) fq.H(dxVarC1.B, strCJ) : null;
            boolean z15 = d5Var.B;
            if (z15 || ktVarDW2 == null || d5Var.D) {
                p52.b9 b9Var = p52.b9.CF;
                if (!z15 && ktVarDW2 != null) {
                    k3 k3Var3 = ktVarDW2.CG;
                    k3 k3Var4 = ktVarDW2.CF;
                    boolean z16 = true;
                    int i39 = -529;
                    if (k3Var4 != null) {
                        z16 = false;
                        i39 = -513;
                    } else {
                        k3Var4 = k3Var3;
                    }
                    k3 k3VarB = k3.B(k3Var4, null, null, null, 0, z16, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, i39, Integer.MAX_VALUE);
                    if (fq.B4(dxVarC1.B, k3VarB.B)) {
                        k3VarB = null;
                    }
                    if (k3VarB != null) {
                        f0.BL(hVar, p52.v.S(k3VarB), b9Var, k3VarB.B);
                    }
                    hVar.F7(hVar.D8().C(k3Var3.B));
                    f89.p.BW(hVar, k3Var3.B);
                    hVar.BS(new g00.c7((byte) 26));
                } else if (k3Var2 == null && ktVarDW2 == null) {
                    List listC = dxVarC1.C();
                    ListIterator listIterator2 = listC.listIterator(listC.size());
                    do {
                        objPrevious2 = null;
                        if (!listIterator2.hasPrevious()) {
                            break;
                        } else {
                            objPrevious2 = listIterator2.previous();
                        }
                    } while (((k3) objPrevious2).D != d0.CG);
                    k3 k3Var5 = (k3) objPrevious2;
                    if (k3Var5 != null && (p70.q.H(k3Var5.C(), "user_canceled") || p70.q.H(k3Var5.C(), "error"))) {
                        hVar.F7(hVar.D8().C(k3Var5.B));
                        hVar.BS(new g00.c7((byte) 27));
                    }
                } else if (k3Var2 == null) {
                    hVar.BS(new g00.c7((byte) 28));
                } else {
                    String str4 = k3Var2.B;
                    hVar.CL().M(str4, new cl((byte) 9));
                    f0.BL(hVar, p52.v.S(k3.B(k3Var2, null, null, null, 0, true, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -17, Integer.MAX_VALUE)), b9Var, null);
                    if (hVar instanceof g04.bc_) {
                        ((g04.bc_) hVar).T(null);
                    }
                    hVar.F7(hVar.D8().C(str4));
                    hVar.BS(new g00.c7((byte) 29));
                }
            } else {
                hVar.F7(hVar.D8().C(ktVarDW2.CG.B));
                hVar.BS(new g00.c7((byte) 25));
            }
        } else if (!(d8Var instanceof d7)) {
            if (z12) {
                d4 d4Var2 = (d4) d8Var;
                String str5 = d4Var2.B;
                if (str5 == null || (ktVarBN = BM(hVar, str5)) == null) {
                    ktVarBN = str != null ? BN(hVar, str) : null;
                    if (ktVarBN == null) {
                        ktVarBN = hVar.DW();
                    }
                }
                if (ktVarBN != null) {
                    Iterator it = hVar.BC().values().iterator();
                    while (true) {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                        tp tpVar3 = (tp) next;
                        if (!tpVar3.J() && p70.q.H(tpVar3.C, ktVarBN.CG.B)) {
                            break;
                        }
                    }
                    tpVar = (tp) next;
                } else {
                    Map.Entry entryL = g04.b8.L(hVar, g04.b8.Q(hVar));
                    tpVar = null;
                    if (entryL != null) {
                        tpVar = (tp) entryL.getValue();
                    }
                }
                if (tpVar != null && (k7VarF = tpVar.F()) != null) {
                    z = k7VarF.K2;
                }
                if (hVar.D8().C != null) {
                    String str6 = hVar.D8().C;
                    String str7 = null;
                    if (ktVarBN != null && (k3Var = ktVarBN.CG) != null) {
                        str7 = k3Var.B;
                    }
                    if (str6 == null) {
                        zEquals = true;
                        if (str7 != null) {
                            zEquals = false;
                        }
                    } else if (str7 != null) {
                        zEquals = str6.equals(str7);
                    } else {
                        zEquals = false;
                    }
                    if (zEquals) {
                        hVar.F7(hVar.D8().C(null));
                    }
                }
                hVar.BS(new g04.g(b44));
                tc tcVarV = hVar.V();
                if (tcVarV.equals(t8.CH)) {
                    strC = d4Var2.B;
                    if (strC == null) {
                        strC = null;
                        if (ktVarBN != null && (strC = ktVarBN.C()) == null) {
                            strC = ktVarBN.CG.B;
                        }
                    }
                    if (ktVarBN != null) {
                        f89.p.CR(hVar, kp.CH, ktVarBN.CG.B);
                    }
                    hVar.X(d4.B38(d4Var2, strC, z, 508));
                } else {
                    if (!(tcVarV instanceof t9) && !tcVarV.equals(tb.CH)) {
                        o80.k.X();
                        return;
                    }
                    if (d4Var2.B != null) {
                        if ((ktVarBN != null ? ktVarBN.CF : null) == null || z) {
                            strC = d4Var2.B;
                            if (strC == null) {
                                strC = null;
                                if (ktVarBN != null) {
                                    strC = ktVarBN.CG.B;
                                }
                            }
                            if (ktVarBN != null) {
                                f89.p.CR(hVar, kp.CH, ktVarBN.CG.B);
                            }
                            hVar.X(d4.B38(d4Var2, strC, z, 508));
                        } else {
                            cw cwVarV = b.V(d4Var2);
                            if ((cwVarV == null || (!(cwVarV instanceof f88.ct) && (!(cwVarV instanceof cq) || ((cq) cwVarV).C == null))) && tpVar != null) {
                                z8 = tpVar.D();
                            }
                            String str8 = ktVarBN.CG.B;
                            if (z8) {
                                cwVarV = cvVar;
                            }
                            boolean z17 = d4Var2.H;
                            boolean z18 = d4Var2.J;
                            p83.j jVarC11 = hVar.C9();
                            ListIterator listIterator3 = jVarC11.listIterator(((p52.b) jVarC11).B());
                            while (true) {
                                iNextIndex = -1;
                                if (!listIterator3.hasPrevious()) {
                                    break;
                                }
                                kw kwVar2 = (kw) listIterator3.previous();
                                if (kwVar2 instanceof kt) {
                                    kt ktVar3 = (kt) kwVar2;
                                    if (ktVar3.KB.XP() && p70.q.H(ktVar3.CG.B, str8) && ktVar3.CF != null) {
                                        iNextIndex = listIterator3.nextIndex();
                                        break;
                                    }
                                }
                            }
                            if (iNextIndex >= 0) {
                                Object obj2 = hVar.C9().get(iNextIndex);
                                obj2.getClass();
                                kt ktVar4 = (kt) obj2;
                                k3 k3Var6 = ktVar4.CF;
                                if (k3Var6 == null) {
                                    p99.d.Q("Required value was null.");
                                    return;
                                }
                                if (z18) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                    if (!ktVar4.JZ && !z17) {
                                        z10 = false;
                                    }
                                }
                                if (z10 || b5.BC(cwVarV)) {
                                    f75.q qVarCR = hVar.CR();
                                    ((cj) qVarCR.CG).setValue(Boolean.TRUE);
                                    if (qVarCR.B0()) {
                                        qVarCR.C0(false);
                                    }
                                }
                                hVar.BZ(((p84.b) hVar.C9()).set(iNextIndex, (Object) kt.B(ktVar4, null, null, null, false, null, null, z10, null, null, false, false, false, false, false, new lt(cwVarV, ktVar4.CP), 2096127)));
                                hVar.CL().J(p52.v.B1(new k32.d5(str8)));
                                f89.p.CL(hVar, p52.t.D9(new k32.d5[]{new k32.d5(str8), new k32.d5(k3Var6.B)}), new f73.s(k3Var6, (byte) 2));
                                f89.p.CS(hVar, ktVar4);
                            }
                            hVar.X(null);
                        }
                    } else {
                        strC = d4Var2.B;
                        if (strC == null) {
                            strC = null;
                            if (ktVarBN != null) {
                                strC = ktVarBN.CG.B;
                            }
                        }
                        if (ktVarBN != null) {
                            f89.p.CR(hVar, kp.CH, ktVarBN.CG.B);
                        }
                        hVar.X(d4.B38(d4Var2, strC, z, 508));
                    }
                }
            } else {
                hVar.BS(new g04.g(b));
                if (str != null) {
                    ktVarDW = BN(hVar, str);
                } else {
                    ktVarDW = hVar.DW();
                    if (ktVarDW == null) {
                        p83.j jVarC12 = hVar.C9();
                        ListIterator listIterator4 = jVarC12.listIterator(((p52.b) jVarC12).B());
                        while (true) {
                            objPrevious = null;
                            if (!listIterator4.hasPrevious()) {
                                break;
                            }
                            objPrevious = listIterator4.previous();
                            kw kwVar3 = (kw) objPrevious;
                            if ((kwVar3 instanceof kt) && p70.q.H(((kt) kwVar3).KB, lz.CH)) {
                                break;
                            }
                        }
                        ktVarDW = objPrevious instanceof kt ? (kt) objPrevious : null;
                    }
                }
                if (ktVarDW != null) {
                    f89.p.CR(hVar, kr.CH, ktVarDW.CG.B);
                }
            }
        }
        if (ktVarBM != null || str != null) {
            Collection collectionValues = hVar.BC().values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it2 = collectionValues.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        tp tpVar4 = (tp) it2.next();
                        if (!tpVar4.J()) {
                            if (strQ != null ? p70.q.H(tpVar4.C, strQ) : false) {
                                break;
                            }
                        }
                    }
                }
            }
            f60.b1.C(hVar, "send failure names a reply with no turn record of its own", new g59.b2[0]);
            return;
        }
        Map.Entry entryL2 = g04.b8.L(hVar, strQ);
        if (entryL2 == null || (tpVar2 = (tp) entryL2.getValue()) == null) {
            djVar = null;
        } else {
            dx dxVarBL = hVar.BL();
            ArrayList arrayListBL = g04.b8.BL(dxVarBL, tpVar2);
            ArrayList arrayList = new ArrayList();
            int size = arrayListBL.size();
            int i100 = 0;
            while (i100 < size) {
                Object obj3 = arrayListBL.get(i100);
                i100++;
                p52.b7.BB(arrayList, hVar.getText().B(((k32.d5) obj3).B));
            }
            int size2 = arrayList.size();
            int size3 = arrayList.size();
            int i101 = 0;
            while (i101 < size3) {
                Object obj4 = arrayList.get(i101);
                i101++;
                i = ((kc) obj4).C().C + i;
            }
            k3 k3Var7 = (k3) fq.H(dxVarBL.B, tpVar2.C);
            String strC2 = k3Var7 != null ? k3Var7.C() : null;
            int size4 = dxVarBL.C().size();
            Iterator it3 = dxVarBL.C().iterator();
            while (it3.hasNext()) {
                Iterator<E> it4 = hVar.getText().B(((k3) it3.next()).B).iterator();
                int i102 = 0;
                while (it4.hasNext()) {
                    i102 += ((kc) it4.next()).C().C;
                }
                i24 += i102;
            }
            djVar = new dj(strC2, size2, i, size4, i24);
        }
        if (z14) {
            d5 d5Var2 = (d5) d8Var;
            if (d5Var2.B) {
                if (p70.q.H(d4Var != null ? d4Var.F : null, cvVar)) {
                    llVar = ln.CH;
                } else {
                    llVar = new ll(d8Var);
                }
            } else {
                llVar = new lm(d5Var2);
            }
        } else {
            if (p70.q.H(d4Var != null ? d4Var.F : null, cvVar)) {
                llVar = ln.CH;
            } else {
                llVar = new ll(d8Var);
            }
        }
        g04.b8.D(hVar, llVar, b3Var.B, strQ);
        Map.Entry entryL3 = g04.b8.L(hVar, strQ);
        if (entryL3 != null) {
            if (((tp) entryL3.getValue()).BJ == null || !((iT = g6.T(d8Var)) == -1 || iT == 0)) {
                hVar.B3(hVar.BC().BB(entryL3.getKey(), tp.B((tp) entryL3.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, d8Var, Long.valueOf(b3Var.B), Long.valueOf(b3Var.C), b3Var.D, djVar, null, null, null, null, null, -1, 63551)));
                return;
            }
            return;
        }
        byte b56 = 0;
        if (!z12) {
            b56 = 1;
            if (!z14) {
                b56 = 2;
                if (!(d8Var instanceof d6)) {
                    b56 = -2;
                    if (d8Var instanceof d7) {
                        b56 = 3;
                    }
                }
            }
        }
        if (b56 == -1) {
            o80.k.X();
            return;
        }
        if (b56 == 0) {
            mVar = new g59.m("AbandonedSend");
        } else if (b56 != 1) {
            mVar = b56 != 2 ? new g59.m("Unrecoverable") : new g59.m("TurnRejected");
        } else {
            mVar = new g59.m("Dropped");
        }
        f60.b1.C(hVar, "turn failure found no open record", g04.b.BC("failure", mVar));
    }

    public static final boolean B2(d04 d04Var) {
        if (d04Var instanceof b01) {
            b01 b01Var = (b01) d04Var;
            if (b01Var.LF && b01Var.LJ == null) {
                return true;
            }
        }
        if (f1.B8(d04Var) || f1.BT(d04Var)) {
            return false;
        }
        if (d04Var instanceof b01) {
            b01 b01Var2 = (b01) d04Var;
            if (b01Var2.KM || p70.q.H(b01Var2.KL, "<synthetic>")) {
                return false;
            }
        }
        return true;
    }

    public static jz B3() {
        return jz.JX;
    }

    public static final boolean B4(d27.d dVar) {
        if (!BG(dVar)) {
            return false;
        }
        if (!(dVar instanceof d27.b)) {
            return true;
        }
        d27.b bVar = (d27.b) dVar;
        com.anthropic.claude.api.errors.b bVar2 = bVar.CG;
        if (bVar.CF != 403) {
            return true;
        }
        String strW = bVar2.W();
        if (strW != null && strW.length() != 0) {
            return false;
        }
        String strD = bVar2.D();
        return strD == null || strD.length() == 0;
    }

    public static final String B5(f88.v vVar) {
        f88.bd bdVar = vVar.C;
        f88.bb bbVar = vVar.B.F;
        if (bbVar == null) {
            o80.k.X();
            return null;
        }
        if (bbVar instanceof f88.z) {
            return bdVar.H();
        }
        if ((bbVar instanceof f88.x) && (((f88.x) bbVar).B instanceof dk)) {
            return bdVar.H();
        }
        return null;
    }

    public static final boolean B6(hr hrVar) {
        if (hrVar instanceof dh) {
            return ((dh) hrVar).D instanceof f88.df;
        }
        return ((hrVar instanceof hn) && ((hn) hrVar).B2) ? false : true;
    }

    public static String B7(String str, String str2, int i) {
        if (k33.b1.L(str) + 2 + k33.b1.L(str2) <= i) {
            return ss.N(str, "\n\n", str2);
        }
        String str3 = p79.b5.C5((String) p52.b2.CC(p79.x.D8(str)), ">", false) ? "> …" : "…";
        int iL = i - k33.b1.L(str2);
        return iL + (-8) <= 0 ? ss.N(str3, "\n\n", T(str2, i - 8)) : ss.N(V(str, iL, str3), "\n\n", str2);
    }

    public static final j6.w B8(j6.w wVar, final g97.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1622258165);
        final byte b = 0;
        if (bVar == null) {
            bfVar.Z(false);
            return wVar;
        }
        final Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = d37.b5.M(bfVar);
        }
        int i24 = (i & 112) ^ 48;
        boolean z = true;
        if ((i24 <= 32 || !bfVar.L(bVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean zN = bfVar.N(objBV) | z;
        Object objBV2 = bfVar.BV();
        if (zN || objBV2 == bsVar) {
            objBV2 = new p69.g() { // from class: g97.c
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b44 = b;
                    Object obj2 = objBV;
                    b bVar2 = bVar;
                    switch (b44) {
                        case 0:
                            return new f39.j(bVar2, obj2, (byte) 21);
                        default:
                            k2.f fVarQ = bv.Q((bh) obj);
                            if (!q.H(bVar2.B.get(obj2), fVarQ)) {
                                bVar2.B.put(obj2, fVarQ);
                            }
                            return b2.B;
                    }
                }
            };
            bfVar.CQ(objBV2);
        }
        h9.j.H(bVar, objBV, (p69.g) objBV2, bfVar);
        boolean z8 = true;
        if ((i24 <= 32 || !bfVar.L(bVar)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean zN2 = bfVar.N(objBV) | z8;
        Object objBV3 = bfVar.BV();
        if (zN2 || objBV3 == bsVar) {
            final byte b44 = 1;
            objBV3 = new p69.g() { // from class: g97.c
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b410 = b44;
                    Object obj2 = objBV;
                    b bVar2 = bVar;
                    switch (b410) {
                        case 0:
                            return new f39.j(bVar2, obj2, (byte) 21);
                        default:
                            k2.f fVarQ = bv.Q((bh) obj);
                            if (!q.H(bVar2.B.get(obj2), fVarQ)) {
                                bVar2.B.put(obj2, fVarQ);
                            }
                            return b2.B;
                    }
                }
            };
            bfVar.CQ(objBV3);
        }
        j6.w wVarR = m1.x.R(wVar, (p69.g) objBV3);
        bfVar.Z(false);
        return wVarR;
    }

    public static final f17.b B9(gv gvVar, bm5 bm5Var, zq zqVar, g12.j jVar, c68.b1 b1Var, fz fzVar, f34.d0 d0Var, f16.f0 f0Var, com.anthropic.claude.code.remote.stores.b bVar) {
        return new f17.b(gvVar, g12.f.B(jVar), b1Var, fzVar, d0Var, new f17.f(f0Var, f16.f0.class, "peekIsCodeProjectsEnabled", "getPeekIsCodeProjectsEnabled()Z", 0, (byte) 0), new f17.c(bm5Var, (byte) 0), new j8((Object) bm5Var, (p58.f) null, (byte) 9), new bj2(zqVar, gvVar, (byte) 16), new c50(bVar, gvVar, (byte) 23), new f17.c(bm5Var, (byte) 1));
    }

    public static final boolean BB(d04 d04Var, String str) {
        if (!(d04Var instanceof j18.bm5)) {
            return false;
        }
        bm6 bm6Var = ((j18.bm5) d04Var).K2;
        return p70.q.H(bm6Var != null ? bm6Var.B : null, str);
    }

    public static final boolean BC(d59 d59Var) {
        if (d59Var.S != null) {
            return false;
        }
        p79.v vVar = df4.B;
        return p70.q.H(d59Var.T, "web_claude_ai") || p70.q.H(d59Var.T, "desktop_app") || p70.q.H(d59Var.T, "ios") || p70.q.H(d59Var.T, "android");
    }

    public static final boolean BD(Throwable th) {
        boolean z;
        boolean zB;
        Object lVar;
        Iterator it = g59.q.B(th).iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Throwable th2 = (Throwable) it.next();
            zB = false;
            if (th2.getClass().getName().equals("android.system.ErrnoException")) {
                try {
                    lVar = Integer.valueOf(th2.getClass().getField("errno").getInt(th2));
                } catch (Throwable th3) {
                    lVar = new p51.l(th3);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                Integer num = (Integer) lVar;
                if (num != null && num.intValue() == 28) {
                    zB = true;
                }
            } else if (th2 instanceof FileSystemException) {
                zB = g59.t.B(((FileSystemException) th2).getReason());
            } else if (th2 instanceof kotlin.io.FileSystemException) {
                zB = g59.t.B(((kotlin.io.FileSystemException) th2).CF);
            } else if (th2 instanceof IOException) {
                zB = g59.t.B(th2.getMessage());
            }
            z = true;
        } while (!zB);
        return z;
    }

    public static final boolean BF(String str) {
        Uri uriC7 = C7(str);
        if (!p70.q.H(uriC7.getAuthority(), "com.android.providers.media.photopicker")) {
            if (p70.q.H(uriC7.getAuthority(), "media")) {
                List<String> pathSegments = uriC7.getPathSegments();
                pathSegments.getClass();
                String str2 = (String) p52.b2.C3(pathSegments);
                if (str2 == null || !p79.b5.C5(str2, "picker", false)) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean BG(d27.d dVar) {
        if (!(dVar instanceof d27.b)) {
            return false;
        }
        d27.b bVar = (d27.b) dVar;
        com.anthropic.claude.api.errors.b bVar2 = bVar.CG;
        int i = bVar.CF;
        if (400 > i || i >= 500 || i == 401 || i == 408 || i == 429 || c98.n.H(bVar2) || (bVar2 instanceof ClaudeApiError$ServerError)) {
            return false;
        }
        if (!(bVar2 instanceof ClaudeApiError$AuthError)) {
            return true;
        }
        c98.b bVar3 = ((ClaudeApiError$AuthError) bVar2).D;
        return (bVar3 == c98.b.ACCOUNT_SESSION_INVALID || bVar3 == c98.b.ACCOUNT_NEEDS_VERIFICATION) ? false : true;
    }

    public static final boolean BH(d27.d dVar) {
        if (!(dVar instanceof d27.b)) {
            return false;
        }
        d27.b bVar = (d27.b) dVar;
        int i = bVar.CF;
        return (i == 400 || i == 404) && p70.q.H(bVar.CG.R(), "message_not_found");
    }

    public static final boolean BJ(dm dmVar, g04.bf bfVar, f74.h hVar, g59.m mVar) {
        ch6 ch6VarC;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        if (jcVar.K().get(Long.valueOf(hVar.D)) != hVar) {
            return false;
        }
        jcVar.CT.setValue(jcVar.K().remove((Object) Long.valueOf(hVar.D)));
        com.anthropic.claude.conversation.bardhub.sends.b.B3(dmVar, bfVar, hVar.D);
        f75.b2 b2Var = (f75.b2) ((HashMap) dmVar.LP.CN).get(Long.valueOf(hVar.D));
        boolean z = b2Var != null;
        if (z) {
            bfVar.D(new f62.gv(p52.v.S(Long.valueOf(hVar.D))));
        }
        if ((b2Var == null || b2Var.C != 0) && !dmVar.M0 && (ch6VarC = hVar.C()) != null) {
            com.anthropic.claude.conversation.bardhub.sends.b.B3(dmVar, bfVar, com.anthropic.claude.conversation.bardhub.sends.b.B5(dmVar, bfVar, ch6VarC, null, null, false, false, false, 0L, false, 2044).B);
        }
        dmVar.F9("hub ask ended", g04.b.BC("ask", hVar.B), new g59.b2("version", Long.valueOf(hVar.D)), g04.b.BC("how", mVar), new g59.b2("waited_ms", Long.valueOf(((Number) dmVar.K1.invoke()).longValue() - hVar.F)), new g59.b2("withdrawn", Boolean.valueOf(z)));
        return true;
    }

    public static final String BK(String str, String str2) {
        return (BF(str) && p79.x.F5(str2, '.', str2).equals(C7(str).getLastPathSegment())) ? "IMG_".concat(str2) : str2;
    }

    public static final f34.p BL(j10.fz fzVar, g12.j jVar, c68.b1 b1Var) {
        return new f34.p(fzVar, jVar, new d48.dd(b1Var, (byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kt BM(g04.h hVar, String str) {
        Object objPrevious;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                m0Var.getClass();
                if (!(m0Var instanceof ks) && p70.q.H(ktVar.D(), str)) {
                    break;
                }
            }
        }
        if (objPrevious instanceof kt) {
            return (kt) objPrevious;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kt BN(g04.h hVar, String str) {
        Object objPrevious;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                m0Var.getClass();
                if (!(m0Var instanceof ks) && p70.q.H(ktVar.CG.B, str)) {
                    break;
                }
            }
        }
        if (objPrevious instanceof kt) {
            return (kt) objPrevious;
        }
        return null;
    }

    public static final long BP(m1.bh bhVar) {
        long jBK = bhVar.BK(0L);
        k2.d dVar = new k2.d(jBK);
        if (((((jBK & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0) {
            dVar = null;
        }
        return dVar != null ? dVar.B : bhVar.BT(0L);
    }

    public static final ArrayList BQ(boolean z, cc ccVar, boolean z8) {
        fn fnVarBR;
        b45 b45Var = b45.CH;
        b45 b45Var2 = b45.CG;
        b45 b45Var3 = b45.CF;
        List<b45> listT = z ? p52.v.T(b45Var3, b45.CJ, b45Var2, b45Var) : p52.v.T(b45Var, b45Var3, b45Var2);
        ArrayList arrayList = new ArrayList();
        for (b45 b45Var4 : listT) {
            int iOrdinal = b45Var4.ordinal();
            if (iOrdinal == 0) {
                fnVarBR = z ? BR(z8, b45Var4, R.string._0_resource_name_obfuscated_res_0x7f1406dc, R.string._0_resource_name_obfuscated_res_0x7f1406db) : BR(z8, b45Var4, R.string._0_resource_name_obfuscated_res_0x7f1406d9, R.string._0_resource_name_obfuscated_res_0x7f1406d7);
            } else if (iOrdinal != 1) {
                fnVarBR = null;
                if (iOrdinal == 2) {
                    int iOrdinal2 = ccVar.ordinal();
                    if (iOrdinal2 == 0) {
                        fnVarBR = new fn(true, b45Var4, R.string._0_resource_name_obfuscated_res_0x7f1406de, R.string._0_resource_name_obfuscated_res_0x7f1406dd);
                    } else if (iOrdinal2 != 1) {
                        fnVarBR = new fn(false, b45Var4, R.string._0_resource_name_obfuscated_res_0x7f1406de, R.string._0_resource_name_obfuscated_res_0x7f1406df);
                    }
                } else if (iOrdinal == 3) {
                    fnVarBR = BR(z8, b45Var4, R.string._0_resource_name_obfuscated_res_0x7f1406d9, R.string._0_resource_name_obfuscated_res_0x7f1406d8);
                }
            } else {
                fnVarBR = BR(z8, b45Var4, R.string._0_resource_name_obfuscated_res_0x7f1406e2, R.string._0_resource_name_obfuscated_res_0x7f1406e1);
            }
            if (fnVarBR != null) {
                arrayList.add(fnVarBR);
            }
        }
        return arrayList;
    }

    public static final fn BR(boolean z, b45 b45Var, int i, int i24) {
        if (z) {
            i24 = R.string._0_resource_name_obfuscated_res_0x7f1406e0;
        }
        return new fn(!z, b45Var, i, i24);
    }

    public static final g72.p BS(Uri uri) {
        String authority = uri.getAuthority();
        if (authority != null) {
            int iD3 = p79.x.D3(authority, '@', 0, 6);
            String strSubstring = authority.substring(iD3 + 1);
            if (strSubstring.length() != 0) {
                if (iD3 < 0) {
                    return new g72.p(null, strSubstring);
                }
                String strSubstring2 = authority.substring(0, iD3);
                for (int i = 0; i < strSubstring2.length(); i++) {
                    char cCharAt = strSubstring2.charAt(i);
                    if ('0' <= cCharAt && cCharAt < ':') {
                    }
                }
                Integer numC7 = p79.b5.C7(strSubstring2, 10);
                if (numC7 != null) {
                    return new g72.p(numC7, strSubstring);
                }
            }
        }
        return null;
    }

    public static final int BT(int[] iArr, int i, int i24, int i39) {
        if (i39 < 0) {
            return 0;
        }
        return (iArr[i + i39] >> i24) & 1023;
    }

    public static final void BV(int i, int i24, int i39, int i100, int[] iArr) {
        int i101 = i + i39;
        iArr[i101] = (iArr[i101] & (~(1023 << i24))) | (p76.v.K(i100, 0, 1023) << i24);
    }

    public static final cw BW(db dbVar) {
        tp tpVar;
        Map.Entry entryL = g04.b8.L(dbVar, g04.b8.Q(dbVar));
        d8 d8Var = (entryL == null || (tpVar = (tp) entryL.getValue()) == null) ? null : tpVar.BJ;
        d5 d5Var = d8Var instanceof d5 ? (d5) d8Var : null;
        if (d5Var != null) {
            return d5Var.C;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0035  */
    public static final f55.b BX(d08.c6 c6Var, String str, String str2, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        String str3 = c6Var.B;
        String strB1 = io.sentry.config.b.B1(c6Var);
        boolean zL = bfVar.L(io.sentry.config.b.B2(c6Var)) | bfVar.L(str3) | bfVar.L(strB1);
        if (((i & 896) ^ 384) <= 256 || !bfVar.L(str2)) {
            z = (i & 384) == 256;
        }
        boolean z8 = zL | z;
        boolean z10 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(str)) && (i & 48) != 32) {
            z10 = false;
        }
        boolean z11 = z10 | z8;
        Object objBV = bfVar.BV();
        if (z11 || objBV == h9.l.B) {
            objBV = new f55.b(c6Var.B, str2, io.sentry.config.b.B1(c6Var), io.sentry.config.b.B2(c6Var), str, (c68.b1) b2Var.G(c68.b1.class, null), (d08.bb) b2Var.G(d08.bb.class, null), ((dg) b2Var.G(dg.class, null)).B, (g12.z) b2Var.G(g12.z.class, null), (k08.bk) b2Var.G(k08.bk.class, null), (g12.j) b2Var.G(g12.j.class, null));
            bfVar.CQ(objBV);
        }
        return (f55.b) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    public static final f26.b4 BZ(f34.b3 b3Var, String str, l01.bd bdVar, h9.m mVar, int i, int i24) {
        boolean z;
        if ((i24 & 4) != 0) {
            bdVar = (l01.bd) ((h9.bf) mVar).Q(l01.bf.B);
        }
        g16.b2 b2VarB = g17.b.B(mVar);
        p70.h hVarB = p70.b8.B(f26.b4.class);
        p51.k kVar = new p51.k(p70.b8.B(f26.b4.class), str);
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(b3Var)) {
            z = (i & 6) == 4;
        }
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !((h9.bf) mVar).L(str)) && (i & 48) != 32) {
            z8 = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        return (f26.b4) l01.b.Q(hVarB, kVar, bdVar, (p69.g) g51.r.C(bfVar, bfVar.N(b2VarB) | z | z8, new f19.hr(b3Var, str, b2VarB, (byte) 8)), bfVar, 0);
    }

    public static final void C(f55.b bVar, p69.b bVar2, p69.b bVar3, h9.m mVar, int i) {
        String strB7;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-959189069);
        int iGB = g51.d.GB(bfVar, bVar3, i, g51.d.G7(bfVar, bVar2, i, g51.d.F(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            i3.b.K(bVar.CG, (p69.j) g51.r.C(bfVar, g51.r.D(iGB, 32), new d52.bm(bVar2, (byte) 5)), bfVar, 0);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14117d, new Object[]{bVar.CL}, bfVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14117c, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412d0, bfVar);
            boolean zM8 = bVar.M8();
            boolean zDF = bVar.DF();
            d27.d dVarG = bVar.G();
            if (dVarG == null) {
                bfVar.CD(-783432202);
                bfVar.Z(false);
                strB7 = null;
            } else {
                bfVar.CD(1637295979);
                strB7 = fc.B7(dVarG, bfVar);
                bfVar.Z(false);
            }
            g86.bj bjVar = g86.bj.CH;
            d2.R(strT, strS, strS2, bjVar, (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iGB, 4), new cz(0, bVar, null, "", "53a43711953d", 0, (byte) 1))), bVar3, null, null, null, zM8, zDF, strB7, null, null, false, null, null, false, null, false, false, bfVar, ((iGB << 9) & 458752) | 3072, 0, 0, 4190656);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ff(bVar, bVar2, bVar3, i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01f6  */
    public static final gc C0(jf jfVar, p69.g gVar, h9.m mVar) {
        boolean z;
        c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, mVar);
        f36.j8 j8Var = new f36.j8(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140434, mVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140435, mVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140433, mVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140436, mVar));
        boolean zL = ((h9.bf) mVar).L(jfVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = new k73.d6();
            bfVar.CQ(objBV);
        }
        k73.d6 d6Var = (k73.d6) objBV;
        j4 j4VarCF = jfVar.CF();
        boolean zL2 = bfVar.L(j4VarCF != null ? j4VarCF.B : null) | bfVar.L(j4VarCF != null ? j4VarCF.C : null) | bfVar.L(j8Var);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == bsVar) {
            objBV2 = null;
            if (j4VarCF != null) {
                jk jkVarB = jm.B(j4VarCF.C);
                ArrayList arrayListD = jm.D(jkVarB);
                k73.ct ctVarF = jm.F(jkVarB, j8Var.B, j8Var.C, j8Var.D);
                pf pfVar = j4VarCF.B;
                objBV2 = new k73.cr(f08.b.CN(new jg(pfVar.B, pfVar.C, pfVar.D, null, 8)), arrayListD, ctVarF);
            }
            bfVar.CQ(objBV2);
        }
        k73.cr crVar = (k73.cr) objBV2;
        if (j4VarCF == null || !j4VarCF.D) {
            crVar = null;
        }
        pd pdVarC7 = jfVar.C7();
        boolean zL3 = bfVar.L(pdVarC7) | bfVar.L(j8Var);
        Object objBV3 = bfVar.BV();
        if (zL3 || objBV3 == bsVar) {
            objBV3 = null;
            if (pdVarC7 != null) {
                jk jkVarB2 = jm.B(pdVarC7);
                objBV3 = jm.D(jkVarB2);
                jm.F(jkVarB2, j8Var.B, j8Var.C, j8Var.D);
            }
            bfVar.CQ(objBV3);
        }
        List list = (List) objBV3;
        boolean zM7 = jfVar.M7();
        Object objBV4 = bfVar.BV();
        if (objBV4 == bsVar) {
            objBV4 = h9.j.B0(bfVar);
            bfVar.CQ(objBV4);
        }
        p90.b8 b8Var = (p90.b8) objBV4;
        boolean zL4 = bfVar.L(jfVar);
        Object objBV5 = bfVar.BV();
        if (zL4 || objBV5 == bsVar) {
            objBV5 = h9.j.BH(null);
            bfVar.CQ(objBV5);
        }
        c6 c6Var = (c6) objBV5;
        boolean zL5 = bfVar.L(jfVar);
        Object objBV6 = bfVar.BV();
        if (zL5 || objBV6 == bsVar) {
            objBV6 = h9.j.BH(null);
            bfVar.CQ(objBV6);
        }
        c6 c6Var2 = (c6) objBV6;
        c6 c6VarBS = h9.j.BS(j8Var, bfVar);
        h9.j.L(bfVar, jfVar, (p69.j) g51.r.C(bfVar, bfVar.N(gVar), new c86.s(gVar, (byte) 29)));
        boolean zL6 = bfVar.L(jfVar);
        Object objBV7 = bfVar.BV();
        if (zL6 || objBV7 == bsVar) {
            objBV7 = jfVar.H5();
            bfVar.CQ(objBV7);
        }
        String str = (String) objBV7;
        String strH5 = jfVar.H5();
        h9.j.P(jfVar, strH5, (p69.j) g51.r.C(bfVar, bfVar.L(strH5) | bfVar.L(str) | bfVar.L(d6Var) | bfVar.L(c6Var) | bfVar.L(c6Var2) | bfVar.N(b8Var) | bfVar.N(gVar) | bfVar.L(jfVar) | bfVar.L(c6VarBS), new l5(strH5, str, d6Var, b8Var, c6Var, c6Var2, gVar, jfVar, c6VarBS)), bfVar);
        h9.j.N(jfVar, Boolean.valueOf(zM7), crVar, (p69.j) g51.r.C(bfVar, bfVar.M(zM7) | bfVar.L(d6Var) | bfVar.L(crVar), new cn4(zM7, d6Var, crVar)), bfVar);
        h9.j.P(jfVar, j4VarCF != null ? Boolean.valueOf(j4VarCF.D) : null, (p69.j) g51.r.C(bfVar, bfVar.N(j4VarCF) | bfVar.L(d6Var), new f11.c6(j4VarCF, d6Var, (byte) 29)), bfVar);
        if (p70.q.H((jd) c6Var2.getValue(), f33.jc.CH)) {
            z = jfVar.K7() ? false : true;
        }
        h9.j.P(jfVar, Boolean.valueOf(z), (p69.j) g51.r.C(bfVar, bfVar.M(z) | bfVar.L(c6Var) | bfVar.L(d6Var) | bfVar.L(c6Var2) | bfVar.N(b8Var) | bfVar.N(gVar) | bfVar.L(jfVar) | bfVar.L(c6VarBS), new k5(jfVar, c6Var, c6Var2, c6VarBS, d6Var, gVar, b8Var, z)), bfVar);
        boolean zL7 = bfVar.L(list) | bfVar.L(j8Var.F) | bfVar.L(d6Var) | bfVar.L(b1Var);
        Object objBV8 = bfVar.BV();
        if (zL7 || objBV8 == bsVar) {
            objBV8 = new k73.cv(d6Var, new kq((Object) b1Var, (Object) b8Var, (Object) c6Var, (Object) c6Var2, (Object) gVar, (Object) jfVar, (Object) d6Var, (Object) c6VarBS, (byte) 3), new b00((byte) 28), j8Var.F, list);
            bfVar.CQ(objBV8);
        }
        k73.cv cvVar = (k73.cv) objBV8;
        boolean zL8 = bfVar.L(jfVar);
        Object objBV9 = bfVar.BV();
        if (zL8 || objBV9 == bsVar) {
            objBV9 = new sl((Object) d6Var, (Object) c6Var, (Object) b8Var, (Object) c6Var2, (Object) gVar, (Object) jfVar, (Object) c6VarBS, (byte) 14);
            bfVar.CQ(objBV9);
        }
        p69.b bVar = (p69.b) objBV9;
        k73.dk dkVarHC = jfVar.HC();
        if ((dkVarHC instanceof k73.dj) && zM7) {
            dkVarHC = new k73.dj(((k73.dj) dkVarHC).B, cvVar);
        }
        boolean zL9 = bfVar.L(dkVarHC) | bfVar.L(bVar);
        Object objBV10 = bfVar.BV();
        if (zL9 || objBV10 == bsVar) {
            objBV10 = new gc(dkVarHC, bVar);
            bfVar.CQ(objBV10);
        }
        return (gc) objBV10;
    }

    public static final void C1(jf jfVar, c6 c6Var, c6 c6Var2, c6 c6Var3, k73.d6 d6Var, p69.g gVar, p90.b8 b8Var, boolean z) {
        p90.c7 c7Var = (p90.c7) c6Var.getValue();
        byte b = 0;
        if (c7Var != null) {
            c7Var.J(null);
        }
        c6Var2.setValue(null);
        if (z) {
            p90.b9.BF(b8Var, null, 0, new l6(gVar, b), 3);
        }
        c6Var.setValue(p90.b9.BF(b8Var, null, 0, new mm((Object) jfVar, z, (Object) d6Var, (Object) c6Var2, (Object) c6Var3, (byte) 7), 3));
    }

    public static final void C2(g59.m mVar, Throwable th) {
        SilentException.B(new SilentException(mVar + " could not be left: " + i3.b.B4(th)), null, null, 7);
    }

    public static final void C3(g04.h hVar) {
        kt ktVarDW = hVar.DW();
        if (ktVarDW == null) {
            return;
        }
        f89.p.CR(hVar, kp.CH, ktVarDW.CG.B);
    }

    public static final void C4(PendingIntent pendingIntent, NotificationAnswerActivity notificationAnswerActivity) throws PendingIntent.CanceledException {
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = null;
        if (i >= 34) {
            bundle = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(i >= 36 ? 4 : 1).toBundle();
        }
        pendingIntent.send(notificationAnswerActivity, 0, null, null, null, null, bundle);
    }

    public static final ArrayList C5(List list, String str) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Object obj : list) {
            if (z) {
                arrayList.add(obj);
            } else {
                d04 d04Var = (d04) obj;
                if (d04Var instanceof bm2) {
                    bm6 bm6Var = ((bm2) d04Var).K2;
                    if (p70.q.H(bm6Var != null ? bm6Var.B : null, str)) {
                        arrayList.add(obj);
                        z = true;
                    }
                }
            }
        }
        return arrayList;
    }

    public static final void C6(f94.cl clVar, long j) {
        g04.f fVar = clVar.B;
        kt ktVarDW = fVar.DW();
        String str = ktVarDW != null ? ktVarDW.CG.B : null;
        g04.b8.D(clVar, ln.CH, j, str);
        C3(clVar);
        Map.Entry entryL = g04.b8.L(clVar, str);
        if (entryL != null) {
            clVar.B3(fVar.BC().BB(entryL.getKey(), tp.B((tp) entryL.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, Long.valueOf(j), null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -134217729, 65535)));
        }
    }

    public static final Uri C7(String str) {
        Uri uri = Uri.parse(str);
        uri.getClass();
        return uri;
    }

    public static final cw C8(Throwable th) {
        if (th instanceof ServerSentEventError) {
            return new f88.ct(((ServerSentEventError) th).CF, false, 14);
        }
        return th instanceof ServerSentEventException ? new cs(((ServerSentEventException) th).CF) : new cq(th, null, null, null, 14);
    }

    public static final String C9(Uri uri) {
        String string = uri.toString();
        string.getClass();
        return string;
    }

    public static final String CB(db dbVar) {
        k3 k3Var;
        kt ktVarDW = dbVar.DW();
        if (ktVarDW == null || (k3Var = ktVarDW.CF) == null) {
            return null;
        }
        if (!k3Var.M || !p70.q.H(dbVar.F0(), gt.CH)) {
            k3Var = null;
        }
        if (k3Var != null) {
            return k3Var.B;
        }
        return null;
    }

    public static final OkHttpClient CC(OkHttpClient okHttpClient, q20.bf bfVar) {
        q20.bn bnVarC = okHttpClient.C();
        byte b = 1;
        bnVarC.L = true;
        bnVarC.M = false;
        ArrayList arrayList = bnVarC.D;
        arrayList.add(0, new f78.bc_(b));
        arrayList.add(1, new d94.r("fetched/media", b));
        f47.w wVar = new f47.w(bfVar, (byte) 0);
        ArrayList arrayList2 = bnVarC.F;
        arrayList2.add(0, wVar);
        arrayList2.add(wVar);
        return new OkHttpClient(bnVarC);
    }

    public static final bt CD(h3 h3Var, boolean z, boolean z8, boolean z10, d03 d03Var, List list, String str, boolean z11) {
        if (z) {
            return null;
        }
        if (!h3Var.C() && !z8 && !z10) {
            return null;
        }
        if (d03Var == null || d03Var.Q) {
            d03Var = null;
        }
        if (d03Var == null && h3Var.D() && !z10) {
            return null;
        }
        String str2 = null;
        if (d03Var != null) {
            if (d03Var.K()) {
                d03Var = null;
            }
            if (d03Var != null) {
                str2 = d03Var.B;
            }
        }
        if (str2 == null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d05 d05Var = (d05) it.next();
                if (d75.BD(d05Var)) {
                    return null;
                }
                if ((str != null ? p70.q.H(d05Var.B, str) : false) && (d05Var.B0 instanceof tf)) {
                    return null;
                }
            }
        }
        return new bt(str2, z11);
    }

    public static final void D(p69.j jVar, p69.j jVar2, h01.b3 b3Var, float f, j6.f fVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2055094396);
        int i24 = i & 6;
        e4.dh dhVar = e4.dh.B;
        int i39 = i;
        if (i24 == 0) {
            i39 = (bfVar.L(dhVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(jVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(jVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.L(b3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.H(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= bfVar.L(fVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= bfVar.N(dVar) ? 1048576 : 524288;
        }
        if (bfVar.C1((599187 & i39) != 599186, i39 & 1)) {
            boolean zH = p70.q.H(b3Var, h01.b2.CH);
            j6.s sVar = j6.s.CF;
            if (zH) {
                bfVar.CD(-1441336236);
                if (jVar != null) {
                    bfVar.CD(-1441307716);
                    jVar.invoke(bfVar, Integer.valueOf((i39 >> 3) & 14));
                    e4.q.F(dn.B2(sVar, f), bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1441205850);
                    bfVar.Z(false);
                }
                g51.h.B(bfVar, dhVar.C(sVar, 1.0f, true), e4.z.D(j6.c.CF, false));
                fq.W((i39 >> 18) & 14, dVar, bfVar, true);
                if (jVar2 != null) {
                    bfVar.CD(-1441090530);
                    e4.q.F(dn.B2(sVar, f), bfVar);
                    h0.ct.B1((i39 >> 6) & 14, jVar2, bfVar, false);
                } else {
                    bfVar.CD(-1440990586);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                if (!(b3Var instanceof h01.b1)) {
                    throw d37.b5.W(-739232726, false, bfVar);
                }
                bfVar.CD(-1440918852);
                h01.b1 b1Var = (h01.b1) b3Var;
                x.F(jVar2, dhVar.C(sVar, 1.0f, true), b1Var.CF, 0.0f, f, 0.0f, fVar, null, null, b1Var.CG, false, jVar, null, i9.k.G(-985294048, new hc(dVar, (byte) 29), bfVar), bfVar, ((i39 >> 6) & 14) | (57344 & i39) | ((i39 << 3) & 3670016), (i39 & 112) | 3072, 5544);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b26((Object) jVar, (Object) jVar2, (Object) b3Var, f, (Object) fVar, (Object) dVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    public static final void F(final p69.j jVar, final j6.w wVar, final float f, final e4.cz czVar, final p69.j jVar2, final j6.f fVar, final float f22, final h01.b3 b3Var, final i9.d dVar, h9.m mVar, final int i, final int i24) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-603741173);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.N(jVar) ? 4 : 2) | i;
        }
        int i101 = i24 & 2;
        if (i101 != 0) {
            i100 |= 48;
        } else if ((i & 48) == 0) {
            i100 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i24 & 4) == 0) {
                i39 = bfVar.H(f) ? 256 : 128;
            }
            i100 |= i39;
        }
        if ((i & 3072) == 0) {
            i100 |= bfVar.L(czVar) ? 2048 : 1024;
        }
        int i102 = i24 & 16;
        if (i102 != 0) {
            i100 |= 24576;
        } else if ((i & 24576) == 0) {
            i100 |= bfVar.N(jVar2) ? 16384 : 8192;
        }
        int i103 = i24 & 32;
        if (i103 != 0) {
            i100 |= 196608;
        } else if ((196608 & i) == 0) {
            i100 |= bfVar.L(fVar) ? 131072 : 65536;
        }
        int i104 = i24 & 64;
        if (i104 != 0) {
            i100 |= 1572864;
        } else if ((1572864 & i) == 0) {
            i100 |= bfVar.H(f22) ? 1048576 : 524288;
        }
        int i105 = i24 & 128;
        if (i105 != 0) {
            i100 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i100 |= bfVar.L(b3Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i100 |= bfVar.N(dVar) ? 67108864 : 33554432;
        }
        if (bfVar.C1((38347923 & i100) != 38347922, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if (i101 != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 4) != 0) {
                    d3 d3Var = h01.b5.B;
                    i100 &= -897;
                    f = 56.0f;
                }
                if (i102 != 0) {
                    jVar2 = null;
                }
                if (i103 != 0) {
                    fVar = j6.c.JZ;
                }
                if (i104 != 0) {
                    f22 = 4.0f;
                }
                if (i105 != 0) {
                    b3Var = h01.b2.CH;
                }
            } else {
                bfVar.C4();
                if ((i24 & 4) != 0) {
                    i100 &= -897;
                }
            }
            bfVar.B0();
            int i106 = i100 >> 9;
            g51.h.B(bfVar, e4.q.B5(dn.M(wVar, f, 0.0f, 2), czVar), dc.B(e4.q.B, fVar, bfVar, ((i106 & 896) >> 3) & 112));
            int i107 = i100 >> 6;
            D(jVar2, jVar, b3Var, f22, fVar, dVar, bfVar, (i106 & 112) | 6 | ((i100 << 6) & 896) | ((i100 >> 12) & 7168) | (57344 & i107) | (i100 & 458752) | (i107 & 3670016));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h01.b7
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    f07.bv.F(jVar, wVar, f, czVar, jVar2, fVar, f22, b3Var, dVar, (h9.m) obj, iC2, i24);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void G(float f, int i, int i24, e4.cz czVar, h9.m mVar, i9.d dVar, j6.w wVar) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1699721377);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = (bfVar.L(wVar) ? 4 : 2) | i;
            }
        }
        if ((i & 48) == 0) {
            int i101 = 16;
            if ((i24 & 2) == 0 && bfVar.H(f)) {
                i101 = 32;
            }
            i39 |= i101;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.L(czVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(dVar) ? 2048 : 1024;
        }
        if (bfVar.C1((i39 & 1171) != 1170, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if (i100 != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 2) != 0) {
                    d3 d3Var = h01.b5.B;
                    i39 &= -113;
                    f = 56.0f;
                }
            } else {
                bfVar.C4();
                if ((i24 & 2) != 0) {
                    i39 &= -113;
                }
            }
            bfVar.B0();
            g51.h.B(bfVar, e4.q.B5(dn.M(wVar, f, 0.0f, 2), czVar), dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            e8.l.B4(((i39 >> 6) & 112) | 6, dVar, e4.dh.B, bfVar, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jj(wVar, f, czVar, dVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0065  */
    public static final void H(boolean z, p69.b bVar, p69.k kVar, j6.w wVar, p69.j jVar, p69.j jVar2, float f, e4.cz czVar, j6.f fVar, float f22, h01.b3 b3Var, i9.d dVar, h9.m mVar, int i, int i24) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-820504905);
        int iG1 = g51.d.G1(bfVar, f22, i, 0, g51.d.FM(bfVar, fVar, i, 0, g51.d.DZ(bfVar, czVar, i, 0, g51.d.DD(bfVar, f, i, 0, g51.d.GP(bfVar, jVar2, i, 0, g51.d.GL(bfVar, jVar, i, 0, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, kVar, i, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.L(b3Var) ? 4 : 2);
        }
        int iG7 = g51.d.G7(bfVar, dVar, i24, i39);
        if ((306783379 & iG1) == 306783378) {
            z8 = (iG7 & 19) != 18;
        }
        if (bfVar.C1(z8, iG1 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            g51.h.B(bfVar, e4.q.B5(dn.M(wVar, f, 0.0f, 2), czVar), dc.B(e4.q.B, fVar, bfVar, (((iG1 >> 18) & 896) >> 3) & 112));
            int i100 = iG1 >> 9;
            D(jVar, i9.k.G(-132785321, new f19.bs((Object) jVar2, z, (Object) kVar, (Object) bVar, (byte) 18), bfVar), b3Var, f22, fVar, dVar, bfVar, (i100 & 112) | 390 | ((iG7 << 9) & 7168) | ((iG1 >> 15) & 57344) | (i100 & 458752) | ((iG7 << 15) & 3670016));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h01.b6(z, bVar, kVar, wVar, jVar, jVar2, f, czVar, fVar, f22, b3Var, dVar, i, i24);
        }
    }

    public static final void J(final f17.b bVar, final boolean z, final c91 c91Var, h9.m mVar, final int i) {
        p69.j jVar;
        ct ctVarB5;
        n4.l lVarBB;
        p69.b bVar2;
        d54.v7 v7Var = bVar.JZ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1388318615);
        int iBN = g51.d.BN(bfVar, c91Var, i, 0, g51.d.B6(bfVar, z, i, 0, g51.d.F(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            if (!((Boolean) bVar.CP.getValue()).booleanValue() || z) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: f17.d
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        int i24 = i;
                        c91 c91Var2 = c91Var;
                        boolean z8 = z;
                        b bVar3 = bVar;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                bv.J(bVar3, z8, c91Var2, mVar2, j.C2(i24 | 1));
                                break;
                            default:
                                bv.J(bVar3, z8, c91Var2, mVar2, j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                int i24 = 0;
                Class cls = null;
                int i39 = 0;
                p69.b bVar3 = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iBN, 4), new dc6(i24, bVar, cls, "", "c8a19713a10f", i39, (byte) 23)));
                p69.b bVar4 = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iBN, 4), new dc6(i24, bVar, cls, "", "b58c8e17c8cc", i39, (byte) 24)));
                boolean zBF = v7Var.BF();
                k42.t tVar = (k42.t) ((cj) v7Var.CM).getValue();
                if (tVar == null) {
                    bfVar.CD(-1134806508);
                    bfVar.Z(false);
                    lVarBB = null;
                } else {
                    bfVar.CD(-1560627315);
                    lVarBB = fg.BB(tVar, bfVar, 0);
                    bfVar.Z(false);
                }
                c91 c91Var2 = null;
                if (c91Var != null && c91Var.H()) {
                    c91Var2 = c91Var;
                }
                if (c91Var2 == null) {
                    bfVar.CD(-1134719956);
                    bfVar.Z(false);
                    bVar2 = null;
                } else {
                    bfVar.CD(-1134719955);
                    bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iBN, 4) | bfVar.L(c91Var2), new c50(bVar, c91Var2, (byte) 24));
                    bfVar.Z(false);
                }
                rh.C(bVar3, bVar4, null, null, null, null, zBF, lVarBB, bVar2, null, bfVar, 0, 572);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: f17.d
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    b2 b2Var = b2.B;
                    int i210 = i;
                    c91 c91Var3 = c91Var;
                    boolean z8 = z;
                    b bVar5 = bVar;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            bv.J(bVar5, z8, c91Var3, mVar2, j.C2(i210 | 1));
                            break;
                        default:
                            bv.J(bVar5, z8, c91Var3, mVar2, j.C2(i210 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    public static final void K(f17.b bVar, p92.p pVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-850751201);
        int iH7 = g51.d.H7(bfVar, pVar, i, g51.d.F(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            p92.k kVar = bVar.JX;
            if ((iH7 & 112) != 32) {
                z = false;
                if ((iH7 & 64) != 0 && bfVar.N(pVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            i3.b.K(kVar, (p69.j) g51.r.C(bfVar, z, new r3(pVar, (byte) 1)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.db(bVar, pVar, i, (byte) 23);
        }
    }

    public static final void L(f17.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-609621025);
        int iG7 = g51.d.G7(bfVar, bVar2, i, g51.d.F(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            c6 c6VarBS = h9.j.BS(bVar2, bfVar);
            h9.j.L(bfVar, bVar, (p69.j) g51.r.C(bfVar, g51.r.D(iG7, 4) | bfVar.L(c6VarBS), new cn4((byte) 10, c6VarBS, (Object) bVar)));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.db(bVar, bVar2, i, (byte) 24);
        }
    }

    public static final void M(p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2046319885);
        int iG7 = g51.d.G7(bfVar, bVar2, i, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            bs.F((p69.g) g51.r.C(bfVar, g51.r.D(iG7, 36), new f34.kp(bVar, bVar2, (byte) 25)), bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.k(bVar, bVar2, i, (byte) 12);
        }
    }

    public static final void N(dm dmVar, g04.bf bfVar, long j, Throwable th, d27.d dVar, boolean z) {
        q14.w wVar = f70.v.B;
        boolean z8 = f70.v.H(th) == i28.b.UNIMPLEMENTED;
        X(dmVar, bfVar, j, z8 ? f74.d.CH : new f74.f(dVar, z), z8 ? new g59.m("not served") : new g59.m("not delivered"));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[Catch: Exception -> 0x0148, CancellationException -> 0x014a, TRY_LEAVE, TryCatch #9 {Exception -> 0x0148, blocks: (B:58:0x0122, B:60:0x012c, B:68:0x014c, B:71:0x0156, B:72:0x015b, B:56:0x0102, B:44:0x00cb, B:49:0x00d8, B:42:0x00bd), top: B:103:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff A[DONT_INVERT, PHI: r3 r9 r10 r11 r12 r13 r15
      0x00ff: PHI (r3v13 java.lang.Object) = (r3v0 java.lang.Object), (r3v18 java.lang.Object) binds: [B:30:0x0090, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r9v5 f74.h) = (r9v1 f74.h), (r9v8 f74.h) binds: [B:30:0x0090, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r10v11 p70.b7) = (r10v3 p70.b7), (r10v12 p70.b7) binds: [B:30:0x0090, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r11v12 f62.dm) = (r11v4 f62.dm), (r11v13 f62.dm) binds: [B:30:0x0090, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r12v12 g59.m) = (r12v4 g59.m), (r12v13 g59.m) binds: [B:30:0x0090, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r13v5 java.lang.Object) = (r13v2 java.lang.Object), (r13v6 java.lang.Object) binds: [B:30:0x0090, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r15v10 java.lang.Object) = (r15v2 java.lang.Object), (r15v11 java.lang.Object) binds: [B:30:0x0090, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0102 A[Catch: Exception -> 0x0148, CancellationException -> 0x014a, TRY_ENTER, TryCatch #9 {Exception -> 0x0148, blocks: (B:58:0x0122, B:60:0x012c, B:68:0x014c, B:71:0x0156, B:72:0x015b, B:56:0x0102, B:44:0x00cb, B:49:0x00d8, B:42:0x00bd), top: B:103:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0122 A[Catch: Exception -> 0x0148, CancellationException -> 0x014a, PHI: r3 r9 r10 r11 r12 r13 r15
      0x0122: PHI (r3v10 java.lang.Object) = (r3v0 java.lang.Object), (r3v15 java.lang.Object) binds: [B:23:0x006a, B:57:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r9v4 f74.h) = (r9v3 f74.h), (r9v5 f74.h) binds: [B:23:0x006a, B:57:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r10v10 p70.b7) = (r10v5 p70.b7), (r10v11 p70.b7) binds: [B:23:0x006a, B:57:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r11v11 f62.dm) = (r11v6 f62.dm), (r11v12 f62.dm) binds: [B:23:0x006a, B:57:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r12v11 g59.m) = (r12v6 g59.m), (r12v12 g59.m) binds: [B:23:0x006a, B:57:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r13v4 java.lang.Object) = (r13v3 java.lang.Object), (r13v5 java.lang.Object) binds: [B:23:0x006a, B:57:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r15v9 java.lang.Object) = (r15v3 java.lang.Object), (r15v10 java.lang.Object) binds: [B:23:0x006a, B:57:0x0120] A[DONT_GENERATE, DONT_INLINE], TryCatch #9 {Exception -> 0x0148, blocks: (B:58:0x0122, B:60:0x012c, B:68:0x014c, B:71:0x0156, B:72:0x015b, B:56:0x0102, B:44:0x00cb, B:49:0x00d8, B:42:0x00bd), top: B:103:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:60:0x012c A[Catch: Exception -> 0x0148, CancellationException -> 0x014a, TRY_LEAVE, TryCatch #9 {Exception -> 0x0148, blocks: (B:58:0x0122, B:60:0x012c, B:68:0x014c, B:71:0x0156, B:72:0x015b, B:56:0x0102, B:44:0x00cb, B:49:0x00d8, B:42:0x00bd), top: B:103:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x014c A[Catch: Exception -> 0x0148, CancellationException -> 0x014a, TRY_ENTER, TryCatch #9 {Exception -> 0x0148, blocks: (B:58:0x0122, B:60:0x012c, B:68:0x014c, B:71:0x0156, B:72:0x015b, B:56:0x0102, B:44:0x00cb, B:49:0x00d8, B:42:0x00bd), top: B:103:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0154 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0174  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c1  */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0193, code lost:
    
        if (r3 != r16) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01df, code lost:
    
        if (r3 == r16) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object P(f62.dm r11, g59.m r12, c61.ch6 r13, g59.b2[] r14, java.lang.Object r15, p69.l r16, d38.gt r17) {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f07.bv.P(f62.dm, g59.m, c61.ch6, g59.b2[], java.lang.Object, p69.l, d38.gt):java.lang.Object");
    }

    public static final k2.f Q(m1.bh bhVar) {
        m1.bh bhVarM = m1.x.M(bhVar);
        return bhVarM.BV(bhVar, false).W(BP(bhVarM));
    }

    public static final Intent R(Activity activity) {
        Intent intentAddFlags = Intent.makeMainActivity(new ComponentName(activity, (Class<?>) MainActivity.class)).addFlags(270532608);
        intentAddFlags.getClass();
        return intentAddFlags;
    }

    public static final void S(dm dmVar, g04.bf bfVar, f74.h hVar, f74.b bVar, g59.m mVar) {
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        jcVar.CT.setValue(jcVar.K().remove((Object) Long.valueOf(hVar.D)));
        com.anthropic.claude.conversation.bardhub.sends.b.B3(dmVar, bfVar, hVar.D);
        dmVar.F9("hub ask ended", g04.b.BC("ask", hVar.B), new g59.b2("version", Long.valueOf(hVar.D)), g04.b.BC("how", mVar), new g59.b2("waited_ms", Long.valueOf(((Number) dmVar.K1.invoke()).longValue() - hVar.F)));
        dmVar.NB = p52.b2.D0(dmVar.NB, bVar);
        bfVar.D(new dr(bVar));
    }

    public static String T(String str, int i) {
        if (k33.b1.L(str) <= i) {
            return str;
        }
        if (p79.b5.C5(str, ">", false)) {
            return V(str, i, "> …");
        }
        if (i < 0) {
            i = 0;
        }
        return f08.b.CL(str, i);
    }

    public static String V(String str, int i, String str2) {
        int i24 = i - 8;
        if (i24 < 0) {
            i24 = 0;
        }
        String strCL = f08.b.CL(str, i24);
        String strF5 = p79.x.CG(strCL, '\n') ? p79.x.F5(strCL, '\n', strCL) : cn8.K1.K(strCL, "");
        return strF5.length() == 0 ? str2 : ss.N(strF5, "\n", str2);
    }

    public static final String W(d04 d04Var, HashSet hashSet) {
        b01 b01Var = d04Var instanceof b01 ? (b01) d04Var : null;
        if (b01Var == null) {
            return d04Var.getId();
        }
        String str = b01Var.JX;
        String str2 = b01Var.KJ;
        return (str2 != null && b01Var.B44() && hashSet.add(str2)) ? str2 : str;
    }

    public static final void X(dm dmVar, g04.bf bfVar, long j, f74.g gVar, g59.m mVar) {
        bfVar.B();
        f74.h hVar = (f74.h) ((jc) bfVar.C).K().get(Long.valueOf(j));
        if (hVar == null) {
            return;
        }
        S(dmVar, bfVar, hVar, hVar.B(gVar), mVar);
    }

    public static final void Z(dm dmVar, g04.bf bfVar) {
        bfVar.B();
        Iterator it = p52.b2.DT(((jc) bfVar.C).K().keySet()).iterator();
        while (it.hasNext()) {
            X(dmVar, bfVar, ((Number) it.next()).longValue(), f74.c.CH, new g59.m("the stream stopped for good"));
        }
    }
}
