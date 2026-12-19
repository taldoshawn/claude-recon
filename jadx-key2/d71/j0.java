package d71;

import com.anthropic.claude.core.telemetry.SilentException;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j0 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k64.n CG;

    public /* synthetic */ j0(k64.n nVar, byte b) {
        this.CF = b;
        this.CG = nVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                SilentException.B(new SilentException("Artifact viewer file save failed: ".concat((String) obj)), g59.z.CG, null, 6);
                j78.cf.CK(this.CG, R.string._0_resource_name_obfuscated_res_0x7f1412db, null, null, null, false, 30);
                break;
            default:
                j78.cf.CK(this.CG, R.string._0_resource_name_obfuscated_res_0x7f14124e, null, k64.k.CG, h93.k.CH, false, 2);
                break;
        }
        return b2Var;
    }
}
