package defpackage;

import android.hardware.camera2.CameraAccessException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* renamed from: tw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7695tw implements InterfaceC2310Wf0 {
    public final /* synthetic */ C8945yw N;

    public /* synthetic */ C7695tw(C8945yw c8945yw) {
        this.N = c8945yw;
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        C8945yw c8945yw = this.N;
        if (c8945yw.a0.N == 2 && c8945yw.m0 == 4) {
            this.N.C(5);
        }
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        C4836iU1 c4836iU1;
        if (!(th instanceof C4591hW)) {
            if (th instanceof CancellationException) {
                this.N.toString();
                return;
            }
            if (this.N.m0 == 4) {
                this.N.D(4, new C2121Uk(4, th), true);
            }
            if (th instanceof CameraAccessException) {
                C8945yw c8945yw = this.N;
                th.getMessage();
                c8945yw.toString();
                return;
            } else {
                if (th instanceof TimeoutException) {
                    String str = this.N.U.a;
                    return;
                }
                return;
            }
        }
        C8945yw c8945yw2 = this.N;
        AbstractC4842iW abstractC4842iW = ((C4591hW) th).N;
        Iterator it = c8945yw2.N.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                c4836iU1 = null;
                break;
            } else {
                c4836iU1 = (C4836iU1) it.next();
                if (c4836iU1.b().contains(abstractC4842iW)) {
                    break;
                }
            }
        }
        if (c4836iU1 != null) {
            C8945yw c8945yw3 = this.N;
            c8945yw3.getClass();
            ScheduledExecutorServiceC3653dm0 n = AbstractC7102rY2.n();
            List list = c4836iU1.e;
            if (list.isEmpty()) {
                return;
            }
            InterfaceC4334gU1 interfaceC4334gU1 = (InterfaceC4334gU1) list.get(0);
            new Throwable();
            c8945yw3.toString();
            n.execute(new Q9(interfaceC4334gU1, c4836iU1));
        }
    }
}
