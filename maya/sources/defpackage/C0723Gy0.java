package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Debug;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: Gy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0723Gy0 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static final C0021Ae2 b = new C0021Ae2(C0995Jo0.f0);
    public static volatile boolean c;
    public static volatile String d;
    public static volatile long e;

    public static long a(Context context) {
        long j = e;
        if (j != 0) {
            return j;
        }
        byte[] bArr = (byte[]) SK.M(e(context));
        if (bArr == null) {
            return 0L;
        }
        long j2 = 0;
        for (int i = 0; i < c(bArr).length; i++) {
            j2 = ((j2 >>> 56) ^ (j2 << 8)) ^ (r10[i] & 255);
        }
        if (j2 == 0) {
            j2 = 1;
        }
        e = j2;
        return j2;
    }

    public static void b(Context context) {
        try {
            if ((context.getApplicationInfo().flags & 2) != 0) {
                c = true;
            }
        } catch (Throwable unused) {
        }
        try {
            if (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
                c = true;
            }
        } catch (Throwable unused2) {
        }
        try {
            try {
                Class.forName("de.robv.android.xposed.XposedBridge");
            } catch (Throwable unused3) {
                return;
            }
        } catch (Throwable unused4) {
            File file = new File("/proc/self/maps");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), GC.a), 8192);
            try {
                Iterator it = new C8817yQ(new C6390oi(bufferedReader, 2)).iterator();
                while (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                    if (AbstractC1564Pa2.x(lowerCase, "frida", false) || AbstractC1564Pa2.x(lowerCase, "xposed", false) || AbstractC1564Pa2.x(lowerCase, "substrate", false) || AbstractC1564Pa2.x(lowerCase, "gum-js-loop", false)) {
                        PZ2.s(bufferedReader, null);
                    }
                }
                PZ2.s(bufferedReader, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(bufferedReader, th);
                    throw th2;
                }
            }
        }
        c = true;
    }

    public static byte[] c(byte[] bArr) {
        return MessageDigest.getInstance("SHA-256").digest(bArr);
    }

    public static String d(Context context) {
        String str = d;
        if (str != null) {
            return str;
        }
        byte[] bArr = (byte[]) SK.M(e(context));
        String f = bArr != null ? f(c(bArr)) : null;
        if (f != null) {
            d = f;
        }
        return f;
    }

    public static List e(Context context) {
        ArrayList arrayList;
        SigningInfo signingInfo;
        boolean hasMultipleSigners;
        Signature[] signingCertificateHistory;
        Signature[] apkContentsSigners;
        H30 h30 = H30.N;
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            int i = 0;
            if (Build.VERSION.SDK_INT >= 28) {
                signingInfo = packageManager.getPackageInfo(packageName, 134217728).signingInfo;
                if (signingInfo == null) {
                    return h30;
                }
                hasMultipleSigners = signingInfo.hasMultipleSigners();
                if (hasMultipleSigners) {
                    apkContentsSigners = signingInfo.getApkContentsSigners();
                    arrayList = new ArrayList(apkContentsSigners.length);
                    int length = apkContentsSigners.length;
                    while (i < length) {
                        arrayList.add(apkContentsSigners[i].toByteArray());
                        i++;
                    }
                } else {
                    signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    arrayList = new ArrayList(signingCertificateHistory.length);
                    int length2 = signingCertificateHistory.length;
                    while (i < length2) {
                        arrayList.add(signingCertificateHistory[i].toByteArray());
                        i++;
                    }
                }
            } else {
                Signature[] signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
                if (signatureArr == null) {
                    return h30;
                }
                arrayList = new ArrayList(signatureArr.length);
                int length3 = signatureArr.length;
                while (i < length3) {
                    arrayList.add(signatureArr[i].toByteArray());
                    i++;
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return h30;
        }
    }

    public static String f(byte[] bArr) {
        return AbstractC6140ni.y(bArr, "", null, null, C0619Fy0.P, 30);
    }
}
