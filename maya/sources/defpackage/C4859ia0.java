package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: ia0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4859ia0 {
    public static final /* synthetic */ int c = 0;
    public final C7470t12 a = new C7470t12(16);
    public boolean b;

    static {
        new C4859ia0(0);
    }

    public C4859ia0() {
    }

    public static void b(PK pk, EE2 ee2, int i, Object obj) {
        if (ee2 == EE2.Q) {
            pk.a0(i, 3);
            ((AbstractC4461h0) obj).c(pk);
            pk.a0(i, 4);
            return;
        }
        pk.a0(i, ee2.O);
        switch (ee2.ordinal()) {
            case 0:
                pk.T(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                pk.R(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                pk.e0(((Long) obj).longValue());
                return;
            case 3:
                pk.e0(((Long) obj).longValue());
                return;
            case 4:
                pk.V(((Integer) obj).intValue());
                return;
            case 5:
                pk.T(((Long) obj).longValue());
                return;
            case 6:
                pk.R(((Integer) obj).intValue());
                return;
            case 7:
                pk.K(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof C2573Yt) {
                    pk.P((C2573Yt) obj);
                    return;
                } else {
                    pk.Z((String) obj);
                    return;
                }
            case 9:
                ((AbstractC4461h0) obj).c(pk);
                return;
            case 10:
                pk.X((AbstractC4461h0) obj);
                return;
            case 11:
                if (obj instanceof C2573Yt) {
                    pk.P((C2573Yt) obj);
                    return;
                } else {
                    byte[] bArr = (byte[]) obj;
                    pk.N(bArr.length, bArr);
                    return;
                }
            case 12:
                pk.c0(((Integer) obj).intValue());
                return;
            case TYPE_UINT32_VALUE:
                pk.V(((Integer) obj).intValue());
                return;
            case TYPE_ENUM_VALUE:
                pk.R(((Integer) obj).intValue());
                return;
            case 15:
                pk.T(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                pk.c0((intValue >> 31) ^ (intValue << 1));
                return;
            case TYPE_SINT32_VALUE:
                long longValue = ((Long) obj).longValue();
                pk.e0((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
    }

    public final void a() {
        C7470t12 c7470t12;
        if (this.b) {
            return;
        }
        int i = 0;
        while (true) {
            c7470t12 = this.a;
            if (i >= c7470t12.O.size()) {
                break;
            }
            Map.Entry c2 = c7470t12.c(i);
            if (c2.getValue() instanceof AbstractC1382Nh0) {
                AbstractC1382Nh0 abstractC1382Nh0 = (AbstractC1382Nh0) c2.getValue();
                abstractC1382Nh0.getClass();
                MD1 md1 = MD1.c;
                md1.getClass();
                md1.a(abstractC1382Nh0.getClass()).makeImmutable(abstractC1382Nh0);
                abstractC1382Nh0.k();
            }
            i++;
        }
        if (!c7470t12.Q) {
            if (c7470t12.O.size() > 0) {
                AbstractC8232w42.l(c7470t12.c(0).getKey());
                throw null;
            }
            Iterator it = c7470t12.d().iterator();
            if (it.hasNext()) {
                AbstractC8232w42.l(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        if (!c7470t12.Q) {
            c7470t12.P = c7470t12.P.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c7470t12.P);
            c7470t12.S = c7470t12.S.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c7470t12.S);
            c7470t12.Q = true;
        }
        this.b = true;
    }

    public final Object clone() {
        C4859ia0 c4859ia0 = new C4859ia0();
        C7470t12 c7470t12 = this.a;
        if (c7470t12.O.size() > 0) {
            Map.Entry c2 = c7470t12.c(0);
            AbstractC8232w42.l(c2.getKey());
            c2.getValue();
            throw null;
        }
        Iterator it = c7470t12.d().iterator();
        if (!it.hasNext()) {
            return c4859ia0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        AbstractC8232w42.l(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4859ia0) {
            return this.a.equals(((C4859ia0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C4859ia0(int i) {
        a();
        a();
    }
}
