package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class WV2 extends CP2 {
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WV2(int i) {
        super(4);
        this.O = i;
    }

    @Override // defpackage.CP2
    public final Object p(Object obj) {
        switch (this.O) {
            case 0:
                C0732Ha1 c = C0732Ha1.c();
                return new LV2(c.b(), (C9101zY1) c.a(C9101zY1.class), new FV2(C0732Ha1.c().b(), (C8840yV2) obj));
            case 1:
                C0732Ha1 c2 = C0732Ha1.c();
                Context b = C0732Ha1.c().b();
                ArrayList arrayList = new ArrayList();
                if (((QY2) obj).b) {
                    Object obj2 = new Object();
                    C2932au c2932au = C2932au.e;
                    C2556Yo2.b(b);
                    C2556Yo2.a().c(c2932au);
                    C2932au.d.contains(new C7230s40("json"));
                    arrayList.add(obj2);
                }
                return new C4355gZ2(c2.b(), (C9101zY1) c2.a(C9101zY1.class));
            default:
                C3968f13 c3968f13 = (C3968f13) obj;
                C0732Ha1 c3 = C0732Ha1.c();
                return new C5221k13(c3.b(), (C9101zY1) c3.a(C9101zY1.class), new C4470h13(C0732Ha1.c().b(), c3968f13), c3968f13.a);
        }
    }
}
