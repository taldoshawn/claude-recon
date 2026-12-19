package com.anthropic.claude.bell.tts;

import b08.bs;
import d89.c1;
import d92.c5;
import d94.bc_;
import d94.cb;
import d94.w;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import l09.dz;
import p51.j;
import p51.p;
import q41.bf;
import q41.l;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements dz {
    public final c5 B;
    public final w C;
    public final p D;
    public bs F;
    public final HashMap G;
    public IOException H;
    public boolean J;

    public b(c1 c1Var, c5 c5Var, w wVar) {
        bc_ bc_Var = bc_.CF;
        this.B = c5Var;
        this.C = wVar;
        this.D = j.D(c1Var);
        this.G = new HashMap();
    }

    @Override // l09.dz
    public final void C() {
        bs bsVar = this.F;
        if (bsVar != null) {
            this.F = null;
            cb cbVar = (cb) bsVar.F;
            if (cbVar != null) {
                cbVar.B();
            }
        }
    }

    @Override // l09.dz
    public final boolean J() {
        bs bsVar = this.F;
        if (bsVar != null) {
            this.F = null;
            cb cbVar = (cb) bsVar.F;
            if (cbVar != null) {
                try {
                    l lVar = (l) bsVar.G;
                    byte[] bArrCW = lVar.CW(lVar.CG);
                    synchronized (cbVar.D) {
                        ((RandomAccessFile) cbVar.B.CG).write(bArrCW);
                    }
                    this.G.put(Integer.valueOf(bsVar.C), new d94.l(bsVar.D, cbVar));
                    return true;
                } catch (IOException e) {
                    this.H = e;
                    cbVar.B();
                    return false;
                }
            }
        }
        return false;
    }

    @Override // l09.dz
    public final List K(int i) {
        int length;
        byte[] bArr;
        d94.l lVar = (d94.l) this.G.get(Integer.valueOf(i));
        if (lVar == null) {
            return null;
        }
        try {
            l lVar2 = new l();
            cb cbVar = lVar.B;
            synchronized (cbVar.D) {
                RandomAccessFile randomAccessFile = (RandomAccessFile) cbVar.B.CG;
                randomAccessFile.seek(0L);
                length = (int) randomAccessFile.length();
                bArr = new byte[length];
                randomAccessFile.readFully(bArr);
            }
            lVar2.write(bArr, 0, length);
            int i24 = lVar.C;
            ArrayList arrayList = new ArrayList(i24);
            for (int i39 = 0; i39 < i24; i39++) {
                arrayList.add(lVar2.CW(((long) lVar2.readShort()) & 65535));
            }
            return arrayList;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // l09.dz
    public final void L(int i) {
        boolean z;
        cb cbVarB;
        int i24;
        C();
        remove(i);
        this.H = null;
        w wVar = this.C;
        do {
            z = false;
            if (wVar.CF || (i24 = ((AtomicInteger) wVar.CG).get()) >= 256) {
                break;
            } else {
                z = true;
            }
        } while (!((AtomicInteger) wVar.CG).compareAndSet(i24, i24 + 1));
        this.J = !z;
        if (z) {
            try {
                try {
                    this.B.invoke();
                    cbVarB = this.C.B(c.B((bf) this.D.getValue(), String.valueOf(i)));
                } catch (IOException e) {
                    this.H = e;
                    ((AtomicInteger) this.C.CG).addAndGet(-1);
                    cbVarB = null;
                }
                this.F = new bs(i, cbVarB);
            } catch (Throwable th) {
                ((AtomicInteger) this.C.CG).addAndGet(-1);
                throw th;
            }
        }
    }

    @Override // l09.dz
    public final void clear() {
        C();
        HashMap map = this.G;
        Collection collectionValues = map.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((d94.l) it.next()).B.B();
        }
        map.clear();
        p pVar = this.D;
        if (pVar.C()) {
            bc_.CF.invoke((bf) pVar.getValue());
        }
    }

    @Override // l09.dz
    public final void remove(int i) {
        cb cbVar;
        d94.l lVar = (d94.l) this.G.remove(Integer.valueOf(i));
        if (lVar == null || (cbVar = lVar.B) == null) {
            return;
        }
        cbVar.B();
    }

    @Override // l09.dz
    public final void write(byte[] bArr) {
        bs bsVar = this.F;
        if (bsVar == null) {
            return;
        }
        l lVar = (l) bsVar.G;
        cb cbVar = (cb) bsVar.F;
        if (cbVar == null) {
            return;
        }
        try {
            if (bArr.length > 65535) {
                throw new PacketTooLongForFile();
            }
            lVar.FV(bArr.length);
            lVar.m18write(bArr);
            bsVar.D++;
            if (lVar.CG >= 8192) {
                l lVar2 = (l) bsVar.G;
                byte[] bArrCW = lVar2.CW(lVar2.CG);
                synchronized (cbVar.D) {
                    ((RandomAccessFile) cbVar.B.CG).write(bArrCW);
                }
            }
        } catch (IOException e) {
            this.H = e;
            bsVar.F = null;
            cbVar.B();
        }
    }
}
