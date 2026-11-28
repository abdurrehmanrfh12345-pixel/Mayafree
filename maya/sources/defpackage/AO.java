package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

@InterfaceC9129zf1("composable")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LAO;", "LAf1;", "LzO;", "<init>", "()V", "navigation-compose_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class AO extends AbstractC0024Af1 {
    public final C3419cq1 c = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);

    @Override // defpackage.AbstractC0024Af1
    public final AbstractC3876ef1 a() {
        return new C9059zO(this, OM.a);
    }

    @Override // defpackage.AbstractC0024Af1
    public final void d(List list, C6380of1 c6380of1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1995Te1 c1995Te1 = (C1995Te1) it.next();
            C2307We1 b = b();
            M92 m92 = b.c;
            Iterable iterable = (Iterable) m92.getValue();
            boolean z = iterable instanceof Collection;
            ME1 me1 = b.e;
            if (!z || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((C1995Te1) it2.next()) == c1995Te1) {
                        Iterable iterable2 = (Iterable) me1.N.getValue();
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it3 = iterable2.iterator();
                            while (it3.hasNext()) {
                                if (((C1995Te1) it3.next()) == c1995Te1) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            C1995Te1 c1995Te12 = (C1995Te1) SK.T((List) me1.N.getValue());
            if (c1995Te12 != null) {
                m92.j(null, AbstractC7835uU1.g((Set) m92.getValue(), c1995Te12));
            }
            m92.j(null, AbstractC7835uU1.g((Set) m92.getValue(), c1995Te1));
            b.f(c1995Te1);
        }
        this.c.setValue(Boolean.FALSE);
    }

    @Override // defpackage.AbstractC0024Af1
    public final void e(C1995Te1 c1995Te1, boolean z) {
        b().e(c1995Te1, z);
        this.c.setValue(Boolean.TRUE);
    }
}
