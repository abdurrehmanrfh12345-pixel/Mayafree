package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Fj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0559Fj0 implements Handler.Callback {
    public static final Status o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status p = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object q = new Object();
    public static C0559Fj0 r;
    public long a;
    public boolean b;
    public C0133Bg2 c;
    public UH2 d;
    public final Context e;
    public final C0143Bj0 f;
    public final C4275gF2 g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;
    public final C5890mi k;
    public final C5890mi l;
    public final ZH2 m;
    public volatile boolean n;

    /* JADX WARN: Type inference failed for: r2v5, types: [ZH2, android.os.Handler] */
    public C0559Fj0(Context context, Looper looper) {
        C0143Bj0 c0143Bj0 = C0143Bj0.d;
        this.a = 10000L;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = new C5890mi(0);
        this.l = new C5890mi(0);
        this.n = true;
        this.e = context;
        ?? handler = new Handler(looper, this);
        Looper.getMainLooper();
        this.m = handler;
        this.f = c0143Bj0;
        this.g = new C4275gF2(20);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC8292wJ2.e == null) {
            AbstractC8292wJ2.e = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (AbstractC8292wJ2.e.booleanValue()) {
            this.n = false;
        }
        handler.sendMessage(handler.obtainMessage(6));
    }

    public static Status c(C6374oe c6374oe, C8313wP c8313wP) {
        return new Status(17, AbstractC3830eU.k("API: ", (String) c6374oe.b.P, " is not available on this device. Connection failed with: ", String.valueOf(c8313wP)), c8313wP.P, c8313wP);
    }

    public static C0559Fj0 f(Context context) {
        C0559Fj0 c0559Fj0;
        HandlerThread handlerThread;
        synchronized (q) {
            if (r == null) {
                synchronized (YY2.h) {
                    try {
                        handlerThread = YY2.j;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            YY2.j = handlerThread2;
                            handlerThread2.start();
                            handlerThread = YY2.j;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C0143Bj0.c;
                r = new C0559Fj0(applicationContext, looper);
            }
            c0559Fj0 = r;
        }
        return c0559Fj0;
    }

    public final boolean a() {
        if (this.b) {
            return false;
        }
        C5053jM1 c5053jM1 = (C5053jM1) C4804iM1.y().O;
        if (c5053jM1 != null && !c5053jM1.O) {
            return false;
        }
        int i = ((SparseIntArray) this.g.O).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(C8313wP c8313wP, int i) {
        boolean z;
        PendingIntent activity;
        Boolean bool;
        C0143Bj0 c0143Bj0 = this.f;
        Context context = this.e;
        c0143Bj0.getClass();
        synchronized (AbstractC7204ry0.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = AbstractC7204ry0.a;
            if (context2 != null && (bool = AbstractC7204ry0.b) != null && context2 == applicationContext) {
                z = bool.booleanValue();
            }
            AbstractC7204ry0.b = null;
            boolean isInstantApp = applicationContext.getPackageManager().isInstantApp();
            AbstractC7204ry0.b = Boolean.valueOf(isInstantApp);
            AbstractC7204ry0.a = applicationContext;
            z = isInstantApp;
        }
        if (z) {
            return false;
        }
        int i2 = c8313wP.O;
        if (i2 == 0 || (activity = c8313wP.P) == null) {
            Intent b = c0143Bj0.b(i2, context, null);
            activity = b != null ? PendingIntent.getActivity(context, 0, b, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i3 = c8313wP.O;
        int i4 = GoogleApiActivity.O;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        c0143Bj0.g(context, i3, PendingIntent.getActivity(context, 0, intent, VH2.a | 134217728));
        return true;
    }

    public final C7284sH2 d(AbstractC0039Aj0 abstractC0039Aj0) {
        ConcurrentHashMap concurrentHashMap = this.j;
        C6374oe c6374oe = abstractC0039Aj0.e;
        C7284sH2 c7284sH2 = (C7284sH2) concurrentHashMap.get(c6374oe);
        if (c7284sH2 == null) {
            c7284sH2 = new C7284sH2(this, abstractC0039Aj0);
            concurrentHashMap.put(c6374oe, c7284sH2);
        }
        if (c7284sH2.b.l()) {
            this.l.add(c6374oe);
        }
        c7284sH2.n();
        return c7284sH2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(C5885mg2 c5885mg2, int i, AbstractC0039Aj0 abstractC0039Aj0) {
        C1219Ls1 c1219Ls1;
        if (i == 0) {
            return;
        }
        C6374oe c6374oe = abstractC0039Aj0.e;
        if (a()) {
            C5053jM1 c5053jM1 = (C5053jM1) C4804iM1.y().O;
            boolean z = true;
            if (c5053jM1 != null) {
                if (c5053jM1.O) {
                    C7284sH2 c7284sH2 = (C7284sH2) this.j.get(c6374oe);
                    if (c7284sH2 != null) {
                        InterfaceC1469Od interfaceC1469Od = c7284sH2.b;
                        if (interfaceC1469Od instanceof a) {
                            a aVar = (a) interfaceC1469Od;
                            if (aVar.u != null && !aVar.f()) {
                                BP g = C1219Ls1.g(c7284sH2, aVar, i);
                                if (g != null) {
                                    c7284sH2.l++;
                                    z = g.P;
                                }
                            }
                        }
                    }
                    z = c5053jM1.P;
                }
            }
            c1219Ls1 = new C1219Ls1(this, i, c6374oe, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            if (c1219Ls1 == null) {
                C2966b13 c2966b13 = c5885mg2.a;
                ZH2 zh2 = this.m;
                zh2.getClass();
                U50 u50 = new U50(zh2, 1);
                c2966b13.getClass();
                c2966b13.b.y(new IP2(u50, c1219Ls1));
                c2966b13.l();
                return;
            }
            return;
        }
        c1219Ls1 = null;
        if (c1219Ls1 == null) {
        }
    }

    public final void g(C8313wP c8313wP, int i) {
        if (b(c8313wP, i)) {
            return;
        }
        ZH2 zh2 = this.m;
        zh2.sendMessage(zh2.obtainMessage(5, i, 0, c8313wP));
    }

    /* JADX WARN: Type inference failed for: r1v52, types: [Aj0, UH2] */
    /* JADX WARN: Type inference failed for: r1v65, types: [Aj0, UH2] */
    /* JADX WARN: Type inference failed for: r2v22, types: [Aj0, UH2] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C7284sH2 c7284sH2;
        C3605da0[] b;
        switch (message.what) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.m.removeMessages(12);
                for (C6374oe c6374oe : this.j.keySet()) {
                    ZH2 zh2 = this.m;
                    zh2.sendMessageDelayed(zh2.obtainMessage(12, c6374oe), this.a);
                }
                return true;
            case 2:
                AbstractC8232w42.l(message.obj);
                throw null;
            case 3:
                for (C7284sH2 c7284sH22 : this.j.values()) {
                    AbstractC8082vT2.h(c7284sH22.m.m);
                    c7284sH22.k = null;
                    c7284sH22.n();
                }
                return true;
            case 4:
            case 8:
            case TYPE_UINT32_VALUE:
                BH2 bh2 = (BH2) message.obj;
                C7284sH2 c7284sH23 = (C7284sH2) this.j.get(bh2.c.e);
                if (c7284sH23 == null) {
                    c7284sH23 = d(bh2.c);
                }
                if (!c7284sH23.b.l() || this.i.get() == bh2.b) {
                    c7284sH23.o(bh2.a);
                } else {
                    bh2.a.c(o);
                    c7284sH23.r();
                }
                return true;
            case 5:
                int i = message.arg1;
                C8313wP c8313wP = (C8313wP) message.obj;
                Iterator it = this.j.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        c7284sH2 = (C7284sH2) it.next();
                        if (c7284sH2.g == i) {
                        }
                    } else {
                        c7284sH2 = null;
                    }
                }
                if (c7284sH2 != null) {
                    int i2 = c8313wP.O;
                    if (i2 == 13) {
                        this.f.getClass();
                        int i3 = AbstractC0663Gj0.c;
                        c7284sH2.f(new Status(17, AbstractC3830eU.k("Error resolution was canceled by the user, original error message: ", C8313wP.a(i2), ": ", c8313wP.Q), null, null));
                    } else {
                        c7284sH2.f(c(c7284sH2.c, c8313wP));
                    }
                } else {
                    new Exception();
                }
                return true;
            case 6:
                if (this.e.getApplicationContext() instanceof Application) {
                    Application application = (Application) this.e.getApplicationContext();
                    ComponentCallbacks2C0158Bn componentCallbacks2C0158Bn = ComponentCallbacks2C0158Bn.R;
                    synchronized (componentCallbacks2C0158Bn) {
                        try {
                            if (!componentCallbacks2C0158Bn.Q) {
                                application.registerActivityLifecycleCallbacks(componentCallbacks2C0158Bn);
                                application.registerComponentCallbacks(componentCallbacks2C0158Bn);
                                componentCallbacks2C0158Bn.Q = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C7034rH2 c7034rH2 = new C7034rH2(this);
                    synchronized (componentCallbacks2C0158Bn) {
                        componentCallbacks2C0158Bn.P.add(c7034rH2);
                    }
                    AtomicBoolean atomicBoolean = componentCallbacks2C0158Bn.O;
                    boolean z = atomicBoolean.get();
                    AtomicBoolean atomicBoolean2 = componentCallbacks2C0158Bn.N;
                    if (!z) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean2.set(true);
                        }
                    }
                    if (!atomicBoolean2.get()) {
                        this.a = 300000L;
                    }
                }
                return true;
            case 7:
                d((AbstractC0039Aj0) message.obj);
                return true;
            case 9:
                if (this.j.containsKey(message.obj)) {
                    C7284sH2 c7284sH24 = (C7284sH2) this.j.get(message.obj);
                    AbstractC8082vT2.h(c7284sH24.m.m);
                    if (c7284sH24.i) {
                        c7284sH24.n();
                    }
                }
                return true;
            case 10:
                C5890mi c5890mi = this.l;
                c5890mi.getClass();
                C4388gi c4388gi = new C4388gi(c5890mi);
                while (c4388gi.hasNext()) {
                    C7284sH2 c7284sH25 = (C7284sH2) this.j.remove((C6374oe) c4388gi.next());
                    if (c7284sH25 != null) {
                        c7284sH25.r();
                    }
                }
                this.l.clear();
                return true;
            case 11:
                if (this.j.containsKey(message.obj)) {
                    C7284sH2 c7284sH26 = (C7284sH2) this.j.get(message.obj);
                    C0559Fj0 c0559Fj0 = c7284sH26.m;
                    AbstractC8082vT2.h(c0559Fj0.m);
                    boolean z2 = c7284sH26.i;
                    if (z2) {
                        if (z2) {
                            C0559Fj0 c0559Fj02 = c7284sH26.m;
                            ZH2 zh22 = c0559Fj02.m;
                            C6374oe c6374oe2 = c7284sH26.c;
                            zh22.removeMessages(11, c6374oe2);
                            c0559Fj02.m.removeMessages(9, c6374oe2);
                            c7284sH26.i = false;
                        }
                        c7284sH26.f(c0559Fj0.f.c(c0559Fj0.e, C0247Cj0.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        c7284sH26.b.d("Timing out connection while resuming.");
                    }
                }
                return true;
            case 12:
                if (this.j.containsKey(message.obj)) {
                    C7284sH2 c7284sH27 = (C7284sH2) this.j.get(message.obj);
                    AbstractC8082vT2.h(c7284sH27.m.m);
                    InterfaceC1469Od interfaceC1469Od = c7284sH27.b;
                    if (interfaceC1469Od.a() && c7284sH27.f.isEmpty()) {
                        C6510pB1 c6510pB1 = c7284sH27.d;
                        if (((Map) c6510pB1.O).isEmpty() && ((Map) c6510pB1.P).isEmpty()) {
                            interfaceC1469Od.d("Timing out service connection.");
                        } else {
                            c7284sH27.k();
                        }
                    }
                }
                return true;
            case TYPE_ENUM_VALUE:
                AbstractC8232w42.l(message.obj);
                throw null;
            case 15:
                C7534tH2 c7534tH2 = (C7534tH2) message.obj;
                if (this.j.containsKey(c7534tH2.a)) {
                    C7284sH2 c7284sH28 = (C7284sH2) this.j.get(c7534tH2.a);
                    if (c7284sH28.j.contains(c7534tH2) && !c7284sH28.i) {
                        if (c7284sH28.b.a()) {
                            c7284sH28.h();
                        } else {
                            c7284sH28.n();
                        }
                    }
                }
                return true;
            case 16:
                C7534tH2 c7534tH22 = (C7534tH2) message.obj;
                if (this.j.containsKey(c7534tH22.a)) {
                    C7284sH2 c7284sH29 = (C7284sH2) this.j.get(c7534tH22.a);
                    if (c7284sH29.j.remove(c7534tH22)) {
                        C0559Fj0 c0559Fj03 = c7284sH29.m;
                        c0559Fj03.m.removeMessages(15, c7534tH22);
                        c0559Fj03.m.removeMessages(16, c7534tH22);
                        C3605da0 c3605da0 = c7534tH22.b;
                        LinkedList<AbstractC9034zH2> linkedList = c7284sH29.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (AbstractC9034zH2 abstractC9034zH2 : linkedList) {
                            if ((abstractC9034zH2 instanceof AbstractC9034zH2) && (b = abstractC9034zH2.b(c7284sH29)) != null) {
                                int length = b.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= length) {
                                        break;
                                    }
                                    if (!AbstractC8312wO2.a(b[i4], c3605da0)) {
                                        i4++;
                                    } else if (i4 >= 0) {
                                        arrayList.add(abstractC9034zH2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            AbstractC9034zH2 abstractC9034zH22 = (AbstractC9034zH2) arrayList.get(i5);
                            linkedList.remove(abstractC9034zH22);
                            abstractC9034zH22.d(new C0177Br2(c3605da0));
                        }
                    }
                }
                return true;
            case TYPE_SINT32_VALUE:
                C0133Bg2 c0133Bg2 = this.c;
                if (c0133Bg2 != null) {
                    if (c0133Bg2.N > 0 || a()) {
                        if (this.d == null) {
                            this.d = new AbstractC0039Aj0(this.e, UH2.i, C0237Cg2.c, C9144zj0.b);
                        }
                        this.d.d(c0133Bg2);
                    }
                    this.c = null;
                }
                return true;
            case TYPE_SINT64_VALUE:
                AH2 ah2 = (AH2) message.obj;
                if (ah2.c == 0) {
                    C0133Bg2 c0133Bg22 = new C0133Bg2(ah2.b, Arrays.asList(ah2.a));
                    if (this.d == null) {
                        this.d = new AbstractC0039Aj0(this.e, UH2.i, C0237Cg2.c, C9144zj0.b);
                    }
                    this.d.d(c0133Bg22);
                } else {
                    C0133Bg2 c0133Bg23 = this.c;
                    if (c0133Bg23 != null) {
                        List list = c0133Bg23.O;
                        if (c0133Bg23.N != ah2.b || (list != null && list.size() >= ah2.d)) {
                            this.m.removeMessages(17);
                            C0133Bg2 c0133Bg24 = this.c;
                            if (c0133Bg24 != null) {
                                if (c0133Bg24.N > 0 || a()) {
                                    if (this.d == null) {
                                        this.d = new AbstractC0039Aj0(this.e, UH2.i, C0237Cg2.c, C9144zj0.b);
                                    }
                                    this.d.d(c0133Bg24);
                                }
                                this.c = null;
                            }
                        } else {
                            C0133Bg2 c0133Bg25 = this.c;
                            K91 k91 = ah2.a;
                            if (c0133Bg25.O == null) {
                                c0133Bg25.O = new ArrayList();
                            }
                            c0133Bg25.O.add(k91);
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(ah2.a);
                        this.c = new C0133Bg2(ah2.b, arrayList2);
                        ZH2 zh23 = this.m;
                        zh23.sendMessageDelayed(zh23.obtainMessage(17), ah2.c);
                    }
                }
                return true;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.b = false;
                return true;
            default:
                return false;
        }
    }
}
