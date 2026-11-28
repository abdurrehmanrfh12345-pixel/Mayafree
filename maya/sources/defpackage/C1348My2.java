package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: My2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1348My2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC7206ry2 T;
    public final /* synthetic */ ArrayList U;
    public final /* synthetic */ ByteArrayOutputStream V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1348My2(String str, InterfaceC7206ry2 interfaceC7206ry2, ArrayList arrayList, ByteArrayOutputStream byteArrayOutputStream, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = interfaceC7206ry2;
        this.U = arrayList;
        this.V = byteArrayOutputStream;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1348My2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1348My2 c1348My2 = new C1348My2(this.S, this.T, this.U, this.V, cs);
        c1348My2.R = obj;
        return c1348My2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        InterfaceC7206ry2 interfaceC7206ry2 = this.T;
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        ArrayList arrayList = this.U;
        F82 d = KX2.d(interfaceC7329sT, null, 0, new C1244Ly2(arrayList, null), 3);
        try {
            Iterator it = ZZ2.e(interfaceC7206ry2.c(), this.S).iterator();
            C1548Ow2 c1548Ow2 = null;
            while (it.hasNext()) {
                try {
                    rk1 = interfaceC7206ry2.a((String) it.next(), new C1354Na0(arrayList, 3), new C0121Bd2(this.V, 7));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Throwable a = SK1.a(rk1);
                if (a != null) {
                    rk1 = new C1548Ow2(7, a.getClass().getSimpleName());
                }
                c1548Ow2 = (C1548Ow2) rk1;
                if (c1548Ow2 != null) {
                    break;
                }
            }
            return c1548Ow2;
        } finally {
            d.g(null);
        }
    }
}
