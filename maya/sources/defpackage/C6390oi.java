package defpackage;

import java.util.Iterator;

/* renamed from: oi, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6390oi implements VT1 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C6390oi(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new C2957b0((Object[]) this.b, 1);
            case 1:
                return ((Iterable) this.b).iterator();
            case 2:
                return new UI0(this);
            default:
                return (Iterator) this.b;
        }
    }
}
