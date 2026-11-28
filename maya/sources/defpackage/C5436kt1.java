package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: kt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5436kt1 extends AbstractC8212w0 implements InterfaceC6447ow0 {
    public final /* synthetic */ int N;
    public final C3681dt1 O;

    public /* synthetic */ C5436kt1(C3681dt1 c3681dt1, int i) {
        this.N = i;
        this.O = c3681dt1;
    }

    @Override // defpackage.J, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.N) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!(entry instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                C3681dt1 c3681dt1 = this.O;
                Object obj2 = c3681dt1.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c3681dt1.containsKey(entry.getKey());
            default:
                return this.O.containsKey(obj);
        }
    }

    @Override // defpackage.J
    public final int d() {
        switch (this.N) {
            case 0:
                C3681dt1 c3681dt1 = this.O;
                c3681dt1.getClass();
                return c3681dt1.O;
            default:
                C3681dt1 c3681dt12 = this.O;
                c3681dt12.getClass();
                return c3681dt12.O;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                C6421op2 c6421op2 = this.O.N;
                AbstractC6671pp2[] abstractC6671pp2Arr = new AbstractC6671pp2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC6671pp2Arr[i] = new C6921qp2(0);
                }
                return new AbstractC3932et1(c6421op2, abstractC6671pp2Arr);
            default:
                C6421op2 c6421op22 = this.O.N;
                AbstractC6671pp2[] abstractC6671pp2Arr2 = new AbstractC6671pp2[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    abstractC6671pp2Arr2[i2] = new C6921qp2(1);
                }
                return new AbstractC3932et1(c6421op22, abstractC6671pp2Arr2);
        }
    }
}
