package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public final class Q92 implements Map.Entry, SA0 {
    public final Object N;
    public Object O;
    public final /* synthetic */ R92 P;

    public Q92(R92 r92) {
        this.P = r92;
        this.N = r92.Q.getKey();
        this.O = r92.Q.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.N;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        R92 r92 = this.P;
        if (r92.N.a().d != r92.P) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.O;
        r92.N.put(this.N, obj);
        this.O = obj;
        return obj2;
    }
}
