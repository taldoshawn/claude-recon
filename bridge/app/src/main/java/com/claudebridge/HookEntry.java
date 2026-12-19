package com.claudebridge;

import android.security.NetworkSecurityPolicy;

import java.util.Set;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class HookEntry implements IXposedHookLoadPackage {
    private static final String TAG = "ClaudeBridge";
    private static final String TARGET = "com.anthropic.claude";

    @Override
    public void handleLoadPackage(LoadPackageParam lpparam) throws Throwable {
        if (!TARGET.equals(lpparam.packageName)) {
            return;
        }
        XposedBridge.log(TAG + ": hooking " + lpparam.packageName
                + " process=" + lpparam.processName
                + " first=" + lpparam.isFirstApplication);

        Class<?> nsp = NetworkSecurityPolicy.class;
        hookBool(nsp, "isCertificateTransparencyVerificationRequired", false);
        hookBool(nsp, "isCleartextTrafficPermitted", true);
        hookBool(nsp, "isUserCaTrusted", true);
    }

    private static void hookBool(Class<?> cls, String name, final boolean value) {
        try {
            Set<XC_MethodHook.Unhook> hooked = XposedBridge.hookAllMethods(cls, name, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    param.setResult(value);
                }
            });
            if (hooked == null || hooked.isEmpty()) {
                XposedBridge.log(TAG + ": no method hooked: " + cls.getName() + "." + name);
            } else {
                XposedBridge.log(TAG + ": hooked " + cls.getName() + "." + name + " -> " + value + " (" + hooked.size() + ")");
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": hook failed " + cls.getName() + "." + name + ": " + t);
        }
    }
}
