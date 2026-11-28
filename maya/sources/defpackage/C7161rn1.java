package defpackage;

import java.util.RandomAccess;

/* renamed from: rn1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7161rn1 extends AbstractC3708e0 implements RandomAccess {
    public final C2677Zt[] N;
    public final int[] O;

    public C7161rn1(C2677Zt[] c2677ZtArr, int[] iArr) {
        this.N = c2677ZtArr;
        this.O = iArr;
    }

    @Override // defpackage.J, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C2677Zt) {
            return super.contains((C2677Zt) obj);
        }
        return false;
    }

    @Override // defpackage.J
    public final int d() {
        return this.N.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.N[i];
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C2677Zt) {
            return super.indexOf((C2677Zt) obj);
        }
        return -1;
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C2677Zt) {
            return super.lastIndexOf((C2677Zt) obj);
        }
        return -1;
    }
}
