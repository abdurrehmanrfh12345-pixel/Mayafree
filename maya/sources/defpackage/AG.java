package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AG extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ float P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AG(float f, int i) {
        super(3);
        this.O = i;
        this.P = f;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                c cVar = (c) obj;
                TO to = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to.g(cVar) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to.F()) {
                    to.V();
                } else {
                    float k = BU2.k(this.P, 0.0f, 1.0f);
                    if (k > 0.0f) {
                        C9113zb1 c9113zb1 = C9113zb1.b;
                        long j = cVar.b;
                        AbstractC5426kr.a(JZ2.g(d.p(c9113zb1, (JQ.e(j) ? cVar.a.y0(JQ.i(j)) : Float.POSITIVE_INFINITY) * k).k(d.b), EnumC6528pG.Z, 999), to, 0);
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    FillElement fillElement = d.c;
                    to2.b0(199752707);
                    float f = this.P;
                    boolean d = to2.d(f);
                    Object Q = to2.Q();
                    if (d || Q == OO.a) {
                        Q = new C0648Gf1(f);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    FY2.a(fillElement, (InterfaceC0543Ff0) Q, to2, 6);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String h = p13.h(R.string.settings_voice_guardian_apply, new Object[]{String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.P)}, 1))}, to3);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to3, 0, 3072, 122874);
                }
                return C0589Fq2.a;
        }
    }
}
