package com.anthropic.claude.settings;

import java.util.Map;
import p52.bl;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final Map B = bl.B8(f51.h.B);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
    
        if (r3.equals("capabilities?memory-apps-or-web") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ac, code lost:
    
        if (r3.equals("capabilities?memory-apps") != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01bc, code lost:
    
        return new j20.br(30, p52.v.S(new com.anthropic.claude.settings.SettingsAppScreen.YourClaudeScreen(1)), false);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final j20.br B(h64.l r10, g68.b r11, p69.b r12, p69.b r13, p69.b r14, p69.g r15) {
        /*
            Method dump skipped, instruction units count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.settings.f.B(h64.l, g68.b, p69.b, p69.b, p69.b, p69.g):j20.br");
    }

    public static final int C(String str, p69.b bVar, p69.b bVar2) {
        if (str.equals("guest-pass")) {
            return !((Boolean) bVar.invoke()).booleanValue() ? 1 : 0;
        }
        return (!str.equals("usage") || ((Boolean) bVar2.invoke()).booleanValue()) ? 0 : 2;
    }
}
