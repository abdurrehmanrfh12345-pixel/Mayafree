package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.Surface;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class HO implements ScrollCaptureCallback {
    public final C7581tT1 a;
    public final C0099Ay0 b;
    public final SP1 c;
    public final AS d;
    public final C0787Ho0 e;

    public HO(C7581tT1 c7581tT1, C0099Ay0 c0099Ay0, AS as, SP1 sp1) {
        this.a = c7581tT1;
        this.b = c0099Ay0;
        this.c = sp1;
        this.d = new AS(as.N.I(C5850mY.O));
        this.e = new C0787Ho0(c0099Ay0.b(), new GO(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(HO ho, ScrollCaptureSession scrollCaptureSession, C0099Ay0 c0099Ay0, CS cs) {
        FO fo;
        EnumC7579tT enumC7579tT;
        int i;
        int i2;
        int i3;
        EG eg;
        HO ho2;
        ScrollCaptureSession scrollCaptureSession2;
        int i4;
        int i5;
        int l;
        int l2;
        Surface surface;
        Surface surface2;
        BlendMode blendMode;
        Surface surface3;
        ho.getClass();
        if (cs instanceof FO) {
            fo = (FO) cs;
            int i6 = fo.X;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                fo.X = i6 - Integer.MIN_VALUE;
                Object obj = fo.V;
                enumC7579tT = EnumC7579tT.N;
                i = fo.X;
                if (i != 0) {
                    LX2.c(obj);
                    i2 = c0099Ay0.b;
                    C0787Ho0 c0787Ho0 = ho.e;
                    fo.Q = ho;
                    fo.R = scrollCaptureSession;
                    fo.S = c0099Ay0;
                    fo.T = i2;
                    i3 = c0099Ay0.d;
                    fo.U = i3;
                    fo.X = 1;
                    if (i2 > i3) {
                        c0787Ho0.getClass();
                        throw new IllegalArgumentException(("Expected min=" + i2 + " ≤ max=" + i3).toString());
                    }
                    int i7 = i3 - i2;
                    int i8 = c0787Ho0.a;
                    if (i7 > i8) {
                        throw new IllegalArgumentException(AbstractC3637di0.k(i7, i8, "Expected range (", ") to be ≤ viewportSize=").toString());
                    }
                    float f = i2;
                    float f2 = c0787Ho0.b;
                    Object obj2 = C0589Fq2.a;
                    if (f < f2 || i3 > i8 + f2) {
                        Object b = c0787Ho0.b((f < f2 ? i2 : i3 - i8) - f2, fo);
                        if (b != enumC7579tT) {
                            b = obj2;
                        }
                        if (b == enumC7579tT) {
                            obj2 = b;
                        }
                    }
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i5 = fo.U;
                        i4 = fo.T;
                        c0099Ay0 = fo.S;
                        scrollCaptureSession2 = M9.f(fo.R);
                        ho2 = fo.Q;
                        LX2.c(obj);
                        C0787Ho0 c0787Ho02 = ho2.e;
                        l = BU2.l(i4 - AbstractC4078fT0.e(c0787Ho02.b), 0, c0787Ho02.a);
                        C0787Ho0 c0787Ho03 = ho2.e;
                        l2 = BU2.l(i5 - AbstractC4078fT0.e(c0787Ho03.b), 0, c0787Ho03.a);
                        int i9 = c0099Ay0.a;
                        if (l != l2) {
                            return C0099Ay0.e;
                        }
                        AbstractC8883yg1 c = ho2.a.c();
                        if (c == null) {
                            throw new IllegalStateException("Could not find coordinator for semantics node.".toString());
                        }
                        surface = scrollCaptureSession2.getSurface();
                        Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
                        try {
                            blendMode = BlendMode.CLEAR;
                            lockHardwareCanvas.drawColor(0, blendMode);
                            Canvas canvas = I9.a;
                            H9 h9 = new H9();
                            h9.a = lockHardwareCanvas;
                            h9.f(-i9, -l);
                            c.R0(h9, null);
                            surface3 = scrollCaptureSession2.getSurface();
                            surface3.unlockCanvasAndPost(lockHardwareCanvas);
                            int e = AbstractC4078fT0.e(ho2.e.b);
                            return new C0099Ay0(i9, l + e, c0099Ay0.c, l2 + e);
                        } catch (Throwable th) {
                            surface2 = scrollCaptureSession2.getSurface();
                            surface2.unlockCanvasAndPost(lockHardwareCanvas);
                            throw th;
                        }
                    }
                    int i10 = fo.U;
                    int i11 = fo.T;
                    c0099Ay0 = fo.S;
                    ScrollCaptureSession f3 = M9.f(fo.R);
                    HO ho3 = fo.Q;
                    LX2.c(obj);
                    i3 = i10;
                    i2 = i11;
                    scrollCaptureSession = f3;
                    ho = ho3;
                }
                eg = EG.j0;
                fo.Q = ho;
                fo.R = scrollCaptureSession;
                fo.S = c0099Ay0;
                fo.T = i2;
                fo.U = i3;
                fo.X = 2;
                if (AbstractC7542tJ2.f(fo.O).z(eg, fo) != enumC7579tT) {
                    return enumC7579tT;
                }
                ho2 = ho;
                scrollCaptureSession2 = scrollCaptureSession;
                i4 = i2;
                i5 = i3;
                C0787Ho0 c0787Ho022 = ho2.e;
                l = BU2.l(i4 - AbstractC4078fT0.e(c0787Ho022.b), 0, c0787Ho022.a);
                C0787Ho0 c0787Ho032 = ho2.e;
                l2 = BU2.l(i5 - AbstractC4078fT0.e(c0787Ho032.b), 0, c0787Ho032.a);
                int i92 = c0099Ay0.a;
                if (l != l2) {
                }
            }
        }
        fo = new FO(ho, cs);
        Object obj3 = fo.V;
        enumC7579tT = EnumC7579tT.N;
        i = fo.X;
        if (i != 0) {
        }
        eg = EG.j0;
        fo.Q = ho;
        fo.R = scrollCaptureSession;
        fo.S = c0099Ay0;
        fo.T = i2;
        fo.U = i3;
        fo.X = 2;
        if (AbstractC7542tJ2.f(fo.O).z(eg, fo) != enumC7579tT) {
        }
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        KX2.d(this.d, C0652Gg1.O, 0, new DO(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        F82 d = KX2.d(this.d, null, 0, new EO(this, scrollCaptureSession, rect, consumer, null), 3);
        d.V(new I(cancellationSignal, 17));
        cancellationSignal.setOnCancelListener(new IO(d, 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(VU2.e(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.e.b = 0.0f;
        SP1 sp1 = this.c;
        sp1.a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
