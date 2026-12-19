package com.anthropic.claude.login;

import com.anthropic.claude.core.logging.UntrackedDestination;
import g32.j;
import h75.gv;
import h75.lp;
import h77.bq;
import p70.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LoginScreens implements j {
    public static final MagicLinkSent B = null;
    public static final MinorBlocked C = null;
    public static final PlayAgeVerification D = null;
    public static final SecondFactor F = null;
    public static final Welcome G = null;
    public static final WelcomeBack H = null;
    public static final String a = "com.anthropic.claude.login.LoginScreens\nsm0m1m2m3m4m5";

    public static final class MagicLinkSent extends LoginScreens {
        public static final String a = "com.anthropic.claude.login.LoginScreens.MagicLinkSent\nsentConfig\nc:M";
        public final gv B;

        public MagicLinkSent(gv gvVar) {
            this.B = gvVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MagicLinkSent) && q.H(this.B, ((MagicLinkSent) obj).B);
        }

        public final int hashCode() {
            return this.B.hashCode();
        }
    }

    public static final class MinorBlocked extends LoginScreens implements UntrackedDestination {
        public static final MinorBlocked INSTANCE = new MinorBlocked();
        public static final String a = "com.anthropic.claude.login.LoginScreens.MinorBlocked\no";

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MinorBlocked);
        }

        public final int hashCode() {
            return -1786335359;
        }

        public final String toString() {
            return "MinorBlocked";
        }
    }

    public static final class PlayAgeVerification extends LoginScreens implements UntrackedDestination {
        public static final PlayAgeVerification INSTANCE = new PlayAgeVerification();
        public static final String a = "com.anthropic.claude.login.LoginScreens.PlayAgeVerification\no";

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PlayAgeVerification);
        }

        public final int hashCode() {
            return -2125424484;
        }

        public final String toString() {
            return "PlayAgeVerification";
        }
    }

    public static final class SecondFactor extends LoginScreens {
        public static final String a = "com.anthropic.claude.login.LoginScreens.SecondFactor\nstep\nc:M";
        public final bq B;

        public SecondFactor(bq bqVar) {
            this.B = bqVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SecondFactor) && q.H(this.B, ((SecondFactor) obj).B);
        }

        public final int hashCode() {
            return this.B.hashCode();
        }
    }

    public static final class Welcome extends LoginScreens {
        public static final String a = "com.anthropic.claude.login.LoginScreens.Welcome\nnotice\ncn?M";
        public final lp B;

        public Welcome(lp lpVar) {
            this.B = lpVar;
        }

        @Override // com.anthropic.claude.login.LoginScreens
        public final lp C() {
            return this.B;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Welcome) && this.B == ((Welcome) obj).B;
        }

        public final int hashCode() {
            lp lpVar = this.B;
            if (lpVar == null) {
                return 0;
            }
            return lpVar.hashCode();
        }
    }

    public static final class WelcomeBack extends LoginScreens {
        public static final String a = "com.anthropic.claude.login.LoginScreens.WelcomeBack\nnotice\ncn?M";
        public final lp B;

        public WelcomeBack(lp lpVar) {
            this.B = lpVar;
        }

        @Override // com.anthropic.claude.login.LoginScreens
        public final lp C() {
            return this.B;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof WelcomeBack) && this.B == ((WelcomeBack) obj).B;
        }

        public final int hashCode() {
            lp lpVar = this.B;
            if (lpVar == null) {
                return 0;
            }
            return lpVar.hashCode();
        }
    }

    @Override // g32.j
    public final int B() {
        return 3;
    }

    public lp C() {
        return null;
    }

    public final boolean D() {
        return (this instanceof Welcome) || (this instanceof WelcomeBack);
    }
}
