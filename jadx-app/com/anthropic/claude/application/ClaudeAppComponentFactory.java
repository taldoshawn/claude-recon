package com.anthropic.claude.application;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import d38.dd;
import h94.br;
import h94.bs;
import java.io.File;
import p4.d;
import p51.l;

/* JADX INFO: loaded from: classes2.dex */
public final class ClaudeAppComponentFactory extends d {
    public static final /* synthetic */ int B = 0;

    public final ClassLoader instantiateClassLoader(ClassLoader classLoader, ApplicationInfo applicationInfo) {
        Object lVar;
        if (dd.JZ == null) {
            dd ddVar = new dd(applicationInfo);
            if (ddVar.CH != null) {
                new Thread(ddVar, "code-read-ahead").start();
            }
            dd.JZ = ddVar;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            File file = new File(bs.F(applicationInfo), "picture_ahead");
            if (!file.exists()) {
                file = null;
            }
            br brVar = null;
            if (file != null) {
                try {
                    lVar = new br(applicationInfo, file);
                } catch (Throwable th) {
                    lVar = new l(th);
                }
                if (lVar instanceof l) {
                    lVar = null;
                }
                brVar = (br) lVar;
            }
            br.K = brVar;
        }
        return classLoader;
    }
}
