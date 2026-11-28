package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: m40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5731m40 implements V30 {
    public static final Range D = Range.create(Long.MAX_VALUE, Long.MAX_VALUE);
    public final int B;
    public int C;
    public final String a;
    public final boolean c;
    public final MediaFormat d;
    public final MediaCodec e;
    public final S30 f;
    public final CP2 g;
    public final ExecutorC3081bU1 h;
    public final InterfaceFutureC8790yJ0 i;
    public final C2165Uv j;
    public final Object b = new Object();
    public final ArrayDeque k = new ArrayDeque();
    public final ArrayDeque l = new ArrayDeque();
    public final HashSet m = new HashSet();
    public final HashSet n = new HashSet();
    public final ArrayDeque o = new ArrayDeque();
    public final C0779Hm0 p = new Object();
    public W30 q = W30.i;
    public Executor r = AbstractC7102rY2.k();
    public Range s = D;
    public long t = 0;
    public boolean u = false;
    public Long v = null;
    public ScheduledFuture w = null;
    public C5231k40 x = null;
    public boolean y = false;
    public boolean z = false;
    public boolean A = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, Hm0] */
    public C5731m40(Executor executor, Y30 y30) {
        CP2 cp2;
        C8655xm c8655xm = new C8655xm(2);
        executor.getClass();
        y30.getClass();
        this.h = new ExecutorC3081bU1(executor);
        if (y30 instanceof C1186Lk) {
            this.a = "AudioEncoder";
            this.c = false;
            this.f = new C4480h40(this);
        } else {
            if (!(y30 instanceof C2333Wl)) {
                throw new Exception("Unknown encoder config type");
            }
            this.a = "VideoEncoder";
            this.c = true;
            this.f = new C5481l40(this);
        }
        this.B = y30.a();
        MediaFormat b = y30.b();
        this.d = b;
        Objects.toString(b);
        MediaCodec b2 = c8655xm.b(b);
        this.e = b2;
        b2.getName();
        boolean z = this.c;
        MediaCodecInfo codecInfo = b2.getCodecInfo();
        String c = y30.c();
        if (z) {
            cp2 = new C1021Ju2(codecInfo, c);
        } else {
            CP2 cp22 = new CP2(codecInfo, c);
            Objects.requireNonNull(((MediaCodecInfo.CodecCapabilities) cp22.N).getAudioCapabilities());
            cp2 = cp22;
        }
        this.g = cp2;
        boolean z2 = this.c;
        if (z2) {
            InterfaceC0917Iu2 interfaceC0917Iu2 = (InterfaceC0917Iu2) cp2;
            AbstractC9082zT2.h(null, z2);
            if (b.containsKey("bitrate")) {
                int integer = b.getInteger("bitrate");
                int intValue = ((Integer) interfaceC0917Iu2.b().clamp(Integer.valueOf(integer))).intValue();
                if (integer != intValue) {
                    b.setInteger("bitrate", intValue);
                }
            }
        }
        try {
            h();
            AtomicReference atomicReference = new AtomicReference();
            this.i = OJ2.g(AbstractC4853iY2.b(new C2049Ts(atomicReference, 3)));
            C2165Uv c2165Uv = (C2165Uv) atomicReference.get();
            c2165Uv.getClass();
            this.j = c2165Uv;
            i(1);
        } catch (MediaCodec.CodecException e) {
            throw new Exception(e);
        }
    }

    public final InterfaceFutureC8790yJ0 a() {
        switch (AbstractC8195vw.C(this.C)) {
            case 0:
                return new C5196jw0(new IllegalStateException("Encoder is not started yet."), 1);
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                AtomicReference atomicReference = new AtomicReference();
                C2477Xv b = AbstractC4853iY2.b(new C2049Ts(atomicReference, 2));
                C2165Uv c2165Uv = (C2165Uv) atomicReference.get();
                c2165Uv.getClass();
                this.l.offer(c2165Uv);
                c2165Uv.a(new D7(24, this, c2165Uv), this.h);
                c();
                return b;
            case 7:
                return new C5196jw0(new IllegalStateException("Encoder is in error state."), 1);
            case 8:
                return new C5196jw0(new IllegalStateException("Encoder is released."), 1);
            default:
                throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(this.C)));
        }
    }

    public final void b(int i, String str, Throwable th) {
        switch (AbstractC8195vw.C(this.C)) {
            case 0:
                d(i, str, th);
                h();
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i(8);
                l(new RunnableC2976b40(this, i, str, th));
                return;
            default:
                return;
        }
    }

    public final void c() {
        while (true) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty()) {
                return;
            }
            ArrayDeque arrayDeque2 = this.k;
            if (arrayDeque2.isEmpty()) {
                return;
            }
            C2165Uv c2165Uv = (C2165Uv) arrayDeque.poll();
            Objects.requireNonNull(c2165Uv);
            Integer num = (Integer) arrayDeque2.poll();
            Objects.requireNonNull(num);
            try {
                C5701lx0 c5701lx0 = new C5701lx0(this.e, num.intValue());
                if (c2165Uv.b(c5701lx0)) {
                    this.m.add(c5701lx0);
                    OJ2.g(c5701lx0.d).a(new D7(25, this, c5701lx0), this.h);
                } else {
                    c5701lx0.a();
                }
            } catch (MediaCodec.CodecException e) {
                b(1, e.getMessage(), e);
                return;
            }
        }
    }

    public final void d(int i, String str, Throwable th) {
        W30 w30;
        Executor executor;
        synchronized (this.b) {
            w30 = this.q;
            executor = this.r;
        }
        try {
            executor.execute(new RunnableC3221c3(w30, i, str, th));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void e() {
        this.p.getClass();
        this.h.execute(new Z30(this, C0779Hm0.p(), 0));
    }

    public final void f() {
        Surface surface;
        HashSet hashSet;
        if (this.y) {
            this.e.stop();
            this.y = false;
        }
        this.e.release();
        S30 s30 = this.f;
        if (s30 instanceof C5481l40) {
            C5481l40 c5481l40 = (C5481l40) s30;
            synchronized (c5481l40.N) {
                surface = c5481l40.O;
                c5481l40.O = null;
                hashSet = new HashSet(c5481l40.P);
                c5481l40.P.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Surface) it.next()).release();
            }
        }
        i(9);
        this.j.b(null);
    }

    public final void g() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.e.setParameters(bundle);
    }

    public final void h() {
        Surface surface;
        T30 t30;
        Executor executor;
        this.s = D;
        this.t = 0L;
        this.o.clear();
        this.k.clear();
        Iterator it = this.l.iterator();
        while (true) {
            surface = null;
            if (!it.hasNext()) {
                break;
            }
            C2165Uv c2165Uv = (C2165Uv) it.next();
            c2165Uv.d = true;
            C2477Xv c2477Xv = c2165Uv.b;
            if (c2477Xv != null && c2477Xv.O.cancel(true)) {
                c2165Uv.a = null;
                c2165Uv.b = null;
                c2165Uv.c = null;
            }
        }
        this.l.clear();
        this.e.reset();
        this.y = false;
        this.z = false;
        this.A = false;
        this.u = false;
        ScheduledFuture scheduledFuture = this.w;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.w = null;
        }
        C5231k40 c5231k40 = this.x;
        if (c5231k40 != null) {
            c5231k40.i = true;
        }
        C5231k40 c5231k402 = new C5231k40(this);
        this.x = c5231k402;
        this.e.setCallback(c5231k402);
        this.e.configure(this.d, (Surface) null, (MediaCrypto) null, 1);
        S30 s30 = this.f;
        if (s30 instanceof C5481l40) {
            C5481l40 c5481l40 = (C5481l40) s30;
            c5481l40.getClass();
            C5981n40 c5981n40 = (C5981n40) KX.a.b(C5981n40.class);
            synchronized (c5481l40.N) {
                try {
                    if (c5981n40 == null) {
                        if (c5481l40.O == null) {
                            surface = AbstractC3477d40.a();
                            c5481l40.O = surface;
                        }
                        AbstractC3477d40.b(c5481l40.S.e, c5481l40.O);
                    } else {
                        Surface surface2 = c5481l40.O;
                        if (surface2 != null) {
                            c5481l40.P.add(surface2);
                        }
                        surface = c5481l40.S.e.createInputSurface();
                        c5481l40.O = surface;
                    }
                    t30 = c5481l40.Q;
                    executor = c5481l40.R;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (surface == null || t30 == null || executor == null) {
                return;
            }
            try {
                executor.execute(new RunnableC4731i40(3, (C6958qz) t30, surface));
            } catch (RejectedExecutionException unused) {
                String str = c5481l40.S.a;
            }
        }
    }

    public final void i(int i) {
        if (this.C == i) {
            return;
        }
        this.C = i;
    }

    public final void j() {
        S30 s30 = this.f;
        if (s30 instanceof C4480h40) {
            ((C4480h40) s30).a(false);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                arrayList.add(OJ2.g(((C5701lx0) it.next()).d));
            }
            OJ2.i(arrayList).a(new RunnableC2725a40(this, 0), this.h);
            return;
        }
        if (s30 instanceof C5481l40) {
            try {
                this.e.signalEndOfInputStream();
                this.A = true;
            } catch (MediaCodec.CodecException e) {
                b(1, e.getMessage(), e);
            }
        }
    }

    public final void k() {
        this.p.getClass();
        this.h.execute(new Z30(this, C0779Hm0.p(), 1));
    }

    public final void l(Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = this.n;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(OJ2.g(((P30) it.next()).R));
        }
        HashSet hashSet2 = this.m;
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            arrayList.add(OJ2.g(((C5701lx0) it2.next()).d));
        }
        if (!arrayList.isEmpty()) {
            hashSet.size();
            hashSet2.size();
        }
        OJ2.i(arrayList).a(new RunnableC3221c3(this, arrayList, runnable, 10), this.h);
    }
}
