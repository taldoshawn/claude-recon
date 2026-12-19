package com.anthropic.claude.api.errors;

import c98.b1;
import c98.d;
import c98.h;
import c98.n;
import e8.l;
import java.util.List;
import o88.f;
import p70.b8;
import p70.q;
import p79.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public boolean B;
    public boolean C;

    public final String B() {
        String string;
        String strM = M();
        if (strM == null || (string = x.FG(strM).toString()) == null || !q.H(N(), "copy") || string.length() <= 0 || string.equals("unknown")) {
            return null;
        }
        return string;
    }

    public String B0() {
        return null;
    }

    public String B1() {
        return null;
    }

    public Boolean B2() {
        return null;
    }

    public abstract String B3();

    public h B4() {
        return null;
    }

    public boolean B5() {
        return false;
    }

    public String B6() {
        return null;
    }

    public String B7() {
        return f.S(M(), F());
    }

    public String B8() {
        return null;
    }

    public final boolean B9(d dVar) {
        return (this instanceof ClaudeApiError$InvalidRequestError) && ((ClaudeApiError$InvalidRequestError) this).BH() == dVar;
    }

    public final boolean BB() {
        Integer numC = C();
        return (numC != null && numC.intValue() == 401) || q.H(B1(), "authentication_error");
    }

    public final boolean BC() {
        return q.H(D(), "feature_not_available");
    }

    public void BD(StringBuilder sb) {
    }

    public abstract Integer C();

    public String D() {
        return null;
    }

    public String F() {
        return null;
    }

    public Boolean G() {
        return null;
    }

    public Boolean H() {
        return null;
    }

    public boolean J() {
        return false;
    }

    public c98.f K() {
        return null;
    }

    public Long L() {
        return null;
    }

    public abstract String M();

    public String N() {
        return null;
    }

    public String P() {
        return null;
    }

    public String Q() {
        return null;
    }

    public String R() {
        return null;
    }

    public String S() {
        return null;
    }

    public Long T() {
        return null;
    }

    public List V() {
        return null;
    }

    public String W() {
        return null;
    }

    public String X() {
        return null;
    }

    public b1 Z() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(b8.B(getClass()).D());
        sb.append('(');
        BD(sb);
        n.B(sb, "httpCode", C());
        n.B(sb, "originalTypeString", n.N(B1()));
        n.B(sb, "originalCode", n.N(D()));
        n.B(sb, "originalReason", n.N(R()));
        n.B(sb, "originalOauthError", n.N(P()));
        n.B(sb, "originalResource", n.N(W()));
        n.B(sb, "originalSubReason", n.N(B0()));
        n.B(sb, "originalResourceType", n.N(X()));
        n.B(sb, "originalRecoveryAction", n.N(S()));
        n.B(sb, "originalErrorVisibility", n.N(F()));
        n.B(sb, "originalMessageSource", n.N(N()));
        n.B(sb, "originalIsRetryable", H());
        boolean zJ = J();
        Boolean boolValueOf = Boolean.valueOf(zJ);
        if (!zJ) {
            boolValueOf = null;
        }
        n.B(sb, "originalIsSignupAttempt", boolValueOf);
        n.B(sb, "originalMaxBytes", L());
        n.B(sb, "originalSessionEnd", Z());
        n.B(sb, "originalUnitSpent", B2());
        n.B(sb, "originalPublishedArtifactId", Q() == null ? null : "(withheld)");
        n.B(sb, "originalKeptSettings", K() == null ? null : "(withheld)");
        n.B(sb, "servedLink", B4() == null ? null : "(withheld)");
        n.B(sb, "verificationPortalUrl", n.P(B8()));
        n.B(sb, "originalHumanMessageStored", G());
        List listV = V();
        String strP = null;
        if (listV != null) {
            strP = listV.size() == 1 ? "(1 item)" : l.P(listV.size(), "(", " items)");
        }
        n.B(sb, "originalRepositories", strP);
        n.B(sb, "originalMessage", n.P(M()));
        if (x.CL(sb, ", ")) {
            sb.setLength(sb.length() - 2);
        }
        sb.append(')');
        return sb.toString();
    }
}
