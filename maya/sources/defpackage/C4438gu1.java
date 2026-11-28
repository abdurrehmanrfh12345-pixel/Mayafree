package defpackage;

import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: gu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4438gu1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7939uu1 S;
    public final /* synthetic */ Set T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4438gu1(C7939uu1 c7939uu1, Set set, String str, CS cs) {
        super(2, cs);
        this.S = c7939uu1;
        this.T = set;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4438gu1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4438gu1 c4438gu1 = new C4438gu1(this.S, this.T, this.U, cs);
        c4438gu1.R = obj;
        return c4438gu1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [RK1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        String rk1;
        LX2.c(obj);
        PackageManager packageManager = this.S.a.getPackageManager();
        Set<String> set = this.T;
        ArrayList arrayList = new ArrayList(UK.t(set, 10));
        for (String str : set) {
            try {
                rk1 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (!(rk1 instanceof RK1)) {
                str = rk1;
            }
            arrayList.add(str);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            C6534pH1 c6534pH1 = AbstractC1144Kz1.a;
            if (AbstractC1144Kz1.c((String) obj2, this.U)) {
                break;
            }
        }
        String str2 = (String) obj2;
        return str2 == null ? (String) SK.K(arrayList) : str2;
    }
}
