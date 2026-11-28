package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class IC1 implements InterfaceC9036zI0 {
    public static final IC1 V = new IC1();
    public int N;
    public int O;
    public Handler R;
    public boolean P = true;
    public boolean Q = true;
    public final BI0 S = new BI0(this);
    public final WB1 T = new WB1(this, 1);
    public final C0123Be0 U = new C0123Be0(this, 21);

    public final void c() {
        int i = this.O + 1;
        this.O = i;
        if (i == 1) {
            if (!this.P) {
                this.R.removeCallbacks(this.T);
            } else {
                this.S.d(EnumC5787mI0.ON_RESUME);
                this.P = false;
            }
        }
    }

    @Override // defpackage.InterfaceC9036zI0
    public final BI0 f() {
        return this.S;
    }
}
