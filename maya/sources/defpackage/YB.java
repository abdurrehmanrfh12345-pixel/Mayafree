package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class YB implements InterfaceC2348Wo2 {
    public final C0123Be0 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final C5182js2 e;
    public final C5182js2 f;
    public final int g;

    public YB(Context context, C5182js2 c5182js2, C5182js2 c5182js22) {
        C8254wA0 c8254wA0 = new C8254wA0();
        C7363sb1.d0.i(c8254wA0);
        c8254wA0.Q = true;
        this.a = new C0123Be0(c8254wA0, 9);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(C2932au.c);
        this.e = c5182js22;
        this.f = c5182js2;
        this.g = 40000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(AbstractC5894mj.s("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a7, code lost:
    
        if (((defpackage.EnumC3379cg1) defpackage.EnumC3379cg1.N.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4400gl a(C4400gl c4400gl) {
        int type;
        int subtype;
        Map map;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        C4911in1 c = c4400gl.c();
        int i = Build.VERSION.SDK_INT;
        Map map2 = (Map) c.f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("sdk-version", String.valueOf(i));
        c.c("model", Build.MODEL);
        c.c("hardware", Build.HARDWARE);
        c.c("device", Build.DEVICE);
        c.c("product", Build.PRODUCT);
        c.c("os-uild", Build.ID);
        c.c("manufacturer", Build.MANUFACTURER);
        c.c("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        Map map3 = (Map) c.f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = EnumC3630dg1.N;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        Map map4 = (Map) c.f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = EnumC3379cg1.N;
                subtype = 100;
            }
            map = (Map) c.f;
            if (map != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            c.c("country", Locale.getDefault().getCountry());
            c.c("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            c.c("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            c.c("application_build", Integer.toString(i2));
            return c.f();
        }
        SparseArray sparseArray3 = EnumC3379cg1.N;
        subtype = 0;
        map = (Map) c.f;
        if (map != null) {
        }
    }
}
