package defpackage;

import android.os.Bundle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@InterfaceC9129zf1("navigation")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lif1;", "LAf1;", "Lgf1;", "navigation-common_release"}, k = 1, mv = {1, 8, 0})
/* renamed from: if1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4879if1 extends AbstractC0024Af1 {
    public final C0128Bf1 c;

    public C4879if1(C0128Bf1 c0128Bf1) {
        this.c = c0128Bf1;
    }

    @Override // defpackage.AbstractC0024Af1
    public final void d(List list, C6380of1 c6380of1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1995Te1 c1995Te1 = (C1995Te1) it.next();
            C4378gf1 c4378gf1 = (C4378gf1) c1995Te1.O;
            Bundle g = c1995Te1.g();
            int i = c4378gf1.X;
            String str = c4378gf1.Z;
            if (i == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i2 = c4378gf1.T;
                sb.append(i2 != 0 ? String.valueOf(i2) : "the root navigation");
                throw new IllegalStateException(sb.toString().toString());
            }
            AbstractC3876ef1 k = str != null ? c4378gf1.k(str, false) : c4378gf1.j(i, false);
            if (k == null) {
                if (c4378gf1.Y == null) {
                    String str2 = c4378gf1.Z;
                    if (str2 == null) {
                        str2 = String.valueOf(c4378gf1.X);
                    }
                    c4378gf1.Y = str2;
                }
                throw new IllegalArgumentException(AbstractC1815Rl1.g("navigation destination ", c4378gf1.Y, " is not a direct child of this NavGraph"));
            }
            AbstractC0024Af1 b = this.c.b(k.N);
            C2307We1 b2 = b();
            Bundle e = k.e(g);
            C5129jf1 c5129jf1 = b2.h;
            b.d(Collections.singletonList(C3160bo0.h(c5129jf1.a, k, e, c5129jf1.g(), c5129jf1.p)), c6380of1);
        }
    }

    @Override // defpackage.AbstractC0024Af1
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C4378gf1 a() {
        return new C4378gf1(this);
    }
}
