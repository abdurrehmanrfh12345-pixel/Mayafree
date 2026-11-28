package defpackage;

import android.os.Build;

/* renamed from: Lo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1202Lo extends BQ {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1202Lo(EQ eq, int i) {
        super(eq);
        this.b = i;
    }

    @Override // defpackage.BQ
    public final int a() {
        switch (this.b) {
            case 0:
                return 6;
            case 1:
                return 5;
            case 2:
                return 7;
            case 3:
                return 7;
            default:
                return 9;
        }
    }

    @Override // defpackage.BQ
    public final boolean b(C5777mF2 c5777mF2) {
        switch (this.b) {
            case 0:
                return c5777mF2.j.b;
            case 1:
                return c5777mF2.j.d;
            case 2:
                return c5777mF2.j.a == 2;
            case 3:
                int i = c5777mF2.j.a;
                return i == 3 || (Build.VERSION.SDK_INT >= 30 && i == 6);
            default:
                return c5777mF2.j.e;
        }
    }

    @Override // defpackage.BQ
    public final boolean c(Object obj) {
        switch (this.b) {
            case 0:
                return !((Boolean) obj).booleanValue();
            case 1:
                return !((Boolean) obj).booleanValue();
            case 2:
                C4633hg1 c4633hg1 = (C4633hg1) obj;
                return (c4633hg1.a && c4633hg1.b) ? false : true;
            case 3:
                C4633hg1 c4633hg12 = (C4633hg1) obj;
                return !c4633hg12.a || c4633hg12.c;
            default:
                return !((Boolean) obj).booleanValue();
        }
    }
}
