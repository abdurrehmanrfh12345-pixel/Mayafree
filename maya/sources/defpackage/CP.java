package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.internal.a;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class CP implements N81, InterfaceC6628pf, InterfaceC8413wo, InterfaceC2310Wf0, T81, InterfaceC4283gH2, InterfaceC4139fi1 {
    public static volatile CP Q;
    public static CP S;
    public static volatile CP U;
    public final /* synthetic */ int N;
    public Object O;
    public static final Object P = new Object();
    public static final Object R = new Object();
    public static final C0555Fi0 T = new Object();
    public static final C5435kt0 V = new C5435kt0(20);

    public /* synthetic */ CP(int i, boolean z) {
        this.N = i;
    }

    public static C2966b13 D(Callable callable) {
        C5885mg2 c5885mg2 = new C5885mg2();
        KP2.N.execute(new RunnableC2622Zf0(21, callable, c5885mg2));
        return c5885mg2.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x007f, code lost:
    
        r2 = defpackage.C6909qm2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0089, code lost:
    
        return defpackage.C6909qm2.c("draftToneWarm", new defpackage.C1727Qp1[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r2.equals("firm") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        r2 = defpackage.C6909qm2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return defpackage.C6909qm2.c("draftToneFirm", new defpackage.C1727Qp1[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (r2.equals("apology") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r2.equals("strict") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r2.equals("casual") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r2.equals("complaint") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r2.equals("friendly") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (r2.equals("sorry") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003b, code lost:
    
        r2 = defpackage.C6909qm2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:?, code lost:
    
        return defpackage.C6909qm2.c("draftToneApology", new defpackage.C1727Qp1[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r2.equals("warm") == false) goto L30;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String E(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1423054677:
                break;
            case -1403061077:
                break;
            case -1367558293:
                break;
            case -891986231:
                break;
            case -794153003:
                break;
            case 3143230:
                break;
            case 3641989:
                break;
            case 109624925:
                break;
            default:
                C6909qm2 c6909qm2 = C6909qm2.a;
                return C6909qm2.c("draftToneFormal", new C1727Qp1[0]);
        }
    }

    public static CP u() {
        CP cp;
        synchronized (R) {
            try {
                if (S == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    S = new CP(handlerThread.getLooper());
                }
                cp = S;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cp;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r0.equals("auto") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        r4 = defpackage.C6909qm2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return defpackage.C6909qm2.c("draftLanguageAuto", new defpackage.C1727Qp1[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r0.equals("") == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String y(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int hashCode = lowerCase.hashCode();
        if (hashCode != -1485061620) {
            if (hashCode != 0) {
                if (hashCode != 3005871) {
                    if (hashCode == 99283154 && lowerCase.equals("hindi")) {
                        C6909qm2 c6909qm2 = C6909qm2.a;
                        return C6909qm2.c("draftLanguageHindi", new C1727Qp1[0]);
                    }
                }
            }
        } else if (lowerCase.equals("hinglish")) {
            C6909qm2 c6909qm22 = C6909qm2.a;
            return C6909qm2.c("draftLanguageHinglish", new C1727Qp1[0]);
        }
        C6909qm2 c6909qm23 = C6909qm2.a;
        return C6909qm2.c("draftLanguageOther", new C1727Qp1("language", AbstractC1564Pa2.s0(str).toString()));
    }

    public void A(float f, long j) {
        InterfaceC2489Xy t = ((C4526hF2) this.O).t();
        t.f(C7891ui1.e(j), C7891ui1.f(j));
        t.b(f);
        t.f(-C7891ui1.e(j), -C7891ui1.f(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B(String str, String str2, String str3, CS cs) {
        C3459d00 c3459d00;
        int i;
        String str4;
        int i2;
        MO mo;
        String str5 = str;
        if (cs instanceof C3459d00) {
            c3459d00 = (C3459d00) cs;
            int i3 = c3459d00.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3459d00.T = i3 - Integer.MIN_VALUE;
                Object obj = c3459d00.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3459d00.T;
                if (i != 0) {
                    LX2.c(obj);
                    C9114zb2 c9114zb2 = (C9114zb2) this.O;
                    if (c9114zb2 == null) {
                        return null;
                    }
                    if (!c9114zb2.l()) {
                        File file = W5.a;
                        AbstractC8195vw.v("DRAFT ", str5, " skipped — no sub-agent provider with a key");
                        return null;
                    }
                    c3459d00.Q = str5;
                    c3459d00.T = 1;
                    obj = c9114zb2.o(str2, str3, c3459d00);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = c3459d00.Q;
                    LX2.c(obj);
                }
                str4 = (String) obj;
                if (str4 != null || AbstractC2396Xa2.p(str4)) {
                    File file2 = W5.a;
                    AbstractC8195vw.v("DRAFT ", str5, " FAILED — sub-agent chain returned nothing");
                    return null;
                }
                C6534pH1 c6534pH1 = MO.c;
                String obj2 = AbstractC1564Pa2.s0(str4).toString();
                String str6 = "";
                if (obj2.length() == 0) {
                    mo = new MO("", "");
                } else {
                    int i4 = 0;
                    if (AbstractC2396Xa2.u(obj2, "```", false)) {
                        String obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("```", obj2)).toString();
                        String l0 = AbstractC1564Pa2.l0(obj3, '\n', "");
                        if (l0.length() > 0 && !AbstractC1564Pa2.y(l0, ' ') && l0.length() <= 12) {
                            obj3 = AbstractC1564Pa2.h0(obj3, '\n', "");
                        }
                        obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.o0(obj3, "```")).toString();
                    }
                    ArrayList arrayList = new ArrayList(AbstractC1564Pa2.S(obj2));
                    if ((!arrayList.isEmpty()) && MO.e.e(AbstractC1564Pa2.s0((String) arrayList.get(0)).toString())) {
                        arrayList.remove(0);
                    }
                    Iterator it = arrayList.iterator();
                    String str7 = "";
                    while (true) {
                        i2 = i4;
                        if (!it.hasNext()) {
                            break;
                        }
                        i4++;
                        String obj4 = AbstractC1564Pa2.s0((String) it.next()).toString();
                        if (obj4.length() != 0) {
                            C3577dT0 d = MO.c.d(obj4);
                            if (d == null) {
                                break;
                            }
                            str7 = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) ((C3076bT0) d.a()).get(1)).toString(), '\"', '*')).toString();
                        }
                    }
                    String obj5 = AbstractC1564Pa2.s0(SK.R(SK.F(arrayList, i2), "\n", null, null, null, 62)).toString();
                    C3577dT0 b = C6534pH1.b(MO.d, obj5);
                    if (b != null && b.b().N == 0) {
                        C9204zy0 b2 = b.b();
                        obj5 = AbstractC1564Pa2.s0(AbstractC1564Pa2.Y(b2.N, obj5, b2.O + 1).toString()).toString();
                    }
                    if (obj5.length() != 0 || str7.length() <= 0) {
                        str6 = str7;
                        str7 = obj5;
                    }
                    mo = new MO(AbstractC1564Pa2.p0(160, str6), str7);
                }
                String str8 = mo.b;
                if (!AbstractC2396Xa2.p(str8)) {
                    File file3 = W5.a;
                    String p0 = AbstractC1564Pa2.p0(40, mo.a);
                    int length = str8.length();
                    StringBuilder o = AbstractC8195vw.o("DRAFT ", str5, " ok — subject='", p0, "' body=");
                    o.append(length);
                    o.append(" chars");
                    W5.c(o.toString());
                    return mo;
                }
                File file4 = W5.a;
                W5.c("DRAFT " + str5 + " unparseable (" + str4.length() + " chars)");
                return null;
            }
        }
        c3459d00 = new C3459d00(this, cs);
        Object obj6 = c3459d00.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3459d00.T;
        if (i != 0) {
        }
        str4 = (String) obj6;
        if (str4 != null) {
        }
        File file22 = W5.a;
        AbstractC8195vw.v("DRAFT ", str5, " FAILED — sub-agent chain returned nothing");
        return null;
    }

    public void C(float f, float f2, long j) {
        InterfaceC2489Xy t = ((C4526hF2) this.O).t();
        t.f(C7891ui1.e(j), C7891ui1.f(j));
        t.a(f, f2);
        t.f(-C7891ui1.e(j), -C7891ui1.f(j));
    }

    public void F(float f, float f2) {
        ((C4526hF2) this.O).t().f(f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r6.a > r2.a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void G(I92 i92) {
        M92 m92;
        Object value;
        I92 i922;
        do {
            m92 = (M92) this.O;
            value = m92.getValue();
            i922 = (I92) value;
            if (!(i922 instanceof IE1 ? true : TX2.b(i922, C8424wq2.b))) {
                if (!(i922 instanceof AU)) {
                    if (!(i922 instanceof C2602Za0)) {
                        throw new RuntimeException();
                    }
                }
            }
            i922 = i92;
        } while (!m92.h(value, i922));
    }

    public void H(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof ServiceConnectionC8598xX2)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.O;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public void I(int i, boolean z) {
        ((PK) this.O).M(i, z);
    }

    public void J(int i, C2573Yt c2573Yt) {
        ((PK) this.O).O(i, c2573Yt);
    }

    public void K(int i, double d) {
        PK pk = (PK) this.O;
        pk.getClass();
        pk.S(i, Double.doubleToRawLongBits(d));
    }

    public void L(int i, int i2) {
        ((PK) this.O).U(i, i2);
    }

    public void M(int i, int i2) {
        ((PK) this.O).Q(i, i2);
    }

    public void N(int i, long j) {
        ((PK) this.O).S(i, j);
    }

    public void O(int i, float f) {
        PK pk = (PK) this.O;
        pk.getClass();
        pk.Q(i, Float.floatToRawIntBits(f));
    }

    public void P(int i, Object obj, KO1 ko1) {
        PK pk = (PK) this.O;
        pk.a0(i, 3);
        ko1.a((AbstractC4461h0) obj, pk.b);
        pk.a0(i, 4);
    }

    public void Q(int i, int i2) {
        ((PK) this.O).U(i, i2);
    }

    public void R(int i, long j) {
        ((PK) this.O).d0(i, j);
    }

    public void S(int i, Object obj, KO1 ko1) {
        ((PK) this.O).W(i, (AbstractC4461h0) obj, ko1);
    }

    public void T(int i, int i2) {
        ((PK) this.O).Q(i, i2);
    }

    public void U(int i, long j) {
        ((PK) this.O).S(i, j);
    }

    public void V(int i, int i2) {
        ((PK) this.O).b0(i, (i2 >> 31) ^ (i2 << 1));
    }

    public void W(int i, long j) {
        ((PK) this.O).d0(i, (j >> 63) ^ (j << 1));
    }

    public void X(int i, int i2) {
        ((PK) this.O).b0(i, i2);
    }

    public void Y(int i, long j) {
        ((PK) this.O).d0(i, j);
    }

    public boolean Z(Context context, String str, Intent intent, ServiceConnection serviceConnection, Executor executor) {
        boolean bindService;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((EF2.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof ServiceConnectionC8598xX2)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.O;
            ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
                String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
            }
            if (executor == null) {
                executor = null;
            }
            try {
                bindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, 4225) : context.bindService(intent, 4225, executor, serviceConnection);
                if (!bindService) {
                    return false;
                }
            } finally {
                concurrentHashMap.remove(serviceConnection, serviceConnection);
            }
        } else {
            if (executor == null) {
                executor = null;
            }
            bindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, 4225) : context.bindService(intent, 4225, executor, serviceConnection);
        }
        return bindService;
    }

    @Override // defpackage.InterfaceC4283gH2
    public void a(TotalCaptureResult totalCaptureResult) {
    }

    @Override // defpackage.InterfaceC6628pf
    public void b(int i) {
    }

    @Override // defpackage.InterfaceC8413wo
    public void c(C8313wP c8313wP) {
        boolean z = c8313wP.O == 0;
        a aVar = (a) this.O;
        if (z) {
            aVar.m(null, aVar.w);
            return;
        }
        C9126ze2 c9126ze2 = aVar.o;
        if (c9126ze2 != null) {
            ((InterfaceC0455Ej0) c9126ze2.O).b(c8313wP);
        }
    }

    @Override // defpackage.T81
    public void d(P81 p81, U81 u81) {
        ((RB) this.O).T.removeCallbacksAndMessages(p81);
    }

    @Override // defpackage.InterfaceC2310Wf0
    public /* bridge */ /* synthetic */ void e(Object obj) {
        switch (this.N) {
            case 16:
                return;
            default:
                return;
        }
    }

    @Override // defpackage.InterfaceC4283gH2
    public float f() {
        Float f = (Float) ((C7199rx) this.O).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f != null && f.floatValue() >= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // defpackage.T81
    public void g(P81 p81, U81 u81) {
        RB rb = (RB) this.O;
        rb.T.removeCallbacksAndMessages(null);
        ArrayList arrayList = rb.V;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (p81 == ((QB) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        rb.T.postAtTime(new PB(this, i2 < arrayList.size() ? (QB) arrayList.get(i2) : null, u81, p81), p81, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.N81
    public void h(MenuItem menuItem) {
        InterfaceC8721y2 interfaceC8721y2 = ((ActionMenuView) this.O).p0;
        if (interfaceC8721y2 != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((C9126ze2) interfaceC8721y2).O).w0.O).iterator();
            if (it.hasNext()) {
                AbstractC8232w42.l(it.next());
                throw null;
            }
        }
    }

    @Override // defpackage.InterfaceC4283gH2
    public void i(C2273Vw c2273Vw) {
    }

    @Override // defpackage.InterfaceC6628pf
    public void j(int i) {
    }

    @Override // defpackage.N81
    public void k(P81 p81) {
        N81 n81 = ((ActionMenuView) this.O).k0;
        if (n81 != null) {
            n81.k(p81);
        }
    }

    @Override // defpackage.InterfaceC4283gH2
    public float l() {
        return 1.0f;
    }

    @Override // defpackage.InterfaceC4283gH2
    public void m() {
    }

    @Override // defpackage.InterfaceC4139fi1
    public void n(Object obj) {
        if (((InterfaceC9036zI0) obj) != null) {
            YX yx = (YX) this.O;
            if (yx.S) {
                yx.j();
                throw null;
            }
        }
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        switch (this.N) {
            case 16:
                synchronized (((C7707tz) this.O).a) {
                    try {
                        ((C8626xe2) ((C7707tz) this.O).e.O).p();
                        int C = AbstractC8195vw.C(((C7707tz) this.O).l);
                        if ((C == 3 || C == 5 || C == 6) && !(th instanceof CancellationException)) {
                            C7707tz c7707tz = (C7707tz) this.O;
                            int i = c7707tz.l;
                            c7707tz.b();
                        }
                    } finally {
                    }
                }
                return;
            default:
                boolean z = th instanceof MediaCodec.CodecException;
                C4804iM1 c4804iM1 = (C4804iM1) this.O;
                if (!z) {
                    ((C5731m40) c4804iM1.O).b(0, th.getMessage(), th);
                    return;
                }
                C5731m40 c5731m40 = (C5731m40) c4804iM1.O;
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
                c5731m40.getClass();
                c5731m40.b(1, codecException.getMessage(), codecException);
                return;
        }
    }

    public void p(float f, float f2, float f3, float f4, int i) {
        ((C4526hF2) this.O).t().e(f, f2, f3, f4, i);
    }

    public boolean q() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.O;
        return sharedPreferences.getBoolean("user_enabled", true) && sharedPreferences.getBoolean("server_enabled", true);
    }

    public ByteBuffer r() {
        return ((Image.Plane) this.O).getBuffer();
    }

    public I92 s() {
        return (I92) ((M92) this.O).getValue();
    }

    public J92 t() {
        C4976j30 a = C4976j30.a();
        if (a.b() == 1) {
            return new C5697lw0(true);
        }
        C3419cq1 g = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
        a.h(new JV(g, this));
        return g;
    }

    public int v() {
        return ((Image.Plane) this.O).getPixelStride();
    }

    public int w() {
        return ((Image.Plane) this.O).getRowStride();
    }

    public void x(float f, float f2, float f3, float f4) {
        C4526hF2 c4526hF2 = (C4526hF2) this.O;
        InterfaceC2489Xy t = c4526hF2.t();
        long a = KZ2.a(C5716m02.d(c4526hF2.C()) - (f3 + f), C5716m02.b(c4526hF2.C()) - (f4 + f2));
        if (C5716m02.d(a) < 0.0f || C5716m02.b(a) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        c4526hF2.U(a);
        t.f(f, f2);
    }

    public Object z(String str, String str2, String str3, String str4, String str5, CS cs) {
        String c;
        String str6 = str4.equals("long") ? "draftMessageLong" : "draftMessageShort";
        C6909qm2 c6909qm2 = C6909qm2.a;
        String E = E(str3);
        if (E == null) {
            return null;
        }
        C1727Qp1 c1727Qp1 = new C1727Qp1("tone", E);
        String c2 = C6909qm2.c(str6, new C1727Qp1[0]);
        if (c2 == null) {
            return null;
        }
        C1727Qp1 c1727Qp12 = new C1727Qp1("length", c2);
        String y = y(str5);
        if (y == null || (c = C6909qm2.c("draftMessageSystem", c1727Qp1, c1727Qp12, new C1727Qp1("language", y))) == null) {
            return null;
        }
        String h = AbstractC1668Qa2.h(c);
        if (AbstractC2396Xa2.p(str)) {
            str = "unknown";
        }
        return B("message", h, "Recipient: " + ((Object) str) + "\nWhat the message must say: " + str2, cs);
    }

    public /* synthetic */ CP(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    public CP(int i) {
        this.N = i;
        switch (i) {
            case 3:
                C3809eO2 c3809eO2 = C3809eO2.c;
                C1121Kt2 c1121Kt2 = new C1121Kt2(new HN2[]{C3841eW2.i0, V});
                Charset charset = XM2.a;
                this.O = c1121Kt2;
                return;
            case 10:
                this.O = new AtomicInteger(0);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.O = MlKitComponentDiscoveryService.class;
                return;
            case 21:
                this.O = AbstractC8066vP2.b(C8424wq2.b);
                return;
            default:
                this.O = new ConcurrentHashMap();
                return;
        }
    }

    public CP(Looper looper) {
        this.N = 1;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.O = handler;
    }

    public CP(Context context) {
        this.N = 2;
        this.O = context.getSharedPreferences("maya_ops", 0);
    }

    public CP(boolean z) {
        this.N = 9;
        this.O = new AtomicBoolean(z);
    }

    public CP(C6522pE1 c6522pE1) {
        this.N = 5;
        X4 x4 = (X4) c6522pE1.b(X4.class);
        if (x4 == null) {
            this.O = null;
        } else {
            this.O = x4.a;
        }
    }

    public CP(PK pk) {
        this.N = 18;
        AbstractC1866Ry0.a(pk, "output");
        this.O = pk;
        pk.b = this;
    }

    public CP(CameraDevice cameraDevice, Handler handler) {
        this.N = 14;
        if (Build.VERSION.SDK_INT >= 28) {
            cameraDevice.getClass();
            this.O = new M0(cameraDevice, null);
        } else {
            this.O = new M0(cameraDevice, new C0198Bx(handler));
        }
    }

    public CP(TextView textView) {
        this.N = 27;
        AbstractC9082zT2.g(textView, "textView cannot be null");
        this.O = new C8476x30(textView);
    }

    public CP(EditText editText) {
        this.N = 26;
        AbstractC9082zT2.g(editText, "editText cannot be null");
        this.O = new C4275gF2(editText);
    }
}
