package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.getmaya.android.ui.facelock.FaceLockActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class D7 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;

    public /* synthetic */ D7(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object rk1;
        Object rk12;
        boolean z;
        int i = 2;
        int i2 = 1;
        switch (this.N) {
            case 0:
                ((AtomicBoolean) this.O).set(true);
                ((TE1) this.P).d();
                return;
            case 1:
                C0314Da.a((ViewOnAttachStateChangeListenerC0522Fa) this.O, (LongSparseArray) this.P);
                return;
            case 2:
                C4862ib c4862ib = (C4862ib) this.O;
                c4862ib.getClass();
                ((InterfaceC7438su0) this.P).c(c4862ib);
                return;
            case 3:
                Context context = (Context) this.O;
                String str = (String) this.P;
                Set set = AbstractC7746u80.a;
                String packageName = context.getPackageName();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - AbstractC7381sg.f > 600000) {
                    AbstractC7381sg.e = HP2.h(context);
                    AbstractC7381sg.f = elapsedRealtime;
                }
                if (AbstractC7746u80.a(str, packageName, AbstractC7381sg.e)) {
                    return;
                }
                try {
                    PackageManager packageManager = context.getPackageManager();
                    rk1 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = str;
                }
                String str2 = (String) rk1;
                W5.c("FACELOCK app lock shown");
                try {
                    context.startActivity(new Intent(context, (Class<?>) FaceLockActivity.class).addFlags(276889600).putExtra("pkg", str).putExtra("label", str2));
                    rk12 = C0589Fq2.a;
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Throwable a = SK1.a(rk12);
                if (a != null) {
                    File file = W5.a;
                    W5.c("FACELOCK app lock launch failed ".concat(a.getClass().getSimpleName()));
                    return;
                }
                return;
            case 4:
                C6527pF2 c6527pF2 = (C6527pF2) this.O;
                c6527pF2.getClass();
                Throwable th3 = (Throwable) this.P;
                if (th3 instanceof C4643hj) {
                    ((PQ) c6527pF2.O).a(th3);
                    return;
                }
                return;
            case 5:
                C4392gj c4392gj = (C4392gj) this.O;
                int C = AbstractC8195vw.C(c4392gj.g);
                if (C != 0 && C != 1) {
                    if (C == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                C4480h40 c4480h40 = c4392gj.l;
                C4480h40 c4480h402 = (C4480h40) this.P;
                if (c4480h40 != c4480h402) {
                    c4392gj.b(c4480h402);
                    return;
                }
                return;
            case 6:
                C2165Uv c2165Uv = (C2165Uv) this.P;
                C4392gj c4392gj2 = (C4392gj) this.O;
                c4392gj2.getClass();
                C2673Zs c2673Zs = c4392gj2.d;
                try {
                    int C2 = AbstractC8195vw.C(c4392gj2.g);
                    if (C2 == 0 || C2 == 1) {
                        c4392gj2.b(null);
                        c4392gj2.e.e();
                        c2673Zs.e();
                        if (c4392gj2.i) {
                            c4392gj2.i = false;
                            c2673Zs.f();
                        }
                        c4392gj2.g = 3;
                    }
                    c2165Uv.b(null);
                    return;
                } catch (Throwable th4) {
                    c2165Uv.c(th4);
                    return;
                }
            case 7:
                ((EF1) ((C6527pF2) this.P).P).X = ((C4392gj) this.O).t;
                return;
            case 8:
                C0082Au c0082Au = (C0082Au) this.O;
                EnumC6938qu enumC6938qu = (EnumC6938qu) this.P;
                if (c0082Au.h) {
                    return;
                }
                c0082Au.h = true;
                enumC6938qu.toString();
                c0082Au.h();
                InterfaceC0543Ff0 interfaceC0543Ff0 = c0082Au.k;
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(enumC6938qu);
                }
                c0082Au.k = null;
                return;
            case 9:
                C5696lw c5696lw = ((C6446ow) this.O).j0;
                HashSet hashSet = (HashSet) c5696lw.b;
                AbstractC3195bx abstractC3195bx = (AbstractC3195bx) this.P;
                hashSet.remove(abstractC3195bx);
                ((ArrayMap) c5696lw.c).remove(abstractC3195bx);
                return;
            case 10:
                final C6446ow c6446ow = (C6446ow) this.O;
                final long q = c6446ow.q();
                OJ2.h(true, AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: jw
                    @Override // defpackage.InterfaceC2269Vv
                    public final Object p(final C2165Uv c2165Uv2) {
                        C6446ow c6446ow2 = C6446ow.this;
                        c6446ow2.getClass();
                        final long j = q;
                        c6446ow2.a(new InterfaceC6196nw() { // from class: kw
                            @Override // defpackage.InterfaceC6196nw
                            public final boolean a(TotalCaptureResult totalCaptureResult) {
                                if (!C6446ow.j(totalCaptureResult, j)) {
                                    return false;
                                }
                                c2165Uv2.b(null);
                                return true;
                            }
                        });
                        return "waitForSessionUpdateId:" + j;
                    }
                }), (C2165Uv) this.P, AbstractC7102rY2.k());
                return;
            case 11:
                ((AbstractC3195bx) this.O).b((InterfaceC4197fx) this.P);
                return;
            case 12:
                ((AbstractC3195bx) this.O).c((q13) this.P);
                return;
            case TYPE_UINT32_VALUE:
                C5946mw c5946mw = (C5946mw) this.O;
                c5946mw.getClass();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = (HashSet) c5946mw.b;
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    InterfaceC6196nw interfaceC6196nw = (InterfaceC6196nw) it.next();
                    if (interfaceC6196nw.a((TotalCaptureResult) this.P)) {
                        hashSet2.add(interfaceC6196nw);
                    }
                }
                if (hashSet2.isEmpty()) {
                    return;
                }
                hashSet3.removeAll(hashSet2);
                return;
            case TYPE_ENUM_VALUE:
                C8945yw c8945yw = (C8945yw) this.O;
                C6484p5 c6484p5 = c8945yw.d0;
                C2165Uv c2165Uv2 = (C2165Uv) this.P;
                if (c6484p5 == null) {
                    c2165Uv2.b(Boolean.FALSE);
                    return;
                } else {
                    c2165Uv2.b(Boolean.valueOf(c8945yw.N.d(C8945yw.t(c6484p5))));
                    return;
                }
            case 15:
                ((Surface) this.O).release();
                ((SurfaceTexture) this.P).release();
                return;
            case 16:
                C8945yw c8945yw2 = (C8945yw) this.O;
                c8945yw2.getClass();
                c8945yw2.toString();
                LinkedHashMap linkedHashMap = c8945yw2.N.a;
                String str3 = (String) this.P;
                if (linkedHashMap.containsKey(str3)) {
                    C6183ns2 c6183ns2 = (C6183ns2) linkedHashMap.get(str3);
                    c6183ns2.d = false;
                    if (!c6183ns2.c) {
                        linkedHashMap.remove(str3);
                    }
                }
                c8945yw2.I();
                return;
            case TYPE_SINT32_VALUE:
                int i3 = AbstractActivityC3798eM.g0;
                AbstractActivityC3798eM abstractActivityC3798eM = (AbstractActivityC3798eM) this.O;
                abstractActivityC3798eM.getClass();
                abstractActivityC3798eM.N.a(new C2916aq(i2, (C3642dj1) this.P, abstractActivityC3798eM));
                return;
            case TYPE_SINT64_VALUE:
                InterfaceC3638di1 interfaceC3638di1 = (InterfaceC3638di1) this.P;
                C8567xQ c8567xQ = (C8567xQ) this.O;
                c8567xQ.getClass();
                try {
                    interfaceC3638di1.b(c8567xQ.N.O);
                    return;
                } catch (InterruptedException | ExecutionException e) {
                    interfaceC3638di1.a(e);
                    return;
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Iterator it2 = ((List) this.O).iterator();
                while (it2.hasNext()) {
                    ((C9067zQ) it2.next()).a(((EQ) this.P).e);
                }
                return;
            case 20:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.O;
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = (InterfaceFutureC8790yJ0) this.P;
                synchronized (constraintTrackingWorker.S) {
                    try {
                        if (constraintTrackingWorker.T) {
                            C8085vU1 c8085vU1 = constraintTrackingWorker.U;
                            int i4 = GQ.a;
                            c8085vU1.j(new Object());
                        } else {
                            constraintTrackingWorker.U.l(interfaceFutureC8790yJ0);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return;
            case 21:
                C3087bW c3087bW = (C3087bW) this.O;
                C3619dd2 c3619dd2 = (C3619dd2) this.P;
                ScheduledExecutorServiceC3653dm0 scheduledExecutorServiceC3653dm0 = c3087bW.c;
                C8953yy c8953yy = new C8953yy(i, c3087bW, c3619dd2);
                synchronized (c3619dd2.N) {
                    c3619dd2.T = scheduledExecutorServiceC3653dm0;
                    c3619dd2.S = c8953yy;
                    z = c3619dd2.U;
                }
                if (z) {
                    c3619dd2.c();
                }
                Surface surface = c3619dd2.O;
                C1919Sl1 c1919Sl1 = c3087bW.a;
                c1919Sl1.d(true);
                c1919Sl1.c();
                HashMap hashMap = c1919Sl1.b;
                if (!hashMap.containsKey(surface)) {
                    hashMap.put(surface, C1919Sl1.t);
                }
                c3087bW.h.put(c3619dd2, surface);
                return;
            case 22:
                ((C3087bW) this.O).k.add((C3147bl) this.P);
                return;
            case 23:
                final C3087bW c3087bW2 = (C3087bW) this.O;
                c3087bW2.i++;
                C1919Sl1 c1919Sl12 = c3087bW2.a;
                c1919Sl12.d(true);
                c1919Sl12.c();
                final SurfaceTexture surfaceTexture = new SurfaceTexture(c1919Sl12.i);
                C5373kd2 c5373kd2 = (C5373kd2) this.P;
                surfaceTexture.setDefaultBufferSize(c5373kd2.b.getWidth(), c5373kd2.b.getHeight());
                final Surface surface2 = new Surface(surfaceTexture);
                c5373kd2.b(surface2, c3087bW2.c, new PQ() { // from class: aW
                    @Override // defpackage.PQ
                    public final void a(Object obj) {
                        C3087bW c3087bW3 = C3087bW.this;
                        c3087bW3.getClass();
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        c3087bW3.i--;
                        c3087bW3.a();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(c3087bW2, c3087bW2.d);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((C5731m40) this.O).l.remove((C2165Uv) this.P);
                return;
            case 25:
                ((C5731m40) this.O).m.remove((C5701lx0) this.P);
                return;
            case 26:
                ((InterfaceC3638di1) ((Map.Entry) this.O).getKey()).b((EnumC2361Ws) this.P);
                return;
            case 27:
                ((InterfaceC3638di1) this.O).b((EnumC2361Ws) this.P);
                return;
            case 28:
                LinkedHashMap linkedHashMap2 = ((C4480h40) this.O).N;
                InterfaceC3638di1 interfaceC3638di12 = (InterfaceC3638di1) this.P;
                interfaceC3638di12.getClass();
                linkedHashMap2.remove(interfaceC3638di12);
                return;
            default:
                C5731m40 c5731m40 = ((C5231k40) this.O).j;
                switch (AbstractC8195vw.C(c5731m40.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        MediaCodec.CodecException codecException = (MediaCodec.CodecException) this.P;
                        c5731m40.b(1, codecException.getMessage(), codecException);
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5731m40.C)));
                }
        }
    }
}
