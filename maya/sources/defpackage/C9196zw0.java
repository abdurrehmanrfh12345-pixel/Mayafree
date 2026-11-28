package defpackage;

import java.util.Iterator;

/* renamed from: zw0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9196zw0 implements Iterable, PA0 {
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ C9196zw0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                return new A10((Iterator) ((InterfaceC0439Ef0) this.O).a());
            default:
                return ((VT1) this.O).iterator();
        }
    }
}
