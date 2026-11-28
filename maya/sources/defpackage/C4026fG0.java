package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: fG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4026fG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4026fG0(C6029nG0 c6029nG0, String str, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4026fG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4026fG0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        Boolean valueOf;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj2 = c6029nG0.b;
        String str = this.S;
        synchronized (obj2) {
            try {
                c6029nG0.e();
                Iterable iterable = (Iterable) c6029nG0.g.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (!TX2.b(((C8251w91) obj3).b, str)) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == ((List) c6029nG0.g.getValue()).size()) {
                    z = false;
                } else {
                    c6029nG0.f((List) c6029nG0.e.getValue(), arrayList);
                    z = true;
                }
                valueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueOf;
    }
}
