package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class DU2 {
    public static float a(float[] fArr, float f) {
        float k = BU2.k((float) Math.pow(10.0f, ((-20.0f) - f) / 20.0f), 0.5f, 10.0f);
        float f2 = 0.0f;
        for (float f3 : fArr) {
            f2 = Math.max(f2, Math.abs(f3));
        }
        return f2 > 0.0f ? Math.min(k, 0.98f / f2) : k;
    }

    public static int b(String str, float f, float f2, Float f3) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!AbstractC5857mZ2.c(str.charAt(i2))) {
                i++;
            }
        }
        if (i == 0 || f < 0.55f) {
            return 2;
        }
        if (i > 3 || f >= 0.75f) {
            return (f3 == null || f2 >= f3.floatValue() - 14.0f || f >= 0.8f) ? 1 : 3;
        }
        return 2;
    }

    public static String c(Context context) {
        Object rk1;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                rk1 = "none";
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                boolean z = false;
                if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                    z = true;
                }
                rk1 = activeNetwork.getNetworkHandle() + ":" + z;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? "none" : rk1);
    }

    public static EnumC1274Mg0 d(Context context) {
        Object rk1;
        Object rk12;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            rk1 = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        NetworkCapabilities networkCapabilities = (NetworkCapabilities) rk1;
        boolean z = networkCapabilities != null;
        boolean z2 = networkCapabilities != null && networkCapabilities.hasCapability(12);
        boolean z3 = networkCapabilities != null && networkCapabilities.hasCapability(16);
        boolean z4 = networkCapabilities != null && networkCapabilities.hasTransport(4);
        if (networkCapabilities == null) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                rk12 = Boolean.valueOf((activeNetworkInfo != null ? activeNetworkInfo.getDetailedState() : null) == NetworkInfo.DetailedState.BLOCKED);
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            Object obj = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj;
            }
            if (((Boolean) rk12).booleanValue()) {
                return EnumC1274Mg0.R;
            }
        }
        return !z ? EnumC1274Mg0.N : (z2 && z3) ? z4 ? EnumC1274Mg0.Q : EnumC1274Mg0.P : EnumC1274Mg0.O;
    }

    public static float e(float[] fArr) {
        double d;
        int length = fArr.length / 320;
        if (length == 0) {
            return -100.0f;
        }
        float[] fArr2 = new float[length];
        int i = 0;
        while (true) {
            d = 0.0d;
            if (i >= length) {
                break;
            }
            int i2 = i * 320;
            int i3 = i2 + 320;
            while (i2 < i3) {
                float f = fArr[i2];
                d += f * f;
                i2++;
            }
            fArr2[i] = (float) (d / 320);
            i++;
        }
        if (length > 1) {
            Arrays.sort(fArr2);
        }
        for (int l = BU2.l((int) (length * 0.7d), 0, length - 1); l < length; l++) {
            d += fArr2[l];
        }
        double d2 = d / (length - r12);
        if (d2 <= 1.0E-10d) {
            return -100.0f;
        }
        return (float) (Math.log10(d2) * 10);
    }
}
