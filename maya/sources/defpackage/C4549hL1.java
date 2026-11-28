package defpackage;

/* renamed from: hL1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4549hL1 extends AbstractC2706a0 {
    public int P;
    public int Q;
    public final /* synthetic */ C4800iL1 R;

    public C4549hL1(C4800iL1 c4800iL1) {
        this.R = c4800iL1;
        this.P = c4800iL1.d();
        this.Q = c4800iL1.P;
    }

    @Override // defpackage.AbstractC2706a0
    public final void a() {
        int i = this.P;
        if (i == 0) {
            this.N = 3;
            return;
        }
        C4800iL1 c4800iL1 = this.R;
        Object[] objArr = c4800iL1.N;
        int i2 = this.Q;
        this.O = objArr[i2];
        this.N = 1;
        this.Q = (i2 + 1) % c4800iL1.O;
        this.P = i - 1;
    }
}
