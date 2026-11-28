package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: Sh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1903Sh1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1903Sh1(int i, List list) {
        super(3);
        this.O = i;
        this.P = list;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String g = p13.g(R.string.toolsui_num_alerts_title, to);
                    C6655pl2 B = C1779Rc1.B();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
                    AbstractC8216w03.a(to, d.f(C9113zb1.b, X51.b));
                    for (TC0 tc0 : this.P) {
                        StringBuilder i = AbstractC1815Rl1.i(tc0.a, ": ");
                        i.append(tc0.b);
                        String sb = i.toString();
                        C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(sb, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    for (String str : this.P) {
                        boolean z = AbstractC8791yJ1.a(str) != null;
                        C1854Rv0 x = z ? M03.x() : MN2.b();
                        to2.b0(1741635661);
                        if (z) {
                            str = p13.h(R.string.settings_safety_wagroups_automatic, new Object[]{str}, to2);
                        }
                        to2.r(false);
                        P03.a(x, str, null, null, 0L, null, to2, 0, 60);
                    }
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    Iterator it = this.P.iterator();
                    while (it.hasNext()) {
                        P03.a(MN2.b(), (String) it.next(), null, null, 0L, null, to3, 0, 60);
                    }
                }
                return C0589Fq2.a;
        }
    }
}
