package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: lw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5699lw2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ C6675pq2 T;
    public final /* synthetic */ IW1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ C3233c6 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC0439Ef0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5699lw2(boolean z, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C6675pq2 c6675pq2, IW1 iw1, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, C3233c6 c3233c6, InterfaceC1367Nd1 interfaceC1367Nd19, C3417cq c3417cq) {
        super(0);
        this.O = z;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = c6675pq2;
        this.U = iw1;
        this.V = context;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
        this.Y = interfaceC1367Nd16;
        this.Z = interfaceC1367Nd17;
        this.a0 = interfaceC1367Nd18;
        this.b0 = c3233c6;
        this.c0 = interfaceC1367Nd19;
        this.d0 = c3417cq;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        InterfaceC7329sT interfaceC7329sT = this.P;
        boolean z = this.O;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        if (z) {
            ArrayList arrayList = AbstractC1444Nw2.a;
            interfaceC1367Nd1.setValue(null);
            AbstractC1444Nw2.i((AS) interfaceC7329sT, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, true);
        } else {
            ArrayList arrayList2 = AbstractC1444Nw2.a;
            this.a0.setValue(Boolean.TRUE);
            interfaceC1367Nd1.setValue(null);
            C3417cq c3417cq = (C3417cq) this.d0;
            KX2.d(interfaceC7329sT, null, 0, new C5449kw2(this.U, this.T, this.W, this.V, this.b0, this.X, this.c0, this.a0, this.Q, this.O, (AS) interfaceC7329sT, c3417cq, this.Z, null), 3);
        }
        return C0589Fq2.a;
    }
}
