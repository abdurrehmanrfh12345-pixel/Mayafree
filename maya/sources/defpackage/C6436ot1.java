package defpackage;

import java.util.Iterator;

/* renamed from: ot1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6436ot1 extends AbstractC8212w0 implements InterfaceC6686pt1 {
    public static final C6436ot1 Q;
    public final Object N;
    public final Object O;
    public final C3681dt1 P;

    static {
        C7363sb1 c7363sb1 = C7363sb1.g0;
        Q = new C6436ot1(c7363sb1, c7363sb1, C3681dt1.P);
    }

    public C6436ot1(Object obj, Object obj2, C3681dt1 c3681dt1) {
        this.N = obj;
        this.O = obj2;
        this.P = c3681dt1;
    }

    @Override // defpackage.J, java.util.Collection
    public final boolean contains(Object obj) {
        return this.P.containsKey(obj);
    }

    @Override // defpackage.J
    public final int d() {
        C3681dt1 c3681dt1 = this.P;
        c3681dt1.getClass();
        return c3681dt1.O;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1486Oh0(this.N, this.P);
    }
}
