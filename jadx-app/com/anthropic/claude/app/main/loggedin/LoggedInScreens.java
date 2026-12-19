package com.anthropic.claude.app.main.loggedin;

import com.anthropic.claude.core.logging.UntrackedDestination;

/* JADX INFO: loaded from: classes.dex */
public interface LoggedInScreens extends g32.j {
    public static final AccountVerification B = null;
    public static final AgeVerification C = null;
    public static final ClaudeApp D = null;
    public static final Onboarding F = null;
    public static final PlansAfterReturn G = null;
    public static final String a = "com.anthropic.claude.app.main.loggedin.LoggedInScreens\nsm0m1m2m3m4";

    public static final class AccountVerification extends g51.b implements LoggedInScreens {
        public static final AccountVerification INSTANCE = new AccountVerification(858059834, null);
        public static final String a = "com.anthropic.claude.app.main.loggedin.LoggedInScreens.AccountVerification\no";

        @Override // g51.b
        public final String toString() {
            return "AccountVerification";
        }
    }

    public static final class AgeVerification extends g51.b implements LoggedInScreens, UntrackedDestination {
        public static final AgeVerification INSTANCE = new AgeVerification(1639952652, null);
        public static final String a = "com.anthropic.claude.app.main.loggedin.LoggedInScreens.AgeVerification\no";

        @Override // g51.b
        public final String toString() {
            return "AgeVerification";
        }
    }

    public static final class ClaudeApp extends g51.b implements LoggedInScreens {
        public static final ClaudeApp INSTANCE = new ClaudeApp(-705092747, null);
        public static final String a = "com.anthropic.claude.app.main.loggedin.LoggedInScreens.ClaudeApp\no";

        @Override // g51.b
        public final String toString() {
            return "ClaudeApp";
        }
    }

    public static final class Onboarding extends g51.b implements LoggedInScreens {
        public static final Onboarding INSTANCE = new Onboarding(-1421232503, null);
        public static final String a = "com.anthropic.claude.app.main.loggedin.LoggedInScreens.Onboarding\no";

        @Override // g51.b
        public final String toString() {
            return "Onboarding";
        }
    }

    public static final class PlansAfterReturn extends g51.b implements LoggedInScreens, UntrackedDestination {
        public static final PlansAfterReturn INSTANCE = new PlansAfterReturn(776034128, null);
        public static final String a = "com.anthropic.claude.app.main.loggedin.LoggedInScreens.PlansAfterReturn\no";

        @Override // g51.b
        public final String toString() {
            return "PlansAfterReturn";
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
