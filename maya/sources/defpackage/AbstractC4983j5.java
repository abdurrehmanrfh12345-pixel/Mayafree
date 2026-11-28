package defpackage;

import android.content.Context;

/* renamed from: j5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4983j5 {
    public static final C3419cq1 a = AbstractC6217o03.g(null, C7562tO2.d0);
    public static volatile boolean b;

    public static EnumC4655hm a(Context context) {
        if (!b) {
            b = true;
            int i = 0;
            EnumC4655hm enumC4655hm = null;
            String g = AbstractC8195vw.g(context, "maya_agent_avatar", 0, "avatar", null);
            EnumC4655hm[] values = EnumC4655hm.values();
            int length = values.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                EnumC4655hm enumC4655hm2 = values[i];
                if (TX2.b(enumC4655hm2.name(), g)) {
                    enumC4655hm = enumC4655hm2;
                    break;
                }
                i++;
            }
            a.setValue(enumC4655hm);
        }
        return (EnumC4655hm) a.getValue();
    }

    public static void b(Context context, EnumC4655hm enumC4655hm) {
        a.setValue(enumC4655hm);
        b = true;
        AbstractC8195vw.e(0, context, "maya_agent_avatar").putString("avatar", enumC4655hm != null ? enumC4655hm.name() : null).apply();
    }
}
