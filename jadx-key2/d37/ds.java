package d37;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
public final class ds implements b00.z {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Activity C;

    public /* synthetic */ ds(b00.x xVar, Activity activity, byte b) {
        this.B = b;
        this.C = activity;
    }

    @Override // b00.z
    public final void B() {
        byte b = this.B;
        Activity activity = this.C;
        switch (b) {
            case 0:
                activity.setRequestedOrientation(2);
                break;
            default:
                if (!activity.isChangingConfigurations()) {
                    activity.setRequestedOrientation(-1);
                }
                break;
        }
    }
}
