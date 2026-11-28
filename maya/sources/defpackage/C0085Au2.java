package defpackage;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Au2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0085Au2 extends AbstractC3195bx {
    public boolean a = true;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ C2165Uv c;
    public final /* synthetic */ C4083fU1 d;

    public C0085Au2(AtomicBoolean atomicBoolean, C2165Uv c2165Uv, C4083fU1 c4083fU1) {
        this.b = atomicBoolean;
        this.c = c2165Uv;
        this.d = c4083fU1;
    }

    @Override // defpackage.AbstractC3195bx
    public final void b(InterfaceC4197fx interfaceC4197fx) {
        Object obj;
        if (this.a) {
            this.a = false;
            interfaceC4197fx.e();
            SystemClock.uptimeMillis();
            SystemClock.elapsedRealtime();
        }
        AtomicBoolean atomicBoolean = this.b;
        if (atomicBoolean.get() || (obj = interfaceC4197fx.d().a.get("androidx.camera.video.VideoCapture.streamUpdate")) == null) {
            return;
        }
        int intValue = ((Integer) obj).intValue();
        C2165Uv c2165Uv = this.c;
        if (intValue == c2165Uv.hashCode() && c2165Uv.b(null) && !atomicBoolean.getAndSet(true)) {
            AbstractC7102rY2.n().execute(new RunnableC3154bm2(3, this, this.d));
        }
    }
}
