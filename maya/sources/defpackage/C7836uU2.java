package defpackage;

import android.graphics.Bitmap;
import android.media.Image;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: uU2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7836uU2 {
    public static boolean j = true;
    public final C4412go d;
    public final InterfaceC8340wV2 e;
    public final C5221k13 f;
    public final C6510pB1 g;
    public boolean i;
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final C0311Cz0 a = new C0311Cz0(3, false);
    public final C2912ap h = new C2912ap();

    public C7836uU2(C0732Ha1 c0732Ha1, C4412go c4412go, InterfaceC8340wV2 interfaceC8340wV2, C5221k13 c5221k13) {
        AbstractC8082vT2.l(c0732Ha1, "MlKitContext can not be null");
        this.d = c4412go;
        this.e = interfaceC8340wV2;
        this.f = c5221k13;
        this.g = new C6510pB1(c0732Ha1.b(), 21);
    }

    public final C2966b13 a(Executor executor, Callable callable, C9126ze2 c9126ze2) {
        if (this.b.get() <= 0) {
            throw new IllegalStateException();
        }
        if (((C2966b13) c9126ze2.O).e()) {
            C2966b13 c2966b13 = new C2966b13();
            c2966b13.i();
            return c2966b13;
        }
        C4804iM1 c4804iM1 = new C4804iM1(15);
        C5885mg2 c5885mg2 = new C5885mg2((C9126ze2) c4804iM1.O);
        ExecutorC3331cU1 executorC3331cU1 = new ExecutorC3331cU1(executor, c9126ze2, c4804iM1, c5885mg2);
        this.a.j(new QE2(this, c9126ze2, c4804iM1, callable, c5885mg2), executorC3331cU1);
        return c5885mg2.a;
    }

    public final List b(C6701px0 c6701px0) {
        ArrayList a;
        synchronized (this) {
            C2912ap c2912ap = this.h;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c2912ap.a(c6701px0);
            try {
                a = this.e.a(c6701px0);
                c(BY2.NO_ERROR, elapsedRealtime, c6701px0, a);
                j = false;
            } catch (C0836Ia1 e) {
                c(e.N == 14 ? BY2.MODEL_NOT_DOWNLOADED : BY2.UNKNOWN_ERROR, elapsedRealtime, c6701px0, null);
                throw e;
            }
        }
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r3 == 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final BY2 by2, long j2, final C6701px0 c6701px0, List list) {
        final UT ut = new UT();
        final UT ut2 = new UT();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C3910eo c3910eo = (C3910eo) it.next();
                int h = c3910eo.a.h();
                int i = -1;
                if (h > 4096) {
                    h = -1;
                }
                i = h;
                LY2 ly2 = (LY2) AbstractC8542xJ2.a.get(i);
                if (ly2 == null) {
                    ly2 = LY2.FORMAT_UNKNOWN;
                }
                ut.b(ly2);
                MY2 my2 = (MY2) AbstractC8542xJ2.b.get(c3910eo.a.k());
                if (my2 == null) {
                    my2 = MY2.TYPE_UNKNOWN;
                }
                ut2.b(my2);
            }
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.b(new InterfaceC4970j13() { // from class: cS2
            /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object, in1] */
            @Override // defpackage.InterfaceC4970j13
            public final C3874ef a() {
                int limit;
                C7836uU2 c7836uU2 = C7836uU2.this;
                long j3 = elapsedRealtime;
                BY2 by22 = by2;
                UT ut3 = ut;
                UT ut4 = ut2;
                C6701px0 c6701px02 = c6701px0;
                c7836uU2.getClass();
                C6484p5 c6484p5 = new C6484p5(17, false);
                C6484p5 c6484p52 = new C6484p5(16, false);
                c6484p52.b = Long.valueOf(j3 & Long.MAX_VALUE);
                c6484p52.c = by22;
                c6484p52.d = Boolean.valueOf(C7836uU2.j);
                Boolean bool = Boolean.TRUE;
                c6484p52.e = bool;
                c6484p52.f = bool;
                c6484p5.b = new C5603lY2(c6484p52);
                c6484p5.c = AbstractC8542xJ2.a(c7836uU2.d);
                c6484p5.d = ut3.e();
                c6484p5.e = ut4.e();
                int i2 = c6701px02.f;
                if (i2 == -1) {
                    Bitmap bitmap = c6701px02.a;
                    AbstractC8082vT2.k(bitmap);
                    limit = bitmap.getAllocationByteCount();
                } else {
                    if (i2 == 17 || i2 == 842094169) {
                        AbstractC8082vT2.k(null);
                        throw null;
                    }
                    if (i2 != 35) {
                        limit = 0;
                    } else {
                        Image.Plane[] a = c6701px02.a();
                        AbstractC8082vT2.k(a);
                        limit = (a[0].getBuffer().limit() * 3) / 2;
                    }
                }
                C7700tx0 c7700tx0 = new C7700tx0(19);
                c7700tx0.O = i2 != -1 ? i2 != 35 ? i2 != 842094169 ? i2 != 16 ? i2 != 17 ? EnumC4351gY2.UNKNOWN_FORMAT : EnumC4351gY2.NV21 : EnumC4351gY2.NV16 : EnumC4351gY2.YV12 : EnumC4351gY2.YUV_420_888 : EnumC4351gY2.BITMAP;
                c7700tx0.P = Integer.valueOf(Integer.MAX_VALUE & limit);
                c6484p5.f = new C4602hY2(c7700tx0);
                ?? obj = new Object();
                obj.c = c7836uU2.i ? AY2.TYPE_THICK : AY2.TYPE_THIN;
                obj.d = new OY2(c6484p5);
                return new C3874ef((C4911in1) obj, 0);
            }
        }, CY2.ON_DEVICE_BARCODE_DETECT);
        C6484p5 c6484p5 = new C6484p5(15, false);
        c6484p5.b = by2;
        c6484p5.c = Boolean.valueOf(j);
        c6484p5.d = AbstractC8542xJ2.a(this.d);
        c6484p5.e = ut.e();
        c6484p5.f = ut2.e();
        final C3308cO2 c3308cO2 = new C3308cO2(c6484p5);
        final C1121Kt2 c1121Kt2 = new C1121Kt2(this);
        final C5221k13 c5221k13 = this.f;
        KP2.N.execute(new Runnable() { // from class: i13
            {
                CY2 cy2 = CY2.UNKNOWN_EVENT;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C5221k13 c5221k132 = c5221k13;
                HashMap hashMap = c5221k132.j;
                CY2 cy2 = CY2.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
                if (!hashMap.containsKey(cy2)) {
                    hashMap.put(cy2, new C8046vK2());
                }
                ((C8046vK2) hashMap.get(cy2)).e(c3308cO2, Long.valueOf(elapsedRealtime));
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (c5221k132.d(cy2, elapsedRealtime2)) {
                    c5221k132.i.put(cy2, Long.valueOf(elapsedRealtime2));
                    KP2.N.execute(new DQ(c5221k132, c1121Kt2));
                }
            }
        });
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = this.i;
        long j3 = currentTimeMillis - elapsedRealtime;
        C6510pB1 c6510pB1 = this.g;
        int i2 = true != z ? 24301 : 24302;
        int i3 = by2.N;
        synchronized (c6510pB1) {
            AtomicLong atomicLong = (AtomicLong) c6510pB1.P;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && elapsedRealtime2 - ((AtomicLong) c6510pB1.P).get() <= TimeUnit.MINUTES.toMillis(30L)) {
                return;
            }
            C2966b13 d = ((UH2) c6510pB1.O).d(new C0133Bg2(0, Arrays.asList(new K91(i2, i3, 0, j3, currentTimeMillis, null, null, 0, -1))));
            T72 t72 = new T72(elapsedRealtime2, c6510pB1);
            d.getClass();
            d.a(AbstractC6135ng2.a, t72);
        }
    }
}
