package defpackage;

import android.content.Context;
import java.util.Map;

/* renamed from: z1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8967z1 implements InterfaceC8849yY {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C8967z1(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (this.a) {
            case 0:
                ((InterfaceC0439Ef0) obj).a();
                ((InterfaceC9036zI0) obj3).f().f((InterfaceC8286wI0) obj2);
                return;
            case 1:
                ((C6986r52) obj).remove(obj3);
                ((C3115bd) obj2).d.g(obj3);
                return;
            case 2:
                C1995Te1 c1995Te1 = (C1995Te1) obj3;
                ((C3846eY) obj).b().b(c1995Te1);
                ((C6986r52) obj2).remove(c1995Te1);
                return;
            case 3:
                C3554dN1 c3554dN1 = (C3554dN1) obj3;
                Map map = c3554dN1.a;
                C3303cN1 c3303cN1 = (C3303cN1) obj;
                if (c3303cN1.b) {
                    Map c = c3303cN1.c.c();
                    boolean isEmpty = c.isEmpty();
                    Object obj4 = c3303cN1.a;
                    if (isEmpty) {
                        map.remove(obj4);
                    } else {
                        map.put(obj4, c);
                    }
                }
                c3554dN1.b.remove(obj2);
                return;
            default:
                ((InterfaceC9036zI0) obj3).f().f((InterfaceC8286wI0) obj2);
                C6139nh2 c6139nh2 = C6139nh2.a;
                C6139nh2.o((Context) obj, false);
                return;
        }
    }

    public C8967z1(InterfaceC9036zI0 interfaceC9036zI0, C2916aq c2916aq, Context context) {
        this.a = 4;
        this.c = interfaceC9036zI0;
        this.d = c2916aq;
        this.b = context;
    }
}
