package com.anthropic.claude.networking.http;

import i22.bp;
import i22.bs;
import i22.cc;
import java.io.EOFException;
import q41.bq;
import q41.l;
import q41.p;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements bq {
    public final int CF;
    public int CG;
    public int CH;
    public b CJ;
    public long CK;
    public final l CL = new l();
    public final /* synthetic */ bs CM;

    public d(bs bsVar) {
        this.CM = bsVar;
        this.CF = (bsVar.B.size() * 2) + 1;
    }

    @Override // q41.bq
    public final long CC(l lVar, long j) throws LocalSourceUnavailableException, EOFException {
        long jCC;
        if (j < 0) {
            p99.d.B5(e8.l.R(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        do {
            int i = this.CG;
            if (i >= this.CF) {
                return -1L;
            }
            int i24 = i % 2;
            bs bsVar = this.CM;
            if (i24 == 0) {
                p pVar = bsVar.D[i / 2];
                int iMin = (int) Math.min(pVar.L() - this.CH, j);
                pVar.B4(lVar, this.CH, iMin);
                int i39 = this.CH + iMin;
                this.CH = i39;
                if (i39 == pVar.L()) {
                    this.CH = 0;
                    this.CG++;
                }
                return iMin;
            }
            cc ccVar = (cc) bsVar.B.get(i / 2);
            Long l = bsVar.F != null ? ccVar.D.C : null;
            b bVarB = this.CJ;
            if (bVarB == null) {
                bVarB = c.B(new i04.b(0, ccVar.D, null, "", "298244c1f2b3", 0, (byte) 8));
                this.CJ = bVarB;
                this.CK = 0L;
            }
            if (l == null || this.CK != l.longValue()) {
                long jMin = j;
                if (l != null) {
                    jMin = Math.min(j, l.longValue() - this.CK);
                }
                jCC = bVarB.CC(lVar, jMin);
                if (jCC != -1) {
                    this.CK += jCC;
                } else {
                    if (l != null) {
                        throw new EOFException("Multipart part \"" + ccVar.B + "\" ended after " + this.CK + " of the " + l + " bytes it stated");
                    }
                    b bVar = this.CJ;
                    this.CJ = null;
                    this.CG++;
                    if (bVar != null) {
                        bVar.close();
                    }
                    jCC = -2;
                }
            } else {
                long jCC2 = bVarB.CC(this.CL, 1L);
                jCC = 0;
                if (jCC2 != 0) {
                    if (jCC2 != -1) {
                        throw new LocalSourceUnavailableException(2, bp.LongerThanStated, null);
                    }
                    b bVar2 = this.CJ;
                    this.CJ = null;
                    this.CG++;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    jCC = -2;
                }
            }
        } while (jCC == -2);
        return jCC;
    }

    @Override // q41.bq
    public final q41.bs T() {
        return q41.bs.G;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws LocalSourceUnavailableException {
        this.CG = this.CF;
        b bVar = this.CJ;
        if (bVar == null) {
            return;
        }
        this.CJ = null;
        bVar.close();
    }
}
