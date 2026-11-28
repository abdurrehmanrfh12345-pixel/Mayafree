package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: e41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3728e41 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ U41 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3728e41(U41 u41, int i) {
        super(3);
        this.O = i;
        this.P = u41;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6 A[SYNTHETIC] */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        Context context;
        C7702tx2 c7702tx2;
        String obj4;
        Long l;
        String obj5;
        Long l2;
        U41 u41 = this.P;
        int i = 0;
        switch (this.O) {
            case 0:
                ((Number) obj2).longValue();
                return Boolean.valueOf(U41.i(u41, (String) obj, ((Boolean) obj3).booleanValue()));
            default:
                String str = (String) obj;
                long longValue = ((Number) obj2).longValue();
                long longValue2 = ((Number) obj3).longValue();
                Context context2 = u41.a;
                String string = context2.getApplicationContext().getSharedPreferences("maya_agentic", 0).getString("voice_lag_".concat(str), null);
                if (string == null) {
                    string = "";
                }
                int i2 = 6;
                List<String> d0 = AbstractC1564Pa2.d0(string, new char[]{';'}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (String str2 : d0) {
                    char[] cArr = new char[1];
                    cArr[i] = ':';
                    List d02 = AbstractC1564Pa2.d0(str2, cArr, i, i2);
                    String str3 = (String) SK.N(i, d02);
                    if (str3 != null && (obj4 = AbstractC1564Pa2.s0(str3).toString()) != null && (l = AbstractC2292Wa2.l(obj4)) != null) {
                        long longValue3 = l.longValue();
                        if (longValue3 >= 0) {
                            String str4 = (String) SK.N(1, d02);
                            long longValue4 = (str4 == null || (obj5 = AbstractC1564Pa2.s0(str4).toString()) == null || (l2 = AbstractC2292Wa2.l(obj5)) == null) ? -1L : l2.longValue();
                            context = context2;
                            c7702tx2 = new C7702tx2(longValue3, longValue4);
                            if (c7702tx2 == null) {
                                arrayList.add(c7702tx2);
                            }
                            context2 = context;
                            i = 0;
                            i2 = 6;
                        }
                    }
                    context = context2;
                    c7702tx2 = null;
                    if (c7702tx2 == null) {
                    }
                    context2 = context;
                    i = 0;
                    i2 = 6;
                }
                AbstractC8195vw.e(0, context2, "maya_agentic").putString("voice_lag_".concat(str), SK.R(SK.m0(10, SK.e0(new C7702tx2(longValue, longValue2), arrayList)), ";", null, null, C7686tt2.g0, 30)).apply();
                return C0589Fq2.a;
        }
    }
}
