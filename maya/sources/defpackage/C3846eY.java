package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@InterfaceC9129zf1("dialog")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LeY;", "LAf1;", "LdY;", "<init>", "()V", "navigation-compose_release"}, k = 1, mv = {1, 8, 0})
/* renamed from: eY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3846eY extends AbstractC0024Af1 {
    @Override // defpackage.AbstractC0024Af1
    public final AbstractC3876ef1 a() {
        return new C3596dY(this, SM.a);
    }

    @Override // defpackage.AbstractC0024Af1
    public final void d(List list, C6380of1 c6380of1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((C1995Te1) it.next());
        }
    }

    @Override // defpackage.AbstractC0024Af1
    public final void e(C1995Te1 c1995Te1, boolean z) {
        b().e(c1995Te1, z);
        int O = SK.O((Iterable) b().f.N.getValue(), c1995Te1);
        int i = 0;
        for (Object obj : (Iterable) b().f.N.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            C1995Te1 c1995Te12 = (C1995Te1) obj;
            if (i > O) {
                b().b(c1995Te12);
            }
            i = i2;
        }
    }
}
