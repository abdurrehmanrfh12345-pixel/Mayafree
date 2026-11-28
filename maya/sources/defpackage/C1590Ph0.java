package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: Ph0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1590Ph0 implements VT1 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ C1590Ph0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new C1486Oh0(this);
            case 1:
                List n = XT1.n((VT1) this.b);
                XK.v(n, (Comparator) this.c);
                return n.iterator();
            default:
                return new C2394Xa0(this);
        }
    }
}
