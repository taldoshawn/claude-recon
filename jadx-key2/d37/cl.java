package d37;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.display.DeviceProductInfo;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.telephony.TelephonyManager;
import android.view.Display;
import dalvik.system.DexFile;
import io.sentry.SentryOptions;
import java.io.File;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cl implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Context CG;

    public /* synthetic */ cl(Context context, byte b) {
        this.CF = b;
        this.CG = context;
    }

    /* JADX WARN: Code duplicated, block: B:184:0x03c5  */
    @Override // p69.b
    public final Object invoke() {
        Object lVar;
        DeviceProductInfo deviceProductInfo;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        ArrayList arrayList = null;
        boolean z = true;
        Context context = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(DexFile.isDexOptNeeded(context.getApplicationInfo().sourceDir));
            case 1:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                if (runningAppProcessInfo.importance > 125) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    z = memoryInfo.availMem >= 500000000;
                }
                return Boolean.valueOf(z);
            case 2:
                try {
                    lVar = Integer.valueOf(new ProcessBuilder("/system/bin/cmd", "package", "compile", "-m", "verify", context.getPackageName()).start().waitFor());
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (lVar instanceof p51.l) {
                    lVar = -1;
                }
                return Integer.valueOf(((Number) lVar).intValue());
            case 3:
                return Boolean.valueOf(g39.q.C(context, g39.k.ROUTINES));
            case 4:
                return g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f1400f9);
            case 5:
                return d82.b.B((AudioManager) context.getSystemService(AudioManager.class));
            case 6:
                Display display = ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
                return Boolean.valueOf((display != null ? display.getRefreshRate() : 0.0f) > 62.0f);
            case 7:
                return Boolean.valueOf((g14.j.D(context) || g14.j.B(context)) ? false : true);
            case 8:
                String[] list = new File(context.getDataDir(), "shared_prefs").list();
                if (list == null) {
                    list = new String[0];
                }
                return p52.t.D7(list);
            case 9:
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    g42.b6 b6Var = g42.b6.B;
                    notificationManager.cancelAll();
                    HashMap map = g42.b6.C;
                    Set setKeySet = map.keySet();
                    setKeySet.getClass();
                    HashMap map2 = g42.b6.D;
                    Set setKeySet2 = map2.keySet();
                    setKeySet2.getClass();
                    LinkedHashSet linkedHashSetB8 = p52.bs.B8(setKeySet, setKeySet2);
                    map.clear();
                    map2.clear();
                    StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                    activeNotifications.getClass();
                    ArrayList arrayList2 = new ArrayList(activeNotifications.length);
                    for (StatusBarNotification statusBarNotification : activeNotifications) {
                        arrayList2.add(Integer.valueOf(statusBarNotification.getId()));
                    }
                    g42.b6.T(p52.bs.B8(linkedHashSetB8, arrayList2));
                    g42.b6.G(context, notificationManager, null);
                }
                g40.c.B.clear();
                HashMap map3 = g42.bj.B;
                g42.bj.H();
                return b2Var;
            case 10:
                context.deleteSharedPreferences("debug_secret_prefs_enc");
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    keyStore.deleteEntry("bard_hub_debug_master_key");
                    break;
                } catch (Throwable unused) {
                }
                return b2Var;
            case 11:
                SharedPreferences sharedPreferences = context.getSharedPreferences("debug_secret_prefs", 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case 12:
                context.deleteSharedPreferences("debug_secret_prefs");
                return b2Var;
            case 13:
                return Boolean.valueOf(Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) != 0);
            case 14:
                return Boolean.valueOf(((KeyguardManager) context.getSystemService(KeyguardManager.class)).isDeviceSecure());
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return Boolean.valueOf(networkCapabilities != null && networkCapabilities.hasTransport(4));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).getDefaultProxy() != null);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Integer.valueOf(((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimState());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                String string = Settings.Global.getString(context.getContentResolver(), "boot_count");
                if (string != null) {
                    return p79.b5.C9(string, 10);
                }
                return null;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (string2 == null) {
                    return null;
                }
                String lowerCase = string2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                Object systemService2 = context.getSystemService((Class<Object>) ActivityManager.class);
                systemService2.getClass();
                ((ActivityManager) systemService2).getMemoryInfo(memoryInfo2);
                return Long.valueOf(memoryInfo2.totalMem / SentryOptions.MAX_EVENT_SIZE_BYTES);
            case 21:
                boolean z8 = (context.getPackageManager().hasSystemFeature("android.hardware.type.pc") || context.getPackageManager().hasSystemFeature("org.chromium.arc") || context.getPackageManager().hasSystemFeature("android.software.leanback")) ? false : true;
                Display display2 = ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
                if (display2 == null) {
                    return null;
                }
                Integer numValueOf = (Build.VERSION.SDK_INT < 31 || (deviceProductInfo = display2.getDeviceProductInfo()) == null) ? null : Integer.valueOf(deviceProductInfo.getConnectionToSinkType());
                if ((numValueOf == null || numValueOf.intValue() != 1) ? ((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) ? false : z8 : true) {
                    return display2;
                }
                return null;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                List<Sensor> sensorList = ((SensorManager) context.getSystemService(SensorManager.class)).getSensorList(-1);
                sensorList.getClass();
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(sensorList, 10));
                for (Sensor sensor : sensorList) {
                    arrayList3.add(sensor.getName() + "|" + sensor.getVendor());
                }
                return arrayList3;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                if (n61.f.R().J(context) != 0) {
                    p99.d.Q("Check failed.");
                    return null;
                }
                o09.m mVarL = n51.b.B(context).L();
                mVarL.getClass();
                n51.d dVar = (n51.d) o09.q.C(mVarL, 2500L, TimeUnit.MILLISECONDS);
                return p52.v.T(dVar.B(), Integer.valueOf(dVar.C()));
            case 24:
                b63.b bVar = c54.b.B;
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                l60.d.B9(applicationContext);
                return b2Var;
            case 25:
                if (context != null) {
                    PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
                    if (!powerManager.isPowerSaveMode() && (Build.VERSION.SDK_INT < 29 || powerManager.getCurrentThermalStatus() < 2)) {
                        Display.Mode[] supportedModes = ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0).getSupportedModes();
                        supportedModes.getClass();
                        for (Display.Mode mode : supportedModes) {
                            if (mode.getRefreshRate() >= 59.0f) {
                                z = false;
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 26:
                return Boolean.valueOf(m90.kq.P(context, "android.permission.RECORD_AUDIO") == 0);
            case 27:
                Activity activityF = k54.b.F(context);
                return Boolean.valueOf((activityF == null || k54.g.K(activityF)) ? false : true);
            case 28:
                c02.k.CW.getClass();
                b76.v vVarB = c02.j.B(context);
                int i = ((b99.b) vVarB.CG).B;
                if (i >= 9) {
                    List list2 = ((c03.b) vVarB.CF).C(context).B;
                    arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (obj instanceof c02.d) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    o80.k.K(z7.d.R("This API requires extension version 9, but the device is on ", i));
                }
                return arrayList;
            default:
                return (AudioManager) context.getSystemService(AudioManager.class);
        }
    }
}
