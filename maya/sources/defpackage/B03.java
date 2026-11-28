package defpackage;

import java.util.AbstractMap;

/* loaded from: classes.dex */
public final class B03 extends AbstractC8098vX2 {
    public final /* synthetic */ C2715a13 P;

    public B03(C2715a13 c2715a13) {
        this.P = c2715a13;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        C2715a13 c2715a13 = this.P;
        AbstractC5090jV2.d(i, c2715a13.R);
        int i2 = i + i;
        Object[] objArr = c2715a13.Q;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.P.R;
    }
}
