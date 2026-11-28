package defpackage;

import android.app.DownloadManager;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: ti2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7642ti2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7642ti2(Context context, long j, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7642ti2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7642ti2 c7642ti2 = new C7642ti2(this.T, this.U, cs);
        c7642ti2.S = obj;
        return c7642ti2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        C1727Qp1 c1727Qp1;
        int i;
        EnumC4140fi2 enumC4140fi2;
        String name;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        if (i2 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        do {
            C7892ui2 c7892ui2 = C7892ui2.a;
            AbstractC5643li2 h = C7892ui2.h(this.U, this.T);
            M92 m92 = C7892ui2.c;
            m92.getClass();
            m92.j(null, h);
            boolean z = h instanceof C5393ki2;
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            if (z) {
                W5.c("TERMUX get download done");
                C7892ui2.f(this.T);
                return c0589Fq2;
            }
            if (h instanceof C4642hi2) {
                C1727Qp1 c1727Qp12 = C7892ui2.g;
                String lowerCase = (c1727Qp12 == null || (enumC4140fi2 = (EnumC4140fi2) c1727Qp12.O) == null || (name = enumC4140fi2.name()) == null) ? "restored" : name.toLowerCase(Locale.ROOT);
                File file = W5.a;
                C4642hi2 c4642hi2 = (C4642hi2) h;
                AbstractC8195vw.y(AbstractC5894mj.q("TERMUX get download -> ", C7892ui2.h, AbstractC2628Zg2.n(c4642hi2.a).toLowerCase(Locale.ROOT), " reason=", " route="), lowerCase);
                C7892ui2.b(this.T);
                if (c1727Qp12 != null) {
                    Set set = AbstractC5893mi2.a;
                    C3889ei2 c3889ei2 = (C3889ei2) c1727Qp12.N;
                    EnumC4140fi2 enumC4140fi22 = (EnumC4140fi2) c1727Qp12.O;
                    if (c4642hi2.a == 3) {
                        ArrayList a = c3889ei2.a();
                        Iterator it = a.iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i3 = -1;
                                break;
                            }
                            if (((C1727Qp1) it.next()).N == enumC4140fi22) {
                                break;
                            }
                            i3++;
                        }
                        if (i3 >= 0 && (i = i3 + 1) < a.size()) {
                            c1727Qp1 = (C1727Qp1) a.get(i);
                            if (c1727Qp12 != null || c1727Qp1 == null) {
                                C7892ui2 c7892ui22 = C7892ui2.a;
                                C7892ui2.g = null;
                            } else {
                                Context context = this.T;
                                long j = this.U;
                                try {
                                    C7892ui2 c7892ui23 = C7892ui2.a;
                                    new Integer(((DownloadManager) context.getSystemService("download")).remove(j));
                                } catch (Throwable unused) {
                                }
                                File file2 = W5.a;
                                W5.c("TERMUX get retry route=".concat(((EnumC4140fi2) c1727Qp1.N).name().toLowerCase(Locale.ROOT)));
                                M92 m922 = C7892ui2.c;
                                C4391gi2 c4391gi2 = new C4391gi2(0L, ((C3889ei2) c1727Qp12.N).b);
                                m922.getClass();
                                m922.j(null, c4391gi2);
                                C7892ui2.a.d(this.T, (C3889ei2) c1727Qp12.N, c1727Qp1);
                            }
                            return c0589Fq2;
                        }
                    }
                }
                c1727Qp1 = null;
                if (c1727Qp12 != null) {
                }
                C7892ui2 c7892ui222 = C7892ui2.a;
                C7892ui2.g = null;
                return c0589Fq2;
            }
            this.S = interfaceC7329sT;
            this.R = 1;
        } while (AbstractC4040fJ2.d(1000L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
