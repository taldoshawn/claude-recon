package com.anthropic.claude.app.main;

import c70.wq;
import g66.b4;
import h75.lp;
import k32.ck;
import k32.cl;

/* JADX INFO: loaded from: classes.dex */
public interface MainAppScreens extends g32.j {
    public static final AddAccount B = null;
    public static final InternalSettings C = null;
    public static final LoggedIn D = null;
    public static final LoggedOut F = null;
    public static final RequiredUpdate G = null;
    public static final String a = "com.anthropic.claude.app.main.MainAppScreens\nsm0m1m2m3m4";

    public static final class AddAccount extends g51.c implements MainAppScreens {
        public static final cl F = null;
        public static final String a = "com.anthropic.claude.app.main.MainAppScreens.AddAccount\noverABlock\nstartingEmail\nreplaces\nczZnVm3?#0nVÕ?Í";
        public final boolean B;
        public final String C;
        public final String D;

        public AddAccount(boolean z, String str, String str2) {
            this.B = z;
            this.C = str;
            this.D = str2;
        }

        public static Object a(int i, Object obj) {
            return ck.B;
        }

        public final String toString() {
            return wq.M("AddAccount(overABlock=", ")", this.B);
        }
    }

    public static final class InternalSettings extends g51.b implements MainAppScreens {
        public static final InternalSettings INSTANCE = new InternalSettings(1501973608, null);
        public static final String a = "com.anthropic.claude.app.main.MainAppScreens.InternalSettings\no";

        @Override // g51.b
        public final String toString() {
            return "InternalSettings";
        }
    }

    public static final class LoggedIn implements MainAppScreens {
        public static final String a = "com.anthropic.claude.app.main.MainAppScreens.LoggedIn\naccountId\ninitialOrganizationId\nageSignalsResult\nrebuilt\nseenSwitch\nC:VÕÍ:VÞ?Ý:MzIn?T";
        public final String B;
        public final String C;
        public c65.b CF;
        public final c67.p D;
        public final int F;
        public String G;

        public LoggedIn(String str, String str2, c67.p pVar, int i) {
            this.B = str;
            this.C = str2;
            this.D = pVar;
            this.F = i;
        }

        public static Object a(int i, Object obj) {
            ((LoggedIn) obj).CF = null;
            return null;
        }

        public final void C(b4 b4Var) {
            this.G = b4Var != null ? b4Var.B : null;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0020  */
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoggedIn)) {
                return false;
            }
            LoggedIn loggedIn = (LoggedIn) obj;
            if (!p70.q.H(this.B, loggedIn.B)) {
                return false;
            }
            String str = this.C;
            String str2 = loggedIn.C;
            if (str == null) {
                zEquals = true;
                if (str2 != null) {
                    zEquals = false;
                }
            } else if (str2 != null) {
                zEquals = str.equals(str2);
            } else {
                zEquals = false;
            }
            return zEquals && this.D == loggedIn.D && this.F == loggedIn.F;
        }

        public final int hashCode() {
            int iHashCode = this.B.hashCode() * 31;
            String str = this.C;
            return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.D.hashCode()) * 31) + Integer.hashCode(this.F);
        }
    }

    public static final class RequiredUpdate extends g51.b implements MainAppScreens {
        public static final RequiredUpdate INSTANCE = new RequiredUpdate(-1476671056, null);
        public static final String a = "com.anthropic.claude.app.main.MainAppScreens.RequiredUpdate\no";

        @Override // g51.b
        public final String toString() {
            return "RequiredUpdate";
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }

    public static final class LoggedOut implements MainAppScreens {
        public static final String a = "com.anthropic.claude.app.main.MainAppScreens.LoggedOut\nnotice\nstartedOver\nleft\ncn?MzInVÕ?Í";
        public final lp B;
        public final int C;
        public final String D;

        public LoggedOut(lp lpVar, int i, String str) {
            this.B = lpVar;
            this.C = i;
            this.D = str;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0023  */
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoggedOut)) {
                return false;
            }
            LoggedOut loggedOut = (LoggedOut) obj;
            if (this.B != loggedOut.B || this.C != loggedOut.C) {
                return false;
            }
            String str = this.D;
            String str2 = loggedOut.D;
            if (str == null) {
                zEquals = true;
                if (str2 != null) {
                    zEquals = false;
                }
            } else if (str2 != null) {
                zEquals = str.equals(str2);
            } else {
                zEquals = false;
            }
            return zEquals;
        }

        public final int hashCode() {
            lp lpVar = this.B;
            int iB1 = c68.p.B1(this.C, (lpVar != null ? lpVar.hashCode() : 0) * 31, 31);
            String str = this.D;
            return iB1 + (str != null ? str.hashCode() : 0);
        }

        public /* synthetic */ LoggedOut(lp lpVar, String str, int i) {
            this(lpVar, 0, (i & 4) != 0 ? null : str);
        }
    }
}
