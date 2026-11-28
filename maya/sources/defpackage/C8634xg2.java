package defpackage;

import java.util.concurrent.TimeUnit;

/* renamed from: xg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8634xg2 {
    public static final C8634xg2 a = new Object();
    public static final C0868Ii1 b;

    /* JADX WARN: Type inference failed for: r0v0, types: [xg2, java.lang.Object] */
    static {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(12L, timeUnit);
        b = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, CS cs) {
        C8134vg2 c8134vg2;
        int i;
        if (cs instanceof C8134vg2) {
            c8134vg2 = (C8134vg2) cs;
            int i2 = c8134vg2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8134vg2.S = i2 - Integer.MIN_VALUE;
                Object obj = c8134vg2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8134vg2.S;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C8384wg2 c8384wg2 = new C8384wg2(str, null);
                    c8134vg2.S = 1;
                    obj = KX2.h(lv, c8384wg2, c8134vg2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        c8134vg2 = new C8134vg2(this, cs);
        Object obj2 = c8134vg2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8134vg2.S;
        if (i != 0) {
        }
        return ((SK1) obj2).N;
    }
}
