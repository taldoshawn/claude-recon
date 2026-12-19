package d71;

import android.content.Context;
import android.media.MediaExtractor;
import android.net.Uri;
import c70.x3;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Context CG;

    public /* synthetic */ g(Context context, byte b) {
        this.CF = b;
        this.CG = context;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        Context context = this.CG;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Uri uri = Uri.parse((String) obj);
                uri.getClass();
                return Boolean.valueOf(k54.g.M(context, uri, "ArtifactViewerExternalLink", false, zBooleanValue));
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    return d72.nw.BG(context, iIntValue, iIntValue2, mediaExtractor);
                } finally {
                    mediaExtractor.release();
                }
            default:
                k92.b6 b6Var = (k92.b6) obj;
                return k88.b2.G(context, k88.b2.H(new k88.h3(((com.anthropic.claude.widget.codesessions.q.b) obj2).B, null, k88.kc.CF, b6Var.B, b6Var.C)), x3.CODE_SESSIONS);
        }
    }
}
