package d71;

import android.media.AudioManager;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class rq extends AudioManager.AudioRecordingCallback {
    public final /* synthetic */ b72.g B;
    public final /* synthetic */ p90.b0 C;

    public rq(b72.g gVar, p90.b0 b0Var) {
        this.B = gVar;
        this.C = b0Var;
    }

    @Override // android.media.AudioManager.AudioRecordingCallback
    public final void onRecordingConfigChanged(List list) {
        if (((Boolean) this.B.invoke()).booleanValue()) {
            this.C.C5(p51.b2.B);
        }
    }
}
