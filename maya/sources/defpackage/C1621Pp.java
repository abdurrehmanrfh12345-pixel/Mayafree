package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Pp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1621Pp {
    public static final C3841eW2 g = new C3841eW2(20);
    public static volatile C1621Pp h;
    public final Context a;
    public volatile InterfaceC0959Jf0 b;
    public volatile InterfaceC0543Ff0 c;
    public final AS d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final ConcurrentHashMap f = new ConcurrentHashMap();

    public C1621Pp(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ca A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0030, B:13:0x00c6, B:15:0x00ca, B:19:0x00d3), top: B:11:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d3 A[Catch: all -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0030, B:13:0x00c6, B:15:0x00ca, B:19:0x00d3), top: B:11:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, InterfaceC4667hp interfaceC4667hp, boolean z, CS cs) {
        C0998Jp c0998Jp;
        EnumC7579tT enumC7579tT;
        int i;
        boolean z2;
        C0894Ip c0894Ip;
        C1621Pp c1621Pp;
        C1621Pp c1621Pp2;
        String str2;
        C0894Ip c0894Ip2;
        C0894Ip c0894Ip3;
        C0894Ip c0894Ip4;
        Enum g2;
        String str3;
        C5839mV0 c5839mV0;
        EnumC6418op enumC6418op;
        try {
            if (cs instanceof C0998Jp) {
                c0998Jp = (C0998Jp) cs;
                int i2 = c0998Jp.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c0998Jp.W = i2 - Integer.MIN_VALUE;
                    Object obj = c0998Jp.U;
                    enumC7579tT = EnumC7579tT.N;
                    i = c0998Jp.W;
                    z2 = false;
                    if (i != 0) {
                        LX2.c(obj);
                        c0894Ip = (C0894Ip) this.e.get(str);
                        if (c0894Ip == null) {
                            c1621Pp = this;
                            c0894Ip3 = new C0894Ip(c1621Pp, str, interfaceC4667hp);
                            c0998Jp.Q = c1621Pp;
                            c0998Jp.R = str;
                            c0998Jp.S = c0894Ip3;
                            c0998Jp.T = null;
                            c0998Jp.W = 2;
                            g2 = c0894Ip3.g(c0998Jp);
                            if (g2 != enumC7579tT) {
                            }
                        } else if (c0894Ip.i && (interfaceC4667hp instanceof C4165fp) && TX2.b(c0894Ip.l, ((C4165fp) interfaceC4667hp).a)) {
                            c0894Ip.g = SystemClock.elapsedRealtime();
                            if (!z) {
                                return new C3663dp(c0894Ip, false);
                            }
                            c0998Jp.Q = this;
                            c0998Jp.R = str;
                            c0998Jp.S = interfaceC4667hp;
                            c0998Jp.T = c0894Ip;
                            c0998Jp.W = 1;
                            Object i3 = c0894Ip.i(c0998Jp);
                            if (i3 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c1621Pp2 = this;
                            str2 = str;
                            c0894Ip2 = c0894Ip;
                            obj = i3;
                        } else {
                            c1621Pp2 = this;
                            c0894Ip.c();
                            c1621Pp = c1621Pp2;
                            c0894Ip3 = new C0894Ip(c1621Pp, str, interfaceC4667hp);
                            c0998Jp.Q = c1621Pp;
                            c0998Jp.R = str;
                            c0998Jp.S = c0894Ip3;
                            c0998Jp.T = null;
                            c0998Jp.W = 2;
                            g2 = c0894Ip3.g(c0998Jp);
                            if (g2 != enumC7579tT) {
                                return enumC7579tT;
                            }
                            str3 = str;
                            c0894Ip4 = c0894Ip3;
                            obj = g2;
                            enumC6418op = (EnumC6418op) obj;
                            if (enumC6418op == null) {
                            }
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c0894Ip4 = (C0894Ip) c0998Jp.S;
                            str3 = c0998Jp.R;
                            c1621Pp = c0998Jp.Q;
                            try {
                                LX2.c(obj);
                                enumC6418op = (EnumC6418op) obj;
                                if (enumC6418op == null) {
                                    C3413cp c3413cp = new C3413cp(enumC6418op);
                                    c0894Ip4.c();
                                    return c3413cp;
                                }
                                c1621Pp.e.put(str3, c0894Ip4);
                                c0894Ip4.h = KX2.d(c0894Ip4.p.d, null, 0, new C0582Fp(c0894Ip4, null), 3);
                                try {
                                    return new C3663dp(c0894Ip4, true);
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = true;
                                    if (!z2) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (!z2) {
                                }
                                throw th;
                            }
                        }
                        c0894Ip2 = c0998Jp.T;
                        interfaceC4667hp = (InterfaceC4667hp) c0998Jp.S;
                        str2 = c0998Jp.R;
                        c1621Pp2 = c0998Jp.Q;
                        LX2.c(obj);
                    }
                    c5839mV0 = (C5839mV0) obj;
                    if (c5839mV0 == null && c5839mV0.b) {
                        return new C3663dp(c0894Ip2, false);
                    }
                    c0894Ip = c0894Ip2;
                    str = str2;
                    c0894Ip.c();
                    c1621Pp = c1621Pp2;
                    c0894Ip3 = new C0894Ip(c1621Pp, str, interfaceC4667hp);
                    c0998Jp.Q = c1621Pp;
                    c0998Jp.R = str;
                    c0998Jp.S = c0894Ip3;
                    c0998Jp.T = null;
                    c0998Jp.W = 2;
                    g2 = c0894Ip3.g(c0998Jp);
                    if (g2 != enumC7579tT) {
                    }
                }
            }
            c0998Jp.Q = c1621Pp;
            c0998Jp.R = str;
            c0998Jp.S = c0894Ip3;
            c0998Jp.T = null;
            c0998Jp.W = 2;
            g2 = c0894Ip3.g(c0998Jp);
            if (g2 != enumC7579tT) {
            }
        } catch (Throwable th3) {
            th = th3;
            c0894Ip4 = c0894Ip3;
            if (!z2) {
                c0894Ip4.c();
            }
            throw th;
        }
        c0998Jp = new C0998Jp(this, cs);
        Object obj2 = c0998Jp.U;
        enumC7579tT = EnumC7579tT.N;
        i = c0998Jp.W;
        z2 = false;
        if (i != 0) {
        }
        c5839mV0 = (C5839mV0) obj2;
        if (c5839mV0 == null) {
        }
        c0894Ip = c0894Ip2;
        str = str2;
        c0894Ip.c();
        c1621Pp = c1621Pp2;
        c0894Ip3 = new C0894Ip(c1621Pp, str, interfaceC4667hp);
    }

    public final BluetoothAdapter b() {
        Object systemService = this.a.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00af A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002d, B:13:0x00a9, B:15:0x00af, B:19:0x00b9, B:21:0x00bd, B:23:0x00c6, B:24:0x00cc, B:26:0x00e5, B:27:0x00ea, B:31:0x0098), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b9 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002d, B:13:0x00a9, B:15:0x00af, B:19:0x00b9, B:21:0x00bd, B:23:0x00c6, B:24:0x00cc, B:26:0x00e5, B:27:0x00ea, B:31:0x0098), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, InterfaceC4667hp interfaceC4667hp, CS cs) {
        C1102Kp c1102Kp;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C1621Pp c1621Pp;
        String str2;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC4667hp interfaceC4667hp2;
        Object putIfAbsent;
        InterfaceC3914ep interfaceC3914ep;
        Object c6918qp;
        try {
            if (cs instanceof C1102Kp) {
                c1102Kp = (C1102Kp) cs;
                int i2 = c1102Kp.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1102Kp.W = i2 - Integer.MIN_VALUE;
                    obj = c1102Kp.U;
                    enumC7579tT = EnumC7579tT.N;
                    i = c1102Kp.W;
                    EnumC6418op enumC6418op = EnumC6418op.Z;
                    if (i != 0) {
                        LX2.c(obj);
                        C6089nV0 c6089nV0 = C6089nV0.a;
                        String a = C6089nV0.a(str);
                        if (a == null) {
                            return new C6918qp(enumC6418op);
                        }
                        EnumC6418op e = e(false);
                        if (e != null) {
                            return new C6918qp(e);
                        }
                        ConcurrentHashMap concurrentHashMap = this.f;
                        Object obj2 = concurrentHashMap.get(a);
                        if (obj2 == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a, (obj2 = SN2.a()))) != null) {
                            obj2 = putIfAbsent;
                        }
                        InterfaceC3872ee1 interfaceC3872ee12 = (InterfaceC3872ee1) obj2;
                        c1102Kp.Q = this;
                        c1102Kp.R = interfaceC4667hp;
                        c1102Kp.S = a;
                        c1102Kp.T = interfaceC3872ee12;
                        c1102Kp.W = 1;
                        if (((C4625he1) interfaceC3872ee12).d(c1102Kp, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1621Pp = this;
                        str2 = a;
                        interfaceC3872ee1 = interfaceC3872ee12;
                        interfaceC4667hp2 = interfaceC4667hp;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c1102Kp.Q;
                            LX2.c(obj);
                            interfaceC3914ep = (InterfaceC3914ep) obj;
                            if (interfaceC3914ep instanceof C3413cp) {
                                c6918qp = new C6918qp(((C3413cp) interfaceC3914ep).a);
                            } else {
                                if (!(interfaceC3914ep instanceof C3663dp)) {
                                    throw new RuntimeException();
                                }
                                C5839mV0 c5839mV0 = ((C3663dp) interfaceC3914ep).a.j;
                                c6918qp = c5839mV0 == null ? new C6918qp(enumC6418op) : new C7167rp(c5839mV0, ((C3663dp) interfaceC3914ep).a.k, ((C3663dp) interfaceC3914ep).a.l);
                            }
                            ((C4625he1) interfaceC3872ee1).f(null);
                            return c6918qp;
                        }
                        interfaceC3872ee1 = c1102Kp.T;
                        str2 = c1102Kp.S;
                        interfaceC4667hp2 = c1102Kp.R;
                        c1621Pp = (C1621Pp) c1102Kp.Q;
                        LX2.c(obj);
                    }
                    c1102Kp.Q = interfaceC3872ee1;
                    c1102Kp.R = null;
                    c1102Kp.S = null;
                    c1102Kp.T = null;
                    c1102Kp.W = 2;
                    obj = c1621Pp.a(str2, interfaceC4667hp2, true, c1102Kp);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3914ep = (InterfaceC3914ep) obj;
                    if (interfaceC3914ep instanceof C3413cp) {
                    }
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c6918qp;
                }
            }
            if (i != 0) {
            }
            c1102Kp.Q = interfaceC3872ee1;
            c1102Kp.R = null;
            c1102Kp.S = null;
            c1102Kp.T = null;
            c1102Kp.W = 2;
            obj = c1621Pp.a(str2, interfaceC4667hp2, true, c1102Kp);
            if (obj == enumC7579tT) {
            }
            interfaceC3914ep = (InterfaceC3914ep) obj;
            if (interfaceC3914ep instanceof C3413cp) {
            }
            ((C4625he1) interfaceC3872ee1).f(null);
            return c6918qp;
        } catch (Throwable th) {
            ((C4625he1) str).f(null);
            throw th;
        }
        c1102Kp = new C1102Kp(this, cs);
        obj = c1102Kp.U;
        enumC7579tT = EnumC7579tT.N;
        i = c1102Kp.W;
        EnumC6418op enumC6418op2 = EnumC6418op.Z;
    }

    public final boolean d(String str) {
        C0894Ip c0894Ip;
        C6089nV0 c6089nV0 = C6089nV0.a;
        String a = C6089nV0.a(str);
        if (a == null || (c0894Ip = (C0894Ip) this.e.get(a)) == null || !c0894Ip.i) {
            return false;
        }
        if (e(false) == null) {
            return true;
        }
        KX2.d(this.d, null, 0, new C1206Lp(this, null), 3);
        return false;
    }

    public final EnumC6418op e(boolean z) {
        BluetoothAdapter b;
        Context context = this.a;
        boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        EnumC6418op enumC6418op = EnumC6418op.N;
        if (!hasSystemFeature || (b = b()) == null) {
            return enumC6418op;
        }
        int i = 0;
        String[] strArr = z ? Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"} : new String[]{"android.permission.ACCESS_FINE_LOCATION"} : Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_CONNECT"} : new String[0];
        int length = strArr.length;
        while (true) {
            EnumC6418op enumC6418op2 = EnumC6418op.O;
            if (i >= length) {
                try {
                    if (b.isEnabled()) {
                        return null;
                    }
                    return EnumC6418op.P;
                } catch (SecurityException unused) {
                    return enumC6418op2;
                }
            }
            if (RQ2.b(context, strArr[i]) != 0) {
                return enumC6418op2;
            }
            i++;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|(1:(3:9|10|11)(2:29|30))(2:31|(1:33)(5:34|35|(1:37)(1:54)|38|(1:40)(6:41|42|43|45|46|(1:48)(1:49))))|13|14|15|(2:17|18)(1:20)))|56|6|(0)(0)|13|14|15|(0)(0)|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, QG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum f(long j, I i, CS cs) {
        C1309Mp c1309Mp;
        int i2;
        BluetoothLeScanner bluetoothLeScanner;
        C1413Np c1413Np;
        QG1 qg1;
        EnumC6418op enumC6418op = EnumC6418op.O;
        if (cs instanceof C1309Mp) {
            c1309Mp = (C1309Mp) cs;
            int i3 = c1309Mp.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1309Mp.V = i3 - Integer.MIN_VALUE;
                Object obj = c1309Mp.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1309Mp.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    EnumC6418op e = e(true);
                    if (e != null) {
                        return e;
                    }
                    try {
                        BluetoothAdapter b = b();
                        BluetoothLeScanner bluetoothLeScanner2 = b != null ? b.getBluetoothLeScanner() : null;
                        EnumC6418op enumC6418op2 = EnumC6418op.P;
                        if (bluetoothLeScanner2 == null) {
                            return enumC6418op2;
                        }
                        ?? obj2 = new Object();
                        C1413Np c1413Np2 = new C1413Np(obj2, i);
                        try {
                            bluetoothLeScanner2.startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(2).build(), c1413Np2);
                            try {
                                c1309Mp.getClass();
                                c1309Mp.Q = bluetoothLeScanner2;
                                c1309Mp.R = obj2;
                                c1309Mp.S = c1413Np2;
                                c1309Mp.V = 1;
                                if (AbstractC4040fJ2.d(j, c1309Mp) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                bluetoothLeScanner = bluetoothLeScanner2;
                                qg1 = obj2;
                                c1413Np = c1413Np2;
                            } catch (Throwable th) {
                                th = th;
                                bluetoothLeScanner = bluetoothLeScanner2;
                                c1413Np = c1413Np2;
                                bluetoothLeScanner.stopScan(c1413Np);
                                throw th;
                            }
                        } catch (IllegalStateException unused) {
                            return enumC6418op2;
                        }
                    } catch (SecurityException unused2) {
                        return enumC6418op;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1413Np = c1309Mp.S;
                    qg1 = c1309Mp.R;
                    bluetoothLeScanner = c1309Mp.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            bluetoothLeScanner.stopScan(c1413Np);
                        } catch (Throwable unused3) {
                        }
                        throw th;
                    }
                }
                bluetoothLeScanner.stopScan(c1413Np);
                if (qg1.N) {
                    return null;
                }
                return EnumC6418op.Z;
            }
        }
        c1309Mp = new C1309Mp(this, cs);
        Object obj3 = c1309Mp.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1309Mp.V;
        if (i2 != 0) {
        }
        bluetoothLeScanner.stopScan(c1413Np);
        if (qg1.N) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(10:5|6|7|(1:(3:(1:(1:(1:(7:14|15|16|(1:18)(2:23|(1:25)(1:26))|19|20|21)(2:27|28))(4:29|30|31|(4:33|19|20|21)(2:34|(2:36|(1:38)(6:39|16|(0)(0)|19|20|21))(2:40|41))))(6:42|43|44|45|46|(5:56|(0)(0)|19|20|21)(2:52|(1:54)(3:55|31|(0)(0)))))(6:62|63|64|65|66|(3:68|20|21)(2:69|(2:71|(1:73)(8:74|46|(1:48)|56|(0)(0)|19|20|21))(2:75|76)))|60|61)(1:80))(2:88|(2:90|91)(3:(3:95|(2:97|(2:99|(2:103|104))(2:121|(2:123|104)))(2:124|(2:126|104))|(2:106|107)(2:108|(2:110|111)(4:112|(1:116)|117|(1:119)(1:120))))|127|(0)(0)))|81|82|83|(1:85)|66|(0)(0)))|129|6|7|(0)(0)|81|82|83|(0)|66|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0046, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0188, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0189, code lost:
    
        r3 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0215 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:15:0x0041, B:16:0x0208, B:18:0x0215, B:23:0x0220, B:25:0x0224, B:26:0x022d, B:30:0x005a, B:31:0x01dc, B:33:0x01e2, B:34:0x01ed, B:36:0x01f1, B:40:0x020c, B:41:0x0211), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0220 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:15:0x0041, B:16:0x0208, B:18:0x0215, B:23:0x0220, B:25:0x0224, B:26:0x022d, B:30:0x005a, B:31:0x01dc, B:33:0x01e2, B:34:0x01ed, B:36:0x01f1, B:40:0x020c, B:41:0x0211), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01e2 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:15:0x0041, B:16:0x0208, B:18:0x0215, B:23:0x0220, B:25:0x0224, B:26:0x022d, B:30:0x005a, B:31:0x01dc, B:33:0x01e2, B:34:0x01ed, B:36:0x01f1, B:40:0x020c, B:41:0x0211), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ed A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:15:0x0041, B:16:0x0208, B:18:0x0215, B:23:0x0220, B:25:0x0224, B:26:0x022d, B:30:0x005a, B:31:0x01dc, B:33:0x01e2, B:34:0x01ed, B:36:0x01f1, B:40:0x020c, B:41:0x0211), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017d A[Catch: all -> 0x0188, TryCatch #1 {all -> 0x0188, blocks: (B:46:0x01b3, B:48:0x01b7, B:50:0x01bb, B:52:0x01bf, B:66:0x0177, B:68:0x017d, B:69:0x018c, B:71:0x0190, B:75:0x023d, B:76:0x0242, B:83:0x0164), top: B:82:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018c A[Catch: all -> 0x0188, TryCatch #1 {all -> 0x0188, blocks: (B:46:0x01b3, B:48:0x01b7, B:50:0x01bb, B:52:0x01bf, B:66:0x0177, B:68:0x017d, B:69:0x018c, B:71:0x0190, B:75:0x023d, B:76:0x0242, B:83:0x0164), top: B:82:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, String str2, int i, String str3, CS cs) {
        C1517Op c1517Op;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        String a;
        byte[] bArr;
        InterfaceC3872ee1 interfaceC3872ee1;
        C1621Pp c1621Pp;
        byte[] bArr2;
        C4165fp c4165fp;
        Object putIfAbsent;
        int i3;
        byte[] bArr3;
        InterfaceC3914ep interfaceC3914ep;
        byte[] bArr4;
        C3663dp c3663dp;
        C4165fp c4165fp2;
        C0894Ip c0894Ip;
        Object c6918qp;
        C5839mV0 c5839mV0;
        InterfaceC3872ee1 interfaceC3872ee12;
        byte[] bArr5;
        InterfaceC3914ep interfaceC3914ep2;
        C0894Ip c0894Ip2;
        ?? r3 = 1;
        if (cs instanceof C1517Op) {
            c1517Op = (C1517Op) cs;
            int i4 = c1517Op.Z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1517Op.Z = i4 - Integer.MIN_VALUE;
                obj = c1517Op.X;
                enumC7579tT = EnumC7579tT.N;
                i2 = c1517Op.Z;
                EnumC6418op enumC6418op = EnumC6418op.Z;
                if (i2 != 0) {
                    LX2.c(obj);
                    C6089nV0 c6089nV0 = C6089nV0.a;
                    a = C6089nV0.a(str);
                    if (a == null) {
                        return new C6918qp(enumC6418op);
                    }
                    if (1 <= i && i < 9) {
                        String lowerCase = AbstractC1564Pa2.s0(str3).toString().toLowerCase(Locale.ROOT);
                        int hashCode = lowerCase.hashCode();
                        if (hashCode != -868304044) {
                            if (hashCode != 3551) {
                                if (hashCode == 109935 && lowerCase.equals("off")) {
                                    i3 = 0;
                                    bArr = new byte[]{(byte) i, (byte) i3};
                                }
                            } else if (lowerCase.equals("on")) {
                                i3 = 1;
                                bArr = new byte[]{(byte) i, (byte) i3};
                            }
                        } else if (lowerCase.equals("toggle")) {
                            i3 = 2;
                            bArr = new byte[]{(byte) i, (byte) i3};
                        }
                        if (bArr != null) {
                            return new C6918qp(enumC6418op);
                        }
                        C4165fp c4165fp3 = new C4165fp(str2);
                        EnumC6418op e = e(false);
                        if (e != null) {
                            return new C6918qp(e);
                        }
                        ConcurrentHashMap concurrentHashMap = this.f;
                        Object obj2 = concurrentHashMap.get(a);
                        if (obj2 == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a, (obj2 = SN2.a()))) != null) {
                            obj2 = putIfAbsent;
                        }
                        interfaceC3872ee1 = (InterfaceC3872ee1) obj2;
                        c1517Op.Q = this;
                        c1517Op.R = a;
                        c1517Op.S = bArr;
                        c1517Op.T = c4165fp3;
                        c1517Op.U = interfaceC3872ee1;
                        c1517Op.Z = 1;
                        if (((C4625he1) interfaceC3872ee1).d(c1517Op, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1621Pp = this;
                        bArr2 = bArr;
                        c4165fp = c4165fp3;
                    }
                    bArr = null;
                    if (bArr != null) {
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            InterfaceC3872ee1 interfaceC3872ee13 = c1517Op.U;
                            C4165fp c4165fp4 = c1517Op.T;
                            byte[] bArr6 = c1517Op.S;
                            a = (String) c1517Op.R;
                            c1621Pp = (C1621Pp) c1517Op.Q;
                            try {
                                LX2.c(obj);
                                c4165fp = c4165fp4;
                                bArr3 = bArr6;
                                interfaceC3872ee1 = interfaceC3872ee13;
                                interfaceC3914ep = (InterfaceC3914ep) obj;
                                if (interfaceC3914ep instanceof C3413cp) {
                                    c6918qp = new C6918qp(((C3413cp) interfaceC3914ep).a);
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return c6918qp;
                                }
                                if (!(interfaceC3914ep instanceof C3663dp)) {
                                    throw new RuntimeException();
                                }
                                C3663dp c3663dp2 = (C3663dp) interfaceC3914ep;
                                C0894Ip c0894Ip3 = c3663dp2.a;
                                c1517Op.Q = c1621Pp;
                                c1517Op.R = a;
                                c1517Op.S = bArr3;
                                c1517Op.T = c4165fp;
                                c1517Op.U = interfaceC3872ee1;
                                c1517Op.V = c0894Ip3;
                                c1517Op.W = c3663dp2;
                                c1517Op.Z = 3;
                                Object d = c0894Ip3.d(bArr3, c1517Op);
                                if (d == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                bArr4 = bArr3;
                                c3663dp = c3663dp2;
                                obj = d;
                                c4165fp2 = c4165fp;
                                c0894Ip = c0894Ip3;
                                c5839mV0 = (C5839mV0) obj;
                                if (c5839mV0 == null) {
                                }
                                interfaceC3872ee12 = interfaceC3872ee1;
                                if (c5839mV0 != null) {
                                }
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c6918qp;
                            } catch (Throwable th) {
                                th = th;
                                r3 = interfaceC3872ee13;
                            }
                        } else {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    c0894Ip2 = (C0894Ip) c1517Op.R;
                                    interfaceC3872ee12 = (InterfaceC3872ee1) c1517Op.Q;
                                    LX2.c(obj);
                                    c5839mV0 = (C5839mV0) obj;
                                    c0894Ip = c0894Ip2;
                                    if (c5839mV0 != null) {
                                        c0894Ip.c();
                                        c6918qp = new C6918qp(EnumC6418op.Q);
                                    } else if (c5839mV0.b) {
                                        c6918qp = new C7167rp(c5839mV0, c0894Ip.k, c0894Ip.l);
                                    } else {
                                        c0894Ip.c();
                                        c6918qp = new C6918qp(enumC6418op);
                                    }
                                    interfaceC3872ee1 = interfaceC3872ee12;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return c6918qp;
                                }
                                interfaceC3872ee12 = (InterfaceC3872ee1) c1517Op.R;
                                bArr5 = (byte[]) c1517Op.Q;
                                LX2.c(obj);
                                interfaceC3914ep2 = (InterfaceC3914ep) obj;
                                if (!(interfaceC3914ep2 instanceof C3413cp)) {
                                    c6918qp = new C6918qp(((C3413cp) interfaceC3914ep2).a);
                                    interfaceC3872ee1 = interfaceC3872ee12;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return c6918qp;
                                }
                                if (!(interfaceC3914ep2 instanceof C3663dp)) {
                                    throw new RuntimeException();
                                }
                                C0894Ip c0894Ip4 = ((C3663dp) interfaceC3914ep2).a;
                                c1517Op.Q = interfaceC3872ee12;
                                c1517Op.R = c0894Ip4;
                                c1517Op.Z = 5;
                                Object d2 = c0894Ip4.d(bArr5, c1517Op);
                                if (d2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                obj = d2;
                                c0894Ip2 = c0894Ip4;
                                c5839mV0 = (C5839mV0) obj;
                                c0894Ip = c0894Ip2;
                                if (c5839mV0 != null) {
                                }
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c6918qp;
                            }
                            c3663dp = c1517Op.W;
                            c0894Ip = c1517Op.V;
                            InterfaceC3872ee1 interfaceC3872ee14 = c1517Op.U;
                            C4165fp c4165fp5 = c1517Op.T;
                            bArr4 = c1517Op.S;
                            String str4 = (String) c1517Op.R;
                            C1621Pp c1621Pp2 = (C1621Pp) c1517Op.Q;
                            try {
                                LX2.c(obj);
                                a = str4;
                                interfaceC3872ee1 = interfaceC3872ee14;
                                c4165fp2 = c4165fp5;
                                c1621Pp = c1621Pp2;
                                c5839mV0 = (C5839mV0) obj;
                                if (c5839mV0 == null || c3663dp.b || bArr4[1] == 2) {
                                    interfaceC3872ee12 = interfaceC3872ee1;
                                    if (c5839mV0 != null) {
                                    }
                                    interfaceC3872ee1 = interfaceC3872ee12;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return c6918qp;
                                }
                                c0894Ip.c();
                                c1517Op.Q = bArr4;
                                c1517Op.R = interfaceC3872ee1;
                                c1517Op.S = null;
                                c1517Op.T = null;
                                c1517Op.U = null;
                                c1517Op.V = null;
                                c1517Op.W = null;
                                c1517Op.Z = 4;
                                obj = c1621Pp.a(a, c4165fp2, false, c1517Op);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                interfaceC3872ee12 = interfaceC3872ee1;
                                bArr5 = bArr4;
                                interfaceC3914ep2 = (InterfaceC3914ep) obj;
                                if (!(interfaceC3914ep2 instanceof C3413cp)) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r3 = interfaceC3872ee14;
                            }
                        }
                        ((C4625he1) r3).f(null);
                        throw th;
                    }
                    InterfaceC3872ee1 interfaceC3872ee15 = c1517Op.U;
                    c4165fp = c1517Op.T;
                    byte[] bArr7 = c1517Op.S;
                    a = (String) c1517Op.R;
                    c1621Pp = (C1621Pp) c1517Op.Q;
                    LX2.c(obj);
                    bArr2 = bArr7;
                    interfaceC3872ee1 = interfaceC3872ee15;
                }
                bArr3 = bArr2;
                c1517Op.Q = c1621Pp;
                c1517Op.R = a;
                c1517Op.S = bArr3;
                c1517Op.T = c4165fp;
                c1517Op.U = interfaceC3872ee1;
                c1517Op.Z = 2;
                obj = c1621Pp.a(a, c4165fp, false, c1517Op);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC3914ep = (InterfaceC3914ep) obj;
                if (interfaceC3914ep instanceof C3413cp) {
                }
            }
        }
        c1517Op = new C1517Op(this, cs);
        obj = c1517Op.X;
        enumC7579tT = EnumC7579tT.N;
        i2 = c1517Op.Z;
        EnumC6418op enumC6418op2 = EnumC6418op.Z;
        if (i2 != 0) {
        }
        bArr3 = bArr2;
        c1517Op.Q = c1621Pp;
        c1517Op.R = a;
        c1517Op.S = bArr3;
        c1517Op.T = c4165fp;
        c1517Op.U = interfaceC3872ee1;
        c1517Op.Z = 2;
        obj = c1621Pp.a(a, c4165fp, false, c1517Op);
        if (obj == enumC7579tT) {
        }
        interfaceC3914ep = (InterfaceC3914ep) obj;
        if (interfaceC3914ep instanceof C3413cp) {
        }
    }
}
