package com.anthropic.claude.code.remote.devices;

import com.anthropic.claude.core.logging.EmptyDestination;
import f20.bh;
import g32.j;

/* JADX INFO: loaded from: classes4.dex */
public interface CloudSessionsSheetDestination extends j {
    public static final CreateEnvironment B = null;
    public static final Dismissed C = null;
    public static final EditEnvironment D = null;
    public static final Environments F = null;
    public static final NetworkAccess G = null;
    public static final NetworkSecrets H = null;
    public static final Sessions J = null;
    public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination\nsm0m1m2m3m4m5m6";

    public static final class CreateEnvironment extends g51.c implements CloudSessionsSheetDestination {
        public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.CreateEnvironment\ndoor\nc:M";
        public final bh B;

        public CreateEnvironment(bh bhVar) {
            this.B = bhVar;
        }
    }

    public static final class Dismissed extends g51.b implements CloudSessionsSheetDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-2050650077, "Dismissed");
        public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.Dismissed\no";
    }

    public static final class EditEnvironment extends g51.c implements CloudSessionsSheetDestination {
        public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.EditEnvironment\nenvironmentId\nc:T";
        public final String B;

        public EditEnvironment(String str) {
            this.B = str;
        }
    }

    public static final class Environments extends g51.b implements CloudSessionsSheetDestination {
        public static final Environments INSTANCE = new Environments(1892702982, "Environments");
        public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.Environments\no";
    }

    public static final class NetworkAccess extends g51.c implements CloudSessionsSheetDestination {
        public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.NetworkAccess\nediting\nc:?M";
        public final EditEnvironment B;

        public NetworkAccess(EditEnvironment editEnvironment) {
            this.B = editEnvironment;
        }
    }

    public static final class NetworkSecrets extends g51.c implements CloudSessionsSheetDestination {
        public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.NetworkSecrets\nediting\nname\nc:M:T";
        public final EditEnvironment B;
        public final String C;

        public NetworkSecrets(EditEnvironment editEnvironment, String str) {
            this.B = editEnvironment;
            this.C = str;
        }
    }

    public static final class Sessions extends g51.b implements CloudSessionsSheetDestination {
        public static final Sessions INSTANCE = new Sessions(-328782365, "Sessions");
        public static final String a = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.Sessions\no";
    }

    @Override // g32.j
    default int B() {
        return 2;
    }
}
