package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: ow, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6446ow implements InterfaceC8199vx {
    public final C5946mw N;
    public final Executor O;
    public final Object P = new Object();
    public final C7199rx Q;
    public final C7695tw R;
    public final C4083fU1 S;
    public final C0739Hc0 T;
    public final C7785uI U;
    public final H50 V;
    public final C6738q6 W;
    public final C4534hH2 X;
    public final C4193fw Y;
    public final C1753Qw Z;
    public int a0;
    public volatile boolean b0;
    public volatile int c0;
    public final CP d0;
    public final C8893yj e0;
    public final AtomicLong f0;
    public volatile InterfaceFutureC8790yJ0 g0;
    public int h0;
    public long i0;
    public final C5696lw j0;

    /* JADX WARN: Type inference failed for: r0v1, types: [eU1, fU1] */
    public C6446ow(C7199rx c7199rx, ExecutorC3081bU1 executorC3081bU1, C7695tw c7695tw, C6522pE1 c6522pE1) {
        ?? abstractC3832eU1 = new AbstractC3832eU1();
        this.S = abstractC3832eU1;
        this.a0 = 0;
        this.b0 = false;
        this.c0 = 2;
        this.f0 = new AtomicLong(0L);
        this.g0 = C5196jw0.P;
        this.h0 = 1;
        this.i0 = 0L;
        C5696lw c5696lw = new C5696lw();
        c5696lw.b = new HashSet();
        c5696lw.c = new ArrayMap();
        this.j0 = c5696lw;
        this.Q = c7199rx;
        this.R = c7695tw;
        this.O = executorC3081bU1;
        C5946mw c5946mw = new C5946mw(executorC3081bU1);
        this.N = c5946mw;
        abstractC3832eU1.b.c = this.h0;
        abstractC3832eU1.b.b(new C4956iz(c5946mw));
        abstractC3832eU1.b.b(c5696lw);
        this.W = new C6738q6(this);
        this.T = new C0739Hc0(this);
        this.U = new C7785uI(this, c7199rx);
        this.V = new H50(this, c7199rx);
        this.X = new C4534hH2(c7199rx);
        this.d0 = new CP(c6522pE1);
        this.e0 = new C8893yj(c6522pE1, 0);
        this.Y = new C4193fw(this, executorC3081bU1);
        this.Z = new C1753Qw(this, c7199rx, c6522pE1, executorC3081bU1);
        executorC3081bU1.execute(new RunnableC4944iw(this, 0));
    }

    public static boolean i(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(TotalCaptureResult totalCaptureResult, long j) {
        Long l;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof C8380wf2) && (l = (Long) ((C8380wf2) tag).a.get("CameraControlSessionUpdateId")) != null && l.longValue() >= j;
    }

    public final void a(InterfaceC6196nw interfaceC6196nw) {
        ((HashSet) this.N.b).add(interfaceC6196nw);
    }

    public final void b() {
        synchronized (this.P) {
            try {
                int i = this.a0;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.a0 = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC8199vx
    public final InterfaceC5814mP c() {
        return this.Y.a();
    }

    public final void d(boolean z) {
        this.b0 = z;
        if (!z) {
            C5207jz c5207jz = new C5207jz();
            c5207jz.c = this.h0;
            int i = 1;
            c5207jz.f = true;
            C0120Bd1 g = C0120Bd1.g();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            int[] iArr = (int[]) this.Q.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            if (iArr == null || (!i(1, iArr) && !i(1, iArr))) {
                i = 0;
            }
            g.p(C2377Ww.D(key), Integer.valueOf(i));
            g.p(C2377Ww.D(CaptureRequest.FLASH_MODE), 0);
            c5207jz.c(new C4804iM1(C7411sn1.e(g), 17));
            p(Collections.singletonList(c5207jz.d()));
        }
        q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x007b, code lost:
    
        if (r2 != 1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4836iU1 e() {
        int[] iArr;
        int[] iArr2;
        C8155vm c8155vm;
        int i;
        C4083fU1 c4083fU1 = this.S;
        c4083fU1.b.c = this.h0;
        C2273Vw c2273Vw = new C2273Vw(0);
        int i2 = 1;
        c2273Vw.d(CaptureRequest.CONTROL_MODE, 1);
        C0739Hc0 c0739Hc0 = this.T;
        c0739Hc0.getClass();
        int i3 = 3;
        c2273Vw.d(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(c0739Hc0.a.g(c0739Hc0.c != 3 ? 4 : 3)));
        MeteringRectangle[] meteringRectangleArr = c0739Hc0.e;
        if (meteringRectangleArr.length != 0) {
            c2273Vw.d(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        MeteringRectangle[] meteringRectangleArr2 = c0739Hc0.f;
        if (meteringRectangleArr2.length != 0) {
            c2273Vw.d(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
        MeteringRectangle[] meteringRectangleArr3 = c0739Hc0.g;
        if (meteringRectangleArr3.length != 0) {
            c2273Vw.d(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3);
        }
        Range range = (Range) this.d0.O;
        if (range != null) {
            c2273Vw.d(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
        ((InterfaceC4283gH2) this.U.R).i(c2273Vw);
        if (this.b0) {
            c2273Vw.d(CaptureRequest.FLASH_MODE, 2);
        } else {
            int i4 = this.c0;
            if (i4 == 0) {
                C8893yj c8893yj = this.e0;
                if (!c8893yj.a && !c8893yj.b) {
                    i3 = 2;
                }
            }
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            iArr = (int[]) this.Q.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            if (iArr != null) {
                if (!i(i3, iArr)) {
                    if (i(1, iArr)) {
                        i3 = 1;
                    }
                }
                c2273Vw.d(key, Integer.valueOf(i3));
                CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
                iArr2 = (int[]) this.Q.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
                if (iArr2 != null || (!i(1, iArr2) && !i(1, iArr2))) {
                    i2 = 0;
                }
                c2273Vw.d(key2, Integer.valueOf(i2));
                C6738q6 c6738q6 = this.W;
                c6738q6.getClass();
                CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
                c8155vm = (C8155vm) c6738q6.b;
                synchronized (c8155vm.b) {
                    i = c8155vm.a;
                }
                c2273Vw.d(key3, Integer.valueOf(i));
                C2377Ww a = this.Y.a();
                for (C2641Zk c2641Zk : a.f()) {
                    c2273Vw.b.o(c2641Zk, EnumC5564lP.N, a.h(c2641Zk));
                }
                C4804iM1 c4804iM1 = new C4804iM1(C7411sn1.e(c2273Vw.b), 17);
                C5207jz c5207jz = c4083fU1.b;
                c5207jz.getClass();
                c5207jz.b = C0120Bd1.m(c4804iM1);
                Object d = ((InterfaceC5814mP) this.Y.a().O).d(C2377Ww.b0, null);
                if (d != null && (d instanceof Integer)) {
                    this.S.b.g.a.put("Camera2CameraControl", d);
                }
                this.S.b.g.a.put("CameraControlSessionUpdateId", Long.valueOf(this.i0));
                return this.S.d();
            }
            i3 = 0;
            c2273Vw.d(key, Integer.valueOf(i3));
            CaptureRequest.Key key22 = CaptureRequest.CONTROL_AWB_MODE;
            iArr2 = (int[]) this.Q.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
            if (iArr2 != null) {
            }
            i2 = 0;
            c2273Vw.d(key22, Integer.valueOf(i2));
            C6738q6 c6738q62 = this.W;
            c6738q62.getClass();
            CaptureRequest.Key key32 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
            c8155vm = (C8155vm) c6738q62.b;
            synchronized (c8155vm.b) {
            }
        }
        i3 = 1;
        CaptureRequest.Key key4 = CaptureRequest.CONTROL_AE_MODE;
        iArr = (int[]) this.Q.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
        }
        i3 = 0;
        c2273Vw.d(key4, Integer.valueOf(i3));
        CaptureRequest.Key key222 = CaptureRequest.CONTROL_AWB_MODE;
        iArr2 = (int[]) this.Q.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr2 != null) {
        }
        i2 = 0;
        c2273Vw.d(key222, Integer.valueOf(i2));
        C6738q6 c6738q622 = this.W;
        c6738q622.getClass();
        CaptureRequest.Key key322 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        c8155vm = (C8155vm) c6738q622.b;
        synchronized (c8155vm.b) {
        }
    }

    @Override // defpackage.InterfaceC8199vx
    public final void f(InterfaceC5814mP interfaceC5814mP) {
        C4193fw c4193fw = this.Y;
        C7411sn1 e = C7411sn1.e(C2273Vw.c(interfaceC5814mP).b);
        synchronized (c4193fw.e) {
            try {
                for (C2641Zk c2641Zk : e.f()) {
                    c4193fw.f.b.p(c2641Zk, e.h(c2641Zk));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        OJ2.g(AbstractC4853iY2.b(new C3441cw(c4193fw, 0))).a(new RunnableC4695hw(0), AbstractC7102rY2.k());
    }

    public final int g(int i) {
        int[] iArr = (int[]) this.Q.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (i(i, iArr)) {
            return i;
        }
        if (i(4, iArr)) {
            return 4;
        }
        return i(1, iArr) ? 1 : 0;
    }

    @Override // defpackage.InterfaceC8199vx
    public final void h() {
        C4193fw c4193fw = this.Y;
        synchronized (c4193fw.e) {
            c4193fw.f = new C2273Vw(0);
        }
        OJ2.g(AbstractC4853iY2.b(new C3441cw(c4193fw, 1))).a(new RunnableC4695hw(0), AbstractC7102rY2.k());
    }

    @Override // defpackage.InterfaceC8199vx
    public final Rect k() {
        Rect rect = (Rect) this.Q.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // defpackage.InterfaceC8199vx
    public final void l(int i) {
        int i2;
        synchronized (this.P) {
            i2 = this.a0;
        }
        if (i2 > 0) {
            this.c0 = i;
            C4534hH2 c4534hH2 = this.X;
            boolean z = true;
            if (this.c0 != 1 && this.c0 != 0) {
                z = false;
            }
            c4534hH2.d = z;
            this.g0 = OJ2.g(AbstractC4853iY2.b(new N2(this, 3)));
        }
    }

    @Override // defpackage.InterfaceC8199vx
    public final InterfaceFutureC8790yJ0 m(final int i, final int i2, final ArrayList arrayList) {
        int i3;
        synchronized (this.P) {
            i3 = this.a0;
        }
        if (i3 <= 0) {
            return new C5196jw0(new Exception("Camera is not active."), 1);
        }
        final int i4 = this.c0;
        C2414Xf0 b = C2414Xf0.b(OJ2.g(this.g0));
        InterfaceC0138Bi interfaceC0138Bi = new InterfaceC0138Bi() { // from class: gw
            @Override // defpackage.InterfaceC0138Bi
            public final InterfaceFutureC8790yJ0 apply(Object obj) {
                C1753Qw c1753Qw = C6446ow.this.Z;
                C8893yj c8893yj = new C8893yj(c1753Qw.d, 3);
                final C1233Lw c1233Lw = new C1233Lw(c1753Qw.g, c1753Qw.e, c1753Qw.a, c1753Qw.f, c8893yj);
                ArrayList arrayList2 = c1233Lw.g;
                int i5 = i;
                C6446ow c6446ow = c1753Qw.a;
                if (i5 == 0) {
                    arrayList2.add(new C0610Fw(c6446ow));
                }
                boolean z = c1753Qw.c;
                final int i6 = i4;
                if (z) {
                    if (c1753Qw.b.a || c1753Qw.g == 3 || i2 == 1) {
                        arrayList2.add(new C1649Pw(c6446ow, i6, c1753Qw.e));
                    } else {
                        arrayList2.add(new C0506Ew(c6446ow, i6, c8893yj));
                    }
                }
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = C5196jw0.P;
                boolean isEmpty = arrayList2.isEmpty();
                C1026Jw c1026Jw = c1233Lw.h;
                Executor executor = c1233Lw.b;
                if (!isEmpty) {
                    if (c1026Jw.a()) {
                        C1441Nw c1441Nw = new C1441Nw(0L, null);
                        c1233Lw.c.a(c1441Nw);
                        interfaceFutureC8790yJ0 = c1441Nw.b;
                    }
                    C2414Xf0 b2 = C2414Xf0.b(interfaceFutureC8790yJ0);
                    InterfaceC0138Bi interfaceC0138Bi2 = new InterfaceC0138Bi() { // from class: Gw
                        @Override // defpackage.InterfaceC0138Bi
                        public final InterfaceFutureC8790yJ0 apply(Object obj2) {
                            TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj2;
                            C1233Lw c1233Lw2 = C1233Lw.this;
                            c1233Lw2.getClass();
                            if (C1753Qw.b(i6, totalCaptureResult)) {
                                c1233Lw2.f = C1233Lw.j;
                            }
                            return c1233Lw2.h.b(totalCaptureResult);
                        }
                    };
                    b2.getClass();
                    interfaceFutureC8790yJ0 = OJ2.j(OJ2.j(b2, interfaceC0138Bi2, executor), new N2(c1233Lw, 7), executor);
                }
                C2414Xf0 b3 = C2414Xf0.b(interfaceFutureC8790yJ0);
                final ArrayList arrayList3 = (ArrayList) arrayList;
                InterfaceC0138Bi interfaceC0138Bi3 = new InterfaceC0138Bi() { // from class: Hw
                    @Override // defpackage.InterfaceC0138Bi
                    public final InterfaceFutureC8790yJ0 apply(Object obj2) {
                        InterfaceC7188ru0 interfaceC7188ru0;
                        C1233Lw c1233Lw2 = C1233Lw.this;
                        c1233Lw2.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it = arrayList3.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            C6446ow c6446ow2 = c1233Lw2.c;
                            if (!hasNext) {
                                c6446ow2.p(arrayList5);
                                return OJ2.b(arrayList4);
                            }
                            C5458kz c5458kz = (C5458kz) it.next();
                            C5207jz c5207jz = new C5207jz(c5458kz);
                            InterfaceC4197fx interfaceC4197fx = null;
                            int i7 = c5458kz.c;
                            if (i7 == 5) {
                                C4534hH2 c4534hH2 = c6446ow2.X;
                                if (!c4534hH2.d && !c4534hH2.c) {
                                    try {
                                        interfaceC7188ru0 = (InterfaceC7188ru0) c4534hH2.b.a();
                                    } catch (NoSuchElementException unused) {
                                        interfaceC7188ru0 = null;
                                    }
                                    if (interfaceC7188ru0 != null) {
                                        C4534hH2 c4534hH22 = c6446ow2.X;
                                        c4534hH22.getClass();
                                        Image N = interfaceC7188ru0.N();
                                        ImageWriter imageWriter = c4534hH22.j;
                                        if (imageWriter != null && N != null) {
                                            try {
                                                imageWriter.queueInputImage(N);
                                                InterfaceC3434cu0 p = interfaceC7188ru0.p();
                                                if (p instanceof C4448gx) {
                                                    interfaceC4197fx = ((C4448gx) p).a;
                                                }
                                            } catch (IllegalStateException e) {
                                                e.getMessage();
                                            }
                                        }
                                    }
                                }
                            }
                            if (interfaceC4197fx != null) {
                                c5207jz.h = interfaceC4197fx;
                            } else {
                                int i8 = (c1233Lw2.a != 3 || c1233Lw2.e) ? (i7 == -1 || i7 == 5) ? 2 : -1 : 4;
                                if (i8 != -1) {
                                    c5207jz.c = i8;
                                }
                            }
                            C8893yj c8893yj2 = c1233Lw2.d;
                            if (c8893yj2.b && i6 == 0 && c8893yj2.a) {
                                C0120Bd1 g = C0120Bd1.g();
                                g.p(C2377Ww.D(CaptureRequest.CONTROL_AE_MODE), 3);
                                c5207jz.c(new C4804iM1(C7411sn1.e(g), 17));
                            }
                            arrayList4.add(AbstractC4853iY2.b(new C0922Iw(0, c1233Lw2, c5207jz)));
                            arrayList5.add(c5207jz.d());
                        }
                    }
                };
                b3.getClass();
                RunnableC3508dC j = OJ2.j(b3, interfaceC0138Bi3, executor);
                Objects.requireNonNull(c1026Jw);
                j.a(new Q9(c1026Jw, 8), executor);
                return OJ2.g(j);
            }
        };
        Executor executor = this.O;
        b.getClass();
        return OJ2.j(b, interfaceC0138Bi, executor);
    }

    @Override // defpackage.InterfaceC8199vx
    public final void n(C4083fU1 c4083fU1) {
        HashMap hashMap;
        StreamConfigurationMap streamConfigurationMap;
        int[] validOutputFormatsForInput;
        C4534hH2 c4534hH2 = this.X;
        C7199rx c7199rx = c4534hH2.a;
        while (true) {
            C5034jH2 c5034jH2 = c4534hH2.b;
            if (c5034jH2.c()) {
                break;
            } else {
                ((InterfaceC7188ru0) c5034jH2.a()).close();
            }
        }
        C5447kw0 c5447kw0 = c4534hH2.i;
        StreamConfigurationMap streamConfigurationMap2 = null;
        if (c5447kw0 != null) {
            NM1 nm1 = c4534hH2.g;
            if (nm1 != null) {
                OJ2.g(c5447kw0.e).a(new WB1(nm1, 21), AbstractC7102rY2.n());
                c4534hH2.g = null;
            }
            c5447kw0.a();
            c4534hH2.i = null;
        }
        ImageWriter imageWriter = c4534hH2.j;
        if (imageWriter != null) {
            imageWriter.close();
            c4534hH2.j = null;
        }
        if (c4534hH2.c || c4534hH2.f) {
            return;
        }
        try {
            streamConfigurationMap2 = (StreamConfigurationMap) c7199rx.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            e.getMessage();
        }
        if (streamConfigurationMap2 == null || streamConfigurationMap2.getInputFormats() == null) {
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap();
            for (int i : streamConfigurationMap2.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap2.getInputSizes(i);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new JL(true));
                    hashMap.put(Integer.valueOf(i), inputSizes[0]);
                }
            }
        }
        if (!c4534hH2.e || hashMap.isEmpty() || !hashMap.containsKey(34) || (streamConfigurationMap = (StreamConfigurationMap) c7199rx.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(34)) == null) {
            return;
        }
        for (int i2 : validOutputFormatsForInput) {
            if (i2 == 256) {
                Size size = (Size) hashMap.get(34);
                D91 d91 = new D91(size.getWidth(), size.getHeight(), 34, 9);
                c4534hH2.h = d91.O;
                c4534hH2.g = new NM1(d91);
                d91.q(new C0805Hs2(c4534hH2), AbstractC7102rY2.m());
                C5447kw0 c5447kw02 = new C5447kw0(c4534hH2.g.f(), new Size(c4534hH2.g.b(), c4534hH2.g.a()), 34);
                c4534hH2.i = c5447kw02;
                NM1 nm12 = c4534hH2.g;
                InterfaceFutureC8790yJ0 g = OJ2.g(c5447kw02.e);
                Objects.requireNonNull(nm12);
                g.a(new WB1(nm12, 21), AbstractC7102rY2.n());
                c4083fU1.c(c4534hH2.i, V10.d);
                C91 c91 = c4534hH2.h;
                c4083fU1.b.b(c91);
                ArrayList arrayList = c4083fU1.f;
                if (!arrayList.contains(c91)) {
                    arrayList.add(c91);
                }
                C6450ox c6450ox = new C6450ox(c4534hH2, 2);
                ArrayList arrayList2 = c4083fU1.d;
                if (!arrayList2.contains(c6450ox)) {
                    arrayList2.add(c6450ox);
                }
                c4083fU1.g = new InputConfiguration(c4534hH2.g.b(), c4534hH2.g.a(), c4534hH2.g.m());
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [Gc0, nw] */
    public final void o(boolean z) {
        C5902ml c5902ml;
        final C0739Hc0 c0739Hc0 = this.T;
        if (z != c0739Hc0.b) {
            c0739Hc0.b = z;
            if (!c0739Hc0.b) {
                C0635Gc0 c0635Gc0 = c0739Hc0.d;
                C6446ow c6446ow = c0739Hc0.a;
                ((HashSet) c6446ow.N.b).remove(c0635Gc0);
                C2165Uv c2165Uv = c0739Hc0.h;
                if (c2165Uv != null) {
                    c2165Uv.c(new Exception("Cancelled by another cancelFocusAndMetering()"));
                    c0739Hc0.h = null;
                }
                ((HashSet) c6446ow.N.b).remove(null);
                c0739Hc0.h = null;
                if (c0739Hc0.e.length > 0) {
                    c0739Hc0.a(true, false);
                }
                MeteringRectangle[] meteringRectangleArr = C0739Hc0.i;
                c0739Hc0.e = meteringRectangleArr;
                c0739Hc0.f = meteringRectangleArr;
                c0739Hc0.g = meteringRectangleArr;
                final long q = c6446ow.q();
                if (c0739Hc0.h != null) {
                    final int g = c6446ow.g(c0739Hc0.c != 3 ? 4 : 3);
                    ?? r7 = new InterfaceC6196nw() { // from class: Gc0
                        @Override // defpackage.InterfaceC6196nw
                        public final boolean a(TotalCaptureResult totalCaptureResult) {
                            C0739Hc0 c0739Hc02 = C0739Hc0.this;
                            c0739Hc02.getClass();
                            if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != g || !C6446ow.j(totalCaptureResult, q)) {
                                return false;
                            }
                            C2165Uv c2165Uv2 = c0739Hc02.h;
                            if (c2165Uv2 != null) {
                                c2165Uv2.b(null);
                                c0739Hc02.h = null;
                            }
                            return true;
                        }
                    };
                    c0739Hc0.d = r7;
                    c6446ow.a(r7);
                }
            }
        }
        C7785uI c7785uI = this.U;
        if (c7785uI.N != z) {
            c7785uI.N = z;
            if (!z) {
                synchronized (((C0536Fd1) c7785uI.P)) {
                    ((C0536Fd1) c7785uI.P).g();
                    C0536Fd1 c0536Fd1 = (C0536Fd1) c7785uI.P;
                    c5902ml = new C5902ml(c0536Fd1.d(), c0536Fd1.b(), c0536Fd1.c(), c0536Fd1.a());
                }
                Looper myLooper = Looper.myLooper();
                Looper mainLooper = Looper.getMainLooper();
                C7371sd1 c7371sd1 = (C7371sd1) c7785uI.Q;
                if (myLooper == mainLooper) {
                    c7371sd1.h(c5902ml);
                } else {
                    c7371sd1.i(c5902ml);
                }
                ((InterfaceC4283gH2) c7785uI.R).m();
                ((C6446ow) c7785uI.O).q();
            }
        }
        H50 h50 = this.V;
        if (h50.b != z) {
            h50.b = z;
            if (!z) {
                if (h50.c) {
                    h50.c = false;
                    ((C6446ow) h50.d).d(false);
                    C7371sd1 c7371sd12 = (C7371sd1) h50.e;
                    if (AbstractC2811aP2.d()) {
                        c7371sd12.h(0);
                    } else {
                        c7371sd12.i(0);
                    }
                }
                C2165Uv c2165Uv2 = (C2165Uv) h50.f;
                if (c2165Uv2 != null) {
                    c2165Uv2.c(new Exception("Camera is not active."));
                    h50.f = null;
                }
            }
        }
        C6738q6 c6738q6 = this.W;
        if (z != c6738q6.a) {
            c6738q6.a = z;
            if (!z) {
                C8155vm c8155vm = (C8155vm) c6738q6.b;
                synchronized (c8155vm.b) {
                    c8155vm.a = 0;
                }
            }
        }
        C4193fw c4193fw = this.Y;
        c4193fw.getClass();
        c4193fw.d.execute(new RunnableC3890ej(c4193fw, z, 2));
    }

    public final void p(List list) {
        InterfaceC4197fx interfaceC4197fx;
        C7695tw c7695tw = this.R;
        c7695tw.getClass();
        list.getClass();
        C8945yw c8945yw = c7695tw.N;
        c8945yw.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5458kz c5458kz = (C5458kz) it.next();
            HashSet hashSet = new HashSet();
            C0120Bd1.g();
            Range range = C1086Kl.e;
            ArrayList arrayList2 = new ArrayList();
            C1679Qd1.a();
            hashSet.addAll(c5458kz.a);
            C0120Bd1 m = C0120Bd1.m(c5458kz.b);
            arrayList2.addAll(c5458kz.e);
            ArrayMap arrayMap = new ArrayMap();
            C8380wf2 c8380wf2 = c5458kz.g;
            for (String str : c8380wf2.a.keySet()) {
                arrayMap.put(str, c8380wf2.a.get(str));
            }
            C8380wf2 c8380wf22 = new C8380wf2(arrayMap);
            InterfaceC4197fx interfaceC4197fx2 = (c5458kz.c != 5 || (interfaceC4197fx = c5458kz.h) == null) ? null : interfaceC4197fx;
            if (Collections.unmodifiableList(c5458kz.a).isEmpty() && c5458kz.f) {
                if (hashSet.isEmpty()) {
                    C0454Ej c0454Ej = c8945yw.N;
                    c0454Ej.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : c0454Ej.a.entrySet()) {
                        C6183ns2 c6183ns2 = (C6183ns2) entry.getValue();
                        if (c6183ns2.d && c6183ns2.c) {
                            arrayList3.add(((C6183ns2) entry.getValue()).a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        List unmodifiableList = Collections.unmodifiableList(((C4836iU1) it2.next()).f.a);
                        if (!unmodifiableList.isEmpty()) {
                            Iterator it3 = unmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((AbstractC4842iW) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            C7411sn1 e = C7411sn1.e(m);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            C8380wf2 c8380wf23 = C8380wf2.b;
            ArrayMap arrayMap2 = new ArrayMap();
            Map map = c8380wf22.a;
            for (String str2 : map.keySet()) {
                arrayMap2.put(str2, map.get(str2));
            }
            arrayList.add(new C5458kz(arrayList4, e, c5458kz.c, c5458kz.d, arrayList5, c5458kz.f, new C8380wf2(arrayMap2), interfaceC4197fx2));
        }
        c8945yw.toString();
        c8945yw.X.f(arrayList);
    }

    public final long q() {
        this.i0 = this.f0.getAndIncrement();
        this.R.N.I();
        return this.i0;
    }
}
