package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: kD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5266kD {
    public static final C3419cq1 a = AbstractC6217o03.g(null, C7562tO2.d0);
    public static final List b = TK.m(new C4766iD(AbstractC5216k03.d(4292457084L), AbstractC5216k03.d(4285219366L), AbstractC5216k03.d(4285219366L), AbstractC5216k03.d(4293513123L), AbstractC5216k03.b(1191182336), AbstractC5216k03.b(1509949439)), new C4766iD(AbstractC5216k03.d(4293848786L), AbstractC5216k03.d(4285961814L), AbstractC5216k03.d(4285961814L), AbstractC5216k03.d(4293848786L), AbstractC5216k03.b(855638016), AbstractC5216k03.b(1073741824)), new C4766iD(AbstractC5216k03.d(4292732659L), AbstractC5216k03.d(4284121272L), AbstractC5216k03.d(4284121272L), AbstractC5216k03.d(4292732659L), AbstractC5216k03.b(855638016), AbstractC5216k03.b(1073741824)));
    public static final C2663Zp1 c = AbstractC5717m03.i(1);
    public static final C2663Zp1 d = AbstractC5717m03.i(1);
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static final AS f = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    public static void a(Context context) {
        if (e.compareAndSet(false, true)) {
            KX2.d(f, null, 0, new C5015jD(context, context.getApplicationContext().getResources(), null), 3);
        }
    }
}
