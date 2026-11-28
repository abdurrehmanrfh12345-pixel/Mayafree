package defpackage;

import java.util.Comparator;

/* renamed from: Se1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1891Se1 implements Comparator {
    public static final C1891Se1 b = new C1891Se1(0);
    public static final C1891Se1 c = new C1891Se1(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C1891Se1(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            default:
                return ((Comparable) obj2).compareTo((Comparable) obj);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.a) {
            case 0:
                return c;
            default:
                return b;
        }
    }
}
