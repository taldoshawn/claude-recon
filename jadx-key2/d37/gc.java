package d37;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.HandlerThread;
import android.os.Looper;
import d98.mm;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class gc implements b00.v {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;

    public /* synthetic */ gc(b00.w wVar, Object obj, byte b) {
        this.B = b;
        this.C = obj;
    }

    @Override // b00.v
    public final void B() {
        g74.b1 b1Var;
        d44.bn bnVarB;
        d44.dt dtVarF;
        d44.dv dvVarB;
        d44.dt dtVarF2;
        switch (this.B) {
            case 0:
                p90.c7 c7Var = (p90.c7) ((p70.b7) this.C).CF;
                if (c7Var != null) {
                    c7Var.J(null);
                    return;
                }
                return;
            case 1:
                d44.cs csVar = (d44.cs) this.C;
                csVar.B7 = false;
                for (d44.f5 f5Var : csVar.Q) {
                    int i = csVar.B0.B;
                    d44.ff ffVar = (d44.ff) f5Var;
                    LinkedHashMap linkedHashMap = ffVar.H;
                    linkedHashMap.remove(new g74.b1(i));
                    d44.p pVar = ffVar.C;
                    d44.l lVar = (d44.l) pVar.P.getValue();
                    if (lVar == null || (dvVarB = lVar.B()) == null || (dtVarF2 = dvVarB.F()) == null) {
                        d44.k kVar = (d44.k) pVar.Q.getValue();
                        b1Var = null;
                        if (kVar != null && (bnVarB = kVar.B()) != null && (dtVarF = bnVarB.F()) != null) {
                            b1Var = new g74.b1(dtVarF.B38());
                        }
                    } else {
                        b1Var = new g74.b1(dtVarF2.B38());
                    }
                    if (b1Var != null && b1Var.B == i) {
                        pVar.K(null);
                        pVar.J(null);
                        Iterator it = p52.b2.DT(linkedHashMap.values()).iterator();
                        while (it.hasNext()) {
                            ((p69.b) it.next()).invoke();
                        }
                    }
                }
                csVar.B3.B8();
                d44.bw bwVar = csVar.C;
                b99.b bVar = csVar.B6;
                d44.bb bbVarB = bwVar.B();
                if (bbVarB != null) {
                    if (bbVarB.KF != bVar) {
                        bbVarB = null;
                    }
                    if (bbVarB != null) {
                        bbVarB.KF = null;
                        Iterator it2 = p52.b2.DT(bwVar.D).iterator();
                        while (it2.hasNext()) {
                            ((p69.b) it2.next()).invoke();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                mm mmVar = (mm) this.C;
                mmVar.B87 = true;
                c63.d dVar = mmVar.BG5.BZ;
                h9.cj cjVar = (h9.cj) dVar.CG;
                Boolean bool = Boolean.FALSE;
                cjVar.setValue(bool);
                ((h9.cj) dVar.CH).setValue(bool);
                return;
            default:
                j29.bh bhVar = (j29.bh) this.C;
                bhVar.getClass();
                Looper.getMainLooper().getQueue().removeIdleHandler(bhVar.G);
                j61.b bVar2 = bhVar.F;
                Sensor sensor = bVar2.D;
                if (sensor != null) {
                    HandlerThread handlerThread = bVar2.G;
                    synchronized (bVar2.F) {
                        bVar2.G = null;
                        j61.c cVar = bVar2.B;
                        cVar.B = null;
                        cVar.G = 0;
                    }
                    SensorManager sensorManager = bVar2.C;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(bVar2, sensor);
                    }
                    if (handlerThread != null) {
                        handlerThread.quit();
                    }
                    bVar2.C = null;
                    bVar2.D = null;
                    return;
                }
                return;
        }
    }
}
