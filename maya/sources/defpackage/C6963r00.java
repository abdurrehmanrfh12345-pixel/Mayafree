package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: r00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6963r00 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6963r00(int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(3);
        this.O = i;
        this.P = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                long j = ((C7891ui1) obj3).a;
                this.P.l(new C7891ui1(((OA1) obj2).c));
                return C0589Fq2.a;
            case 1:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    List list = GU1.c;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        AU1 d = GU1.d((String) it.next());
                        if (d != null) {
                            arrayList.add(d);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        AU1 au1 = (AU1) it2.next();
                        AbstractC6028nG.d(false, new C5982n41(26, (C5926mr) this.P, au1), AbstractC1416Np2.o(-1764508038, to, new MW1(au1, 0)), null, false, AbstractC1416Np2.o(-634654057, to, new MW1(au1, 1)), null, null, null, null, null, null, to, 196998, 0, 4056);
                    }
                }
                return C0589Fq2.a;
            case 2:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2842aX1.f(0, to2, p13.g(R.string.settings_core_search_suggested, to2));
                    AbstractC6617pc0.a(null, AbstractC3385ci.g(8), null, 0, 0, null, AbstractC1416Np2.o(-1294511231, to2, new C6963r00(1, (C5926mr) this.P)), to2, 1572912, 61);
                    AbstractC8216w03.a(to2, d.f(C9113zb1.b, 18));
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj2;
                ((Number) obj3).intValue();
                to3.b0(-1608161351);
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.P;
                boolean g = to3.g(interfaceC0543Ff0);
                Object Q = to3.Q();
                if (g || Q == OO.a) {
                    Q = new OQ(interfaceC0543Ff0);
                    to3.l0(Q);
                }
                OQ oq = (OQ) Q;
                to3.r(false);
                return oq;
        }
    }
}
