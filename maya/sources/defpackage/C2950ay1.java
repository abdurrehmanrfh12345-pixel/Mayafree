package defpackage;

import android.net.Network;

/* renamed from: ay1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2950ay1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ Network S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2950ay1(C0204By1 c0204By1, Network network, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = network;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2950ay1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2950ay1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Network network;
        LX2.c(obj);
        boolean z = this.R.C;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            return c0589Fq2;
        }
        C0204By1 c0204By1 = this.R;
        if (c0204By1.E != null && c0204By1.F && (network = c0204By1.M) != null && !TX2.b(this.S, network)) {
            this.R.getClass();
            C0204By1.S("network changed: redial");
            this.R.n("network changed");
        }
        C0204By1 c0204By12 = this.R;
        if (c0204By12.E == null) {
            c0204By12.H = 0;
            InterfaceC1974Sz0 interfaceC1974Sz0 = c0204By12.I;
            if (interfaceC1974Sz0 != null) {
                interfaceC1974Sz0.g(null);
            }
            C0204By1 c0204By13 = this.R;
            c0204By13.I = null;
            if (((C2379Ww1) c0204By13.b.getValue()).a == 7) {
                M92 m92 = this.R.b;
                C2379Ww1 c2379Ww1 = new C2379Ww1(5, 6, 0L, null);
                m92.getClass();
                m92.j(null, c2379Ww1);
            }
            this.R.o("network");
        }
        return c0589Fq2;
    }
}
