package d71;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rs {
    public static final long B;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(500, p80.m.MILLISECONDS);
    }

    public static final boolean B(AudioManager audioManager) {
        List<AudioRecordingConfiguration> activeRecordingConfigurations = audioManager.getActiveRecordingConfigurations();
        activeRecordingConfigurations.getClass();
        if (activeRecordingConfigurations.isEmpty()) {
            return false;
        }
        for (AudioRecordingConfiguration audioRecordingConfiguration : activeRecordingConfigurations) {
            if (Build.VERSION.SDK_INT < 29 || !audioRecordingConfiguration.isClientSilenced()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00af A[Catch: all -> 0x00ea, PHI: r3 r4 r5 r6 r7 r8 r12 r13 r14
      0x00af: PHI (r3v3 android.media.AudioManager) = (r3v1 android.media.AudioManager), (r3v4 android.media.AudioManager) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r4v3 b08.b8) = (r4v1 b08.b8), (r4v4 b08.b8) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r5v2 d71.rq) = (r5v0 d71.rq), (r5v3 d71.rq) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r6v2 android.media.AudioFocusRequest) = (r6v0 android.media.AudioFocusRequest), (r6v3 android.media.AudioFocusRequest) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r7v1 p90.z) = (r7v6 p90.z), (r7v7 p90.z) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r8v1 p69.b) = (r8v6 p69.b), (r8v7 p69.b) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r12v2 android.content.Context) = (r12v0 android.content.Context), (r12v3 android.content.Context) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r13v1 boolean) = (r13v0 boolean), (r13v2 boolean) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r14v1 p69.b) = (r14v0 p69.b), (r14v2 p69.b) binds: [B:23:0x009e, B:37:0x00e7] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00ea, blocks: (B:34:0x00d5, B:36:0x00dd, B:29:0x00af, B:41:0x00ec), top: B:50:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd A[Catch: all -> 0x00ea, TryCatch #1 {all -> 0x00ea, blocks: (B:34:0x00d5, B:36:0x00dd, B:29:0x00af, B:41:0x00ec), top: B:50:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d1 -> B:33:0x00d4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object C(android.content.Context r12, boolean r13, p69.b r14, d71.rn r15) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.rs.C(android.content.Context, boolean, p69.b, d71.rn):java.lang.Object");
    }

    public static final p69.j D(boolean z, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Context applicationContext = ((Context) bfVar.Q(m4.bf.C)).getApplicationContext();
        return (p69.j) g51.r.C(bfVar, bfVar.L(applicationContext), new rr((Object) applicationContext, z, (byte) 0));
    }
}
