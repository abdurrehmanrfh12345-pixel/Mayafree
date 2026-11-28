package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;

/* renamed from: ac, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2860ac extends CL1 implements InterfaceC8299wL1 {
    public C8049vL1 k0;
    public C8549xL1 l0;

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        C8049vL1 c8049vL1 = this.k0;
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

    @Override // defpackage.CL1
    public final void Q0(SB1 sb1, long j, float f) {
        C8049vL1 c8049vL1 = this.k0;
        if (c8049vL1 == null) {
            c8049vL1 = HL1.a(HL1.b((View) AbstractC8216w03.b(this, AndroidCompositionLocals_androidKt.f)));
            this.k0 = c8049vL1;
        }
        C8549xL1 a = c8049vL1.a(this);
        a.b(sb1, this.b0, j, AbstractC4078fT0.e(f), this.d0.a(), ((C5300kL1) this.e0.a()).d, new C8461x(this, 6));
        this.l0 = a;
        AbstractC4044fK2.d(this);
    }

    @Override // defpackage.CL1
    public final void R0(InterfaceC2712a10 interfaceC2712a10) {
        InterfaceC2489Xy t = interfaceC2712a10.F().t();
        C8549xL1 c8549xL1 = this.l0;
        if (c8549xL1 != null) {
            c8549xL1.e(((C5300kL1) this.e0.a()).d, this.h0, this.d0.a());
            Canvas canvas = I9.a;
            c8549xL1.draw(((H9) t).a);
        }
    }

    @Override // defpackage.CL1
    public final void T0(SB1 sb1) {
        C8549xL1 c8549xL1 = this.l0;
        if (c8549xL1 != null) {
            c8549xL1.d();
        }
    }

    @Override // defpackage.InterfaceC8299wL1
    public final void p0() {
        this.l0 = null;
        AbstractC4044fK2.d(this);
    }
}
