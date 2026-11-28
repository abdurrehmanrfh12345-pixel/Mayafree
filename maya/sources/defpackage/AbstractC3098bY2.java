package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: bY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3098bY2 {
    public static volatile boolean a;
    public static volatile boolean b;

    public static List b(Context context) {
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        String processName;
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
        historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(packageName, 0, 8);
        ArrayList arrayList = new ArrayList();
        for (Object obj : historicalProcessExitReasons) {
            processName = AbstractC4209g.d(obj).getProcessName();
            if (TX2.b(processName, packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo d = AbstractC4209g.d(it.next());
            reason = d.getReason();
            boolean z = reason == 5;
            timestamp = d.getTimestamp();
            arrayList2.add(new GT(timestamp, z));
        }
        return arrayList2;
    }

    public static boolean c(String str, List list) {
        int i;
        int size;
        ArrayList d = d(str);
        if (d.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ArrayList d2 = d((String) it.next());
            if (!d2.isEmpty()) {
                if (d.size() <= d2.size() && (size = d2.size() - d.size()) >= 0) {
                    int i2 = 0;
                    while (true) {
                        int size2 = d.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            if (!TX2.b(d2.get(i2 + i3), d.get(i3))) {
                                if (i2 == size) {
                                    break;
                                }
                                i2++;
                            }
                        }
                        return true;
                    }
                }
                if (d.size() >= 2) {
                    HashSet o0 = SK.o0(d2);
                    if (d.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it2 = d.iterator();
                        i = 0;
                        while (it2.hasNext()) {
                            if (o0.contains((String) it2.next()) && (i = i + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                    if (i / d.size() >= 0.75d) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public static ArrayList d(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        int i = 0;
        while (true) {
            char c = ' ';
            if (i >= length) {
                break;
            }
            char charAt = lowerCase.charAt(i);
            int type = Character.getType(charAt);
            if (Character.isLetterOrDigit(charAt) || type == 6 || type == 8 || type == 7) {
                c = charAt;
            }
            sb.append(c);
            i++;
        }
        List d0 = AbstractC1564Pa2.d0(sb.toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
