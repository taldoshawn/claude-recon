package f92;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fr extends p70.n implements p69.g {
    public static final fr CF = new fr(1, null, "", "d0e55838d72c", 1);

    @Override // p69.g
    public final Object invoke(Object obj) {
        bl blVar = (bl) obj;
        f72.bz bzVar = null;
        if (blVar.B()) {
            boolean zB = blVar.B();
            byte[] bArrC = blVar.C();
            Map map = fz.B;
            bzVar = new f72.bz(zB, new fx(fz.B(zB ? "RecentsService/MoveSidebarPin" : "RecentsService/SetCodeProjectOrder"), bArrC));
        }
        Map map2 = fz.B;
        return bzVar == null ? new f72.bz(false, null) : bzVar;
    }
}
