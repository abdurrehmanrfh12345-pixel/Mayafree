package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class QI2 extends AbstractC8288wI2 {
    public final /* synthetic */ UI2 P;

    public QI2(UI2 ui2) {
        this.P = ui2;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        UI2 ui2 = this.P;
        AbstractC8848yX2.d(i, ui2.R);
        int i2 = i + i;
        Object[] objArr = ui2.Q;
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
