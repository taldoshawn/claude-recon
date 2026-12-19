package f4;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class bw {
    public Integer B;

    public final Integer B(KeyEvent keyEvent) {
        int iS = l6.g.S(keyEvent);
        if ((Integer.MIN_VALUE & iS) != 0) {
            this.B = Integer.valueOf(iS & Integer.MAX_VALUE);
            return null;
        }
        Integer num = this.B;
        if (num == null) {
            return Integer.valueOf(iS);
        }
        this.B = null;
        Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), iS));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iS = numValueOf.intValue();
        }
        return Integer.valueOf(iS);
    }
}
