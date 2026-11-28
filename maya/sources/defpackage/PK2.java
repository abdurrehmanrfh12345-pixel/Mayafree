package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class PK2 extends AbstractC6047nK2 {
    public final Object N;
    public int O;
    public final /* synthetic */ UK2 P;

    public PK2(UK2 uk2, int i) {
        this.P = uk2;
        Object obj = UK2.W;
        this.N = uk2.b()[i];
        this.O = i;
    }

    public final void a() {
        int i = this.O;
        Object obj = this.N;
        UK2 uk2 = this.P;
        if (i != -1 && i < uk2.size()) {
            if (PU2.d(obj, uk2.b()[this.O])) {
                return;
            }
        }
        Object obj2 = UK2.W;
        this.O = uk2.i(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.N;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        UK2 uk2 = this.P;
        Map d = uk2.d();
        if (d != null) {
            return d.get(this.N);
        }
        a();
        int i = this.O;
        if (i == -1) {
            return null;
        }
        return uk2.c()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        UK2 uk2 = this.P;
        Map d = uk2.d();
        Object obj2 = this.N;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.O;
        if (i == -1) {
            uk2.put(obj2, obj);
            return null;
        }
        Object obj3 = uk2.c()[i];
        uk2.c()[this.O] = obj;
        return obj3;
    }
}
