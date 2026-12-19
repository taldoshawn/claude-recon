package com.anthropic.claude.webview;

import c13.q;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.ss;
import d57.g;
import e38.f1;
import e8.l;
import g12.j;
import g59.b1;
import g59.b2;
import g59.m;
import g59.z;
import i36.df;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import k47.dj;
import k61.b;
import k84.cw;
import k84.gj;
import k84.gk;
import k84.gn;
import m90.jk;
import m90.kq;
import p52.b9;
import p52.t;
import p58.f;
import p58.k;
import p65.n;
import p79.x;
import p90.cr;
import p93.cf;
import p93.d1;
import p93.v;
import p99.d;

/* JADX INFO: loaded from: classes2.dex */
public final class PreviousProcessMarker {
    public static final ConcurrentHashMap.KeySetView N;
    public final b B;
    public final j C;
    public final df D;
    public final int F;
    public final b G;
    public final d1 H;
    public final cf J;
    public final AtomicBoolean K;
    public volatile boolean L;
    public volatile boolean M;
    private FileChannel heldChannel;
    private FileLock heldLock;
    private List heldOwners;

    static {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        N = keySetViewNewKeySet;
    }

    public PreviousProcessMarker(b bVar, j jVar, df dfVar, int i, b bVar2) {
        gj gjVar = gj.CF;
        gk gkVar = gk.CF;
        this.B = bVar;
        this.C = jVar;
        this.D = dfVar;
        this.F = i;
        this.G = bVar2;
        d1 d1VarD = v.D(cw.CF);
        this.H = d1VarD;
        this.J = v.G(d1VarD);
        this.K = new AtomicBoolean(false);
        this.heldOwners = b9.CF;
    }

