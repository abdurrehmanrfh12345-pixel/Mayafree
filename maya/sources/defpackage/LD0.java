package defpackage;

import com.getmaya.android.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class LD0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LD0(int i, List list) {
        super(2);
        this.O = i;
        this.P = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    List list = this.P;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) list.get(i);
                        int i2 = to.P;
                        KO.f.getClass();
                        C8429ws c8429ws = JO.c;
                        if (!(to.a instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c8429ws);
                        } else {
                            to.o0();
                        }
                        C6060nO c6060nO = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                            AbstractC4244g8.n(i2, to, i2, c6060nO);
                        }
                        interfaceC0959Jf0.j(to, 0);
                        to.r(true);
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    List list2 = this.P;
                    int i3 = 0;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if ((!((VF0) it.next()).k.a()) && (i3 = i3 + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_leads_filter_open, new Object[]{String.valueOf(i3)}, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    String str = (String) SK.M(this.P);
                    if (str == null) {
                        str = "Plant A Reports";
                    }
                    AbstractC2020Tk2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
