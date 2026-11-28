package defpackage;

import java.io.Serializable;

/* renamed from: eL2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3797eL2 extends AbstractC6047nK2 implements Serializable {
    public final Object N;
    public final Object O;

    public C3797eL2(Object obj, Object obj2) {
        this.N = obj;
        this.O = obj2;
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
        throw new UnsupportedOperationException();
    }
}