    public static b2[] F(Integer num, Exception exc) {
        Character chCN;
        File[] fileArrListFiles;
        Character chCN2;
        ArrayList arrayList = null;
        if (num != null && (fileArrListFiles = new File(l.P(num.intValue(), "/proc/", "/task")).listFiles()) != null) {
            arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                try {
                    chCN2 = x.CN(x.FM(x.F0(n.N(new File(file, "stat")), ')', "")).toString());
                } catch (IOException unused) {
                    chCN2 = null;
                }
                if (chCN2 != null) {
                    arrayList.add(chCN2);
                }
            }
        }
        b2 b2Var = new b2("holder_pid", num);
        String strValueOf = null;
        if (num != null) {
            try {
                chCN = x.CN(x.FM(x.F0(n.N(new File(l.P(num.intValue(), "/proc/", "/stat"))), ')', "")).toString());
            } catch (IOException unused2) {
                chCN = null;
            }
            if (chCN != null) {
                strValueOf = String.valueOf(chCN.charValue());
            }
        }
        m mVar = strValueOf != null ? new m(strValueOf) : null;
        if (mVar == null) {
            mVar = new m("unreadable");
        }
        b2 b2VarBC = g04.b.BC("holder_proc_state", mVar);
        b2 b2Var2 = new b2("holder_tasks", arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        Integer numValueOf = null;
        if (arrayList != null) {
            int i = 0;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayList.get(i24);
                    i24++;
                    if (((Character) obj).charValue() == 'D' && (i = i + 1) < 0) {
                        p52.v.B2();
                        throw null;
                    }
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        return new b2[]{b2Var, b2VarBC, b2Var2, new b2("holder_tasks_d", numValueOf), exc != null ? g04.b.BH("lock_error", exc) : null};
    }

    public static void H(String str, Exception exc, z zVar, List list) {
        String strConcat = exc != null ? ": ".concat(i3.b.B4(exc)) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        SilentException.B(new SilentException(ss.N("PreviousProcessMarker: ", str, strConcat)), zVar, list, 2);
    }

    public static void J(PreviousProcessMarker previousProcessMarker, String str, RuntimeException runtimeException, int i) {
        if ((i & 2) != 0) {
            runtimeException = null;
        }
        previousProcessMarker.getClass();
        H(str, runtimeException, z.CH, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        if (p93.v.B7(r3.J, r0, r4) == r2) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(j84.bs2 r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r4.CG
            p51.j.F(r0)
            byte r0 = r4.CH
            p59.b r2 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Lf
            if (r0 == r1) goto L1e
            goto L31
        Lf:
            r4.CH = r1
            k47.dj r0 = new k47.dj
            r1 = 25
            r0.<init>(r3, r4, r1)
            java.lang.Object r0 = r3.C(r0)
            if (r0 == r2) goto L30
        L1e:
            j88.r r0 = new j88.r
            r1 = 16
            r0.<init>(r1)
            r1 = 2
            r4.CH = r1
            p93.cf r3 = r3.J
            java.lang.Object r0 = p93.v.B7(r3, r0, r4)
            if (r0 != r2) goto L31
        L30:
            return r2
        L31:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.webview.PreviousProcessMarker.B(j84.bs2):java.lang.Object");
    }

    public final Object C(dj djVar) {
        p51.j.F(djVar.CG);
        if (!djVar.CH) {
            f fVar = null;
            if (this.K.compareAndSet(false, true)) {
                k kVarC9 = jk.C9(cr.CG, this.C.C());
                f1 f1Var = new f1(this, fVar, (byte) 24);
                djVar.CH = true;
                Object objBX = p90.b9.BX(kVarC9, f1Var, djVar);
                p59.b bVar = p59.b.CF;
                if (objBX == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public final FileChannel D() {
        FileChannel fileChannel = this.heldChannel;
        if (fileChannel != null) {
            return fileChannel;
        }
        d.Q("marker used before it was opened");
        return null;
    }

    public final void G(FileLock fileLock) {
        this.heldLock = fileLock;
        try {
            D().write(ByteBuffer.allocate(4).putInt(0, ((Number) gj.CF.invoke()).intValue()), 0L);
        } catch (IOException unused) {
        }
        this.H.R(null, cw.CJ);
    }

    public final void K() throws Throwable {
        Integer numValueOf;
        m mVar;
        Integer numValueOf2;
        FileLock fileLockTryLock;
        b2[] b2VarArr;
        z zVar = z.CH;
        cw cwVar = cw.CF;
        File file = (File) this.B.invoke();
        ConcurrentHashMap.KeySetView keySetView = N;
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        if (!keySetView.add(absolutePath)) {
            this.H.P(cwVar, cw.CH);
            J(this, "a second PreviousProcessMarker was created in this process; anything waiting on this second one will never start WebView in the background", null, 6);
            return;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.heldOwners = p52.v.S(randomAccessFile);
            this.heldChannel = randomAccessFile.getChannel();
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                if (D().read(byteBufferAllocate, 0L) != 4) {
                    byteBufferAllocate = null;
                }
                numValueOf = byteBufferAllocate != null ? Integer.valueOf(byteBufferAllocate.getInt(0)) : null;
            } catch (IOException unused) {
            }
            gk gkVar = gk.CF;
            FileDescriptor fd = randomAccessFile.getFD();
            fd.getClass();
            k12.f fVar = (k12.f) gkVar.invoke(fd);
            boolean z = false;
            if (fVar != null) {
                this.heldOwners = p52.v.S((List) fVar.CH);
                this.heldChannel = (FileChannel) fVar.CG;
                randomAccessFile.close();
                z = true;
            }
            try {
                fileLockTryLock = D().tryLock();
                e = null;
            } catch (IOException e) {
                e = e;
                fileLockTryLock = null;
            } catch (OverlappingFileLockException e14) {
                this.H.P(cwVar, cw.CJ);
                if (numValueOf == null) {
                    mVar = new m("none");
                } else {
                    mVar = numValueOf.intValue() == ((Number) gj.CF.invoke()).intValue() ? new m("this process") : new m("another process");
                }
                try {
                    b1 b1Var = b1.B;
                    q qVar = new q(4);
                    ArrayList arrayList = qVar.B;
                    qVar.C(F(numValueOf, e14));
                    qVar.B(new b2("own_marker_fd_high", Boolean.valueOf(z)));
                    try {
                        String canonicalPath = file.getCanonicalPath();
                        ArrayList arrayListJ = gn.J();
                        numValueOf2 = null;
                        if (arrayListJ != null) {
                            int i = 0;
                            if (!arrayListJ.isEmpty()) {
                                int size = arrayListJ.size();
                                int i24 = 0;
                                while (i24 < size) {
                                    Object obj = arrayListJ.get(i24);
                                    i24++;
                                    if (p70.q.H((String) obj, canonicalPath) && (i = i + 1) < 0) {
                                        p52.v.B2();
                                        throw null;
                                    }
                                }
                            }
                            numValueOf2 = Integer.valueOf(i);
                        }
                    } catch (IOException unused2) {
                        numValueOf2 = null;
                    }
                    qVar.B(new b2("own_marker_fd_count", numValueOf2));
                    qVar.B(g04.b.BC("marker_pid_is", mVar));
                    b1.C("marker lock refused inside this process", (b2[]) arrayList.toArray(new b2[arrayList.size()]), "Log");
                    H("something else in this process already holds or awaits a lock on the marker file; that says nothing about the previous process, which reads as gone for this run", e14, zVar, p52.v.T("previous-process-marker", "lock-refused-in-process"));
                    return;
                } catch (Throwable th) {
                    H("something else in this process already holds or awaits a lock on the marker file; that says nothing about the previous process, which reads as gone for this run", e14, zVar, p52.v.T("previous-process-marker", "lock-refused-in-process"));
                    throw th;
                }
            }
            if (fileLockTryLock != null) {
                G(fileLockTryLock);
                this.L = true;
                return;
            }
            this.M = true;
            this.H.P(cwVar, cw.CG);
            b2[] b2VarArr2 = new b2[0];
            byte b = 10;
            try {
                b2VarArr = (b2[]) t.CV(F(numValueOf, e), new b2("own_marker_fd_high", Boolean.valueOf(z)));
                try {
                    b1 b1Var2 = b1.B;
                    b1.C("previous process still alive", (b2[]) Arrays.copyOf(b2VarArr, b2VarArr.length), "Log");
                    kq.BJ("previous-process-wait", new g(this, b2VarArr, ((Number) this.D.invoke()).longValue(), b), 21);
                } catch (Throwable th2) {
                    th = th2;
                    kq.BJ("previous-process-wait", new g(this, b2VarArr, ((Number) this.D.invoke()).longValue(), b), 21);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                b2VarArr = b2VarArr2;
            }
        } catch (IOException e97) {
            H("could not open its lock file or move it onto a high descriptor, so background WebView starts will not wait for an old process", e97, z.CG, null);
        }
    }
}
