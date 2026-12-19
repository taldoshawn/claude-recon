package b58;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import j83.h0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class ft extends Binder implements w {
    public static final /* synthetic */ int B4 = 0;
    public int B0;
    public b05.f8 B1;
    public fs B2;
    public fr B3;
    public final WeakReference Q;
    public final h0 R;
    public final CopyOnWriteArraySet S;
    public o51.dj T;
    public o51.dq V;
    public int W;
    public o51.bq X;
    public o51.bq Z;

    public ft(d7 d7Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.Q = new WeakReference(d7Var);
        this.R = new h0(d7Var);
        this.S = new CopyOnWriteArraySet();
        o51.dj djVar = o51.dj.CP;
        this.T = djVar;
        this.V = o51.dq.CM;
        this.X = djVar;
        this.Z = djVar;
        this.B0 = 0;
    }

    public static o56.bd NB(d7 d7Var, cw cwVar, int i, fq fqVar, b08.p pVar) {
        if (d7Var.N()) {
            return o56.b8.CG;
        }
        o56.bd bdVar = (o56.bd) fqVar.Q(d7Var, cwVar, i);
        o56.bm bmVar = new o56.bm();
        bdVar.B(new cj((Object) d7Var, (Object) bmVar, (Object) pVar, (Object) bdVar, (byte) 8), o56.b2.CF);
        return bmVar;
    }

    public static void NL(d7 d7Var, cw cwVar, int i, gc gcVar) {
        try {
            cv cvVar = cwVar.G;
            cvVar.getClass();
            cvVar.F(i, gcVar);
            d7Var.D.B(true, true);
        } catch (RemoteException e) {
            b08.g.Q("MediaSessionStub", "Failed to send result to controller " + cwVar, e);
        }
    }

    public static b05.d2 NM(b08.p pVar) {
        return new b05.d2((Object) new b05.d2((Object) pVar, (byte) 18), (byte) 17);
    }

    public final void B4(t tVar, cw cwVar) {
        if (tVar == null) {
            fw.G(tVar);
            return;
        }
        d7 d7Var = (d7) this.Q.get();
        if (d7Var == null || d7Var.N()) {
            fw.G(tVar);
        } else {
            this.S.add(cwVar);
            b08.bx.BN(d7Var.P, new cj((Object) this, (Object) d7Var, (Object) cwVar, (Object) tVar, (byte) 7));
        }
    }

    public final b05.cn B7(b05.cn cnVar) {
        Object obj = cnVar.B;
        if (obj == null) {
            obj = null;
        } else {
            String str = (String) this.X.get(obj);
            if (str != null) {
                obj = str;
            }
        }
        int i = cnVar.C;
        b05.c5 c5Var = cnVar.D;
        Object obj2 = cnVar.F;
        Object obj3 = null;
        if (obj2 != null && (obj3 = (String) this.Z.get(obj2)) == null) {
            obj3 = obj2;
        }
        return new b05.cn(obj, i, c5Var, obj3, cnVar.G, cnVar.H, cnVar.J, cnVar.K, cnVar.L);
    }

    public final void BB(t tVar, int i, final int i24, final fq fqVar) {
        N8(tVar, i, new fp() { // from class: b58.fb
            @Override // b58.fp
            public final void B(cw cwVar, int i39) {
                this.B.NG(cwVar, i39, i24, fqVar);
            }
        });
    }

    @Override // b58.w
    public final void BN(t tVar, int i, IBinder iBinder) {
        HL(tVar, i, iBinder, true);
    }

    @Override // b58.w
    public final void BS(t tVar, int i, int i24, long j) {
        if (tVar == null || i24 < 0) {
            return;
        }
        BB(tVar, i, 10, new b05.d2((Object) new b15.h(this, i24, j), (byte) 17));
    }

    @Override // b58.w
    public final void BX(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 26, NM(new b55.b((byte) 24)));
    }

    @Override // b58.w
    public final void C5(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 4, NM(new f8((byte) 0)));
    }

    @Override // b58.w
    public final void CF(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        N8(tVar, i, new f6(this, (byte) 3));
    }

    @Override // b58.w
    public final void CL(t tVar, int i, int i24, IBinder iBinder) {
        if (tVar == null || iBinder == null || i24 < 0) {
            return;
        }
        byte b = 1;
        BB(tVar, i, 20, new fg(new b15.d(new f4(iBinder, b), new f5(this, i24, (byte) 3), (byte) 19), b));
    }

    @Override // b58.w
    public final void CS(t tVar, int i, boolean z) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 1, NM(new b14.b1((byte) 3, z)));
    }

    @Override // b58.w
    public final void CT(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        N8(tVar, i, new f6(this, (byte) 2));
    }

    @Override // b58.w
    public final void CW(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        N8(tVar, i, new f6(this, (byte) 6));
    }

    @Override // b58.w
    public final void D1(t tVar, int i, Bundle bundle, boolean z) {
        if (tVar == null || bundle == null) {
            return;
        }
        byte b = 1;
        BB(tVar, i, 31, new fg(new b15.d(new b14.s(bundle, z, b), new f8((byte) 8), (byte) 18), b));
    }

    @Override // b58.w
    public final void DH(t tVar, int i, long j) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 5, NM(new b05.dr(j)));
    }

    @Override // b58.w
    public final void DJ(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 6, NM(new b55.b((byte) 21)));
    }

    @Override // b58.w
    public final void DN(t tVar, int i, Bundle bundle) {
        if (tVar == null || bundle == null) {
            return;
        }
        try {
            BB(tVar, i, 29, NM(new b15.d(this, b05.fg.C(bundle), (byte) 15)));
        } catch (RuntimeException e) {
            b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e);
        }
    }

    @Override // b58.w
    public final void DV(t tVar, int i, int i24, int i39) {
        if (tVar == null || i24 < 0 || i39 < 0) {
            return;
        }
        BB(tVar, i, 20, NM(new b14.x(i24, i39, (byte) 5)));
    }

    @Override // b58.w
    public final void DX(t tVar, int i, float f) {
        if (tVar == null || f < 0.0f || f > 1.0f) {
            return;
        }
        BB(tVar, i, 24, NM(new b14.z(f, (byte) 4)));
    }

    @Override // b58.w
    public final void F0(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            d7 d7Var = (d7) this.Q.get();
            if (d7Var == null || d7Var.N()) {
                return;
            }
            NF(new f3(this, tVar.asBinder(), (byte) 0));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // b58.w
    public final void F6(t tVar, int i, int i24) {
        if (tVar != null) {
            if (i24 == 2 || i24 == 0 || i24 == 1) {
                BB(tVar, i, 15, NM(new b14.b0(i24, (byte) 7)));
            }
        }
    }

    @Override // b58.w
    public final void FD(t tVar, int i, final boolean z, final int i24) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 34, NM(new b08.p() { // from class: b58.f9
            @Override // b08.p
            public final void accept(Object obj) {
                ((g2) obj).BD(i24, z);
            }
        }));
    }

    @Override // b58.w
    public final void FM(t tVar, int i, Bundle bundle, long j) {
        if (tVar == null || bundle == null) {
            return;
        }
        BB(tVar, i, 31, new fg(new b15.d(new bd(j, bundle), new f8((byte) 8), (byte) 18), (byte) 1));
    }

    @Override // b58.w
    public final void GH(t tVar, int i, Surface surface) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 27, NM(new b15.d(this, surface, (byte) 17)));
    }

    @Override // b58.w
    public final void GL(t tVar, int i, boolean z) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 14, NM(new b14.b1((byte) 5, z)));
    }

    @Override // b58.w
    public final void H0(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        N8(tVar, i, new f6(this, (byte) 0));
    }

    @Override // b58.w
    public final void H2(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        N8(tVar, i, new f6(this, (byte) 1));
    }

    @Override // b58.w
    public final void H4(t tVar, int i, int i24, Bundle bundle) {
        if (tVar == null || bundle == null || i24 < 0) {
            return;
        }
        byte b = 1;
        BB(tVar, i, 20, new fg(new b15.d(new c9(bundle, b), new f5(this, i24, b), (byte) 19), b));
    }

    @Override // b58.w
    public final void H6(t tVar, int i, int i24) {
        if (tVar == null || i24 < 0) {
            return;
        }
        BB(tVar, i, 25, NM(new b14.b0(i24, (byte) 8)));
    }

    @Override // b58.w
    public final void H9(t tVar, int i, Bundle bundle) {
        D1(tVar, i, bundle, true);
    }

    @Override // b58.w
    public final void HB(t tVar, int i, Bundle bundle, boolean z) {
        if (tVar == null || bundle == null) {
            return;
        }
        try {
            BB(tVar, i, 35, NM(new b14.s((Object) b05.h.B(bundle), z, (byte) 2)));
        } catch (RuntimeException e) {
            b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e);
        }
    }

    @Override // b58.w
    public final void HL(t tVar, int i, IBinder iBinder, boolean z) {
        if (tVar == null || iBinder == null) {
            return;
        }
        BB(tVar, i, 20, new fg(new b15.d(new b14.s((Object) iBinder, z, (byte) 3), new f8((byte) 8), (byte) 18), (byte) 1));
    }

    @Override // b58.w
    public final void HM(t tVar, int i, int i24, int i39) {
        if (tVar == null || i24 < 0 || i39 < i24) {
            return;
        }
        BB(tVar, i, 20, new b05.d2((Object) new f2(this, i24, i39), (byte) 17));
    }

    @Override // b58.w
    public final void HN(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 2, NM(new f8((byte) 4)));
    }

    @Override // b58.w
    public final void HQ(t tVar) {
        if (tVar == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            d7 d7Var = (d7) this.Q.get();
            if (d7Var == null || d7Var.N()) {
                return;
            }
            NF(new f3(this, tVar.asBinder(), (byte) 1));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // b58.w
    public final void HZ(t tVar, int i, int i24, int i39) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 27, NM(new f2(this, i24, i39)));
    }

    @Override // b58.w
    public final void JD(t tVar, int i, Bundle bundle) {
        d7 d7Var = (d7) this.Q.get();
        if (tVar == null || bundle == null || d7Var == null) {
            fw.G(tVar);
            return;
        }
        try {
            Context context = d7Var.H;
            l lVarB = l.B(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            String str = lVarB.D;
            if (fw.D(context, str, callingUid) == 1) {
                b08.g.P("MediaSessionStub", j7.b.T(callingUid, "Ignoring connection from invalid package name ", str, " (uid=", ")"));
                fw.G(tVar);
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = lVarB.F;
            }
            try {
                b59.bm bmVar = new b59.bm(str, callingPid, callingUid);
                boolean zC = b59.k.B(context).C(bmVar);
                int i24 = lVarB.B;
                int i39 = lVarB.C;
                B4(tVar, new cw(bmVar, i24, i39, zC, new fl(tVar, i39), lVarB.G));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e);
        }
    }

    @Override // b58.w
    public final void JN(t tVar, int i, Surface surface, int i24, int i39) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 27, NM(new bf(this, surface, i24, i39, (byte) 2)));
    }

    @Override // b58.w
    public final void JX(t tVar, int i, int i24) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 34, NM(new b14.b0(i24, (byte) 5)));
    }

    @Override // b58.w
    public final void K2(t tVar, int i, int i24) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 34, NM(new b14.b0(i24, (byte) 6)));
    }

    @Override // b58.w
    public final void K8(t tVar, int i, Bundle bundle, Bundle bundle2) {
        N0(tVar, i, bundle, bundle2, false);
    }

    @Override // b58.w
    public final void KH(t tVar, int i, final int i24, final int i39, final int i100) {
        if (tVar == null || i24 < 0 || i39 < i24 || i100 < 0) {
            return;
        }
        BB(tVar, i, 20, NM(new b08.p() { // from class: b58.f7
            @Override // b08.p
            public final void accept(Object obj) {
                ((g2) obj).DK(i24, i39, i100);
            }
        }));
    }

    @Override // b58.w
    public final void KK(t tVar, int i, Bundle bundle) {
        if (tVar == null || bundle == null) {
            return;
        }
        try {
            gc gcVarB = gc.B(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                d7 d7Var = (d7) this.Q.get();
                if (d7Var == null || d7Var.N()) {
                    return;
                }
                NF(new cl(this, tVar.asBinder(), i, gcVarB, (byte) 1));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // b58.w
    public final void KP(t tVar, int i, int i24, Bundle bundle) {
        if (tVar == null || bundle == null || i24 < 0) {
            return;
        }
        byte b = 2;
        BB(tVar, i, 20, new fg(new b15.d(new c9(bundle, b), new f5(this, i24, b), (byte) 19), (byte) 1));
    }

    @Override // b58.w
    public final void L3(t tVar, int i, float f) {
        if (tVar == null || f <= 0.0f) {
            return;
        }
        BB(tVar, i, 13, NM(new b14.z(f, (byte) 3)));
    }

    @Override // b58.w
    public final void L6(t tVar, int i, boolean z) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 26, NM(new b14.b1((byte) 4, z)));
    }

    @Override // b58.w
    public final void LF(t tVar, int i, int i24) {
        if (tVar == null || i24 < 0) {
            return;
        }
        BB(tVar, i, 10, new b05.d2((Object) new f5(this, i24, (byte) 0), (byte) 17));
    }

    @Override // b58.w
    public final void LK(t tVar, int i, int i24) {
        if (tVar == null || i24 < 0) {
            return;
        }
        BB(tVar, i, 20, new b05.d2((Object) new f5(this, i24, (byte) 4), (byte) 17));
    }

    @Override // b58.w
    public final void LQ(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        N8(tVar, i, new f6(this, (byte) 4));
    }

    @Override // b58.w
    public final void LR(t tVar, int i, IBinder iBinder, int i24, long j) {
        if (tVar == null || iBinder == null) {
            return;
        }
        if (i24 == -1 || i24 >= 0) {
            BB(tVar, i, 20, new fg(new b15.d(new b15.h(iBinder, i24, j), new f8((byte) 8), (byte) 18), (byte) 1));
        }
    }

    @Override // b58.w
    public final void M1(t tVar, int i, Bundle bundle) {
        if (tVar == null || bundle == null) {
            return;
        }
        try {
            BB(tVar, i, 13, NM(new bc_(new b05.ch(bundle.getFloat(b05.ch.G, 1.0f), bundle.getFloat(b05.ch.H, 1.0f)), (byte) 2)));
        } catch (RuntimeException e) {
            b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e);
        }
    }

    @Override // b58.w
    public final void M9(t tVar, int i, Bundle bundle) {
        if (tVar == null || bundle == null) {
            return;
        }
        BB(tVar, i, 19, new fg(new c9(bundle, (byte) 4), (byte) 1));
    }

    @Override // b58.w
    public final void MF(t tVar, int i, int i24, int i39) {
        if (tVar == null || i24 < 0) {
            return;
        }
        BB(tVar, i, 33, NM(new b14.x(i24, i39, (byte) 4)));
    }

    @Override // b58.w
    public final void MJ(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 26, NM(new b55.b((byte) 18)));
    }

    @Override // b58.w
    public final void MM(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        N8(tVar, i, new f6(this, (byte) 5));
    }

    @Override // b58.w
    public final void MS(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 24, NM(new f8((byte) 2)));
    }

    @Override // b58.w
    public final void MW(t tVar, int i, int i24, int i39, IBinder iBinder) {
        if (tVar == null || iBinder == null || i24 < 0 || i39 < i24) {
            return;
        }
        BB(tVar, i, 20, new fg(new b15.d(new f4(iBinder, (byte) 0), new f2(this, i24, i39), (byte) 19), (byte) 1));
    }

    @Override // b58.w
    public final void N0(final t tVar, final int i, Bundle bundle, Bundle bundle2, boolean z) {
        Bundle bundleM = b08.bx.M(bundle2);
        if (tVar == null || bundle == null || bundleM == null) {
            return;
        }
        try {
            final g6 g6VarB = g6.B(bundle);
            if (!f.Q(g6VarB.C)) {
                N9(tVar, i, g6VarB, 0, new fg(new b55.b(z, g6VarB, bundleM), (byte) 1));
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                final d7 d7Var = (d7) this.Q.get();
                if (d7Var == null || d7Var.N()) {
                    return;
                }
                final IBinder iBinderAsBinder = tVar.asBinder();
                NF(new Runnable() { // from class: b58.fh
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6 g6Var = g6VarB;
                        String str = g6Var.C;
                        d7 d7Var2 = d7Var;
                        int i24 = i;
                        ft ftVar = this.CF;
                        h0 h0Var = ftVar.R;
                        cw cwVarZ = h0Var.Z(iBinderAsBinder);
                        if (cwVarZ == null || !h0Var.BD(cwVarZ)) {
                            return;
                        }
                        try {
                            f fVarD = f.D(g6Var);
                            Object obj = fVarD.M;
                            int i39 = fVarD.C;
                            if (!fVarD.B()) {
                                b08.g.P("MediaSessionStub", "Can't execute predefined custom command: " + str);
                                ft.NL(d7Var2, cwVarZ, i24, new gc(-6));
                                return;
                            }
                            g6 g6Var2 = fVarD.B;
                            if (g6Var2 != null) {
                                l58.m.B2(g6Var2.B == 40010);
                                ftVar.N9(tVar, i24, null, 40010, new fg(new fk(fVarD), (byte) 1));
                                return;
                            }
                            d7Var2.B2();
                            g2 g2Var = d7Var2.Z;
                            boolean zBooleanValue = false;
                            if (i39 == 1) {
                                if (obj != null) {
                                    zBooleanValue = ((Boolean) obj).booleanValue();
                                } else if (!g2Var.CK()) {
                                    zBooleanValue = true;
                                }
                            }
                            if (zBooleanValue) {
                                ftVar.ND(cwVarZ, i24);
                            } else if (i39 == 31) {
                                obj.getClass();
                                ftVar.NG(cwVarZ, i24, 31, new fg(new b15.d(new b05.d2((b05.c5) obj, (byte) 19), new f8((byte) 8), (byte) 18), (byte) 1));
                            } else {
                                ftVar.NG(cwVarZ, i24, i39, ft.NM(new fk(fVarD)));
                            }
                            h0Var.T(cwVarZ);
                        } catch (RuntimeException e) {
                            b08.g.Q("MediaSessionStub", "Failed to convert predefined custom command: " + str, e);
                            ft.NL(d7Var2, cwVarZ, i24, new gc(-3));
                        }
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // b58.w
    public final void N5(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 24, NM(new b55.b((byte) 14)));
    }

    @Override // b58.w
    public final void N6(t tVar, int i) {
        if (tVar == null) {
            return;
        }
        BB(tVar, i, 8, NM(new b55.b((byte) 16)));
    }

    public final void N8(t tVar, int i, fp fpVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            d7 d7Var = (d7) this.Q.get();
            if (d7Var == null || d7Var.N()) {
                return;
            }
            NF(new cl(this, tVar.asBinder(), fpVar, i));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public final void N9(t tVar, final int i, final g6 g6Var, final int i24, final fq fqVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final d7 d7Var = (d7) this.Q.get();
            if (d7Var == null || d7Var.N()) {
                return;
            }
            final IBinder iBinderAsBinder = tVar.asBinder();
            NF(new Runnable() { // from class: b58.ff
                @Override // java.lang.Runnable
                public final void run() {
                    h0 h0Var = this.CF.R;
                    cw cwVarZ = h0Var.Z(iBinderAsBinder);
                    if (cwVarZ == null || !h0Var.BD(cwVarZ)) {
                        return;
                    }
                    g6 g6Var2 = g6Var;
                    d7 d7Var2 = d7Var;
                    int i39 = i;
                    if (g6Var2 == null) {
                        h0Var.BR();
                        k kVar = (k) ((d0.j) h0Var.CH).get(cwVarZ);
                        if (kVar == null || !kVar.F.B(i24)) {
                            ft.NL(d7Var2, cwVarZ, i39, new gc(-4));
                            return;
                        }
                    } else if (!h0Var.BH(cwVarZ, g6Var2)) {
                        ft.NL(d7Var2, cwVarZ, i39, new gc(-4));
                        return;
                    }
                    fqVar.Q(d7Var2, cwVarZ, i39);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public final int NC(cw cwVar, g2 g2Var, int i) {
        if (g2Var.DW(17)) {
            h0 h0Var = this.R;
            if (!h0Var.BG(cwVar, 17) && h0Var.BG(cwVar, 16)) {
                return g2Var.DD() + i;
            }
        }
        return i;
    }

    public final void ND(cw cwVar, int i) {
        NG(cwVar, i, 1, NM(new b15.d(this, cwVar, (byte) 16)));
    }

    public final void NF(Runnable runnable) {
        d7 d7Var = (d7) this.Q.get();
        if (d7Var != null) {
            b08.bx.BN(d7Var.P, runnable);
        }
    }

    public final void NG(final cw cwVar, final int i, int i24, final fq fqVar) {
        WeakReference weakReference = this.Q;
        d7 d7Var = (d7) weakReference.get();
        if (d7Var != null) {
            l58.m.B2(Looper.myLooper() == d7Var.P.getLooper());
        }
        final d7 d7Var2 = (d7) weakReference.get();
        if (d7Var2 == null || d7Var2.N()) {
            return;
        }
        h0 h0Var = this.R;
        if (h0Var.BD(cwVar)) {
            if (!h0Var.BG(cwVar, i24)) {
                NL(d7Var2, cwVar, i, new gc(-4));
                return;
            }
            int iB8 = d7Var2.G.B8(d7Var2.Z(cwVar), i24);
            if (iB8 != 0) {
                NL(d7Var2, cwVar, i, new gc(iB8));
                return;
            }
            if (i24 != 27) {
                h0Var.M(cwVar, i24, new j() { // from class: b58.fd
                    @Override // b58.j
                    public final o56.bd run() {
                        return (o56.bd) fqVar.Q(d7Var2, cwVar, i);
                    }
                });
                return;
            }
            d7Var2.B3 = cwVar;
            fqVar.Q(d7Var2, cwVar, i);
            d7Var2.B3 = null;
            h0Var.M(cwVar, i24, new fc());
        }
    }

    public final void NH() {
        this.Q.clear();
        h0 h0Var = this.R;
        ((WeakReference) h0Var.CJ).clear();
        o51.c0 c0VarX = h0Var.X();
        int size = c0VarX.size();
        int i = 0;
        while (i < size) {
            Object obj = c0VarX.get(i);
            i++;
            cw cwVar = (cw) obj;
            h0Var.BN(cwVar);
            cv cvVar = cwVar.G;
            if (cvVar != null) {
                cvVar.K();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.S;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            cv cvVar2 = ((cw) it.next()).G;
            if (cvVar2 != null) {
                cvVar2.K();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void NJ(b05.cn cnVar, Map map) {
        String str;
        Object obj = cnVar.F;
        if (obj != null) {
            HashMap map2 = (HashMap) map;
            if (map2.containsKey(obj) || (str = (String) this.Z.get(obj)) == null) {
                return;
            }
            map2.put(obj, str);
        }
    }

    public final void NK(b05.cn cnVar, Map map) {
        String str;
        Object obj = cnVar.B;
        if (obj != null) {
            HashMap map2 = (HashMap) map;
            if (map2.containsKey(obj) || (str = (String) this.X.get(obj)) == null) {
                return;
            }
            map2.put(obj, str);
        }
    }

    public final g0 NN(g0 g0Var) {
        fs fsVar;
        b05.f8 f8Var = g0Var.M;
        b05.cn cnVar = g0Var.F;
        b05.cn cnVar2 = g0Var.G;
        gb gbVar = g0Var.D;
        if (f8Var.T()) {
            return g0Var;
        }
        if (!Objects.equals(this.B1, f8Var) || (fsVar = this.B2) == null) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            b05.f7 f7Var = new b05.f7();
            for (int i = 0; i < f8Var.S(); i++) {
                f8Var.R(i, f7Var);
                Object obj = f7Var.B;
                if (obj != null && !map.containsKey(obj)) {
                    String string = (String) this.X.get(f7Var.B);
                    Object obj2 = f7Var.B;
                    if (string == null) {
                        int i24 = this.B0;
                        this.B0 = i24 + 1;
                        String str = b08.bx.B;
                        string = Integer.toString(i24, 36);
                    }
                    map.put(obj2, string);
                }
            }
            b05.f5 f5Var = new b05.f5();
            for (int i39 = 0; i39 < f8Var.K(); i39++) {
                f8Var.H(i39, f5Var, true);
                Object obj3 = f5Var.C;
                if (obj3 != null && !map2.containsKey(obj3)) {
                    String string2 = (String) this.Z.get(f5Var.C);
                    Object obj4 = f5Var.C;
                    if (string2 == null) {
                        int i100 = this.B0;
                        this.B0 = i100 + 1;
                        String str2 = b08.bx.B;
                        string2 = Integer.toString(i100, 36);
                    }
                    map2.put(obj4, string2);
                }
                Object obj5 = f5Var.B;
                if (obj5 != null && !map2.containsKey(obj5)) {
                    String string3 = (String) this.Z.get(f5Var.B);
                    Object obj6 = f5Var.B;
                    if (string3 == null) {
                        int i101 = this.B0;
                        this.B0 = i101 + 1;
                        String str3 = b08.bx.B;
                        string3 = Integer.toString(i101, 36);
                    }
                    map2.put(obj6, string3);
                }
            }
            NK(gbVar.B, map);
            NK(cnVar, map);
            NK(cnVar2, map);
            NJ(gbVar.B, map2);
            NJ(cnVar, map2);
            NJ(cnVar2, map2);
            this.X = o51.bq.N(map);
            this.Z = o51.bq.N(map2);
            this.B1 = f8Var;
            fsVar = new fs(f8Var, this.X, this.Z);
            this.B2 = fsVar;
        }
        gb gbVar2 = new gb(B7(gbVar.B), gbVar.C, gbVar.D, gbVar.F, gbVar.G, gbVar.H, gbVar.J, gbVar.K, gbVar.L, gbVar.M);
        b05.cn cnVarB7 = B7(cnVar);
        b05.cn cnVarB8 = B7(cnVar2);
        PlaybackException playbackException = g0Var.B;
        int i102 = g0Var.C;
        int i103 = g0Var.H;
        b05.ch chVar = g0Var.J;
        int i104 = g0Var.K;
        boolean z = g0Var.L;
        int i105 = g0Var.N;
        b05.fs fsVar2 = g0Var.P;
        b05.c8 c8Var = g0Var.Q;
        float f = g0Var.R;
        float f22 = g0Var.S;
        int i106 = g0Var.T;
        b05.h hVar = g0Var.V;
        b07.f fVar = g0Var.W;
        b05.b1 b1Var = g0Var.X;
        int i107 = g0Var.Z;
        boolean z8 = g0Var.B0;
        boolean z10 = g0Var.B1;
        int i108 = g0Var.B2;
        boolean z11 = g0Var.B3;
        boolean z12 = g0Var.B4;
        int i109 = g0Var.B5;
        int i110 = g0Var.B6;
        b05.c8 c8Var2 = g0Var.B7;
        long j = g0Var.B8;
        long j30 = g0Var.B9;
        long j60 = g0Var.BB;
        b05.fj fjVar = g0Var.BC;
        b05.fg fgVar = g0Var.BD;
        l58.m.B2(fsVar.T() || gbVar2.B.C < fsVar.G.S());
        return new g0(playbackException, i102, gbVar2, cnVarB7, cnVarB8, i103, chVar, i104, z, fsVar2, fsVar, i105, c8Var, f, f22, hVar, i106, fVar, b1Var, i107, z8, z10, i108, i109, i110, z11, z12, c8Var2, j, j30, j60, fjVar, fgVar);
    }

    public final g0 NP(g0 g0Var) {
        o51.c0 c0Var = g0Var.BC.B;
        o51.bp bpVar = new o51.bp(4, (byte) 27);
        b19.bd bdVarB = o51.c3.B();
        for (int i = 0; i < c0Var.size(); i++) {
            b05.f9 f9Var = ((b05.fh) c0Var.get(i)).C;
            String str = f9Var.C;
            String string = (String) this.T.get(f9Var);
            if (string == null) {
                StringBuilder sb = new StringBuilder();
                int i24 = this.W;
                this.W = i24 + 1;
                String str2 = b08.bx.B;
                sb.append(Integer.toString(i24, 36));
                sb.append("-");
                sb.append(str);
                string = sb.toString();
            }
            bpVar.BQ(f9Var, string);
            bdVarB.BG(str, string);
        }
        this.T = bpVar.BP();
        this.V = bdVarB.N(false);
        o51.bw bwVarN = o51.c0.N();
        for (int i39 = 0; i39 < c0Var.size(); i39++) {
            b05.fh fhVar = (b05.fh) c0Var.get(i39);
            bwVarN.D(new b05.fh(NQ(fhVar.C), fhVar.D, fhVar.F, fhVar.G));
        }
        g0 g0VarC = g0Var.C(new b05.fj(bwVarN.J()));
        b05.fg fgVar = g0VarC.BD;
        if (fgVar.BF.isEmpty()) {
            return g0VarC;
        }
        b05.ff ffVarD = fgVar.B().D();
        o51.f3 it = fgVar.BF.values().iterator();
        while (it.hasNext()) {
            b05.fb fbVar = (b05.fb) it.next();
            ffVarD.B(new b05.fb(NQ(fbVar.B), fbVar.C));
        }
        return g0VarC.S(ffVarD.C());
    }

    public final b05.f9 NQ(b05.f9 f9Var) {
        int i = f9Var.B;
        String str = (String) this.T.get(f9Var);
        if (str == null) {
            str = f9Var.C;
        }
        int i24 = 0;
        while (true) {
            b05.bb[] bbVarArr = f9Var.F;
            if (i24 >= i) {
                return new b05.f9(str, bbVarArr);
            }
            if (bbVarArr[i24].R != null) {
                b05.bb[] bbVarArr2 = new b05.bb[i];
                for (int i39 = 0; i39 < i; i39++) {
                    b05.bb bbVar = bbVarArr[i39];
                    String str2 = bbVar.R;
                    String str3 = str2 != null ? (String) this.V.get(str2) : null;
                    if (str3 != null) {
                        b05.b9 b9VarB = bbVar.B();
                        b9VarB.Q = str3;
                        bbVarArr2[i39] = new b05.bb(b9VarB);
                    } else {
                        bbVarArr2[i39] = bbVar;
                    }
                }
                return new b05.f9(str, bbVarArr2);
            }
            i24++;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i24) {
        byte b = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        byte b44 = 0;
        byte b56 = 19;
        byte b78 = 3;
        switch (i) {
            case 3002:
                DX(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                H6(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3004:
                MJ(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3005:
                BX(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3006:
                L6(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3007:
                D1(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                FM(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR), parcel.readLong());
                return true;
            case 3009:
                D1(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                HL(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                HL(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                LR(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                CS(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3014:
                KK(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR));
                return true;
            case 3015:
                JD(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                t tVarB4 = cc.B4(parcel.readStrongBinder());
                int i39 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                N0(tVarB4, i39, (Bundle) fw.N(parcel, creator), (Bundle) fw.N(parcel, creator), false);
                return true;
            case 3017:
                F6(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3018:
                GL(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3019:
                LK(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3020:
                HM(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3021:
                t tVarB5 = cc.B4(parcel.readStrongBinder());
                int i100 = parcel.readInt();
                if (tVarB5 != null) {
                    BB(tVarB5, i100, 20, NM(new f8((byte) 6)));
                }
                return true;
            case 3022:
                DV(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3023:
                KH(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3024:
                H2(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3025:
                LQ(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3026:
                HN(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3027:
                M1(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR));
                return true;
            case 3028:
                L3(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3029:
                t tVarB6 = cc.B4(parcel.readStrongBinder());
                int i101 = parcel.readInt();
                Bundle bundle = (Bundle) fw.N(parcel, Bundle.CREATOR);
                if (tVarB6 != null && bundle != null) {
                    BB(tVarB6, i101, 20, new fg(new b15.d(new c9(bundle, b78), new b55.b((byte) 28), b56), b));
                }
                return true;
            case 3030:
                H4(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR));
                return true;
            case 3031:
                t tVarB7 = cc.B4(parcel.readStrongBinder());
                int i102 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (tVarB7 != null && strongBinder != null) {
                    BB(tVarB7, i102, 20, new fg(new b15.d(new f4(strongBinder, (byte) 2), new b55.b((byte) 27), b56), b));
                }
                return true;
            case 3032:
                CL(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3033:
                M9(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR));
                return true;
            case 3034:
                CT(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3035:
                F0(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3036:
                C5(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3037:
                LF(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3038:
                DH(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                return true;
            case 3039:
                BS(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                return true;
            case 3040:
                H0(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3041:
                CF(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3042:
                DJ(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3043:
                N6(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3044:
                GH(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Surface) fw.N(parcel, Surface.CREATOR));
                return true;
            case 3045:
                HQ(cc.B4(parcel.readStrongBinder()));
                return true;
            case 3046:
                CW(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3047:
                MM(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3048:
                DN(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR));
                return true;
            case 3049:
                t tVarB8 = cc.B4(parcel.readStrongBinder());
                int i103 = parcel.readInt();
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) fw.N(parcel, Bundle.CREATOR);
                if (tVarB8 != null && string != null && bundle2 != null) {
                    if (TextUtils.isEmpty(string)) {
                        b08.g.P("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            N9(tVarB8, i103, null, 40010, new fg(new b55.b(string, b05.cz.B(bundle2)), b));
                        } catch (RuntimeException e) {
                            b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for Rating", e);
                        }
                    }
                }
                return true;
            case 3050:
                t tVarB9 = cc.B4(parcel.readStrongBinder());
                int i104 = parcel.readInt();
                Bundle bundle3 = (Bundle) fw.N(parcel, Bundle.CREATOR);
                if (tVarB9 != null && bundle3 != null) {
                    try {
                        N9(tVarB9, i104, null, 40010, new fg(new f8(b05.cz.B(bundle3)), b));
                    } catch (RuntimeException e14) {
                        b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for Rating", e14);
                    }
                }
                return true;
            case 3051:
                MF(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3052:
                K2(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3053:
                JX(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3054:
                FD(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                return true;
            case 3055:
                KP(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR));
                return true;
            case 3056:
                MW(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3057:
                HB(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fw.N(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3058:
                N5(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3059:
                MS(cc.B4(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3060:
                t tVarB10 = cc.B4(parcel.readStrongBinder());
                int i105 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                N0(tVarB10, i105, (Bundle) fw.N(parcel, creator2), (Bundle) fw.N(parcel, creator2), parcel.readInt() != 0);
                return true;
            case 3061:
                JN(cc.B4(parcel.readStrongBinder()), parcel.readInt(), (Surface) fw.N(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt());
                return true;
            case 3062:
                HZ(cc.B4(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            default:
                switch (i) {
                    case 4001:
                        t tVarB11 = cc.B4(parcel.readStrongBinder());
                        int i106 = parcel.readInt();
                        Bundle bundle4 = (Bundle) fw.N(parcel, Bundle.CREATOR);
                        if (tVarB11 != null) {
                            if (bundle4 != null) {
                                try {
                                    cd.B(bundle4);
                                } catch (RuntimeException e97) {
                                    b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e97);
                                }
                            }
                            N9(tVarB11, i106, null, 50000, new fg(new f8(b78), b44));
                            break;
                        }
                        return true;
                    case 4002:
                        t tVarB12 = cc.B4(parcel.readStrongBinder());
                        int i107 = parcel.readInt();
                        String string2 = parcel.readString();
                        if (tVarB12 != null) {
                            if (TextUtils.isEmpty(string2)) {
                                b08.g.P("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            N9(tVarB12, i107, null, 50004, new fg(new b55.b((byte) 22), b44));
                            return true;
                        }
                        return true;
                    case 4003:
                        t tVarB13 = cc.B4(parcel.readStrongBinder());
                        int i108 = parcel.readInt();
                        String string3 = parcel.readString();
                        int i109 = parcel.readInt();
                        int i110 = parcel.readInt();
                        Bundle bundle5 = (Bundle) fw.N(parcel, Bundle.CREATOR);
                        if (tVarB13 != null) {
                            if (TextUtils.isEmpty(string3)) {
                                b08.g.P("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (i109 < 0) {
                                b08.g.P("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (i110 < 1) {
                                b08.g.P("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle5 != null) {
                                    try {
                                        cd.B(bundle5);
                                    } catch (RuntimeException e100) {
                                        b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e100);
                                    }
                                }
                                N9(tVarB13, i108, null, 50003, new fg(new b55.b((byte) 13), b44));
                            }
                            break;
                        }
                        return true;
                    case 4004:
                        t tVarB14 = cc.B4(parcel.readStrongBinder());
                        int i111 = parcel.readInt();
                        String string4 = parcel.readString();
                        Bundle bundle6 = (Bundle) fw.N(parcel, Bundle.CREATOR);
                        if (tVarB14 != null) {
                            if (TextUtils.isEmpty(string4)) {
                                b08.g.P("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle6 != null) {
                                    try {
                                        cd.B(bundle6);
                                    } catch (RuntimeException e101) {
                                        b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e101);
                                    }
                                }
                                N9(tVarB14, i111, null, 50005, new fg(new f8((byte) 7), b44));
                            }
                            break;
                        }
                        return true;
                    case 4005:
                        t tVarB15 = cc.B4(parcel.readStrongBinder());
                        int i112 = parcel.readInt();
                        String string5 = parcel.readString();
                        int i113 = parcel.readInt();
                        int i114 = parcel.readInt();
                        Bundle bundle7 = (Bundle) fw.N(parcel, Bundle.CREATOR);
                        if (tVarB15 != null) {
                            if (TextUtils.isEmpty(string5)) {
                                b08.g.P("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (i113 < 0) {
                                b08.g.P("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (i114 < 1) {
                                b08.g.P("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle7 != null) {
                                    try {
                                        cd.B(bundle7);
                                    } catch (RuntimeException e102) {
                                        b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e102);
                                    }
                                }
                                N9(tVarB15, i112, null, 50006, new fg(new b55.b((byte) 29), b44));
                            }
                            break;
                        }
                        return true;
                    case 4006:
                        t tVarB16 = cc.B4(parcel.readStrongBinder());
                        int i115 = parcel.readInt();
                        String string6 = parcel.readString();
                        Bundle bundle8 = (Bundle) fw.N(parcel, Bundle.CREATOR);
                        if (tVarB16 != null) {
                            if (TextUtils.isEmpty(string6)) {
                                b08.g.P("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle8 != null) {
                                    try {
                                        cd.B(bundle8);
                                    } catch (RuntimeException e103) {
                                        b08.g.Q("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e103);
                                    }
                                }
                                N9(tVarB16, i115, null, 50001, new fg(new f8((byte) 5), b44));
                            }
                            break;
                        }
                        return true;
                    case 4007:
                        t tVarB17 = cc.B4(parcel.readStrongBinder());
                        int i116 = parcel.readInt();
                        String string7 = parcel.readString();
                        if (tVarB17 != null) {
                            if (TextUtils.isEmpty(string7)) {
                                b08.g.P("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            N9(tVarB17, i116, null, 50002, new fg(new b55.b((byte) 12), b44));
                            return true;
                        }
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i24);
                }
        }
    }
}
