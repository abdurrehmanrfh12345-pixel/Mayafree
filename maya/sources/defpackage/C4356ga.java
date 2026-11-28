package defpackage;

import android.util.Size;
import java.util.Comparator;

/* renamed from: ga, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4356ga implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C4356ga(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                C7581tT1 c7581tT1 = (C7581tT1) obj2;
                C6332oT1 c6332oT1 = ((C7581tT1) obj).d;
                AT1 at1 = C8581xT1.n;
                Object obj3 = c6332oT1.N.get(at1);
                if (obj3 == null) {
                    obj3 = Float.valueOf(0.0f);
                }
                float floatValue = ((Number) obj3).floatValue();
                Object obj4 = c7581tT1.d.N.get(at1);
                if (obj4 == null) {
                    obj4 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(floatValue, ((Number) obj4).floatValue())).intValue();
            case 1:
                return TX2.c(((C0207Bz0) obj).b, ((C0207Bz0) obj2).b);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 3:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj2;
                return (((Number) c1727Qp1.O).intValue() - ((Number) c1727Qp1.N).intValue()) - (((Number) c1727Qp12.O).intValue() - ((Number) c1727Qp12.N).intValue());
            case 4:
                UD0 ud0 = (UD0) obj;
                UD0 ud02 = (UD0) obj2;
                float f = ud0.k0.r.m0;
                float f2 = ud02.k0.r.m0;
                return f == f2 ? TX2.c(ud0.t(), ud02.t()) : Float.compare(f, f2);
            case 5:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
            default:
                return ((C2641Zk) obj).a.compareTo(((C2641Zk) obj2).a);
        }
    }
}
