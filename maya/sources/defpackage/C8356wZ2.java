package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.UiModeManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.nfc.NfcAdapter;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Size;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.play.PlayActionReceiver;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: wZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8356wZ2 implements InterfaceC6632pg, InterfaceC4273gF0, InterfaceC5330kT, InterfaceC4486h52, InterfaceC1833Rq, InterfaceC4551hM, InterfaceC4752i91 {
    public static C8356wZ2 O = null;
    public static volatile long R = 0;
    public static volatile InterfaceC0543Ff0 S = null;
    public static volatile C9159zn X = null;
    public static int Y = 0;
    public static volatile String c0 = "";
    public final /* synthetic */ int N;
    public static final C8356wZ2 P = new C8356wZ2(1);
    public static final C8356wZ2 Q = new C8356wZ2(2);
    public static final /* synthetic */ C8356wZ2 T = new C8356wZ2(6);
    public static final /* synthetic */ C8356wZ2 U = new C8356wZ2(7);
    public static final /* synthetic */ C8356wZ2 V = new C8356wZ2(8);
    public static final C8356wZ2 W = new C8356wZ2(9);
    public static final C8356wZ2 Z = new C8356wZ2(10);
    public static final C8356wZ2 a0 = new C8356wZ2(11);
    public static final C8356wZ2 b0 = new C8356wZ2(12);
    public static final C8356wZ2 d0 = new C8356wZ2(14);
    public static final C8356wZ2 e0 = new C8356wZ2(15);
    public static final /* synthetic */ C8356wZ2 f0 = new C8356wZ2(16);

    public /* synthetic */ C8356wZ2(int i) {
        this.N = i;
    }

    public static ArrayList A(String str) {
        List S2 = AbstractC1564Pa2.S(str);
        ArrayList arrayList = new ArrayList(UK.t(S2, 10));
        Iterator it = S2.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public static NotificationManager C(Context context) {
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            return (NotificationManager) systemService;
        }
        return null;
    }

    public static void E(String str) {
        R = Math.max(R, System.currentTimeMillis() + 90000);
        try {
            InterfaceC0543Ff0 interfaceC0543Ff0 = S;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(str);
            }
        } catch (Throwable unused) {
        }
    }

    public static PendingIntent F(C8356wZ2 c8356wZ2, Context context, int i, String str) {
        c8356wZ2.getClass();
        return PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", str).addFlags(335544320), 201326592);
    }

    public static String G(ArrayList arrayList, int i) {
        String R2 = SK.R(SK.l0(arrayList, i), "; ", null, null, BR.k0, 30);
        return arrayList.size() > i ? IB0.g(arrayList.size() - i, R2, " (aur ", ")") : R2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0034. Please report as an issue. */
    public static DR H(String str) {
        Object obj;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        C2980b50 c2980b50 = DR.Z;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((DR) obj).N, lowerCase)) {
                break;
            }
        }
        DR dr = (DR) obj;
        if (dr != null) {
            return dr;
        }
        switch (lowerCase.hashCode()) {
            case -1915337152:
                if (!lowerCase.equals("whatsapp status")) {
                    return null;
                }
                return DR.U;
            case -1619297140:
                if (!lowerCase.equals("linked in")) {
                    return null;
                }
                return DR.S;
            case -916346253:
                if (!lowerCase.equals("twitter")) {
                    return null;
                }
                return DR.T;
            case -903148681:
                if (!lowerCase.equals("shorts")) {
                    return null;
                }
                return DR.V;
            case -217969900:
                if (!lowerCase.equals("youtube shorts")) {
                    return null;
                }
                return DR.V;
            case 3260:
                if (!lowerCase.equals("fb")) {
                    return null;
                }
                return DR.R;
            case 3358:
                if (!lowerCase.equals("ig")) {
                    return null;
                }
                return DR.Q;
            case 3786:
                if (!lowerCase.equals("wa")) {
                    return null;
                }
                return DR.U;
            case 3867:
                if (!lowerCase.equals("yt")) {
                    return null;
                }
                return DR.V;
            case 117588:
                if (!lowerCase.equals("web")) {
                    return null;
                }
                return DR.W;
            case 3026850:
                if (!lowerCase.equals("blog")) {
                    return null;
                }
                return DR.W;
            case 3343799:
                if (!lowerCase.equals("mail")) {
                    return null;
                }
                return DR.X;
            case 3347973:
                if (!lowerCase.equals("meta")) {
                    return null;
                }
                return DR.R;
            case 3530567:
                if (!lowerCase.equals("site")) {
                    return null;
                }
                return DR.W;
            case 98466462:
                if (!lowerCase.equals("gmail")) {
                    return null;
                }
                return DR.X;
            case 100360923:
                if (!lowerCase.equals("insta")) {
                    return null;
                }
                return DR.Q;
            case 108390809:
                if (!lowerCase.equals("reels")) {
                    return null;
                }
                return DR.Q;
            case 110773873:
                if (!lowerCase.equals("tweet")) {
                    return null;
                }
                return DR.T;
            case 112291595:
                if (!lowerCase.equals("x.com")) {
                    return null;
                }
                return DR.T;
            case 177085007:
                if (!lowerCase.equals("linkdin")) {
                    return null;
                }
                return DR.S;
            case 1102578873:
                if (!lowerCase.equals("newsletter")) {
                    return null;
                }
                return DR.X;
            case 1673394091:
                if (!lowerCase.equals("instagram reels")) {
                    return null;
                }
                return DR.Q;
            default:
                return null;
        }
    }

    public static IX2 N(Context context, AbstractC3925er2 abstractC3925er2) {
        byte[] copyOf;
        IX2 c1110Kr;
        IW1 d = IW1.g.d(context);
        String E = d.E("agentic_llm_key_wrapped");
        if (E == null) {
            E = "";
        }
        int length = E.length();
        Lr lr = Lr.b;
        C1421Nr c1421Nr = C1421Nr.b;
        if (length == 0) {
            String E2 = d.E("agentic_llm_api_key");
            return (E2 != null ? E2 : "").length() > 0 ? c1421Nr : lr;
        }
        C6738q6 c6738q6 = null;
        C3424cr2 c3424cr2 = abstractC3925er2 instanceof C3424cr2 ? (C3424cr2) abstractC3925er2 : null;
        C2356Wq2 c2356Wq2 = c3424cr2 != null ? c3424cr2.a : null;
        if (AbstractC2396Xa2.p(E)) {
            return lr;
        }
        if (c2356Wq2 != null) {
            if (c2356Wq2.f) {
                copyOf = null;
            } else {
                byte[] bArr = c2356Wq2.c;
                copyOf = Arrays.copyOf(bArr, bArr.length);
            }
            if (copyOf != null) {
                AbstractC4763iC0 c = AbstractC5012jC0.c(E, copyOf);
                if (c instanceof C4512hC0) {
                    Iterator it = c2356Wq2.e().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c6738q6 = new C6738q6(c, false);
                            break;
                        }
                        AbstractC4763iC0 c2 = AbstractC5012jC0.c(E, (byte[]) it.next());
                        if (c2 instanceof C4261gC0) {
                            c6738q6 = new C6738q6(c2, true);
                            break;
                        }
                    }
                } else {
                    c6738q6 = new C6738q6(c, false);
                }
            }
            if (c6738q6 != null) {
                AbstractC4763iC0 abstractC4763iC0 = (AbstractC4763iC0) c6738q6.b;
                if (abstractC4763iC0 instanceof C4261gC0) {
                    C4261gC0 c4261gC0 = (C4261gC0) abstractC4763iC0;
                    if (AbstractC2396Xa2.p(c4261gC0.a)) {
                        return new C1110Kr(C4010fC0.b);
                    }
                    c1110Kr = new C1317Mr(c4261gC0.a);
                } else {
                    c1110Kr = new C1110Kr(abstractC4763iC0);
                }
                return c1110Kr;
            }
        }
        return c1421Nr;
    }

    public static final float j(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float max;
        float abs = Math.abs(f);
        float signum = Math.signum(f);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            max = signum * fArr2[binarySearch];
        } else {
            int i = -(binarySearch + 1);
            int i2 = i - 1;
            if (i2 >= fArr.length - 1) {
                float f6 = fArr[fArr.length - 1];
                float f7 = fArr2[fArr.length - 1];
                if (f6 == 0.0f) {
                    return 0.0f;
                }
                return (f7 / f6) * f;
            }
            if (i2 == -1) {
                float f8 = fArr[0];
                f4 = fArr2[0];
                f5 = f8;
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                float f9 = fArr[i2];
                float f10 = fArr[i];
                f2 = fArr2[i2];
                f3 = f9;
                f4 = fArr2[i];
                f5 = f10;
            }
            max = signum * (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (abs - f3) / (f5 - f3)))) + f2);
        }
        return max;
    }

    public static final String k(List list) {
        return AbstractC5894mj.j(SK.R(SK.l0(list, 8), ", ", null, null, null, 62), list.size() > 8 ? AbstractC5894mj.i(" (aur ", list.size() - 8, ")") : "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x031f, code lost:
    
        if (r10 != 0) goto L31;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:199:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010a A[Catch: all -> 0x0103, TRY_LEAVE, TryCatch #1 {all -> 0x0103, blocks: (B:201:0x00f2, B:203:0x00fe, B:67:0x0106, B:69:0x010a), top: B:200:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC3372ce2 l(Context context, HX1 hx1) {
        Object rk1;
        Object rk12;
        Object rk13;
        EnumC3372ce2 enumC3372ce2;
        Integer valueOf;
        Object rk14;
        boolean isLocationEnabled;
        Method method;
        Object invoke;
        Object rk15;
        boolean z;
        Boolean bool;
        Object rk16;
        Object rk17;
        Object rk18;
        int i;
        r0 = null;
        List list = null;
        int ordinal = hx1.ordinal();
        EnumC3372ce2 enumC3372ce22 = EnumC3372ce2.P;
        EnumC3372ce2 enumC3372ce23 = EnumC3372ce2.N;
        EnumC3372ce2 enumC3372ce24 = EnumC3372ce2.O;
        switch (ordinal) {
            case 0:
                try {
                    Object systemService = context.getSystemService("wifi");
                    WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                    valueOf = wifiManager != null ? Integer.valueOf(wifiManager.getWifiState()) : null;
                } catch (Throwable th) {
                    rk13 = new RK1(th);
                }
                if (valueOf != null && valueOf.intValue() == 3) {
                    rk13 = enumC3372ce23;
                    enumC3372ce2 = (EnumC3372ce2) (rk13 instanceof RK1 ? null : rk13);
                    if (enumC3372ce2 == null) {
                        int i2 = Settings.Global.getInt(context.getContentResolver(), "wifi_on", -1);
                        if (i2 != 0) {
                            if (i2 != 1 && i2 != 2) {
                                if (i2 != 3) {
                                    return enumC3372ce22;
                                }
                            }
                            return enumC3372ce23;
                        }
                        return enumC3372ce24;
                    }
                    return enumC3372ce2;
                }
                if (valueOf.intValue() == 1) {
                    rk13 = enumC3372ce24;
                    enumC3372ce2 = (EnumC3372ce2) (rk13 instanceof RK1 ? null : rk13);
                    if (enumC3372ce2 == null) {
                    }
                    return enumC3372ce2;
                }
                rk13 = null;
                enumC3372ce2 = (EnumC3372ce2) (rk13 instanceof RK1 ? null : rk13);
                if (enumC3372ce2 == null) {
                }
                return enumC3372ce2;
            case 1:
                try {
                    Object systemService2 = context.getSystemService("bluetooth");
                    BluetoothManager bluetoothManager = systemService2 instanceof BluetoothManager ? (BluetoothManager) systemService2 : null;
                    rk1 = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                boolean z2 = rk1 instanceof RK1;
                Object obj = rk1;
                if (z2) {
                    obj = null;
                }
                BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) obj;
                Integer valueOf2 = bluetoothAdapter != null ? Integer.valueOf(bluetoothAdapter.getState()) : null;
                if (valueOf2 == null || valueOf2.intValue() != 12) {
                    if (valueOf2 == null || valueOf2.intValue() != 10) {
                        return enumC3372ce22;
                    }
                    return enumC3372ce24;
                }
                return enumC3372ce23;
            case 2:
                Object systemService3 = context.getSystemService("phone");
                TelephonyManager telephonyManager = systemService3 instanceof TelephonyManager ? (TelephonyManager) systemService3 : null;
                try {
                    int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                    if (defaultDataSubscriptionId != -1) {
                        telephonyManager = telephonyManager != null ? telephonyManager.createForSubscriptionId(defaultDataSubscriptionId) : null;
                    }
                    if (telephonyManager != null) {
                        Boolean valueOf3 = Boolean.valueOf(telephonyManager.isDataEnabled());
                        if (valueOf3.equals(Boolean.TRUE)) {
                            rk14 = enumC3372ce23;
                        } else {
                            if (!valueOf3.equals(Boolean.FALSE)) {
                                throw new RuntimeException();
                            }
                            rk14 = enumC3372ce24;
                        }
                    } else {
                        rk14 = null;
                    }
                } catch (Throwable th3) {
                    rk14 = new RK1(th3);
                }
                enumC3372ce2 = (EnumC3372ce2) (rk14 instanceof RK1 ? null : rk14);
                if (enumC3372ce2 == null) {
                    int i3 = Settings.Global.getInt(context.getContentResolver(), "mobile_data", -1);
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return enumC3372ce22;
                        }
                        return enumC3372ce23;
                    }
                    return enumC3372ce24;
                }
                return enumC3372ce2;
            case 3:
                int i4 = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", -1);
                if (i4 != 0) {
                    if (i4 != 1) {
                        return enumC3372ce22;
                    }
                    return enumC3372ce23;
                }
                return enumC3372ce24;
            case 4:
                if (Build.VERSION.SDK_INT >= 28) {
                    Object systemService4 = context.getSystemService("location");
                    LocationManager locationManager = systemService4 instanceof LocationManager ? (LocationManager) systemService4 : null;
                    if (locationManager != null) {
                        isLocationEnabled = locationManager.isLocationEnabled();
                        Boolean valueOf4 = Boolean.valueOf(isLocationEnabled);
                        if (!valueOf4.equals(Boolean.TRUE)) {
                            if (!valueOf4.equals(Boolean.FALSE)) {
                                throw new RuntimeException();
                            }
                            enumC3372ce23 = enumC3372ce24;
                        }
                        return enumC3372ce23;
                    }
                }
                int i5 = Settings.Secure.getInt(context.getContentResolver(), "location_mode", -1);
                if (i5 == -1) {
                    return enumC3372ce22;
                }
                break;
            case 5:
                try {
                    rk12 = NfcAdapter.getDefaultAdapter(context);
                } catch (Throwable th4) {
                    rk12 = new RK1(th4);
                }
                NfcAdapter nfcAdapter = (NfcAdapter) (rk12 instanceof RK1 ? null : rk12);
                if (nfcAdapter == null) {
                    return enumC3372ce22;
                }
                Boolean valueOf5 = Boolean.valueOf(nfcAdapter.isEnabled());
                if (!valueOf5.equals(Boolean.TRUE)) {
                    if (!valueOf5.equals(Boolean.FALSE)) {
                        throw new RuntimeException();
                    }
                    return enumC3372ce24;
                }
                return enumC3372ce23;
            case 6:
                Object systemService5 = context.getSystemService("wifi");
                WifiManager wifiManager2 = systemService5 instanceof WifiManager ? (WifiManager) systemService5 : null;
                if (wifiManager2 != null) {
                    try {
                        method = wifiManager2.getClass().getMethod("isWifiApEnabled", null);
                    } catch (Throwable th5) {
                        rk15 = new RK1(th5);
                    }
                    if (method != null) {
                        invoke = method.invoke(wifiManager2, null);
                        rk15 = !(invoke instanceof Boolean) ? (Boolean) invoke : null;
                        z = rk15 instanceof RK1;
                        Object obj2 = rk15;
                        if (z) {
                            obj2 = null;
                        }
                        bool = (Boolean) obj2;
                        if (bool == null) {
                            if (!bool.equals(Boolean.TRUE)) {
                                if (!bool.equals(Boolean.FALSE)) {
                                    throw new RuntimeException();
                                }
                                enumC3372ce23 = enumC3372ce24;
                            }
                            y("reflect", enumC3372ce23);
                        } else {
                            try {
                                rk16 = context.registerReceiver(null, new IntentFilter("android.net.wifi.WIFI_AP_STATE_CHANGED"));
                            } catch (Throwable th6) {
                                rk16 = new RK1(th6);
                            }
                            if (rk16 instanceof RK1) {
                                rk16 = null;
                            }
                            Intent intent = (Intent) rk16;
                            Integer valueOf6 = intent != null ? Integer.valueOf(intent.getIntExtra("wifi_state", -1)) : null;
                            if (valueOf6 == null || valueOf6.intValue() != 13) {
                                if (valueOf6 != null && valueOf6.intValue() == 11) {
                                    y("ap_sticky", enumC3372ce24);
                                    return enumC3372ce24;
                                }
                                try {
                                    rk17 = context.registerReceiver(null, new IntentFilter("android.net.conn.TETHER_STATE_CHANGED"));
                                } catch (Throwable th7) {
                                    rk17 = new RK1(th7);
                                }
                                if (rk17 instanceof RK1) {
                                    rk17 = null;
                                }
                                Intent intent2 = (Intent) rk17;
                                if (intent2 != null) {
                                    if (!intent2.hasExtra("tetherArray")) {
                                        intent2 = null;
                                    }
                                    if (intent2 != null) {
                                        try {
                                            rk18 = intent2.getStringArrayListExtra("tetherArray");
                                        } catch (Throwable th8) {
                                            rk18 = new RK1(th8);
                                        }
                                        list = (ArrayList) (rk18 instanceof RK1 ? null : rk18);
                                        if (list == null) {
                                            list = H30.N;
                                        }
                                    }
                                }
                                String str = list == null ? "none" : "tether_sticky";
                                List list2 = AbstractC3873ee2.a;
                                if (list != null) {
                                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(AbstractC1564Pa2.s0(((String) it.next()).toLowerCase(Locale.ROOT)).toString());
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        Object next = it2.next();
                                        if (((String) next).length() > 0) {
                                            arrayList2.add(next);
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        Iterator it3 = arrayList2.iterator();
                                        while (it3.hasNext()) {
                                            String str2 = (String) it3.next();
                                            List list3 = AbstractC3873ee2.c;
                                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                Iterator it4 = list3.iterator();
                                                while (it4.hasNext()) {
                                                    if (AbstractC2396Xa2.u(str2, (String) it4.next(), false)) {
                                                        enumC3372ce22 = enumC3372ce23;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        Iterator it5 = arrayList2.iterator();
                                        while (it5.hasNext()) {
                                            String str3 = (String) it5.next();
                                            List list4 = AbstractC3873ee2.d;
                                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                                Iterator it6 = list4.iterator();
                                                while (it6.hasNext()) {
                                                    if (AbstractC2396Xa2.u(str3, (String) it6.next(), false)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    enumC3372ce22 = enumC3372ce24;
                                }
                                y(str, enumC3372ce22);
                                return enumC3372ce22;
                            }
                            y("ap_sticky", enumC3372ce23);
                        }
                        return enumC3372ce23;
                    }
                }
                invoke = null;
                if (!(invoke instanceof Boolean)) {
                }
                z = rk15 instanceof RK1;
                Object obj22 = rk15;
                if (z) {
                }
                bool = (Boolean) obj22;
                if (bool == null) {
                }
                return enumC3372ce23;
            case 7:
                Object systemService6 = context.getSystemService("uimode");
                UiModeManager uiModeManager = systemService6 instanceof UiModeManager ? (UiModeManager) systemService6 : null;
                Integer valueOf7 = uiModeManager != null ? Integer.valueOf(uiModeManager.getNightMode()) : null;
                if (valueOf7 == null || valueOf7.intValue() != 2) {
                    if ((valueOf7 == null || valueOf7.intValue() != 1) && (i = Resources.getSystem().getConfiguration().uiMode & 48) != 16) {
                        if (i != 32) {
                            return enumC3372ce22;
                        }
                    }
                    return enumC3372ce24;
                }
                return enumC3372ce23;
            case 8:
                int i6 = Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", -1);
                if (i6 != 0) {
                    if (i6 != 1) {
                        return enumC3372ce22;
                    }
                    return enumC3372ce23;
                }
                return enumC3372ce24;
            case 9:
                Object systemService7 = context.getSystemService("power");
                PowerManager powerManager = systemService7 instanceof PowerManager ? (PowerManager) systemService7 : null;
                if (powerManager == null) {
                    return enumC3372ce22;
                }
                Boolean valueOf8 = Boolean.valueOf(powerManager.isPowerSaveMode());
                if (!valueOf8.equals(Boolean.TRUE)) {
                    if (!valueOf8.equals(Boolean.FALSE)) {
                        throw new RuntimeException();
                    }
                    return enumC3372ce24;
                }
                return enumC3372ce23;
            case 10:
                Object systemService8 = context.getSystemService("notification");
                NotificationManager notificationManager = systemService8 instanceof NotificationManager ? (NotificationManager) systemService8 : null;
                Integer valueOf9 = notificationManager != null ? Integer.valueOf(notificationManager.getCurrentInterruptionFilter()) : null;
                if (valueOf9 == null || valueOf9.intValue() != 1) {
                    if ((valueOf9 == null || valueOf9.intValue() != 2) && ((valueOf9 == null || valueOf9.intValue() != 4) && (valueOf9 == null || valueOf9.intValue() != 3))) {
                        return enumC3372ce22;
                    }
                    return enumC3372ce23;
                }
                return enumC3372ce24;
            default:
                throw new RuntimeException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0082 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0085 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m(List list, IU iu, CS cs) {
        CU cu;
        int i;
        List list2;
        Iterator it;
        UG1 ug1;
        Throwable th;
        if (cs instanceof CU) {
            CU cu2 = (CU) cs;
            int i2 = cu2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cu2.T = i2 - Integer.MIN_VALUE;
                cu = cu2;
                Object obj = cu.S;
                Object obj2 = EnumC7579tT.N;
                i = cu.T;
                if (i != 0) {
                    LX2.c(obj);
                    ArrayList arrayList = new ArrayList();
                    DU du = new DU(list, arrayList, null);
                    cu.Q = arrayList;
                    cu.T = 1;
                    if (iu.a(du, cu) == obj2) {
                        return obj2;
                    }
                    list2 = arrayList;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = cu.R;
                        ug1 = (UG1) cu.Q;
                        try {
                            LX2.c(obj);
                            ug1 = ug1;
                        } catch (Throwable th2) {
                            Object obj3 = ug1.N;
                            if (obj3 == null) {
                                ug1.N = th2;
                                ug1 = ug1;
                            } else {
                                AbstractC4817iP2.c((Throwable) obj3, th2);
                                ug1 = ug1;
                            }
                        }
                        while (it.hasNext()) {
                            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) it.next();
                            cu.Q = ug1;
                            cu.R = it;
                            cu.T = 2;
                            if (interfaceC0543Ff0.l(cu) == obj2) {
                                return obj2;
                            }
                        }
                        th = (Throwable) ug1.N;
                        if (th == null) {
                            return C0589Fq2.a;
                        }
                        throw th;
                    }
                    list2 = (List) cu.Q;
                    LX2.c(obj);
                }
                Object obj4 = new Object();
                it = list2.iterator();
                ug1 = obj4;
                while (it.hasNext()) {
                }
                th = (Throwable) ug1.N;
                if (th == null) {
                }
            }
        }
        cu = new DS(cs);
        Object obj5 = cu.S;
        Object obj22 = EnumC7579tT.N;
        i = cu.T;
        if (i != 0) {
        }
        Object obj42 = new Object();
        it = list2.iterator();
        ug1 = obj42;
        while (it.hasNext()) {
        }
        th = (Throwable) ug1.N;
        if (th == null) {
        }
    }

    public static final boolean n(Context context, String str) {
        Object rk1;
        try {
            rk1 = Boolean.valueOf(context.checkSelfPermission(str) == 0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r12v12, types: [V70] */
    public static Bitmap o(Context context, Uri uri, final int i) {
        Object rk1;
        ImageDecoder.Source createSource;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (Build.VERSION.SDK_INT < 28) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream openInputStream = contentResolver.openInputStream(uri);
                if (openInputStream != null) {
                    try {
                        BitmapFactory.decodeStream(openInputStream, null, options);
                        PZ2.s(openInputStream, null);
                    } finally {
                    }
                }
                int i2 = 1;
                while (true) {
                    int i3 = i2 * 2;
                    if (Math.max(options.outWidth, options.outHeight) / i3 < i) {
                        break;
                    }
                    i2 = i3;
                }
                openInputStream = contentResolver.openInputStream(uri);
                if (openInputStream != null) {
                    try {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i2;
                        Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options2);
                        PZ2.s(openInputStream, null);
                        if (decodeStream != null) {
                            openInputStream = contentResolver.openInputStream(uri);
                            int i4 = 0;
                            if (openInputStream != null) {
                                try {
                                    int attributeInt = new ExifInterface(openInputStream).getAttributeInt("Orientation", 1);
                                    if (attributeInt == 3) {
                                        i4 = 180;
                                    } else if (attributeInt == 6) {
                                        i4 = 90;
                                    } else if (attributeInt == 8) {
                                        i4 = 270;
                                    }
                                    PZ2.s(openInputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            if (i4 == 0) {
                                rk1 = decodeStream;
                            } else {
                                int width = decodeStream.getWidth();
                                int height = decodeStream.getHeight();
                                Matrix matrix = new Matrix();
                                matrix.postRotate(i4);
                                rk1 = Bitmap.createBitmap(decodeStream, 0, 0, width, height, matrix, true);
                                if (rk1 != decodeStream) {
                                    decodeStream.recycle();
                                }
                            }
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return null;
            }
            createSource = ImageDecoder.createSource(contentResolver, uri);
            rk1 = ImageDecoder.decodeBitmap(createSource, new ImageDecoder.OnHeaderDecodedListener() { // from class: V70
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    Size size;
                    Size size2;
                    int i5 = i;
                    imageDecoder.setAllocator(1);
                    size = imageInfo.getSize();
                    int width2 = size.getWidth();
                    size2 = imageInfo.getSize();
                    int height2 = size2.getHeight();
                    float min = Math.min(1.0f, i5 / Math.max(width2, height2));
                    if (min < 1.0f) {
                        int i6 = (int) (width2 * min);
                        if (i6 < 1) {
                            i6 = 1;
                        }
                        int i7 = (int) (height2 * min);
                        imageDecoder.setTargetSize(i6, i7 >= 1 ? i7 : 1);
                    }
                }
            });
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (Bitmap) (rk1 instanceof RK1 ? null : rk1);
    }

    public static void q(Context context) {
        NotificationManager C = C(context);
        if (C == null) {
            return;
        }
        try {
            NotificationChannel notificationChannel = new NotificationChannel("maya_play", AbstractC8320wQ2.h(context, R.string.system_play_channel, new Object[0]), 4);
            notificationChannel.setDescription(AbstractC8320wQ2.h(context, R.string.system_play_channel_desc, new Object[0]));
            C.createNotificationChannel(notificationChannel);
        } catch (Throwable unused) {
        }
    }

    public static String r(Context context, String str) {
        switch (str.hashCode()) {
            case -1367590532:
                return !str.equals("carrom") ? str : AbstractC8320wQ2.h(context, R.string.toolsui_carrom_title, new Object[0]);
            case -898031821:
                return !str.equals("snakes") ? str : AbstractC8320wQ2.h(context, R.string.toolsui_snakes_title, new Object[0]);
            case 3333076:
                return !str.equals("ludo") ? str : AbstractC8320wQ2.h(context, R.string.toolsui_ludo_title, new Object[0]);
            case 94627584:
                return !str.equals("chess") ? str : AbstractC8320wQ2.h(context, R.string.toolsui_games_chess, new Object[0]);
            default:
                return str;
        }
    }

    public static void y(String str, EnumC3372ce2 enumC3372ce2) {
        if (str.equals(c0)) {
            return;
        }
        c0 = str;
        File file = W5.a;
        W5.c("SETTINGS hotspot read via=".concat(str));
    }

    public static byte[] z(Bitmap bitmap, int i, int i2) {
        Object rk1;
        if ((i2 & 2) != 0) {
            i = 720;
        }
        try {
            float min = Math.min(1.0f, i / Math.max(bitmap.getWidth(), bitmap.getHeight()));
            Bitmap createScaledBitmap = min < 1.0f ? Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true) : bitmap;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 82, byteArrayOutputStream);
            if (createScaledBitmap != bitmap) {
                createScaledBitmap.recycle();
            }
            rk1 = byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return (byte[]) rk1;
    }

    public synchronized void B(Context context, C2356Wq2 c2356Wq2) {
        String str;
        IW1 d = IW1.g.d(context);
        String E = d.E("agentic_llm_api_key");
        if (E == null) {
            E = "";
        }
        if (E.length() == 0) {
            return;
        }
        C1006Jr K = q13.K(E, c2356Wq2, new SecureRandom());
        if (K == null) {
            W5.c("AGENTIC key migration skipped: the sealed copy did not verify - plaintext kept for the next unlock");
            return;
        }
        boolean G = d.G(K.a, K.b);
        File file = W5.a;
        if (G) {
            str = "AGENTIC key migrated: sealed under kid=" + c2356Wq2.h + ", plaintext erased";
        } else {
            str = "AGENTIC key migration failed to write - plaintext kept for the next unlock";
        }
        W5.c(str);
    }

    public void D(Context context, int i) {
        boolean z;
        boolean z2;
        if (i == 1) {
            return;
        }
        C9159zn t = t(context);
        synchronized (t) {
            if (i == 1) {
                z = false;
            } else {
                try {
                    boolean a = t.a();
                    int i2 = t.b + 1;
                    t.b = i2;
                    if (i == 3) {
                        t.a++;
                    }
                    if (i2 >= 80) {
                        t.b = i2 / 2;
                        t.a /= 2;
                    }
                    z = t.a() != a;
                } finally {
                }
            }
        }
        if (z) {
            File file = W5.a;
            W5.c("NOISE habit open=" + t.a() + " foreign=" + t.a + " of=" + t.b);
        }
        synchronized (this) {
            int i3 = Y + 1;
            Y = i3;
            z2 = z || i3 >= 5;
            Y = 0;
        }
        if (z2) {
            AbstractC8195vw.e(0, context, "noise_habit").putInt("foreign", t.a).putInt("total", t.b).apply();
        }
    }

    public synchronized void I(Context context, C2356Wq2 c2356Wq2) {
        String str;
        String str2;
        try {
            IW1 d = IW1.g.d(context);
            String E = d.E("agentic_llm_key_wrapped");
            if (E == null) {
                E = "";
            }
            if (E.length() == 0) {
                return;
            }
            HX2 I = q13.I(E, c2356Wq2);
            if (!I.equals(C0694Gr.b)) {
                if (I instanceof C0798Hr) {
                    boolean G = d.G(((C0798Hr) I).b.a, ((C0798Hr) I).b.b);
                    File file = W5.a;
                    if (G) {
                        str2 = "AGENTIC key re-sealed after a secret rotation: was kid=" + AbstractC5012jC0.b(E) + ", now kid=" + c2356Wq2.h;
                    } else {
                        str2 = "AGENTIC key re-seal failed to write - the old blob still opens while the server offers the old secret";
                    }
                    W5.c(str2);
                } else if (I instanceof C0902Ir) {
                    File file2 = W5.a;
                    AbstractC4763iC0 abstractC4763iC0 = ((C0902Ir) I).b;
                    if (abstractC4763iC0 instanceof C4261gC0) {
                        str = "ok";
                    } else if (abstractC4763iC0.equals(C4512hC0.a)) {
                        str = "other_secret";
                    } else if (abstractC4763iC0.equals(C4010fC0.b)) {
                        str = "damaged";
                    } else {
                        if (!abstractC4763iC0.equals(C4010fC0.c)) {
                            throw new RuntimeException();
                        }
                        str = "newer_format";
                    }
                    W5.c("AGENTIC key does not open with this unlock (" + str + "): blob kid=" + AbstractC5012jC0.b(E) + " unlock kid=" + c2356Wq2.h + " prev=" + c2356Wq2.e().size() + " - blob left untouched");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a6 -> B:10:0x00a9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object J(Context context, int i, CS cs) {
        C7523tF c7523tF;
        int i2;
        C1310Mp0 c1310Mp0;
        int i3;
        int i4;
        if (cs instanceof C7523tF) {
            c7523tF = (C7523tF) cs;
            int i5 = c7523tF.V;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c7523tF.V = i5 - Integer.MIN_VALUE;
                Object obj = c7523tF.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7523tF.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    M92 m92 = C5520lE.f;
                    m92.j(null, new C1727Qp1(Integer.valueOf(((Number) ((C1727Qp1) m92.getValue()).N).intValue() + 1), Integer.valueOf(i)));
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    if (MainActivity.l0 && TX2.b(MainActivity.o0, "chess")) {
                        return Boolean.TRUE;
                    }
                    if (MainActivity.l0) {
                        M92 m922 = MainActivity.m0;
                        m922.getClass();
                        m922.j(null, "chess");
                    } else {
                        try {
                            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                            intent.addFlags(805306368);
                            intent.putExtra("open_route", "chess");
                            context.startActivity(intent);
                        } catch (Throwable unused) {
                        }
                    }
                    c1310Mp0 = c1310Mp02;
                    i3 = 30;
                    i4 = 0;
                    if (i4 < i3) {
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = c7523tF.S;
                    i3 = c7523tF.R;
                    c1310Mp0 = c7523tF.Q;
                    LX2.c(obj);
                    c1310Mp0.getClass();
                    if (!MainActivity.l0 && TX2.b(MainActivity.o0, "chess")) {
                        return Boolean.TRUE;
                    }
                    i4++;
                    if (i4 < i3) {
                        c7523tF.Q = c1310Mp0;
                        c7523tF.R = i3;
                        c7523tF.S = i4;
                        c7523tF.V = 1;
                        if (AbstractC4040fJ2.d(100L, c7523tF) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1310Mp0.getClass();
                        if (!MainActivity.l0) {
                        }
                        i4++;
                        if (i4 < i3) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        c7523tF = new C7523tF(this, cs);
        Object obj2 = c7523tF.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7523tF.V;
        if (i2 != 0) {
        }
    }

    public void K(Context context, C7196rw0 c7196rw0) {
        Object rk1;
        Integer num;
        q(context);
        String str = c7196rw0.a;
        int hashCode = str.hashCode() & 1048575;
        int i = 61100000 + hashCode;
        C5756mA1 c5756mA1 = c7196rw0.b;
        String str2 = c5756mA1.b;
        if (AbstractC2396Xa2.p(str2)) {
            str2 = c5756mA1.a;
        }
        Intent addFlags = new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "play_room").addFlags(335544320);
        addFlags.putExtra("play_accept_invite", str);
        PendingIntent activity = PendingIntent.getActivity(context, i, addFlags, 201326592);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, new Intent(context, (Class<?>) PlayActionReceiver.class).setAction("com.getmaya.android.play.DECLINE").putExtra("invite", str), 201326592);
        String str3 = c7196rw0.f;
        String str4 = c7196rw0.c;
        String h = (str3 == null || (num = c7196rw0.g) == null) ? AbstractC8320wQ2.h(context, R.string.system_play_invite_text, new Object[0]) : AbstractC8320wQ2.h(context, R.string.system_plobby_invite_text, r(context, str4), num.toString());
        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_play");
        c6888qh1.v.icon = R.drawable.ic_stat_maya;
        c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.system_play_invite_title, str2, r(context, str4)));
        c6888qh1.f = C6888qh1.c(h);
        C6510pB1 c6510pB1 = new C6510pB1(12);
        c6510pB1.P = C6888qh1.c(h);
        c6888qh1.e(c6510pB1);
        c6888qh1.j = 1;
        c6888qh1.o = "call";
        c6888qh1.d(16);
        c6888qh1.g = F(this, context, hashCode + 61100001, "play_friends");
        String h2 = AbstractC8320wQ2.h(context, R.string.system_play_accept, new Object[0]);
        Bundle bundle = new Bundle();
        CharSequence c = C6888qh1.c(h2);
        Set set = AbstractC2209Vg.a;
        int i2 = Build.VERSION.SDK_INT;
        try {
            rk1 = Boolean.valueOf(C0030Ah.N.c());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean z = ((Boolean) rk1).booleanValue() && i2 >= 31;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c6888qh1.b.add(new C6638ph1(null, c, activity, bundle, arrayList2.isEmpty() ? null : (QI1[]) arrayList2.toArray(new QI1[arrayList2.size()]), arrayList.isEmpty() ? null : (QI1[]) arrayList.toArray(new QI1[arrayList.size()]), true, 0, true, false, z));
        c6888qh1.a(0, AbstractC8320wQ2.h(context, R.string.system_play_decline, new Object[0]), broadcast);
        c6888qh1.t = BU2.l(c7196rw0.e, 1, 120) * 1000;
        HT2.d(context, c6888qh1, "maya_play");
        Notification b = c6888qh1.b();
        try {
            NotificationManager C = C(context);
            if (C != null) {
                C.notify(i, b);
            }
        } catch (Throwable unused) {
        }
    }

    public void L(Context context, C5756mA1 c5756mA1, String str, int i) {
        q(context);
        String str2 = c5756mA1.a;
        int hashCode = (str2.hashCode() & 1048575) + 61300000;
        String str3 = c5756mA1.b;
        if (AbstractC2396Xa2.p(str3)) {
            str3 = str2;
        }
        String h = AbstractC8320wQ2.h(context, R.string.system_play_message_title, str3);
        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_play");
        c6888qh1.v.icon = R.drawable.ic_stat_maya;
        c6888qh1.e = C6888qh1.c(h);
        c6888qh1.f = C6888qh1.c(str);
        C6510pB1 c6510pB1 = new C6510pB1(12);
        c6510pB1.P = C6888qh1.c(str);
        c6888qh1.e(c6510pB1);
        c6888qh1.i = i;
        c6888qh1.d(16);
        c6888qh1.g = F(this, context, hashCode, "play_chat/".concat(str2));
        HT2.d(context, c6888qh1, "maya_play");
        Notification b = c6888qh1.b();
        try {
            NotificationManager C = C(context);
            if (C != null) {
                C.notify(hashCode, b);
            }
        } catch (Throwable unused) {
        }
    }

    public void M(Context context, PL1 pl1) {
        String h;
        q(context);
        String r = r(context, pl1.b);
        int C = AbstractC8195vw.C(pl1.c);
        String str = pl1.d;
        if (C == 0) {
            h = AbstractC2396Xa2.p(str) ^ true ? AbstractC8320wQ2.h(context, R.string.system_play_match_accepted_title, str) : AbstractC8320wQ2.h(context, R.string.system_play_match_accepted_title_anon, new Object[0]);
        } else if (C == 1) {
            h = AbstractC2396Xa2.p(str) ^ true ? AbstractC8320wQ2.h(context, R.string.system_play_match_found_vs, str) : AbstractC8320wQ2.h(context, R.string.system_play_match_found_title, new Object[0]);
        } else {
            if (C != 2) {
                throw new RuntimeException();
            }
            h = AbstractC8320wQ2.h(context, R.string.system_plobby_started_title, new Object[0]);
        }
        String h2 = AbstractC8320wQ2.h(context, R.string.system_play_match_text, r);
        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_play");
        c6888qh1.v.icon = R.drawable.ic_stat_maya;
        c6888qh1.e = C6888qh1.c(h);
        c6888qh1.f = C6888qh1.c(h2);
        c6888qh1.j = 1;
        c6888qh1.o = "event";
        c6888qh1.d(16);
        c6888qh1.g = F(this, context, 61400000, "play_room");
        c6888qh1.t = 900000L;
        HT2.d(context, c6888qh1, "maya_play");
        Notification b = c6888qh1.b();
        try {
            NotificationManager C2 = C(context);
            if (C2 != null) {
                C2.notify(61400000, b);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.InterfaceC4273gF0
    public int a(Object obj) {
        return -1;
    }

    @Override // defpackage.InterfaceC6632pg
    public EnumC6882qg b() {
        return EnumC6882qg.P;
    }

    @Override // defpackage.InterfaceC6632pg
    public boolean c() {
        return false;
    }

    @Override // defpackage.InterfaceC6632pg
    public boolean d() {
        return false;
    }

    @Override // defpackage.InterfaceC6632pg
    public boolean e() {
        return false;
    }

    @Override // defpackage.InterfaceC4486h52
    public boolean f(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.InterfaceC4752i91
    public void g(P81 p81, boolean z) {
    }

    @Override // defpackage.InterfaceC4273gF0
    public /* bridge */ /* synthetic */ Object getKey(int i) {
        return null;
    }

    @Override // defpackage.InterfaceC1833Rq
    public long h(SR1 sr1, int i) {
        return sr1.f.l(i);
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        return new C1779Rc1(ok1.h(AbstractC1675Qc1.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(CS cs, Context context, String str) {
        C7273sF c7273sF;
        int i;
        if (cs instanceof C7273sF) {
            c7273sF = (C7273sF) cs;
            int i2 = c7273sF.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7273sF.S = i2 - Integer.MIN_VALUE;
                Object obj = c7273sF.Q;
                Object obj2 = EnumC7579tT.N;
                i = c7273sF.S;
                if (i != 0) {
                    LX2.c(obj);
                    CD cd = (CD) C5520lE.e.N.getValue();
                    if ((!cd.b && cd.s == null) || !GF.d.contains(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT))) {
                        return null;
                    }
                    int i3 = cd.b ? 1 : 2;
                    c7273sF.S = 1;
                    obj = J(context, i3, c7273sF);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return AbstractC1815Rl1.g("Boss ki chess isi app ke andar chal rahi hai, isliye koi doosri app nahi kholi. ", !((Boolean) obj).booleanValue() ? "Apna chess board saamne le aayi. " : "Board abhi saamne nahi aa paya: Boss se kaho app khol lein. ", "Aage ki chaal chess_move se, haal chess_status se.");
            }
        }
        c7273sF = new C7273sF(this, cs);
        Object obj3 = c7273sF.Q;
        Object obj22 = EnumC7579tT.N;
        i = c7273sF.S;
        if (i != 0) {
        }
        return AbstractC1815Rl1.g("Boss ki chess isi app ke andar chal rahi hai, isliye koi doosri app nahi kholi. ", !((Boolean) obj3).booleanValue() ? "Apna chess board saamne le aayi. " : "Board abhi saamne nahi aa paya: Boss se kaho app khol lein. ", "Aage ki chaal chess_move se, haal chess_status se.");
    }

    public C2313Wg s(Context context) {
        C2313Wg c2313Wg = C2313Wg.c;
        if (c2313Wg == null) {
            synchronized (this) {
                c2313Wg = C2313Wg.c;
                if (c2313Wg == null) {
                    c2313Wg = new C2313Wg(context.getApplicationContext().getSharedPreferences("maya_app_lock", 0));
                    C2313Wg.c = c2313Wg;
                }
            }
        }
        return c2313Wg;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [zn, java.lang.Object] */
    public C9159zn t(Context context) {
        C9159zn c9159zn = X;
        if (c9159zn == null) {
            synchronized (this) {
                C9159zn c9159zn2 = X;
                c9159zn = c9159zn2;
                if (c9159zn2 == null) {
                    int i = 0;
                    SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("noise_habit", 0);
                    int i2 = sharedPreferences.getInt("foreign", 0);
                    int i3 = sharedPreferences.getInt("total", 0);
                    ?? obj = new Object();
                    obj.a = i2 < 0 ? 0 : i2;
                    if (i2 >= 0) {
                        i = i2;
                    }
                    if (i3 < i) {
                        i3 = i;
                    }
                    obj.b = i3;
                    X = obj;
                    c9159zn = obj;
                }
            }
        }
        return c9159zn;
    }

    public String toString() {
        switch (this.N) {
            case 11:
                return "ReferentialEqualityPolicy";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC4752i91
    public boolean u(P81 p81) {
        return false;
    }

    public C0066Aq v(Context context) {
        C0066Aq c0066Aq = C0066Aq.h;
        if (c0066Aq == null) {
            synchronized (this) {
                c0066Aq = C0066Aq.h;
                if (c0066Aq == null) {
                    c0066Aq = new C0066Aq(context.getApplicationContext());
                    C0066Aq.h = c0066Aq;
                }
            }
        }
        return c0066Aq;
    }

    public C6536pI w(Context context) {
        C6536pI c6536pI = C6536pI.d;
        if (c6536pI == null) {
            synchronized (this) {
                c6536pI = C6536pI.d;
                if (c6536pI == null) {
                    c6536pI = new C6536pI(new File(context.getApplicationContext().getFilesDir(), "code_memory.json"));
                    C6536pI.d = c6536pI;
                }
            }
        }
        return c6536pI;
    }

    public I50 x(Context context) {
        I50 i50 = I50.c;
        if (i50 == null) {
            synchronized (this) {
                i50 = I50.c;
                if (i50 == null) {
                    i50 = new I50(context.getApplicationContext());
                    I50.c = i50;
                }
            }
        }
        return i50;
    }
}
