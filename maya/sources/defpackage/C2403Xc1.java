package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Xc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2403Xc1 implements InterfaceC6578pS1 {
    public final C7621td1 a;
    public final List b;
    public final int c;
    public final int d;
    public final boolean e;
    public final WR1 f;

    public C2403Xc1(C7621td1 c7621td1, ArrayList arrayList, int i, int i2, boolean z, WR1 wr1) {
        this.a = c7621td1;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = wr1;
        if (arrayList.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + arrayList.size() + '.').toString());
    }

    public static void n(C7871ud1 c7871ud1, WR1 wr1, SR1 sr1, int i, int i2) {
        WR1 wr12;
        if (wr1.c) {
            wr12 = new WR1(sr1.a(i2), sr1.a(i), i2 > i);
        } else {
            wr12 = new WR1(sr1.a(i), sr1.a(i2), i > i2);
        }
        if (i > i2) {
            throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + wr12).toString());
        }
        long j = sr1.a;
        int c = c7871ud1.c(j);
        Object[] objArr = c7871ud1.c;
        Object obj = objArr[c];
        c7871ud1.b[c] = j;
        objArr[c] = wr12;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 b() {
        return this.e ? e() : j();
    }

    @Override // defpackage.InterfaceC6578pS1
    public final WR1 c() {
        return this.f;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 d() {
        return k() == 1 ? j() : e();
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 e() {
        return (SR1) this.b.get(p(this.c, true));
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int f() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final boolean g(InterfaceC6578pS1 interfaceC6578pS1) {
        int i;
        if (this.f != null && interfaceC6578pS1 != null && (interfaceC6578pS1 instanceof C2403Xc1)) {
            C2403Xc1 c2403Xc1 = (C2403Xc1) interfaceC6578pS1;
            if (this.e == c2403Xc1.e && this.c == c2403Xc1.c && this.d == c2403Xc1.d) {
                List list = this.b;
                int size = list.size();
                List list2 = c2403Xc1.b;
                if (size == list2.size()) {
                    int size2 = list.size();
                    for (0; i < size2; i + 1) {
                        SR1 sr1 = (SR1) list.get(i);
                        SR1 sr12 = (SR1) list2.get(i);
                        sr1.getClass();
                        i = (sr1.a == sr12.a && sr1.c == sr12.c && sr1.d == sr12.d) ? i + 1 : 0;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final C7871ud1 h(WR1 wr1) {
        VR1 vr1 = wr1.a;
        long j = vr1.c;
        VR1 vr12 = wr1.b;
        long j2 = vr12.c;
        boolean z = wr1.c;
        if (j != j2) {
            C7871ud1 c7871ud1 = AbstractC3799eM0.a;
            C7871ud1 c7871ud12 = new C7871ud1();
            VR1 vr13 = wr1.a;
            n(c7871ud12, wr1, d(), (z ? vr12 : vr13).b, d().f.a.a.N.length());
            l(new C8036vI0(this, c7871ud12, wr1, 9));
            if (z) {
                vr12 = vr13;
            }
            n(c7871ud12, wr1, k() == 1 ? e() : j(), 0, vr12.b);
            return c7871ud12;
        }
        int i = vr1.b;
        int i2 = vr12.b;
        if ((!z || i < i2) && (z || i > i2)) {
            throw new IllegalStateException(("unexpectedly miss-crossed selection: " + wr1).toString());
        }
        C7871ud1 c7871ud13 = AbstractC3799eM0.a;
        C7871ud1 c7871ud14 = new C7871ud1();
        int c = c7871ud14.c(j);
        c7871ud14.b[c] = j;
        c7871ud14.c[c] = wr1;
        return c7871ud14;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int i() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6578pS1
    public final SR1 j() {
        return (SR1) this.b.get(p(this.d, false));
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int k() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return 2;
        }
        if (i > i2) {
            return 1;
        }
        return ((SR1) this.b.get(i / 2)).b();
    }

    @Override // defpackage.InterfaceC6578pS1
    public final void l(InterfaceC0543Ff0 interfaceC0543Ff0) {
        int o = o(d().a);
        int o2 = o((k() == 1 ? e() : j()).a);
        int i = o + 1;
        if (i >= o2) {
            return;
        }
        while (i < o2) {
            interfaceC0543Ff0.l(this.b.get(i));
            i++;
        }
    }

    @Override // defpackage.InterfaceC6578pS1
    public final int m() {
        return this.b.size();
    }

    public final int o(long j) {
        try {
            return this.a.b(j);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException(AT0.e(j, "Invalid selectableId: "), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i, boolean z) {
        int C = AbstractC8195vw.C(k());
        int i2 = z;
        if (C != 0) {
            if (C != 1) {
                if (C != 2) {
                    throw new RuntimeException();
                }
                i2 = 1;
            }
            return (i - (i2 ^ 1)) / 2;
        }
        if (z != 0) {
            i2 = 0;
            return (i - (i2 ^ 1)) / 2;
        }
        i2 = 1;
        return (i - (i2 ^ 1)) / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(this.e);
        sb.append(", startPosition=");
        boolean z = true;
        float f = 2;
        sb.append((this.c + 1) / f);
        sb.append(", endPosition=");
        sb.append((this.d + 1) / f);
        sb.append(", crossed=");
        sb.append(AbstractC6454oy.o(k()));
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            SR1 sr1 = (SR1) list.get(i);
            if (z) {
                z = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(sr1);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        sb.append(sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
