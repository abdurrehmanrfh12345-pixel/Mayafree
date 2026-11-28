package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Xw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2484Xw2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ C6986r52 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ C1727Qp1 V;
    public final /* synthetic */ C6675pq2 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ C6986r52 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ List d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2484Xw2(boolean z, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, AS as, C6453ox2 c6453ox2, C1727Qp1 c1727Qp1, C6675pq2 c6675pq2, Context context, C6986r52 c6986r522, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, ArrayList arrayList) {
        super(2);
        this.O = z;
        this.P = c6986r52;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = as;
        this.U = c6453ox2;
        this.V = c1727Qp1;
        this.W = c6675pq2;
        this.X = context;
        this.Y = c6986r522;
        this.Z = interfaceC1367Nd14;
        this.a0 = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
        this.c0 = interfaceC1367Nd17;
        this.d0 = arrayList;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                boolean z = this.O;
                InterfaceC7329sT interfaceC7329sT = this.T;
                if (z) {
                    to.b0(760618448);
                    boolean z2 = !((Boolean) this.S.getValue()).booleanValue() && (this.P.isEmpty() ^ true);
                    AS as = (AS) interfaceC7329sT;
                    C6453ox2 c6453ox2 = (C6453ox2) this.U;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.S;
                    RX2.c(new C2571Ys1(as, interfaceC1367Nd12, c6453ox2, this.V, this.W, this.P, this.X, this.Y, this.R, this.Z, this.a0), null, z2, null, null, null, null, null, null, AbstractC1416Np2.o(-735667409, to, new C1689Qg(interfaceC1367Nd12, 25)), to, 805306368, 506);
                    to.r(false);
                } else {
                    to.b0(762237795);
                    boolean booleanValue = true ^ ((Boolean) this.b0.getValue()).booleanValue();
                    AS as2 = (AS) interfaceC7329sT;
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.b0;
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.a0;
                    Context context = this.X;
                    C6675pq2 c6675pq2 = this.W;
                    C6986r52 c6986r52 = this.P;
                    C6986r52 c6986r522 = this.Y;
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.c0;
                    RX2.c(new C1585Pg(as2, interfaceC1367Nd13, interfaceC1367Nd14, context, c6675pq2, c6986r52, c6986r522, interfaceC1367Nd15, 14), null, booleanValue, null, null, null, null, null, null, AbstractC1416Np2.o(2077085071, to, new C8131vg(this.d0, (Object) interfaceC1367Nd13, (Object) interfaceC1367Nd15, 25)), to, 805306368, 506);
                    to.r(false);
                }
            } else {
                to.b0(760303271);
                boolean p = true ^ AbstractC2396Xa2.p((String) this.R.getValue());
                to.b0(-945302728);
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = new C2544Yl2(interfaceC1367Nd1, 8);
                    to.l0(Q);
                }
                to.r(false);
                RX2.c((InterfaceC0439Ef0) Q, null, p, null, null, null, null, null, null, AbstractC6560pO.j, to, 805306374, 506);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }
}
