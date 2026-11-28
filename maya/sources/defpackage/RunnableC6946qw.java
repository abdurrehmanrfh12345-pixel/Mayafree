package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.work.impl.WorkDatabase;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: qw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC6946qw implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ RunnableC6946qw(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
        this.R = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.R;
        Object obj2 = this.Q;
        Object obj3 = this.P;
        Object obj4 = this.O;
        switch (this.N) {
            case 0:
                C8945yw c8945yw = (C8945yw) obj4;
                C7707tz c7707tz = (C7707tz) obj3;
                c8945yw.c0.remove(c7707tz);
                InterfaceFutureC8790yJ0 z = c8945yw.z(c7707tz);
                AbstractC4842iW abstractC4842iW = (AbstractC4842iW) obj2;
                abstractC4842iW.a();
                OJ2.i(Arrays.asList(z, OJ2.g(abstractC4842iW.e))).a((Runnable) obj, AbstractC7102rY2.k());
                return;
            case 1:
                ((CameraCaptureSession.CaptureCallback) ((C5946mw) obj4).b).onCaptureCompleted((CameraCaptureSession) obj3, (CaptureRequest) obj2, (TotalCaptureResult) obj);
                return;
            case 2:
                ((CameraCaptureSession.CaptureCallback) ((C5946mw) obj4).b).onCaptureProgressed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureResult) obj);
                return;
            case 3:
                ((CameraCaptureSession.CaptureCallback) ((C5946mw) obj4).b).onCaptureFailed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureFailure) obj);
                return;
            case 4:
                V10 v10 = (V10) obj3;
                UG ug = (UG) obj2;
                C2165Uv c2165Uv = (C2165Uv) obj;
                C3087bW c3087bW = (C3087bW) obj4;
                c3087bW.getClass();
                try {
                    c3087bW.a.l(v10, ug);
                    c2165Uv.b(null);
                    return;
                } catch (RuntimeException e) {
                    c2165Uv.c(e);
                    return;
                }
            case 5:
                ((C3680dt0) obj4).H((C1476Oe2) obj3, (Executor) obj2, (InterfaceC3430ct0) obj);
                return;
            case 6:
                List list = (List) obj4;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((FO1) it.next()).a(((SE2) obj3).a);
                }
                JO1.b((C7063rP) obj2, (WorkDatabase) obj, list);
                return;
            default:
                C9154zl2 c9154zl2 = (C9154zl2) obj4;
                C6958qz c6958qz = c9154zl2.l;
                if (c6958qz != null) {
                    c6958qz.c();
                    c9154zl2.l = null;
                }
                ((Surface) obj3).release();
                if (c9154zl2.g == ((InterfaceFutureC8790yJ0) obj2)) {
                    c9154zl2.g = null;
                }
                if (c9154zl2.h == ((C5373kd2) obj)) {
                    c9154zl2.h = null;
                    return;
                }
                return;
        }
    }
}
