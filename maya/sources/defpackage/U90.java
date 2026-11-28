package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class U90 extends XM1 {
    public final HashMap R = new HashMap();

    @Override // defpackage.XM1
    public final UM1 d(Object obj) {
        return (UM1) this.R.get(obj);
    }

    @Override // defpackage.XM1
    public final Object e(Object obj) {
        Object e = super.e(obj);
        this.R.remove(obj);
        return e;
    }

    public final Object f(Object obj, Object obj2) {
        UM1 d = d(obj);
        if (d != null) {
            return d.O;
        }
        HashMap hashMap = this.R;
        UM1 um1 = new UM1(obj, obj2);
        this.Q++;
        UM1 um12 = this.O;
        if (um12 == null) {
            this.N = um1;
            this.O = um1;
        } else {
            um12.P = um1;
            um1.Q = um12;
            this.O = um1;
        }
        hashMap.put(obj, um1);
        return null;
    }
}
