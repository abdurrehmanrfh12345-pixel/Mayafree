package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: pm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6656pm {
    public static volatile List b;
    public static final C6656pm a = new Object();
    public static final C0021Ae2 c = new C0021Ae2(C7711u.p0);

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, CS cs) {
        C5906mm c5906mm;
        int i;
        if (cs instanceof C5906mm) {
            c5906mm = (C5906mm) cs;
            int i2 = c5906mm.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5906mm.S = i2 - Integer.MIN_VALUE;
                Object obj = c5906mm.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5906mm.S;
                if (i != 0) {
                    LX2.c(obj);
                    List list = b;
                    if (list != null) {
                        return list;
                    }
                    LV lv = AbstractC7349sY.b;
                    C6156nm c6156nm = new C6156nm(context, null);
                    c5906mm.S = 1;
                    obj = KX2.h(lv, c6156nm, c5906mm);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                C4905im c4905im = C4905im.a;
                List e = C4905im.e((List) obj);
                b = e;
                return e;
            }
        }
        c5906mm = new C5906mm(this, cs);
        Object obj2 = c5906mm.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5906mm.S;
        if (i != 0) {
        }
        C4905im c4905im2 = C4905im.a;
        List e2 = C4905im.e((List) obj2);
        b = e2;
        return e2;
    }
}
