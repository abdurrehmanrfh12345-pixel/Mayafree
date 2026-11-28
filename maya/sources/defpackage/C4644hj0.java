package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: hj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4644hj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6145nj0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4644hj0(C6145nj0 c6145nj0, String str, List list, CS cs) {
        super(2, cs);
        this.R = c6145nj0;
        this.S = str;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4644hj0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4644hj0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = C6145nj0.e;
        C6145nj0 c6145nj0 = this.R;
        c6145nj0.getClass();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("=== REPO: ");
        String str = this.S;
        sb2.append(str);
        sb2.append(" ===\n");
        sb.append(sb2.toString());
        C3891ej0 f = c6145nj0.f();
        Set set = C3891ej0.b;
        List g = f.g(str, 400, "");
        AbstractC8232w42.m("Project ki files (", g.size(), "):\n", sb);
        sb.append(SK.R(SK.l0(g, 120), "\n", null, null, null, 62));
        if (g.size() > 120) {
            sb.append("\n…");
        }
        sb.append("\n\n=== JIN FILES PE KAAM KARNA HAI ===\n");
        Iterator it = this.T.iterator();
        int i = 22000;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            String h = c6145nj0.f().h(str, str2);
            if (h != null) {
                if (h.length() > i) {
                    h = AbstractC1564Pa2.p0(i, h);
                }
                sb.append(AT0.i("\n----- ", str2, " -----\n", h, "\n"));
                i -= h.length();
                if (i <= 0) {
                    sb.append("\n(baaki files context me nahi aa payi)\n");
                    break;
                }
            }
        }
        return sb.toString();
    }
}
