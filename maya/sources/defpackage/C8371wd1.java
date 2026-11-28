package defpackage;

import java.util.NoSuchElementException;

/* renamed from: wd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8371wd1 extends C8314wP0 implements SA0 {
    public final C4934it1 P;
    public Object Q;

    public C8371wd1(C4934it1 c4934it1, Object obj, Object obj2) {
        super(obj, obj2);
        this.P = c4934it1;
        this.Q = obj2;
    }

    @Override // defpackage.C8314wP0, java.util.Map.Entry
    public final Object getValue() {
        return this.Q;
    }

    @Override // defpackage.C8314wP0, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.Q;
        this.Q = obj;
        C4434gt1 c4434gt1 = (C4434gt1) this.P.O;
        C4183ft1 c4183ft1 = c4434gt1.Q;
        Object obj3 = this.N;
        if (c4183ft1.containsKey(obj3)) {
            boolean z = c4434gt1.P;
            if (!z) {
                c4183ft1.put(obj3, obj);
            } else {
                if (!z) {
                    throw new NoSuchElementException();
                }
                AbstractC6671pp2 abstractC6671pp2 = c4434gt1.N[c4434gt1.O];
                Object obj4 = abstractC6671pp2.N[abstractC6671pp2.P];
                c4183ft1.put(obj3, obj);
                c4434gt1.c(obj4 != null ? obj4.hashCode() : 0, c4183ft1.P, obj4, 0);
            }
            c4434gt1.T = c4183ft1.R;
        }
        return obj2;
    }
}
