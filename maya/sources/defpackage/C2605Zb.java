package defpackage;

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.LinkedHashMap;

/* renamed from: Zb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2605Zb extends AbstractC8799yL1 implements II1, InterfaceC8299wL1 {
    public final boolean P;
    public final float Q;
    public final J92 R;
    public final J92 S;
    public final ViewGroup T;
    public C8049vL1 U;
    public final C3419cq1 V;
    public final C3419cq1 W;
    public long X;
    public int Y;
    public final C8461x Z;

    public C2605Zb(boolean z, float f, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, ViewGroup viewGroup) {
        super(interfaceC1367Nd12, z);
        this.P = z;
        this.Q = f;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = viewGroup;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.V = AbstractC6217o03.g(null, c7562tO2);
        this.W = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
        this.X = 0L;
        this.Y = -1;
        this.Z = new C8461x(this, 5);
    }

    @Override // defpackage.II1
    public final void b() {
    }

    @Override // defpackage.II1
    public final void c() {
        C8049vL1 c8049vL1 = this.U;
        if (c8049vL1 != null) {
            p0();
            C7700tx0 c7700tx0 = c8049vL1.Q;
            C8549xL1 c8549xL1 = (C8549xL1) ((LinkedHashMap) c7700tx0.O).get(this);
            if (c8549xL1 != null) {
                c8549xL1.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c7700tx0.O;
                C8549xL1 c8549xL12 = (C8549xL1) linkedHashMap.get(this);
                if (c8549xL12 != null) {
                }
                linkedHashMap.remove(this);
                c8049vL1.P.add(c8549xL1);
            }
        }
    }

    @Override // defpackage.II1
    public final void d() {
        C8049vL1 c8049vL1 = this.U;
        if (c8049vL1 != null) {
            p0();
            C7700tx0 c7700tx0 = c8049vL1.Q;
            C8549xL1 c8549xL1 = (C8549xL1) ((LinkedHashMap) c7700tx0.O).get(this);
            if (c8549xL1 != null) {
                c8549xL1.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c7700tx0.O;
                C8549xL1 c8549xL12 = (C8549xL1) linkedHashMap.get(this);
                if (c8549xL12 != null) {
                }
                linkedHashMap.remove(this);
                c8049vL1.P.add(c8549xL1);
            }
        }
    }

    @Override // defpackage.InterfaceC0195Bw0
    public final void e(WD0 wd0) {
        int T;
        float B;
        this.X = wd0.N.d();
        float f = this.Q;
        if (Float.isNaN(f)) {
            T = AbstractC4078fT0.e(AbstractC7549tL1.a(wd0, this.P, wd0.N.d()));
        } else {
            T = wd0.N.T(f);
        }
        this.Y = T;
        long j = ((ZK) this.R.getValue()).a;
        float f2 = ((C5300kL1) this.S.getValue()).d;
        wd0.b();
        if (Float.isNaN(f)) {
            B = AbstractC7549tL1.a(wd0, this.N, wd0.N.d());
        } else {
            B = wd0.B(f);
        }
        this.O.j(wd0, B, j);
        InterfaceC2489Xy t = wd0.N.O.t();
        ((Boolean) this.W.getValue()).booleanValue();
        C8549xL1 c8549xL1 = (C8549xL1) this.V.getValue();
        if (c8549xL1 != null) {
            c8549xL1.e(f2, wd0.N.d(), j);
            Canvas canvas = I9.a;
            c8549xL1.draw(((H9) t).a);
        }
    }

    @Override // defpackage.InterfaceC8299wL1
    public final void p0() {
        this.V.setValue(null);
    }
}
