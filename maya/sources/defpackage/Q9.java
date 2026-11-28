package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class Q9 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ Q9() {
        this.N = 24;
        this.O = C2002Tg0.a;
    }

    private final void a() {
        C1055Kd0 c1055Kd0 = (C1055Kd0) this.O;
        synchronized (c1055Kd0.Q) {
            try {
                if (c1055Kd0.U == null) {
                    return;
                }
                try {
                    C3871ee0 d = c1055Kd0.d();
                    int i = d.e;
                    if (i == 2) {
                        synchronized (c1055Kd0.Q) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        int i2 = AbstractC1928Sn2.a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        C3841eW2 c3841eW2 = c1055Kd0.P;
                        Context context = c1055Kd0.N;
                        c3841eW2.getClass();
                        Typeface f = AbstractC1624Pp2.a.f(context, new C3871ee0[]{d}, 0);
                        MappedByteBuffer l = AbstractC7070rQ2.l(c1055Kd0.N, d.a);
                        if (l == null || f == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            C1476Oe2 c1476Oe2 = new C1476Oe2(f, AbstractC2787aJ2.d(l));
                            Trace.endSection();
                            Trace.endSection();
                            synchronized (c1055Kd0.Q) {
                                try {
                                    AbstractC9062zO2 abstractC9062zO2 = c1055Kd0.U;
                                    if (abstractC9062zO2 != null) {
                                        abstractC9062zO2.e(c1476Oe2);
                                    }
                                } finally {
                                }
                            }
                            c1055Kd0.b();
                        } finally {
                            int i3 = AbstractC1928Sn2.a;
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (c1055Kd0.Q) {
                        try {
                            AbstractC9062zO2 abstractC9062zO22 = c1055Kd0.U;
                            if (abstractC9062zO22 != null) {
                                abstractC9062zO22.d(th2);
                            }
                            c1055Kd0.b();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        long[] jArr;
        int i;
        long[] jArr2;
        C6622pd1 c6622pd1;
        int[] iArr;
        int i2;
        C6622pd1 c6622pd12;
        int[] iArr2;
        C7831uT1 c7831uT1;
        C9119zd c9119zd;
        char c = 7;
        switch (this.N) {
            case 0:
                C4105fa c4105fa = (C4105fa) this.O;
                c4105fa.g1 = false;
                MotionEvent motionEvent = c4105fa.a1;
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
                }
                c4105fa.D(motionEvent);
                return;
            case 1:
                C7357sa c7357sa = (C7357sa) this.O;
                Trace.beginSection("measureAndLayout");
                try {
                    c7357sa.d.p(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        c7357sa.i();
                        Trace.endSection();
                        c7357sa.J = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case 2:
                ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa = (ViewOnAttachStateChangeListenerC0522Fa) this.O;
                if (viewOnAttachStateChangeListenerC0522Fa.c()) {
                    C4105fa c4105fa2 = viewOnAttachStateChangeListenerC0522Fa.N;
                    c4105fa2.p(true);
                    viewOnAttachStateChangeListenerC0522Fa.g(c4105fa2.getSemanticsOwner().a(), viewOnAttachStateChangeListenerC0522Fa.b0);
                    viewOnAttachStateChangeListenerC0522Fa.e(c4105fa2.getSemanticsOwner().a(), viewOnAttachStateChangeListenerC0522Fa.b0);
                    C6622pd1 b = viewOnAttachStateChangeListenerC0522Fa.b();
                    int[] iArr3 = b.b;
                    long[] jArr3 = b.a;
                    int length = jArr3.length - 2;
                    C6622pd1 c6622pd13 = viewOnAttachStateChangeListenerC0522Fa.a0;
                    long j = 255;
                    int i3 = 8;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j2 = jArr3[i4];
                            if ((((~j2) << c) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i5 = 8 - ((~(i4 - length)) >>> 31);
                                int i6 = 0;
                                while (i6 < i5) {
                                    if ((j2 & j) < 128) {
                                        int i7 = iArr3[(i4 << 3) + i6];
                                        C7831uT1 c7831uT12 = (C7831uT1) c6622pd13.f(i7);
                                        C8081vT1 c8081vT1 = (C8081vT1) b.f(i7);
                                        C7581tT1 c7581tT1 = c8081vT1 != null ? c8081vT1.a : null;
                                        if (c7581tT1 == null) {
                                            EX2.f("no value for specified key");
                                            throw null;
                                        }
                                        int i8 = c7581tT1.g;
                                        C6332oT1 c6332oT1 = c7581tT1.d;
                                        if (c7831uT12 == null) {
                                            Iterator it = c6332oT1.iterator();
                                            while (it.hasNext()) {
                                                Iterator it2 = it;
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                C6622pd1 c6622pd14 = b;
                                                AT1 at1 = C8581xT1.u;
                                                if (TX2.b(key, at1)) {
                                                    Object obj = c6332oT1.N.get(at1);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    viewOnAttachStateChangeListenerC0522Fa.f(i8, String.valueOf(list != null ? (C9119zd) SK.M(list) : null));
                                                }
                                                b = c6622pd14;
                                                it = it2;
                                            }
                                            c6622pd12 = b;
                                        } else {
                                            c6622pd12 = b;
                                            Iterator it3 = c6332oT1.iterator();
                                            while (it3.hasNext()) {
                                                Iterator it4 = it3;
                                                AT1 at12 = (AT1) ((Map.Entry) it3.next()).getKey();
                                                int[] iArr4 = iArr3;
                                                AT1 at13 = C8581xT1.u;
                                                if (TX2.b(at12, at13)) {
                                                    List list2 = (List) AbstractC2851aZ2.b(c7831uT12.a, at13);
                                                    if (list2 != null) {
                                                        c9119zd = (C9119zd) SK.M(list2);
                                                        c7831uT1 = c7831uT12;
                                                    } else {
                                                        c7831uT1 = c7831uT12;
                                                        c9119zd = null;
                                                    }
                                                    Object obj2 = c6332oT1.N.get(at13);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list3 = (List) obj2;
                                                    C9119zd c9119zd2 = list3 != null ? (C9119zd) SK.M(list3) : null;
                                                    if (!TX2.b(c9119zd, c9119zd2)) {
                                                        viewOnAttachStateChangeListenerC0522Fa.f(i8, String.valueOf(c9119zd2));
                                                    }
                                                    iArr3 = iArr4;
                                                    it3 = it4;
                                                    c7831uT12 = c7831uT1;
                                                } else {
                                                    iArr3 = iArr4;
                                                    it3 = it4;
                                                }
                                            }
                                        }
                                        iArr2 = iArr3;
                                        i3 = 8;
                                    } else {
                                        c6622pd12 = b;
                                        iArr2 = iArr3;
                                    }
                                    j2 >>= i3;
                                    i6++;
                                    b = c6622pd12;
                                    iArr3 = iArr2;
                                    j = 255;
                                }
                                c6622pd1 = b;
                                iArr = iArr3;
                                i2 = 1;
                                if (i5 != i3) {
                                }
                            } else {
                                c6622pd1 = b;
                                iArr = iArr3;
                                i2 = 1;
                            }
                            if (i4 != length) {
                                i4 += i2;
                                b = c6622pd1;
                                iArr3 = iArr;
                                c = 7;
                                i3 = 8;
                                j = 255;
                            }
                        }
                    }
                    c6622pd13.a();
                    C6622pd1 b2 = viewOnAttachStateChangeListenerC0522Fa.b();
                    int[] iArr5 = b2.b;
                    Object[] objArr = b2.c;
                    long[] jArr4 = b2.a;
                    int length2 = jArr4.length - 2;
                    if (length2 >= 0) {
                        int i9 = 0;
                        while (true) {
                            long j3 = jArr4[i9];
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                int i11 = 0;
                                while (i11 < i10) {
                                    if ((j3 & 255) < 128) {
                                        int i12 = (i9 << 3) + i11;
                                        int i13 = iArr5[i12];
                                        C7581tT1 c7581tT12 = ((C8081vT1) objArr[i12]).a;
                                        jArr2 = jArr4;
                                        c6622pd13.i(i13, new C7831uT1(c7581tT12, viewOnAttachStateChangeListenerC0522Fa.b()));
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    j3 >>= 8;
                                    i11++;
                                    jArr4 = jArr2;
                                }
                                jArr = jArr4;
                                i = 1;
                                if (i10 != 8) {
                                }
                            } else {
                                jArr = jArr4;
                                i = 1;
                            }
                            if (i9 != length2) {
                                i9 += i;
                                jArr4 = jArr;
                            }
                        }
                    }
                    viewOnAttachStateChangeListenerC0522Fa.b0 = new C7831uT1(c4105fa2.getSemanticsOwner().a(), viewOnAttachStateChangeListenerC0522Fa.b());
                    viewOnAttachStateChangeListenerC0522Fa.c0 = false;
                    return;
                }
                return;
            case 3:
                C4392gj c4392gj = (C4392gj) this.O;
                if (AbstractC8195vw.C(c4392gj.g) != 1) {
                    return;
                }
                c4392gj.g = 1;
                c4392gj.d();
                return;
            case 4:
                ((C6527pF2) this.O).getClass();
                return;
            case 5:
                ((AbstractC3195bx) this.O).a();
                return;
            case 6:
                ((InterfaceC4334gU1) this.O).a();
                return;
            case 7:
                RunnableC8445ww runnableC8445ww = (RunnableC8445ww) this.O;
                if (runnableC8445ww.O) {
                    return;
                }
                AbstractC9082zT2.h(null, ((C8695xw) runnableC8445ww.Q).f.m0 == 7);
                if (((C8695xw) runnableC8445ww.Q).c()) {
                    ((C8695xw) runnableC8445ww.Q).f.G(true);
                    return;
                } else {
                    ((C8695xw) runnableC8445ww.Q).f.H(true);
                    return;
                }
            case 8:
                ((InterfaceC1337Mw) this.O).c();
                return;
            case 9:
                AbstractC5624le.a(((C4201fy) this.O).b);
                return;
            case 10:
                C7945uw c7945uw = (C7945uw) ((InterfaceC6954qy) this.O);
                if (c7945uw.c.m0 == 2) {
                    c7945uw.c.H(false);
                    return;
                }
                return;
            case 11:
                C4804iM1 c4804iM1 = (C4804iM1) this.O;
                if (((C8945yw) c4804iM1.O).m0 == 4) {
                    ((C8945yw) c4804iM1.O).y();
                    return;
                }
                return;
            case 12:
                for (C8626xe2 c8626xe2 : (LinkedHashSet) this.O) {
                    c8626xe2.getClass();
                    c8626xe2.c(c8626xe2);
                }
                return;
            case TYPE_UINT32_VALUE:
                ViewTreeObserverOnDrawListenerC3047bM viewTreeObserverOnDrawListenerC3047bM = (ViewTreeObserverOnDrawListenerC3047bM) this.O;
                Runnable runnable = viewTreeObserverOnDrawListenerC3047bM.O;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC3047bM.O = null;
                    return;
                }
                return;
            case TYPE_ENUM_VALUE:
                try {
                    AbstractActivityC3798eM.g((AbstractActivityC3798eM) this.O);
                    return;
                } catch (IllegalStateException e) {
                    if (!TX2.b(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!TX2.b(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            case 15:
                AbstractDialogC4300gM.c((AbstractDialogC4300gM) this.O);
                return;
            case 16:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.O;
                if (constraintTrackingWorker.U.N instanceof Q) {
                    return;
                }
                Object obj3 = constraintTrackingWorker.O.b.a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                String str = obj3 instanceof String ? (String) obj3 : null;
                C7363sb1.m();
                if (str == null || str.length() == 0) {
                    int i14 = GQ.a;
                    constraintTrackingWorker.U.j(new C9040zJ0());
                    return;
                }
                C7526tF2 c7526tF2 = constraintTrackingWorker.O.e;
                Context context = constraintTrackingWorker.N;
                WorkerParameters workerParameters = constraintTrackingWorker.R;
                c7526tF2.getClass();
                DJ0 a = C7526tF2.a(context, str, workerParameters);
                constraintTrackingWorker.V = a;
                if (a == null) {
                    int i15 = GQ.a;
                    constraintTrackingWorker.U.j(new C9040zJ0());
                    return;
                }
                C3022bF2 l = C3022bF2.l(constraintTrackingWorker.N);
                C5777mF2 o = l.k.u().o(constraintTrackingWorker.O.a.toString());
                if (o == null) {
                    C8085vU1 c8085vU1 = constraintTrackingWorker.U;
                    int i16 = GQ.a;
                    c8085vU1.j(new C9040zJ0());
                    return;
                }
                C9126ze2 c9126ze2 = new C9126ze2(l.r);
                constraintTrackingWorker.U.a(new Q9(KE2.a(c9126ze2, o, l.l.b, constraintTrackingWorker), 17), new ExecutorC5600lY(1));
                if (!c9126ze2.n(o)) {
                    int i17 = GQ.a;
                    constraintTrackingWorker.U.j(new Object());
                    return;
                }
                int i18 = GQ.a;
                try {
                    C8085vU1 d = constraintTrackingWorker.V.d();
                    d.a(new D7(20, constraintTrackingWorker, d), constraintTrackingWorker.O.c);
                    return;
                } catch (Throwable unused) {
                    int i19 = GQ.a;
                    synchronized (constraintTrackingWorker.S) {
                        try {
                            if (constraintTrackingWorker.T) {
                                constraintTrackingWorker.U.j(new Object());
                                return;
                            } else {
                                constraintTrackingWorker.U.j(new C9040zJ0());
                                return;
                            }
                        } finally {
                        }
                    }
                }
            case TYPE_SINT32_VALUE:
                ((InterfaceC1974Sz0) this.O).g(null);
                return;
            case TYPE_SINT64_VALUE:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.O;
                if (coroutineWorker.S.N instanceof Q) {
                    coroutineWorker.R.g(null);
                    return;
                }
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((C2165Uv) this.O).c(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                return;
            case 20:
                ((C3619dd2) this.O).close();
                return;
            case 21:
                C3087bW c3087bW = (C3087bW) this.O;
                c3087bW.j = true;
                c3087bW.a();
                return;
            case 22:
                ((InterfaceFutureC8790yJ0) this.O).cancel(true);
                return;
            case 23:
                a();
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C2002Tg0 c2002Tg0 = (C2002Tg0) this.O;
                C2002Tg0.c.set(false);
                if (!C2002Tg0.f) {
                    Context context2 = MayaApplication.N;
                    Context context3 = MayaApplication.N;
                    if (context3 == null) {
                        return;
                    } else {
                        c2002Tg0.a(context3);
                    }
                }
                File file = C2002Tg0.e;
                if (file != null) {
                    try {
                        JSONObject j4 = C1898Sg0.d.j(System.currentTimeMillis());
                        JSONObject optJSONObject = j4.optJSONObject("rows");
                        boolean z = (optJSONObject != null ? optJSONObject.length() : 0) == 0;
                        if (C2002Tg0.g && z) {
                            return;
                        } else {
                            AbstractC4084fU2.j(file, j4.toString());
                        }
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            case 25:
                C2570Ys0 c2570Ys0 = (C2570Ys0) this.O;
                synchronized (c2570Ys0.h0) {
                    try {
                        c2570Ys0.j0 = null;
                        InterfaceC7188ru0 interfaceC7188ru0 = c2570Ys0.i0;
                        if (interfaceC7188ru0 != null) {
                            c2570Ys0.i0 = null;
                            c2570Ys0.f(interfaceC7188ru0);
                        }
                    } finally {
                    }
                }
                return;
            case 26:
                C7785uI c7785uI = ((MayaForegroundService) this.O).a0;
                if (c7785uI != null) {
                    C6040nJ c6040nJ = (C6040nJ) c7785uI.Q;
                    if (c6040nJ != null) {
                        try {
                            ((WindowManager) c7785uI.P).removeView(c6040nJ);
                        } catch (Exception unused3) {
                        }
                    }
                    c7785uI.Q = null;
                    c7785uI.R = null;
                    c7785uI.N = false;
                    return;
                }
                return;
            case 27:
                break;
            case 28:
                ((C1279Mh1) this.O).b();
                return;
            default:
                EnumC2555Yo1 enumC2555Yo1 = EnumC2555Yo1.TIMEOUT;
                C2566Yr0 c2566Yr0 = OwnerFingerprintActivity.O;
                ((OwnerFingerprintActivity) this.O).a(enumC2555Yo1);
                return;
        }
        while (true) {
            C1363Nc1 c1363Nc1 = (C1363Nc1) this.O;
            if (!c1363Nc1.C.get()) {
                return;
            }
            try {
                byte[] bArr = (byte[]) c1363Nc1.B.take();
                try {
                    C1060Ke1 c1060Ke1 = c1363Nc1.z;
                    if (c1060Ke1 != null) {
                        c1060Ke1.a(bArr.length, bArr);
                    }
                    C1460Oa2 c1460Oa2 = c1363Nc1.A;
                    if (c1460Oa2 != null) {
                        c1460Oa2.c(bArr.length, bArr);
                    }
                } catch (Throwable unused4) {
                }
            } catch (InterruptedException unused5) {
                return;
            }
        }
    }

    public /* synthetic */ Q9(InterfaceC4334gU1 interfaceC4334gU1, C4836iU1 c4836iU1) {
        this.N = 6;
        this.O = interfaceC4334gU1;
    }

    public /* synthetic */ Q9(C6527pF2 c6527pF2, boolean z) {
        this.N = 4;
        this.O = c6527pF2;
    }

    public /* synthetic */ Q9(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }
}
