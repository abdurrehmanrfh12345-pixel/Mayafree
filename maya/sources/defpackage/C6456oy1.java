package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: oy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6456oy1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ C5756mA1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6456oy1(C0204By1 c0204By1, C5756mA1 c5756mA1, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = c5756mA1;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6456oy1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6456oy1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        C6502p91 c6502p91 = c0204By1.y;
        String str = this.S.a;
        Iterator it = c6502p91.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            C0623Fz0 c0623Fz0 = (C0623Fz0) obj2;
            if (TX2.b(c0623Fz0.d.a, str) && !c0623Fz0.f.O) {
                break;
            }
        }
        if (((C0623Fz0) obj2) != null) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C6502p91 c6502p912 = c0204By1.y;
        int i = c6502p912.b + 1;
        c6502p912.b = i;
        String j = AbstractC4244g8.j("local-", i);
        LinkedHashMap linkedHashMap = c6502p912.a;
        Set entrySet = linkedHashMap.entrySet();
        C5756mA1 c5756mA1 = this.S;
        YK.x(entrySet, new C0727Gz0(c5756mA1, 0));
        linkedHashMap.put(j, new C0623Fz0(j, (String) null, true, c5756mA1, this.T, EnumC0831Hz0.Q, this.U, elapsedRealtime, elapsedRealtime + 120000, 512));
        c0204By1.C();
        return j;
    }
}
