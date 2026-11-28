package defpackage;

import java.io.Serializable;

/* renamed from: b50, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2980b50 extends AbstractC3708e0 implements InterfaceC2729a50, Serializable {
    public final Enum[] N;

    public C2980b50(Enum[] enumArr) {
        this.N = enumArr;
    }

    @Override // defpackage.J, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r4 = (Enum) obj;
        return ((Enum) AbstractC6140ni.w(this.N, r4.ordinal())) == r4;
    }

    @Override // defpackage.J
    public final int d() {
        return this.N.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.N;
        int length = enumArr.length;
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, length, "index: ", ", size: "));
        }
        return enumArr[i];
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        int ordinal = r4.ordinal();
        if (((Enum) AbstractC6140ni.w(this.N, ordinal)) == r4) {
            return ordinal;
        }
        return -1;
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }
}
