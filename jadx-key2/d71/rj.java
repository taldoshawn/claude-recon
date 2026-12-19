package d71;

import android.webkit.PermissionRequest;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rj implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ PermissionRequest CG;

    public /* synthetic */ rj(PermissionRequest permissionRequest, byte b) {
        this.CF = b;
        this.CG = permissionRequest;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        PermissionRequest permissionRequest = this.CG;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (b) {
            case 0:
                if (!zBooleanValue) {
                    permissionRequest.deny();
                } else {
                    permissionRequest.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
                }
                break;
            default:
                if (!zBooleanValue) {
                    permissionRequest.deny();
                } else {
                    permissionRequest.grant(permissionRequest.getResources());
                }
                break;
        }
        return b2Var;
    }
}
