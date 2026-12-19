package com.anthropic.claude.login;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;
import h75.gf;
import h75.gt;

/* JADX INFO: loaded from: classes2.dex */
public interface OverlayScreens extends j {
    public static final MagicLinkVerify B = null;
    public static final None C = null;
    public static final String a = "com.anthropic.claude.login.OverlayScreens\nsm0m1";

    /* JADX INFO: loaded from: classes.dex */
    public static final class MagicLinkVerify extends g51.c implements OverlayScreens {
        public static final gf C = null;
        public static final String a = "com.anthropic.claude.login.OverlayScreens.MagicLinkVerify\nintentData\nc:m1";
        public final gt B;

        public MagicLinkVerify(gt gtVar) {
            this.B = gtVar;
        }
    }

    public static final class None extends g51.b implements OverlayScreens, EmptyDestination {
        public static final None INSTANCE = new None(-1618083799, null);
        public static final String a = "com.anthropic.claude.login.OverlayScreens.None\no";

        @Override // g51.b
        public final String toString() {
            return "None";
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
