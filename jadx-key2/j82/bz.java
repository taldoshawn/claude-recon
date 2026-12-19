package j82;

import d09.sj;
import d09.sl;
import j78.j2;
import j78.j4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bz {
    public static final long H;
    public static final long J;
    public static final q14.w K;
    public final g12.j B;
    public final j2 C;
    public final j2 D;
    public final p51.p F;
    public final q00.d G;

    static {
        p80.h hVar = p80.j.CG;
        H = p80.l.W(1, p80.m.DAYS);
        J = p80.l.W(5, p80.m.MINUTES);
        K = h47.d.BJ(q18.h.B);
    }

    public bz(g79.p pVar, g12.j jVar, j2 j2Var, j2 j2Var2) {
        int i = j4.CF;
        this.B = jVar;
        this.C = j2Var;
        this.D = j2Var2;
        this.F = p51.j.D(new d70.bl(pVar, (byte) 13));
        this.G = new q00.d();
    }

    public final Object B(final String str, final int i, final boolean z, j47.b6 b6Var) {
        final p70.b2 b2Var;
        Object objM = b6Var.CG;
        p51.j.F(objM);
        if (b6Var.CH) {
            b2Var = (p70.b2) b6Var.CJ;
        } else {
            b2Var = new p70.b2();
            p69.g gVar = new p69.g() { // from class: j82.bq
                /* JADX WARN: Code duplicated, block: B:17:0x0042  */
                @Override // p69.g
                public final Object invoke(Object obj) {
                    Object obj2;
                    boolean z8;
                    t5.b bVar = (t5.b) obj;
                    ArrayList arrayListG = this.CF.G(bVar);
                    int size = arrayListG.size();
                    int i24 = 0;
                    do {
                        obj2 = null;
                        if (i24 >= size) {
                            break;
                        }
                        obj2 = arrayListG.get(i24);
                        i24++;
                    } while (!p70.q.H((String) ((bs) obj2).K.CH, str));
                    bs bsVar = (bs) obj2;
                    p51.b2 b2Var2 = p51.b2.B;
                    if (bsVar != null) {
                        int i39 = bsVar.G;
                        byte b = i;
                        if (i39 != b - 1 || bsVar.H) {
                            z8 = false;
                        } else {
                            z8 = true;
                            if (!bsVar.F && z) {
                                z8 = false;
                            }
                        }
                        b2Var.CF = z8;
                        if (z8) {
                            t5.d dVar = new t5.d(bsVar.B);
                            q14.w wVar = bz.K;
                            g51.n nVarB = g51.p.B(bw.class);
                            g51.n nVarB2 = g51.p.B(bw.class);
                            String str2 = (String) bVar.F(dVar);
                            if (str2 != null) {
                                bVar.J(dVar, wVar.C(nVarB, bw.B38((bw) wVar.B(nVarB2, str2), b, false, 447)));
                            }
                        }
                    }
                    return b2Var2;
                }
            };
            b6Var.CJ = b2Var;
            b6Var.CH = true;
            objM = M("run_begins", "The app does not send finish_native_link_session now, so the bank server has not yet recorded the person's consent. The app tries again at the next Personal Finance screen or session.", gVar, b6Var);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        boolean z8 = false;
        if (((Boolean) objM).booleanValue() && b2Var.CF) {
            z8 = true;
        }
        return Boolean.valueOf(z8);
    }

    public final Object C(i36.dq dqVar) {
        p70.b7 b7Var;
        p51.j.F(dqVar.CG);
        if (dqVar.CH) {
            b7Var = (p70.b7) dqVar.CJ;
        } else {
            b7Var = new p70.b7();
            b7Var.CF = p52.b9.CF;
            br brVar = new br(b7Var, this, (byte) 0);
            dqVar.CJ = b7Var;
            dqVar.CH = true;
            Object objM = M("read", "The app sends no finish_native_link_session now for the \"Reconnect\" links on record, this process's included. It reads the record again at the next Personal Finance screen.", brVar, dqVar);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        return b7Var.CF;
    }

    public final Object D(i36.p pVar) {
        Object objC = pVar.CG;
        p51.j.F(objC);
        if (!pVar.CH) {
            pVar.CH = true;
            objC = C(new i36.dq(this, pVar, (byte) 5));
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(!((Collection) objC).isEmpty());
    }

    public final Object F(String str, boolean z, bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CJ) {
            j47.c cVar = new j47.c((Object) this, (Object) str, z, (byte) 6);
            bxVar.CJ = true;
            Object objM = M("nothing_more_is_sent", "After a restart the app reads the link's status once more.", cVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
    public final ArrayList G(t5.b bVar) {
        Object lVar;
        bs bsVar;
        Map mapB = bVar.B();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapB.entrySet()) {
            t5.d dVar = (t5.d) entry.getKey();
            Object value = entry.getValue();
            String str = value instanceof String ? (String) value : null;
            bw bwVar = null;
            if (str != null) {
                try {
                    lVar = (bw) K.B(j77.f5.CB(), str);
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                bwVar = (bw) lVar;
            }
            sl slVarT = null;
            if (bwVar != null) {
                q14.w wVar = sl.G;
                slVarT = h45.b3.T(bwVar.B47());
            }
            sj sjVar = slVarT instanceof sj ? (sj) slVarT : null;
            if (bwVar == null || sjVar == null) {
                List list = c0.B;
                f04.dp.C8(p52.b2.CZ(c0.C(), p52.v.T("record", "unreadable")), g59.z.CH, "A record of a \"Reconnect\" bank link on the phone does not read, so the app drops it and sends nothing more for that link. A change to the record's form that older records do not fit can cause this.", null, false, null, null, 248);
                bsVar = null;
            } else {
                long jLongValue = ((Number) this.D.invoke()).longValue();
                long jLongValue2 = ((Number) this.C.invoke()).longValue() - bwVar.B40();
                long jB39 = jLongValue - bwVar.B39();
                if (Math.abs(jLongValue2 - jB39) > p80.j.P(J) && bwVar.B41() != null) {
                    int i = j4.CF;
                    String strB = bn.B();
                    if (strB == null || strB.equals(bwVar.B41())) {
                        if (jB39 >= 0) {
                            jLongValue = jB39;
                        }
                    }
                } else if (jB39 >= 0) {
                    jLongValue = jB39;
                }
                long j = H;
                bsVar = null;
                if (jLongValue2 < p80.j.P(j) && jLongValue < p80.j.P(j)) {
                    bsVar = new bs(dVar.B, bwVar.B44(), sjVar, bwVar.B46(), bwVar.B43(), bwVar.B42(), bwVar.B45());
                }
            }
            if (bsVar != null) {
                arrayList.add(bsVar);
            }
        }
        return arrayList;
    }

    public final Object H(String str, bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CJ) {
            j62.t tVar = new j62.t(this, str, (byte) 28);
            bxVar.CJ = true;
            Object objM = M("last_list_read", "The record stays, and the next session reads the bank list again.", tVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final Object J(String str, bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CJ) {
            j25.bd bdVar = new j25.bd(str, (byte) 21);
            bxVar.CJ = true;
            Object objM = M("never_started", "A record stays for Plaid screens that nobody saw, for 1 day at most. It does not say that they opened, so only an end of those screens could send finish_native_link_session for it.", bdVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final Object K(String str, bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CJ) {
            j25.bd bdVar = new j25.bd(this, str);
            bxVar.CJ = true;
            Object objM = M("screens_opened", "If the app's process now ends under the provider's screens, the app may send no finish_native_link_session for the link.", bdVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r5 == r7) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(java.lang.String r10, java.lang.String r11, p69.g r12, c62.bj r13) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.Object r5 = r13.CG
            byte r8 = r13.CH
            p59.b r7 = p59.b.CF
            r0 = 1
            r4 = 0
            if (r8 == 0) goto L34
            java.lang.Object r6 = r13.CN
            q00.b r6 = (q00.b) r6
            java.lang.Object r3 = r13.CM
            p70.b2 r3 = (p70.b2) r3
            if (r8 == r0) goto L22
            java.lang.Object r11 = r13.CK
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r10 = r13.CJ
            java.lang.String r10 = (java.lang.String) r10
            p51.j.F(r5)     // Catch: java.lang.Throwable -> L20
            goto L73
        L20:
            r0 = move-exception
            goto L7e
        L22:
            java.lang.Object r12 = r13.CL
            p69.g r12 = (p69.g) r12
            java.lang.Object r11 = r13.CK
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r10 = r13.CJ
            java.lang.String r10 = (java.lang.String) r10
            p51.j.F(r5)     // Catch: java.lang.Exception -> L32 java.util.concurrent.CancellationException -> Lbc
            goto L50
        L32:
            r3 = move-exception
            goto L83
        L34:
            p51.j.F(r5)
            p70.b2 r3 = new p70.b2     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            r3.<init>()     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            q00.d r6 = r9.G     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            r13.CJ = r10     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            r13.CK = r11     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            r13.CL = r12     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            r13.CM = r3     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            r13.CN = r6     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            r13.CH = r0     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            java.lang.Object r0 = r6.B(r4, r13)     // Catch: java.lang.Exception -> L82 java.util.concurrent.CancellationException -> Lbc
            if (r0 == r7) goto L72
        L50:
            g12.j r0 = r9.B     // Catch: java.lang.Throwable -> L7d
            p90.b4 r8 = r0.getDefault()     // Catch: java.lang.Throwable -> L7d
            g63.d r0 = new g63.d     // Catch: java.lang.Throwable -> L7d
            r1 = r9
            r2 = r12
            r5 = 23
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L7d
            r13.CJ = r10     // Catch: java.lang.Throwable -> L7d
            r13.CK = r11     // Catch: java.lang.Throwable -> L7d
            r13.CL = r4     // Catch: java.lang.Throwable -> L7d
            r13.CM = r3     // Catch: java.lang.Throwable -> L7d
            r13.CN = r6     // Catch: java.lang.Throwable -> L7d
            r1 = 2
            r13.CH = r1     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r5 = p90.b9.BX(r8, r0, r13)     // Catch: java.lang.Throwable -> L7d
            if (r5 != r7) goto L73
        L72:
            return r7
        L73:
            t5.b r5 = (t5.b) r5     // Catch: java.lang.Throwable -> L20
            r6.S(r4)     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lbc
            boolean r0 = r3.CF     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lbc
            goto Lb7
        L7b:
            r3 = move-exception
            goto L83
        L7d:
            r0 = move-exception
        L7e:
            r6.S(r4)     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lbc
            throw r0     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lbc
        L82:
            r3 = move-exception
        L83:
            java.lang.String r5 = i3.b.B4(r3)
            java.util.List r0 = j82.c0.B
            java.util.List r0 = j82.c0.C()
            java.lang.String r1 = "record"
            java.lang.String[] r1 = new java.lang.String[]{r1, r10, r5}
            java.util.List r1 = p52.v.T(r1)
            java.util.ArrayList r0 = p52.b2.CZ(r0, r1)
            boolean r1 = f07.bv.BD(r3)
            if (r1 == 0) goto La4
            g59.z r1 = g59.z.CG
            goto La6
        La4:
            g59.z r1 = g59.z.CH
        La6:
            java.lang.String r2 = "The app could not read or write its record of \"Reconnect\" bank links ("
            java.lang.String r3 = "). "
            java.lang.String r2 = j7.b.V(r2, r5, r3, r11)
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 248(0xf8, float:3.48E-43)
            f04.dp.C8(r0, r1, r2, r3, r4, r5, r6, r7)
            r0 = 0
        Lb7:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        Lbc:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.bz.L(java.lang.String, java.lang.String, p69.g, c62.bj):java.lang.Object");
    }

    public final Object M(String str, String str2, p69.g gVar, p58.f fVar) {
        return L(str, str2, gVar, new c62.bj(this, fVar, (byte) 4));
    }
}
