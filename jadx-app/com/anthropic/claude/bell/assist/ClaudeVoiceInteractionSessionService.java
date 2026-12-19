package com.anthropic.claude.bell.assist;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.service.voice.VoiceInteractionSession;
import android.service.voice.VoiceInteractionSessionService;
import d54.ss;
import d89.ln;
import d91.c;
import g16.p;
import g30.g;
import p70.q;

/* JADX INFO: loaded from: classes3.dex */
public final class ClaudeVoiceInteractionSessionService extends VoiceInteractionSessionService implements p {
    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Context contextCreateConfigurationContext;
        Configuration configuration = g.F;
        if (configuration == null || !q.H(LocaleList.getDefault(), g.D)) {
            configuration = null;
        }
        if (configuration != null && (contextCreateConfigurationContext = context.createConfigurationContext(configuration)) != null) {
            context = contextCreateConfigurationContext;
        }
        super.attachBaseContext(context);
    }

    @Override // android.service.voice.VoiceInteractionSessionService
    public final VoiceInteractionSession onNewSession(Bundle bundle) {
        return new c(this, (ln) ss.H(ln.class, null));
    }
}
