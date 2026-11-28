package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class RG0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ RG0(int i, long j) {
        this.a = i;
        this.b = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                long j = ((VF0) ((C1727Qp1) obj2).N).p;
                long j2 = this.b;
                Boolean valueOf = Boolean.valueOf(1 <= j && j <= j2);
                long j3 = ((VF0) ((C1727Qp1) obj).N).p;
                return AbstractC6467p03.b(valueOf, Boolean.valueOf(1 <= j3 && j3 <= j2));
            case 1:
                long j4 = this.b;
                return AbstractC6467p03.b(Double.valueOf(AbstractC4078fT0.g((O71) obj2, j4)), Double.valueOf(AbstractC4078fT0.g((O71) obj, j4)));
            case 2:
                long j5 = this.b;
                return AbstractC6467p03.b(Double.valueOf(AbstractC4078fT0.g((O71) obj2, j5)), Double.valueOf(AbstractC4078fT0.g((O71) obj, j5)));
            default:
                long j6 = this.b;
                return AbstractC6467p03.b(Double.valueOf(AbstractC4078fT0.g((O71) obj2, j6)), Double.valueOf(AbstractC4078fT0.g((O71) obj, j6)));
        }
    }
}
