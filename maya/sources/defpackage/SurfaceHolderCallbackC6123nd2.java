package defpackage;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Objects;

/* renamed from: nd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SurfaceHolderCallbackC6123nd2 implements SurfaceHolder.Callback {
    public Size N;
    public C5373kd2 O;
    public C5373kd2 P;
    public C6958qz Q;
    public Size R;
    public boolean S = false;
    public boolean T = false;
    public final /* synthetic */ C6373od2 U;

    public SurfaceHolderCallbackC6123nd2(C6373od2 c6373od2) {
        this.U = c6373od2;
    }

    public final boolean a() {
        C6373od2 c6373od2 = this.U;
        Surface surface = c6373od2.e.getHolder().getSurface();
        if (this.S || this.O == null || !Objects.equals(this.N, this.R)) {
            return false;
        }
        C6958qz c6958qz = this.Q;
        C5373kd2 c5373kd2 = this.O;
        Objects.requireNonNull(c5373kd2);
        c5373kd2.b(surface, RQ2.c(c6373od2.e.getContext()), new C1653Px(c6958qz, 4));
        this.S = true;
        c6373od2.d = true;
        c6373od2.f();
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.R = new Size(i2, i3);
        a();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C5373kd2 c5373kd2;
        if (!this.T || (c5373kd2 = this.P) == null) {
            return;
        }
        c5373kd2.d();
        c5373kd2.i.b(null);
        this.P = null;
        this.T = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (this.S) {
            C5373kd2 c5373kd2 = this.O;
            if (c5373kd2 != null) {
                Objects.toString(c5373kd2);
                this.O.k.a();
            }
        } else {
            C5373kd2 c5373kd22 = this.O;
            if (c5373kd22 != null) {
                Objects.toString(c5373kd22);
                this.O.d();
            }
        }
        this.T = true;
        C5373kd2 c5373kd23 = this.O;
        if (c5373kd23 != null) {
            this.P = c5373kd23;
        }
        this.S = false;
        this.O = null;
        this.Q = null;
        this.R = null;
        this.N = null;
    }
}
