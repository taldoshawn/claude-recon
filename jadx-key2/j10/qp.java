package j10;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface qp {
    static /* synthetic */ Object B(qp qpVar, int i, List list, boolean z, String str, String str2, p58.f fVar, int i24) {
        if ((i24 & 2) != 0) {
            i = 0;
        }
        if ((i24 & 4) != 0) {
            list = null;
        }
        boolean z8 = (i24 & 8) == 0;
        if ((i24 & 16) != 0) {
            z = false;
        }
        if ((i24 & 32) != 0) {
            str = null;
        }
        if ((i24 & 64) != 0) {
            str2 = null;
        }
        return ((qr) qpVar).G(100, i, list, z8, z, str, str2, fVar);
    }
}
