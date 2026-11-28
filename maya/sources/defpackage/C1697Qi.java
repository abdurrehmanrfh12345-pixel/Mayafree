package defpackage;

import android.util.Size;
import java.util.Comparator;

/* renamed from: Qi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1697Qi implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ C1697Qi(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                int i = this.b;
                int abs = Math.abs(intValue - i) - Math.abs(((Integer) obj2).intValue() - i);
                return (int) (abs == 0 ? Math.signum(r4.intValue() - r5.intValue()) : Math.signum(abs));
            default:
                int a = AbstractC6716q02.a((Size) obj);
                int i2 = this.b;
                return Math.abs(a - i2) - Math.abs(AbstractC6716q02.a((Size) obj2) - i2);
        }
    }
}
