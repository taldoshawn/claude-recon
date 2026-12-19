package com.anthropic.claude.bell.assist;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.speech.RecognitionService;
import b97.b;
import f04.fs;
import g0.d;
import g28.k;
import g28.l;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public final class ClaudeRecognitionService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) throws ExecutionException, InterruptedException {
        RecognitionService recognitionService = fs.D;
        if (recognitionService == null) {
            FutureTask futureTask = new FutureTask(new b(new d(this, (byte) 10), (byte) 4));
            new l(futureTask).start();
            Object obj = futureTask.get();
            obj.getClass();
            recognitionService = (RecognitionService) obj;
            fs.D = recognitionService;
        }
        IBinder iBinderOnBind = recognitionService.onBind(intent);
        if (iBinderOnBind != null) {
            return new k(iBinderOnBind);
        }
        p99.d.Q("Required value was null.");
        return null;
    }
}
