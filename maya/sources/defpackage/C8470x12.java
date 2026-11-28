package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: x12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8470x12 implements Iterator {
    public final /* synthetic */ int N;
    public int O = -1;
    public boolean P;
    public Iterator Q;
    public final /* synthetic */ AbstractMap R;

    public /* synthetic */ C8470x12(AbstractMap abstractMap, int i) {
        this.N = i;
        this.R = abstractMap;
    }

    public Iterator a() {
        if (this.Q == null) {
            this.Q = ((C7470t12) this.R).P.entrySet().iterator();
        }
        return this.Q;
    }

    public Iterator b() {
        if (this.Q == null) {
            this.Q = ((NO2) this.R).P.entrySet().iterator();
        }
        return this.Q;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                int i = this.O + 1;
                C7470t12 c7470t12 = (C7470t12) this.R;
                if (i >= c7470t12.O.size()) {
                    return !c7470t12.P.isEmpty() && a().hasNext();
                }
                return true;
            default:
                boolean z = true;
                int i2 = this.O + 1;
                NO2 no2 = (NO2) this.R;
                if (i2 >= no2.O) {
                    if (no2.P.isEmpty()) {
                        z = false;
                    } else if (!b().hasNext()) {
                        return false;
                    }
                }
                return z;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                this.P = true;
                int i = this.O + 1;
                this.O = i;
                C7470t12 c7470t12 = (C7470t12) this.R;
                return i < c7470t12.O.size() ? (Map.Entry) c7470t12.O.get(this.O) : (Map.Entry) a().next();
            default:
                this.P = true;
                int i2 = this.O + 1;
                this.O = i2;
                NO2 no2 = (NO2) this.R;
                return i2 < no2.O ? (QO2) no2.N[i2] : (Map.Entry) b().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractMap abstractMap = this.R;
        switch (this.N) {
            case 0:
                if (!this.P) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.P = false;
                int i = C7470t12.T;
                C7470t12 c7470t12 = (C7470t12) abstractMap;
                c7470t12.b();
                if (this.O >= c7470t12.O.size()) {
                    a().remove();
                    return;
                }
                int i2 = this.O;
                this.O = i2 - 1;
                c7470t12.h(i2);
                return;
            default:
                if (!this.P) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.P = false;
                int i3 = NO2.T;
                NO2 no2 = (NO2) abstractMap;
                no2.i();
                int i4 = this.O;
                if (i4 >= no2.O) {
                    b().remove();
                    return;
                } else {
                    this.O = i4 - 1;
                    no2.f(i4);
                    return;
                }
        }
    }
}
