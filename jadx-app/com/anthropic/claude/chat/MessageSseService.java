package com.anthropic.claude.chat;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
public final class MessageSseService extends Service {
    public static final /* synthetic */ int CF = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i24) {
        return 2;
    }
}
