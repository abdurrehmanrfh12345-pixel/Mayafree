package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* renamed from: cT0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3326cT0 extends J {
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ C3326cT0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.J, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.N) {
            case 0:
                if (obj == null ? true : obj instanceof C8576xS0) {
                    return super.contains((C8576xS0) obj);
                }
                return false;
            default:
                return ((C3681dt1) this.O).containsValue(obj);
        }
    }

    @Override // defpackage.J
    public final int d() {
        switch (this.N) {
            case 0:
                return ((C3577dT0) this.O).a.groupCount() + 1;
            default:
                C3681dt1 c3681dt1 = (C3681dt1) this.O;
                c3681dt1.getClass();
                return c3681dt1.O;
        }
    }

    public C8576xS0 e(int i) {
        C3577dT0 c3577dT0 = (C3577dT0) this.O;
        Matcher matcher = c3577dT0.a;
        C9204zy0 v = BU2.v(matcher.start(i), matcher.end(i));
        if (v.N >= 0) {
            return new C8576xS0(c3577dT0.a.group(i), v);
        }
        return null;
    }

    @Override // defpackage.J, java.util.Collection
    public boolean isEmpty() {
        switch (this.N) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                return new C0789Ho2(new C0893Io2(new C6390oi(TK.k(this), 1), new C2893ak0(this, 18)));
            default:
                C6421op2 c6421op2 = ((C3681dt1) this.O).N;
                AbstractC6671pp2[] abstractC6671pp2Arr = new AbstractC6671pp2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC6671pp2Arr[i] = new C6921qp2(2);
                }
                return new AbstractC3932et1(c6421op2, abstractC6671pp2Arr);
        }
    }
}
