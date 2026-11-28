package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: tu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7690tu2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C7690tu2 P = new C7690tu2(0, 0);
    public static final C7690tu2 Q = new C7690tu2(0, 1);
    public static final C7690tu2 R = new C7690tu2(0, 2);
    public static final C7690tu2 S = new C7690tu2(0, 3);
    public static final C7690tu2 T = new C7690tu2(0, 4);
    public static final C7690tu2 U = new C7690tu2(0, 5);
    public static final C7690tu2 V = new C7690tu2(0, 6);
    public static final C7690tu2 W = new C7690tu2(0, 7);
    public static final C7690tu2 X = new C7690tu2(0, 8);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7690tu2(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        int i = 0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
            case 1:
                return c0589Fq2;
            case 2:
                return "-";
            case 3:
                byte[] bArr = new byte[10080];
                AbstractC2596Yy2.a(bArr, 0, 2160, 660.0d);
                AbstractC2596Yy2.a(bArr, 2160, 2880, 990.0d);
                return bArr;
            case 4:
                C0764Hi1 a = C5637lh0.b.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                a.b(15L, timeUnit);
                a.d(20L, timeUnit);
                a.a(35L, timeUnit);
                a.h = true;
                a.i = true;
                List list = AbstractC2034To0.a;
                a.d.add(new C1203Lo0(i));
                return new C0868Ii1(a);
            case 5:
                C0764Hi1 a2 = AB2.a().a();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                a2.d(60L, timeUnit2);
                a2.a(70L, timeUnit2);
                return new C0868Ii1(a2);
            case 6:
                return c0589Fq2;
            case 7:
                return new C6863qb0();
            case 8:
                LinkedHashSet<String> f = AbstractC7835uU1.f(LF2.b, LF2.c);
                ArrayList arrayList = new ArrayList();
                for (String str : f) {
                    C6534pH1 c6534pH1 = C0773Hk2.a;
                    YK.w(TK.m(str, C0773Hk2.b(str), C0773Hk2.e(str)), arrayList);
                }
                return SK.t0(arrayList);
            case 9:
                return c0589Fq2;
            default:
                return Float.valueOf(0.0f);
        }
    }
}
