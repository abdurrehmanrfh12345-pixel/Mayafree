package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: gf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4378gf1 extends AbstractC3876ef1 implements Iterable, PA0 {
    public static final /* synthetic */ int a0 = 0;
    public final C8494x72 W;
    public int X;
    public String Y;
    public String Z;

    public C4378gf1(AbstractC0024Af1 abstractC0024Af1) {
        super(abstractC0024Af1);
        this.W = new C8494x72();
    }

    @Override // defpackage.AbstractC3876ef1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4378gf1)) {
            return false;
        }
        if (super.equals(obj)) {
            C8494x72 c8494x72 = this.W;
            int g = c8494x72.g();
            C4378gf1 c4378gf1 = (C4378gf1) obj;
            C8494x72 c8494x722 = c4378gf1.W;
            if (g == c8494x722.g() && this.X == c4378gf1.X) {
                for (AbstractC3876ef1 abstractC3876ef1 : XT1.d(new C2957b0(c8494x72, 2))) {
                    if (!abstractC3876ef1.equals(c8494x722.d(abstractC3876ef1.T))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC3876ef1
    public final C3626df1 f(C4526hF2 c4526hF2) {
        C3626df1 f = super.f(c4526hF2);
        ArrayList arrayList = new ArrayList();
        C4127ff1 c4127ff1 = new C4127ff1(this);
        while (c4127ff1.hasNext()) {
            C3626df1 f2 = ((AbstractC3876ef1) c4127ff1.next()).f(c4526hF2);
            if (f2 != null) {
                arrayList.add(f2);
            }
        }
        return (C3626df1) SK.U(AbstractC6140ni.v(new C3626df1[]{f, (C3626df1) SK.U(arrayList)}));
    }

    @Override // defpackage.AbstractC3876ef1
    public final int hashCode() {
        int i = this.X;
        C8494x72 c8494x72 = this.W;
        int g = c8494x72.g();
        for (int i2 = 0; i2 < g; i2++) {
            i = (((i * 31) + c8494x72.e(i2)) * 31) + ((AbstractC3876ef1) c8494x72.h(i2)).hashCode();
        }
        return i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C4127ff1(this);
    }

    public final AbstractC3876ef1 j(int i, boolean z) {
        C4378gf1 c4378gf1;
        AbstractC3876ef1 abstractC3876ef1 = (AbstractC3876ef1) this.W.d(i);
        if (abstractC3876ef1 != null) {
            return abstractC3876ef1;
        }
        if (!z || (c4378gf1 = this.O) == null) {
            return null;
        }
        return c4378gf1.j(i, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    public final AbstractC3876ef1 k(String str, boolean z) {
        C4378gf1 c4378gf1;
        AbstractC3876ef1 abstractC3876ef1;
        int hashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        C8494x72 c8494x72 = this.W;
        AbstractC3876ef1 abstractC3876ef12 = (AbstractC3876ef1) c8494x72.d(hashCode);
        if (abstractC3876ef12 == null) {
            Iterator it = ((C8817yQ) XT1.d(new C2957b0(c8494x72, 2))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    abstractC3876ef1 = 0;
                    break;
                }
                abstractC3876ef1 = it.next();
                if (((AbstractC3876ef1) abstractC3876ef1).h(str) != null) {
                    break;
                }
            }
            abstractC3876ef12 = abstractC3876ef1;
        }
        if (abstractC3876ef12 != null) {
            return abstractC3876ef12;
        }
        if (!z || (c4378gf1 = this.O) == null || str == null || AbstractC2396Xa2.p(str)) {
            return null;
        }
        return c4378gf1.k(str, true);
    }

    public final C3626df1 l(C4526hF2 c4526hF2) {
        return super.f(c4526hF2);
    }

    @Override // defpackage.AbstractC3876ef1
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.Z;
        AbstractC3876ef1 k = (str == null || AbstractC2396Xa2.p(str)) ? null : k(str, true);
        if (k == null) {
            k = j(this.X, true);
        }
        sb.append(" startDestination=");
        if (k == null) {
            String str2 = this.Z;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.Y;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.X));
                }
            }
        } else {
            sb.append("{");
            sb.append(k.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
