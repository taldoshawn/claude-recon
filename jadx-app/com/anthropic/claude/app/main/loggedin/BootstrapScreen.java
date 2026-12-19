package com.anthropic.claude.app.main.loggedin;

import p70.q;

/* JADX INFO: loaded from: classes.dex */
public interface BootstrapScreen extends g32.j {
    public static final Bootstrapped B = null;
    public static final NeedsBootstrap C = null;
    public static final String a = "com.anthropic.claude.app.main.loggedin.BootstrapScreen\nsm0m1";

    public static final class Bootstrapped implements BootstrapScreen {
        public static final String a = "com.anthropic.claude.app.main.loggedin.BootstrapScreen.Bootstrapped\norganizationId\nageSignalsResult\nC:VÞÝ:M";
        public final String B;
        public final c67.p C;
        public String CF;

        public Bootstrapped(String str, c67.p pVar) {
            this.B = str;
            this.C = pVar;
        }

        public static Object a(int i, Object obj) {
            ((Bootstrapped) obj).CF = null;
            return null;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final String GW() {
            return this.CF;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final String KV() {
            return this.B;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final c67.p R1() {
            return this.C;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final void WS(String str) {
            this.CF = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bootstrapped)) {
                return false;
            }
            Bootstrapped bootstrapped = (Bootstrapped) obj;
            return q.H(this.B, bootstrapped.B) && this.C == bootstrapped.C;
        }

        public final int hashCode() {
            return (this.B.hashCode() * 31) + this.C.hashCode();
        }
    }

    public static final class NeedsBootstrap implements BootstrapScreen {
        public static final String a = "com.anthropic.claude.app.main.loggedin.BootstrapScreen.NeedsBootstrap\norganizationId\nageSignalsResult\nC:VÞ?Ý:M";
        public final String B;
        public final c67.p C;
        public String CF;

        public NeedsBootstrap(String str, c67.p pVar) {
            this.B = str;
            this.C = pVar;
        }

        public static Object a(int i, Object obj) {
            ((NeedsBootstrap) obj).CF = null;
            return null;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final String GW() {
            return this.CF;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final String KV() {
            return this.B;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final c67.p R1() {
            return this.C;
        }

        @Override // com.anthropic.claude.app.main.loggedin.BootstrapScreen
        public final void WS(String str) {
            this.CF = str;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0015  */
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NeedsBootstrap)) {
                return false;
            }
            NeedsBootstrap needsBootstrap = (NeedsBootstrap) obj;
            String str = this.B;
            String str2 = needsBootstrap.B;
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
            return zEquals && this.C == needsBootstrap.C;
        }

        public final int hashCode() {
            String str = this.B;
            return ((str != null ? str.hashCode() : 0) * 31) + this.C.hashCode();
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }

    String GW();

    String KV();

    c67.p R1();

    void WS(String str);
}
