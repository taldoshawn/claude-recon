package com.anthropic.claude.app.verification;

import g32.j;
import g51.c;

/* JADX INFO: loaded from: classes3.dex */
public interface VerificationScreens extends j {
    public static final EnterPhoneStep B = null;
    public static final VerifyPhoneCodeStep C = null;
    public static final String a = "com.anthropic.claude.app.verification.VerificationScreens\nsm0m1";

    public static final class EnterPhoneStep extends g51.b implements VerificationScreens {
        public static final EnterPhoneStep INSTANCE = new EnterPhoneStep(1527827849, "EnterPhoneStep");
        public static final String a = "com.anthropic.claude.app.verification.VerificationScreens.EnterPhoneStep\no";
    }

    public static final class VerifyPhoneCodeStep extends c implements VerificationScreens {
        public static final String a = "com.anthropic.claude.app.verification.VerificationScreens.VerifyPhoneCodeStep\nphoneNumber\nformattedPhoneNumber\nc:T:T";
        public final String B;
        public final String C;

        public VerifyPhoneCodeStep(String str, String str2) {
            this.B = str;
            this.C = str2;
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
