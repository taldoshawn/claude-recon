package com.anthropic.claude.app.onboarding;

import com.anthropic.claude.core.logging.UntrackedDestination;
import d51.bl;

/* JADX INFO: loaded from: classes3.dex */
public interface OnboardingPage extends g32.j {
    public static final Age B = null;
    public static final Connectors C = null;
    public static final Grove D = null;
    public static final g D7 = g.B;
    public static final Intro F = null;
    public static final JoinTeam G = null;
    public static final Name H = null;
    public static final Permission J = null;
    public static final Phone K = null;
    public static final Subscription L = null;
    public static final h M = null;
    public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage\nsm0m1m2m3m4m5m6m7m8=m9";

    public static final class Age extends g51.b implements OnboardingPage, UntrackedDestination {
        public static final Age INSTANCE = new Age(-1309087872, "Age");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.Age\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 4;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean KB(bl blVar) {
            return blVar.H;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "age";
        }
    }

    public static final class Connectors extends g51.b implements OnboardingPage {
        public static final Connectors INSTANCE = new Connectors(1705837605, "Connectors");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.Connectors\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean B18() {
            return false;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 10;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean KB(bl blVar) {
            return blVar.S;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "connectors";
        }
    }

    public static final class Grove extends g51.b implements OnboardingPage {
        public static final Grove INSTANCE = new Grove(397854932, "Grove");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.Grove\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 7;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean KB(bl blVar) {
            return (blVar.N || blVar.P) ? false : true;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "grove";
        }
    }

    public static final class Intro extends g51.b implements OnboardingPage {
        public static final Intro INSTANCE = new Intro(399587501, "Intro");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.Intro\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 2;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "intro";
        }
    }

    public static final class JoinTeam extends g51.b implements OnboardingPage {
        public static final JoinTeam INSTANCE = new JoinTeam(772892870, "JoinTeam");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.JoinTeam\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean B18() {
            return false;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 9;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "join_team";
        }
    }

    public static final class Name extends g51.b implements OnboardingPage {
        public static final Name INSTANCE = new Name(-1926636502, "Name");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.Name\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 3;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "name";
        }
    }

    public static final class Permission extends g51.b implements OnboardingPage {
        public static final Permission INSTANCE = new Permission(1963865134, "Permission");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.Permission\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 6;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "permission";
        }
    }

    public static final class Phone extends g51.b implements OnboardingPage {
        public static final Phone INSTANCE = new Phone(405868463, "Phone");
        public static final String a = "com.anthropic.claude.app.onboarding.OnboardingPage.Phone\no";

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 5;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean KB(bl blVar) {
            return blVar.M;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "phone";
        }
    }

    public static final class Subscription extends g51.c implements OnboardingPage {
        public final boolean B;

        public Subscription(boolean z) {
            this.B = z;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean B18() {
            return false;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final int F6() {
            return 8;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final boolean KB(bl blVar) {
            return blVar.Q && blVar.R;
        }

        @Override // com.anthropic.claude.app.onboarding.OnboardingPage
        public final String getId() {
            return "subscription";
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }

    default boolean B18() {
        return true;
    }

    int F6();

    default boolean KB(bl blVar) {
        return true;
    }

    String getId();
}
