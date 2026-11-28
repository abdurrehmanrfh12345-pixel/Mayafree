package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.tensorflow.lite.Interpreter;

/* renamed from: wb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8363wb1 {
    public static volatile int b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static volatile long e;
    public static int f;
    public static volatile Context h;
    public static final C8363wb1 a = new Object();
    public static final LinkedHashSet g = new LinkedHashSet();

    public static ET a() {
        if (Log.isLoggable("MayaCoresParked", 2)) {
            return new ET("0-7", "0-3");
        }
        U9 u9 = new U9(1, FT.a, FT.class, "readSysfs", "readSysfs(Ljava/lang/String;)Ljava/lang/String;", 0, 3);
        String str = (String) u9.l("/sys/devices/system/cpu/online");
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        String str2 = (String) u9.l("/sys/devices/system/cpu/present");
        if (str2 == null) {
            str2 = (String) u9.l("/sys/devices/system/cpu/possible");
        }
        String obj2 = str2 != null ? AbstractC1564Pa2.s0(str2).toString() : null;
        String str3 = obj2 != null ? obj2 : "";
        if (FT.a(obj).isEmpty() || FT.a(str3).isEmpty()) {
            return null;
        }
        return new ET(str3, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List b(long j, Context context) {
        List historicalProcessExitReasons;
        InputStream traceInputStream;
        ArrayList<String> b2;
        int read;
        long timestamp;
        boolean z;
        String str;
        Object obj;
        String processName;
        int reason;
        long timestamp2;
        int i = Build.VERSION.SDK_INT;
        H30 h30 = H30.N;
        if (i < 30) {
            return h30;
        }
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return h30;
        }
        String packageName = context.getPackageName();
        historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(packageName, 0, 32);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : historicalProcessExitReasons) {
            ApplicationExitInfo d2 = AbstractC4209g.d(obj2);
            processName = d2.getProcessName();
            if (TX2.b(processName, packageName)) {
                reason = d2.getReason();
                if (reason == 5) {
                    timestamp2 = d2.getTimestamp();
                    if (timestamp2 > j) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        List l0 = SK.l0(SK.k0(arrayList, new C4528hG0(24)), 6);
        ArrayList arrayList2 = new ArrayList(UK.t(l0, 10));
        Iterator it = l0.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            ApplicationExitInfo d3 = AbstractC4209g.d(it.next());
            if (i2 < 3) {
                try {
                    traceInputStream = d3.getTraceInputStream();
                } catch (Throwable unused) {
                }
                if (traceInputStream != null) {
                    i2++;
                    try {
                        List list = C6239o60.a;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
                        byte[] bArr = new byte[16384];
                        while (byteArrayOutputStream.size() < 524288 && (read = traceInputStream.read(bArr, 0, Math.min(16384, 524288 - byteArrayOutputStream.size()))) > 0) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                        b2 = C6239o60.b(byteArrayOutputStream.toByteArray());
                        PZ2.s(traceInputStream, null);
                        timestamp = d3.getTimestamp();
                        if (b2 != null) {
                            int i3 = 0;
                            for (String str2 : b2) {
                                if (AbstractC2396Xa2.u(str2, "#", false)) {
                                    if (AbstractC1564Pa2.x(str2, "libtensorflowlite", false)) {
                                        z = true;
                                        break;
                                    }
                                    i3++;
                                    if (i3 >= 4) {
                                        break;
                                    }
                                }
                            }
                        }
                        z = false;
                        if (b2 != null) {
                            Iterator it2 = b2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it2.next();
                                if (AbstractC2396Xa2.u((String) obj, "== crashed thread: ", false)) {
                                    break;
                                }
                            }
                            String str3 = (String) obj;
                            if (str3 != null) {
                                str = AbstractC1564Pa2.s0(AbstractC1564Pa2.m0(AbstractC1564Pa2.X("== crashed thread: ", str3), " (tid")).toString();
                                arrayList2.add(new C7613tb1(timestamp, z, str, b2 != null));
                            }
                        }
                        str = "";
                        arrayList2.add(new C7613tb1(timestamp, z, str, b2 != null));
                    } catch (Throwable th) {
                        try {
                            throw th;
                            break;
                        } catch (Throwable th2) {
                            PZ2.s(traceInputStream, th);
                            throw th2;
                            break;
                        }
                    }
                }
            }
            b2 = null;
            timestamp = d3.getTimestamp();
            if (b2 != null) {
            }
            z = false;
            if (b2 != null) {
            }
            str = "";
            arrayList2.add(new C7613tb1(timestamp, z, str, b2 != null));
        }
        return arrayList2;
    }

    public static boolean c() {
        return b >= 2 || AbstractC3098bY2.a;
    }

    public static String e() {
        String str;
        int currentThermalStatus;
        try {
            Context context = h;
            Object obj = null;
            Object systemService = context != null ? context.getSystemService("power") : null;
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            Object systemService2 = context != null ? context.getSystemService("batterymanager") : null;
            BatteryManager batteryManager = systemService2 instanceof BatteryManager ? (BatteryManager) systemService2 : null;
            if (powerManager == null) {
                return "power not read";
            }
            Object obj2 = "?";
            if (Build.VERSION.SDK_INT >= 29) {
                currentThermalStatus = powerManager.getCurrentThermalStatus();
                str = String.valueOf(currentThermalStatus);
            } else {
                str = "?";
            }
            if (batteryManager != null) {
                int intProperty = batteryManager.getIntProperty(4);
                Object valueOf = Integer.valueOf(intProperty);
                if (intProperty >= 0 && intProperty < 101) {
                    obj = valueOf;
                }
            }
            String str2 = powerManager.isPowerSaveMode() ? "on" : "off";
            String str3 = powerManager.isInteractive() ? "on" : "off";
            String str4 = batteryManager != null ? batteryManager.isCharging() ? "yes" : "no" : "?";
            if (obj != null) {
                obj2 = obj;
            }
            return "saver=" + str2 + " thermal=" + str + " screen=" + str3 + " charging=" + str4 + " battery=" + obj2;
        } catch (Throwable unused) {
            return "power not read";
        }
    }

    public static void g() {
        int i;
        if (Log.isLoggable("MayaModelsOff", 2)) {
            i = 2;
        } else if (!Log.isLoggable("MayaModelsCareful", 2)) {
            return;
        } else {
            i = 1;
        }
        if (i <= b) {
            return;
        }
        b = i;
        if (i >= 2) {
            c = true;
        }
        File file = W5.a;
        W5.c("MODELS guard — stage " + i + " (" + (i != 0 ? i != 1 ? "off" : "careful" : "normal") + ") forced by a test flag, not saved");
    }

    public final Interpreter.Options d(int i) {
        String str;
        if (c()) {
            throw new IllegalStateException("on-device models are off on this phone");
        }
        if (f()) {
            Interpreter.Options options = new Interpreter.Options();
            options.setNumThreads(i);
            return options;
        }
        ET a2 = a();
        if (a2 == null || (str = a2.a()) == null) {
            str = "?";
        }
        throw new IllegalStateException(AbstractC1815Rl1.g("on-device models wait for the cores (", str, ")"));
    }

    public final boolean f() {
        String str;
        int i;
        if (c()) {
            return false;
        }
        if ((b == 1) && !d) {
            ET a2 = a();
            if (a2 != null) {
                Set a3 = FT.a(a2.a);
                if (!(!a3.isEmpty()) || !FT.a(a2.b).containsAll(a3)) {
                    synchronized (this) {
                        try {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            LinkedHashSet linkedHashSet = g;
                            if (linkedHashSet.size() < 6) {
                                linkedHashSet.add(a2.b);
                            }
                            if (e == 0) {
                                e = elapsedRealtime;
                                File file = W5.a;
                                W5.c("MODELS guard — first model postponed: cores online " + a2.a() + "; " + e());
                            } else {
                                long j = elapsedRealtime - e;
                                int i2 = f;
                                long[] jArr = KN2.a;
                                long j2 = jArr[5];
                                if (j >= j2) {
                                    i = 5 + ((int) (j / j2));
                                } else {
                                    i = 0;
                                    for (int i3 = 0; i3 < 6; i3++) {
                                        if (j >= jArr[i3]) {
                                            i++;
                                        }
                                    }
                                }
                                int max = Math.max(i, i2);
                                if (max != f) {
                                    f = max;
                                    File file2 = W5.a;
                                    W5.c("MODELS guard — still postponed after " + (j / 1000) + "s: cores online " + a2.a() + ", seen " + SK.R(g, "|", null, null, null, 62) + "; " + e());
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return false;
                }
            }
            d = true;
            long elapsedRealtime2 = e == 0 ? 0L : (SystemClock.elapsedRealtime() - e) / 1000;
            File file3 = W5.a;
            String f2 = elapsedRealtime2 > 0 ? AbstractC1815Rl1.f(elapsedRealtime2, " after ", "s") : "";
            if (a2 == null || (str = a2.a()) == null) {
                str = "not reported";
            }
            IB0.l("MODELS guard — first model goes ahead", f2, ": cores online ", str);
        }
        return true;
    }
}
