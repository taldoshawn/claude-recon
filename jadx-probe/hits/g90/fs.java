package g90;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes6.dex */
public final class fs implements p69.g {
    public static final fs CF = new fs();

    @Override // p69.g
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((l6.d) obj).B;
        boolean z = false;
        if (k56.cr.B8(((long) keyEvent.getKeyCode()) << 32) && (keyEvent.getFlags() & 8) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
