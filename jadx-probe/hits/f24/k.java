package f24;

import android.app.NotificationManager;
import android.content.Context;
import com.anthropic.claude.code.remote.notification.CCRPermissionActionWorker;
import d98.dc8;
import f44.fs;
import g39.b4;
import g39.b5;
import g42.b8;
import g42.b9;
import g42.bd;
import g42.bj;
import g59.b1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import p51.b2;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ CCRPermissionActionWorker CK;
    public final /* synthetic */ boolean CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(CCRPermissionActionWorker cCRPermissionActionWorker, boolean z, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = cCRPermissionActionWorker;
        this.CL = z;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object next;
        g39.s sVar;
        byte b = this.CH;
        p59.b bVar = p59.b.CF;
        CCRPermissionActionWorker cCRPermissionActionWorker = this.CK;
        Object obj2 = b2.B;
        byte b44 = 0;
        switch (b) {
            case 0:
                g53.m mVar = cCRPermissionActionWorker.CN;
                l lVar = cCRPermissionActionWorker.CM;
                p51.j.F(obj);
                byte b56 = 2;
                if (!this.CJ) {
                    String str = lVar.F;
                    String str2 = lVar.G;
                    this.CJ = true;
                    obj = f07.x.C6(mVar, str, str2, "CCRPermissionActionWorker", new e82.b(this, b56));
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (mVar.BB(lVar.F, lVar.G)) {
                    cCRPermissionActionWorker.M(true);
                } else {
                    b8 b8Var = new b8(lVar.B, lVar.F, lVar.G, lVar.C, lVar.JX, this.CL);
                    Context context = cCRPermissionActionWorker.CF;
                    f fVar = new f(cCRPermissionActionWorker, (byte) 2);
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        String str3 = b8Var.G;
                        g42.s sVar2 = str3 != null ? (g42.s) b9.B.B(g51.p.B(g42.s.class), str3) : null;
                        if (sVar2 != null) {
                            HashMap map = bj.B;
                            String str4 = b8Var.C;
                            String str5 = b8Var.B;
                            if (str4 == null) {
                                str4 = null;
                            }
                            if (str4 == null) {
                                str4 = "";
                            }
                            int iL = bj.L(str4, j77.z.C0(str5), "");
                            String str6 = b8Var.C;
                            String str7 = b8Var.D;
                            b4 b4Var = b4.B;
                            fs fsVar = new fs(str6, b5.B3(b4.C(str6, str7, iL)), null, (byte) 2);
                            String str8 = sVar2.B;
                            Iterator it = g39.s.K5.iterator();
                            do {
                                next = null;
                                if (it.hasNext()) {
                                    next = it.next();
                                }
                                sVar = (g39.s) next;
                                if (sVar != null) {
                                    Object obj3 = bd.B;
                                    bd.B8(new dc8(fVar, notificationManager, iL, b8Var, context, sVar2, zBooleanValue, sVar, fsVar));
                                }
                            } while (!((g39.s) next).CF.equals(str8));
                            sVar = (g39.s) next;
                            if (sVar != null) {
                                Object obj4 = bd.B;
                                bd.B8(new dc8(fVar, notificationManager, iL, b8Var, context, sVar2, zBooleanValue, sVar, fsVar));
                            }
                        }
                    }
                }
                return obj2;
            default:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        if (!cCRPermissionActionWorker.F()) {
                            p90.b4 b4VarC = cCRPermissionActionWorker.JZ.C();
                            k kVar = new k(cCRPermissionActionWorker, this.CL, b44);
                            this.CJ = true;
                            if (p90.b9.BX(b4VarC, kVar, this) == bVar) {
                                obj2 = bVar;
                            }
                        }
                    }
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    b1 b1Var = b1.B;
                    b1.L(e14, "CCRPermissionActionWorker: posting the failed-answer notice threw", g59.z.CG, 8);
                }
                return obj2;
        }
    }
}
