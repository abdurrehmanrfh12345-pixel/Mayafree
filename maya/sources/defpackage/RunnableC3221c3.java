package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.media.MediaCodec;
import android.media.MediaPlayer;
import android.net.Uri;
import android.provider.ContactsContract;
import android.util.ArrayMap;
import android.util.Size;
import android.view.Surface;
import com.getmaya.android.core.engine.turn.TurnNative;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: c3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3221c3 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ RunnableC3221c3(W30 w30, int i, String str, Throwable th) {
        this.N = 9;
        this.O = w30;
        this.Q = str;
        this.P = th;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [N30, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r14v1, types: [H30] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v31, types: [W30] */
    @Override // java.lang.Runnable
    public final void run() {
        Object rk1;
        Object obj;
        Object rk12;
        String str;
        int i = 2;
        Object obj2 = null;
        r4 = null;
        C0332De1 c0332De1 = null;
        boolean z = true;
        switch (this.N) {
            case 0:
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.O;
                List list = (List) this.P;
                String str2 = (String) this.Q;
                try {
                    C3472d3 c3472d3 = C3722e3.b;
                    if (c3472d3 != null) {
                        long nanoTime = System.nanoTime();
                        try {
                            rk1 = ((C1476Oe2) c3472d3.c).t(str2, list);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (!(rk1 instanceof RK1)) {
                            obj2 = rk1;
                        }
                        long[] jArr = (long[]) obj2;
                        if (jArr != null) {
                            float nativeScore = TurnNative.nativeScore(c3472d3.a, jArr);
                            if (nativeScore >= 0.0f) {
                                interfaceC0959Jf0.j(Float.valueOf(nativeScore), Long.valueOf((System.nanoTime() - nanoTime) / 1000000));
                            }
                        }
                    }
                    return;
                } finally {
                    C3722e3.d.decrementAndGet();
                }
            case 1:
                C4392gj c4392gj = (C4392gj) this.O;
                int C = AbstractC8195vw.C(c4392gj.g);
                if (C == 0) {
                    c4392gj.j = (Executor) this.P;
                    c4392gj.k = (C6527pF2) this.Q;
                    return;
                } else {
                    if (C == 1 || C == 2) {
                        throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
                    }
                    return;
                }
            case 2:
                if (AbstractC0906Is.b.remove((String) this.Q) != null) {
                    AbstractC0906Is.b((Context) this.O, (C0802Hs) this.P, false);
                    return;
                }
                return;
            case 3:
                ((C2673Zs) this.O).g.g((CP) this.P, (ExecutorC3081bU1) ((Executor) this.Q));
                return;
            case 4:
                C5696lw c5696lw = ((C6446ow) this.O).j0;
                HashSet hashSet = (HashSet) c5696lw.b;
                AbstractC3195bx abstractC3195bx = (AbstractC3195bx) this.Q;
                hashSet.add(abstractC3195bx);
                ((ArrayMap) c5696lw.c).put(abstractC3195bx, (Executor) this.P);
                return;
            case 5:
                AbstractC4874ie.a(((C5700lx) this.O).a, (CameraCaptureSession) this.P, (Surface) this.Q);
                return;
            case 6:
                if (((C3087bW) this.O).j) {
                    ((Runnable) this.P).run();
                    return;
                } else {
                    ((Runnable) this.Q).run();
                    return;
                }
            case 7:
                ((Executor) this.O).execute(new RunnableC5342kW((C6041nJ0) ((InterfaceFutureC8790yJ0) this.P), (C2165Uv) this.Q));
                return;
            case 8:
                C2856ab c2856ab = (C2856ab) this.O;
                AbstractC9062zO2 abstractC9062zO2 = (AbstractC9062zO2) this.P;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.Q;
                c2856ab.getClass();
                try {
                    C1159Ld0 c = AbstractC3539dJ2.c(c2856ab.N);
                    if (c == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C1055Kd0 c1055Kd0 = (C1055Kd0) c.a;
                    synchronized (c1055Kd0.Q) {
                        c1055Kd0.S = threadPoolExecutor;
                    }
                    c.a.a(new C5477l30(abstractC9062zO2, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    abstractC9062zO2.d(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 9:
                ((W30) this.O).h(new Exception((String) this.Q, (Throwable) this.P));
                return;
            case 10:
                C5731m40 c5731m40 = (C5731m40) this.O;
                if (c5731m40.C != 8) {
                    ((List) this.P).isEmpty();
                    boolean z2 = c5731m40.f instanceof C5481l40;
                    MediaCodec mediaCodec = c5731m40.e;
                    if (!z2 || c5731m40.z) {
                        mediaCodec.stop();
                    } else {
                        mediaCodec.flush();
                        c5731m40.y = true;
                    }
                }
                Runnable runnable = (Runnable) this.Q;
                if (runnable != null) {
                    runnable.run();
                }
                int i2 = c5731m40.C;
                if (i2 == 7) {
                    c5731m40.f();
                    return;
                }
                if (!c5731m40.y) {
                    c5731m40.h();
                }
                c5731m40.i(1);
                if (i2 == 5 || i2 == 6) {
                    c5731m40.k();
                    if (i2 == 6) {
                        c5731m40.e();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                C4480h40 c4480h40 = (C4480h40) this.O;
                LinkedHashMap linkedHashMap = c4480h40.N;
                InterfaceC3638di1 interfaceC3638di1 = (InterfaceC3638di1) this.P;
                interfaceC3638di1.getClass();
                Executor executor = (Executor) this.Q;
                executor.getClass();
                linkedHashMap.put(interfaceC3638di1, executor);
                executor.execute(new D7(27, interfaceC3638di1, c4480h40.O));
                return;
            case 12:
                Executor executor2 = (Executor) this.P;
                W30 w30 = (W30) this.Q;
                if (((C5231k40) this.O).j.C != 8) {
                    try {
                        Objects.requireNonNull(w30);
                        executor2.execute(new RunnableC4980j40(w30, 1));
                    } catch (RejectedExecutionException unused) {
                        return;
                    }
                }
                return;
            case TYPE_UINT32_VALUE:
                Context context = (Context) this.O;
                GE2 ge2 = (GE2) this.P;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Q;
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    C1402Nm0.d = false;
                    C0332De1 c0332De12 = C1402Nm0.a;
                    if (!C1402Nm0.e && RQ2.b(context, "android.permission.READ_CONTACTS") == 0) {
                        try {
                            ContentResolver contentResolver = context.getContentResolver();
                            Uri uri = ContactsContract.Contacts.CONTENT_URI;
                            C0332De1 c0332De13 = C1402Nm0.a;
                            contentResolver.registerContentObserver(uri, true, new ContentObserver(null));
                            C1402Nm0.e = true;
                        } catch (Throwable unused2) {
                        }
                    }
                    try {
                        obj = C1402Nm0.a(context);
                    } catch (Throwable th3) {
                        obj = new RK1(th3);
                    }
                    ?? r14 = H30.N;
                    boolean z3 = obj instanceof RK1;
                    Object obj3 = obj;
                    if (z3) {
                        obj3 = r14;
                    }
                    List list2 = (List) obj3;
                    if (!list2.isEmpty()) {
                        try {
                            rk12 = (List) KX2.f(F30.N, new C1195Lm0(context, null));
                        } catch (Throwable th4) {
                            rk12 = new RK1(th4);
                        }
                        if (!(rk12 instanceof RK1)) {
                            r14 = rk12;
                        }
                        r14 = (List) r14;
                    }
                    C20 b = AbstractC1164Le1.b(r14, list2, new C2893ak0(ge2, i));
                    if (b != null) {
                        C0332De1 r = C0555Fi0.r((LinkedHashSet) ((Set) b.f));
                        if (r.d > 0) {
                            c0332De1 = r;
                        }
                    }
                    C1402Nm0.a = c0332De1;
                    C1402Nm0.c = ge2;
                    C1402Nm0.b = System.currentTimeMillis();
                    if (b == null) {
                        str = "STT names none contacts=" + (!list2.isEmpty()) + " ms=" + (C1402Nm0.b - currentTimeMillis);
                    } else {
                        str = "STT names phrases=" + b.b + " words=" + b.c + " spellings=" + ((Set) b.f).size() + " common=" + b.d + " people=" + b.e + " contacts=true ms=" + (C1402Nm0.b - currentTimeMillis);
                    }
                    interfaceC0543Ff0.l(str);
                } catch (Throwable th5) {
                    try {
                        interfaceC0543Ff0.l("STT names failed: ".concat(th5.getClass().getSimpleName()));
                    } finally {
                        C1402Nm0.f.set(false);
                    }
                }
                return;
            case TYPE_ENUM_VALUE:
                ((C3680dt0) this.O).I((Executor) this.P, (TU2) this.Q);
                return;
            case 15:
                CountDownLatch countDownLatch = (CountDownLatch) this.O;
                Context context2 = (Context) this.P;
                String str3 = (String) this.Q;
                synchronized (C2586Yw0.i) {
                    C5744m71 c5744m71 = C2586Yw0.a;
                    try {
                        C2586Yw0.d(context2, str3, System.currentTimeMillis(), true);
                    } catch (Throwable unused3) {
                    }
                }
                countDownLatch.countDown();
                return;
            case 16:
                C7371sd1 c7371sd1 = (C7371sd1) ((C4275gF2) this.O).O;
                PJ0 pj0 = (PJ0) this.P;
                if (pj0 != null) {
                    c7371sd1.g(pj0);
                }
                c7371sd1.d((PJ0) this.Q);
                return;
            case TYPE_SINT32_VALUE:
                PC1 pc1 = (PC1) this.O;
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = (InterfaceFutureC8790yJ0) this.P;
                RunnableC7776uF2 runnableC7776uF2 = (RunnableC7776uF2) this.Q;
                pc1.getClass();
                try {
                    z = ((Boolean) interfaceFutureC8790yJ0.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused4) {
                }
                synchronized (pc1.k) {
                    try {
                        SE2 d = AbstractC9086zU2.d(runnableC7776uF2.P);
                        String str4 = d.a;
                        if (pc1.c(str4) == runnableC7776uF2) {
                            pc1.b(str4);
                        }
                        C7363sb1.m().getClass();
                        Iterator it = pc1.j.iterator();
                        while (it.hasNext()) {
                            ((T50) it.next()).d(d, z);
                        }
                    } finally {
                    }
                }
                return;
            case TYPE_SINT64_VALUE:
                ((C0556Fi1) this.O).f((C2300Wc2) this.P, (Map.Entry) this.Q);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                SurfaceHolderCallbackC6123nd2 surfaceHolderCallbackC6123nd2 = ((C6373od2) this.O).f;
                C5373kd2 c5373kd2 = surfaceHolderCallbackC6123nd2.O;
                if (c5373kd2 != null) {
                    Objects.toString(c5373kd2);
                    surfaceHolderCallbackC6123nd2.O.d();
                }
                boolean z4 = surfaceHolderCallbackC6123nd2.T;
                C5373kd2 c5373kd22 = (C5373kd2) this.P;
                if (z4) {
                    surfaceHolderCallbackC6123nd2.T = false;
                    c5373kd22.d();
                    c5373kd22.i.b(null);
                    return;
                }
                surfaceHolderCallbackC6123nd2.O = c5373kd22;
                surfaceHolderCallbackC6123nd2.Q = (C6958qz) this.Q;
                Size size = c5373kd22.b;
                surfaceHolderCallbackC6123nd2.N = size;
                surfaceHolderCallbackC6123nd2.S = false;
                if (surfaceHolderCallbackC6123nd2.a()) {
                    return;
                }
                surfaceHolderCallbackC6123nd2.U.e.getHolder().setFixedSize(size.getWidth(), size.getHeight());
                return;
            case 20:
                MediaPlayer mediaPlayer = (MediaPlayer) this.O;
                if (mediaPlayer != null) {
                    C7940uu2 c7940uu2 = (C7940uu2) this.P;
                    if (c7940uu2.c == mediaPlayer) {
                        ((C8190vu2) this.Q).e(c7940uu2);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                C8190vu2 c8190vu2 = (C8190vu2) this.O;
                if (c8190vu2.g0) {
                    return;
                }
                C7940uu2 c7940uu22 = (C7940uu2) this.P;
                Surface surface = c7940uu22.d;
                if (surface != null) {
                    surface.release();
                }
                Surface surface2 = new Surface((SurfaceTexture) this.Q);
                c7940uu22.d = surface2;
                MediaPlayer mediaPlayer2 = c7940uu22.c;
                if (mediaPlayer2 != null) {
                    try {
                        mediaPlayer2.setSurface(surface2);
                        if (c7940uu22 == c8190vu2.U && !mediaPlayer2.isPlaying()) {
                            mediaPlayer2.start();
                        }
                    } catch (Throwable unused5) {
                    }
                }
                c8190vu2.a();
                return;
            default:
                AbstractC9082zT2.h("Surface update cancellation should only occur on main thread.", AbstractC2811aP2.d());
                ((AtomicBoolean) this.O).set(true);
                C4083fU1 c4083fU1 = (C4083fU1) this.P;
                ArrayList arrayList = c4083fU1.b.e;
                AbstractC3195bx abstractC3195bx2 = (AbstractC3195bx) this.Q;
                arrayList.remove(abstractC3195bx2);
                c4083fU1.f.remove(abstractC3195bx2);
                return;
        }
    }

    public /* synthetic */ RunnableC3221c3(Object obj, Object obj2, Object obj3, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
    }

    public /* synthetic */ RunnableC3221c3(String str, Context context, C0802Hs c0802Hs) {
        this.N = 2;
        this.Q = str;
        this.O = context;
        this.P = c0802Hs;
    }
}
