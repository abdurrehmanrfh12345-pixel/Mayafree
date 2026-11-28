package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.work.Worker;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;

/* renamed from: ca, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC3353ca implements Runnable {
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ RunnableC3353ca(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    private final void b() {
        AbstractC5385kg2 c;
        long j;
        while (true) {
            C6885qg2 c6885qg2 = (C6885qg2) this.O;
            synchronized (c6885qg2) {
                c = c6885qg2.c();
            }
            if (c == null) {
                return;
            }
            C6635pg2 c6635pg2 = c.c;
            C6885qg2 c6885qg22 = (C6885qg2) this.O;
            boolean isLoggable = C6885qg2.i.isLoggable(Level.FINE);
            if (isLoggable) {
                c6635pg2.a.a.getClass();
                j = System.nanoTime();
                AbstractC7792uJ2.a(c, c6635pg2, "starting");
            } else {
                j = -1;
            }
            try {
                C6885qg2.a(c6885qg22, c);
                if (isLoggable) {
                    c6635pg2.a.a.getClass();
                    AbstractC7792uJ2.a(c, c6635pg2, "finished run in ".concat(AbstractC7792uJ2.b(System.nanoTime() - j)));
                }
            } finally {
            }
        }
    }

    public C6836qU1 a() {
        C0519Ez0 c0519Ez0 = (C0519Ez0) this.O;
        C6836qU1 c6836qU1 = new C6836qU1();
        Cursor n = c0519Ez0.a.n(new R50("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", 1), null);
        while (n.moveToNext()) {
            try {
                c6836qU1.add(Integer.valueOf(n.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(n, th);
                    throw th2;
                }
            }
        }
        PZ2.s(n, null);
        C6836qU1 a = AbstractC7835uU1.a(c6836qU1);
        if (!a.N.isEmpty()) {
            if (((C0519Ez0) this.O).g == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            C0747He0 c0747He0 = ((C0519Ez0) this.O).g;
            if (c0747He0 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            c0747He0.d();
        }
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r4.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c() {
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (((ExecutorC3081bU1) this.O).N) {
                    if (!z) {
                        ExecutorC3081bU1 executorC3081bU1 = (ExecutorC3081bU1) this.O;
                        if (executorC3081bU1.Q != 4) {
                            executorC3081bU1.R++;
                            executorC3081bU1.Q = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((ExecutorC3081bU1) this.O).N.poll();
                    if (runnable == null) {
                        ((ExecutorC3081bU1) this.O).Q = 1;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                    return;
                }
                return;
            } finally {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        Object obj;
        C7971v2 c7971v2;
        int i = 9;
        switch (this.N) {
            case 0:
                C4105fa c4105fa = (C4105fa) this.O;
                c4105fa.removeCallbacks(this);
                MotionEvent motionEvent = c4105fa.a1;
                if (motionEvent != null) {
                    boolean z = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i2 = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    C4105fa c4105fa2 = (C4105fa) this.O;
                    c4105fa2.E(motionEvent, i2, c4105fa2.b1, false);
                    return;
                }
                return;
            case 1:
                ViewOnTouchListenerC8290wJ0 viewOnTouchListenerC8290wJ0 = (ViewOnTouchListenerC8290wJ0) this.O;
                if (viewOnTouchListenerC8290wJ0.b0) {
                    boolean z2 = viewOnTouchListenerC8290wJ0.Z;
                    C0666Gk c0666Gk = viewOnTouchListenerC8290wJ0.N;
                    if (z2) {
                        viewOnTouchListenerC8290wJ0.Z = false;
                        c0666Gk.getClass();
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c0666Gk.e = currentAnimationTimeMillis;
                        c0666Gk.g = -1L;
                        c0666Gk.f = currentAnimationTimeMillis;
                        c0666Gk.h = 0.5f;
                    }
                    if ((c0666Gk.g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0666Gk.g + c0666Gk.i) || !viewOnTouchListenerC8290wJ0.e()) {
                        viewOnTouchListenerC8290wJ0.b0 = false;
                        return;
                    }
                    boolean z3 = viewOnTouchListenerC8290wJ0.a0;
                    View view = viewOnTouchListenerC8290wJ0.P;
                    if (z3) {
                        viewOnTouchListenerC8290wJ0.a0 = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        view.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (c0666Gk.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = c0666Gk.a(currentAnimationTimeMillis2);
                    long j = currentAnimationTimeMillis2 - c0666Gk.f;
                    c0666Gk.f = currentAnimationTimeMillis2;
                    viewOnTouchListenerC8290wJ0.d0.scrollListBy((int) (((float) j) * ((a * 4.0f) + ((-4.0f) * a * a)) * c0666Gk.d));
                    Field field = AbstractC3941ev2.a;
                    view.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                YX yx = (YX) this.O;
                XX xx = yx.R;
                yx.getClass();
                xx.onDismiss(null);
                return;
            case 3:
                AbstractC8968z10 abstractC8968z10 = (AbstractC8968z10) this.O;
                abstractC8968z10.b0 = null;
                abstractC8968z10.drawableStateChanged();
                return;
            case 4:
                ((C4526hF2) this.O).s();
                throw null;
            case 5:
                ((InterfaceFutureC8790yJ0) this.O).cancel(true);
                return;
            case 6:
                C4526hF2 c4526hF2 = (C4526hF2) this.O;
                if (((RunnableScheduledFutureC3402cm0) c4526hF2.Q).N.getAndSet(null) != null) {
                    ((Handler) c4526hF2.O).removeCallbacks((RunnableScheduledFutureC3402cm0) c4526hF2.Q);
                    return;
                }
                return;
            case 7:
                ReentrantReadWriteLock.ReadLock readLock = ((C0519Ez0) this.O).a.h.readLock();
                readLock.lock();
                try {
                    try {
                    } finally {
                        readLock.unlock();
                        ((C0519Ez0) this.O).getClass();
                    }
                } catch (SQLiteException unused) {
                    set = M30.N;
                } catch (IllegalStateException unused2) {
                    set = M30.N;
                }
                if (((C0519Ez0) this.O).a() && ((C0519Ez0) this.O).e.compareAndSet(true, false) && !((C0519Ez0) this.O).a.h().l0().z()) {
                    C0019Ae0 l0 = ((C0519Ez0) this.O).a.h().l0();
                    l0.d();
                    try {
                        set = a();
                        l0.P();
                        if (!set.isEmpty()) {
                            C0519Ez0 c0519Ez0 = (C0519Ez0) this.O;
                            synchronized (c0519Ez0.i) {
                                Iterator it = c0519Ez0.i.iterator();
                                while (true) {
                                    TM1 tm1 = (TM1) it;
                                    if (tm1.hasNext()) {
                                        ((AbstractC0415Dz0) ((Map.Entry) tm1.next()).getValue()).a(set);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } finally {
                        l0.m();
                    }
                }
                return;
            case 8:
                C6041nJ0 c6041nJ0 = (C6041nJ0) this.O;
                c6041nJ0.O = null;
                c6041nJ0.N = null;
                return;
            case 9:
                synchronized (((OJ0) this.O).a) {
                    obj = ((OJ0) this.O).f;
                    ((OJ0) this.O).f = OJ0.k;
                }
                ((OJ0) this.O).h(obj);
                return;
            case 10:
                C0996Jo1 c0996Jo1 = (C0996Jo1) this.O;
                if (c0996Jo1.n) {
                    float a2 = c0996Jo1.i.a(c0996Jo1.k == EnumC5732m41.Q ? c0996Jo1.m : 0.0f);
                    float f = a2 >= 0.02f ? a2 : 0.0f;
                    C8190vu2 c8190vu2 = c0996Jo1.c;
                    c8190vu2.setVoiceLevel(f);
                    C7655tm c7655tm = (C7655tm) MayaForegroundService.l6.N.getValue();
                    RG rg = c0996Jo1.f;
                    if (c7655tm != null) {
                        long j2 = c0996Jo1.g;
                        long j3 = c7655tm.a;
                        if (j3 != j2) {
                            c0996Jo1.g = j3;
                            rg.a(c7655tm.b, c7655tm.c, c7655tm.d);
                        }
                    }
                    EnumC7155rm e = rg.e(c0996Jo1.h.a(c0996Jo1.k, c0996Jo1.m), c0996Jo1.l, SystemClock.uptimeMillis());
                    if (e != null) {
                        ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
                        File c = AbstractC0570Fm.c(c0996Jo1.a, c0996Jo1.b, e);
                        if (c != null) {
                            c8190vu2.h(e, c);
                        }
                    }
                    c0996Jo1.j.postDelayed(this, 40L);
                    return;
                }
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((ExecutorC3081bU1) this.O).N) {
                        ((ExecutorC3081bU1) this.O).Q = 1;
                        throw e2;
                    }
                }
            case 12:
                b();
                return;
            case TYPE_UINT32_VALUE:
                ActionMenuView actionMenuView = ((Toolbar) this.O).N;
                if (actionMenuView == null || (c7971v2 = actionMenuView.i0) == null) {
                    return;
                }
                c7971v2.k();
                return;
            case TYPE_ENUM_VALUE:
                TE2 te2 = (TE2) this.O;
                ((IM1) te2.d).m(new C9126ze2(te2, i));
                return;
            case 15:
                Worker worker = (Worker) this.O;
                try {
                    worker.R.j(worker.f());
                    return;
                } catch (Throwable th) {
                    worker.R.k(th);
                    return;
                }
            case 16:
                RunnableC7776uF2 runnableC7776uF2 = (RunnableC7776uF2) this.O;
                try {
                    try {
                        CJ0 cj0 = (CJ0) runnableC7776uF2.c0.get();
                        if (cj0 == null) {
                            C7363sb1 m = C7363sb1.m();
                            int i3 = RunnableC7776uF2.e0;
                            String str = runnableC7776uF2.P.c;
                            m.getClass();
                        } else {
                            C7363sb1 m2 = C7363sb1.m();
                            int i4 = RunnableC7776uF2.e0;
                            String str2 = runnableC7776uF2.P.c;
                            cj0.toString();
                            m2.getClass();
                            runnableC7776uF2.S = cj0;
                        }
                    } catch (InterruptedException | ExecutionException unused3) {
                        C7363sb1 m3 = C7363sb1.m();
                        int i5 = RunnableC7776uF2.e0;
                        m3.getClass();
                    } catch (CancellationException unused4) {
                        C7363sb1 m4 = C7363sb1.m();
                        int i6 = RunnableC7776uF2.e0;
                        m4.getClass();
                    }
                    runnableC7776uF2.b();
                    return;
                } catch (Throwable th2) {
                    runnableC7776uF2.b();
                    throw th2;
                }
            case TYPE_SINT32_VALUE:
                ((C7284sH2) this.O).i();
                return;
            case TYPE_SINT64_VALUE:
                InterfaceC1469Od interfaceC1469Od = ((C7284sH2) ((C9126ze2) this.O).O).b;
                interfaceC1469Od.d(interfaceC1469Od.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((DH2) this.O).h.d(new C8313wP(4));
                return;
            case 20:
                throw null;
            default:
                synchronized (((IP2) this.O).P) {
                    try {
                        InterfaceC5896mj1 interfaceC5896mj1 = (InterfaceC5896mj1) ((IP2) this.O).Q;
                        if (interfaceC5896mj1 != null) {
                            interfaceC5896mj1.d();
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    public RunnableC3353ca(AbstractDialogInterfaceOnCancelListenerC6535pH2 abstractDialogInterfaceOnCancelListenerC6535pH2, C8155vm c8155vm) {
        this.N = 20;
        this.O = c8155vm;
    }

    public RunnableC3353ca(RunnableC7776uF2 runnableC7776uF2, String str) {
        this.N = 16;
        this.O = runnableC7776uF2;
    }
}
