package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TL2 extends AbstractC6051nL2 {
    public final /* synthetic */ VL2 P;

    public TL2(VL2 vl2) {
        this.P = vl2;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        VL2 vl2 = this.P;
        RU2.g(i, vl2.R);
        int i2 = i + i;
        Object[] objArr = vl2.Q;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.P.R;
    }
}
