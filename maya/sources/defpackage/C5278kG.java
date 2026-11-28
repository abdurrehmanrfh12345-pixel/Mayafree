package defpackage;

import androidx.compose.material3.a;

/* renamed from: kG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5278kG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ InterfaceC0959Jf0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C0745Hd2 U;
    public final /* synthetic */ C7121rd1 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5278kG(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, boolean z2, C0745Hd2 c0745Hd2, C7121rd1 c7121rd1, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = z;
        this.Q = interfaceC0543Ff0;
        this.R = interfaceC0216Cb1;
        this.S = interfaceC0959Jf0;
        this.T = z2;
        this.U = c0745Hd2;
        this.V = c7121rd1;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.W | 1);
                C0745Hd2 c0745Hd2 = this.U;
                C7121rd1 c7121rd1 = this.V;
                AbstractC6028nG.h(this.P, this.Q, this.R, this.S, this.T, c0745Hd2, c7121rd1, (TO) obj, h, this.X);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.W | 1);
                C0745Hd2 c0745Hd22 = this.U;
                C7121rd1 c7121rd12 = this.V;
                AbstractC6028nG.h(this.P, this.Q, this.R, this.S, this.T, c0745Hd22, c7121rd12, (TO) obj, h2, this.X);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.W | 1);
                C0745Hd2 c0745Hd23 = this.U;
                C7121rd1 c7121rd13 = this.V;
                a.a(this.P, this.Q, this.R, this.S, this.T, c0745Hd23, c7121rd13, (TO) obj, h3, this.X);
                return C0589Fq2.a;
        }
    }
}
