package com.anthropic.claude.artifact.navigation;

import com.anthropic.router.model.Destination;
import d98.fq;
import g51.c;
import j67.b;
import k32.b0;
import k32.b1;
import k32.bp;
import k32.x;
import k32.z;
import k58.bn;

/* JADX INFO: loaded from: classes.dex */
public final class ChatArtifactPage extends c implements Destination, bn {
    public static final z F = null;
    public static final b1 G = null;
    public static final String a = "com.anthropic.claude.artifact.navigation.ChatArtifactPage\nchatId\nartifact\nidentifier\nc:VÊÉ:Vm3#0:Vm4#1";
    public final String B;
    public final String C;
    public final String D;

    public ChatArtifactPage(String str, String str2, String str3) {
        this.B = str;
        this.C = str2;
        this.D = str3;
    }

    public static Object a(int i, Object obj) {
        return i != 0 ? b0.B : x.B;
    }

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final l04.c CT() {
        return b.CH;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return z.B(this.C);
    }

    public final String toString() {
        return fq.B5("ChatArtifactPage(chatId=", bp.C(this.B), ", artifact=", z.D(this.C), ")");
    }
}
