package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: qz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C6958qz implements InterfaceC0138Bi, InterfaceC2269Vv, InterfaceC5122jd2, T30 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C6958qz(C3087bW c3087bW, V10 v10) {
        this.N = 1;
        UG ug = UG.b0;
        this.O = c3087bW;
        this.P = v10;
        this.Q = ug;
    }

    @Override // defpackage.T30
    public void a(Surface surface) {
        Executor executor;
        C1017Jt2 c1017Jt2 = (C1017Jt2) this.O;
        int C = AbstractC8195vw.C(c1017Jt2.O);
        C2165Uv c2165Uv = (C2165Uv) this.P;
        if (C != 0) {
            if (C == 1) {
                C5373kd2 c5373kd2 = (C5373kd2) this.Q;
                if (c5373kd2.a()) {
                    Objects.toString(c5373kd2, "EMPTY");
                    c2165Uv.b(null);
                    c1017Jt2.c();
                    return;
                } else {
                    c1017Jt2.T = surface;
                    Objects.toString(surface);
                    c5373kd2.b(surface, (Executor) c1017Jt2.Q, new C1653Px(c1017Jt2, 6));
                    c1017Jt2.O = 4;
                    c2165Uv.b((C5731m40) c1017Jt2.S);
                    return;
                }
            }
            if (C != 2) {
                if (C == 3) {
                    if (((T30) c1017Jt2.W) != null && (executor = (Executor) c1017Jt2.V) != null) {
                        executor.execute(new RunnableC3154bm2(4, c1017Jt2, surface));
                    }
                    Objects.toString(surface);
                    return;
                }
                if (C != 4) {
                    throw new IllegalStateException("State " + AbstractC2628Zg2.w(c1017Jt2.O) + " is not handled");
                }
            }
        }
        c2165Uv.b(null);
    }

    @Override // defpackage.InterfaceC0138Bi
    public InterfaceFutureC8790yJ0 apply(Object obj) {
        InterfaceFutureC8790yJ0 c5196jw0;
        CaptureRequest captureRequest;
        InputConfiguration inputConfiguration;
        C7707tz c7707tz = (C7707tz) this.O;
        C4836iU1 c4836iU1 = (C4836iU1) this.P;
        CameraDevice cameraDevice = (CameraDevice) this.Q;
        List list = (List) obj;
        synchronized (c7707tz.a) {
            try {
                int C = AbstractC8195vw.C(c7707tz.l);
                if (C != 0 && C != 1) {
                    if (C == 2) {
                        c7707tz.j.clear();
                        for (int i = 0; i < list.size(); i++) {
                            c7707tz.j.put((AbstractC4842iW) c7707tz.k.get(i), (Surface) list.get(i));
                        }
                        c7707tz.l = 4;
                        C7457sz c7457sz = new C7457sz(2, Arrays.asList(c7707tz.d, new C7457sz(1, c4836iU1.c)));
                        InterfaceC5814mP interfaceC5814mP = c4836iU1.f.b;
                        C4804iM1 c4804iM1 = new C4804iM1(interfaceC5814mP, 17);
                        C0510Ex c0510Ex = (C0510Ex) interfaceC5814mP.d(C2377Ww.a0, C0510Ex.a());
                        c7707tz.i = c0510Ex;
                        c0510Ex.getClass();
                        List unmodifiableList = Collections.unmodifiableList(new ArrayList(c0510Ex.a));
                        ArrayList arrayList = new ArrayList();
                        Iterator it = unmodifiableList.iterator();
                        while (true) {
                            captureRequest = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            AbstractC8232w42.l(it.next());
                            arrayList.add(null);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            AbstractC8232w42.l(it2.next());
                            throw null;
                        }
                        C5207jz c5207jz = new C5207jz(c4836iU1.f);
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            c5207jz.c(((C5458kz) it3.next()).b);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        String str = (String) ((InterfaceC5814mP) c4804iM1.O).d(C2377Ww.c0, null);
                        for (C0774Hl c0774Hl : c4836iU1.a) {
                            C9165zo1 c = c7707tz.c(c0774Hl, c7707tz.j, str);
                            if (c7707tz.o.containsKey(c0774Hl.a)) {
                                c.a.h(((Long) c7707tz.o.get(c0774Hl.a)).longValue());
                            }
                            arrayList3.add(c);
                        }
                        ArrayList d = C7707tz.d(arrayList3);
                        C8626xe2 c8626xe2 = (C8626xe2) c7707tz.e.O;
                        c8626xe2.f = c7457sz;
                        C5836mU1 c5836mU1 = new C5836mU1(d, c8626xe2.d, new C6450ox(c8626xe2, 1));
                        if (c4836iU1.f.c == 5 && (inputConfiguration = c4836iU1.g) != null) {
                            c5836mU1.a.h(C6451ox0.a(inputConfiguration));
                        }
                        C5458kz d2 = c5207jz.d();
                        if (cameraDevice != null) {
                            CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(d2.c);
                            AbstractC5102jY2.b(createCaptureRequest, (C7411sn1) d2.b);
                            captureRequest = createCaptureRequest.build();
                        }
                        if (captureRequest != null) {
                            c5836mU1.a.g(captureRequest);
                        }
                        c5196jw0 = ((C8626xe2) c7707tz.e.O).l(cameraDevice, c5836mU1, c7707tz.k);
                    } else if (C != 4) {
                        c5196jw0 = new C5196jw0(new CancellationException("openCaptureSession() not execute in state: ".concat(AbstractC6454oy.l(c7707tz.l))), 1);
                    }
                }
                c5196jw0 = new C5196jw0(new IllegalStateException("openCaptureSession() should not be possible in state: ".concat(AbstractC6454oy.l(c7707tz.l))), 1);
            } catch (CameraAccessException e) {
                c5196jw0 = new C5196jw0(e, 1);
            } finally {
            }
        }
        return c5196jw0;
    }

    @Override // defpackage.InterfaceC5122jd2
    public void b(C1813Rl c1813Rl) {
        AbstractC6514pC1 abstractC6514pC1;
        C0123Be0 c0123Be0 = (C0123Be0) this.O;
        c0123Be0.getClass();
        Objects.toString(c1813Rl);
        boolean z = ((InterfaceC1030Jx) this.P).h().c() == 0;
        C6264oC1 c6264oC1 = (C6264oC1) c0123Be0.O;
        CE0 ce0 = c6264oC1.P;
        Size size = ((C5373kd2) this.Q).b;
        ce0.getClass();
        Objects.toString(c1813Rl);
        Objects.toString(size);
        ce0.f = c1813Rl.a;
        ce0.a = c1813Rl.b;
        int i = c1813Rl.c;
        ce0.b = i;
        ce0.e = size;
        ce0.c = z;
        ce0.d = c1813Rl.d;
        ce0.g = c1813Rl.e;
        if (i == -1 || ((abstractC6514pC1 = c6264oC1.O) != null && (abstractC6514pC1 instanceof C6373od2))) {
            c6264oC1.Q = true;
        } else {
            c6264oC1.Q = false;
        }
        c6264oC1.a();
    }

    public void c() {
        C4262gC1 c4262gC1;
        AtomicReference atomicReference = ((C6264oC1) ((C0123Be0) this.O).O).S;
        while (true) {
            c4262gC1 = (C4262gC1) this.P;
            if (atomicReference.compareAndSet(c4262gC1, null)) {
                c4262gC1.c(EnumC6014nC1.N);
                break;
            } else if (atomicReference.get() != c4262gC1) {
                break;
            }
        }
        C2414Xf0 c2414Xf0 = c4262gC1.e;
        if (c2414Xf0 != null) {
            c2414Xf0.cancel(false);
            c4262gC1.e = null;
        }
        ((InterfaceC1030Jx) this.Q).j().d(c4262gC1);
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        switch (this.N) {
            case 1:
                C3087bW c3087bW = (C3087bW) this.O;
                c3087bW.getClass();
                c3087bW.b(new RunnableC6946qw(c3087bW, (V10) this.P, (UG) this.Q, c2165Uv, 4), new RunnableC4695hw(0));
                return "Init GlRenderer";
            default:
                ((C4262gC1) this.O).getClass();
                InterfaceC0822Hx interfaceC0822Hx = (InterfaceC0822Hx) this.P;
                C5696lw c5696lw = new C5696lw(c2165Uv, interfaceC0822Hx);
                ((List) this.Q).add(c5696lw);
                interfaceC0822Hx.j(AbstractC7102rY2.k(), c5696lw);
                return "waitForCaptureResult";
        }
    }

    public /* synthetic */ C6958qz(Object obj, Object obj2, Object obj3, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
    }
}
