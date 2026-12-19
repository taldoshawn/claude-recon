package com.anthropic.claude.app.main.loggedout;

import g32.j;

/* JADX INFO: loaded from: classes.dex */
public interface LoggedOutAppDestination extends j {
    public static final LoginApp B = null;
    public static final String a = "com.anthropic.claude.app.main.loggedout.LoggedOutAppDestination\nsm0";

    public static final class LoginApp extends g51.b implements LoggedOutAppDestination {
        public static final LoginApp INSTANCE = new LoginApp(-2008847818, null);
        public static final String a = "com.anthropic.claude.app.main.loggedout.LoggedOutAppDestination.LoginApp\no";

        @Override // g51.b
        public final String toString() {
            return "LoginApp";
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
