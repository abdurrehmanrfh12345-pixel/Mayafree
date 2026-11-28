package defpackage;

import java.util.Locale;

/* renamed from: io0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4914io0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C6915qo0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4914io0(String str, C6915qo0 c6915qo0, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c6915qo0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4914io0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4914io0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str = this.R;
        LX2.c(obj);
        try {
            OJ1 oj1 = new OJ1();
            oj1.f("https://sync.hunterislive.online/home/genuine/".concat(str.toUpperCase(Locale.ROOT)));
            oj1.b();
            JK1 f = this.S.d.b(oj1.a()).f();
            try {
                C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
                Integer num = new Integer(f.Q);
                YE1 ye1 = f.T;
                InterfaceC4421gq0 c = AbstractC0483Eq0.c(num, ye1 != null ? ye1.y() : null, str);
                PZ2.s(f, null);
                return c;
            } finally {
            }
        } catch (Exception e) {
            e.getMessage();
            return C3919eq0.a;
        }
    }
}
