package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Set;

/* renamed from: zF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9026zF2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AF2 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9026zF2(AF2 af2, InterfaceC0959Jf0 interfaceC0959Jf0, int i) {
        super(2);
        this.O = i;
        this.P = af2;
        this.Q = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    AndroidCompositionLocals_androidKt.a(this.P.N, this.Q, to, 0);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AF2 af2 = this.P;
                    Object tag = af2.N.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof PA0) || (tag instanceof UA0)) ? (Set) tag : null;
                    C4105fa c4105fa = af2.N;
                    if (set == null) {
                        Object parent = c4105fa.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof PA0) && !(tag2 instanceof UA0))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(to2.c);
                        to2.p = true;
                        to2.B = true;
                        to2.c.e();
                        to2.G.e();
                        C6721q12 c6721q12 = to2.H;
                        C6221o12 c6221o12 = c6721q12.a;
                        c6721q12.e = c6221o12.V;
                        c6721q12.f = c6221o12.W;
                    }
                    boolean i = to2.i(af2);
                    Object Q = to2.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (i || Q == c0767Hj0) {
                        Q = new C8526xF2(af2, null);
                        to2.l0(Q);
                    }
                    AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q, c4105fa);
                    boolean i2 = to2.i(af2);
                    Object Q2 = to2.Q();
                    if (i2 || Q2 == c0767Hj0) {
                        Q2 = new C8776yF2(af2, null);
                        to2.l0(Q2);
                    }
                    AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q2, c4105fa);
                    AbstractC8466x03.a(AbstractC0927Ix0.a.a(set), AbstractC1416Np2.o(-1193460702, to2, new C9026zF2(af2, this.Q, 0)), to2, 56);
                }
                return C0589Fq2.a;
        }
    }
}
